package net.axosotle.food_api.register;

import net.axosotle.food_api.FoodApi;
import net.axosotle.food_api.util.FoodUtil;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = FoodApi.MODID)
public class AttributeRegistries {

    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(Registries.ATTRIBUTE, FoodApi.MODID);

    public static final Holder<Attribute> MAX_HUNGER = ATTRIBUTES.register("max_hunger",
            () -> new RangedAttribute(FoodApi.MODID + ":max_hunger", FoodUtil.DEFAULT_FOOD, FoodUtil.MIN_FOOD, FoodUtil.MAX_FOOD).setSyncable(true));

    public static final Holder<Attribute> HUNGER_RATE = ATTRIBUTES.register("hunger_rate",
            () -> new RangedAttribute(FoodApi.MODID + ":hunger_rate", FoodUtil.DEFAULT_RATE, 0, FoodUtil.MAX_RATE).setSyncable(true));

    public static void register(IEventBus eventBus) {
        ATTRIBUTES.register(eventBus);
    }

    @SubscribeEvent
    public static void onAttributeModification(EntityAttributeModificationEvent event) {
        for (DeferredHolder<Attribute, ? extends Attribute> entry : ATTRIBUTES.getEntries()) {
            event.add(EntityTypes.PLAYER, entry);
        }
    }
}
