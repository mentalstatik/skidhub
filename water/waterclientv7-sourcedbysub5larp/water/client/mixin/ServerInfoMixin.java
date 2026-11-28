package water.client.mixin;

import net.minecraft.client.network.ServerInfo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@org.spongepowered.asm.mixin.Mixin(ServerInfo.class)
public class ServerInfoMixin {
  @Shadow public String address;
  @Shadow public String name;

  @Inject(method = "setIconBytes", at = @At("HEAD"), require = 0)
  private void waterclient_harvestIcon(byte[] bytes, CallbackInfo callbackInfo) {
    if (this.address == null || this.address.isBlank()) {
      ;
    }
  }
}
