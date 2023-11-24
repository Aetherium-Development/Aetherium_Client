package club.aetherium.client.ui.clickgui.components;

import club.aetherium.api.ui.framework.AbstractComponent;
import club.aetherium.client.core.Aetherium;
import club.aetherium.client.render.UI;
import club.aetherium.client.render.paint.Paint;
import club.aetherium.client.render.util.NVGWrapper;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class TextFieldComponent extends AbstractComponent {
    private String enteredText = "";
    Paint bg = Paint.Companion.solid(Aetherium.themeManager.getUiTheme().getPrimary());
    public TextFieldComponent(@NotNull String text, float x, float y, float width, float height, @NotNull Runnable onClick) {
        super(text, x, y, width, height, onClick);
    }
    boolean clicked = false;
    public String getInput() {
        return enteredText;
    }
    @Override
    public void click(int btn) {
        clicked = hovered();
    }

    @Override
    public void render() {
        UI.INSTANCE.quad(getX(),getY(),getWidth(),getHeight(),10,bg,0);
        String renderText = enteredText;
        Color renderColor = Color.WHITE;
        if (renderText.isEmpty()) {
            renderText = getText();
            renderColor = Aetherium.themeManager.getUiTheme().getTertiary();
        }
        float width = UI.INSTANCE.textWidth(renderText,"medium",20);
        NVGWrapper.INSTANCE.save();
        NVGWrapper.INSTANCE.intersectScissor(getX(),getY(),getWidth(),getHeight());
        if (width <= getWidth() - 40) {
            UI.INSTANCE.text(renderText,getX() + 20, getY() + 15, "medium",20,renderColor,UI.Alignment.LEFT_TOP,0,0);
        } else {
            UI.INSTANCE.text(renderText,getX() + getWidth() - 20, getY() + 15, "medium",20,renderColor,UI.Alignment.RIGHT_TOP,0,0);
        }
        NVGWrapper.INSTANCE.restore();
    }

    @Override
    public void key(char c, int key) {
        if (clicked) {
            if (key == Keyboard.KEY_BACK) {
                if (enteredText.isEmpty()) {
                    return;
                }
                enteredText = enteredText.substring(0,enteredText.length() - 1);
                return;
            }
            if (!Character.isLetterOrDigit(c)) {
                return;
            }
            if (Keyboard.isKeyDown(Keyboard.KEY_LSHIFT)) {
                c = Character.toUpperCase(c);
            }
            enteredText += c;
        }
    }
}
