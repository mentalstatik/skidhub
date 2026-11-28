package dev.nova.client.mixin.visual;

import dev.nova.client.module.spawner.FakeSpawnerInventory;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityDropSelectedItemMixin {
   @Inject(method = "dropSelectedItem", at = @At("HEAD"), cancellable = true)
   private void onDropSelectedItem(boolean var1, CallbackInfoReturnable<Boolean> var2) {
      if (FakeSpawnerInventory.A(var1)) {
         var2.setReturnValue(Boolean.TRUE);
      }
   }
}
