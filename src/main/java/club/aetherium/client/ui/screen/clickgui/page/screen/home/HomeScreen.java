package club.aetherium.client.ui.screen.clickgui.page.screen.home;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.Window;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.screen.clickgui.page.screen.home.widget.impl.WeatherWidget;
import de.labystudio.spotifyapi.SpotifyAPI;

/**
 * @author refactoring
 * @date 09-11-2023
 * @project aetherium.client
 */
public class HomeScreen extends UIScreen {
    private Window window = new Window(900, 500);;

    private WeatherWidget weatherWidget = new WeatherWidget(window.getX() + 10, window.getY() + 10);
    private SpotifyAPI spotify = AetheriumClient.getInstance().getSpotify();

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        window = new Window(900, 500);
        weatherWidget.setX((int) window.getX() + 80);
        weatherWidget.setY((int) window.getY() + 60);
        weatherWidget.renderElement(mouseX, mouseY);
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {

    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}