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

    private static final ResourceLocation VANILLA_ICONS = new ResourceLocation("textures/gui/icons.png");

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
            case EMPTY, HALF, FULL, EMPTY_HUNGER, HALF_HUNGER, FULL_HUNGER -> VANILLA_ICONS;
            case HALF_OVERLAY -> prefix("textures/gui/sprites/hud/food_half.png");
            case FULL_OVERLAY -> prefix("textures/gui/sprites/hud/food_full.png");
            case SATURATION   -> FoodApi.AS_LOADED ? AppleSkinCompat.getSaturationTexture() : VANILLA_ICONS;
        };
    }

    public static boolean isVanilla(ResourceLocation texture) {
        return VANILLA_ICONS.equals(texture);
    }

    public static ResourceLocation prefix(String path) {
        return new ResourceLocation(FoodApi.MODID, path);
    }

    private record Entry(ResourceLocation id, int priority, FoodIconProvider provider) {}
}
