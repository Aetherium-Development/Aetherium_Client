package club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.setting.config.KeybindSetting;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.SettingElement;
import net.minecraft.client.gui.GuiControls;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
public class KeybindSettingElement extends SettingElement<KeybindSetting> {
    private boolean clashes = false;

    public KeybindSettingElement(KeybindSetting parent, float x, float y, float w) {
        super(parent);
        setX((int) x);
        setY((int) y);
        setHeight(25);
        setWidth((int) w);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        Window window = new Window(900, 500);

        clashes = false;
        String clashingName = checkKeybinds();

        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, getParent().getName(), getX(), getY() + getHeight() / 2, 22, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        Rectangle bounds = new Rectangle(getX() + getWidth() - 152, getY(), 150, getHeight());
        NanoVGHelper.getInstance().drawRoundedRect(bounds.x, bounds.y, bounds.width, bounds.height, 10, ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary(), 230));

        if(getParent().isBinding()) {
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Binding...", bounds.x + bounds.width / 2, bounds.y + bounds.height / 2 + 1, 20, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        } else {
            if(clashes) {
                NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, GameSettings.getKeyDisplayString(getParent().getValue()), bounds.x + bounds.width / 2, bounds.y + bounds.height / 2 + 1, 20, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, Color.RED);
                if(bounds.contains(mouseX, mouseY)) {
                    NanoVGHelper.getInstance().clearScissors();
                    NanoVGHelper.getInstance().drawTooltip(clashingName, mouseX, mouseY);
                    NanoVGHelper.getInstance().scissor(window.getX(), window.getY() + 58, window.getWidth(), window.getHeight() - 58);
                }

            } else {
                NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, GameSettings.getKeyDisplayString(getParent().getValue()), bounds.x + bounds.width / 2, bounds.y + bounds.height / 2 + 1, 20, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_MIDDLE, Color.WHITE);
            }
        }
    }

    public void keyTyped(char typedChar, int keyCode) {
        if(getParent().isBinding()) {
            getParent().setValue(keyCode);
            getParent().setBinding(false);
        }
    }

    public String checkKeybinds() {
        String clashingName = "";

        if (getParent().getValue() != 0) {
            net.minecraft.client.settings.KeyBinding[] var11 = this.mc.gameSettings.keyBindings;
            int var12 = var11.length;

            for (KeyBinding var14 : var11) {
                if (var14.getKeyCode() == this.getParent().getValue()) {
                    clashes = true;
                    clashingName = "Clashes with: " + I18n.format(var14.getKeyDescription(), new Object[0]);
                    break;
                }
            }
        }

        return clashingName;
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {
        if(getParent().isBinding()) {
            getParent().setBinding(false);

        }

        Rectangle bounds = new Rectangle(getX() + getWidth() - 152, getY(), 150, getHeight());

        if(bounds.contains(mouseX, mouseY) && button == 0) {
            getParent().setBinding(true);
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}