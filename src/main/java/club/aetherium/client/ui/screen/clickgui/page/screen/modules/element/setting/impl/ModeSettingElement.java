package club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.setting.config.ModeSetting;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.SettingElement;
import net.minecraft.client.settings.GameSettings;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;

/**
 * @author refactoring
 * @date 17-11-2023
 * @project AetheriumFB
 */
public class ModeSettingElement extends SettingElement<ModeSetting> {

    public ModeSettingElement(ModeSetting parent, float x, float y, float width) {
        super(parent);
        this.x = (int)x;
        this.y = (int)y;
        this.width = (int)width;
        setHeight(25);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, getParent().getName(), getX(), getY() + getHeight() / 2, 22, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        Rectangle bounds = new Rectangle(getX() + getWidth() - 152, getY(), 150, getHeight());
        if(bounds.getWidth() <= NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getParent().getValue()) + 30) {
            bounds.setBounds((getX() + getWidth()) - ((int)NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getParent().getValue()) + 30), bounds.y, (int)NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getParent().getValue()) + 30, bounds.height);
        }
        NanoVGHelper.getInstance().drawRoundedRect(bounds.x, bounds.y, bounds.width, bounds.height, 10, ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary(), 230));
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, getParent().getValue(), bounds.x + bounds.width / 2, bounds.y + bounds.height / 2 + 1, 20, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        Rectangle bounds = new Rectangle(getX() + getWidth() - 152, getY(), 150, getHeight());
        if(bounds.getWidth() <= NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getParent().getValue()) + 30) {
            bounds.setBounds((getX() + getWidth()) - ((int)NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getParent().getValue()) + 30), bounds.y, (int)NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getParent().getValue()) + 30, bounds.height);
        }
        if(bounds.contains(mouseX, mouseY) && button == 0) {
            getParent().setValue(getParent().getNextMode());
        }

    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}