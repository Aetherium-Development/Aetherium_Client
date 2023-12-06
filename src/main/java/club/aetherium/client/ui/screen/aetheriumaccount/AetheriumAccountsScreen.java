package club.aetherium.client.ui.screen.aetheriumaccount;

import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.CipherUtil;
import club.aetherium.api.util.impl.render.CustomWindow;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import club.aetherium.client.ui.framework.UIScreen;
import club.aetherium.client.ui.framework.element.BasicButton;
import club.aetherium.client.ui.screen.account.AccountScreenType;
import club.aetherium.client.ui.screen.account.element.IconButtonElement;
import club.aetherium.client.ui.screen.aetheriumaccount.element.PasswordBoxElement;
import club.aetherium.client.ui.screen.aetheriumaccount.element.TextBoxElement;
import club.aetherium.socket.packet.impl.client.LoginPacket;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;

import java.util.ArrayList;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author zslddd
 * @date 22-11-2023
 * @project Aetherium_Client
 */

public class AetheriumAccountsScreen extends UIScreen {
    private final ArrayList<UIElement> accountElements = new ArrayList<UIElement>();
    private BasicButton button = new BasicButton("+");
    private TextBoxElement username = new TextBoxElement("Username", 200, 0, 0);
    private PasswordBoxElement password = new PasswordBoxElement("Password", 200, 0, 0);
    private BasicButton login = new BasicButton("Authenticate");
    private BasicButton back = new BasicButton("Back");
    private IconButtonElement iconButtonElement = new IconButtonElement(new ResourceLocation("aetherium/images/microsoft.png"));
    private CustomWindow customWindow;
    private AccountScreenType type = AccountScreenType.SELECT;
    private final SimpleAnimation scrollAnimation = new SimpleAnimation(0);

    @Override
    public void renderUI(long vg, float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawImage(new ResourceLocation("aetherium/images/bg.png"), 0, 0, Display.getWidth(), Display.getHeight(), 0);
        accountElements.clear();
        customWindow = new CustomWindow(750, 450);
        button.setX((int)customWindow.getX() + (int)customWindow.getWidth() - 60);
        button.setY((int)customWindow.getY() + 20);
        button.setWidth(40);
        button.setHeight(40);

        iconButtonElement.setX((int)customWindow.getX() + (int)customWindow.getWidth() - 120);
        iconButtonElement.setY((int)customWindow.getY() + 20);
        iconButtonElement.setWidth(40);
        iconButtonElement.setHeight(40);

        username.setX(Display.getWidth() / 2 - 600 / 2);
        username.setY((int)customWindow.getY() + 90);
        username.setWidth(600);

        password.setX(Display.getWidth() / 2 - 600 / 2);
        password.setY((int)customWindow.getY() + 160);
        password.setWidth(600);

        login.setX(Display.getWidth() / 2 - 120 / 2);
        login.setY((int)customWindow.getY() + 240);
        login.setWidth(120);
        login.setHeight(40);


        NanoVGHelper.getInstance().drawRoundedRect(customWindow.getX(), customWindow.getY(), customWindow.getWidth(), customWindow.getHeight(), 10, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getPrimary());
        NanoVGHelper.getInstance().drawString(FontStorage.MEDIUM, "AETHERIUM AUTHENTICATION", Display.getWidth() /2, customWindow.getY() + 30, 25, NanoVG.NVG_ALIGN_CENTER | NanoVG.NVG_ALIGN_TOP, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());

        username.renderElement(mouseX, mouseY);
        password.renderElement(mouseX, mouseY);
        login.renderElement(mouseX, mouseY);
    }

    @Override
    public void mousePressed(float mouseX, float mouseY, int button) {
        username.mouseClicked(mouseX, mouseY, button);
        password.mouseClicked(mouseX, mouseY, button);

        if(login.mouseInside(mouseX, mouseY)) {
            if(username.actualText.length() >= 3 && username.actualText.length() <= 15 && password.actualText.length() >= 3 && password.actualText.length() <= 15) {
                if(isAlphanumeric(username.actualText) && isAlphanumeric(password.actualText)) {
                    System.out.println(username.actualText + ":" + password.actualText);
//                    AetheriumClient.getInstance().getConnection().sendPacket(new LoginPacket(username.actualText, CipherUtil.sha512("test")));
//                    AetheriumClient.getInstance().getSocketClient().sendPacket(new LoginPacket(username.actualText, CipherUtil.encrypt(password.actualText, AetheriumClient.getInstance().getSocketClient().getOutPublicKey())));
                }
            }
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {
        password.mouseReleased(mouseX, mouseY);
        username.mouseReleased(mouseX, mouseY);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode)  {
        super.keyTyped(typedChar, keyCode);
        username.keyTyped(keyCode, typedChar);
        password.keyTyped(keyCode, typedChar);
    }

    public boolean isAlphanumeric(String text) {
        String REGEX = "^[a-zA-Z0-9]*$";
        Pattern PATTERN = Pattern.compile(REGEX);
        Matcher matcher = PATTERN.matcher(text);
        return matcher.matches();
    }
}
