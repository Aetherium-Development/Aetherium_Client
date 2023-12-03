package club.aetherium.client.ui.screen.clickgui.page.screen.cosmetics.element;

import club.aetherium.api.cosmetic.CosmeticsManager;
import club.aetherium.api.cosmetic.impl.CosmeticBandana;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import club.aetherium.socket.packet.impl.clienttoserver.EquipBandanaPacket;
import club.aetherium.socket.packet.impl.clienttoserver.EquipBunnyEarsPacket;
import club.aetherium.socket.packet.impl.clienttoserver.EquipCapePacket;
import club.aetherium.socket.packet.impl.clienttoserver.UserInfoPacket;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;

public class CosmeticElement extends UIElement {

    private String cosmetic;
    private String texture;
    private boolean none;

    public CosmeticElement(String cosmetic, String texture, float x, float y, boolean none) {
        this.cosmetic = cosmetic;
        this.texture = texture;
        this.x = (int) x;
        this.y = (int) y;
        this.width = 80;
        this.height = 200;
        this.none = none;
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedRect(x, y, width, height, 10,
                ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary(), 255));
        if(none) {
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "NONE", x + width / 2, y + height / 2, 20, NanoVG.NVG_ALIGN_CENTER, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground().brighter());
        }
        else {
            if(this.cosmetic.equals("Cape")) {

            }
            else if(this.cosmetic.equals("Bandana")) {
                CosmeticsManager.cosmetics.forEach((c) -> {
                    if(c.getName().equals("Bandana")) {
                        AetheriumClient.getInstance().getObjLoader().renderVBO(((CosmeticBandana)c).model);
                    }
                });
                NanoVGHelper.getInstance().drawImageCustomCoords(new ResourceLocation("aetherium/cosmetic/hat/bandanas/texture/" + texture + ".png"), x, y, 80, 100, 5, 175, 116, 30, 0);
            }
            else if(this.cosmetic.equals("Bunny Ears")) {

            }
        }
        NanoVGHelper.getInstance().drawString(FontStorage.MEDIUM, this.texture, x + width / 2, y + height + 20, 23, NanoVG.NVG_ALIGN_CENTER, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        if(mouseX > x && mouseY > y && mouseX < x + width && mouseY < y + height) {
            if(cosmetic.equals("Cape"))
                AetheriumClient.getInstance().getSocketClient().sendPacket(new EquipCapePacket(texture));
            else if(cosmetic.equals("Bandana"))
                AetheriumClient.getInstance().getSocketClient().sendPacket(new EquipBandanaPacket(texture));
            else if(cosmetic.equals("Bunny Ears"))
                AetheriumClient.getInstance().getSocketClient().sendPacket(new EquipBunnyEarsPacket(!texture.equals("")));
            AetheriumClient.getInstance().getSocketClient().sendPacket(new UserInfoPacket(mc.getSession().getProfile().getName()));
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }

    public String getCosmetic() {
        return cosmetic;
    }
}
