package club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.platform.Platform;
import club.aetherium.api.setting.config.CellSetting;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.PositionUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Render2D;
import club.aetherium.client.modules.hud.crosshair.CrosshairModule;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.SettingElement;
import com.google.common.eventbus.Subscribe;
import org.lwjgl.input.Mouse;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;

import java.awt.*;

/**
 * @author refactoring
 */
public class CellSettingElement extends SettingElement<CellSetting> {
    public CellSettingElement(CellSetting s, int x, int y, float w) {
        super(s);
        setX(x);
        setY(y);
        setWidth((int)w);
        setHeight(120);
        getParent().setHeight(220);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, getParent().getName(), getX(), getY() + 10, 22, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_MIDDLE, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

        float scaleFactor = 20;

        try {
            for (int row = 0; row < 11; row++) {
                for (int col = 0; col < 11; col++) {
                    drawCell(col, row, scaleFactor);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void drawCell(int col, int row, float scaleFactor) {
        try {
            float cellSize = 1 * scaleFactor;
            float cellSpacing = 0.0f * scaleFactor; // Adjust the spacing as needed

            float cellWidth = cellSize;
            float cellHeight = cellSize;

            float x = ((getX() + getWidth() - 220) + col * (cellWidth + cellSpacing));
            float y = ((getY()) + row * (cellHeight + cellSpacing));

            NanoVGHelper.getInstance().drawRect(x, y, cellWidth, cellHeight, ColorUtil.editAlpha(
                    AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary(),
                    170
            ));
            NanoVGHelper.getInstance().drawStrokedRound(x, y, cellWidth, cellHeight, 0, ColorUtil.editAlpha(
                    AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary(),
                    40
            ));

            if (getParent().getValue()[row][col]) {
                Color color = AetheriumClient.getInstance().getModuleManager().getModule(CrosshairModule.class).getColorSetting("Color").getValue();
                NanoVGHelper.getInstance().drawRect(x, y, cellWidth, cellHeight, color);
            }

            if(PositionUtil.isRectHovered(x, y, cellWidth, cellHeight, Platform.getMouse().getX(), Platform.getMouse().getY())) {
                if(Mouse.isButtonDown(0)) {
                    getParent().getValue()[row][col] = true;
                }

                if(Mouse.isButtonDown(1)) {
                    getParent().getValue()[row][col] = false;
                }

                NanoVGHelper.getInstance().drawRect(x, y, cellWidth, cellHeight,
                        ColorUtil.editAlpha(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground(), 60));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {

    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}
