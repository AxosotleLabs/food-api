package net.axosotle.food_api.mixin;

import net.axosotle.food_api.util.FoodHudUtil;
import net.axosotle.food_api.util.FoodUtil;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public abstract class HudMixin {

    @Shadow
    public abstract int getGuiTicks();

    @Shadow
    protected abstract void extractAirBubbles(GuiGraphicsExtractor graphics, Player player, int vehicleHearts, int y, int x);

    @Inject(method = "extractFood", at = @At("HEAD"))
    private void food_api$extractFood(GuiGraphicsExtractor graphics, Player player, int y, int x, CallbackInfo ci) {
        if (!FoodHudUtil.isCustom(player)) return;
        FoodHudUtil.render(graphics, player, y, x, getGuiTicks());
    }

    @ModifyConstant(method = "extractFood", constant = @Constant(intValue = 10))
    private int food_api$hideVanillaFood(int original, GuiGraphicsExtractor graphics, Player player) {
        return FoodHudUtil.isCustom(player) ? 0 : original;
    }

    @Redirect(
            method = "extractPlayerHealth",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/Hud;extractAirBubbles(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/entity/player/Player;III)V"
            )
    )
    private void food_api$shiftAirBubbles(Hud instance, GuiGraphicsExtractor graphics, Player player, int vehicleHearts, int y, int x) {
        int offset = vehicleHearts == 0 && HungerUtil.getMaxFood(player) > FoodUtil.DEFAULT_FOOD ? 10 : 0;
        extractAirBubbles(graphics, player, vehicleHearts, y - offset, x);
    }
}
