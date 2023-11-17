package club.aetherium.client.modules.general.rawinput;

import net.minecraft.util.MouseHelper;

/**
 * @author refactoring
 * @date 17-11-2023
 * @project AetheriumFB
 */
public class RawInputHelper extends MouseHelper {
    @Override
    public void mouseXYChange() {
        this.deltaX = RawMousePosition.dX;
        RawMousePosition.dX = 0;
        this.deltaY = -RawMousePosition.dY;
        RawMousePosition.dY = 0;
    }
}