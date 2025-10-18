package com.vidisha.helloutils;

public final class StringUtils {
    private StringUtils() {}
    public static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
    public static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0,1).toUpperCase() + s.substring(1);
    }
    public static String reverse(String s) {
        if (s == null) return null;
        return new StringBuilder(s).reverse().toString();
    }
}
