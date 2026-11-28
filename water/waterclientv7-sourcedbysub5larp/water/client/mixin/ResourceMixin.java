package water.client.mixin;

import java.io.IOException;
import java.io.InputStream;
import net.minecraft.resource.Resource;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.ProtectedResources;

@org.spongepowered.asm.mixin.Mixin(Resource.class)
public abstract class ResourceMixin {
  @Inject(method = "getInputStream", at = @At("RETURN"), cancellable = true)
  private void decodeAsset(CallbackInfoReturnable<InputStream> callbackInfoReturnable)
      throws IOException {
    callbackInfoReturnable.setReturnValue(
        ProtectedResources.decode(callbackInfoReturnable.getReturnValue()));
  }
}
