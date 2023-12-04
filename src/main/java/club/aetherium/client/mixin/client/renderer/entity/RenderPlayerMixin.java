package club.aetherium.client.mixin.client.renderer.entity;

import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.multiplayer.LevelHeadModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.EnumChatFormatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderPlayer.class)
public abstract class RenderPlayerMixin extends Render<AbstractClientPlayer> {

    protected RenderPlayerMixin(RenderManager renderManager) {
        super(renderManager);
    }

    @Inject(method = "renderOffsetLivingLabel(Lnet/minecraft/client/entity/AbstractClientPlayer;DDDLjava/lang/String;FD)V", at = @At("RETURN"))
    public void renderLevelhead(AbstractClientPlayer entityIn, double x, double y, double z, String str,
                                float p_177069_9_, double p_177069_10_, CallbackInfo callback) {
        if (AetheriumClient.getInstance().getModuleManager().getModule(LevelHeadModule.class).isEnabled()) {
            String levelhead = AetheriumClient.getInstance().getModuleManager().getModule(LevelHeadModule.class).getLevelHead(
                    entityIn == Minecraft.getMinecraft().thePlayer, entityIn.getDisplayName().getUnformattedText(),
                    entityIn.getUniqueID());

            if (levelhead != null)
                renderLivingLabel(entityIn, EnumChatFormatting.AQUA + "Level: " + EnumChatFormatting.YELLOW + levelhead, x,
                        y + (getFontRendererFromRenderManager().FONT_HEIGHT * 1.15F * p_177069_9_), z, 64);
        }
    }
}