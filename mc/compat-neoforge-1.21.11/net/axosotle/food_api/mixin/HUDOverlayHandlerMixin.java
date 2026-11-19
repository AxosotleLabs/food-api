package net.axosotle.food_api.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.axosotle.food_api.register.FoodIconRegistry;
import net.axosotle.food_api.util.FoodIconProvider.FoodIconType;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import squeek.appleskin.client.HUDOverlayHandler;

@Mixin(value = HUDOverlayHandler.class, remap = false)
public class HUDOverlayHandlerMixin {

    @ModifyConstant(
            method = "drawSaturationOverlay(FFLnet/minecraft/world/entity/player/Player;Lnet/minecraft/client/gui/GuiGraphics;IIFI)V",
            constant = @Constant(floatValue = 20.0F)
    )
    private static float food_api$maxSaturationOverlay(float original, float saturationGained, float saturationLevel, Player player) {
        return HungerUtil.getMaxFood(player);
    }

    @ModifyConstant(
            method = "drawHungerOverlay(IILnet/minecraft/world/entity/player/Player;Lnet/minecraft/client/gui/GuiGraphics;IIFZI)V",
            constant = @Constant(intValue = 20)
    )
    private static int food_api$maxHungerOverlay(int original, int hungerRestored, int foodLevel, Player player) {
        return HungerUtil.getMaxFood(player);
    }

    @Redirect(
            method = "drawSaturationOverlay(FFLnet/minecraft/world/entity/player/Player;Lnet/minecraft/client/gui/GuiGraphics;IIFI)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphics;blit(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIIII)V"
            )
    )
    private static void food_api$saturationBlit(GuiGraphics guiGraphics, RenderPipeline pipeline, Identifier original, int x, int y, float u, float v, int width, int height, int textureWidth, int textureHeight, int color,
                                                float saturationGained, float saturationLevel, Player player, GuiGraphics g, int right, int top, float alpha, int ticks) {
        guiGraphics.blit(pipeline, FoodIconRegistry.resolve(player, 0, 0, FoodIconType.SATURATION), x, y, u, v, width, height, textureWidth, textureHeight, color);
    }
}
