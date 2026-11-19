package net.axosotle.food_api.mixin;

import net.axosotle.food_api.util.IFoodData;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public class PlayerMixin {

    @Shadow
    protected FoodData foodData;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void food_api$onInit(CallbackInfo ci) {
        ((IFoodData) foodData).food_api$setPlayer((Player) (Object) this);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void food_api$onTick(CallbackInfo ci) {
        var data = (IFoodData) foodData;
        if (data.food_api$getPlayer() != (Object) this) data.food_api$setPlayer((Player) (Object) this);
    }
}
