package club.aetherium.api.util.impl.general;

import club.aetherium.api.account.Account;
import com.google.gson.JsonObject;

/**
 * Util to convert accounts to/from JSON objects
 *
 * @author refactoring
 * @date 07-11-2023
 * @project Aetherium_Client
 */
public class AccountUtil {
    public static JsonObject toJson(Account account) {
        JsonObject json = new JsonObject();
        json.addProperty("username", account.getUsername());
        json.addProperty("refreshToken", account.getRefreshToken());
        return json;
    }

    public static Account fromJson(JsonObject json) {
        return new Account(json.get("username").getAsString(), json.get("refreshToken").getAsString());
    }
}