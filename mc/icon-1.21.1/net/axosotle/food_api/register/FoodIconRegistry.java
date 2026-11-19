package net.axosotle.food_api.register;

import net.axosotle.food_api.FoodApi;
import net.axosotle.food_api.compat.AppleSkinCompat;
import net.axosotle.food_api.util.FoodIconProvider;
import net.axosotle.food_api.util.FoodIconProvider.FoodIconType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class FoodIconRegistry {

    private static final List<Entry> PROVIDERS = new ArrayList<>();


    private FoodIconRegistry() {
    }

    public static void register(ResourceLocation id, int priority, FoodIconProvider provider) {
        PROVIDERS.removeIf(e -> e.id().equals(id));
        PROVIDERS.add(new Entry(id, priority, provider));
        PROVIDERS.sort(Comparator.comparingInt(Entry::priority).reversed());
    }

    public static boolean isEmpty() {
        return PROVIDERS.isEmpty();
    }

    public static ResourceLocation resolve(Player player, int iconIndex, int row, FoodIconType type) {
        for (Entry entry : PROVIDERS) {
            var sprite = entry.provider().getSprite(player, iconIndex, row, type);
            if (sprite != null) return sprite;
        }
        return getVanillaSprite(type);
    }

    public static ResourceLocation getVanillaSprite(FoodIconType type) {
        return switch (type) {
            case EMPTY        -> vanilla("hud/food_empty");
            case HALF         -> vanilla("hud/food_half");
            case FULL         -> vanilla("hud/food_full");
            case EMPTY_HUNGER -> vanilla("hud/food_empty_hunger");
            case HALF_HUNGER  -> vanilla("hud/food_half_hunger");
            case FULL_HUNGER  -> vanilla("hud/food_full_hunger");
            case HALF_OVERLAY -> prefix("hud/food_half");
            case FULL_OVERLAY -> prefix("hud/food_full");
            case SATURATION   -> FoodApi.AS_LOADED ? AppleSkinCompat.getSaturationTexture() : vanilla("hud/food_empty");
        };
    }

    public static ResourceLocation prefix(String path) {
        return ResourceLocation.fromNamespaceAndPath(FoodApi.MODID, path);
    }

    private static ResourceLocation vanilla(String path) {
        return ResourceLocation.withDefaultNamespace(path);
    }

    private record Entry(ResourceLocation id, int priority, FoodIconProvider provider) {}
}
