package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.ColorSetting;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.api.setting.config.ModeSetting;
import club.aetherium.api.theme.AccentTheme;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.GLUtil;
import club.aetherium.api.util.impl.render.TextRenderer;
import club.aetherium.api.util.impl.render.animation.Animate;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Blur2D;
import club.aetherium.client.events.Render2D;
import com.google.common.eventbus.Subscribe;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.nanovg.NanoVG;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Keystrokes Module
 *
 * @author zslddd
 * @date 05-11-2023
 * @project Aetherium_Client
 */

@ModuleMetadata(name = "Keystrokes", description = "Display the keys you press on the screen")
public class KeystrokesModule extends Module {
    private KeystrokesMode mode = KeystrokesMode.WASD_MOUSE;

    @Override
    public void init() {
//        addSetting(new ColorSetting("Pressed Overlay", new Color(255, 255, 255)));
        ArrayList<String> list = new ArrayList<>();
        for (KeystrokesMode value : KeystrokesMode.values()) {
            list.add(value.toString());
        }
        addSetting(new ModeSetting("Keystrokes Mode", "WASD", list));
        addSetting(new FloatSetting("Fade Duration", 0.1f, 0.1f, 1f));
    }

    private enum KeystrokesMode {
        WASD(
                new Key("W", Keyboard.KEY_W, 42 * 1.4F, 2 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("A", Keyboard.KEY_A, 2 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("S", Keyboard.KEY_S, 42 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("D", Keyboard.KEY_D, 82 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F)
        ),
        WASD_MOUSE(
                new Key("W", Keyboard.KEY_W, 42 * 1.4F, 2 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("A", Keyboard.KEY_A, 2 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("S", Keyboard.KEY_S, 42 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("D", Keyboard.KEY_D, 82 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("LMB", -100, 2 * 1.4F, 82 * 1.4F, (112 / 2) * 1.4F, 36 * 1.4F),
                new Key("RMB", -101, 62 * 1.4F, 82 * 1.4F, (112 / 2) * 1.4F, 36 * 1.4F)
        ),
        WASD_SPACE(
                new Key("W", Keyboard.KEY_W, 42 * 1.4F, 2 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("A", Keyboard.KEY_A, 2 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("S", Keyboard.KEY_S, 42 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("D", Keyboard.KEY_D, 82 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("--------", Keyboard.KEY_SPACE, 2 * 1.4F, 82 * 1.4F, 36 * 4.5F, 36 * 1.4F)
        ),
        WASD_MOUSE_SPACE(
                new Key("W", Keyboard.KEY_W, 42 * 1.4F, 2 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("A", Keyboard.KEY_A, 2 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("S", Keyboard.KEY_S, 42 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("D", Keyboard.KEY_D, 82 * 1.4F, 42 * 1.4F, 36 * 1.4F, 36 * 1.4F),
                new Key("LMB", -100, 2 * 1.4F, 82 * 1.4F, ((float) 112 / 2) * 1.4F, 36 * 1.4F),
                new Key("RMB", -101, 62 * 1.4F, 82 * 1.4F, ((float) 112 / 2) * 1.4F, 36 * 1.4F),
                new Key("--------", Keyboard.KEY_SPACE, 2 * 1.4F, (82 + 40) * 1.4F, 36 * 4.5F, 36 * 1.4F)
        );



        private final Key[] keys;
        private int width = 0;
        private int height = 0;

        private KeystrokesMode(Key... keysIn) {
            this.keys = keysIn;
        }

        public float getTotalWidth() {
            float maxX = 0;
            for (Key key : keys) {
                if (key.x + key.width > maxX) {
                    maxX = key.x + key.width;
                }
            }
            return maxX;
        }

        public float getTotalHeight() {
            float maxY = 0;
            for (Key key : keys) {
                if (key.y + key.height > maxY) {
                    maxY = key.y + key.height;
                }
            }
            return maxY;
        }

        public Key[] getKeys() {
            return keys;
        }
    }

    private static class Key {
        @Getter
        private final String name;
        private final int keyCode;
        @Getter
        private final float x;
        @Getter
        private final float y;
        @Getter
        private final float width;
        @Getter
        private final float height;
        @Getter
        private final Color textColor;
        @Getter
        private final Color keyColor;
        @Getter
        private final SimpleAnimation animate = new SimpleAnimation(0f);

        public Key(String name, int keyCode, float x, float y, float width, float height) {
            this.name = name;
            this.keyCode = keyCode;
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.textColor = new Color(0, 0, 0, 255);
            this.keyColor = new Color(0, 0, 0, 102);
        }

        public boolean isDown() {
            return keyCode >= 0 ? Keyboard.isKeyDown(keyCode) : (keyCode == -100 ? Mouse.isButtonDown(0) : (keyCode == -101 ? Mouse.isButtonDown(1) : false));
        }

    }

    public void setMode(KeystrokesMode mode) {
        this.mode = mode;
    }

    @Subscribe
    public void onRender2D(Render2D event) {
        if(!isEnabled()) return;

        try {
            Minecraft mc = Minecraft.getMinecraft();

            getBounding().setW(mode.getTotalWidth());
            getBounding().setH(mode.getTotalHeight());

            for (Key key : mode.getKeys()) {
                String keyName = key.getName();
                NanoVGWrapper.startFrame();

                String mode = AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue();

                if (mode.equals("Gradient")) {
                    NanoVGHelper.getInstance().drawString(
                            FontStorage.MEDIUM,
                            keyName,
                            (int) (getBounding().getX() + key.getX() + key.getWidth() / 2),
                            (int) (getBounding().getY() + key.getY() + key.getHeight() / 2) + 1,
                            25,
                            NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_CENTER,
                            ColorUtil.transition(Color.BLACK,Color.WHITE,  key.getAnimate().getValue())
                    );
                } else if (mode.equals("Vanilla")) {
                    NanoVGHelper.getInstance().drawString(
                            FontStorage.MC_REG,
                            keyName,
                            (int) (getBounding().getX() + key.getX() + key.getWidth() / 2),
                            (int) (getBounding().getY() + key.getY() + key.getHeight() / 2) + 1,
                            25,
                            NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_CENTER,
                            ColorUtil.transition(Color.BLACK,Color.WHITE,  key.getAnimate().getValue())
                    );
                }

                NanoVGWrapper.endFrame();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe
    public void onBlur(Blur2D event) {
        if(!isEnabled()) return;

        mode = KeystrokesMode.valueOf(getModeSetting("Keystrokes Mode").getValue());

        try {
            for (Key key : mode.getKeys()) {
                float scaleFactor = 1;
                getBounding().setW(mode.getTotalWidth());
                getBounding().setH(mode.getTotalHeight());

                int x = (int) ((getBounding().getX() + key.getX()) / scaleFactor);
                int y = (int) ((getBounding().getY() + key.getY()) / scaleFactor);
                int width = (int) (key.getWidth() / scaleFactor);
                int height = (int) (key.getHeight() / scaleFactor);

                if(key.isDown()) {
                    key.getAnimate().setAnimation(1.0f, 20);
                } else {
                    key.getAnimate().setAnimation(0f, 20);
                }
                NanoVGWrapper.startFrame();
                String mode = AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue();

                if (mode.equals("Gradient")) {
                    AccentTheme theme = AetheriumClient.getInstance().getThemeManager().getAccentTheme();
                    NanoVGHelper.getInstance().drawRoundedGradient(x, y, width, height, 10,
                            ColorUtil.transition(theme.getColor1(), theme.getColor2(), key.getAnimate().getValue()),
                            ColorUtil.transition(theme.getColor2(), theme.getColor1(), key.getAnimate().getValue()));
                } else if (mode.equals("Vanilla")) {
                    NanoVGHelper.getInstance().drawRect(x, y, width, height,
                            ColorUtil.transition(new Color(255, 255, 255, 120), new Color(0, 0, 0, 120), key.getAnimate().getValue()));
                }

                NanoVGWrapper.endFrame();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
