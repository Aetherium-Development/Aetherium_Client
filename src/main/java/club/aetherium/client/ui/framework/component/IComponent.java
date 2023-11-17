package club.aetherium.client.ui.framework.component;

/**
 * @author refactoring
 * @date 10-11-2023
 * @project aether
 */
public interface IComponent {
    void init();
    void render(float mouseX, float mouseY);
    void mousePressed(float mouseX, float mouseY);
    void mouseReleased(float mouseX, float mouseY);
}
