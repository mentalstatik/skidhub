package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.sober.modules.Aspect;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.Window;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
public abstract class AspectProjectionMixin {
   @Shadow
   @Final
   private MinecraftClient client;

   @WrapOperation(
      method = {"renderWorld", "getProjectionMatrix", "project"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;getBasicProjectionMatrix(F)Lorg/joml/Matrix4f;")
   )
   private Matrix4f sober$aspectWorld(GameRenderer renderer, float fov, Operation<Matrix4f> original) {
      Matrix4f matrix = (Matrix4f)original.call(new Object[]{renderer, fov});
      Window window = this.client.getWindow();
      if (matrix != null && window != null && window.getFramebufferHeight() > 0) {
         float screen = (float)window.getFramebufferWidth() / window.getFramebufferHeight();
         float wanted = Aspect.aspect(screen);
         return wanted == screen ? matrix : matrix.scaleLocal(screen / wanted, 1.0F, 1.0F);
      } else {
         return matrix;
      }
   }
}
