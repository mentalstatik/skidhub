package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.module.features.PlayerESPModule;

@org.spongepowered.asm.mixin.Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererCaptureSkeletonMixin<
    S extends LivingEntityRenderState, M extends EntityModel<? super S>> {
  @Shadow protected M model;

  @Shadow
  protected abstract void setupTransforms(
      S value2, MatrixStack matrixStack, float floatValue, float floatValue2);

  @Shadow
  protected abstract void scale(S value2, MatrixStack matrixStack);

  @Inject(
      method =
          "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At("TAIL"))
  private void water$captureSkeleton(
      S value2,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      CameraRenderState cameraRenderState,
      CallbackInfo callbackInfo) {
    PlayerESPModule INSTANCE = PlayerESPModule.INSTANCE;
    MinecraftClient instance = MinecraftClient.getInstance();
    if (INSTANCE != null
        && INSTANCE.isEnabledForSkeletonSetting()
        && instance.world != null
        && instance.player != null
        && value2 instanceof PlayerEntityRenderState playerEntityRenderState
        && this.model instanceof BipedEntityModel model2
        && instance.world.getEntityById(playerEntityRenderState.id)
            instanceof PlayerEntity playerEntity) {
      this.model.setAngles(value2);
      MatrixStack matrices = new MatrixStack();
      matrices.scale(value2.baseScale, value2.baseScale, value2.baseScale);
      this.setupTransforms(value2, matrices, value2.bodyYaw, value2.baseScale);
      matrices.scale(-1.0F, -1.0F, 1.0F);
      this.scale(value2, matrices);
      matrices.translate(0.0, -1.501, 0.0);
      INSTANCE.captureSkeleton(playerEntity, model2, matrices);
    }
  }
}
