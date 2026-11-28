package water.client.mixin;

import net.minecraft.client.render.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.FlameHandRenderer;
import water.client.internal.GlassHandRenderer;
import water.client.internal.HandBoundsCapture;
import water.client.internal.IrisCompatibility;
import water.client.internal.SharedGuiCompositor;
import water.client.internal.UnderHand2D;

@org.spongepowered.asm.mixin.Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
  @Inject(method = "renderHand", at = @At("HEAD"), require = 0)
  private void waterclient_captureHandsSceneBefore(
      float floatValue, boolean flag, Matrix4f matrix4f, CallbackInfo callbackInfo) {
    boolean modLoaded = IrisCompatibility.isModLoaded();
    SharedGuiCompositor.getClear();
    UnderHand2D.resetEnabled();
    GlassHandRenderer.resetQuinaryEnabled();
    HandBoundsCapture.set(matrix4f);
    if (!modLoaded) {
      FlameHandRenderer.canMainHandStackAndCanColorAttachment();
    }
  }

  @Inject(method = "renderHand", at = @At("RETURN"), require = 0)
  private void waterclient_captureHandsSceneAfter(
      float floatValue, boolean flag, Matrix4f matrix4f, CallbackInfo callbackInfo) {
    SharedGuiCompositor.snapshotHandDepth();
    if (!IrisCompatibility.isModLoaded()) {
      FlameHandRenderer.canMainHandStackAndFramebuffer();
      FlameHandRenderer.canMainHandStackForPlayer();
    }
  }
}
