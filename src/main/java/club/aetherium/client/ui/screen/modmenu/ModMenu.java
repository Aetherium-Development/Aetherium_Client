package club.aetherium.client.ui.screen.modmenu;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.component.abstraction.AbstractComponent;
import club.aetherium.client.ui.framework.component.layout.GridBuilder;

import java.awt.*;
import java.util.ArrayList;

/**
 * @author refactoring
 * @date 10-11-2023
 * @project aether
 */
public class ModMenu extends UIScreen {
    private final ArrayList<AbstractComponent> components = new ArrayList<>();
    private GridBuilder gridBuilder = new GridBuilder(200, 200, 20, 5);

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        gridBuilder = new GridBuilder(200, 200, 20, 5);

        AetheriumClient.getInstance().getModuleManager().getModules().forEach(module -> {
            NanoVGHelper.getInstance().drawRoundedRect(gridBuilder.getOffsetX(), gridBuilder.getOffsetY(), 200, 200, 20, Color.WHITE);

            gridBuilder.increment();
        });
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {

    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}