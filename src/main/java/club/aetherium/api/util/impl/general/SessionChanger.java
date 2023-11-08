package club.aetherium.api.util.impl.general;

import java.util.UUID;

import club.aetherium.api.notification.Notification;
import club.aetherium.api.notification.NotificationManager;
import club.aetherium.api.notification.NotificationType;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.mixin.IMinecraftMixin;
import club.aetherium.socket.packet.impl.clientbound.UpdateInfoPacket;
import com.mojang.authlib.Agent;
import com.mojang.authlib.AuthenticationService;
import com.mojang.authlib.UserAuthentication;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import fr.litarvan.openauth.microsoft.MicrosoftAuthResult;
import fr.litarvan.openauth.microsoft.MicrosoftAuthenticationException;
import fr.litarvan.openauth.microsoft.MicrosoftAuthenticator;
import fr.litarvan.openauth.microsoft.model.response.MinecraftProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;


/**
 * @author Eric Golde
 */
public class SessionChanger {

    private static SessionChanger instance;
    private final UserAuthentication auth;
    private MicrosoftAuthenticator authenticator = new MicrosoftAuthenticator();

    public static SessionChanger getInstance() {
        if (instance == null) {
            instance = new SessionChanger();
        }

        return instance;
    }

    private SessionChanger() {
        UUID notSureWhyINeedThis = UUID.randomUUID();
        AuthenticationService authService = new YggdrasilAuthenticationService(Minecraft.getMinecraft().getProxy(), notSureWhyINeedThis.toString());
        auth = authService.createUserAuthentication(Agent.MINECRAFT);
        authService.createMinecraftSessionService();
    }

    public void setSession(Session session) {
        ((IMinecraftMixin)Minecraft.getMinecraft()).setSession(session);
    }

    public void setUserOffline(String username) {
        this.auth.logOut();
        Session session = new Session(username, username, "0", "legacy");
        setSession(session);
        if (AetheriumClient.getInstance().getSocketClient().isLoggedIn()) {
            AetheriumClient.getInstance().getSocketClient().sendPacket(new UpdateInfoPacket(username));
        }
    }

    public String setUserMicrosoft(String refreshToken, String username) {
        this.auth.logOut();
        MicrosoftAuthResult account;
        try {
            account = authenticator.loginWithRefreshToken(refreshToken);
        } catch (Exception e) {
            e.printStackTrace();
            account = new MicrosoftAuthResult(new MinecraftProfile("", username, null), "0", "CRACKED", "", "");
        }
        Session session = new Session(username, account.getProfile().getId(), account.getAccessToken(), "legacy");
        setSession(session);
        if (AetheriumClient.getInstance().getSocketClient().isLoggedIn()) {
            AetheriumClient.getInstance().getSocketClient().sendPacket(new UpdateInfoPacket(username));
        }
//        AetheriumClient.getInstance().getNotificationManager().create(new Notification(NotificationType.INFO, "Logged in as " + username, ""));
        return account.getRefreshToken();
    }
}