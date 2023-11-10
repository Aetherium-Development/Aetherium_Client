package club.aetherium.client.ui.screen.account;

import club.aetherium.api.account.Account;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationManager;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.SessionChanger;
import club.aetherium.api.util.impl.mc.MSAuthResult;
import club.aetherium.api.util.impl.mc.MicrosoftAuthUtil;
import club.aetherium.api.util.impl.render.CustomWindow;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.element.BasicButton;
import club.aetherium.client.ui.screen.account.element.AccountEntryElement;
import club.aetherium.client.ui.screen.account.element.CrackedLoginElement;
import club.aetherium.client.ui.screen.account.element.IconButtonElement;
import fr.litarvan.openauth.microsoft.MicrosoftAuthResult;
import fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException;
import fr.litarvan.openauth.microsoft.MicrosoftAuthenticator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Session;
import org.lwjgl.input.Mouse;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author refactoring
 * @date 07-11-2023
 * @project Aetherium_Client
 */
public class AccountsScreen extends UIScreen {
    private final ArrayList<UIElement> accountElements = new ArrayList<UIElement>();
    private BasicButton button = new BasicButton("+");
    private CrackedLoginElement crackedLoginElement = new CrackedLoginElement("Username", 200, 0, 0);
    private BasicButton login = new BasicButton("Login");
    private BasicButton back = new BasicButton("Back");
    private IconButtonElement iconButtonElement = new IconButtonElement(new ResourceLocation("aetherium/images/microsoft.png"));
    private CustomWindow customWindow;
    private AccountScreenType type = AccountScreenType.SELECT;
    private float scroll = 0.0f;
    private final SimpleAnimation scrollAnimation = new SimpleAnimation(0);

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/bg.png"), 0, 0, Display.getWidth(), Display.getHeight(), 0);
        accountElements.clear();
        customWindow = new CustomWindow(700, 450);
        button.setX((int)customWindow.getX() + (int)customWindow.getWidth() - 60);
        button.setY((int)customWindow.getY() + 20);
        button.setWidth(40);
        button.setHeight(40);

        iconButtonElement.setX((int)customWindow.getX() + (int)customWindow.getWidth() - 120);
        iconButtonElement.setY((int)customWindow.getY() + 20);
        iconButtonElement.setWidth(40);
        iconButtonElement.setHeight(40);

        crackedLoginElement.setX((int)customWindow.getX() + 25);
        crackedLoginElement.setY((int)customWindow.getY() + 100);
        crackedLoginElement.setWidth((int)customWindow.getWidth() - 120);

        login.setX((int)customWindow.getX() + 25);
        login.setY((int)customWindow.getY() + 180);
        login.setWidth(120);
        login.setHeight(40);

        NanoVGHelper.getInstance().drawRoundedRect(customWindow.getX(), customWindow.getY(), customWindow.getWidth(), customWindow.getHeight(), 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary());
        NanoVGHelper.getInstance().drawString(FontStorage.SEMI_BOLD, "Account Manager", customWindow.getX() + 20, customWindow.getY() + 30, 25, NanoVG.NVG_ALIGN_LEFT | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

        if (Objects.requireNonNull(type) == AccountScreenType.SELECT) {
            AtomicInteger multiplier = new AtomicInteger();

            AetheriumClient.getInstance().getAccountManager().getAccounts().forEach(account -> {
                accountElements.add(new AccountEntryElement(account, customWindow.getX() + 20, customWindow.getY() + 100 + (multiplier.get() * 100), customWindow.getWidth() - 40));
                multiplier.getAndIncrement();
            });

            int wheel = Mouse.getDWheel();

            if (wheel < 0) {
                scroll -= 35;
            } else if (wheel > 0) {
                scroll += 35;
            }

            float totalScroll = ((customWindow.getHeight() - 100F) - (multiplier.get() * 100));


            if (scroll < totalScroll) {
                scroll = totalScroll;
            }

            if (scroll > 0) {
                scroll = 0;
            }

            scrollAnimation.setAnimation(scroll, 20);

            NanoVGHelper.getInstance().scissor(customWindow.getX() , customWindow.getY() + 90, customWindow.getWidth(), customWindow.getHeight() - 90);

            accountElements.forEach(account -> {
                account.setY(account.getY() + (int)scrollAnimation.getValue());
                account.renderElement(mouseX, mouseY);
            });

            NanoVGHelper.getInstance().clearScissors();

            button.setText("+");
            button.renderElement(mouseX, mouseY);

            iconButtonElement.renderElement(mouseX, mouseY);
        } else if(Objects.requireNonNull(type) == AccountScreenType.ACCOUNT_CRACK) {
            crackedLoginElement.renderElement(mouseX, mouseY);
            login.renderElement(mouseX, mouseY);
        }

        AetheriumClient.getInstance().getNotificationManager().hook$render();
    }
    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        switch (type) {
            case SELECT:
                accountElements.forEach(account -> {
                    account.mouseClicked(mouseX, mouseY, button);
                });

                if(this.button.mouseInside(mouseX, mouseY)) {
//                    AetheriumClient.getInstance().getAccountManager().createAccount(new Account("Test", "CRACKED"));
//                    AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.INFO, "Logged in as TestN", ""));
                    type = AccountScreenType.ACCOUNT_CRACK;
                }
                if(iconButtonElement.mouseInside(mouseX, mouseY)) {
                    MicrosoftAuthenticator authenticator = new MicrosoftAuthenticator();
                    try {
                        AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.INFO, "Logging in", ""));
                        MicrosoftAuthUtil authUtil = new MicrosoftAuthUtil();
                        authUtil.start().thenAccept((MSAuthResult result) -> {
                            Account account = new Account(result.getUsername(), result.getRefreshToken());
                            AetheriumClient.getInstance().getAccountManager().createAccount(account);
                            AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.INFO, "Logged in as " + account.getUsername(), ""));
                            System.out.println(account.getRefreshToken());
                        });
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            case ACCOUNT_CRACK:
                if(login.mouseInside(mouseX, mouseY)) {
                    String text = crackedLoginElement.actualText;
                    if(text.length() >= 3) {
                        SessionChanger.getInstance().setUserOffline(crackedLoginElement.actualText);
                        Account account = new Account(text, "CRACKED");
                        AetheriumClient.getInstance().getAccountManager().createAccount(account);
                        AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.INFO, String.format("Logged in as %s", text), ""));
                        type = AccountScreenType.SELECT;
                    }
                }
                crackedLoginElement.mouseClicked(mouseX, mouseY, button);
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        super.keyTyped(typedChar, keyCode);
        if (Objects.requireNonNull(type) == AccountScreenType.ACCOUNT_CRACK) {
            crackedLoginElement.keyTyped(keyCode, typedChar);
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        switch (type) {
            case SELECT:
                accountElements.forEach(account -> {
                    account.mouseReleased(mouseX, mouseY);
                });
            case ACCOUNT_CRACK:
                crackedLoginElement.mouseReleased(mouseX, mouseY);
        };
    }
}