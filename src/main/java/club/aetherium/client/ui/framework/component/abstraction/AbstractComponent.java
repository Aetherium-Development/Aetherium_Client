package club.aetherium.client.ui.framework.component.abstraction;

import club.aetherium.client.ui.framework.component.IComponent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.gui.GuiScreen;

/**
 * @author refactoring
 * @date 10-11-2023
 * @project aether
 */
@AllArgsConstructor @Getter @Setter
public abstract class AbstractComponent extends GuiScreen implements IComponent {
    private float x, y, width, height;

    @Override
    public void init() {

    }

    @Override
    public void render(float mouseX, float mouseY) {

    }

    @Override
    public void mousePressed(float mouseX, float mouseY) {

    }

    @Override
    public void mouseReleased(float mouseX, float mouseY) {

    }

    public boolean isHovered(float mouseX, float mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
}