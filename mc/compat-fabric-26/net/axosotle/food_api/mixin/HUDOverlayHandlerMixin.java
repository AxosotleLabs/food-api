package net.axosotle.food_api.mixin;

import net.axosotle.food_api.register.FoodIconRegistry;
import net.axosotle.food_api.util.FoodIconProvider.FoodIconType;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import squeek.appleskin.client.HUDOverlayHandler;

@Mixin(value = HUDOverlayHandler.class, remap = false)
public class HUDOverlayHandlerMixin {

    @ModifyConstant(
            method = "drawSaturationOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFLnet/minecraft/client/Minecraft;IIFI)V",
            constant = @Constant(floatValue = 20.0F)
    )
    private float food_api$maxSaturationOverlay(float original, GuiGraphicsExtractor graphics, float saturationGained, float saturationLevel, Minecraft minecraft) {
        return HungerUtil.getMaxFood(minecraft.player);
    }

    @ModifyConstant(
            method = "drawHungerOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IILnet/minecraft/client/Minecraft;IIFZI)V",
            constant = @Constant(intValue = 20)
    )
    private int food_api$maxHungerOverlay(int original, GuiGraphicsExtractor graphics, int hungerRestored, int foodLevel, Minecraft minecraft) {
        return HungerUtil.getMaxFood(minecraft.player);
    }

    @ModifyArg(
            method = "drawSaturationOverlay(Lnet/minecraft/client/gui/GuiGraphicsExtractor;FFLnet/minecraft/client/Minecraft;IIFI)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blit"
            ),
            index = 1
    )
    private Identifier food_api$saturationTexture(Identifier original) {
        return FoodIconRegistry.resolve(Minecraft.getInstance().player, 0, 0, FoodIconType.SATURATION);
    }
}
