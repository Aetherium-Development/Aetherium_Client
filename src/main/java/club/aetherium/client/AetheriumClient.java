package club.aetherium.client;

import club.aetherium.api.manager.ModuleManager;
import club.aetherium.client.mixin.impl.MixinMinecraft;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.Logger;
import lombok.Getter;
import org.lwjgl.nanovg.NanoVGGL2;
import org.lwjgl.opengl.Display;

@Getter public final class AetheriumClient {
    @Getter private static AetheriumClient instance;

    private ModuleManager moduleManager;

    /**
     * Starts the client.
     *
     * @see MixinMinecraft
     */
    public void start() {
        instance = this;
        Display.setTitle("Aetherium Client (v" + this.getVersion() + ")");

        Logger.info("Starting up....");
        NanoVGHelper.getInstance().create(NanoVGGL2.NVG_ANTIALIAS | NanoVGGL2.NVG_STENCIL_STROKES | NanoVGGL2.NVG_DEBUG);
        this.moduleManager = new ModuleManager();
    }

    /**
     * Called when the client is shutting down.
     *
     * @see MixinMinecraft
     */
    public void stop() {
        Logger.info("Shutting Down.");
    }

    /**
     * Returns the client version.
     *
     * @return The version
     */
    public String getVersion() {
        return "1.0.0";
    }
}
