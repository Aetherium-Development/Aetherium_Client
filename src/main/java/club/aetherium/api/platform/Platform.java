package club.aetherium.api.platform;

import club.aetherium.api.platform.impl.MousePlatform;
import lombok.Getter;

/**
 * Platform class to control Mouse and Keyboard as well as
 * do some other stuff
 *
 * @author refactoring
 * @date 31-10-2023
 * @project Aetherium_Client
 */
public class Platform {
    @Getter private static final MousePlatform mouse = new MousePlatform();
}