package club.aetherium.client.mixin;

import club.aetherium.api.util.impl.render.DisplayUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.MinecraftEvent;
import club.aetherium.client.events.Tick;
import club.aetherium.client.modules.player.HitDelayFixModule;
import club.aetherium.client.modules.player.MotionBlurModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.main.GameConfiguration;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;
import java.io.InputStream;


/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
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
        AetheriumClient.getInstance().getEventManager().post(new Tick());
    }

    @Inject(method = "updateDisplay", at = @At("HEAD"))
    public void updateDisplay$RETURN(CallbackInfo ci) {
        if(AetheriumClient.getInstance() != null) {
            AetheriumClient.getInstance().getModuleManager().getModule(MotionBlurModule.class).createAccumulation();
        }
    }

    @Shadow
    public int leftClickCounter;

    @Inject(method = "clickMouse", at=@At("HEAD"))
    public void clickMouse(CallbackInfo info) {
        //System.out.println("Counter: "+ leftClickCounter);
        HitDelayFixModule.INSTANCE.registerClick(this.leftClickCounter <= 0);
    }

    private static final String TARGET = "Lnet/minecraft/client/settings/KeyBinding;setKeyBindState(IZ)V";
    @Redirect(method="runTick", at=@At(value="INVOKE", target=TARGET))
    public void runTick_setKeyBindState(int keybind, boolean state) {
        if(AetheriumClient.getInstance().getModuleManager().getModule(HitDelayFixModule.class).isEnabled() && keybind == -100 && !state) { //left click
            //System.out.println("resetting left click counter");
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

    @Shadow @Final private DefaultResourcePack mcDefaultResourcePack;

    @Shadow private boolean fullscreen;

    @Shadow public GameSettings gameSettings;

    @Shadow public int displayWidth;

    @Shadow public int displayHeight;

    @Shadow protected abstract void updateDisplayMode() throws LWJGLException;

    @Shadow private int tempDisplayWidth;

    @Shadow private int tempDisplayHeight;

    @Shadow public GuiScreen currentScreen;

    @Shadow protected abstract void resize(int p_71370_0_, int width);

    @Shadow protected abstract void updateFramebufferSize();

    @Shadow public abstract void updateDisplay();

    @Shadow @Final private static Logger logger;

    @Redirect(method = "runTick", at = @At(value = "INVOKE", target = "Lorg/lwjgl/input/Mouse;getEventDWheel()I"))
    public int onScroll() {
        int dWheel = Mouse.getEventDWheel();
        MinecraftEvent.Scroll scrollEvent = new MinecraftEvent.Scroll(dWheel);
        AetheriumClient.getInstance().getEventManager().post(scrollEvent);
        if(dWheel != 0) { if(scrollEvent.isCanceled()) { dWheel = 0; } }
        return dWheel;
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
}

