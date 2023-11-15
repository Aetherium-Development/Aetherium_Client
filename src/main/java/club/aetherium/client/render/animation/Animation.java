package club.aetherium.client.render.animation;

import java.awt.*;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Animation {
    private Supplier<Float> length;
    private Supplier<Easing> easing;
    private FloatFunction customEasing;
    private long current;
    boolean state;
    public Animation(Supplier<Float> longSupplier, Supplier<Easing> easing) {
        this.length = longSupplier;
        this.easing = easing;
        customEasing = easing.get().func();
    }

    public Animation(Supplier<Float> longSupplier, FloatFunction customEasing) {
        this.length = longSupplier;
        this.customEasing = customEasing;
    }

    public static Animation make(Supplier<Float> longSupplier, Supplier<Easing> easing) {
        return new Animation(longSupplier, easing);
    }

    public static Animation custom(Supplier<Float> longSupplier, FloatFunction customEasing) {
        return new Animation(longSupplier, customEasing);
    }

    public Animation autostate(Supplier<Boolean> a_state) {
        setState(a_state.get());
        return this;
    }

    public float get() {
        return customEasing.get(linear());
    }

    public float linear() {
        float t = (System.currentTimeMillis() - current) / length.get();
        return state ? clamp((t)) : clamp((1f - t));
    }

    public void setState(boolean state) {
        float lin = linear();
        if(this.state != state) {
            current = state?(System.currentTimeMillis() - (long)(lin*length.get())):(System.currentTimeMillis()-(long)((1-lin)*length.get()));
        }
        this.state = state;
    }

    public boolean state() {
        return state;
    }

    public Color color(Color from, Color to) {
        return color(from, to, 1);
    }
    public Color color(Color from, Color to, float max) {
        float t = get() * max;
        return new Color(
                from.getRed() + (int) ((to.getRed() - from.getRed()) * t),
                from.getGreen() + (int) ((to.getGreen() - from.getGreen()) * t),
                from.getBlue() + (int) ((to.getBlue() - from.getBlue()) * t),
                from.getAlpha() + (int) ((to.getAlpha() - from.getAlpha()) * t)
        );
    }

    private float clamp(double in) {
        return in < 0 ? 0 : (float) Math.min(in, 1);
    }
}
