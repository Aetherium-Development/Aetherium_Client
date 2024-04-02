package club.aetherium.api.util.impl.io;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Logger {
    private static SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");

    /**
     * Prints anything out with a tag.
     *
     * @param message The object to print
     */
    public static void info(Object message) {
        Date currentTime = new Date();
        System.out.println("[" + sdf.format(currentTime) +  "]" + " [Aetherium Client/LOG] " + message.toString());
    }
}
