package club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.animation.Animate;
import club.aetherium.api.util.impl.render.animation.Easing;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.SettingElement;
import org.lwjgl.nanovg.NanoVG;

/**
 * @author refactoring
 * @date 02-11-2023
 * @project Aetherium_Client
 */
public class BooleanSettingElement extends SettingElement<BooleanSetting> {
    public BooleanSettingElement(BooleanSetting parent, float x, float y, float w) {
        super(parent);
        setX((int)x);
        setY((int)y);
        setHeight(25);
        setWidth((int)w);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        if(getParent().getValue()) {
            getParent().setTwo(false);
            if(!getParent().isOne()) {
                getParent().setOne(true);
                getParent().setAnimate(new Animate(0.2f, 0, 30, Easing.EASE_IN_OUT_BOUNCE));
            }
        } else {
            getParent().setOne(false);
            if(!getParent().isTwo()) {
                getParent().setOne(true);
                getParent().setTwo(true);
                getParent().setAnimate(new Animate(0.2f, 30, 0, Easing.EASE_IN_OUT_BOUNCE));
            }
            getParent().getAnimation1().setAnimation(0, 20);
        }

        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, getParent().getName(), getX(), getY() + getHeight() / 2, 22, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

        NanoVGHelper.getInstance().drawRoundedRect(getX() + getWidth() - 50, getY(), 55, getHeight(), 15, ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary(), 230));

        if(getParent().getValue()) {
            NanoVGHelper.getInstance().drawRoundedRect(getX() + getWidth() - 50 + 6 + getParent().getAnimate().getValue(), getY() + 6, getHeight() - 12, getHeight() - 12, 15, ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1(), 255));
        } else {
            NanoVGHelper.getInstance().drawRoundedRect(getX() + getWidth() - 50 + 6 + getParent().getAnimate().getValue(), getY() + 6, getHeight() - 12, getHeight() - 12, 15, ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary(), 120));
        }
    }

@Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        if(this.mouseInside(mouseX, mouseY)) {
            getParent().setValue(!getParent().getValue());
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}