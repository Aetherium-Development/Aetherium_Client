package club.aetherium.client.ui.clickgui.components;

import club.aetherium.api.ui.framework.AbstractComponent;
import club.aetherium.client.core.Aetherium;
import club.aetherium.client.lang.Translator;
import club.aetherium.client.render.UI;
import club.aetherium.client.render.animation.Animation;
import club.aetherium.client.render.animation.Easing;
import club.aetherium.client.render.paint.Paint;
import club.aetherium.utils.ColorUtil;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.util.function.Supplier;

public class IconButtonComponent extends AbstractComponent {

    Paint ui = Paint.Companion.solid(Aetherium.themeManager.getUiTheme().getForeground());
    Paint highlight = Paint.Companion.solid(Aetherium.themeManager.getUiTheme().getTertiary());
    public IconButtonComponent(float x, float y, @NotNull Runnable onClick) {
        super("", x, y, 55, 55, onClick);
    }
    private boolean selected = false;
    Animation anim = Animation.make(() -> 340f, () -> Easing.QUAD_OUT);
    @Override
    public void init() {

    }
    public void setSelected(boolean selected) {
        this.selected = selected;
    }
    @Override
    public void render() {
        anim.setState(true);
        float renderX = getX() - (600*(1-anim.get()));
        if (!selected)
            UI.INSTANCE.quad(renderX,getY(),getWidth(),getHeight(),10,ui,0);
        else
            UI.INSTANCE.quad(renderX,getY(),getWidth(),getHeight(),10,highlight,0);
        selected = false;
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
