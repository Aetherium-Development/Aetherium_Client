package club.aetherium.client;

import club.aetherium.api.manager.ModuleManager;
import club.aetherium.api.theme.ThemeManager;
import club.aetherium.client.mixin.impl.MinecraftMixin;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.io.Logger;
import com.google.common.eventbus.EventBus;
import lombok.Getter;
import org.lwjgl.nanovg.NanoVGGL2;
import org.lwjgl.opengl.Display;

@Getter public final class AetheriumClient {
    @Getter private static AetheriumClient instance;

    private ModuleManager moduleManager;
    private ThemeManager themeManager;
    private EventBus eventManager;

    /**
     * Starts the client.
     *
     * @see MinecraftMixin
     */
    public void start() {
        instance = this;
        eventManager = new EventBus();

        eventManager.register(instance);

        Display.setTitle("Aetherium Client (v" + this.getVersion() + ")");

        Logger.info("Starting up....");
        NanoVGHelper.getInstance().create(NanoVGGL2.NVG_ANTIALIAS | NanoVGGL2.NVG_STENCIL_STROKES | NanoVGGL2.NVG_DEBUG);
        this.moduleManager = new ModuleManager();
        this.themeManager = new ThemeManager();

        eventManager.register(this.moduleManager);
        eventManager.register(this.themeManager);
    }

    /**
     * Called when the client is shutting down.
     *
     * @see MinecraftMixin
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
