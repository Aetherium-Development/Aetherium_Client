package club.aetherium.api.module;

import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.module.pos.Bounding;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.util.impl.render.TextRenderer;
import club.aetherium.client.events.Render2D;
import com.google.common.eventbus.Subscribe;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

import java.awt.*;

/**
 * Base module class for all other modules
 *
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public abstract class Module {
    /**
     * The bounding of the module
     */
    private final Bounding bounding = new Bounding(10, 10, 100, 50);

    // Metadata of the Module
    private final MetaCategory category = this.getClass().getAnnotation(ModuleMetadata.class).category();
    private final String name = this.getClass().getAnnotation(ModuleMetadata.class).name();
    private final String description = this.getClass().getAnnotation(ModuleMetadata.class).description();
    private final boolean hud = this.getClass().getAnnotation(ModuleMetadata.class).hud();

    private boolean enabled = true, visible = true;

    private Minecraft mc = Minecraft.getMinecraft();
    private ScaledResolution resolution = new ScaledResolution(mc);

    public Module() {
        System.out.println("hello " + this.getClass().getAnnotation(ModuleMetadata.class).name());
        init();
    }

    /**
     * Initialize the module
     */
    public void init() {}

    public String getText() { return "0"; }

    @Subscribe
    public void onModuleRender(Render2D event) {
        bounding.setW(170);
        bounding.setH(45);

        NanoVGHelper.getInstance().render((vg) -> {
            NanoVGHelper.getInstance().drawRect(bounding.getX(), bounding.getY(), bounding.getW(), bounding.getH(), new Color(0, 0, 0,120));
        });

        TextRenderer.drawString(getText(), bounding.getX() + bounding.getW() / 2 + 2F, bounding.getY() + bounding.getH() / 2 + 2F, 24, new Color(255, 255, 255));
    }
}