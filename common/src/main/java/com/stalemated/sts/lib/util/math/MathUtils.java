package com.stalemated.sts.lib.util.math;

/**
 * Small math helpers. Inlined from S-Lib (MIT, Copyright (c) 2026 Stalemated) so that this fork
 * has no S-Lib dependency.
 */
public final class MathUtils {

    private MathUtils() {}

    public static int clamp(int value, int min, int max) {
        if (min > max) throw new IllegalArgumentException("min (" + min + ") > max (" + max + ")");

        if (value < min) return min;
        return Math.min(value, max);
    }

    public static float clamp(float value, float min, float max) {
        if (!(min <= max)) throw new IllegalArgumentException("min (" + min + ") must not be NaN or greater than max (" + max + ")");

        if (value < min) return min;
        return Math.min(value, max);
    }

    public static double clamp(double value, double min, double max) {
        if (!(min <= max)) throw new IllegalArgumentException("min (" + min + ") must not be NaN or greater than max (" + max + ")");

        if (value < min) return min;
        return Math.min(value, max);
    }

    public static float roundFloat(float value, int decimalPlaces) {
        return (float) roundDouble(value, decimalPlaces);
    }

    public static double roundDouble(double value, int decimalPlaces) {
        if (!Double.isFinite(value)) return value;
        double factor = Math.pow(10, decimalPlaces);
        return Math.round(value * factor) / factor;
    }

    public static double lerp(double start, double end, double t) {
        return start + (end - start) * t;
    }

    public static double easeOutCubic(double t) {
        return 1.0 - Math.pow(1.0 - t, 3.0);
    }

    public static double easeOutExpo(double t) {
        return t == 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * t);
    }
}
