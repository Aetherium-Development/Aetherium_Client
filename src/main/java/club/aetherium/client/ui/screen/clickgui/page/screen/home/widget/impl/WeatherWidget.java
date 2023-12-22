package club.aetherium.client.ui.screen.clickgui.page.screen.home.widget.impl;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.WeatherUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.screen.clickgui.page.screen.home.widget.Widget;
import lombok.AllArgsConstructor;
import net.minecraft.client.Minecraft;
import org.lwjgl.nanovg.NanoVG;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author refactoring
 * @date 09-11-2023
 * @project aetherium.client
 */
public class WeatherWidget extends Widget {
    private String temp;
    private String wind;
    private boolean fetching = true;

    public WeatherWidget(float x, float y) {
        setX((int)x);
        setY((int)y);
        setWidth(200);
        setHeight(200);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        setWidth((int)NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 30, "Welcome back, " + Minecraft.getMinecraft().getSession().getUsername() + "!   ") + 20);

        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm a");
        Date currentTime = new Date();
        NanoVGHelper.getInstance().drawRoundedRect(getX(), getY(), getWidth(), getHeight(), 12, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary());
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Welcome back, " + Minecraft.getMinecraft().getSession().getUsername() + "!", getX() + 20, getY() + 20, 30, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, sdf.format(currentTime), getX() + 20, getY() + 60, 35, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

        if((temp == null || wind == null)) {
            wind = WeatherUtil.getWindSpeed();
            temp = WeatherUtil.getTemperature();
        }

        if(wind != null) {
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, temp, getX() + 20, getY() + 60 + 80, 27, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, wind + " winds", getX() + 20, getY() + 90 + 80, 27, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        } else {
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Loading", getX(), getY(), 27, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        }
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {

    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}