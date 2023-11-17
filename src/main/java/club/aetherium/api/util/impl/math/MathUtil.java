package club.aetherium.api.util.impl.math;

/**
 * @author refactoring
 * @date 02-11-2023
 * @project Aetherium_Client
 */
public class MathUtil {
    public static Double interpolate(double oldValue, double newValue, double interpolationValue){
        return (oldValue + (newValue - oldValue) * interpolationValue);
    }

    public static float interpolateFloat(float oldValue, float newValue, double interpolationValue){
        return interpolate(oldValue, newValue, (float) interpolationValue).floatValue();
    }

    public static int interpolateInt(int oldValue, int newValue, double interpolationValue){
        return interpolate(oldValue, newValue, (float) interpolationValue).intValue();
    }


    public static float clamp(float number, float min, float max) {
        return number < min ? min : Math.min(number, max);
    }
}