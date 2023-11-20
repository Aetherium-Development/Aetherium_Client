package club.aetherium.client.ui.clickgui.components;

import club.aetherium.api.ui.framework.AbstractComponent;
import club.aetherium.client.lang.Translator;
import club.aetherium.client.render.UI;
import club.aetherium.client.render.animation.Animation;
import club.aetherium.client.render.animation.Easing;
import club.aetherium.client.render.paint.Paint;
import club.aetherium.utils.ColorUtil;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.util.function.Supplier;

public class TextButtonComponent extends AbstractComponent {

    public TextButtonComponent(@NotNull String text, float x, float y, @NotNull Runnable onClick) {
        super(text, x, y, UI.INSTANCE.textWidth(text, "medium",30f), UI.INSTANCE.textHeight("medium",30f), onClick);
    }
    Animation anim = Animation.make(() -> 240f, () -> Easing.QUAD_IN);
    @Override
    public void init() {

    }

    @Override
    public void render() {
        anim.setState(!hovered());
        UI.INSTANCE.text(this.getText(),this.getX(),this.getY(),"medium",30f, ColorUtil.INSTANCE.transition(new Color(255, 255, 255),new Color(255, 0, 0), anim.get()),UI.Alignment.LEFT_TOP,0f,0f);
    }

    @Override
    public void action(int button) {
        if(button == 0 && hovered()) {
          this.getOnClick().run();
        }
    }

    @Override
    public void release() {

    }

    @Override
    public void close() {

    }
}
