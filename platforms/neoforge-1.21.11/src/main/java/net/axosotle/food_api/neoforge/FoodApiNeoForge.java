package net.axosotle.food_api.neoforge;

import net.axosotle.food_api.FoodApi;
import net.axosotle.food_api.register.AttributeRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;

@Mod(FoodApi.MODID)
public class FoodApiNeoForge {

    public FoodApiNeoForge(IEventBus modEventBus, ModContainer modContainer) {

        FoodApi.init(ModList.get()::isLoaded);
        AttributeRegistries.register(modEventBus);

    }
}
