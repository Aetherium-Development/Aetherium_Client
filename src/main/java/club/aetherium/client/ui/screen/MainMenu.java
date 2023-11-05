package club.aetherium.client.ui.screen;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.element.BasicButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;

import java.awt.*;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public class MainMenu extends UIScreen {

    private final BasicButton singleplayer = new BasicButton("Singleplayer");
    private final BasicButton multiplayer = new BasicButton("Multiplayer");
    private final BasicButton close = new BasicButton("Close Game");

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/bg.png"), 0, 0, Display.getWidth(), Display.getHeight(), 0);

        this.singleplayer.renderElement(mouseX, mouseY);
        this.multiplayer.renderElement(mouseX, mouseY);
        this.close.renderElement(mouseX, mouseY);

        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Aetherium Client 1.8.9 | v" + AetheriumClient.getVersion(), 5, Display.getHeight() - 5, 20, NanoVG.NVG_ALIGN_BOTTOM | NanoVG.NVG_ALIGN_LEFT, Color.WHITE);
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "© Aetherium Development, 2023 | Not affiliated with Mojang AB", Display.getWidth() + 25, Display.getHeight() - 5, 20, NanoVG.NVG_ALIGN_BOTTOM | NanoVG.NVG_ALIGN_RIGHT, Color.WHITE); // What the fuck is this coords - zslddd
    }

    @Override
    public void initGui() {
        this.singleplayer.setX(Display.getWidth() / 2 - 200).setY(Display.getHeight() / 2 - 15).setWidth(400).setHeight(50);
        this.multiplayer.setX(Display.getWidth() / 2 - 200).setY(Display.getHeight() / 2 + 50).setWidth(400).setHeight(50);
        this.close.setX(Display.getWidth() / 2 - 200).setY(Display.getHeight() / 2 + 115).setWidth(400).setHeight(50);
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        if (this.singleplayer.mouseInside(mouseX, mouseY)) { 
            this.mc.displayGuiScreen(new GuiSelectWorld(this.mc.currentScreen));
        }
        if (this.multiplayer.mouseInside(mouseX, mouseY)) {
            this.mc.displayGuiScreen(new GuiMultiplayer(this.mc.currentScreen));
        }
        if (this.close.mouseInside(mouseX, mouseY)) {
            this.mc.shutdown();
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {}
}
