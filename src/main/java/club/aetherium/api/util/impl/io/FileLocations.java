package club.aetherium.api.util.impl.io;

import java.io.File;

/**
 * @author refactoring
 * @date 13-11-2023
 * @project aether
 */
public class FileLocations {
    public static File parent = new File(System.getProperty("user.home"), ".aetherium");
    public static File settings = new File(parent, "settings");
    public static File cache = new File(settings, "cache");
}
