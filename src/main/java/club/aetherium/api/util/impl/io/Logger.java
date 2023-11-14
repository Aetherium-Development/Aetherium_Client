package club.aetherium.api.util.impl.io;

import org.apache.log4j.helpers.DateTimeDateFormat;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Date;
import java.util.logging.FileHandler;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import java.util.logging.SimpleFormatter;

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
