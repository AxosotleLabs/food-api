package net.axosotle.food_api.mixin;

import net.axosotle.food_api.register.FoodIconRegistry;
import net.axosotle.food_api.util.FoodIconProvider.FoodIconType;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import squeek.appleskin.client.HUDOverlayHandler;

@Mixin(value = HUDOverlayHandler.class, remap = false)
public class HUDOverlayHandlerMixin {

    @ModifyConstant(
            method = "drawSaturationOverlay(FFLnet/minecraft/world/entity/player/Player;Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIFI)V",
            constant = @Constant(floatValue = 20.0F)
    )
    private static float food_api$maxSaturationOverlay(float original, float saturationGained, float saturationLevel, Player player) {
        return HungerUtil.getMaxFood(player);
    }

    @ModifyConstant(
            method = "drawHungerOverlay(IILnet/minecraft/world/entity/player/Player;Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIFZI)V",
            constant = @Constant(intValue = 20)
    )
    private static int food_api$maxHungerOverlay(int original, int hungerRestored, int foodLevel, Player player) {
        return HungerUtil.getMaxFood(player);
    }

    @ModifyArg(
            method = "drawSaturationOverlay(FFLnet/minecraft/world/entity/player/Player;Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIFI)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blit"
            ),
            index = 1
    )
    private static Identifier food_api$saturationTexture(Identifier original) {
        return FoodIconRegistry.resolve(Minecraft.getInstance().player, 0, 0, FoodIconType.SATURATION);
    }
}
