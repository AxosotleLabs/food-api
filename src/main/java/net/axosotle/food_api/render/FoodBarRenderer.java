package net.axosotle.food_api.render;

import net.axosotle.food_api.FoodApi;
import net.axosotle.food_api.register.FoodIconRegistry;
import net.axosotle.food_api.util.FoodIconProvider.FoodIconType;
import net.axosotle.food_api.util.FoodUtil;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
//? if overflowingbars
import net.axosotle.food_api.compat.OverflowingBarsCompat;
//? if >=1.21.6 {
/*import net.minecraft.client.renderer.RenderPipelines;
*///?} else if >=1.21.2 {
/*import net.minecraft.client.renderer.RenderType;
*///?} else
import com.mojang.blaze3d.systems.RenderSystem;

public final class FoodBarRenderer {
    private FoodBarRenderer() {
    }

    public static boolean isActive(Player player) {
        return HungerUtil.getMaxFood(player) != FoodUtil.DEFAULT_FOOD || !FoodIconRegistry.isEmpty();
    }

    public static boolean isOverlay() {
        //? if overflowingbars {
        return FoodApi.OB_LOADED;
        //?} else
        //return false;
    }

    public static int extraHeight(Player player) {
        if (isOverlay() || !isActive(player)) return 0;
        return (FoodUtil.rows(HungerUtil.getMaxFood(player)) - 1) * FoodUtil.ROW_HEIGHT;
    }

    public static int rowOffset(int row) {
        return isOverlay() ? 0 : -row * FoodUtil.ROW_HEIGHT;
    }

    public static int[] shake(Player player, int ticks) {
        int[] shake = new int[FoodUtil.ICONS_PER_ROW];
        var foodData = player.getFoodData();
        if (foodData.getSaturationLevel() <= 0.0F && ticks % (foodData.getFoodLevel() * 3 + 1) == 0) {
            var random = RandomSource.create(ticks);
            for (int col = 0; col < shake.length; col++) shake[col] = random.nextInt(3) - 1;
        }
        return shake;
    }

    public static void render(GuiGraphics guiGraphics, Player player, int x, int y, int ticks) {
        int maxFood = HungerUtil.getMaxFood(player);
        int currentFood = player.getFoodData().getFoodLevel();
        boolean hunger = player.hasEffect(MobEffects.HUNGER);
        boolean overlay = isOverlay();
        int[] shake = shake(player, ticks);
        //? if <1.21.2
        RenderSystem.enableBlend();
        for (int icon = 0; icon < FoodUtil.icons(maxFood); icon++) {
            int row = icon / FoodUtil.ICONS_PER_ROW;
            int col = icon % FoodUtil.ICONS_PER_ROW;
            boolean layered = overlay && row > 0;
            int drawX = x - col * 8 - 9;
            int drawY = y + rowOffset(row) + shake[col];
            int value = icon * 2 + 1;
            if (!layered) blit(guiGraphics, player, col, row, hunger ? FoodIconType.EMPTY_HUNGER : FoodIconType.EMPTY, drawX, drawY);
            if (value < currentFood) blit(guiGraphics, player, col, row, fullType(hunger, layered), drawX, drawY);
            else if (value == currentFood) blit(guiGraphics, player, col, row, halfType(hunger, layered), drawX, drawY);
        }
        //? if overflowingbars
        if (overlay) OverflowingBarsCompat.drawRowCount(guiGraphics, x + 10, y, currentFood);
        //? if <1.21.2
        RenderSystem.disableBlend();
    }

    private static FoodIconType fullType(boolean hunger, boolean layered) {
        if (hunger) return FoodIconType.FULL_HUNGER;
        return layered ? FoodIconType.FULL_OVERLAY : FoodIconType.FULL;
    }

    private static FoodIconType halfType(boolean hunger, boolean layered) {
        if (hunger) return FoodIconType.HALF_HUNGER;
        return layered ? FoodIconType.HALF_OVERLAY : FoodIconType.HALF;
    }

    private static void blit(GuiGraphics guiGraphics, Player player, int col, int row, FoodIconType type, int x, int y) {
        var sprite = FoodIconRegistry.resolve(player, col, row, type);
        //? if >=1.21.6 {
        /*guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, x, y, 9, 9);
        *///?} else if >=1.21.2 {
        /*guiGraphics.blitSprite(RenderType::guiTextured, sprite, x, y, 9, 9);
        *///?} else if >=1.21 {
        guiGraphics.blitSprite(sprite, x, y, 9, 9);
        //?} else {
        /*if (FoodIconRegistry.isVanilla(sprite)) guiGraphics.blit(sprite, x, y, vanillaU(type), 27, 9, 9);
        else guiGraphics.blit(sprite, x, y, 0, 0, 9, 9, 9, 9);
        *///?}
    }

    //? if <1.21 {
    /*private static int vanillaU(FoodIconType type) {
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
    *///?}
}
