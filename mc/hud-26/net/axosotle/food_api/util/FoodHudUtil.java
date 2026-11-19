package net.axosotle.food_api.util;

import net.axosotle.food_api.register.FoodIconRegistry;
import net.axosotle.food_api.util.FoodIconProvider.FoodIconType;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;

public final class FoodHudUtil {

    private FoodHudUtil() {
    }

    public static boolean isCustom(Player player) {
        return HungerUtil.getMaxFood(player) != FoodUtil.DEFAULT_FOOD || !FoodIconRegistry.isEmpty();
    }

    public static void render(GuiGraphicsExtractor graphics, Player player, int y, int x, int ticks) {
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

        for (int icon = 0; icon < FoodUtil.icons(maxFood); icon++) {
            int row = icon / FoodUtil.ICONS_PER_ROW;
            int col = icon % FoodUtil.ICONS_PER_ROW;

            int drawX = x - col * 8 - 9;
            int drawY = y - row * 10 + shake[col];
            int value = icon * 2 + 1;

            blit(graphics, player, col, row, emptyType, drawX, drawY);
            if (value < currentFood) blit(graphics, player, col, row, fullType, drawX, drawY);
            else if (value == currentFood) blit(graphics, player, col, row, halfType, drawX, drawY);
        }
    }

    private static void blit(GuiGraphicsExtractor graphics, Player player, int col, int row, FoodIconType type, int x, int y) {
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, FoodIconRegistry.resolve(player, col, row, type), x, y, 9, 9);
    }
}
