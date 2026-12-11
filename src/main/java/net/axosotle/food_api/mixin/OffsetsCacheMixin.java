package net.axosotle.food_api.mixin;

import net.axosotle.food_api.compat.AppleSkinCompat;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import squeek.appleskin.util.IntPoint;

import java.util.Vector;

@Mixin(targets = "squeek.appleskin.client.HUDOverlayHandler$OffsetsCache", remap = false)
public abstract class OffsetsCacheMixin {
    @Shadow
    @Final
    protected Vector<IntPoint> foodBarOffsets;

    @Inject(method = "generate", at = @At("TAIL"))
    private void food_api$fillFoodOffsets(int ticks, Player player, CallbackInfo ci) {
        AppleSkinCompat.fillFoodOffsets(foodBarOffsets, player, ticks);
    }
}
