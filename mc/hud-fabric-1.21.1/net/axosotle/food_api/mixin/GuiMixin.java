package net.axosotle.food_api.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.axosotle.food_api.FoodApi;
import net.axosotle.food_api.compat.OverflowingBarsCompat;
import net.axosotle.food_api.register.FoodIconRegistry;
import net.axosotle.food_api.util.FoodIconProvider.FoodIconType;
import net.axosotle.food_api.util.FoodUtil;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {

    @Shadow
    public abstract int getGuiTicks();

    @Shadow
    protected abstract Player getCameraPlayer();

    @Shadow
    protected abstract LivingEntity getPlayerVehicleWithHealth();

    @Shadow
    protected abstract int getVehicleMaxHearts(LivingEntity vehicle);

    @ModifyVariable(
            method = "renderPlayerHealth",
            at = @At(
                    value = "INVOKE_STRING",
                    target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V",
                    args = "ldc=air"
            ),
            index = 15
    )
    private int food_api$shiftAir(int airY) {
        if (FoodApi.OB_LOADED) return airY;
        var player = getCameraPlayer();
        if (player == null || getVehicleMaxHearts(getPlayerVehicleWithHealth()) != 0) return airY;
        return HungerUtil.getMaxFood(player) > FoodUtil.DEFAULT_FOOD ? airY - 10 : airY;
    }

    @Inject(method = "renderFood", at = @At("HEAD"), cancellable = true)
    private void food_api$renderFood(GuiGraphics guiGraphics, Player player, int y, int x, CallbackInfo ci) {
        int maxFood = HungerUtil.getMaxFood(player);
        if (maxFood == FoodUtil.DEFAULT_FOOD && FoodIconRegistry.isEmpty()) return;
        ci.cancel();

        var foodData = player.getFoodData();
        int currentFood = foodData.getFoodLevel();
        boolean hunger = player.hasEffect(MobEffects.HUNGER);
        int ticks = getGuiTicks();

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
            boolean overlay = FoodApi.OB_LOADED && row == 1;

            int drawX = x - col * 8 - 9;
            int drawY = (overlay ? y : y - row * 10) + shake[col];
            int value = icon * 2 + 1;

            if (overlay) {
                if (value < currentFood) food_api$blit(guiGraphics, player, col, row, FoodIconType.FULL_OVERLAY, drawX, drawY);
                else if (value == currentFood) food_api$blit(guiGraphics, player, col, row, FoodIconType.HALF_OVERLAY, drawX, drawY);
                continue;
            }

            food_api$blit(guiGraphics, player, col, row, emptyType, drawX, drawY);
            if (value < currentFood) food_api$blit(guiGraphics, player, col, row, fullType, drawX, drawY);
            else if (value == currentFood) food_api$blit(guiGraphics, player, col, row, halfType, drawX, drawY);
        }

        if (FoodApi.OB_LOADED) OverflowingBarsCompat.drawRowCount(guiGraphics, x + 10, y, currentFood);

        RenderSystem.disableBlend();
    }

    @Unique
    private static void food_api$blit(GuiGraphics guiGraphics, Player player, int col, int row, FoodIconType type, int x, int y) {
        guiGraphics.blitSprite(FoodIconRegistry.resolve(player, col, row, type), x, y, 9, 9);
    }
}
