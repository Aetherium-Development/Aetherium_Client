package club.aetherium.client.render.animation;

import lombok.Getter;
import lombok.experimental.Accessors;
import static java.lang.Math.*;

@Accessors(fluent = true)
public enum Easing {
    LINEAR(in -> in),
    SINE_IN(in -> (float) (1f - cos((in * PI) / 2))),
    SINE_OUT(in -> (float) (sin((in * PI) / 2))),
    SINE_IN_OUT(in -> (float) (-(cos(PI * in) - 1) / 2)),
    QUAD_IN(in -> (float) pow(in,2)),
    QUAD_OUT(in -> (float) (1-pow((1-in), 2))),
    QUAD_IN_OUT(in -> (float) (in < 0.5 ? 2 * pow(in,2) : 1 - pow(-2 * in + 2, 2) / 2)),
    CUBIC_IN(in -> (float) pow(in,3)),
    CUBIC_OUT(in -> (float) (1-pow((1-in), 3))),
    CUBIC_IN_OUT(in -> (float) (in < 0.5 ? 4 * pow(in,3) : 1 - pow(-2 * in + 2, 3) / 2)),
    QUART_IN(in -> (float) pow(in,4)),
    QUART_OUT(in -> (float) (1-pow((1-in), 4))),
    QUART_IN_OUT(in -> (float) (in < 0.5 ? 8 * pow(in,4) : 1 - pow(-2 * in + 2, 4) / 2)),
    QUINT_IN(in -> (float) pow(in,5)),
    QUINT_OUT(in -> (float) (1-pow((1-in), 5))),
    QUINT_IN_OUT(in -> (float) (in < 0.5 ? 16 * pow(in,5) : 1 - pow(-2 * in + 2, 5) / 2)),
    EXPO_IN(in -> (float) (pow(2,10*in-10))),
    EXPO_OUT(in -> (float) (1-pow(2,10*in-10))),
    EXPO_IN_OUT(in -> (float) (in < 0.5 ? pow(2, 20 * in - 10) / 2 : (2 - pow(2, -20 * in + 10) / 2))),
    CIRC_IN(in -> (float) (1-sqrt(1-pow(in,2)))),
    CIRC_OUT(in -> (float) (sqrt(1-pow(in-1,2)))),
    CIRC_IN_OUT(in -> (float) (in < 0.5 ? (1 - sqrt(1 - pow(2 * in, 2))) / 2 :  (sqrt(1 - pow(-2 * in + 2, 2)) + 1) / 2)),
    BACK_IN(in -> (float) (2.70158 * pow(in,3) - 1.70158 * pow(in, 2))),
    BACK_OUT(in -> (float) (2.70158 * pow(in-1,3) - 1.70158 * pow(in-1, 2))),
    BACK_IN_OUT(in -> (float) (in < 0.5 ? (pow(2 * in, 2) * ((2.5949095 + 1) * 2 * in - 2.5949095)) / 2 : (pow(2 * in - 2, 2) * ((2.5949095 + 1) * (in * 2 - 2) + 2.5949095) + 2) / 2)),
    ELASTIC_IN(in -> (float) (-pow(2,10*in-10)*sin(in*10-10.75)*(PI*2)/3)),
    ELASTIC_OUT(in -> (float) (pow(2,-10*in)*sin(in*10-0)*(PI*2)/3)+1),
    ELASTIC_IN_OUT(in -> (float) (in < 0.5 ? -(pow(2, 20 * in - 10) * sin((20 * in - 11.125) * (PI*2)/4.5)) / 2 : (pow(2, -20 * in + 10) * sin((20 * in - 11.125) * (PI*2)/4.5)) / 2 + 1)),
    BOUNCE_OUT(in -> (float) (bounceOut(in))),
    BOUNCE_IN(in -> (float) (1-bounceOut(1-in))),
    BOUNCE_IN_OUT(in -> (float) (in < 0.5 ? (1-bounceOut(1-in*2)/2) : (1+bounceOut(in*2+1)/2)));

    @Getter
    private FloatFunction func;
    Easing(FloatFunction func) {
        this.func = func;
    }

    private static double bounceOut(double in) {
        double n1 = 7.5625;
        double d1 = 2.75;

        if (in < 1 / d1) {
            return n1 * in * in;
        } else if (in < 2 / d1) {
            return n1 * (in -= 1.5 / d1) * in + 0.75;
        } else if (in < 2.5 / d1) {
            return n1 * (in -= 2.25 / d1) * in + 0.9375;
        } else {
            return n1 * (in -= 2.625 / d1) * in + 0.984375;
        }
    }
}
