package club.aetherium.api.module;

import club.aetherium.api.module.annotation.IMetadata;
import club.aetherium.api.module.position.ModulePosition;
import club.aetherium.api.setting.Setting;
import club.aetherium.client.lang.Translator;
import club.aetherium.client.render.UI;
import club.aetherium.client.render.paint.Paint;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

import java.awt.*;
import java.util.HashMap;

/**
 * @author refactoring
 * @date 14-11-2023
 * @project Aetherium Client
 */
@Getter @Setter
public abstract class AbstractModule {
    public final ModulePosition position = new ModulePosition(20, 20, 0, 0);

    private final String key = this.getClass().getAnnotation(IMetadata.class).key();
    private final IMetadata.Category category = this.getClass().getAnnotation(IMetadata.class).category();
    private boolean state = true;
    protected final Minecraft mc = Minecraft.getMinecraft();

    public AbstractModule() {
        setState(true);
    }

    private final HashMap<String, Setting<?>> settings = new HashMap<>();

    public String getText() {
        return "";
    }

    public <T extends Setting<?>> T addSetting(T setting) {
        settings.put(setting.getName(), setting);
        return setting;
    }

    public void setState(boolean state) {
        this.state = state;
        onState(state);
    }

    public void onState(boolean state) {}

    public void render() {
        if(getText().isEmpty())
            return;
        if(!state()) return;

        String text = getText();
        float width = UI.INSTANCE.textWidth(text, "medium", 25f);

        position.setWidth(width+25f);
        position.setHeight(45f);

        UI.INSTANCE.quad(position.getX(), position.getY(), position.getWidth(), position.getHeight(), 6f, Paint.Companion.solid(new Color(0, 0, 0, 120)), 0f);
        UI.INSTANCE.text(text, position.getX()+position.width/2f, position.getY()+position.height/2f+1, "medium", 25f, Color.WHITE, UI.Alignment.CENTER_MIDDLE, 0, 0);
    }

    public boolean hovered() {
        float x = position.getX();
        float y = position.getY();
        float width = position.getWidth();
        float height = position.getHeight();
        return x <= Mouse.getX() && Mouse.getX() <= x + width && y <= Display.getHeight() - Mouse.getY() && Display.getHeight() - Mouse.getY() <= y + height;
    }

    public String getName() {
        return Translator.translate("module.name." + key);
    }

    public String getDescription() {
        return Translator.translate("module.description." + key);
    }

    public boolean toggleState() {
        state = !state;
        return state;
    }

    public boolean state() {
        return state;
    }
}