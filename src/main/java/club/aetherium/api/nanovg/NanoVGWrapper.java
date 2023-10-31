package club.aetherium.api.nanovg;

import lombok.Getter;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

/**
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
public class NanoVGWrapper {
    @Getter private static final long vg = NanoVGHelper.getInstance().getVg();

    public static void startFrame() {
        GL11.glPushAttrib(GL11.GL_ALL_ATTRIB_BITS);
        NanoVG.nvgBeginFrame(vg, Display.getWidth(), Display.getHeight(), 1);
    }

    public static void endFrame() {
        NanoVG.nvgEndFrame(vg);
        GL11.glPopAttrib();
    }
}