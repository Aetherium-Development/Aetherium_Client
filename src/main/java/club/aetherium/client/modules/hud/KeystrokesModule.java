package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.client.events.Render2D;
import com.google.common.eventbus.Subscribe;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

import java.awt.*;

/**
 * Keystrokes Module
 *
 * @author zslddd
 * @date 05-11-2023
 * @project Aetherium_Client
 */

/**
 * good luck translating this shit, its basically just me doing no work and ur doing most of the work
 *
 *
 * im still getting credits, right?
 */

@ModuleMetadata(name = "Keystrokes", description = "Display keystrokes on the screen")

public class KeystrokesModule extends Module {

    private static enum KeystrokesMode {
        WASD(
                new Key("W", Keyboard.KEY_W, 21, 1, 18, 18),
                new Key("A", Keyboard.KEY_A, 1, 21, 18, 18),
                new Key("S", Keyboard.KEY_S, 21, 21, 18, 18),
                new Key("D", Keyboard.KEY_D, 41, 21, 18, 18)
        ),
        WASD_MOUSE(
                new Key("W", Keyboard.KEY_W, 21, 1, 18, 18),
                new Key("A", Keyboard.KEY_A, 1, 21, 18, 18),
                new Key("S", Keyboard.KEY_S, 21, 21, 18, 18),
                new Key("D", Keyboard.KEY_D, 41, 21, 18, 18),
                new Key("LMB", -100, 1, 41, 28, 18),
                new Key("RMB", -101, 31, 41, 28, 18)
        );

        private final Key[] keys;
        private int width = 0;
        private int height = 0;

        private KeystrokesMode(Key... keysIn) {
            this.keys = keysIn;

            for (Key key : keys) {
                this.width = Math.max(this.width, key.getX() + key.getWidth());
                this.height = Math.max(this.height, key.getY() + key.getHeight());
            }
        }

        public int getHeight() {
            return height;
        }

        public int getWidth() {
            return width;
        }

        public Key[] getKeys() {
            return keys;
        }
    }

    private static class Key {
        private final String name;
        private final int keyCode;
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        private final int textColor;
        private final int keyColor;

        public Key(String name, int keyCode, int x, int y, int width, int height) {
            this.name = name;
            this.keyCode = keyCode;
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.textColor = new Color(255, 255, 255, 102).getRGB();
            this.keyColor = new Color(0, 0, 0, 102).getRGB();
        }

        public boolean isDown() {
            return keyCode >= 0 ? Keyboard.isKeyDown(keyCode) : (keyCode == -100 ? Mouse.isButtonDown(0) : (keyCode == -101 ? Mouse.isButtonDown(1) : false));
        }

        public int getHeight() {
            return height;
        }

        public String getName() {
            return name;
        }

        public int getWidth() {
            return width;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getTextColor() {
            return textColor;
        }

        public int getKeyColor() {
            return keyColor;
        }
    }

    private KeystrokesMode mode = KeystrokesMode.WASD_MOUSE;

    public void setMode(KeystrokesMode mode) {
        this.mode = mode;
    }

    @Subscribe
    public void onRender2D(Render2D event) {
        GL11.glPushMatrix();

        Minecraft mc = Minecraft.getMinecraft();

        for (Key key : mode.getKeys()) {
            String keyName = key.getName();
            int textWidth = mc.fontRendererObj.getStringWidth(keyName);

            mc.ingameGUI.drawRect(
                    (int) (getBounding().getX() + key.getX()),
                    (int) (getBounding().getY() + key.getY()),
                    (int) (getBounding().getX() + key.getX() + key.getWidth()),
                    (int) (getBounding().getY() + key.getY() + key.getHeight()),
                    key.isDown() ? new Color(255, 255, 255, 102).getRGB() : new Color(0, 0, 0, 102).getRGB()
            );

            mc.fontRendererObj.drawString(
                    keyName,
                    (int) (getBounding().getX() + key.getX() + key.getWidth() / 2 - textWidth / 2),
                    (int) (getBounding().getY() + key.getY() + key.getHeight() / 2 - 4),
                    key.isDown() ? key.getTextColor() : Color.WHITE.getRGB()
            );
        }

        GL11.glPopMatrix();
    }
}
