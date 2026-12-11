package net.axosotle.food_api.util;

import net.axosotle.food_api.register.AttributeRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
//? if >=1.21 {
import net.minecraft.core.Holder;
//?} else
//import java.util.function.Supplier;

public final class HungerUtil {
    private HungerUtil() {
    }

    public static int getMaxFood(Player player) {
        return FoodUtil.clampFood(value(player, AttributeRegistries.MAX_HUNGER, FoodUtil.DEFAULT_FOOD));
    }

    public static double getHungerRate(Player player) {
        return value(player, AttributeRegistries.HUNGER_RATE, FoodUtil.DEFAULT_RATE);
    }

    public static float getExhaustionThreshold(Player player) {
        return FoodUtil.exhaustionThreshold(getHungerRate(player));
    }

    public static int getSlowRegenThreshold(Player player) {
        return FoodUtil.regenThreshold(value(player, AttributeRegistries.SLOW_REGEN_THRESHOLD, FoodUtil.DEFAULT_SLOW_REGEN_THRESHOLD), getMaxFood(player));
    }

    public static int getFastRegenThreshold(Player player) {
        return FoodUtil.regenThreshold(value(player, AttributeRegistries.FAST_REGEN_THRESHOLD, FoodUtil.DEFAULT_FAST_REGEN_THRESHOLD), getMaxFood(player));
    }

    public static double getSlowRegenSpeed(Player player) {
        return value(player, AttributeRegistries.SLOW_REGEN_SPEED, FoodUtil.DEFAULT_REGEN_SPEED);
    }

    public static double getFastRegenSpeed(Player player) {
        return value(player, AttributeRegistries.FAST_REGEN_SPEED, FoodUtil.DEFAULT_REGEN_SPEED);
    }

    public static int getSlowRegenInterval(Player player) {
        return FoodUtil.regenInterval(FoodUtil.SLOW_REGEN_INTERVAL, getSlowRegenSpeed(player));
    }

    public static int getFastRegenInterval(Player player) {
        return FoodUtil.regenInterval(FoodUtil.FAST_REGEN_INTERVAL, getFastRegenSpeed(player));
    }

    private static double value(Player player, /*? if >=1.21 {*/Holder<Attribute>/*?} else {*//*Supplier<Attribute>*//*?}*/ attribute, double fallback) {
        if (player == null) return fallback;
        var instance = player.getAttribute(attribute/*? if <1.21 {*//*.get()*//*?}*/);
        return instance == null ? fallback : instance.getValue();
    }
}
