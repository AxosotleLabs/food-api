package net.axosotle.food_api.compat;

import net.axosotle.food_api.render.FoodBarRenderer;
import net.axosotle.food_api.util.FoodUtil;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import squeek.appleskin.helpers.TextureHelper;
import squeek.appleskin.util.IntPoint;

import java.util.List;

public final class AppleSkinCompat {
    private AppleSkinCompat() {
    }

    public static ResourceLocation getSaturationTexture() {
        return TextureHelper.MOD_ICONS;
    }

    public static void fillFoodOffsets(List<IntPoint> offsets, Player player, int ticks) {
        if (player == null || !FoodBarRenderer.isActive(player)) return;
        int icons = FoodUtil.icons(HungerUtil.getMaxFood(player));
        int[] shake = FoodBarRenderer.shake(player, ticks);
        while (offsets.size() < icons) offsets.add(null);
        for (int icon = 0; icon < icons; icon++) {
            var point = offsets.get(icon);
            if (point == null) {
                point = new IntPoint();
                offsets.set(icon, point);
            }
            int col = icon % FoodUtil.ICONS_PER_ROW;
            point.x = -col * 8 - 9;
            point.y = FoodBarRenderer.rowOffset(icon / FoodUtil.ICONS_PER_ROW) + shake[col];
        }
    }
}
