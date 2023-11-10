package club.aetherium.api.util.impl.general;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import lombok.SneakyThrows;
import org.apache.commons.io.IOUtils;

import java.net.URI;

/**
 * @author refactoring
 * @date 09-11-2023
 * @project aetherium.client
 */
public class IPUtil {
    private static String IP;
    private static JsonObject json;

    @SneakyThrows
    public static String getIP() {
        if (IP != null) {
            return IP;
        }
        return IP = new Gson().fromJson(IOUtils.toString(new URI("https://api64.ipify.org?format=json")), JsonObject.class).get("ip").getAsString();
    }

    @SneakyThrows
    public static String getLatitude() {
        if (json != null) {
            return json.get("lat").getAsString();
        }
        json = new Gson().fromJson(IOUtils.toString(new URI("http://ip-api.com/json/" + getIP())), JsonObject.class);
        System.out.println(json.toString());
        return json.get("lat").getAsString();
    }

    @SneakyThrows
    public static String getLongitude() {
        if (json != null) {
            return json.get("lon").getAsString();
        }
        json = new Gson().fromJson(IOUtils.toString(new URI("http://ip-api.com/json/" + getIP())), JsonObject.class);
        System.out.println(json.toString());
        return json.get("lon").getAsString();
    }
}
