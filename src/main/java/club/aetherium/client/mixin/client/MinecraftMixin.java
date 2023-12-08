package club.aetherium.client.mixin.client;

import club.aetherium.api.util.impl.render.DisplayUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.EventMC;
import club.aetherium.client.events.EventTick;
import club.aetherium.client.mixin.client.settings.KeyBindingAccessor;
import club.aetherium.client.modules.player.HitDelayFixModule;
import club.aetherium.client.modules.player.MotionBlurModule;
import club.aetherium.client.ui.screen.ScreenSplash;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.main.GameConfiguration;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import scala.tools.asm.Opcodes;

import java.io.IOException;
import java.io.InputStream;


/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

    @Shadow @Final private DefaultResourcePack mcDefaultResourcePack;
    @Shadow private boolean fullscreen;

    @Shadow public GameSettings gameSettings;
    @Shadow public int leftClickCounter;
    @Shadow public WorldClient theWorld;
    @Shadow public GuiScreen currentScreen;

    @Inject(method = "<init>", at = @At("RETURN"))
    public void init$RETURN(GameConfiguration config, CallbackInfo ci) {
        DisplayUtil.tempDisplayHeight = config.displayInfo.height;
        DisplayUtil.tempDisplayWidth = config.displayInfo.width;
    }

    @Inject(method = "startGame", at = @At("RETURN"))
    public void startGame$HEAD(CallbackInfo ci) {
        new AetheriumClient().start();
    }

    @Inject(method = "shutdownMinecraftApplet", at = @At("HEAD"))
    public void shutdown$HEAD(CallbackInfo ci) {
        AetheriumClient.getInstance().stop();
    }

    @Inject(method = "runTick", at = @At("RETURN"))
    public void runTick$RETURN(CallbackInfo ci) {
        AetheriumClient.getInstance().getEventManager().post(new EventTick());
    }

    @Inject(method = "updateDisplay", at = @At("HEAD"))
    public void updateDisplay$RETURN(CallbackInfo ci) {
        if(AetheriumClient.getInstance() != null && AetheriumClient.getInstance().getModuleManager() != null) {
            AetheriumClient.getInstance().getModuleManager().getModule(MotionBlurModule.class).createAccumulation();
        }
    } 
    private static final String TARGET = "Lnet/minecraft/client/settings/KeyBinding;setKeyBindState(IZ)V";
    @Redirect(method="runTick", at=@At(value="INVOKE", target=TARGET))
    public void runTick_setKeyBindState(int keybind, boolean state) {
        if(AetheriumClient.getInstance().getModuleManager().getModule(HitDelayFixModule.class).isEnabled() && keybind == -100 && !state) { //left click
            leftClickCounter = 0;
        }

        KeyBinding.setKeyBindState(keybind, state);
    }

    @Inject(method = "toggleFullscreen", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/Display;setFullscreen(Z)V", shift = At.Shift.BEFORE))
    private void aetherium$toggleFullscreen(CallbackInfo ci) {
        if (!this.fullscreen) {
            Display.setResizable(false);
            Display.setResizable(true);
        }
    }

    @Inject(method = "setIngameFocus", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/MouseHelper;grabMouseCursor()V"))
    private void legacy$makeKeysReRegister(CallbackInfo ci) {
        if (!Minecraft.isRunningOnMac) {
            legacy$updateKeyBindState();
        }
    }

    @Redirect(
            method = "loadWorld(Lnet/minecraft/client/multiplayer/WorldClient;Ljava/lang/String;)V",
            at = @At(value = "INVOKE", target = "Ljava/lang/System;gc()V")
    )
    private void legacy$fastWorldSwapping() {
        System.gc();
    }

    private void legacy$updateKeyBindState() {
        for (KeyBinding keybinding : KeyBindingAccessor.getKeybindArray()) {
            try {
                final int keyCode = keybinding.getKeyCode();
                KeyBinding.setKeyBindState(keyCode, keyCode < 256 && Keyboard.isKeyDown(keyCode));
            } catch (IndexOutOfBoundsException ignored) {}
        }
    }

    @Redirect(method = "runTick", at = @At(value = "INVOKE", target = "Lorg/lwjgl/input/Mouse;getEventDWheel()I"))
    public int onScroll() {
        int dWheel = Mouse.getEventDWheel();
        EventMC.Scroll scrollEvent = new EventMC.Scroll(dWheel);
        AetheriumClient.getInstance().getEventManager().post(scrollEvent);
        if(dWheel != 0) { if(scrollEvent.isCanceled()) { dWheel = 0; } }
        return dWheel;
    }

    @Inject(method = "toggleFullscreen", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Minecraft;fullscreen:Z", opcode = Opcodes.PUTFIELD, ordinal = 0, shift = At.Shift.BY, by = 1))
    public void mc175431(CallbackInfo ci) {
        this.gameSettings.saveOptions();
    }

    @ModifyVariable(
            method = "setWindowIcon()V",
            at = @At(value = "INVOKE_ASSIGN", target = "Lnet/minecraft/client/resources/DefaultResourcePack;getInputStreamAssets(Lnet/minecraft/util/ResourceLocation;)Ljava/io/InputStream;"),
            index = 2
    )
    private InputStream inputStream(InputStream inputStream) throws IOException {
        return mcDefaultResourcePack.getInputStream(new ResourceLocation("aetherium/icons/window/aetherium16.png"));
    }

    @ModifyVariable(
            method = "setWindowIcon()V",
            at = @At(value = "INVOKE_ASSIGN", target = "Lnet/minecraft/client/resources/DefaultResourcePack;getInputStreamAssets(Lnet/minecraft/util/ResourceLocation;)Ljava/io/InputStream;"),
            index = 3
    )
    private InputStream inputStream1(InputStream inputStream1) throws IOException {
        return mcDefaultResourcePack.getInputStream(new ResourceLocation("aetherium/icons/window/aetherium32.png"));
    }

    @Inject(method = "runGameLoop", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;updateDisplay()V", shift = At.Shift.BEFORE))
    public void runGameLoop$INVOKE(CallbackInfo ci) {
        AetheriumClient.getInstance().getNotificationManager().hook$render();
    }

    /**
     * @author Spectra
     * @reason Makes guis more responsive and smoother
     */
    @Overwrite
    public int getLimitFramerate() {
        return this.theWorld == null && this.currentScreen != null ? 120 : this.gameSettings.limitFramerate;
    }

    /**
     * @author ref
     * @reason refactoring
     */
    @Overwrite
    public void drawSplashScreen(TextureManager textureManagerInstance) {
        ScreenSplash.onRender(textureManagerInstance);
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/resources/SkinManager;<init>(Lnet/minecraft/client/renderer/texture/TextureManager;Ljava/io/File;Lcom/mojang/authlib/minecraft/MinecraftSessionService;)V"))
    public void skinManager(CallbackInfo ci) {
        ScreenSplash.setProgress(1, "Skin Manager");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/storage/AnvilSaveConverter;<init>(Ljava/io/File;)V"))
    public void chunkLoader(CallbackInfo ci) {
        ScreenSplash.setProgress(2, "Chunks");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/audio/SoundHandler;<init>(Lnet/minecraft/client/resources/IResourceManager;Lnet/minecraft/client/settings/GameSettings;)V"))
    public void soundHandler(CallbackInfo ci) {
        ScreenSplash.setProgress(3, "Sound Handler");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/audio/MusicTicker;<init>(Lnet/minecraft/client/Minecraft;)V"))
    public void music(CallbackInfo ci) {
        ScreenSplash.setProgress(4, "Music");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/FontRenderer;<init>(Lnet/minecraft/client/settings/GameSettings;Lnet/minecraft/util/ResourceLocation;Lnet/minecraft/client/renderer/texture/TextureManager;Z)V"))
    public void fontrenderer(CallbackInfo ci) {
        ScreenSplash.setProgress(5, "Fonts");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/MouseHelper;<init>()V"))
    public void mousehelper(CallbackInfo ci) {
        ScreenSplash.setProgress(6, "Input");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureMap;<init>(Ljava/lang/String;)V"))
    public void texturemap(CallbackInfo ci) {
        ScreenSplash.setProgress(7, "Texture Map");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/resources/model/ModelManager;<init>(Lnet/minecraft/client/renderer/texture/TextureMap;)V"))
    public void models(CallbackInfo ci) {
        ScreenSplash.setProgress(8, "Model Manager");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/RenderItem;<init>(Lnet/minecraft/client/renderer/texture/TextureManager;Lnet/minecraft/client/resources/model/ModelManager;)V"))
    public void renderitem(CallbackInfo ci) {
        ScreenSplash.setProgress(9, "Render Item");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/RenderManager;<init>(Lnet/minecraft/client/renderer/texture/TextureManager;Lnet/minecraft/client/renderer/entity/RenderItem;)V"))
    public void rendermanager(CallbackInfo ci) {
        ScreenSplash.setProgress(10, "Render Manager");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemRenderer;<init>(Lnet/minecraft/client/Minecraft;)V"))
    public void itemrenderer(CallbackInfo ci) {
        ScreenSplash.setProgress(11, "Item Renderer");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/EntityRenderer;<init>(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/resources/IResourceManager;)V"))
    public void entityRenderer(CallbackInfo ci) {
        ScreenSplash.setProgress(12, "Entities");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/BlockRendererDispatcher;<init>(Lnet/minecraft/client/renderer/BlockModelShapes;Lnet/minecraft/client/settings/GameSettings;)V"))
    public void blockrendererdispatcher(CallbackInfo ci) {
        ScreenSplash.setProgress(13, "Blocks");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/RenderGlobal;<init>(Lnet/minecraft/client/Minecraft;)V"))
    public void renderglobal(CallbackInfo ci) {
        ScreenSplash.setProgress(14, "Render Global");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/achievement/GuiAchievement;<init>(Lnet/minecraft/client/Minecraft;)V"))
    public void achievements(CallbackInfo ci) {
        ScreenSplash.setProgress(15, "Achievements");
    }

    @Inject(method = "startGame", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/EffectRenderer;<init>(Lnet/minecraft/world/World;Lnet/minecraft/client/renderer/texture/TextureManager;)V"))
    public void fx(CallbackInfo ci) {
        ScreenSplash.setProgress(16, "Entity FX");
    }

    @Inject(method = "startGame", at = @At(value = "FIELD", target = "Lnet/minecraft/client/Minecraft;ingameGUI:Lnet/minecraft/client/gui/GuiIngame;", shift = At.Shift.AFTER))
    public void inGameGui(CallbackInfo ci) {
        ScreenSplash.setProgress(17, "HUD");
    }
}

