package water.client.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import water.client.legacy.module.AmbienceModule;
import water.client.legacy.module.FogBlurModule;
import water.client.legacy.module.KillEffectModule;

@org.spongepowered.asm.mixin.Mixin(FogRenderer.class)
public abstract class FogRendererMixin {
  @ModifyArg(
      method = "applyFog",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/fog/FogRenderer;applyFog(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"),
      index = 2,
      require = 0)
  private Vector4f waterclient_modifyAmbienceFogColor(Vector4f vector4f) {
    return applyAmbienceToFog(vector4f);
  }

  @ModifyArgs(
      method = "applyFog",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/fog/FogRenderer;applyFog(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"),
      require = 0)
  private void waterclient_scaleFogDistances(Args args) {
    FogBlurModule instanceForINSTANCE = FogBlurModule.getINSTANCEForINSTANCE();
    if (instanceForINSTANCE != null) {
      instanceForINSTANCE.matchesState();
    }
  }

  @Inject(method = "applyFog", at = @At("RETURN"), cancellable = true, require = 0)
  private void waterclient_setupAmbienceFog(
      Camera camera,
      int intValue,
      RenderTickCounter renderTickCounter,
      float floatValue,
      ClientWorld clientWorld,
      CallbackInfoReturnable<Vector4f> callbackInfoReturnable) {
    Vector4f returnValue = applyAmbienceToFog(callbackInfoReturnable.getReturnValue());
    if (returnValue != null && returnValue != callbackInfoReturnable.getReturnValue()) {
      callbackInfoReturnable.setReturnValue(returnValue);
    }
  }

  private static Vector4f applyAmbienceToFog(Vector4f vector4f) {
    if (vector4f == null) {
      return null;
    }
    AmbienceModule instance = AmbienceModule.isInstance();
    FogBlurModule instanceForINSTANCE = FogBlurModule.getINSTANCEForINSTANCE();
    boolean flag = instance != null && instance.isEnabled();
    if (instanceForINSTANCE != null) {
      instanceForINSTANCE.matchesStateForFogBlurModule();
    }
    if (!flag) {
      return vector4f;
    }
    float x = vector4f.x;
    float y = vector4f.y;
    float z = vector4f.z;
    boolean flag2 = false;
    float floatValue;
    if (Float.isFinite(
            floatValue =
                KillEffectModule.clampForChangeSaturationSetting()
                    * (flag ? instance.clamp() : 1.0F))
        && Math.abs(floatValue - 1.0F) > 5.0E-4F) {
      float floatValue2 = x * 0.2126F + y * 0.7152F + z * 0.0722F;
      x = MathHelper.clamp(floatValue2 + (x - floatValue2) * floatValue, 0.0F, 1.0F);
      y = MathHelper.clamp(floatValue2 + (y - floatValue2) * floatValue, 0.0F, 1.0F);
      z = MathHelper.clamp(floatValue2 + (z - floatValue2) * floatValue, 0.0F, 1.0F);
      flag2 = true;
    }
    return flag2 ? new Vector4f(x, y, z, vector4f.w) : vector4f;
  }
}
