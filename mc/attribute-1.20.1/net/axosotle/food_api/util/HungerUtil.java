package net.axosotle.food_api.util;

import net.axosotle.food_api.register.AttributeRegistries;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;

public final class HungerUtil {

    private HungerUtil() {
    }

    public static int getMaxFood(Player player) {
        if (player == null) return FoodUtil.DEFAULT_FOOD;
        AttributeInstance attr = player.getAttribute(AttributeRegistries.MAX_HUNGER.get());
        return attr == null ? FoodUtil.DEFAULT_FOOD : FoodUtil.clampFood(attr.getValue());
    }

    public static double getHungerRate(Player player) {
        if (player == null) return FoodUtil.DEFAULT_RATE;
        AttributeInstance attr = player.getAttribute(AttributeRegistries.HUNGER_RATE.get());
        return attr == null ? FoodUtil.DEFAULT_RATE : attr.getValue();
    }

    public static float getExhaustionThreshold(Player player) {
        return FoodUtil.exhaustionThreshold(getHungerRate(player));
    }
}
