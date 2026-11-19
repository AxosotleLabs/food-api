package net.axosotle.food_api.register;

import net.axosotle.food_api.FoodApi;
import net.axosotle.food_api.util.FoodUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

public class AttributeRegistries {

    public static final Holder<Attribute> MAX_HUNGER = register("max_hunger",
            new RangedAttribute(FoodApi.MODID + ":max_hunger", FoodUtil.DEFAULT_FOOD, FoodUtil.MIN_FOOD, FoodUtil.MAX_FOOD).setSyncable(true));

    public static final Holder<Attribute> HUNGER_RATE = register("hunger_rate",
            new RangedAttribute(FoodApi.MODID + ":hunger_rate", FoodUtil.DEFAULT_RATE, 0, FoodUtil.MAX_RATE).setSyncable(true));

    private static Holder<Attribute> register(String name, Attribute attribute) {
        return Registry.registerForHolder(BuiltInRegistries.ATTRIBUTE, ResourceLocation.fromNamespaceAndPath(FoodApi.MODID, name), attribute);
    }

    public static void register() {
    }
}
