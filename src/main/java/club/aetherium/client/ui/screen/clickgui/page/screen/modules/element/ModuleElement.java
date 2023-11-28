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
            NanoVGHelper.getInstance().drawImage(icon, x + 100, y + 50, 80, 80, 10);
        } catch (Exception ignored) {
            NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/icons/modules/plugin.png"), x + 100, y + 50, 80, 80, 10);
        }
        NanoVGHelper.getInstance().drawString(FontStorage.MEDIUM, parent.getName(), x + width / 2, y + height - 90, 23, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

        Bounding bounding = new Bounding(x, y + height - 50, width, 50);

        if(parent.isEnabled()) {
            NanoVGHelper.getInstance().drawVariedRoundedRect(bounding.getX(), bounding.getY(), bounding.getW(), bounding.getH(), 0, 0, 10, 10, AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1());
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Enabled", bounding.getX() + bounding.getW() / 2, bounding.getY() + bounding.getH() / 2 + 1, 20, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        } else {
            NanoVGHelper.getInstance().drawVariedRoundedRect(bounding.getX(), bounding.getY(), bounding.getW(), bounding.getH(), 0, 0, 10, 10,
                    ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground(), 30));
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Disabled", bounding.getX() + bounding.getW() / 2, bounding.getY() + bounding.getH() / 2 + 1, 20, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        }

        Bounding bounding1 = new Bounding(x + getWidth() - 45, y + height - 50,  34, 34);

        if(PositionUtil.isRectHovered(bounding1.getX(), bounding1.getY(), bounding1.getW(), bounding1.getH(), Platform.getMouse().getX(), Platform.getMouse().getY())) {
            parent.getSettingsHover().setAnimation(32f, 20f);
        } else {
            parent.getSettingsHover().setAnimation(27f, 20f);
        }
        NanoVGHelper.getInstance().drawIcon(IconHelper.cog, bounding1.getX() + bounding1.getW() / 2, bounding1.getY() + bounding.getH() / 2, parent.getSettingsHover().getValue(), AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        Bounding bounding = new Bounding(x, y + height - 50, width, 50);
        Bounding bounding1 = new Bounding(x + getWidth() - 45, y + height - 50,  34, 34);

        if(PositionUtil.isRectHovered(bounding1.getX(), bounding1.getY(), bounding1.getW(), bounding1.getH(), Platform.getMouse().getX(), Platform.getMouse().getY())) {
            ((ModulesScreen)Page.MODULES.getScreen()).setSelectedModule(parent);
            return;
        }

        if(PositionUtil.isRectHovered(bounding.getX(), bounding.getY(), bounding.getW(), bounding.getH(), Platform.getMouse().getX(), Platform.getMouse().getY())) {
            parent.setEnabled(!parent.isEnabled());
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}