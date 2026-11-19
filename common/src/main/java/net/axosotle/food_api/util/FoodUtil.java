package net.axosotle.food_api.util;

public final class FoodUtil {
    public static final int DEFAULT_FOOD = 20;
    public static final int MIN_FOOD = 1;
    public static final int MAX_FOOD = 40;
    public static final double DEFAULT_RATE = 1;
    public static final double MAX_RATE = 10;
    public static final float EXHAUSTION = 4.0F;
    public static final float NO_EXHAUSTION = 41.0F;
    public static final int ICONS_PER_ROW = 10;


    private FoodUtil() {
    }

    public static int clampFood(double value) {
        return Math.max(MIN_FOOD, Math.min(MAX_FOOD, (int) value));
    }

    public static float exhaustionThreshold(double rate) {
        return rate <= 0.0 ? NO_EXHAUSTION : (float) (EXHAUSTION / rate);
    }

    public static int icons(int maxFood) {
        return (maxFood + 1) / 2;
    }

    public static int rows(int maxFood) {
        return (icons(maxFood) + ICONS_PER_ROW - 1) / ICONS_PER_ROW;
    }
}
