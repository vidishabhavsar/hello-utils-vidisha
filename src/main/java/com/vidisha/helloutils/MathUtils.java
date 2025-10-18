package com.vidisha.helloutils;

public final class MathUtils {
    private MathUtils() {}
    public static double average(double... values) {
        if (values == null || values.length == 0)
            throw new IllegalArgumentException("values must not be empty");
        double sum = 0;
        for (double v : values) sum += v;
        return sum / values.length;
    }
    public static int clamp(int x, int min, int max) {
        if (min > max) throw new IllegalArgumentException("min > max");
        return Math.max(min, Math.min(max, x));
    }
    public static double percent(double part, double whole) {
        if (whole == 0) return 0.0;
        return (part / whole) * 100.0;
    }
}
