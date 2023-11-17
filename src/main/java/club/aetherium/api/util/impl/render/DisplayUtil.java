package club.aetherium.api.util.impl.render;

import club.aetherium.api.util.Utility;
import club.aetherium.client.mixin.IMinecraftMixin;
import net.minecraft.client.Minecraft;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;

/**
 * @author refactoring
 * @date 08-11-2023
 * @project aetherium.client
 */
public class DisplayUtil implements Utility {
    public static int tempDisplayWidth;
    public static int tempDisplayHeight;

    public static void toggleBorderlessFS() {
        try
        {
            ((IMinecraftMixin)mc).setFullscreen(!mc.isFullScreen());
            mc.gameSettings.fullScreen = mc.isFullScreen();

            if (mc.isFullScreen())
            {
                System.setProperty("org.lwjgl.opengl.Window.undecorated", "true");
                Display.setResizable(false);
                ((IMinecraftMixin) mc).updateDisplayModeMC();
                mc.displayWidth = Display.getDisplayMode().getWidth();
                mc.displayHeight = Display.getDisplayMode().getHeight();

                if (mc.displayWidth <= 0)
                {
                    mc.displayWidth = 1;
                }

                if (mc.displayHeight <= 0)
                {
                    mc.displayHeight = 1;
                }
            }
            else
            {
                System.setProperty("org.lwjgl.opengl.Window.undecorated", "false");
                Display.setResizable(true);
                Display.setDisplayMode(new DisplayMode(tempDisplayWidth, tempDisplayHeight));
                mc.displayWidth = tempDisplayWidth;
                mc.displayHeight = tempDisplayHeight;

                if (mc.displayWidth <= 0)
                {
                    mc.displayWidth = 1;
                }

                if (mc.displayHeight <= 0)
                {
                    mc.displayHeight = 1;
                }
            }

            if (mc.currentScreen != null)
            {
                ((IMinecraftMixin) mc).resizeMC(mc.displayWidth, mc.displayHeight);
            }
            else
            {
                ((IMinecraftMixin) mc).updateFramebufferSizeMC();
            }

            Display.setVSyncEnabled(mc.gameSettings.enableVsync);
            mc.updateDisplay();
            mc.displayGuiScreen(mc.currentScreen);
        }
        catch (Exception exception)
        {
            LogManager.getLogger().error((String)"Couldn\'t toggle fullscreen", (Throwable)exception);
        }
    }
}