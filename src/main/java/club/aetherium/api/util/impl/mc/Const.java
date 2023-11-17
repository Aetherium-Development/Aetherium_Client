package club.aetherium.api.util.impl.mc;

/**
 * @author refactoring
 * @date 09-11-2023
 * @project aetherium.client
 */
public class Const {
    public static final String LOGIN_URL = "https://login.live.com/oauth20_authorize.srf?client_id=00000000402b5328&response_type=code&redirect_uri=https://login.live.com/oauth20_desktop.srf&scope=XboxLive.signin%20offline_access&prompt=login";
    public static final String REDIRECT_URL_SUFFIX = "https://login.live.com/oauth20_desktop.srf";
    public static final String AUTH_TOKEN_URL = "https://login.live.com/oauth20_token.srf";
    public static final String CLIENT_ID = "00000000402b5328";
    public static final String XBL_AUTH_URL = "https://user.auth.xboxlive.com/user/authenticate";
    public static final String XSTSAUTHURL = "https://xsts.auth.xboxlive.com/xsts/authorize";
    public static final String MC_LOGIN_URL = "https://api.minecraftservices.com/authentication/login_with_xbox";
    public static final String MC_STORE_URL = "https://api.minecraftservices.com/entitlements/mcstore";
    public static final String MC_PROFILE_URL = "https://api.minecraftservices.com/minecraft/profile";
}