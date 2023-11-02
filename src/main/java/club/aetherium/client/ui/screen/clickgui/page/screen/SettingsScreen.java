package club.aetherium.client.ui.screen.clickgui.page.screen;

import club.aetherium.api.module.Module;
import club.aetherium.api.setting.config.BooleanSetting;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.element.ModuleElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.element.setting.SettingElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.element.setting.impl.BooleanSettingElement;
import lombok.Setter;
import org.lwjgl.input.Mouse;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
@Setter
public class SettingsScreen extends UIScreen {
    private Window window;
    private final ArrayList<ModuleElement> moduleElements = new ArrayList<>();
    private final ArrayList<SettingElement<?>> settingElements = new ArrayList<>();

    private float scroll = 0.0f;
    private final SimpleAnimation scrollAnimation = new SimpleAnimation(0);

    private Module selectedModule;

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        window = new Window(900, 500);
        int wheel = Mouse.getDWheel();

        moduleElements.clear();
        settingElements.clear();

        if(selectedModule != null) {
            selectedModule.getSettings().forEach(s -> {
                if(s instanceof BooleanSetting) {
                    settingElements.add(new BooleanSettingElement((BooleanSetting) s, (int) (window.getX() + 80), (int) (window.getY() + 75F), window.getWidth() - 105));
                }
            });

            settingElements.forEach(el -> {
                el.renderElement(mouseX, mouseY);
            });
        } else {
            AtomicInteger multiplier = new AtomicInteger(0);

            AetheriumClient.getInstance().getModuleManager().getModules().forEach(m -> {
                moduleElements.add(new ModuleElement(m, (int) (window.getX() + 80), (int) (window.getY() + 80F + (90F * multiplier.get())), window.getWidth() - 105));
                multiplier.set(multiplier.get() + 1);
            });

            if (wheel < 0) {
                scroll -= 30;
            } else if (wheel > 0) {
                scroll += 30;
            }

            float totalScroll = (moduleElements.size() - 4.63F) * 90 * -1;

            if (scroll < totalScroll) {
                scroll = totalScroll;
            }

            if (scroll > 0) {
                scroll = 0;
            }

            scrollAnimation.setAnimation(scroll, 20);

            moduleElements.forEach(el -> {
                el.setY(el.getY() + (int)scrollAnimation.getValue());
                el.renderElement(mouseX, mouseY);
            });
        }
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        if(selectedModule != null) {
            settingElements.forEach(el -> {
                el.mouseClicked(mouseX, mouseY, button);
            });
        } else {
            moduleElements.forEach(el -> {
                el.mouseClicked(mouseX, mouseY, button);
            });
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        if(selectedModule != null) {
            settingElements.forEach(el -> {
                el.mouseReleased(mouseX, mouseY);
            });
        } else {
            moduleElements.forEach(el -> {
                el.mouseReleased(mouseX, mouseY);
            });
        }
    }
}