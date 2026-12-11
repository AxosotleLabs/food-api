/*!stonecutter-disabled
package net.axosotle.food_api.fabric;

import net.axosotle.food_api.FoodApi;
import net.axosotle.food_api.register.AttributeRegistries;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class FoodApiFabric implements ModInitializer {

    @Override
    public void onInitialize() {

        FoodApi.init(FabricLoader.getInstance()::isModLoaded);
        AttributeRegistries.register();

    }
}
*/