package net.axosotle.food_api.mixin.neoforge;

import net.axosotle.food_api.render.FoodBarRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if >=26.2 {
/*import net.minecraft.client.gui.Hud;
*///?} else
import net.minecraft.client.gui.Gui;

@Mixin(/*? if >=26.2 {*//*Hud.class*//*?} else {*/Gui.class/*?}*/)
public abstract class GuiMixin {
    @Shadow
    public int rightHeight;

    @Shadow
    public abstract int getGuiTicks();

    @Inject(
            method = /*? if >=26.1 {*//*"extractFoodLevel"*//*?} else {*/"renderFoodLevel"/*?}*/,
            at = @At(
                    value = "FIELD",
                    target = /*? if >=26.2 {*//*"Lnet/minecraft/client/gui/Hud;rightHeight:I"*//*?} else {*/"Lnet/minecraft/client/gui/Gui;rightHeight:I"/*?}*/,
                    opcode = Opcodes.PUTFIELD,
                    shift = At.Shift.AFTER
            )
    )
    private void food_api$adjustRightHeight(GuiGraphics guiGraphics, CallbackInfo ci) {
        if (Minecraft.getInstance().getCameraEntity() instanceof Player player) rightHeight += FoodBarRenderer.extraHeight(player);
    }

    @Inject(method = /*? if >=26.1 {*//*"extractFood"*//*?} else {*/"renderFood"/*?}*/, at = @At("HEAD"), cancellable = true)
    private void food_api$renderFood(GuiGraphics guiGraphics, Player player, int y, int x, CallbackInfo ci) {
        if (!FoodBarRenderer.isActive(player)) return;
        ci.cancel();
        FoodBarRenderer.render(guiGraphics, player, x, y, getGuiTicks());
    }
}
