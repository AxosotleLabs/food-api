package net.axosotle.food_api.mixin;

import net.axosotle.food_api.util.FoodHudUtil;
import net.axosotle.food_api.util.FoodUtil;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {

    @Shadow
    public int rightHeight;

    @Shadow
    public abstract int getGuiTicks();

    @Inject(method = "extractFoodLevel", at = @At("TAIL"))
    private void food_api$adjustRightHeight(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (!(Minecraft.getInstance().getCameraEntity() instanceof Player player)) return;
        if (HungerUtil.getMaxFood(player) > FoodUtil.DEFAULT_FOOD) rightHeight += 10;
    }

    @Inject(method = "extractFood", at = @At("HEAD"), cancellable = true)
    private void food_api$extractFood(GuiGraphicsExtractor graphics, Player player, int y, int x, CallbackInfo ci) {
        if (!FoodHudUtil.isCustom(player)) return;
        ci.cancel();
        FoodHudUtil.render(graphics, player, y, x, getGuiTicks());
    }
}
