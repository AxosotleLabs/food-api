package net.axosotle.food_api.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.axosotle.food_api.register.FoodIconRegistry;
import net.axosotle.food_api.util.FoodIconProvider.FoodIconType;
import net.axosotle.food_api.util.FoodUtil;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;

public final class FoodBarRenderer {

    private FoodBarRenderer() {
    }

    public static boolean isActive(Player player) {
        return HungerUtil.getMaxFood(player) != FoodUtil.DEFAULT_FOOD || !FoodIconRegistry.isEmpty();
    }

    public static void render(GuiGraphics guiGraphics, Player player, int x, int y, int ticks) {
        int maxFood = HungerUtil.getMaxFood(player);
        var foodData = player.getFoodData();
        int currentFood = foodData.getFoodLevel();
        boolean hunger = player.hasEffect(MobEffects.HUNGER);

        int[] shake = new int[FoodUtil.ICONS_PER_ROW];
        if (foodData.getSaturationLevel() <= 0.0F && ticks % (currentFood * 3 + 1) == 0) {
            var random = RandomSource.create(ticks);
            for (int col = 0; col < shake.length; col++) shake[col] = random.nextInt(3) - 1;
        }

        var emptyType = hunger ? FoodIconType.EMPTY_HUNGER : FoodIconType.EMPTY;
        var halfType = hunger ? FoodIconType.HALF_HUNGER : FoodIconType.HALF;
        var fullType = hunger ? FoodIconType.FULL_HUNGER : FoodIconType.FULL;

        RenderSystem.enableBlend();

        for (int icon = 0; icon < FoodUtil.icons(maxFood); icon++) {
            int row = icon / FoodUtil.ICONS_PER_ROW;
            int col = icon % FoodUtil.ICONS_PER_ROW;

            int drawX = x - col * 8 - 9;
            int drawY = y - row * 10 + shake[col];
            int value = icon * 2 + 1;

            blit(guiGraphics, player, col, row, emptyType, drawX, drawY);
            if (value < currentFood) blit(guiGraphics, player, col, row, fullType, drawX, drawY);
            else if (value == currentFood) blit(guiGraphics, player, col, row, halfType, drawX, drawY);
        }

        RenderSystem.disableBlend();
    }

    private static void blit(GuiGraphics guiGraphics, Player player, int col, int row, FoodIconType type, int x, int y) {
        var texture = FoodIconRegistry.resolve(player, col, row, type);
        if (FoodIconRegistry.isVanilla(texture)) guiGraphics.blit(texture, x, y, u(type), 27, 9, 9);
        else guiGraphics.blit(texture, x, y, 0, 0, 9, 9, 9, 9);
    }

    private static int u(FoodIconType type) {
        return switch (type) {
            case EMPTY        -> 16;
            case HALF         -> 61;
            case FULL         -> 52;
            case EMPTY_HUNGER -> 133;
            case HALF_HUNGER  -> 97;
            case FULL_HUNGER  -> 88;
            default           -> 0;
        };
    }
}
