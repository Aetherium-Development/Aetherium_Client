package club.aetherium.client.mixin.client.gui;

import club.aetherium.api.util.impl.render.RenderUtil;
import club.aetherium.api.util.impl.render.shader.BlurShader;
import club.aetherium.api.util.impl.render.shader.ShadowShader;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.EventBlur;
import club.aetherium.client.events.EventRenderHud;
import club.aetherium.client.modules.player.NoPumpkinModule;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL2;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL30.*;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Mixin(GuiIngame.class)
public abstract class GuiIngameMixin {
    @Inject(method = "renderGameOverlay", at = @At("RETURN"))
    public void injectRenderGameOverlay(float partialTicks, CallbackInfo ci) {
//        // stencil 4 blur
//        if(framebuffer == -1) {
//            createFramebuffer();
//        }
//
//        // disabled cuz it's useless
//        GL11.glEnable(GL11.GL_STENCIL_TEST);
//        GL11.glStencilFunc(GL11.GL_ALWAYS, 1, 0xFF);
//        GL11.glStencilOp(GL11.GL_KEEP, GL11.GL_REPLACE, GL11.GL_REPLACE);
//        GL11.glClear(GL11.GL_STENCIL_BUFFER_BIT);

//        AetheriumClient.getInstance().getEventManager().post(new EventBlur());
//        glBindFramebuffer(GL_FRAMEBUFFER, framebuffer);
//
//        GL11.glStencilFunc(GL11.GL_EQUAL, 1, 0xFF);   // only draw where stencil value is 1

//        if(AetheriumClient.getInstance().getSettings().getBooleanSetting("Blur").getValue()) {
//            BlurShader.renderBlur(AetheriumClient.getInstance().getSettings().getFloatSetting("Blur Radius").getValue());
//        }

//        GL11.glStencilFunc(GL11.GL_ALWAYS, 1, 0xFF);
//        GL11.glDisable(GL11.GL_STENCIL_TEST);

        EventRenderHud eventRenderHud = new EventRenderHud();
        AetheriumClient.getInstance().getEventManager().post(eventRenderHud);
    }

    @Shadow
    public abstract boolean showCrosshair();


    /*
    @Inject(method = "renderScoreboard", at = @At("HEAD"), cancellable = true)
    private void renderScoreboard(ScoreObjective objective, ScaledResolution scaledRes, CallbackInfo ci) {
        Render2D.ScoreBoard event = new Render2D.ScoreBoard(objective);
        AetheriumClient.getInstance().getEventManager().post(event);
        ci.cancel();
    }
     */

    @Redirect(method = "renderGameOverlay", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiIngame;showCrosshair()Z"))
    public boolean preRenderCrosshair(GuiIngame guiIngame) {
        EventRenderHud.Crosshair event = new EventRenderHud.Crosshair();
        AetheriumClient.getInstance().getEventManager().post(event);
        return !event.isCanceled() && showCrosshair();
    }

    @Inject(method = "renderPumpkinOverlay", at = @At("RETURN"), cancellable = true)
    public void injectRenderPumpkinOverlay(CallbackInfo ci) {
        if(AetheriumClient.getInstance().getModuleManager().getModule(NoPumpkinModule.class).isEnabled()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderBossHealth", at = @At("HEAD"), cancellable = true)
    public void renderBossHealth(CallbackInfo ci) {
        EventRenderHud.Bossbar b = new EventRenderHud.Bossbar();
        AetheriumClient.getInstance().getEventManager().post(b);

        if(b.isCanceled()) {
            ci.cancel();
        }
    }
}
