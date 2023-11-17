package club.aetherium.client.ui.screen.clickgui.page.screen.themes;

import club.aetherium.api.theme.AccentTheme;
import club.aetherium.api.theme.PrimaryTheme;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.themes.elements.AccentThemeElement;
import club.aetherium.client.ui.screen.clickgui.page.screen.themes.elements.PrimaryThemeElement;
import lombok.Setter;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author refactoring
 * @date 04-11-2023
 * @project Aetherium_Client
 */
@Setter
public class ThemesScreen extends UIScreen {
    private ArrayList<PrimaryThemeElement> primaryThemeElements = new ArrayList<>();
    private ArrayList<AccentThemeElement> accentThemeElements = new ArrayList<>();
    private Window window;

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        window = new Window(900, 500);
        primaryThemeElements.clear();
        accentThemeElements.clear();

        int multiplierX = 0;
        int multiplierY = 0;

        for (PrimaryTheme value : PrimaryTheme.values()) {
            primaryThemeElements.add(new PrimaryThemeElement(value, window.getX() + 90F + (multiplierX * 170), window.getY() + 80F + (multiplierY * 120)));
            multiplierX++;
            if (multiplierX >= 5) {
                multiplierX = 0;
                multiplierY++;
            }
        }

        int multiplierX2 = 0;
        int multiplierY2 = 0;

        for (AccentTheme value : AetheriumClient.getInstance().getThemeManager().getAccents().values()) {
            accentThemeElements.add(new AccentThemeElement(value, window.getX() + 90F + (multiplierX2 * 150), window.getY() + 200F + (multiplierY2 * 80)));
            multiplierX2++;
            if (multiplierX2 >= 5) {
                multiplierX2 = 0;
                multiplierY2++;
            }
        }


        primaryThemeElements.forEach((f) -> {
            f.renderElement(mouseX, mouseY);
        });

        accentThemeElements.forEach((f) -> {
            f.renderElement(mouseX, mouseY);
        });
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        primaryThemeElements.forEach((f) -> {
            f.mouseClicked(mouseX, mouseY, button);
        });
        accentThemeElements.forEach((f) -> {
            f.mouseClicked(mouseX, mouseY, button);
        });
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}