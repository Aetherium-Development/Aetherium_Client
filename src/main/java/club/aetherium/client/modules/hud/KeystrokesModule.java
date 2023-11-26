package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.setting.config.ColorSetting;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.GLUtil;
import club.aetherium.api.util.impl.render.TextRenderer;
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

/**
 * Keystrokes Module
 *
 * @author zslddd
 * @date 05-11-2023
 * @project Aetherium_Client
 */

@ModuleMetadata(name = "Keystrokes", description = "Display the keys you press on the screen")
public class KeystrokesModule extends Module {

    @Override
    public void init() {
        addSetting(new ColorSetting("Pressed Overlay", new Color(255, 255, 255)));
    }

    private static enum KeystrokesMode {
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
                new Key("━━━━━━━", Keyboard.KEY_SPACE, 2 * 1.4F, 82 * 1.4F, 36 * 1.4F, 36 * 1.4F)
        );;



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
        private final SimpleAnimation animation[] = {
                new SimpleAnimation(0),
                new SimpleAnimation(0),
                new SimpleAnimation(0)};
        private final SimpleAnimation animations[] = {
                new SimpleAnimation(0),
                new SimpleAnimation(0),
                new SimpleAnimation(0)};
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

    private KeystrokesMode mode = KeystrokesMode.WASD_MOUSE;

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

                float centerX = getBounding().getX() + key.getX() + key.getWidth() / 2;
                float centerY = getBounding().getY() + key.getY() + key.getHeight() / 2;
                String mode = AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue();

                if (mode.equals("Gradient")) {
                    NanoVGHelper.getInstance().drawRoundedRect(
                            (int) (centerX - key.animation[0].getValue() / 2),
                            (int) (centerY - key.animation[1].getValue() / 2),
                            (int) (key.animation[0].getValue()),
                            (int) (key.animation[1].getValue()),
                            10,
                            ColorUtil.editAlpha(getColorSetting("Pressed Overlay").getValue(), 120)
                    );
                } else if (mode.equals("Vanilla")) {
                    NanoVGHelper.getInstance().drawRect(
                            (int) (centerX - key.animation[0].getValue() / 2),
                            (int) (centerY - key.animation[1].getValue() / 2),
                            (int) (key.animation[0].getValue()),
                            (int) (key.animation[1].getValue()),
                            ColorUtil.editAlpha(getColorSetting("Pressed Overlay").getValue(), 120)
                    );
                }


                if (mode.equals("Gradient")) {
                    NanoVGHelper.getInstance().drawString(
                            FontStorage.MEDIUM,
                            keyName,
                            (int) (getBounding().getX() + key.getX() + key.getWidth() / 2),
                            (int) (getBounding().getY() + key.getY() + key.getHeight() / 2) + 1,
                            25,
                            NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_CENTER,
                            Color.WHITE
                    );
                } else if (mode.equals("Vanilla")) {
                    NanoVGHelper.getInstance().drawString(
                            FontStorage.MC_REG,
                            keyName,
                            (int) (getBounding().getX() + key.getX() + key.getWidth() / 2),
                            (int) (getBounding().getY() + key.getY() + key.getHeight() / 2) + 1,
                            25,
                            NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_CENTER,
                            Color.WHITE
                    );
                }

                NanoVGWrapper.endFrame();

                if(key.isDown()) {
                    key.animation[0].setAnimation(key.getWidth(), 20);
                    key.animation[1].setAnimation(key.getHeight(), 20);
                    key.animation[2].setAnimation(1, 28);
                } else {
                    key.animation[0].setAnimation(0, 20);
                    key.animation[1].setAnimation(0, 20);
                    key.animation[2].setAnimation(0, 10);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe
    public void onBlur(Blur2D event) {
        if(!isEnabled()) return;

        try {
            for (Key key : mode.getKeys()) {
                float scaleFactor = 1;
                getBounding().setW(mode.getTotalWidth());
                getBounding().setH(mode.getTotalHeight());

                int x = (int) ((getBounding().getX() + key.getX()) / scaleFactor);
                int y = (int) ((getBounding().getY() + key.getY()) / scaleFactor);
                int width = (int) (key.getWidth() / scaleFactor);
                int height = (int) (key.getHeight() / scaleFactor);

                NanoVGWrapper.startFrame();
                String mode = AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue();

                if (mode.equals("Gradient")) {
                    NanoVGHelper.getInstance().upToDownGradient(x, y, width, height, 10, AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1(), AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor2());
                } else if (mode.equals("Vanilla")) {
                    NanoVGHelper.getInstance().drawRect(x, y, width, height, new Color(0, 0, 0, 60));
                }

                NanoVGWrapper.endFrame();
//                GlStateManager.pushMatrix();
//                ScaledResolution window = new ScaledResolution(mc);
//                GlStateManager.scale(1.0 / window.getScaleFactor(), 1.0 / window.getScaleFactor(), 1.0);
//                Gui.drawRect(x, y, x + width, y + height, AetheriumClient.getInstance().getSettings().getColorSetting("Mods Background").getValue().getRGB());
//                GlStateManager.popMatrix();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
