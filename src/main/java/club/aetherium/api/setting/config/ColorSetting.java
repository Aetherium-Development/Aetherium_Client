package club.aetherium.api.setting.config;

import club.aetherium.api.setting.Setting;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import lombok.Getter;
import lombok.Setter;

import java.awt.*;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class ColorSetting extends Setting<Color> {
    private boolean open, draggingHSB, draggingHue, draggingAlpha;

    private float hue;
    private float alpha = 255;

    private float hsbX1, hsbY1;

    private SimpleAnimation hueAnim = new SimpleAnimation(0), saturationAnim = new SimpleAnimation(0), brightnessAnim = new SimpleAnimation(0);
    private SimpleAnimation hueY = new SimpleAnimation(0), saturationY = new SimpleAnimation(0), brightnessY = new SimpleAnimation(0);
    private float hueyf, alphayf;

    private SimpleAnimation hsbX = new SimpleAnimation(0), hsbY = new SimpleAnimation(0);

    private SimpleAnimation openAnim = new SimpleAnimation(0);
    private SimpleAnimation openAnimAlpha = new SimpleAnimation(0);

    private boolean chroma;

    public ColorSetting(String name, Color value) {
        super(name, value);
    }

    @Override
    public Color getValue() {
        return ColorUtil.editAlpha(super.getValue(), (int)alpha);
    }
}