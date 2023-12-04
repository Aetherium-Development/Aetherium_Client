package club.aetherium.api.util.impl.render;

import club.aetherium.client.AetheriumClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

/**
 * @author refactoring
 */
public class TagRenderer {
    public static void renderTag(Entity entityIn, FontRenderer fontrenderer) {
        if(entityIn instanceof AbstractClientPlayer) {
            AbstractClientPlayer player = (AbstractClientPlayer) entityIn;
//            if(AetheriumClient.getInstance().getSocketClient().isLoggedIn()) {
//                if(AetheriumClient.getInstance().getSocketClient().getUserRankList().containsKey(player.getGameProfile().getName())){
//                    int rank = AetheriumClient.getInstance().getSocketClient().getUserRankList().get(player.getGameProfile().getName());
//                    if(rank < 6) {
//                        Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("aetherium/tag/" + rank + ".png"));
//                        Gui.drawModalRectWithCustomSizedTexture(-fontrenderer.getStringWidth(entityIn.getDisplayName().getFormattedText()) / 2 - 11, -1, 9, 9, 9, 9, 9, 9);
//                    }
//                    else {
//                        if(AetheriumClient.getInstance().getSocketClient().getUserPlusList().contains(player.getGameProfile().getName())) {
//                            Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("aetherium/tag/plus.png"));
//                            Gui.drawModalRectWithCustomSizedTexture(-fontrenderer.getStringWidth(entityIn.getDisplayName().getFormattedText()) / 2 - 11, -1, 9, 9, 9, 9, 9, 9);
//                        }
//                        else {
//                            Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("aetherium/tag/6.png"));
//                            Gui.drawModalRectWithCustomSizedTexture(-fontrenderer.getStringWidth(entityIn.getDisplayName().getFormattedText()) / 2 - 11, -1, 9, 9, 9, 9, 9, 9);
//                        }
//                    }
//                }
//            }
        }
    }
}
