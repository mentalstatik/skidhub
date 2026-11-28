package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerInventory.class)
public class PlayerInventoryGetStackMixin {
   @Inject(method = "getStack", at = @At("RETURN"), cancellable = true, require = 0)
   private void onGetStack(int var1, CallbackInfoReturnable<ItemStack> var2) {
      var2.setReturnValue(FakeSkeletonSpawner.D().A((PlayerInventory)(Object)this, var1, (ItemStack)var2.getReturnValue()));
   }

   @Inject(method = "getSelectedStack", at = @At("RETURN"), cancellable = true, require = 0)
   private void onGetSelectedStack(CallbackInfoReturnable<ItemStack> var1) {
      var1.setReturnValue(FakeSkeletonSpawner.D().A((PlayerInventory)(Object)this, (ItemStack)var1.getReturnValue()));
   }
}
