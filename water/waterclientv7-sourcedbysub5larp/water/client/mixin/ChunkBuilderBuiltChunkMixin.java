package water.client.mixin;

import net.minecraft.client.render.chunk.ChunkBuilder.BuiltChunk;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@org.spongepowered.asm.mixin.Mixin(BuiltChunk.class)
public abstract class ChunkBuilderBuiltChunkMixin {
  @Inject(method = "method_76298", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_noChunkFade(
      long longValue, CallbackInfoReturnable<Float> callbackInfoReturnable) {
    callbackInfoReturnable.setReturnValue(1.0F);
  }

  @ModifyVariable(method = "method_76548", at = @At("HEAD"), argsOnly = true, require = 0)
  private long waterclient_zeroFadeDuration(long longValue) {
    return 0L;
  }
}
