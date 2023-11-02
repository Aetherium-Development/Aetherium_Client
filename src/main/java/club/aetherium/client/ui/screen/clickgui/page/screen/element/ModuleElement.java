package club.aetherium.client.ui.screen.clickgui.page.screen.element;

import club.aetherium.api.module.Module;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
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
        icon = new ResourceLocation("aetherium/icons/modules/" + parent.getName().toLowerCase() + "-52x52.png");
        this.x = (int)x;
        this.y = (int)y;
        setWidth((int)w).setHeight(70);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedRect(x, y, width, height, 10,
                ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary(), 190));
        NanoVGHelper.getInstance().drawRoundedRect(x + 13, y + 11, 48, 48, 10, Color.GRAY);
        NanoVGHelper.getInstance().drawString(FontStorage.MEDIUM, parent.getName(), x + 75, y + 17 - 2, 23, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, parent.getDescription(), x + 75, y + 40 - 2, 20, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {

    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}