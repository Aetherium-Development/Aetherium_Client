package club.aetherium.api.util.impl.general;

import club.aetherium.api.util.impl.mc.MSAuthResult;
import club.aetherium.api.util.impl.mc.MicrosoftAuthUtil;
import club.aetherium.client.mixin.client.IMinecraftMixin;
import com.mojang.authlib.Agent;
import com.mojang.authlib.AuthenticationService;
import com.mojang.authlib.UserAuthentication;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import fr.litarvan.openauth.microsoft.MicrosoftAuthenticator;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;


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
    }

    public String setUserMicrosoft(String refreshToken, String username) {
        this.auth.logOut();
        MicrosoftAuthUtil authUtil = new MicrosoftAuthUtil();
        CompletableFuture<MSAuthResult> result = authUtil.refresh(refreshToken);
        try {
            return result.get().getRefreshToken();
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return "CRACKED";
        }
    }
}