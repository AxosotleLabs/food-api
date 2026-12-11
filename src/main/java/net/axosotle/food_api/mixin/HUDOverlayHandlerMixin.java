package net.axosotle.food_api.mixin;

import net.axosotle.food_api.register.FoodIconRegistry;
import net.axosotle.food_api.util.FoodIconProvider.FoodIconType;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import squeek.appleskin.client.HUDOverlayHandler;
//? if <1.21 {
/*import net.axosotle.food_api.compat.AppleSkinCompat;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}

@Mixin(value = HUDOverlayHandler.class, remap = false)
public class HUDOverlayHandlerMixin {
    @ModifyConstant(
            method = /*? if fabric && <1.21 {*//*{"drawSaturationOverlay(Lnet/minecraft/class_332;FFLnet/minecraft/class_310;IIF)V", "drawSaturationOverlay(Lnet/minecraft/client/gui/GuiGraphics;FFLnet/minecraft/client/Minecraft;IIF)V"}*//*?} else if fabric && <26 {*//*{"drawSaturationOverlay(Lnet/minecraft/class_332;FFLnet/minecraft/class_310;IIFI)V", "drawSaturationOverlay(Lnet/minecraft/client/gui/GuiGraphics;FFLnet/minecraft/client/Minecraft;IIFI)V"}*//*?} else if fabric {*//*"drawSaturationOverlay(Lnet/minecraft/client/gui/GuiGraphics;FFLnet/minecraft/client/Minecraft;IIFI)V"*//*?} else if forge {*//*"drawSaturationOverlay(FFLnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/GuiGraphics;IIF)V"*//*?} else {*/"drawSaturationOverlay(FFLnet/minecraft/world/entity/player/Player;Lnet/minecraft/client/gui/GuiGraphics;IIFI)V"/*?}*/,
            constant = @Constant(floatValue = 20.0F)
    )
    private /*? if !fabric {*/static /*?}*/float food_api$maxSaturationOverlay(float original) {
        return HungerUtil.getMaxFood(Minecraft.getInstance().player);
    }

    @ModifyConstant(
            method = /*? if fabric && <1.21 {*//*{"drawHungerOverlay(Lnet/minecraft/class_332;IILnet/minecraft/class_310;IIFZ)V", "drawHungerOverlay(Lnet/minecraft/client/gui/GuiGraphics;IILnet/minecraft/client/Minecraft;IIFZ)V"}*//*?} else if fabric && <26 {*//*{"drawHungerOverlay(Lnet/minecraft/class_332;IILnet/minecraft/class_310;IIFZI)V", "drawHungerOverlay(Lnet/minecraft/client/gui/GuiGraphics;IILnet/minecraft/client/Minecraft;IIFZI)V"}*//*?} else if fabric {*//*"drawHungerOverlay(Lnet/minecraft/client/gui/GuiGraphics;IILnet/minecraft/client/Minecraft;IIFZI)V"*//*?} else if forge {*//*"drawHungerOverlay(IILnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/GuiGraphics;IIFZ)V"*//*?} else {*/"drawHungerOverlay(IILnet/minecraft/world/entity/player/Player;Lnet/minecraft/client/gui/GuiGraphics;IIFZI)V"/*?}*/,
            constant = @Constant(intValue = 20)
    )
    private /*? if !fabric {*/static /*?}*/int food_api$maxHungerOverlay(int original) {
        return HungerUtil.getMaxFood(Minecraft.getInstance().player);
    }

    @ModifyArg(
            method = /*? if fabric && <1.21 {*//*{"drawSaturationOverlay(Lnet/minecraft/class_332;FFLnet/minecraft/class_310;IIF)V", "drawSaturationOverlay(Lnet/minecraft/client/gui/GuiGraphics;FFLnet/minecraft/client/Minecraft;IIF)V"}*//*?} else if fabric && <26 {*//*{"drawSaturationOverlay(Lnet/minecraft/class_332;FFLnet/minecraft/class_310;IIFI)V", "drawSaturationOverlay(Lnet/minecraft/client/gui/GuiGraphics;FFLnet/minecraft/client/Minecraft;IIFI)V"}*//*?} else if fabric {*//*"drawSaturationOverlay(Lnet/minecraft/client/gui/GuiGraphics;FFLnet/minecraft/client/Minecraft;IIFI)V"*//*?} else if forge {*//*"drawSaturationOverlay(FFLnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/GuiGraphics;IIF)V"*//*?} else {*/"drawSaturationOverlay(FFLnet/minecraft/world/entity/player/Player;Lnet/minecraft/client/gui/GuiGraphics;IIFI)V"/*?}*/,
            at = @At(
                    value = "INVOKE",
                    target = /*? if >=26.1 {*//*"Lnet/minecraft/client/gui/GuiGraphics;blit"*//*?} else if >=1.21.6 {*//*"Lnet/minecraft/client/gui/GuiGraphics;blit(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/ResourceLocation;IIFFIIIII)V"*//*?} else if >=1.21.2 {*//*"Lnet/minecraft/client/gui/GuiGraphics;blit(Ljava/util/function/Function;Lnet/minecraft/resources/ResourceLocation;IIFFIIIII)V"*//*?} else {*/"Lnet/minecraft/client/gui/GuiGraphics;blit(Lnet/minecraft/resources/ResourceLocation;IIIIII)V"/*?}*/,
                    remap = true
            ),
            index = /*? if >=1.21.2 {*//*1*//*?} else {*/0/*?}*/
    )
    private /*? if !fabric {*/static /*?}*/ResourceLocation food_api$saturationTexture(ResourceLocation original) {
        return FoodIconRegistry.resolve(Minecraft.getInstance().player, 0, 0, FoodIconType.SATURATION);
    }
    //? if forge {

    /*@Inject(method = "generateHungerBarOffsets", at = @At("TAIL"))
    private static void food_api$fillFoodOffsets(int top, int left, int right, int ticks, Player player, CallbackInfo ci) {
        AppleSkinCompat.fillFoodOffsets(HUDOverlayHandler.foodBarOffsets, player, ticks);
    }
    *///?} else if fabric && <1.21 {

    /*@Inject(method = "generateBarOffsets", at = @At("TAIL"))
    private void food_api$fillFoodOffsets(int top, int left, int right, int ticks, Player player, CallbackInfo ci) {
        AppleSkinCompat.fillFoodOffsets(((HUDOverlayHandler) (Object) this).foodBarOffsets, player, ticks);
    }
    *///?}
}
