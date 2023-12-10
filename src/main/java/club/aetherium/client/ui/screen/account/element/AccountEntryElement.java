
package club.aetherium.client.ui.screen.account.element;

import club.aetherium.api.account.Account;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.general.SessionChanger;
import club.aetherium.api.util.impl.render.HeadRenderUtil;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.ui.framework.UIElement;
import org.lwjgl.nanovg.NanoVG;

import java.text.SimpleDateFormat;
import java.util.Iterator;

/**
 * @author refactoring
 * @date 07-11-2023
 * @project Aetherium_Client
 */
public class AccountEntryElement extends UIElement {
    private final Account parent;

    public AccountEntryElement(Account parent, float x, float y, float w) {
        this.parent = parent;
        setHeight(85);
        setX((int)x);
        setY((int)y);
        setWidth((int)w);
    }

    @Override
    public void renderElement(float mouseX, float mouseY) {
        NanoVGHelper.getInstance().drawRoundedRect(getX(), getY(), getWidth(), getHeight(), 10,
                ColorUtil.transition(AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary(), AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getSecondary().brighter(), parent.getAnimation().getValue()));
        
        if(mouseInside(mouseX, mouseY)) {
            parent.getAnimation().setAnimation(1, 16);
        } else {
            parent.getAnimation().setAnimation(0, 16);
        }
        
        NanoVGHelper.getInstance().drawImage(HeadRenderUtil.getHeadLocation(parent.getUsername()), parent.getUsername(), getX() + 10, getY() + 10, 64, 64, 7);
        NanoVGHelper.getInstance().drawString(FontStorage.SEMI_BOLD, parent.getUsername(), getX() + 100, getY() + getHeight() / 2 - 7, 25, NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_LEFT, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getForeground());
        NanoVGHelper.getInstance().drawString(FontStorage.SEMI_BOLD, String.format("Last login: %s", new SimpleDateFormat("dd/MM/yyyy HH:mm").format(parent.getLastLogin())), getX() + 100, getY() + getHeight() / 2 + 15, 18, NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_LEFT, AetheriumClient.getInstance().getThemeManager().getPrimaryTheme().getTertiary());
    }

    @Override
    public void mouseClicked(float mouseX, float mouseY, int button) {

        if(mouseInside(mouseX, mouseY) && button == 0) {
            if (parent.getRefreshToken().equals("CRACKED")) {
                SessionChanger.getInstance().setUserOffline(parent.getUsername());
                AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.INFO, "Logged in as " + parent.getUsername(), "Successfully logged in."));
                AetheriumClient.getInstance().getAccountManager().setPrevious(parent);
            } else {
                String newRefreshToken = SessionChanger.getInstance().setUserMicrosoft(parent.getRefreshToken(), parent.getUsername());
                AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.INFO, "Logged in as " + parent.getUsername(), "Successfully logged in."));
                parent.setRefreshToken(newRefreshToken);
                AetheriumClient.getInstance().getAccountManager().setPrevious(parent);
            }
        } else if (mouseInside(mouseX, mouseY) && button == 1) {
            for (Iterator<Account> iterator = AetheriumClient.getInstance().getAccountManager().getAccounts().iterator(); iterator.hasNext(); ) {
                Account value = iterator.next();
                System.out.println(parent.getUsername());
                if(value.getUsername().equalsIgnoreCase(parent.getUsername())) {
                    iterator.remove();
                    break;
                }
            }
        }
    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }
}