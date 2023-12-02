package club.aetherium.client.ui.framework.modern.layout;

import club.aetherium.client.ui.framework.modern.impl.Container;
import lombok.Getter;
import lombok.Setter;

/**
 * @author refactoring
 */
@Getter @Setter
public abstract class Layout {
    public abstract void layout(Container container);
}
