package club.aetherium.utils;

/**
 * @author refactoring
 * @date 15-11-2023
 * @project Aetherium Client
 */
public class MathUtil {
    public static float clamp(double value, double min, double max) {
        return (float)Math.min(Math.max(value, min), max);
    }
}