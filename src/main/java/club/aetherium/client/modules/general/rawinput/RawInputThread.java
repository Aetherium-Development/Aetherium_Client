package club.aetherium.client.modules.general.rawinput;

import net.java.games.input.Controller;
import net.java.games.input.ControllerEnvironment;
import net.java.games.input.Mouse;
import net.minecraft.client.Minecraft;

/**
 * @author refactoring
 * @date 17-11-2023
 * @project AetheriumFB
 */
public class RawInputThread extends Thread {
    public Controller[] controllers;
    public Mouse mouse;

    public RawInputThread() {
        controllers = ControllerEnvironment.getDefaultEnvironment().getControllers();
    }

    @Override
    public void run() {
        while (true) {
            for (Controller controller : controllers) {
                if(mouse != null) {
                    if (controller.getType() == Controller.Type.MOUSE) {
                        controller.poll();
                        if (((Mouse) controller).getX().getPollData() != 0.0 || ((Mouse) controller).getY().getPollData() != 0.0)
                            mouse = (Mouse) controller;
                    }
                }
            }

            if (mouse != null) {
                mouse.poll();

                RawMousePosition.dX += (int) mouse.getX().getPollData();
                RawMousePosition.dY += (int) mouse.getY().getPollData();
            }

            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}