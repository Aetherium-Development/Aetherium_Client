package club.aetherium.client.ui.screen.clickgui.page.screen.settings;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.setting.Setting;
import club.aetherium.api.setting.config.*;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.font.IconHelper;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.SettingElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl.*;
import org.lwjgl.input.Mouse;
import org.lwjgl.nanovg.NanoVG;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author refactoring
 * @date 12-11-2023
 * @project aether
 */
public class SettingsScreen extends UIScreen {
    private final ArrayList<SettingElement<?>> settingElements = new ArrayList<>();
    private float scroll2 = 0.0f;
    private final SimpleAnimation scrollAnimation2 = new SimpleAnimation(0);
    private Window window;

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        settingElements.clear();
        window = new Window(0, 0);
        int wheel = Mouse.getDWheel();
            AtomicInteger multiplier = new AtomicInteger(0);
            final Setting<?>[] settingElement = {null};

            AetheriumClient.getInstance().getSettings().getSettings().values().forEach(s -> {
                if(s instanceof BooleanSetting) {
                    settingElements.add(new BooleanSettingElement((BooleanSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 75F) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof ColorSetting) {
                    settingElements.add(new ColorSettingElement((ColorSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 75F) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof FloatSetting) {
                    settingElements.add(new FloatSettingElement((FloatSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 75F) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof KeybindSetting) {
                    settingElements.add(new KeybindSettingElement((KeybindSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 75F) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                } else if(s instanceof ModeSetting) {
                    settingElements.add(new ModeSettingElement((ModeSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 75F) + multiplier.get(), window.getWidth() - 105));
                    multiplier.set((int) (multiplier.get() + s.getHeight()) + 15);
                }

                settingElement[0] = s;
            });

            if (wheel < 0) {
                scroll2 -= 15;
            } else if (wheel > 0) {
                scroll2 += 15;
            }

            float totalScroll = ((window.getHeight() - 70f) - multiplier.get());


            if (scroll2 < totalScroll) {
                scroll2 = totalScroll;
            }

            if (scroll2 > 0) {
                scroll2 = 0;
            }

            scrollAnimation2.setAnimation(scroll2, 20);


            settingElements.forEach(el -> {
                el.setY((int) (el.getY() + scrollAnimation2.getValue()));
                el.renderElement(mouseX, mouseY);
            });
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        settingElements.forEach(el -> {
            el.mouseClicked(mouseX, mouseY, button);
        });
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        settingElements.forEach(el -> {
            el.mouseReleased(mouseX, mouseY);
        });
    }
}