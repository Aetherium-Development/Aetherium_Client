package club.aetherium.api.module;

import club.aetherium.api.event.EventManager;
import club.aetherium.api.event.EventTarget;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.module.pos.Bounding;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.client.events.Render2D;
import lombok.Getter;
import lombok.Setter;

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

    public Module() {
        EventManager.register(this);
        System.out.println("hello " + this.getClass().getAnnotation(ModuleMetadata.class).name());
        init();
    }

    /**
     * Initialize the module
     */
    public void init() {}

    public String getText() { return "0"; }

    public void onModuleRender() {
        bounding.setW(150);
        bounding.setH(40);
        NanoVGHelper.getInstance().render((vg) -> {
            NanoVGHelper.getInstance().drawRect(bounding.getX(), bounding.getY(), bounding.getW(), bounding.getH(), new Color(0, 0, 0,120));
        });
    }
}