package club.aetherium.api.util.impl.render;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.Display;

/**
 * @author refactoring
 * @date 05-11-2023
 * @project Aetherium_Client
 */
public class WindowUtil {
    private static ScaledResolution res = new ScaledResolution(Minecraft.getMinecraft());

    @Getter @Setter private static float
            x = (float) (Display.getWidth() / 2) - ((float) 1030 / 2),
            y = (float) (Display.getHeight() / 2) - ((float) 600 / 2);

    @Getter @Setter private static float oX, oY;
}