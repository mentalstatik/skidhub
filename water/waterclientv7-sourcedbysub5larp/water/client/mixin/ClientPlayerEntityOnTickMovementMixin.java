package water.client.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@org.spongepowered.asm.mixin.Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityOnTickMovementMixin {
  @Inject(method = "tickMovement", at = @At("HEAD"))
  private void onTickMovement(CallbackInfo callbackInfo) {}
}
