package club.aetherium.client.ui.screen.clickgui.page.screen.modules.element;

import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import club.aetherium.client.ui.screen.clickgui.page.Page;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.ModulesScreen;
import org.lwjgl.input.Mouse;
import org.lwjgl.nanovg.NanoVG;

/**
 * @author refactoring
 */
public class MetaCategoryElement extends UIElement {
    private final MetaCategory parent;

    public MetaCategoryElement(MetaCategory metaCategory, float x, float y) {
        parent = metaCategory;
        setX((int)x);
        setY((int)y);
        setWidth((int)NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25f, metaCategory.getString()));
        setHeight(20);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        if(((ModulesScreen)Page.MODULES.getScreen()).getSelected().equals(parent)) {
            NanoVGHelper.getInstance().drawString(FontStorage.BOLD, parent.getString(), x, y, 25f, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        } else {
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, parent.getString(), x, y, 25f, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        }
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        if(mouseInside(mouseX, mouseY) && button == 0) {
            ((ModulesScreen)Page.MODULES.getScreen()).setSelected(parent);
            ((ModulesScreen)Page.MODULES.getScreen()).setScroll(0);
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}
