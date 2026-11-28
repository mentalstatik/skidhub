package su.catlean.mixin.render;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import su.catlean.event.GetFogBufferEvent;
import su.catlean.event.events.world.ApplyFogEvent;

@Mixin({FogRenderer.class})
public abstract class FogRendererMixin {
   public FogRendererMixin() {
   }

   @ModifyVariable(
      method = {"updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"},
      at = @At("HEAD"),
      argsOnly = true
   )
   private Vector4f applyFogHook(Vector4f var1) {
      return var1.w != 0.0F && ApplyFogEvent.INSTANCE.call() ? ApplyFogEvent.INSTANCE.getColorVec() : var1;
   }

   @ModifyVariable(
      method = {"updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"},
      at = @At("HEAD"),
      argsOnly = true,
      index = 4
   )
   private float modifyEnvironmentalStart(float var1) {
      return ApplyFogEvent.INSTANCE.call() ? ApplyFogEvent.INSTANCE.getEStart() : var1;
   }

   @ModifyVariable(
      method = {"updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"},
      at = @At("HEAD"),
      argsOnly = true,
      index = 5
   )
   private float envEndHook(float var1) {
      return ApplyFogEvent.INSTANCE.call() ? ApplyFogEvent.INSTANCE.getEEnd() : var1;
   }

   @ModifyVariable(
      method = {"updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"},
      at = @At("HEAD"),
      argsOnly = true,
      index = 6
   )
   private float renderStartHook(float var1) {
      return ApplyFogEvent.INSTANCE.call() ? ApplyFogEvent.INSTANCE.getRStart() : var1;
   }

   @ModifyVariable(
      method = {"updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"},
      at = @At("HEAD"),
      argsOnly = true,
      index = 7
   )
   private float renderEndHook(float var1) {
      return ApplyFogEvent.INSTANCE.call() ? ApplyFogEvent.INSTANCE.getREnd() : var1;
   }

   @ModifyExpressionValue(
      method = {"getBuffer"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/fog/FogRenderer;fogEnabled:Z"
      )}
   )
   private boolean getFogBufferHook(boolean var1) {
      return GetFogBufferEvent.INSTANCE.call() ? false : var1;
   }
}
