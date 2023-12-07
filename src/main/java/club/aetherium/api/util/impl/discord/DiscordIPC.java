package club.aetherium.api.util.impl.discord;

import club.aetherium.api.util.impl.io.Logger;
import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.IPCListener;
import com.jagrosh.discordipc.entities.RichPresence;
import com.jagrosh.discordipc.exceptions.NoDiscordClientException;

import java.time.OffsetDateTime;

/**
 * @author zslddd
 * @date 05-11-2023
 * @project Aetherium_Client
 */

public class DiscordIPC {
    private static final String LOGO_URL = "https://i.imgur.com/ykrnBQx.png";

    public static void connect() {
        Logger.info("Creating IPC");

        try {
            IPCClient client = new IPCClient(1150703767684136960L);
            client.setListener(new IPCListener() {
                @Override
                public void onReady(IPCClient client) {
                    RichPresence.Builder builder = new RichPresence.Builder();
                    builder.setState("    ")
                            .setDetails("Playing Minecraft 1.8.9")
                            .setButton1Text("Discord")
                            .setButton1Url("https://discord.gg/wMawqaHQHf")
                            .setButton2Text("Website")
                            .setButton2Url("https://aetherium.club/")
                            .setStartTimestamp(OffsetDateTime.now())
                            .setLargeImage(LOGO_URL, "Aetherium Client").setSmallImage("none");
                    client.sendRichPresence(builder.build());
                    Logger.info("Sent RPC");
                }
            });
            try {
                client.connect();
                Logger.info("Connected to Discord");
            } catch (NoDiscordClientException e) {
                Logger.info("No Discord Client Found");
            }
        } catch (RuntimeException e) {
            Logger.info("No Discord Client Found");
        }
    }
}