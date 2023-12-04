package club.aetherium.client.ui.screen;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.render.shader.BlurShader;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.element.BasicButton;
import club.aetherium.client.ui.screen.account.AccountsScreen;
import club.aetherium.client.ui.screen.aetheriumaccount.AetheriumAccountsScreen;
import club.aetherium.client.ui.screen.modern.ScreenDemo;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiSelectWorld;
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

    private final BasicButton singleplayer = new BasicButton("Singleplayer");
    private final BasicButton multiplayer = new BasicButton("Multiplayer");
    private final BasicButton options = new BasicButton("Options");
    private final BasicButton close = new BasicButton("x");
    private final BasicButton acc = new BasicButton("a");
    private final BasicButton aetheriumacc = new BasicButton("A");
//    private final CefApp     cefApp_;
//    private final CefClient  client_;

//    private CefBrowserOsrLwjgl cefBrowser;

    public MainMenu() {
//
//        CefApp.addAppHandler(new CefAppHandlerAdapter(null) {
//            @Override
//            public void stateHasChanged(org.cef.CefApp.CefAppState state) {
//                // Shutdown the app if the native CEF part is terminated
//                if (state == CefApp.CefAppState.TERMINATED){
//                    // calling System.exit(0) appears to be causing assert errors,
//                    // as its firing before all of the CEF objects shutdown.
//                    //System.exit(0);
//                }
//            }
//        });
//        CefSettings settings = new CefSettings();
//        settings.windowless_rendering_enabled = true;
//        cefApp_ = CefApp.getInstance(new String[] {""}, settings);
//
//        // (2) JCEF can handle one to many browser instances simultaneous. These
//        //     browser instances are logically grouped together by an instance of
//        //     the class CefClient. In your application you can create one to many
//        //     instances of CefClient with one to many CefBrowser instances per
//        //     client. To get an instance of CefClient you have to use the method
//        //     "createClient()" of your CefApp instance. Calling an CTOR of
//        //     CefClient is not supported.
//        //
//        //     CefClient is a connector to all possible events which come from the
//        //     CefBrowser instances. Those events could be simple things like the
//        //     change of the browser title or more complex ones like context menu
//        //     events. By assigning handlers to CefClient you can control the
//        //     behavior of the browser. See example.detailed.SimpleFrameExample for an example
//        //     of how to use these handlers.
//        client_ = cefApp_.createClient();
//
//        cefBrowser = new CefBrowserOsrLwjgl(client_, "https://aetherium.club", true, client_);
    }


    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/bg.png"), 0, 0, Display.getWidth(), Display.getHeight(), 0);

        this.singleplayer.renderElement(mouseX, mouseY);
        this.multiplayer.renderElement(mouseX, mouseY);
        this.options.renderElement(mouseX, mouseY);
        this.close.renderElement(mouseX, mouseY);
        this.acc.renderElement(mouseX, mouseY);
        this.aetheriumacc.renderElement(mouseX, mouseY);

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
        if(AetheriumClient.getInstance() != null && AetheriumClient.getInstance().getAccountManager().getPrevious() == null) {
            Minecraft.getMinecraft().displayGuiScreen(new AccountsScreen());
        }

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
            Minecraft.getMinecraft().displayGuiScreen(new AetheriumAccountsScreen());
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {}
}
