package club.aetherium.mixin.client;

import club.aetherium.client.core.Aetherium;
import club.aetherium.client.event.EventTick;
import club.aetherium.client.module.misc.ModuleMotionBlur;
import club.aetherium.utils.movement.AetheriumMovementInput;
import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiGameOver;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.achievement.GuiAchievement;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.network.NetworkManager;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.util.MovementInputFromOptions;
import net.minecraft.world.storage.ISaveFormat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MixinMinecraft {
    @Shadow public GuiScreen currentScreen;

    @Shadow public abstract NetHandlerPlayClient getNetHandler();

    @Shadow private IntegratedServer theIntegratedServer;

    @Shadow public GuiAchievement guiAchievement;

    @Shadow public EntityRenderer entityRenderer;

    @Shadow public LoadingScreenRenderer loadingScreen;

    @Shadow private Entity renderViewEntity;

    @Shadow private NetworkManager myNetworkManager;

    @Shadow public WorldClient theWorld;

    @Shadow private ResourcePackRepository mcResourcePackRepository;

    @Shadow public GuiIngame ingameGUI;

    @Shadow public abstract void setServerData(ServerData p_71351_0_);

    @Shadow private boolean integratedServerIsRunning;

    @Shadow private SoundHandler mcSoundHandler;

    @Shadow public RenderGlobal renderGlobal;

    @Shadow public EffectRenderer effectRenderer;

    @Shadow public EntityPlayerSP thePlayer;

    @Shadow public PlayerControllerMP playerController;

    @Shadow public GameSettings gameSettings;

    @Shadow private ISaveFormat saveLoader;

    @Shadow private long systemTime;

    @Shadow public abstract void displayGuiScreen(GuiScreen p_147108_0_);

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiIngame;<init>(Lnet/minecraft/client/Minecraft;)V"))
    public void aetherium$startGame(CallbackInfo ci) {
        Aetherium.INSTANCE.postInit();
    }

    @Inject(method = "runTick", at = @At("HEAD"))
    public void aetherium$runTick(CallbackInfo ci) {
        Aetherium.INSTANCE.getBus().publish(new EventTick());
    }

    @Inject(method = "runGameLoop", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;updateDisplay()V"))
    public void aetherium$runGameLoop(CallbackInfo ci) {
        if (Aetherium.moduleManager.getModule(ModuleMotionBlur.class).state() && this.currentScreen == null) {
            ModuleMotionBlur.createAccumulation();
        }
    }

    /**
     * @author htesdev
     * @reason Please make this better but im far too tired to make this good
     */
    @Overwrite
    public void loadWorld(WorldClient p_71353_0_, String worldClientIn) {
        if (p_71353_0_ == null) {
            NetHandlerPlayClient netHandlerPlayClient = this.getNetHandler();
            if (netHandlerPlayClient != null) {
                netHandlerPlayClient.cleanup();
            }

            if (this.theIntegratedServer != null && this.theIntegratedServer.method_10811()) {
                this.theIntegratedServer.method_3038();
                this.theIntegratedServer.setStaticInstance();
            }

            this.theIntegratedServer = null;
            this.guiAchievement.clearAchievements();
            this.entityRenderer.getMapItemRenderer().clearLoadedMaps();
        }

        this.renderViewEntity = null;
        this.myNetworkManager = null;
        if (this.loadingScreen != null) {
            this.loadingScreen.resetProgressAndMessage(worldClientIn);
            this.loadingScreen.displayLoadingString("");
        }

        if (p_71353_0_ == null && this.theWorld != null) {
            this.mcResourcePackRepository.clearResourcePack();
            this.ingameGUI.resetPlayersOverlayFooterHeader();
            this.setServerData((ServerData)null);
            this.integratedServerIsRunning = false;
        }

        this.mcSoundHandler.stopSounds();
        this.theWorld = p_71353_0_;
        if (p_71353_0_ != null) {
            if (this.renderGlobal != null) {
                this.renderGlobal.setWorldAndLoadRenderers(p_71353_0_);
            }

            if (this.effectRenderer != null) {
                this.effectRenderer.clearEffects(p_71353_0_);
            }

            if (this.thePlayer == null) {
                this.thePlayer = this.playerController.func_178892_a(p_71353_0_, new StatFileWriter());
                this.playerController.flipPlayer(this.thePlayer);
            }

            this.thePlayer.preparePlayerToSpawn();
            p_71353_0_.spawnEntityInWorld(this.thePlayer);

            /*
                Aetherium Movement Input
             */

            this.thePlayer.movementInput = new AetheriumMovementInput(this.gameSettings);
            this.playerController.setPlayerCapabilities(this.thePlayer);
            this.renderViewEntity = this.thePlayer;
        } else {
            this.saveLoader.flushCache();
            this.thePlayer = null;
        }

        System.gc();
        this.systemTime = 0L;
    }

    /**
     * @author htesdev
     * @reason Again bad code. Please fix this.
     */
    @Overwrite
    public void setDimensionAndSpawnPlayer(int p_71354_0_) {
        this.theWorld.setInitialSpawnLocation();
        this.theWorld.removeAllEntities();
        int i = 0;
        String string = null;
        if (this.thePlayer != null) {
            i = this.thePlayer.getEntityId();
            this.theWorld.removeEntity(this.thePlayer);
            string = this.thePlayer.getClientBrand();
        }

        this.renderViewEntity = null;
        EntityPlayerSP entityPlayerSP = this.thePlayer;
        this.thePlayer = this.playerController.func_178892_a(this.theWorld, this.thePlayer == null ? new StatFileWriter() : this.thePlayer.getStatFileWriter());
        this.thePlayer.getDataWatcher().updateWatchedObjectsFromList(entityPlayerSP.getDataWatcher().getAllWatched());
        this.thePlayer.dimension = p_71354_0_;
        this.renderViewEntity = this.thePlayer;
        this.thePlayer.preparePlayerToSpawn();
        this.thePlayer.setClientBrand(string);
        this.theWorld.spawnEntityInWorld(this.thePlayer);
        this.playerController.flipPlayer(this.thePlayer);

        /*
            Aetherium Movement Input
         */

        this.thePlayer.movementInput = new AetheriumMovementInput(this.gameSettings);
        this.thePlayer.setEntityId(i);
        this.playerController.setPlayerCapabilities(this.thePlayer);
        this.thePlayer.setReducedDebug(entityPlayerSP.hasReducedDebug());
        if (this.currentScreen instanceof GuiGameOver) {
            this.displayGuiScreen((GuiScreen)null);
        }

    }
}
