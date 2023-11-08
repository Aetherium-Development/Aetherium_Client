package club.aetherium.client.ui.screen.account;

import club.aetherium.api.account.Account;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.render.CustomWindow;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.element.BasicButton;
import club.aetherium.client.ui.screen.account.element.AccountEntryElement;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.Display;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author refactoring
 * @date 07-11-2023
 * @project Aetherium_Client
 */
public class AccountsScreen extends UIScreen {
    private final ArrayList<UIElement> accountElements = new ArrayList<UIElement>();
    private BasicButton button = new BasicButton("Test");
    private CustomWindow customWindow;

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/bg.png"), 0, 0, Display.getWidth(), Display.getHeight(), 0);
        accountElements.clear();
        customWindow = new CustomWindow(700, 450);
        button.setX((int)customWindow.getX() + 20);
        button.setY((int)customWindow.getY() + 20);
        button.setWidth(220);
        button.setHeight(40);
        NanoVGHelper.getInstance().drawRoundedRect(customWindow.getX(), customWindow.getY(), customWindow.getWidth(), customWindow.getHeight(), 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary());

        AtomicInteger multiplier = new AtomicInteger();

        AetheriumClient.getInstance().getAccountManager().getAccounts().forEach(account -> {
            accountElements.add(new AccountEntryElement(account, customWindow.getX() + 20, customWindow.getY() + 100 + (multiplier.get() * 100), customWindow.getWidth() - 40));
            multiplier.getAndIncrement();
        });


        accountElements.forEach(account -> {
            account.renderElement(mouseX, mouseY);
        });

        button.renderElement(mouseX, mouseY);
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        accountElements.forEach(account -> {
            account.mouseClicked(mouseX, mouseY, button);
        });

        if(this.button.mouseInside(mouseX, mouseY)) {
            AetheriumClient.getInstance().getAccountManager().createAccount(new Account("Test", "CRACKED"));
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        accountElements.forEach((account) -> {
            account.mouseReleased(mouseX, mouseY);
        });
    }
}