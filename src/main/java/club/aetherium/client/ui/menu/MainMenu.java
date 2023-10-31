package club.aetherium.client.ui.menu;

import club.aetherium.client.ui.UIScreen;
import club.aetherium.client.ui.component.button.LargeButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiSelectWorld;


/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public class MainMenu extends UIScreen {

    private final LargeButton singleplayer = new LargeButton("Singleplayer");
    private final LargeButton multiplayer = new LargeButton("Multiplayer");

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        this.drawDefaultBackground();

        this.singleplayer.renderElement(mouseX, mouseY);
        this.multiplayer.renderElement(mouseX, mouseY);

        this.mc.fontRendererObj.drawString("(C) Aetherium Development 2023 | Not affiliated with Mojang Studios.", 3, this.height - 12, -1);
    }

    @Override
    public void initGui() {
        this.singleplayer.setX(this.width / 2 - 100).setY(this.height / 2 - 15).setWidth(200).setHeight(17);
        this.multiplayer.setX(this.width / 2 - 100).setY(this.height / 2 + 15).setWidth(200).setHeight(17);
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        if (this.singleplayer.mouseInside(mouseX, mouseY)) { 
            this.mc.displayGuiScreen(new GuiSelectWorld(this.mc.currentScreen));
        } else if (this.multiplayer.mouseInside(mouseX, mouseY)) {
            this.mc.displayGuiScreen(new GuiMultiplayer(this.mc.currentScreen));
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {}
}
