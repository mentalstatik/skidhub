package water.client.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.AlternateInformationHud;
import water.client.internal.AlternateMathUtils;
import water.client.internal.AlternateModule;
import water.client.internal.ClientBootstrap;
import water.client.internal.alternate.AspectRatioModule;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(GameRenderer.class)
public abstract class GameRendererGetFarPlaneDistanceMixin {
  @Shadow
  @Final
  public abstract float getFarPlaneDistance();

  @Shadow
  public abstract float getSkyDarkness(float floatValue);

  @Inject(method = "getBasicProjectionMatrix", at = @At("HEAD"), cancellable = true)
  public void getBasicProjectionMatrix(
      float floatValue, CallbackInfoReturnable<Matrix4f> callbackInfoReturnable) {
    if (ClientBootstrap.INSTANCE != null && ClientBootstrap.INSTANCE.manager != null) {
      AlternateModule getClass =
          ClientBootstrap.INSTANCE.manager.computeGetClass(AspectRatioModule.class);
      if (getClass != null && getClass.enabled) {
        Matrix4f matrix4f = new Matrix4f();
        callbackInfoReturnable.cancel();
        float aspect =
            (float) MinecraftClient.getInstance().getWindow().getFramebufferWidth()
                    / MinecraftClient.getInstance().getWindow().getFramebufferHeight()
                + AspectRatioModule.computeHashCode();
        callbackInfoReturnable.setReturnValue(
            matrix4f.perspective(
                floatValue * 0.017453292F, aspect, 0.05F, this.getFarPlaneDistance()));
      }
    }
  }

  @Inject(
      method = "renderWorld",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/WorldRenderer;render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
              shift = Shift.AFTER))
  private void renderWorld(RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    if (AlternateInformationHud.instance.player != null
        && AlternateInformationHud.instance.world != null) {
      Camera camera = AlternateInformationHud.instance.gameRenderer.getCamera();
      MatrixStack matrixStack = new MatrixStack();
      RenderSystem.getModelViewStack().pushMatrix().mul(matrixStack.peek().getPositionMatrix());
      matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
      matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(camera.getYaw() + 180.0F));
      float tickProgress =
          AlternateInformationHud.instance.getRenderTickCounter().getTickProgress(true);
      float fovDegrees =
          ((GameRendererInvokeGetFovMixin) AlternateInformationHud.instance.gameRenderer)
              .invokeGetFov(camera, tickProgress, true);
      AlternateMathUtils.mat.set(
          AlternateInformationHud.instance.gameRenderer.getBasicProjectionMatrix(fovDegrees));
      AlternateMathUtils.matMatrix4F.set(RenderSystem.getModelViewMatrix());
      AlternateMathUtils.primaryMat.set(matrixStack.peek().getPositionMatrix());
      RenderSystem.getModelViewStack().popMatrix();
    }
  }
}
