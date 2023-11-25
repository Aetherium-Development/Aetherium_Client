package club.aetherium.api.module;

import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;
import club.aetherium.api.module.pos.Bounding;
import club.aetherium.api.nanovg.NanoVGHelper;
import club.aetherium.api.nanovg.NanoVGWrapper;
import club.aetherium.api.setting.Setting;
import club.aetherium.api.setting.config.*;
import club.aetherium.api.util.impl.font.FontStorage;
import club.aetherium.api.util.impl.general.ColorUtil;
import club.aetherium.api.util.impl.render.GLUtil;
import club.aetherium.api.util.impl.render.TextRenderer;
import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import club.aetherium.client.AetheriumClient;
import club.aetherium.client.events.Blur2D;
import club.aetherium.client.events.Render2D;
import club.aetherium.client.modules.hud.ToggleSneakModule;
import com.google.common.collect.Sets;
import com.google.common.eventbus.Subscribe;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.nanovg.NVGLUFramebuffer;
import org.lwjgl.nanovg.NanoVG;

import java.awt.*;
import java.util.HashMap;
import java.util.Set;

/**
 * Base module class for all other modules
 *
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter
@Setter
public abstract class Module {
    /**
     * The bounding of the module
     */
    private final Bounding bounding = new Bounding(10, 10, 100, 50);
    private float offsetX, offsetY;

    private final SimpleAnimation settingsHover = new SimpleAnimation(0f);

    // Metadata of the Module
    private final MetaCategory category = this.getClass().getAnnotation(ModuleMetadata.class).category();
    private final String name = this.getClass().getAnnotation(ModuleMetadata.class).name();
    private final String description = this.getClass().getAnnotation(ModuleMetadata.class).description();
    private final boolean hud = this.getClass().getAnnotation(ModuleMetadata.class).hud();

    private boolean enabled = false, visible = true;

    private final Set<Setting<?>> settings;
    private final HashMap<String, Setting<?>> settingsMap = new HashMap<>();

    public Minecraft mc = Minecraft.getMinecraft();
    private ScaledResolution resolution = new ScaledResolution(mc);

    public Module() {
        this.settings = Sets.newLinkedHashSet();
//        if(hud) {
//            this.addSetting(new SeperatorSetting("General Settings"));
//            this.addSetting(new BooleanSetting("Background", true));
//            this.addSetting(new SeperatorSetting("Colors"));
//            this.addSetting(new ColorSetting("Background Color", new Color(0, 0, 0, 170)));
//            this.addSetting(new ColorSetting("Foreground Color", new Color(255, 255, 255)));
//        }
        bounding.setW(170);
        bounding.setH(45);
        init();
    }

    /**
     * Initialize the module
     */
    public void init() {
    }

    public String getText() {
        return "0";
    }

    @Subscribe
    public void onModuleRender(Render2D event) {
        if (!enabled) return;
        if (!visible) return;
        if (!hud) return;
        if (getText().equals("0")) return;



        if(AetheriumClient.getInstance().getSettings().getBooleanSetting("Modern Font").getValue()) {
            NanoVGHelper.getInstance().render((vg) -> {
                NanoVGHelper.getInstance().drawString(FontStorage.REGULAR, getText(), bounding.getX() + bounding.getW() / 2, bounding.getY() + bounding.getH() / 2 + 1, 25, NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_CENTER, AetheriumClient.getInstance().getSettings().getColorSetting("Mods Text Color").getValue());
            });
        } else {
            NanoVGHelper.getInstance().render((vg) -> {
                NanoVGHelper.getInstance().drawString(FontStorage.MC_REG, getText(), bounding.getX() + bounding.getW() / 2, bounding.getY() + bounding.getH() / 2 + 1, 25, NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_CENTER, AetheriumClient.getInstance().getSettings().getColorSetting("Mods Text Color").getValue());
            });
        }

//        if(getBooleanSetting("Background").getValue()) {
//            NanoVGHelper.getInstance().render((vg) -> {
//                NanoVGHelper.getInstance().drawRect(bounding.getX(), bounding.getY(), bounding.getW(), bounding.getH(), getColorSetting("Background Color").getValue());
//            });
//        }
//
//        TextRenderer.drawString(getText(), bounding.getX() + bounding.getW() / 2 + 2F, bounding.getY() + bounding.getH() / 2 + 2F, 24, getColorSetting("Foreground Color").getValue());
    }


    @Subscribe
    public void onBlur(Blur2D event) {
        if (!enabled) return;
        if (!visible) return;
        if (!hud) return;
        if (getText().equals("0")) return;

        getBounding().setW(170);

        if(AetheriumClient.getInstance().getSettings().getBooleanSetting("Modern Font").getValue()) {
            if (bounding.getW() < NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getText() + 30)) {
                bounding.setW(NanoVGHelper.getInstance().getStringWidth(FontStorage.REGULAR, 25, getText()) + 30);
            }
        } else {
            if (bounding.getW() < NanoVGHelper.getInstance().getStringWidth(FontStorage.MC_REG, 25, getText() + 30)) {
                bounding.setW(NanoVGHelper.getInstance().getStringWidth(FontStorage.MC_REG, 25, getText()) + 30);
            }
        }

//        float scaleFactor = 1;
//        int x = (int) ((getBounding().getX()) / scaleFactor);
//        int y = (int) ((getBounding().getY()) / scaleFactor);
//        int width = (int) (getBounding().getW() / scaleFactor);
//        int height = (int) (getBounding().getH() / scaleFactor);
//        GlStateManager.pushMatrix();
//        ScaledResolution window = new ScaledResolution(mc);
//        GlStateManager.scale(1.0 / window.getScaleFactor(), 1.0 / window.getScaleFactor(), 1.0);
//        Gui.drawRect(x, y, x + width, y + height, AetheriumClient.getInstance().getSettings().getColorSetting("Mods Background").getValue().getRGB());
//        GlStateManager.popMatrix();
        NanoVGWrapper.startFrame();
        NanoVGHelper.getInstance().upToDownGradient(getBounding().getX(), getBounding().getY(), getBounding().getW(), getBounding().getH(), 10, AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1(), AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor2());
        NanoVGWrapper.endFrame();
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        if(enabled) {
            onEnable();
        } else {
            onDisable();
        }
    }

    public void onEnable() {}
    public void onDisable() {}

    public void addSetting(Setting<?> setting) {
        this.settingsMap.put(setting.getName(), setting);
        this.settings.add(setting);
    }

    public BooleanSetting getBooleanSetting(String name) {
        if(!this.isEnabled()) { return new BooleanSetting("0", false); }
        return (BooleanSetting) this.settings.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public IntegerSetting getIntegerSetting(String name) {
        return (IntegerSetting) this.settings.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }


    public KeybindSetting getKeybindSetting(String name) {
        return (KeybindSetting) this.settings.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public FloatSetting getFloatSetting(String name) {
        return (FloatSetting) this.settings.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public ColorSetting getColorSetting(String name) {
        return (ColorSetting) this.settings.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public ModeSetting getModeSetting(String name) {
        return (ModeSetting) this.settings.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}