package water.client.mixin;

import java.util.HashMap;
import java.util.WeakHashMap;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.entity.state.ItemStackEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.ItemPhysicsModule;

@org.spongepowered.asm.mixin.Mixin(ItemEntityRenderer.class)
public abstract class ItemEntityRendererMixin {
  @Unique
  private static final WeakHashMap<ItemEntityRenderState, Boolean> waterclient_groundStateMap =
      new WeakHashMap<>();

  @Unique
  private static final HashMap<Integer, Integer> waterclient_groundHoldMap = new HashMap<>();

  @Unique private ItemEntityRenderState waterclient_currentState;

  @Inject(method = "updateRenderState", at = @At("HEAD"), require = 0)
  private void waterclient_captureGroundState(
      ItemEntity itemEntity,
      ItemEntityRenderState itemEntityRenderState,
      float floatValue,
      CallbackInfo callbackInfo) {
    waterclient_groundStateMap.put(
        itemEntityRenderState, waterclient_resolveGroundState(itemEntity, itemEntity.isOnGround()));
  }

  @Redirect(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V",
              ordinal = 0),
      require = 0)
  private void waterclient_translate(
      MatrixStack matrixStack,
      float x,
      float y,
      float z,
      ItemEntityRenderState waterclient_currentState2,
      MatrixStack matrixStack2,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      CameraRenderState cameraRenderState) {
    this.waterclient_currentState = waterclient_currentState2;
    boolean flag = waterclient_isItemPhysicsEnabled();
    boolean orDefault = waterclient_groundStateMap.getOrDefault(waterclient_currentState2, false);
    if ((flag || orDefault) && waterclient_currentState2.itemRenderState != null) {
      Box modelBoundingBox = waterclient_currentState2.itemRenderState.getModelBoundingBox();
      matrixStack.translate(x, -((float) modelBoundingBox.minY) + 0.0625F, z);
    } else {
      matrixStack.translate(x, y, z);
    }
  }

  @Redirect(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/entity/ItemEntityRenderer;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/ItemStackEntityRenderState;Lnet/minecraft/util/math/random/Random;Lnet/minecraft/util/math/Box;)V"),
      require = 0)
  private void waterclient_renderPhysics(
      MatrixStack matrices,
      OrderedRenderCommandQueue queue,
      int light,
      ItemStackEntityRenderState state,
      Random random,
      Box boundingBox) {
    if (waterclient_isItemPhysicsEnabled() && this.waterclient_currentState != null) {
      float age = this.waterclient_currentState.age;
      float uniqueOffset = this.waterclient_currentState.uniqueOffset;
      boolean orDefault =
          waterclient_groundStateMap.getOrDefault(this.waterclient_currentState, false);
      float x = waterclient_groundItemScale();
      boolean flag = Math.abs(x - 1.0F) > 0.001F;
      if (flag) {
        matrices.translate(0.0F, 0.0625F, 0.0F);
        matrices.scale(x, x, x);
        matrices.translate(0.0F, -0.0625F, 0.0F);
      }
      matrices.multiply(
          RotationAxis.POSITIVE_Y.rotation(-ItemEntity.getRotation(age, uniqueOffset)));
      if (orDefault) {
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0F));
        matrices.translate(0.0F, -((float) boundingBox.getLengthY() / 2.0F) + 0.0625F, 0.0F);
      } else {
        matrices.multiply(
            RotationAxis.POSITIVE_X.rotationDegrees(
                (age * 15.0F + uniqueOffset * 360.0F) % 360.0F));
      }
    }
    ItemEntityRenderer.render(matrices, queue, light, state, random, boundingBox);
  }

  @Unique
  private static boolean waterclient_isItemPhysicsEnabled() {
    ItemPhysicsModule instanceForINSTANCE = ItemPhysicsModule.getINSTANCEForINSTANCE();
    return instanceForINSTANCE != null
        && instanceForINSTANCE.isEnabled()
        && instanceForINSTANCE.isPhysics();
  }

  @Unique
  private static float waterclient_groundItemScale() {
    ItemPhysicsModule instanceForINSTANCE = ItemPhysicsModule.getINSTANCEForINSTANCE();
    return instanceForINSTANCE != null ? instanceForINSTANCE.isEnabledForSizeSetting() : 1.0F;
  }

  @Unique
  private static boolean waterclient_resolveGroundState(ItemEntity itemEntity, boolean flag) {
    int id = itemEntity.getId();
    if (flag) {
      waterclient_groundHoldMap.put(id, 8);
      waterclient_trimGroundMap();
      return true;
    }
    Integer intValue = waterclient_groundHoldMap.get(id);
    if (intValue != null && intValue > 0) {
      Vec3d velocity = itemEntity.getVelocity();
      boolean flag2 =
          Math.abs(velocity.x) <= 0.08
              && Math.abs(velocity.y) <= 0.08
              && Math.abs(velocity.z) <= 0.08;
      if (!flag2) {
        waterclient_groundHoldMap.remove(id);
        return false;
      }
      if (intValue == 1) {
        waterclient_groundHoldMap.remove(id);
      } else {
        waterclient_groundHoldMap.put(id, intValue - 1);
      }
      return true;
    } else {
      return false;
    }
  }

  @Unique
  private static void waterclient_trimGroundMap() {
    if (waterclient_groundHoldMap.size() > 4096) {
      waterclient_groundHoldMap.clear();
    }
  }
}
