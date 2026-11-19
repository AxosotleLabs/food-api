package net.axosotle.food_api.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.axosotle.food_api.register.FoodIconRegistry;
import net.axosotle.food_api.util.FoodIconProvider.FoodIconType;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import squeek.appleskin.client.HUDOverlayHandler;

@Mixin(value = HUDOverlayHandler.class, remap = false)
public class HUDOverlayHandlerMixin {

    @ModifyConstant(
            method = "drawSaturationOverlay",
            constant = @Constant(floatValue = 20.0F)
    )
    private float food_api$maxSaturationOverlay(float original) {
        return HungerUtil.getMaxFood(Minecraft.getInstance().player);
    }

    @ModifyConstant(
            method = "drawHungerOverlay",
            constant = @Constant(intValue = 20)
    )
    private int food_api$maxHungerOverlay(int original) {
        return HungerUtil.getMaxFood(Minecraft.getInstance().player);
    }

    @Redirect(
            method = "drawSaturationOverlay",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphics;blit(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIIII)V"
            )
    )
    private void food_api$saturationBlit(GuiGraphics guiGraphics, RenderPipeline pipeline, Identifier original, int x, int y, float u, float v, int width, int height, int textureWidth, int textureHeight, int color) {
        guiGraphics.blit(pipeline, FoodIconRegistry.resolve(Minecraft.getInstance().player, 0, 0, FoodIconType.SATURATION), x, y, u, v, width, height, textureWidth, textureHeight, color);
    }
}
