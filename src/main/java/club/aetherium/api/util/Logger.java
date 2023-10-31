package club.aetherium.api.util;

public class Logger {
    /**
     * Prints anything out with a tag.
     *
     * @param message The object to print
     */
    public static void info(Object message) {
        System.out.println("[LOG] [Aetherium AetheriumClient] " + message);
    }
}
