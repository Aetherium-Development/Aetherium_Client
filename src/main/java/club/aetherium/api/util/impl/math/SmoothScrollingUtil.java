package club.aetherium.api.util.impl.math;

import club.aetherium.api.util.impl.render.animation.SimpleAnimation;
import lombok.Getter;
import lombok.Setter;
import org.lwjgl.input.Mouse;

/**
 * @author refactoring
 */
@Getter @Setter
public class SmoothScrollingUtil {
    private float scroll;
    private boolean state = true;
    private float totalScroll;

    private final SimpleAnimation simpleAnimation = new SimpleAnimation(0);

    private final float speed, step;

    public SmoothScrollingUtil(float step, float speed, float windowHeight, float elementsHeight) {
        this.speed = speed;
        this.step = step;
        totalScroll = windowHeight - elementsHeight;
    }

    public void setTotalScroll(float windowHeight, float elementsHeight) {
        totalScroll = windowHeight - elementsHeight;
    }

    /**
     * Tick the scrolling.
     */
    public void tick() {
        if(!state) return;

        int wheel = Mouse.getDWheel();

        if (wheel < 0) {
            scroll -= 40;
        } else if (wheel > 0) {
            scroll += 40;
        }

        scroll = Math.min(Math.max(scroll, 0), totalScroll);
        simpleAnimation.setAnimation(scroll, 0);
    }

    /**
     * Get the scroll value to be added to the elements.
     * @return The scroll value
     */
    public float getScroll() {
        return simpleAnimation.getValue();
    }
}
