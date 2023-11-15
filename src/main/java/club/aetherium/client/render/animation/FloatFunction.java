package club.aetherium.client.render.animation;

public interface FloatFunction<INPUT extends Float> {
    float get(INPUT input);
}
