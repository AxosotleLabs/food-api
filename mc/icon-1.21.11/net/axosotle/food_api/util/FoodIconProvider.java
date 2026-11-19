package net.axosotle.food_api.util;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;

public interface FoodIconProvider {

    @Nullable Identifier getSprite(Player player, int iconIndex, int row, FoodIconType type);

    enum FoodIconType {
        EMPTY,
        HALF,
        FULL,
        EMPTY_HUNGER,
        HALF_HUNGER,
        FULL_HUNGER,
        HALF_OVERLAY,
        FULL_OVERLAY,
        SATURATION
    }
}
