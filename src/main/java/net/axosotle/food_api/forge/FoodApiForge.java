/*!stonecutter-disabled
package net.axosotle.food_api.forge;

import net.axosotle.food_api.FoodApi;
import net.axosotle.food_api.register.AttributeRegistries;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FoodApi.MODID)
public class FoodApiForge {

    public FoodApiForge() {
        var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        FoodApi.init(ModList.get()::isLoaded);
        AttributeRegistries.register(modEventBus);

    }
}
*/