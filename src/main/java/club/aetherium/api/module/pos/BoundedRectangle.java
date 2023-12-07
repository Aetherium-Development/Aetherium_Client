package club.aetherium.api.module.pos;

import lombok.Getter;
import lombok.Setter;

import java.awt.*;

/**
 * Bounding of an element
 *
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@Getter @Setter
public class BoundedRectangle {
    private float x, y, w, h;
    private Rectangle bounds;

    public BoundedRectangle(float x, float y, float w, float h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;

        this.bounds = new Rectangle((int) x, (int) y, (int) w, (int) h);
    }

    public boolean contains(float x, float y) {
        this.bounds = new Rectangle((int) x, (int) y, (int) w, (int) h);
        return bounds.contains(x, y);
    }
}