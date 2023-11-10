package club.aetherium.client.ui.screen;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.shader.BlurShader;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.element.BasicButton;
import club.aetherium.client.ui.screen.account.AccountsScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

import java.awt.*;

/**
 * @author zsld & refactoring (tee hee hee)
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public class MainMenu extends UIScreen {

    private final BasicButton singleplayer = new BasicButton("Singleplayer");
    private final BasicButton multiplayer = new BasicButton("Multiplayer");
    private final BasicButton options = new BasicButton("Options");
    private final BasicButton close = new BasicButton("x");
    private final BasicButton acc = new BasicButton("a");

    public MainMenu() {
        if(AetheriumClient.getInstance() != null && AetheriumClient.getInstance().getAccountManager().getPrevious() == null) {
            Minecraft.getMinecraft().displayGuiScreen(new AccountsScreen());
        }
    }

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/bg.png"), 0, 0, Display.getWidth(), Display.getHeight(), 0);

        this.singleplayer.renderElement(mouseX, mouseY);
        this.multiplayer.renderElement(mouseX, mouseY);
        this.options.renderElement(mouseX, mouseY);
        this.close.renderElement(mouseX, mouseY);
        this.acc.renderElement(mouseX, mouseY);

        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Aetherium Client 1.8.9 | v" + AetheriumClient.getVersion(), 5, Display.getHeight() - 5, 20, NanoVG.NVG_ALIGN_BOTTOM | NanoVG.NVG_ALIGN_LEFT, Color.WHITE);
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "© Aetherium Development, 2023 | Not affiliated with Mojang AB", Display.getWidth() + 25, Display.getHeight() - 5, 20, NanoVG.NVG_ALIGN_BOTTOM | NanoVG.NVG_ALIGN_RIGHT, Color.WHITE); // What the fuck is this coords - zslddd
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/logo.png"), Display.getWidth() / 2 - 100, Display.getHeight() / 2 - 175 - 40, 200, 169, 0);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public void initGui() {
        this.singleplayer.setX(Display.getWidth() / 2 - 200).setY(Display.getHeight() / 2 - 15).setWidth(400).setHeight(50);
        this.multiplayer.setX(Display.getWidth() / 2 - 200).setY(Display.getHeight() / 2 + 50).setWidth(400).setHeight(50);
        this.options.setX(Display.getWidth() / 2 - 200).setY(Display.getHeight() / 2 + 115).setWidth(400).setHeight(50);
        this.close.setX(Display.getWidth() - 55).setY(5).setWidth(50).setHeight(50);
        this.acc.setX(Display.getWidth() - 110).setY(5).setWidth(50).setHeight(50);
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        if (this.singleplayer.mouseInside(mouseX, mouseY)) { 
            this.mc.displayGuiScreen(new GuiSelectWorld(this.mc.currentScreen));
        }
        if (this.multiplayer.mouseInside(mouseX, mouseY)) {
            this.mc.displayGuiScreen(new GuiMultiplayer(this.mc.currentScreen));
        }
        if (this.options.mouseInside(mouseX, mouseY)) {
            this.mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings));
        }
        if (this.close.mouseInside(mouseX, mouseY)) {
            this.mc.shutdown();
        }
        if(this.acc.mouseInside(mouseX, mouseY)) {
            Minecraft.getMinecraft().displayGuiScreen(new AccountsScreen());
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {}
}
