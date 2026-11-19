package net.axosotle.food_api.mixin;

import net.axosotle.food_api.render.FoodBarRenderer;
import net.axosotle.food_api.util.FoodUtil;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Gui.class)
public abstract class GuiMixin {

    @Shadow
    private int screenWidth;

    @Shadow
    private int screenHeight;

    @Shadow
    public abstract int getGuiTicks();

    @Inject(
            method = "renderPlayerHealth",
            slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=food")),
            at = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V", ordinal = 0, shift = At.Shift.AFTER)
    )
    private void food_api$renderFood(GuiGraphics guiGraphics, CallbackInfo ci) {
        if (!(Minecraft.getInstance().getCameraEntity() instanceof Player player)) return;
        if (!FoodBarRenderer.isActive(player)) return;
        FoodBarRenderer.render(guiGraphics, player, screenWidth / 2 + 91, screenHeight - 39, getGuiTicks());
    }

    @Redirect(
            method = "renderPlayerHealth",
            slice = @Slice(
                    from = @At(value = "CONSTANT", args = "stringValue=food"),
                    to = @At(value = "CONSTANT", args = "stringValue=air")
            ),
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blit(Lnet/minecraft/resources/ResourceLocation;IIIIII)V")
    )
    private void food_api$skipVanillaFood(GuiGraphics guiGraphics, ResourceLocation texture, int x, int y, int u, int v, int width, int height) {
        if (food_api$isActive()) return;
        guiGraphics.blit(texture, x, y, u, v, width, height);
    }

    @Inject(method = "getVisibleVehicleHeartRows", at = @At("RETURN"), cancellable = true)
    private void food_api$shiftAir(int heartCount, CallbackInfoReturnable<Integer> cir) {
        if (heartCount != 0) return;
        if (!(Minecraft.getInstance().getCameraEntity() instanceof Player player)) return;
        if (!FoodBarRenderer.isActive(player)) return;
        cir.setReturnValue(cir.getReturnValue() + FoodUtil.rows(HungerUtil.getMaxFood(player)) - 1);
    }

    @Unique
    private static boolean food_api$isActive() {
        return Minecraft.getInstance().getCameraEntity() instanceof Player player && FoodBarRenderer.isActive(player);
    }
}
