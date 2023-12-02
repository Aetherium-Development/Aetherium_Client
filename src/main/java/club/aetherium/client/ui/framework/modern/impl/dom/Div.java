package club.aetherium.client.ui.framework.modern.impl.dom;

import club.aetherium.client.ui.framework.modern.Component;
import club.aetherium.client.ui.framework.modern.impl.Container;
import club.aetherium.client.ui.framework.modern.layout.Layout;
import lombok.Getter;
import lombok.Setter;

/**
 * @author refactoring
 */
@Setter @Getter
public class Div extends Container {
    private Layout layout;

    public Div(Layout layout, float x, float y, float width, float height) {
        super(x, y, width, height);
        this.layout = layout;
    }


    @Override
    public void layout() {
        layout.layout(this);
    }
}