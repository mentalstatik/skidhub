package water.client.mixin;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
import java.util.Map;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup.Texture;
import org.joml.Matrix4fStack;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import water.client.internal.WorldLayerAccess;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(RenderLayer.class)
public abstract class RenderLayerMixin implements WorldLayerAccess {
  @Unique private Consumer<RenderPass> renderPassSetup;

  @Override
  public Object withRenderPassSetup(Consumer<RenderPass> renderPassSetup2) {
    this.renderPassSetup = renderPassSetup2;
    return this;
  }

  @Inject(
      method = "draw",
      at =
          @At(
              value = "INVOKE",
              target = "Lcom/mojang/blaze3d/systems/RenderPass;drawIndexed(IIII)V"),
      locals = LocalCapture.CAPTURE_FAILHARD)
  private void applyRenderPassSetup(
      BuiltBuffer builtBuffer,
      CallbackInfo callbackInfo,
      Matrix4fStack matrix4fStack,
      Consumer consumer,
      GpuBufferSlice gpuBufferSlice,
      Map<String, Texture> map,
      BuiltBuffer builtBuffer2,
      GpuBuffer gpuBuffer,
      GpuBuffer gpuBuffer2,
      IndexType indexType,
      Framebuffer framebuffer,
      GpuTextureView gpuTextureView,
      GpuTextureView gpuTextureView2,
      RenderPass renderPass) {
    if (this.renderPassSetup != null) {
      this.renderPassSetup.accept(renderPass);
    }
  }
}
