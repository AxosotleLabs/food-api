package net.axosotle.food_api.mixin;

import net.axosotle.food_api.register.FoodIconRegistry;
import net.axosotle.food_api.util.FoodIconProvider.FoodIconType;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import squeek.appleskin.client.HUDOverlayHandler;

@Mixin(value = HUDOverlayHandler.class, remap = false)
public class HUDOverlayHandlerMixin {

    @ModifyConstant(
            method = "drawSaturationOverlay(Lnet/minecraft/client/gui/GuiGraphics;FFLnet/minecraft/client/Minecraft;IIF)V",
            constant = @Constant(floatValue = 20.0F)
    )
    private float food_api$maxSaturationOverlay(float original, GuiGraphics guiGraphics, float saturationGained, float saturationLevel, Minecraft mc) {
        return HungerUtil.getMaxFood(mc.player);
    }

    @ModifyConstant(
            method = "drawHungerOverlay(Lnet/minecraft/client/gui/GuiGraphics;IILnet/minecraft/client/Minecraft;IIFZ)V",
            constant = @Constant(intValue = 20)
    )
    private int food_api$maxHungerOverlay(int original, GuiGraphics guiGraphics, int hungerRestored, int foodLevel, Minecraft mc) {
        return HungerUtil.getMaxFood(mc.player);
    }

    @Redirect(
            method = "drawSaturationOverlay(Lnet/minecraft/client/gui/GuiGraphics;FFLnet/minecraft/client/Minecraft;IIF)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphics;blit(Lnet/minecraft/resources/ResourceLocation;IIIIII)V",
                    remap = true
            )
    )
    private void food_api$saturationBlit(GuiGraphics guiGraphics, ResourceLocation original, int x, int y, int u, int v, int width, int height,
                                         GuiGraphics g, float saturationGained, float saturationLevel, Minecraft mc) {
        guiGraphics.blit(FoodIconRegistry.resolve(mc.player, 0, 0, FoodIconType.SATURATION), x, y, u, v, width, height);
    }
}
