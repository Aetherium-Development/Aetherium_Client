package club.aetherium.client.ui.screen;

import club.aetherium.api.module.pos.BoundedRectangle;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.api.particle.SnowfallParticles;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.UnityParticleSystem;
import club.aetherium.api.util.impl.render.shader.BlurShader;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.element.BasicButton;
import club.aetherium.client.ui.screen.account.AccountsScreen;
import club.aetherium.client.ui.screen.aetheriumaccount.AetheriumAccountsScreen;
import club.aetherium.client.ui.screen.altmanager.ScreenAltManager;
import club.aetherium.client.ui.screen.modern.ScreenDemo;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.*;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.ResourceLocation;
import org.cef.CefApp;
import org.cef.CefClient;
import org.cef.CefSettings;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefBrowserOsrLwjgl;
import org.cef.browser.CefRendererLwjgl;
import org.cef.handler.CefAppHandlerAdapter;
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
    private SnowfallParticles particles;

    private final BasicButton singleplayer = new BasicButton("Singleplayer");
    private final BasicButton multiplayer = new BasicButton("Multiplayer");
    private final BasicButton options = new BasicButton("Options");
    private final BasicButton close = new BasicButton("x");
    private final BasicButton acc = new BasicButton("a");
    private final BasicButton aetheriumacc = new BasicButton("A");
    private final BoundedRectangle rect = new BoundedRectangle(20, 20, 200, 200);


    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        if(AetheriumClient.getInstance() != null && AetheriumClient.getInstance().getAccountManager().getPrevious() == null) {
            AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.WARNING, "No accounts found", "Please create an account"));
            Minecraft.getMinecraft().displayGuiScreen(new AccountsScreen());
        }

        AetheriumClient.getInstance().getParticles().setWIDTH(Display.getWidth());
        AetheriumClient.getInstance().getParticles().setHEIGHT(Display.getHeight());

        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/bg.png"), 0, 0, Display.getWidth(), Display.getHeight(), 0);

        AetheriumClient.getInstance().getParticles().render();

        this.singleplayer.renderElement(mouseX, mouseY);
        this.multiplayer.renderElement(mouseX, mouseY);
        this.options.renderElement(mouseX, mouseY);
        this.close.renderElement(mouseX, mouseY);
        this.acc.renderElement(mouseX, mouseY);
        //this.aetheriumacc.renderElement(mouseX, mouseY);

        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Aetherium Client v" + AetheriumClient.getVersion(), 5, Display.getHeight() - 5, 15, NanoVG.NVG_ALIGN_BOTTOM | NanoVG.NVG_ALIGN_LEFT, Color.WHITE);
        NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, "Not affiliated with Mojang AB", Display.getWidth(), Display.getHeight() - 5, 15, NanoVG.NVG_ALIGN_BOTTOM | NanoVG.NVG_ALIGN_RIGHT, Color.WHITE); // What the fuck is this coords - zslddd
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/logo.png"), Display.getWidth() / 2 - 100, Display.getHeight() / 2 - 175 - 40, 200, 169, 0);

        rect.setH(AetheriumClient.getInstance().getChangeLog().size() * 30);
        final int[] i = {0};
        NanoVGHelper.getInstance().drawRoundedRect(rect.getX(), rect.getY(), rect.getW(), rect.getH(), 10, new Color(0, 0, 0, 120));

        AetheriumClient.getInstance().getChangeLog().forEach((changeLog) -> {
            NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, changeLog, rect.getX() + 10, rect.getY() + 10 + (i[0] * 26), 24, NanoVGHelper.Alignment.LT, Color.WHITE);
            if(rect.getW() < NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 24, changeLog) + 40) {
                rect.setW(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 24, changeLog) + 40);
            }
            i[0]++;
        });
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public void initGui() {
        if(AetheriumClient.getInstance() != null && !AetheriumClient.getInstance().isHasSentNoServicesNotification() && AetheriumClient.getInstance().getConnection().isOpen()) {
            AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.WARNING, "Failed to connect to services.", "Some features may not be available."));
            AetheriumClient.getInstance().setHasSentNoServicesNotification(true);
        }

        this.singleplayer.setX(Display.getWidth() / 2 - 200).setY(Display.getHeight() / 2 - 15).setWidth(400).setHeight(50);
        this.multiplayer.setX(Display.getWidth() / 2 - 200).setY(Display.getHeight() / 2 + 50).setWidth(400).setHeight(50);
        this.options.setX(Display.getWidth() / 2 - 200).setY(Display.getHeight() / 2 + 115).setWidth(400).setHeight(50);
        this.close.setX(Display.getWidth() - 55).setY(5).setWidth(50).setHeight(50);
        this.acc.setX(Display.getWidth() - 110).setY(5).setWidth(50).setHeight(50);
        this.aetheriumacc.setX(Display.getWidth() - 165).setY(5).setWidth(50).setHeight(50);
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
        if(this.aetheriumacc.mouseInside(mouseX, mouseY)) {
            Minecraft.getMinecraft().displayGuiScreen(new ScreenDemo());
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {}
}
