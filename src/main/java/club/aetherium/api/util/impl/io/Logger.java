package club.aetherium.api.util.impl.io;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;

public class Logger {
    private static final org.apache.logging.log4j.Logger LOGGER = LogManager.getLogger("AC");

    /**
     * Prints anything out with a tag.
     *
     * @param message The object to print
     */
    public static void info(Object message) {
        LOGGER.log(Level.INFO, message);
    }
}
