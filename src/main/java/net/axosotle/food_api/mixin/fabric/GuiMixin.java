/*!stonecutter-disabled
package net.axosotle.food_api.mixin.fabric;

//? if >=26.2 {
/^import net.axosotle.food_api.render.FoodBarRenderer;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Hud.class, priority = 1100)
public abstract class GuiMixin {
    @Shadow
    public abstract int getGuiTicks();

    @Shadow
    protected abstract void extractAirBubbles(GuiGraphics guiGraphics, Player player, int vehicleHearts, int y, int x);

    @Inject(method = "extractFood", at = @At("HEAD"))
    private void food_api$renderFood(GuiGraphics guiGraphics, Player player, int y, int x, CallbackInfo ci) {
        if (FoodBarRenderer.isActive(player)) FoodBarRenderer.render(guiGraphics, player, x, y, getGuiTicks());
    }

    @ModifyConstant(method = "extractFood", constant = @Constant(intValue = 10))
    private int food_api$hideVanillaFood(int original, GuiGraphics guiGraphics, Player player) {
        return FoodBarRenderer.isActive(player) ? 0 : original;
    }

    @Redirect(
            method = "extractPlayerHealth",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/Hud;extractAirBubbles(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/entity/player/Player;III)V"
            )
    )
    private void food_api$shiftAirBubbles(Hud instance, GuiGraphics guiGraphics, Player player, int vehicleHearts, int y, int x) {
        extractAirBubbles(guiGraphics, player, vehicleHearts, vehicleHearts == 0 ? y - FoodBarRenderer.extraHeight(player) : y, x);
    }
}
^///?} else if >=26.1 {
/^import net.axosotle.food_api.render.FoodBarRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Gui.class, priority = 1100)
public abstract class GuiMixin {
    @Shadow
    public abstract int getGuiTicks();

    @Shadow
    protected abstract void extractAirBubbles(GuiGraphics guiGraphics, Player player, int vehicleHearts, int y, int x);

    @Inject(method = "extractFood", at = @At("HEAD"))
    private void food_api$renderFood(GuiGraphics guiGraphics, Player player, int y, int x, CallbackInfo ci) {
        if (FoodBarRenderer.isActive(player)) FoodBarRenderer.render(guiGraphics, player, x, y, getGuiTicks());
    }

    @ModifyConstant(method = "extractFood", constant = @Constant(intValue = 10))
    private int food_api$hideVanillaFood(int original, GuiGraphics guiGraphics, Player player) {
        return FoodBarRenderer.isActive(player) ? 0 : original;
    }

    @Redirect(
            method = "extractPlayerHealth",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/Gui;extractAirBubbles(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/entity/player/Player;III)V"
            )
    )
    private void food_api$shiftAirBubbles(Gui instance, GuiGraphics guiGraphics, Player player, int vehicleHearts, int y, int x) {
        extractAirBubbles(guiGraphics, player, vehicleHearts, vehicleHearts == 0 ? y - FoodBarRenderer.extraHeight(player) : y, x);
    }
}
^///?} else if >=1.21.2 {
/^import net.axosotle.food_api.render.FoodBarRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Gui.class, priority = 1100)
public abstract class GuiMixin {
    @Shadow
    public abstract int getGuiTicks();

    @Shadow
    private LivingEntity getPlayerVehicleWithHealth() {
        throw new AssertionError();
    }

    @Shadow
    private int getVehicleMaxHearts(LivingEntity vehicle) {
        throw new AssertionError();
    }

    @ModifyArg(
            method = "renderPlayerHealth",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/Gui;renderAirBubbles(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/world/entity/player/Player;III)V"
            ),
            index = 3
    )
    private int food_api$shiftAirBubbles(int y) {
        if (getVehicleMaxHearts(getPlayerVehicleWithHealth()) != 0) return y;
        if (!(Minecraft.getInstance().getCameraEntity() instanceof Player player)) return y;
        return y - FoodBarRenderer.extraHeight(player);
    }

    @Inject(method = "renderFood", at = @At("HEAD"))
    private void food_api$renderFood(GuiGraphics guiGraphics, Player player, int y, int x, CallbackInfo ci) {
        if (FoodBarRenderer.isActive(player)) FoodBarRenderer.render(guiGraphics, player, x, y, getGuiTicks());
    }

    @ModifyConstant(method = "renderFood", constant = @Constant(intValue = 10))
    private int food_api$hideVanillaFood(int original, GuiGraphics guiGraphics, Player player) {
        return FoodBarRenderer.isActive(player) ? 0 : original;
    }
}
^///?} else if >=1.21 {
import net.axosotle.food_api.render.FoodBarRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Gui.class, priority = 1100)
public abstract class GuiMixin {
    @Shadow
    public abstract int getGuiTicks();

    @Shadow
    protected abstract Player getCameraPlayer();

    @Shadow
    protected abstract LivingEntity getPlayerVehicleWithHealth();

    @Shadow
    protected abstract int getVehicleMaxHearts(LivingEntity vehicle);

    @ModifyVariable(
            method = "renderPlayerHealth",
            at = @At(
                    value = "INVOKE_STRING",
                    target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V",
                    args = "ldc=air"
            ),
            index = 15
    )
    private int food_api$shiftAirBubbles(int y) {
        var player = getCameraPlayer();
        if (player == null || getVehicleMaxHearts(getPlayerVehicleWithHealth()) != 0) return y;
        return y - FoodBarRenderer.extraHeight(player);
    }

    @Inject(method = "renderFood", at = @At("HEAD"))
    private void food_api$renderFood(GuiGraphics guiGraphics, Player player, int y, int x, CallbackInfo ci) {
        if (FoodBarRenderer.isActive(player)) FoodBarRenderer.render(guiGraphics, player, x, y, getGuiTicks());
    }

    @ModifyConstant(method = "renderFood", constant = @Constant(intValue = 10))
    private int food_api$hideVanillaFood(int original, GuiGraphics guiGraphics, Player player) {
        return FoodBarRenderer.isActive(player) ? 0 : original;
    }
}
//?} else {
/^import net.axosotle.food_api.render.FoodBarRenderer;
import net.axosotle.food_api.util.FoodUtil;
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

@Mixin(value = Gui.class, priority = 1100)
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
        var player = food_api$player();
        if (player != null) FoodBarRenderer.render(guiGraphics, player, screenWidth / 2 + 91, screenHeight - 39, getGuiTicks());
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
        if (food_api$player() == null) guiGraphics.blit(texture, x, y, u, v, width, height);
    }

    @Inject(method = "getVisibleVehicleHeartRows", at = @At("RETURN"), cancellable = true)
    private void food_api$shiftAirBubbles(int heartCount, CallbackInfoReturnable<Integer> cir) {
        if (heartCount != 0) return;
        var player = food_api$player();
        if (player != null) cir.setReturnValue(cir.getReturnValue() + FoodBarRenderer.extraHeight(player) / FoodUtil.ROW_HEIGHT);
    }

    @Unique
    private static Player food_api$player() {
        return Minecraft.getInstance().getCameraEntity() instanceof Player player && FoodBarRenderer.isActive(player) ? player : null;
    }
}
^///?}
*/