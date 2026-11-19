package net.axosotle.food_api.register;

import net.axosotle.food_api.FoodApi;
import net.axosotle.food_api.util.FoodUtil;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

import java.util.function.Supplier;

public class AttributeRegistries {

    private static final Attribute MAX_HUNGER_ATTRIBUTE =
            new RangedAttribute(FoodApi.MODID + ":max_hunger", FoodUtil.DEFAULT_FOOD, FoodUtil.MIN_FOOD, FoodUtil.MAX_FOOD).setSyncable(true);

    private static final Attribute HUNGER_RATE_ATTRIBUTE =
            new RangedAttribute(FoodApi.MODID + ":hunger_rate", FoodUtil.DEFAULT_RATE, 0, FoodUtil.MAX_RATE).setSyncable(true);

    public static final Supplier<Attribute> MAX_HUNGER = () -> MAX_HUNGER_ATTRIBUTE;

    public static final Supplier<Attribute> HUNGER_RATE = () -> HUNGER_RATE_ATTRIBUTE;

    public static void register() {
        Registry.register(BuiltInRegistries.ATTRIBUTE, new ResourceLocation(FoodApi.MODID, "max_hunger"), MAX_HUNGER_ATTRIBUTE);
        Registry.register(BuiltInRegistries.ATTRIBUTE, new ResourceLocation(FoodApi.MODID, "hunger_rate"), HUNGER_RATE_ATTRIBUTE);
    }
}
