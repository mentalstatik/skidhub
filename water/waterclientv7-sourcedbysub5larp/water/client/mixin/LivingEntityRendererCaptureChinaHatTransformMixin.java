package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.ModelWithHead;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.ChinaHatModule;
import water.client.module.features.CosmeticsModule;

@org.spongepowered.asm.mixin.Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererCaptureChinaHatTransformMixin<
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
      at = @At("TAIL"),
      require = 0)
  private void waterclient_captureChinaHatTransform(
      S value2,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      CameraRenderState cameraRenderState,
      CallbackInfo callbackInfo) {
    if (value2 instanceof PlayerEntityRenderState playerEntityRenderState) {
      ChinaHatModule instanceForINSTANCE = ChinaHatModule.getINSTANCEForINSTANCE();
      CosmeticsModule INSTANCE = CosmeticsModule.INSTANCE;
      boolean flag = instanceForINSTANCE != null && instanceForINSTANCE.isEnabled();
      boolean flag2 = INSTANCE != null && INSTANCE.isEnabled();
      if (flag || flag2) {
        MinecraftClient instance = MinecraftClient.getInstance();
        if (instance.world != null) {
          if (instance.world.getEntityById(playerEntityRenderState.id)
              instanceof AbstractClientPlayerEntity abstractClientPlayerEntity) {
            boolean flag3 = flag && instanceForINSTANCE.is(abstractClientPlayerEntity);
            boolean flag4 = flag2 && INSTANCE.isEnabled(abstractClientPlayerEntity);
            if (!playerEntityRenderState.baby && !value2.invisible && (flag3 || flag4)) {
              if (this.model instanceof ModelWithHead modelWithHead) {
                MatrixStack matrices = new MatrixStack();
                matrices.scale(value2.baseScale, value2.baseScale, value2.baseScale);
                this.setupTransforms(value2, matrices, value2.bodyYaw, value2.baseScale);
                matrices.scale(-1.0F, -1.0F, 1.0F);
                this.scale(value2, matrices);
                matrices.translate(0.0F, -1.501F, 0.0F);
                if (flag4 && this.model instanceof BipedEntityModel bipedEntityModel) {
                  matrices.push();
                  bipedEntityModel.body.applyTransform(matrices);
                  matrices.multiply(RotationAxis.NEGATIVE_Z.rotationDegrees(180.0F));
                  INSTANCE.clear(
                      abstractClientPlayerEntity,
                      new Matrix4f(matrices.peek().getPositionMatrix()));
                  matrices.pop();
                }
                ModelPart head = modelWithHead.getHead();
                head.applyTransform(matrices);
                matrices.multiply(RotationAxis.NEGATIVE_Z.rotationDegrees(180.0F));
                matrices.multiply(RotationAxis.NEGATIVE_Y.rotationDegrees(90.0F));
                if (flag3) {
                  instanceForINSTANCE.applyChinaHatModule(
                      abstractClientPlayerEntity.getId(),
                      new Matrix4f(matrices.peek().getPositionMatrix()));
                }
                if (flag4) {
                  INSTANCE.clearForPlayerTransformsByIntegerMap(
                      abstractClientPlayerEntity,
                      new Matrix4f(matrices.peek().getPositionMatrix()));
                }
              }
            }
          }
        }
      }
    }
  }
}
