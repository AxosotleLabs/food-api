package net.axosotle.food_api.register;

import net.axosotle.food_api.FoodApi;
import net.axosotle.food_api.util.FoodUtil;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

public final class FoodAttributes {
    public static final String MAX_HUNGER = "max_hunger";
    public static final String HUNGER_RATE = "hunger_rate";
    public static final String SLOW_REGEN_THRESHOLD = "slow_regen_threshold";
    public static final String FAST_REGEN_THRESHOLD = "fast_regen_threshold";
    public static final String SLOW_REGEN_SPEED = "slow_regen_speed";
    public static final String FAST_REGEN_SPEED = "fast_regen_speed";

    private FoodAttributes() {
    }

    public static Attribute maxHunger() {
        return create(MAX_HUNGER, FoodUtil.DEFAULT_FOOD, FoodUtil.MIN_FOOD, FoodUtil.MAX_FOOD);
    }

    public static Attribute hungerRate() {
        return create(HUNGER_RATE, FoodUtil.DEFAULT_RATE, 0, FoodUtil.MAX_RATE);
    }

    public static Attribute slowRegenThreshold() {
        return create(SLOW_REGEN_THRESHOLD, FoodUtil.DEFAULT_SLOW_REGEN_THRESHOLD, 0, FoodUtil.MAX_FOOD);
    }

    public static Attribute fastRegenThreshold() {
        return create(FAST_REGEN_THRESHOLD, FoodUtil.DEFAULT_FAST_REGEN_THRESHOLD, 0, FoodUtil.MAX_FOOD);
    }

    public static Attribute slowRegenSpeed() {
        return create(SLOW_REGEN_SPEED, FoodUtil.DEFAULT_REGEN_SPEED, 0, FoodUtil.MAX_REGEN_SPEED);
    }

    public static Attribute fastRegenSpeed() {
        return create(FAST_REGEN_SPEED, FoodUtil.DEFAULT_REGEN_SPEED, 0, FoodUtil.MAX_REGEN_SPEED);
    }

    private static Attribute create(String name, double value, double min, double max) {
        return new RangedAttribute("attribute.name." + FoodApi.MODID + "." + name, value, min, max).setSyncable(true);
    }
}
