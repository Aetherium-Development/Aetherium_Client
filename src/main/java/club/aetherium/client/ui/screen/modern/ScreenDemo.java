package club.aetherium.client.ui.screen.modern;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.particle.SnowfallParticles;
import club.aetherium.client.ui.screen.clickgui.page.screen.modules.element.setting.impl.ColorSettingElement;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import org.apache.commons.lang3.RandomUtils;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author refactoring
 */
public class ScreenDemo extends GuiScreen {
    @Override
    public void drawScreen(int p_73863_0_, int mouseX, float mouseY) {
        this.drawDefaultBackground();
    }
}
