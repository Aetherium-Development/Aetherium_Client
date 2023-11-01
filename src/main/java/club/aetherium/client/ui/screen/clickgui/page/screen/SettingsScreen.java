package club.aetherium.client.ui.screen.clickgui.page.screen;

import club.aetherium.api.util.impl.render.Window;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.element.ModuleElement;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
public class SettingsScreen extends UIScreen {
    private Window window;
    private final ArrayList<ModuleElement> moduleElements = new ArrayList<>();
    
    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        window = new Window(900, 500);

        moduleElements.clear();

        AtomicInteger multiplier = new AtomicInteger(0);

        AetheriumClient.getInstance().getModuleManager().getModules().forEach(m -> {
            moduleElements.add(new ModuleElement(m, (int) (window.getX() + 80), (int) (window.getY() + 80F + (90F * multiplier.get())), window.getWidth() - 105));
            multiplier.set(multiplier.get() + 1);
        });

        moduleElements.forEach(el -> {
            el.renderElement(mouseX, mouseY);
        });
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        moduleElements.forEach(el -> {
            el.mouseClicked(mouseX, mouseY, button);
        });
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        moduleElements.forEach(el -> {
            el.mouseReleased(mouseX, mouseY);
        });
    }
}