/*!stonecutter-disabled
package net.axosotle.food_api.mixin.fabric;

import net.axosotle.food_api.register.AttributeRegistries;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerAttributesMixin {
    @Inject(
            method = "createAttributes()Lnet/minecraft/world/entity/ai/attributes/AttributeSupplier$Builder;",
            at = @At("RETURN")
    )
    private static void food_api$addAttributes(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
        cir.getReturnValue()
                .add(AttributeRegistries.MAX_HUNGER/^? if <1.21 {^//^.get()^//^?}^/)
                .add(AttributeRegistries.HUNGER_RATE/^? if <1.21 {^//^.get()^//^?}^/)
                .add(AttributeRegistries.SLOW_REGEN_THRESHOLD/^? if <1.21 {^//^.get()^//^?}^/)
                .add(AttributeRegistries.FAST_REGEN_THRESHOLD/^? if <1.21 {^//^.get()^//^?}^/)
                .add(AttributeRegistries.SLOW_REGEN_SPEED/^? if <1.21 {^//^.get()^//^?}^/)
                .add(AttributeRegistries.FAST_REGEN_SPEED/^? if <1.21 {^//^.get()^//^?}^/);
    }
}
*/