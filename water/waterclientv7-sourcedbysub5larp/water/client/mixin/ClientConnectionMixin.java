package water.client.mixin;

import net.minecraft.network.ClientConnection;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(ClientConnection.class)
public abstract class ClientConnectionMixin {
  @Inject(method = "connect", at = @At("HEAD"), require = 0)
  public void chatheads_resetServerKnowledge(CallbackInfo callbackInfo) {
    ChatHeads.primaryEnabled = false;
    ChatHeads.secondaryEnabled = false;
  }
}
