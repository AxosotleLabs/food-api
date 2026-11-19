package net.axosotle.food_api.mixin;

import net.axosotle.food_api.render.FoodBarRenderer;
import net.axosotle.food_api.util.FoodUtil;
import net.axosotle.food_api.util.HungerUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ForgeGui.class, remap = false)
public abstract class GuiMixin {

    @Shadow
    public int rightHeight;

    @Inject(method = "renderFood", at = @At("HEAD"), cancellable = true)
    private void food_api$renderFood(int width, int height, GuiGraphics guiGraphics, CallbackInfo ci) {
        if (!(Minecraft.getInstance().getCameraEntity() instanceof Player player)) return;
        if (!FoodBarRenderer.isActive(player)) return;
        ci.cancel();

        FoodBarRenderer.render(guiGraphics, player, width / 2 + 91, height - rightHeight, Minecraft.getInstance().gui.getGuiTicks());
        rightHeight += 10 * FoodUtil.rows(HungerUtil.getMaxFood(player));
    }
}
