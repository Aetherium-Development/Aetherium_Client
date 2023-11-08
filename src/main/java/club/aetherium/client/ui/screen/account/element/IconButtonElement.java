package club.aetherium.client.ui.screen.account.element;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.client.ui.framework.UIElement;
import net.minecraft.util.ResourceLocation;

/**
 * @author refactoring
 * @date 07-11-2023
 * @project Aetherium_Client
 */
public class IconButtonElement extends UIElement {
    private ResourceLocation icon;

    public IconButtonElement(ResourceLocation icon) {
        this.icon = icon;
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawImage(icon, getX(), getY(), getWidth(), getHeight(), 10);
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}