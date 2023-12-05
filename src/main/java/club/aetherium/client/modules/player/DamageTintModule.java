package club.aetherium.client.modules.player;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.api.util.impl.mc.PlayerUtil;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Render2D;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
@ModuleMetadata(name = "Damage Tint", description = "Renders a tint on top of the screen", category = MetaCategory.PLAYER, hud = false)
public class DamageTintModule extends Module {
    private SimpleAnimation animation = new SimpleAnimation(0.0F);
    private final ResourceLocation tex = new ResourceLocation("aetherium/images/tint.png");

    @Override
    public void init() {
        this.addSetting(new FloatSetting("Threshold", 5f, 10, 16));
    }

    @Subscribe
    public void r2d(Render2D r2d) {
        float threshold = (float) getFloatSetting("Threshold").getValue();
        ScaledResolution sr = new ScaledResolution(mc);

        if(mc.thePlayer.isSpectator()) {
            return;
        }

        animation.setAnimation(mc.thePlayer.getHealth() <= threshold ? 1.0F : 0.0F, 10);

        GlStateManager.pushMatrix();
        GlStateManager.enableBlend();
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(0, 769, 1, 0);

        GlStateManager.color(0F, animation.getValue(), animation.getValue(), animation.getValue());
        mc.getTextureManager().bindTexture(tex);
        Tessellator tes = Tessellator.getInstance();
        WorldRenderer wr = tes.getWorldRenderer();

        wr.begin(7, DefaultVertexFormats.POSITION_TEX);
        wr.pos(0.0D, sr.getScaledHeight_double(), -90.0D).tex(0.0D, 1.0D).endVertex();
        wr.pos(sr.getScaledWidth_double(), sr.getScaledHeight_double(), -90.0D).tex(1.0D, 1.0D).endVertex();
        wr.pos(sr.getScaledWidth_double(), 0.0D, -90.0D).tex(1.0D, 0.0D).endVertex();
        wr.pos(0.0D, 0.0D, -90.0D).tex(0.0D, 0.0D).endVertex();
        tes.draw();

        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.popMatrix();
    }
}