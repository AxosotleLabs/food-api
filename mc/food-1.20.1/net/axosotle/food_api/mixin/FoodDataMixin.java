package net.axosotle.food_api.mixin;

import net.axosotle.food_api.util.FoodUtil;
import net.axosotle.food_api.util.HungerUtil;
import net.axosotle.food_api.util.IFoodData;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FoodData.class)
public class FoodDataMixin implements IFoodData {

    @Shadow
    private int foodLevel;

    @Shadow
    private float saturationLevel;

    @Unique
    private Player food_api$player;

    @Override
    public void food_api$setPlayer(Player player) {
        this.food_api$player = player;
    }

    @Override
    public Player food_api$getPlayer() {
        return food_api$player;
    }

    @ModifyConstant(method = "eat(IF)V", constant = @Constant(intValue = 20))
    private int food_api$maxFoodInEat(int original) {
        return food_api$maxFood();
    }

    @ModifyConstant(method = "tick", constant = @Constant(floatValue = 4.0F, ordinal = 0))
    private float food_api$exhaustionCheck(float original) {
        return food_api$exhaustionThreshold();
    }

    @ModifyConstant(method = "tick", constant = @Constant(floatValue = 4.0F, ordinal = 1))
    private float food_api$exhaustionSubtract(float original) {
        return food_api$exhaustionThreshold();
    }

    @ModifyConstant(method = "tick", constant = @Constant(intValue = 20))
    private int food_api$fastRegenThreshold(int original) {
        return food_api$maxFood();
    }

    @ModifyConstant(method = "tick", constant = @Constant(intValue = 18))
    private int food_api$slowRegenThreshold(int original) {
        return food_api$maxFood() - 2;
    }

    @Inject(method = "needsFood", at = @At("HEAD"), cancellable = true)
    private void food_api$needsFood(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(foodLevel < food_api$maxFood());
    }

    @Inject(method = "eat(IF)V", at = @At("TAIL"))
    private void food_api$capOnEat(CallbackInfo ci) {
        food_api$clampToMax();
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void food_api$capOnTick(CallbackInfo ci) {
        food_api$clampToMax();
    }

    @Unique
    private int food_api$maxFood() {
        return food_api$player == null ? FoodUtil.DEFAULT_FOOD : HungerUtil.getMaxFood(food_api$player);
    }

    @Unique
    private float food_api$exhaustionThreshold() {
        return food_api$player == null ? FoodUtil.EXHAUSTION : HungerUtil.getExhaustionThreshold(food_api$player);
    }

    @Unique
    private void food_api$clampToMax() {
        int max = food_api$maxFood();
        if (foodLevel > max) foodLevel = max;
        if (saturationLevel > max) saturationLevel = max;
    }
}
