package club.aetherium.client.ui.screen.clickgui.page.screen.element.setting.impl;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.PositionUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.screen.clickgui.page.screen.element.setting.SettingElement;
import org.lwjgl.nanovg.NanoVG;
import ru.hogoshi.Animation;

/**
 * @author refactoring
 * @date 03-11-2023
 * @project Aetherium_Client
 */
public class FloatSettingElement extends SettingElement<FloatSetting> {
    public FloatSettingElement(FloatSetting parent, float x, float y, float w) {
        super(parent);
        this.x = (int)x;
        this.y = (int)y;
        this.width = (int)w;
        this.height = (int)10;
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        if(getParent().isDragging()) {
            getParent().setValue(ColorSettingElement.mapValueToRange((mouseX - (getX() +
                    NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 22, getParent().getName()) +
                    47)), 0, getWidth() -
                    NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 22, getParent().getName()) - 47, getParent().getMin(), getParent().getMax()));
        }

        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, getParent().getName() + (String.format(" %.1f", getParent().getValue())), getX(), getY() + 35 / 2, 22, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

        getParent().getAnimation1().setAnimation(ColorSettingElement.mapValueToRange(getParent().getValue(), getParent().getMin(), getParent().getMax(), 0, getWidth() -
                NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 22, getParent().getName()) - 47), 20);

        NanoVGHelper.getInstance().drawRoundedRect(getX() +
                NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 22, getParent().getName()) +
                47, getY() + 10, getWidth() -
                NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 22, getParent().getName()) - 47, getHeight(), 5, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary());
        NanoVGHelper.getInstance().drawRoundedRect(getX() +
                NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 22, getParent().getName()) +
                47, getY() + 10, getParent().getAnimation1().getValue(), getHeight(), 5, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary());
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        if(PositionUtil.isRectHovered(getX(), getY() + 10, getWidth(), getHeight(), mouseX, mouseY)) {
            getParent().setDragging(true);
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        getParent().setDragging(false);
    }
}