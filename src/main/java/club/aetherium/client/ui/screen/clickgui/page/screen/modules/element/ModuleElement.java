package club.aetherium.client.ui.screen.clickgui.page.screen.modules.element;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.pos.Bounding;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.platform.Platform;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.font.IconHelper;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.PositionUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import club.aetherium.client.ui.screen.clickgui.page.Page;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.ModulesScreen;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
public class ModuleElement extends UIElement {
    private final Module parent;
    private ResourceLocation icon;

    public ModuleElement(Module parent, float x, float y, float w) {
        this.parent = parent;
        icon = new ResourceLocation("aetherium/icons/modules/" + parent.getName().toLowerCase().replaceAll(" ", "_") + "-52x52.png");
        this.x = (int)x;
        this.y = (int)y;
        setWidth((int)w).setHeight(70);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedRect(x, y, width, height, 10,
                ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary(), 255));
        try {
            NanoVGHelper.getInstance().drawImage(icon, x + 13, y + 13, 44, 44, 10);
        } catch (Exception ignored) {
            NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/icons/modules/plugin.png"), x + 13, y + 13, 44, 44, 10);
        }
        NanoVGHelper.getInstance().drawString(FontStorage.MEDIUM, parent.getName(), x + 75, y + 17 - 2, 23, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, parent.getDescription(), x + 75, y + 40 - 2, 20, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

        Bounding bounding = new Bounding(x + getWidth() - 180, y + 18, 120, 34);

        if(parent.isEnabled()) {
            NanoVGHelper.getInstance().drawRoundedRect(x + getWidth() - 180, y + 18, 120, 34, 10, ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1(), 220));
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Enabled", bounding.getX() + bounding.getW() / 2, bounding.getY() + bounding.getH() / 2 + 1, 20, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        } else {
            NanoVGHelper.getInstance().drawRoundedRect(x + getWidth() - 180, y + 18, 120, 34, 10, ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary(), 200));
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Disabled", bounding.getX() + bounding.getW() / 2, bounding.getY() + bounding.getH() / 2 + 1, 20, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        }

        Bounding bounding1 = new Bounding(x + getWidth() - 50, y + 18,  34, 34);
        NanoVGHelper.getInstance().drawRoundedRect(bounding1.getX(), bounding1.getY(), bounding1.getW(), bounding1.getH(), 10, ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary(), 190));
        NanoVGHelper.getInstance().drawIcon(IconHelper.cog, bounding1.getX() + bounding1.getW() / 2, bounding1.getY() + bounding.getH() / 2, 27, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        Bounding bounding = new Bounding(x + getWidth() - 180, y + 18, 120, 34);
        Bounding bounding1 = new Bounding(x + getWidth() - 50, y + 18,  34, 34);

        if(PositionUtil.isRectHovered(bounding.getX(), bounding.getY(), bounding.getW(), bounding.getH(), Platform.getMouse().getX(), Platform.getMouse().getY())) {
            parent.setEnabled(!parent.isEnabled());
        }

        if(PositionUtil.isRectHovered(bounding1.getX(), bounding1.getY(), bounding1.getW(), bounding1.getH(), Platform.getMouse().getX(), Platform.getMouse().getY())) {
            ((ModulesScreen)Page.MODULES.getScreen()).setSelectedModule(parent);
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}