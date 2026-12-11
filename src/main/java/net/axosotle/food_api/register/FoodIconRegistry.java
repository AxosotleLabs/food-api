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
    public static final List<String> ROW_TIERS = List.of("green", "aqua", "purple", "pink");
    private static final List<Entry> PROVIDERS = new ArrayList<>();
    //? if <1.21
    //private static final ResourceLocation VANILLA_ICONS = new ResourceLocation("textures/gui/icons.png");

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
        return getDefaultSprite(type, row);
    }

    public static ResourceLocation getDefaultSprite(FoodIconType type, int row) {
        return switch (type) {
            case FULL_OVERLAY -> getRowSprite("food_full", Math.max(1, row));
            case HALF_OVERLAY -> getRowSprite("food_half", Math.max(1, row));
            default -> getVanillaSprite(type);
        };
    }

    public static ResourceLocation getRowSprite(String name, int row) {
        return sprite(name + "_" + ROW_TIERS.get((row - 1) % ROW_TIERS.size()));
    }

    public static ResourceLocation getVanillaSprite(FoodIconType type) {
        //? if >=1.21 {
        return switch (type) {
            case EMPTY        -> vanilla("hud/food_empty");
            case HALF         -> vanilla("hud/food_half");
            case FULL         -> vanilla("hud/food_full");
            case EMPTY_HUNGER -> vanilla("hud/food_empty_hunger");
            case HALF_HUNGER  -> vanilla("hud/food_half_hunger");
            case FULL_HUNGER  -> vanilla("hud/food_full_hunger");
            case HALF_OVERLAY -> getRowSprite("food_half", 1);
            case FULL_OVERLAY -> getRowSprite("food_full", 1);
            case SATURATION   -> FoodApi.AS_LOADED ? AppleSkinCompat.getSaturationTexture() : vanilla("hud/food_empty");
        };
        //?} else {
        /*return switch (type) {
            case EMPTY, HALF, FULL, EMPTY_HUNGER, HALF_HUNGER, FULL_HUNGER -> VANILLA_ICONS;
            case HALF_OVERLAY -> getRowSprite("food_half", 1);
            case FULL_OVERLAY -> getRowSprite("food_full", 1);
            case SATURATION   -> FoodApi.AS_LOADED ? AppleSkinCompat.getSaturationTexture() : VANILLA_ICONS;
        };
        *///?}
    }

    //? if <1.21 {
    /*public static boolean isVanilla(ResourceLocation texture) {
        return VANILLA_ICONS.equals(texture);
    }
    *///?}

    public static ResourceLocation prefix(String path) {
        //? if >=1.21 {
        return ResourceLocation.fromNamespaceAndPath(FoodApi.MODID, path);
        //?} else
        //return new ResourceLocation(FoodApi.MODID, path);
    }

    private static ResourceLocation sprite(String name) {
        //? if >=1.21 {
        return prefix("hud/" + name);
        //?} else
        //return prefix("textures/gui/sprites/hud/" + name + ".png");
    }

    //? if >=1.21 {
    private static ResourceLocation vanilla(String path) {
        return ResourceLocation.withDefaultNamespace(path);
    }
    //?}

    private record Entry(ResourceLocation id, int priority, FoodIconProvider provider) {}
}
