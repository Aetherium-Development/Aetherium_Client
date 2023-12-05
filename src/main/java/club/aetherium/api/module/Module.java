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
import org.lwjgl.opengl.Display;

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
    private float xOffset, yOffset;

    private final SimpleAnimation settingsHover = new SimpleAnimation(0f);

    // Metadata of the Module
    private final MetaCategory category = this.getClass().getAnnotation(ModuleMetadata.class).category();
    private final String name = this.getClass().getAnnotation(ModuleMetadata.class).name();
    private final String description = this.getClass().getAnnotation(ModuleMetadata.class).description();
    private final boolean hud = this.getClass().getAnnotation(ModuleMetadata.class).hud();
    private float prevX;
    private float prevY;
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
        if(hud) {
            bounding.setW(160);
            bounding.setH(45);
        }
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
        if (!enabled || !visible || !hud || getText().equals("0")) return;

        NanoVGHelper.getInstance().render((vg) -> {
            String mode = AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue();
            if (mode.equals("Gradient")) {
                NanoVGHelper.getInstance().drawString(FontStorage.MEDIUM, getText(), bounding.getX() + bounding.getW() / 2, bounding.getY() + bounding.getH() / 2 + 1, 25, NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_CENTER, Color.WHITE);
            } else if (mode.equals("Vanilla")) {
                NanoVGHelper.getInstance().drawString(FontStorage.MC_REG, getText(), bounding.getX() + bounding.getW() / 2, bounding.getY() + bounding.getH() / 2 + 1, 25, NanoVG.NVG_ALIGN_MIDDLE | NanoVG.NVG_ALIGN_CENTER, Color.WHITE);
            }
        });

        prevX = bounding.getX();
        prevY = bounding.getY();
    }

    @Subscribe
    public void onBlur(Blur2D event) {
        if (!enabled || !visible || !hud || getText().equals("0")) return;

        if (isOutOfBounds()) {
            adjustToBounds();
        }

        bounding.setW(160);
        bounding.setH(45);

        String mode = AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue();
        if (mode.equals("Gradient")) {
            if (bounding.getW() < NanoVGHelper.getInstance().getStringWidth(FontStorage.MEDIUM, 25, getText() + 30)) {
                bounding.setW(NanoVGHelper.getInstance().getStringWidth(FontStorage.MEDIUM, 25, getText()) + 30);
            }
        } else if (mode.equals("Vanilla")) {
            if (bounding.getW() < NanoVGHelper.getInstance().getStringWidth(FontStorage.MC_REG, 25, getText() + 30)) {
                bounding.setW(NanoVGHelper.getInstance().getStringWidth(FontStorage.MC_REG, 25, getText()) + 30);
            }
        }

        NanoVGWrapper.startFrame();

        if (mode.equals("Gradient")) {
            NanoVGHelper.getInstance().drawRoundedGradient(getBounding().getX(), getBounding().getY(), getBounding().getW(), getBounding().getH(), 10, AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1(), AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor2());
        } else if (mode.equals("Vanilla")) {
            NanoVGHelper.getInstance().drawRect(getBounding().getX(), getBounding().getY(), getBounding().getW(), getBounding().getH(), new Color(0, 0, 0, 120));
        }

        NanoVGWrapper.endFrame();
    }

    private boolean isOutOfBounds() {
        int screenWidth = Display.getWidth();
        int screenHeight = Display.getHeight();

        float deltaX = prevX - bounding.getX();
        float deltaY = prevY - bounding.getY();

        xOffset = Math.min(deltaX, (float) screenWidth / 2 - bounding.getW() / 2);
        yOffset = Math.min(deltaY, (float) screenHeight / 2 - bounding.getH() / 2);

        return bounding.getX() < offsetX ||
                bounding.getX() + bounding.getW() > screenWidth - offsetX ||
                bounding.getY() < offsetY ||
                bounding.getY() + bounding.getH() > screenHeight - offsetY;
    }

    private void adjustToBounds() {
        int screenWidth = Display.getWidth();
        int screenHeight = Display.getHeight();

        bounding.setX(Math.max(xOffset, Math.min(screenWidth - bounding.getW() - offsetX, bounding.getX())));
        bounding.setY(Math.max(yOffset, Math.min(screenHeight - bounding.getH() - offsetY, bounding.getY())));
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        if(enabled) {
            AetheriumClient.getInstance().getEventManager().register(this);
            onEnable();
        } else {
            AetheriumClient.getInstance().getEventManager().unregister(this);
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

    public void drawBackground(float x, float y, float w, float h) {
        String mode = AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue();
        if (mode.equals("Gradient")) {
            NanoVGHelper.getInstance().drawRoundedGradient(x, y, w, h, 10, AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor1(), AetheriumClient.getInstance().getThemeManager().getAccentTheme().getColor2());
        } else if (mode.equals("Vanilla")) {
            NanoVGHelper.getInstance().drawRect(x, y, w, h, new Color(0, 0, 0, 120));
        }
    }

    public void drawString(String text, float x, float y, float size, int alignment, Color col) {
        String mode = AetheriumClient.getInstance().getSettings().getModeSetting("Mods Design").getValue();
        if (mode.equals("Gradient")) {
            NanoVGHelper.getInstance().drawString(FontStorage.MEDIUM, text, x, y, size, alignment, col);
        } else if (mode.equals("Vanilla")) {
            NanoVGHelper.getInstance().drawString(FontStorage.MC_REG, text, x, y, size, alignment, col);
        }
    }
}