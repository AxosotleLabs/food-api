package net.axosotle.food_api.util;

public final class FoodUtil {
    public static final int DEFAULT_FOOD = 20;
    public static final int MIN_FOOD = 1;
    public static final int MAX_FOOD = 100;
    public static final double DEFAULT_RATE = 1;
    public static final double MAX_RATE = 10;
    public static final float EXHAUSTION = 4.0F;
    public static final float NO_EXHAUSTION = 41.0F;
    public static final int DEFAULT_SLOW_REGEN_THRESHOLD = 18;
    public static final int DEFAULT_FAST_REGEN_THRESHOLD = 20;
    public static final double DEFAULT_REGEN_SPEED = 1;
    public static final double MAX_REGEN_SPEED = 10;
    public static final int SLOW_REGEN_INTERVAL = 80;
    public static final int FAST_REGEN_INTERVAL = 10;
    public static final int ICONS_PER_ROW = 10;
    public static final int ROW_HEIGHT = 10;

    private FoodUtil() {
    }

    public static int clampFood(double value) {
        return Math.max(MIN_FOOD, Math.min(MAX_FOOD, (int) value));
    }

    public static float exhaustionThreshold(double rate) {
        return rate <= 0.0 ? NO_EXHAUSTION : (float) (EXHAUSTION / rate);
    }

    public static int regenThreshold(double value, int maxFood) {
        return Math.max(0, Math.min(maxFood, (int) value));
    }

    public static int regenInterval(int interval, double speed) {
        if (speed <= 0.0) return Integer.MAX_VALUE;
        return Math.max(1, (int) Math.round(interval / speed));
    }

    public static int icons(int maxFood) {
        return (maxFood + 1) / 2;
    }

    public static int rows(int maxFood) {
        return (icons(maxFood) + ICONS_PER_ROW - 1) / ICONS_PER_ROW;
    }
}
