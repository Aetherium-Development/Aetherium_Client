package club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.setting.config.CellSetting;
import club.aetherium.api.setting.config.CrosshairPreviewSetting;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.modules.hud.crosshair.CrosshairModule;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.SettingElement;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.Display;

import java.awt.*;

/**
 * @author refactoring
 */
public class CrosshairPreviewElement extends SettingElement<CrosshairPreviewSetting> {
    public CrosshairPreviewElement(CrosshairPreviewSetting s, int x, int y, float w) {
        super(s);
        setX(x);
        setY(y);
        setWidth((int)w);
        setHeight(180);
        getParent().setHeight(180);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/previews/preview.png"), getX(), getY(), 260, getHeight(), 10);
        float scaleFactor = AetheriumClient.getInstance().getModuleManager().getModule(CrosshairModule.class).getFloatSetting("Scale").getValue() * 2;

        try {
            for (int row = 0; row < 11; row++) {
                for (int col = 0; col < 11; col++) {
                    try {
                        if (AetheriumClient.getInstance().getModuleManager().getModule(CrosshairModule.class).getCells()[row][col]) {
                            float cellSize = 1 * scaleFactor;
                            float cellSpacing = 0.0f * scaleFactor; // Adjust the spacing as needed

                            float cellWidth = cellSize;
                            float cellHeight = cellSize;

                            int numRows = AetheriumClient.getInstance().getModuleManager().getModule(CrosshairModule.class).getCells().length;    // Total number of rows in the grid
                            int numCols = AetheriumClient.getInstance().getModuleManager().getModule(CrosshairModule.class).getCells()[0].length; // Total number of columns in the grid

                            float totalWidth = numCols * (cellWidth + cellSpacing) - cellSpacing;
                            float totalHeight = numRows * (cellHeight + cellSpacing) - cellSpacing;

                            float x = (getX() + 260 / 2) - totalWidth / 2 + col * (cellWidth + cellSpacing);
                            float y = ((getY()) + getHeight() / 2) - totalHeight / 2 + row * (cellHeight + cellSpacing);

                            Color color = AetheriumClient.getInstance().getModuleManager().getModule(CrosshairModule.class).getColorSetting("Color").getValue();
                            NanoVGHelper.getInstance().drawRect(x, y, cellWidth, cellHeight, color);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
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
