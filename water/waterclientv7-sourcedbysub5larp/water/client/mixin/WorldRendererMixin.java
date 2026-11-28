package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gl.DynamicUniforms.ChunkSectionsValue;
import net.minecraft.client.render.WorldRenderer;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.injection.At;

@org.spongepowered.asm.mixin.Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
  @WrapOperation(
      method = "renderBlockLayers",
      at =
          @At(
              value = "NEW",
              target =
                  "(Lorg/joml/Matrix4fc;IIIFII)Lnet/minecraft/client/gl/DynamicUniforms$ChunkSectionsValue;"),
      require = 0)
  private ChunkSectionsValue waterclient_fullSectionVisibility(
      Matrix4fc matrix4fc,
      int intValue,
      int intValue2,
      int intValue3,
      float floatValue,
      int intValue4,
      int intValue5,
      Operation<ChunkSectionsValue> operation) {
    return operation.call(matrix4fc, intValue, intValue2, intValue3, 1.0F, intValue4, intValue5);
  }
}
