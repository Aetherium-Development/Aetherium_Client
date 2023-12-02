package club.aetherium.client.ui.framework.modern.impl;

import club.aetherium.client.ui.framework.modern.Component;
import club.aetherium.client.ui.framework.modern.layout.impl.FlowLayout;
import lombok.Getter;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * @author refactoring
 */
@Getter
public class Container extends Component {
    protected List<Component> children = new ArrayList<>();

    public Container(float x, float y, float width, float height) {
        super(x, y, width, height);
    }

    public void addChild(Component child) {
        children.add(child);
    }

    public void layout() {}

    @Override
    public void render() {
        Collections.sort(children, Comparator.comparingInt(Component::getZIndex));

        layout();

        for (Component child : children) {
            child.render();
        }
    }

    @Override
    public void handleInput() {
        Collections.sort(children, Comparator.comparingInt(Component::getZIndex));

        for (int i = children.size() - 1; i >= 0; i--) {
            Component child = children.get(i);
            if (child.isMouseOver(Mouse.getX(), Display.getHeight() - Mouse.getY())) {
                child.handleInput();
                break;
            }
        }
    }
}