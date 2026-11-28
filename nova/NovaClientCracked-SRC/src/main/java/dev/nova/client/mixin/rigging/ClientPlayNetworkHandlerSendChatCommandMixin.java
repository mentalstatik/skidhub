package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerSendChatCommandMixin {
   @Inject(method = "sendChatCommand", at = @At("HEAD"), cancellable = true, require = 0)
   private void onSendChatCommand(String var1, CallbackInfo var2) {
      String var3 = var1 != null && !var1.startsWith("/") ? "/" + var1 : var1;
      if (FakeSkeletonSpawner.D().A(var3)) {
         var2.cancel();
      }
   }
}
