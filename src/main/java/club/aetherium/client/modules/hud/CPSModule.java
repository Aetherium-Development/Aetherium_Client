package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.ModuleMetadata;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Mouse;

import java.util.ArrayList;
import java.util.List;

/**
 * CPS Module
 *
 * @author zslddd
 * @date 01-11-2023
 * @project Aetherium_Client
 */

@ModuleMetadata(name = "CPS", description = "Display your clicks per second on the screen")

public class CPSModule extends Module {
    private List<Long> leftClicks = new ArrayList<>();
    private List<Long> rightClicks = new ArrayList<>();
    private boolean leftButtonPressed;
    private boolean rightButtonPressed;
    private long lastLeftClick;
    private long lastRightClick;


    @Override
    public String getText() {
        final boolean leftPressed = Mouse.isButtonDown(0);
        final boolean rightPressed = Mouse.isButtonDown(1);

        if (leftPressed != this.leftButtonPressed) {
            this.lastLeftClick = System.currentTimeMillis();
            this.leftButtonPressed = leftPressed;
            if (leftPressed) {
                this.leftClicks.add(this.lastLeftClick);
            }
        }

        if (rightPressed != this.rightButtonPressed) {
            this.lastRightClick = System.currentTimeMillis();
            this.rightButtonPressed = rightPressed;
            if (rightPressed) {
                this.rightClicks.add(this.lastRightClick);
            }
        }

        return getCPS(this.leftClicks) + " | " + getCPS(this.rightClicks) + " CPS";
    }

    private int getCPS(List<Long> clicks) {
        final long time = System.currentTimeMillis();
        clicks.removeIf(aLong -> aLong + 1000 < time);
        return clicks.size();
    }
}
