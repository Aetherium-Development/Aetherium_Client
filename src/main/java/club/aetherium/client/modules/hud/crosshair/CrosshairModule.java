package club.aetherium.client.modules.hud.crosshair;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.setting.config.ColorSetting;
import club.aetherium.api.setting.config.FloatSetting;
import club.aetherium.api.setting.config.ModeSetting;
import club.aetherium.client.events.Render2D;
import com.google.common.eventbus.Subscribe;
import org.lwjgl.opengl.Display;

import java.awt.*;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author refactoring
 */
@ModuleMetadata(name = "Crosshair", description = "Customize your crosshair", hud = false)
public class CrosshairModule extends Module {
    public static final CLayoutManager layoutManager = new CLayoutManager();


    public CrosshairModule() {
        addSetting(new ColorSetting("Color", Color.WHITE));
        addSetting(new FloatSetting("Scale", 2f, 0.5f, 5f));
        ArrayList<String> list = new ArrayList<>();
        AtomicInteger i = new AtomicInteger();
        layoutManager.getLayoutList().forEach((booleans -> {
          list.add(String.valueOf(i.get()));
          i.getAndIncrement();
        }));
        addSetting(new ModeSetting("Preset", "0", list));
    }

    @Subscribe
    public void onRender2D(Render2D.Crosshair render2D) {
        render2D.setCanceled(true);

        float scaleFactor = getFloatSetting("Scale").getValue();

        try {
            NanoVGWrapper.startFrame();

            for (int row = 0; row < 11; row++) {
                for (int col = 0; col < 11; col++) {
                    drawCell(col, row, scaleFactor);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            NanoVGWrapper.endFrame();
        }
    }

    private void drawCell(int col, int row, float scaleFactor) {
        try {
            if (getCells()[row][col] && isEnabled()) {
                float cellSize = 1 * scaleFactor;
                float cellSpacing = 0.0f * scaleFactor; // Adjust the spacing as needed

                float cellWidth = cellSize;
                float cellHeight = cellSize;

                float x = (Display.getWidth() / 2 - 5 + col * (cellWidth + cellSpacing));
                float y = (Display.getHeight() / 2 - 5 + row * (cellHeight + cellSpacing));

                Color color = getColorSetting("Color").getValue();
                NanoVGHelper.getInstance().drawRect(x, y, cellWidth, cellHeight, color);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private boolean[][] getCells() {
        return layoutManager.getLayout(Integer.parseInt(getModeSetting("Preset").getValue()));
    }
}
