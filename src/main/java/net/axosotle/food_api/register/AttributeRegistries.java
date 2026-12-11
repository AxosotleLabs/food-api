package net.axosotle.food_api.register;

//? if fabric && >=1.21 {
/*import net.axosotle.food_api.FoodApi;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;

public class AttributeRegistries {
    public static final Holder<Attribute> MAX_HUNGER = create(FoodAttributes.MAX_HUNGER, FoodAttributes.maxHunger());
    public static final Holder<Attribute> HUNGER_RATE = create(FoodAttributes.HUNGER_RATE, FoodAttributes.hungerRate());
    public static final Holder<Attribute> SLOW_REGEN_THRESHOLD = create(FoodAttributes.SLOW_REGEN_THRESHOLD, FoodAttributes.slowRegenThreshold());
    public static final Holder<Attribute> FAST_REGEN_THRESHOLD = create(FoodAttributes.FAST_REGEN_THRESHOLD, FoodAttributes.fastRegenThreshold());
    public static final Holder<Attribute> SLOW_REGEN_SPEED = create(FoodAttributes.SLOW_REGEN_SPEED, FoodAttributes.slowRegenSpeed());
    public static final Holder<Attribute> FAST_REGEN_SPEED = create(FoodAttributes.FAST_REGEN_SPEED, FoodAttributes.fastRegenSpeed());

    public static void register() {
    }

    private static Holder<Attribute> create(String name, Attribute attribute) {
        return Registry.registerForHolder(BuiltInRegistries.ATTRIBUTE, ResourceLocation.fromNamespaceAndPath(FoodApi.MODID, name), attribute);
    }
}
*///?} else if fabric {
/*import net.axosotle.food_api.FoodApi;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;

import java.util.function.Supplier;

public class AttributeRegistries {
    public static final Supplier<Attribute> MAX_HUNGER = create(FoodAttributes.MAX_HUNGER, FoodAttributes.maxHunger());
    public static final Supplier<Attribute> HUNGER_RATE = create(FoodAttributes.HUNGER_RATE, FoodAttributes.hungerRate());
    public static final Supplier<Attribute> SLOW_REGEN_THRESHOLD = create(FoodAttributes.SLOW_REGEN_THRESHOLD, FoodAttributes.slowRegenThreshold());
    public static final Supplier<Attribute> FAST_REGEN_THRESHOLD = create(FoodAttributes.FAST_REGEN_THRESHOLD, FoodAttributes.fastRegenThreshold());
    public static final Supplier<Attribute> SLOW_REGEN_SPEED = create(FoodAttributes.SLOW_REGEN_SPEED, FoodAttributes.slowRegenSpeed());
    public static final Supplier<Attribute> FAST_REGEN_SPEED = create(FoodAttributes.FAST_REGEN_SPEED, FoodAttributes.fastRegenSpeed());

    public static void register() {
    }

    private static Supplier<Attribute> create(String name, Attribute attribute) {
        var registered = Registry.register(BuiltInRegistries.ATTRIBUTE, new ResourceLocation(FoodApi.MODID, name), attribute);
        return () -> registered;
    }
}
*///?} else if neoforge {
import net.axosotle.food_api.FoodApi;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.attributes.Attribute;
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

    public static final Holder<Attribute> MAX_HUNGER = ATTRIBUTES.register(FoodAttributes.MAX_HUNGER, FoodAttributes::maxHunger);
    public static final Holder<Attribute> HUNGER_RATE = ATTRIBUTES.register(FoodAttributes.HUNGER_RATE, FoodAttributes::hungerRate);
    public static final Holder<Attribute> SLOW_REGEN_THRESHOLD = ATTRIBUTES.register(FoodAttributes.SLOW_REGEN_THRESHOLD, FoodAttributes::slowRegenThreshold);
    public static final Holder<Attribute> FAST_REGEN_THRESHOLD = ATTRIBUTES.register(FoodAttributes.FAST_REGEN_THRESHOLD, FoodAttributes::fastRegenThreshold);
    public static final Holder<Attribute> SLOW_REGEN_SPEED = ATTRIBUTES.register(FoodAttributes.SLOW_REGEN_SPEED, FoodAttributes::slowRegenSpeed);
    public static final Holder<Attribute> FAST_REGEN_SPEED = ATTRIBUTES.register(FoodAttributes.FAST_REGEN_SPEED, FoodAttributes::fastRegenSpeed);

    public static void register(IEventBus eventBus) {
        ATTRIBUTES.register(eventBus);
    }

    @SubscribeEvent
    public static void onAttributeModification(EntityAttributeModificationEvent event) {
        for (DeferredHolder<Attribute, ? extends Attribute> entry : ATTRIBUTES.getEntries()) {
            event.add(/*? if >=26.2 {*//*net.minecraft.world.entity.EntityTypes*//*?} else {*/net.minecraft.world.entity.EntityType/*?}*/.PLAYER, entry);
        }
    }
}
//?} else {
/*import net.axosotle.food_api.FoodApi;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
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

    public static final RegistryObject<Attribute> MAX_HUNGER = ATTRIBUTES.register(FoodAttributes.MAX_HUNGER, FoodAttributes::maxHunger);
    public static final RegistryObject<Attribute> HUNGER_RATE = ATTRIBUTES.register(FoodAttributes.HUNGER_RATE, FoodAttributes::hungerRate);
    public static final RegistryObject<Attribute> SLOW_REGEN_THRESHOLD = ATTRIBUTES.register(FoodAttributes.SLOW_REGEN_THRESHOLD, FoodAttributes::slowRegenThreshold);
    public static final RegistryObject<Attribute> FAST_REGEN_THRESHOLD = ATTRIBUTES.register(FoodAttributes.FAST_REGEN_THRESHOLD, FoodAttributes::fastRegenThreshold);
    public static final RegistryObject<Attribute> SLOW_REGEN_SPEED = ATTRIBUTES.register(FoodAttributes.SLOW_REGEN_SPEED, FoodAttributes::slowRegenSpeed);
    public static final RegistryObject<Attribute> FAST_REGEN_SPEED = ATTRIBUTES.register(FoodAttributes.FAST_REGEN_SPEED, FoodAttributes::fastRegenSpeed);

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
*///?}
