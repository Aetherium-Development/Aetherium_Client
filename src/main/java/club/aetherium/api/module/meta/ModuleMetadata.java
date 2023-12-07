package club.aetherium.api.module.meta;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Metadata of a module
 *
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface ModuleMetadata {
    String name();
    String description();
    boolean hud() default true;
    ModuleCategory category() default ModuleCategory.HUD;
}
