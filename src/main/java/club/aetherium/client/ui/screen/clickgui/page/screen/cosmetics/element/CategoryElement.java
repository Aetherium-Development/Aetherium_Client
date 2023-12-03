package club.aetherium.client.ui.screen.clickgui.page.screen.cosmetics.element;

import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import club.aetherium.client.ui.screen.clickgui.page.Page;
import club.aetherium.client.ui.screen.clickgui.page.screen.cosmetics.CosmeticsScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.ModulesScreen;
import org.lwjgl.nanovg.NanoVG;

public class CategoryElement extends UIElement {

    private String cosmetic;

    public CategoryElement(String cosmetic, float x, float y) {
        this.cosmetic = cosmetic;
        setX((int)x);
        setY((int)y);
        setWidth((int) NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25f, cosmetic));
        setHeight(20);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        if(((CosmeticsScreen) Page.COSMETICS.getScreen()).getSelected().equals(cosmetic)) {
            NanoVGHelper.getInstance().drawString(FontStorage.BOLD, cosmetic, x, y, 25f, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        } else {
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, cosmetic, x, y, 25f, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        }
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        if(mouseInside(mouseX, mouseY) && button == 0) {
            ((CosmeticsScreen)Page.COSMETICS.getScreen()).setSelected(this.cosmetic);
            ((CosmeticsScreen)Page.COSMETICS.getScreen()).setScroll(0);
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}
