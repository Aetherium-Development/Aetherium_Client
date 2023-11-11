package club.aetherium.client.ui.screen.modmenu;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.component.abstraction.AbstractComponent;
import club.aetherium.client.ui.framework.component.layout.GridBuilder;
import club.aetherium.client.ui.screen.modmenu.category.CategoryEnum;
import club.aetherium.client.ui.screen.modmenu.component.NavComponent;
import lombok.Getter;
import lombok.Setter;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;

/**
 * @author refactoring
 * @date 10-11-2023
 * @project aether
 */
@Getter @Setter
public class ModMenu extends UIScreen {
    @Getter private static final ModMenu instance = new ModMenu();


    private final ArrayList<NavComponent> navComponents = new ArrayList<>();

    private GridBuilder gridBuilder = new GridBuilder(200, 200, 20, 5);
    private Window window = new Window(0, 0);
    private CategoryEnum page = CategoryEnum.HOME;

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        window = new Window(0, 0);

        navComponents.clear();

        int multiplier = 0;

        // stupid way to do this, but it works
        for (int i = 0; i < CategoryEnum.values().length; i++) {
            navComponents.add(new NavComponent(CategoryEnum.values()[i], window.getX() + 10, window.getY() + 220 + (multiplier * 60), 50, 50));
            multiplier++;
        }

        // background
        NanoVGHelper.getInstance().drawRoundedRect(window.getX(), window.getY(), window.getWidth(), window.getHeight(), 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary());
        NanoVGHelper.getInstance().drawRoundedRect(window.getX(), window.getY(), 70, window.getHeight(), 12, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary());

        // branding
        NanoVGHelper.getInstance().drawString(FontStorage.SEMI_BOLD, "A", window.getX() + 10, window.getY() + 10, 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());


        navComponents.forEach(navComponent -> navComponent.render(mouseX, mouseY));
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        navComponents.forEach(navComponent -> {
            try {
                navComponent.mouseClicked((int) mouseX, (int) mouseY, button);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}