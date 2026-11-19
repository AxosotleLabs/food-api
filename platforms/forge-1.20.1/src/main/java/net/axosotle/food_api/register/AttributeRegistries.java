package net.axosotle.food_api.register;

import net.axosotle.food_api.FoodApi;
import net.axosotle.food_api.util.FoodUtil;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = FoodApi.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class AttributeRegistries {

    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(ForgeRegistries.ATTRIBUTES, FoodApi.MODID);

    public static final RegistryObject<Attribute> MAX_HUNGER = ATTRIBUTES.register("max_hunger",
            () -> new RangedAttribute(FoodApi.MODID + ":max_hunger", FoodUtil.DEFAULT_FOOD, FoodUtil.MIN_FOOD, FoodUtil.MAX_FOOD).setSyncable(true));

    public static final RegistryObject<Attribute> HUNGER_RATE = ATTRIBUTES.register("hunger_rate",
            () -> new RangedAttribute(FoodApi.MODID + ":hunger_rate", FoodUtil.DEFAULT_RATE, 0, FoodUtil.MAX_RATE).setSyncable(true));

    public static void register(IEventBus eventBus) {
        ATTRIBUTES.register(eventBus);
    }

    @SubscribeEvent
    public static void onAttributeModification(EntityAttributeModificationEvent event) {
        for (RegistryObject<Attribute> entry : ATTRIBUTES.getEntries()) {
            event.add(EntityType.PLAYER, entry.get());
        }
    }
}
