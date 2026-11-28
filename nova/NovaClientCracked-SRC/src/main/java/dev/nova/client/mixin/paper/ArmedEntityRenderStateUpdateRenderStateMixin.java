package dev.nova.client.mixin.paper;

import dev.nova.client.paper.PaperGameClient;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ArmedEntityRenderState.class)
public abstract class ArmedEntityRenderStateUpdateRenderStateMixin {
   @Redirect(
      method = "updateRenderState",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getMainHandStack()Lnet/minecraft/item/ItemStack;")
   )
   private static ItemStack onUpdateRenderState(LivingEntity var0) {
      return PaperGameClient.A(var0, var0.getMainHandStack());
   }

   @Redirect(
      method = "updateRenderState",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getStackInArm(Lnet/minecraft/util/Arm;)Lnet/minecraft/item/ItemStack;")
   )
   private static ItemStack onUpdateRenderState(LivingEntity var0, Arm var1) {
      return PaperGameClient.A(var0, var0.getStackInArm(var1));
   }
}
