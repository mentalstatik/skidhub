package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.RenderLayer;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(RenderLayer.class)
public abstract class RenderLayerPreventRenderStartMixin {
  @Inject(method = "draw", at = @At("HEAD"), cancellable = true)
  private void preventRenderStart(BuiltBuffer builtBuffer, CallbackInfo callbackInfo) {}
}
