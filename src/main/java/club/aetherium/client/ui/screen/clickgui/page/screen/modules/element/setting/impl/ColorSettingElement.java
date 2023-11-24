package club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.platform.Platform;
import club.aetherium.api.setting.config.ColorSetting;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.PositionUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.SettingElement;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;

/**
 * @author refactoring
 * @date 03-11-2023
 * @project Aetherium_Client
 */
public class ColorSettingElement extends SettingElement<ColorSetting> {
    public ColorSettingElement(ColorSetting parent, float x, float y, float w) {
        super(parent);
        // animations
        getParent().getHueY().setAnimation(getParent().getHueyf(), 20);
        getParent().getSaturationY().setAnimation(getParent().getAlphayf(), 20);

        if(getParent().isOpen()) {
            getParent().getOpenAnim().setAnimation(210, 20);
            getParent().getOpenAnimAlpha().setAnimation(1F, 20);
        } else {
            getParent().getOpenAnim().setAnimation(35, 20);
            getParent().getOpenAnimAlpha().setAnimation(0F, 20);
        }

        getParent().setHeight(getParent().getOpenAnim().getValue());

        setX((int)x);
        setY((int)y);
        setWidth((int)w);
        setHeight(40);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, getParent().getName(), getX(), getY() + 35 / 2, 22, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        NanoVGHelper.getInstance().drawRoundedRect(getX() + getWidth() - 35, getY(), 35, 35, 10, getParent().getValue());

        NanoVG.nvgGlobalAlpha(NanoVGWrapper.getVg(), getParent().getOpenAnimAlpha().getValue());
        renderHSBPane();
        renderHuePane();
        renderAlphaPane();
        NanoVG.nvgGlobalAlpha(NanoVGWrapper.getVg(), 1);
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        if (PositionUtil.isRectHovered(getX() + getWidth() - 35, getY(), 35, 35, mouseX, mouseY) && button == 0) {
            getParent().setOpen(!getParent().isOpen());
        }

        if(PositionUtil.isRectHovered(getX(), getY() + 40, 170, 170, mouseX, mouseY)) {
            getParent().setDraggingHSB(true);
        }

        if(PositionUtil.isRectHovered(getX() + 190, getY() + 40, 40, 170, mouseX, mouseY)) {
            getParent().setDraggingHue(true);
        }

        if(PositionUtil.isRectHovered(getX() + 300 + 60, getY() + 40, 40, 170, mouseX, mouseY)) {
            getParent().setDraggingAlpha(true);
        }
    }

    public void renderHuePane() {
        getParent().getHueAnim().setAnimation(getParent().getHue(), 10);

        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/hueSlider.png"), getX() + 190, getY() + 40, 18, 170, 6);
        NanoVGHelper.getInstance().drawStrokedRound(getX() + 190, getY() + 40, 18, 170, 6, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary());
        NanoVGHelper.getInstance().drawRoundedRect(getX() + 190 - 3, getY() + 40 + getParent().getHueY().getValue() - 30, 25, 25, 15, Color.WHITE);

        if(getParent().isDraggingHue() && getParent().isOpen()) {
            float diffHY = Platform.getMouse().getY() - (getY() + 18);
            getParent().setHueyf(Math.min(180, Math.max(20, diffHY)));
            float hue = mapValueToRange(Math.min(170, Math.max(0, diffHY)), 0, 172, 0, 256);
            getParent().setHue(hue / 256.0f);
            getParent().setValue(Color.getHSBColor(hue / 256.0f, getParent().getSaturationAnim().getValue(), getParent().getBrightnessAnim().getValue()));
        }
    }

    public void renderHSBPane() {
        getParent().getHsbX().setAnimation(getParent().getHsbX1(), 440);
        getParent().getHsbY().setAnimation(getParent().getHsbY1(), 440);
        NanoVGHelper.getInstance().drawHSBBox(getX(), getY() + 40, 170, 170, 10, Color.getHSBColor(getParent().getHueAnim().getValue(), 1, 1));
        NanoVGHelper.getInstance().drawRoundedRect(getX() + getParent().getHsbX().getValue(), getY() + 40  + getParent().getHsbY().getValue(), 15, 15, 10, Color.WHITE);
        NanoVGHelper.getInstance().drawRoundedRect(getX() + 2.5F + getParent().getHsbX().getValue(), getY() + 42.5F + getParent().getHsbY().getValue(), 10, 10, 10, Color.getHSBColor(getParent().getHueAnim().getValue(), getParent().getSaturationAnim().getValue(), getParent().getBrightnessAnim().getValue()));

        if(getParent().isDraggingHSB() && getParent().isOpen()) {
            float diffX = Platform.getMouse().getX() - getX();
            float diffY = Platform.getMouse().getY() - (getY() + 40);
            float scaledSaturation = mapValueToRange(Math.min(170, Math.max(0, diffX)), 0, 170, 0, 256);
            float scaledValue      = mapValueToRange(Math.min(170, Math.max(0, (170 - diffY))), 0, 170, 0, 256);
            float hue = getParent().getHueAnim().getValue();
            getParent().getSaturationAnim().setAnimation(scaledSaturation / 256.0f, 1000);
            getParent().getBrightnessAnim().setAnimation(scaledValue / 256.0f, 1000);
            getParent().setValue(Color.getHSBColor(getParent().getHueAnim().getValue(), scaledSaturation / 256.0f, scaledValue / 256.0f));
            getParent().setHsbX1(Math.min(170 - 7.5F, Math.max(-7.5F, diffX)));
            getParent().setHsbY1(Math.min(170 - 7.5F, Math.max(-7.5F, diffY)));
        }
    }

    public void renderAlphaPane() {
        getParent().getHueAnim().setAnimation(getParent().getHue(), 10);

        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/alpha.png"), getX() + 300+ 60, getY() + 40, 40, 170, 10);
        NanoVGHelper.getInstance().upToDownGradient(getX() + 300 + 60, getY() + 40, 40, 170, 10, new Color(0, 0, 0, 0), Color.getHSBColor(getParent().getHueAnim().getValue(), getParent().getSaturationAnim().getValue(), getParent().getBrightnessAnim().getValue()));
        NanoVGHelper.getInstance().drawRoundedRect(getX() + 311.5F + 60, getY() + 32 + getParent().getSaturationY().getValue(), 15, 15, 10, Color.WHITE);
        NanoVGHelper.getInstance().drawStrokedRound(getX() + 300 + 60, getY() + 40, 40, 170, 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary());
//        NanoVGHelper.getInstance().drawRoundedRect(getX() + 314F + 60, getY() + 34.5F + getParent().getSaturationY().getValue(), 10, 10, 10, Color.getHSBColor(getParent().getHueAnim().getValue(), 1, 1));

        if(getParent().isDraggingAlpha() && getParent().isOpen()) {
            float diffHY = Platform.getMouse().getY() - (getY() + 40);
            getParent().setAlphayf(Math.min(170, Math.max(0, diffHY)));
            int hue = (int)mapValueToRange(Math.min(170, Math.max(0, diffHY)), 0, 172, 0, 256);
            getParent().setAlpha((int)hue);
        }
    }

    public static float mapValueToRange(float value, float fromLow, float fromHigh, float toLow, float toHigh) {
        // First, normalize the input value to the range [0, 1]
        float normalizedValue = (value - fromLow) / (fromHigh - fromLow);

        // Then, scale and shift the normalized value to the target range [toLow, toHigh]
        float mappedValue = normalizedValue * (toHigh - toLow) + toLow;

        // Make sure the mapped value stays within the target range
        if (mappedValue < toLow) {
            mappedValue = toLow;
        } else if (mappedValue > toHigh) {
            mappedValue = toHigh;
        }

        return mappedValue;
    }


    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        getParent().setDraggingAlpha(false);
        getParent().setDraggingHue  (false);
        getParent().setDraggingHSB  (false);
    }
}