package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.UseAction;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.GlassHandRenderer;
import water.client.internal.HandBoundsCapture;
import water.client.internal.HandOutlineRenderer;
import water.client.legacy.module.ShaderHandsModule;
import water.client.legacy.module.SwingAnimationModule;
import water.client.legacy.module.ViewModelModule;

@org.spongepowered.asm.mixin.Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
  @Unique private MatrixStack waterclient_customSwingMatrices;
  @Unique private Hand waterclient_customSwingHand;
  @Unique private float waterclient_customSwingProgress;
  @Unique private Hand waterclient_outlineHand;
  @Unique private float waterclient_mainCx;
  @Unique private float waterclient_mainCy;
  @Unique private float waterclient_mainCz;
  @Unique private float waterclient_offCx;
  @Unique private float waterclient_offCy;
  @Unique private float waterclient_offCz;
  @Unique private boolean waterclient_mainCenterSet;
  @Unique private boolean waterclient_offCenterSet;

  @WrapOperation(
      method =
          "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/item/HeldItemRenderer;applyEquipOffset(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/util/Arm;F)V"),
      require = 0)
  private void waterclient_baseSwingAnimation(
      HeldItemRenderer heldItemRenderer,
      MatrixStack waterclient_customSwingMatrices2,
      Arm arm,
      float floatValue,
      Operation<Void> operation,
      @Local(argsOnly = true) AbstractClientPlayerEntity user,
      @Local(argsOnly = true) Hand waterclient_customSwingHand2,
      @Local(argsOnly = true, ordinal = 2) float start) {
    ViewModelModule.canComputeTimer(waterclient_customSwingMatrices2, waterclient_customSwingHand2);
    if (user.isUsingItem() && user.getActiveHand() == waterclient_customSwingHand2) {
      float floatValue2 = ViewModelModule.canINSTANCEAndINSTANCEForINSTANCE() ? 0.0F : floatValue;
      operation.call(heldItemRenderer, waterclient_customSwingMatrices2, arm, floatValue2);
      ViewModelModule.canAmount(waterclient_customSwingMatrices2, waterclient_customSwingHand2);
      this.waterclient_applyInPlaceEat(
          waterclient_customSwingMatrices2, waterclient_customSwingHand2, arm, user);
    } else if (SwingAnimationModule.canTranslate(
        waterclient_customSwingMatrices2, waterclient_customSwingHand2, start)) {
      ViewModelModule.canAmount(waterclient_customSwingMatrices2, waterclient_customSwingHand2);
      this.waterclient_markCustomSwing(
          waterclient_customSwingMatrices2, waterclient_customSwingHand2, start);
    } else {
      operation.call(heldItemRenderer, waterclient_customSwingMatrices2, arm, floatValue);
      ViewModelModule.canAmount(waterclient_customSwingMatrices2, waterclient_customSwingHand2);
    }
  }

  @WrapOperation(
      method =
          "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/item/HeldItemRenderer;applyEatOrDrinkTransformation(Lnet/minecraft/client/util/math/MatrixStack;FLnet/minecraft/util/Arm;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/PlayerEntity;)V"),
      require = 0)
  private void waterclient_suppressEatTransform(
      HeldItemRenderer heldItemRenderer,
      MatrixStack matrixStack,
      float floatValue,
      Arm arm,
      ItemStack itemStack,
      PlayerEntity playerEntity,
      Operation<Void> operation) {
    if (!ViewModelModule.canINSTANCEAndINSTANCEForINSTANCE()) {
      operation.call(heldItemRenderer, matrixStack, floatValue, arm, itemStack, playerEntity);
    }
  }

  @Unique
  private void waterclient_applyInPlaceEat(
      MatrixStack matrixStack, Hand hand, Arm arm, AbstractClientPlayerEntity user) {
    if (ViewModelModule.canINSTANCEAndINSTANCEForINSTANCE()) {
      ItemStack stackInHand = user.getStackInHand(hand);
      UseAction useAction = stackInHand.getUseAction();
      if (useAction == UseAction.EAT || useAction == UseAction.DRINK) {
        boolean flag = hand == Hand.MAIN_HAND;
        float z;
        float y;
        float x;
        if (flag && this.waterclient_mainCenterSet) {
          x = this.waterclient_mainCx;
          y = this.waterclient_mainCy;
          z = this.waterclient_mainCz;
        } else if (!flag && this.waterclient_offCenterSet) {
          x = this.waterclient_offCx;
          y = this.waterclient_offCy;
          z = this.waterclient_offCz;
        } else {
          int intValue = arm == Arm.RIGHT ? 1 : -1;
          x = 0.070625F * intValue;
          y = 0.2F;
          z = 0.070625F;
        }
        float tickProgress =
            MinecraftClient.getInstance().getRenderTickCounter().getTickProgress(false);
        float floatValue = user.getItemUseTimeLeft() - tickProgress + 1.0F;
        float floatValue2 = floatValue / stackInHand.getMaxUseTime(user);
        if (floatValue2 < 0.8F) {
          float y2 = MathHelper.abs(MathHelper.cos(floatValue / 4.0F * 3.1415927F) * 0.1F);
          matrixStack.translate(0.0F, y2, 0.0F);
        }
        float floatValue3 = 1.0F - (float) Math.pow(floatValue2, 27.0);
        int intValue2 = arm == Arm.RIGHT ? 1 : -1;
        matrixStack.translate(-intValue2 * floatValue3 * 0.2F, floatValue3 * -0.05F, 0.0F);
        matrixStack.translate(x, y, z);
        matrixStack.multiply(
            RotationAxis.POSITIVE_Y.rotationDegrees(intValue2 * floatValue3 * 90.0F));
        matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(floatValue3 * 10.0F));
        matrixStack.multiply(
            RotationAxis.POSITIVE_Z.rotationDegrees(intValue2 * floatValue3 * 30.0F));
        matrixStack.translate(-x, -y, -z);
      }
    }
  }

  @WrapOperation(
      method =
          "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/item/HeldItemRenderer;swingArm(FLnet/minecraft/client/util/math/MatrixStack;ILnet/minecraft/util/Arm;)V"),
      require = 0)
  private void waterclient_swingAnimation(
      HeldItemRenderer heldItemRenderer,
      float start,
      MatrixStack matrixStack,
      int intValue,
      Arm arm,
      Operation<Void> operation,
      @Local(argsOnly = true) AbstractClientPlayerEntity abstractClientPlayerEntity,
      @Local(argsOnly = true) Hand hand) {
    if (abstractClientPlayerEntity.isUsingItem()
        && abstractClientPlayerEntity.getActiveHand() == hand) {
      operation.call(heldItemRenderer, start, matrixStack, intValue, arm);
    } else if (!this.waterclient_consumeCustomSwing(matrixStack, hand, start)) {
      if (!SwingAnimationModule.canTranslate(matrixStack, hand, start)) {
        operation.call(heldItemRenderer, start, matrixStack, intValue, arm);
      }
    }
  }

  @Inject(
      method =
          "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("TAIL"),
      require = 0)
  private void waterclient_clearSwingAnimation(
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      float floatValue,
      float floatValue2,
      Hand hand,
      float floatValue3,
      ItemStack itemStack,
      float floatValue4,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int intValue,
      CallbackInfo callbackInfo) {
    this.waterclient_clearCustomSwing();
    this.waterclient_outlineHand = null;
  }

  @Inject(
      method =
          "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("HEAD"),
      require = 0)
  private void waterclient_captureOutlineHand(
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      float floatValue,
      float floatValue2,
      Hand waterclient_outlineHand2,
      float floatValue3,
      ItemStack itemStack,
      float floatValue4,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int intValue,
      CallbackInfo callbackInfo) {
    this.waterclient_outlineHand = waterclient_outlineHand2;
  }

  @Inject(
      method =
          "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At("HEAD"),
      require = 0)
  private void waterclient_captureShaderHandsScene(
      float floatValue,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      ClientPlayerEntity clientPlayerEntity,
      int intValue,
      CallbackInfo callbackInfo) {
    ViewModelModule.getINSTANCEAndINSTANCEForINSTANCE();
    if (ShaderHandsModule.isRenderModeForGlowSettingBooleanSetting()
        || ViewModelModule.canINSTANCE()) {
      GlassHandRenderer.captureSceneForGlassHandRenderer();
    }
  }

  @WrapOperation(
      method =
          "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/render/command/RenderDispatcher;render()V"),
      require = 0)
  private void waterclient_beginShaderHandsCapture(
      RenderDispatcher renderDispatcher, Operation<Void> operation) {
    if ((ShaderHandsModule.isRenderModeForGlowSettingBooleanSetting()
            || ViewModelModule.canINSTANCE())
        && GlassHandRenderer.canFramebuffer()) {
      try {
        operation.call(renderDispatcher);
      } catch (Throwable failure) {
        GlassHandRenderer.resetColorAttachmentView();
        throw failure;
      }
    } else {
      operation.call(renderDispatcher);
    }
  }

  @WrapOperation(
      method =
          "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;draw()V"),
      require = 0)
  private void waterclient_captureShaderHands(Immediate immediate, Operation<Void> operation) {
    operation.call(immediate);
    if (GlassHandRenderer.isPrimaryEnabled()) {
      GlassHandRenderer.resetColorAttachmentView();
    }
  }

  @Inject(
      method =
          "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At("TAIL"),
      require = 0)
  private void waterclient_drawItemOutline(
      float floatValue,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      ClientPlayerEntity clientPlayerEntity,
      int intValue,
      CallbackInfo callbackInfo) {
    if (ShaderHandsModule.isRenderModeForGlowSettingBooleanSetting()) {
      ShaderHandsModule.getFloat();
    } else if (ViewModelModule.canINSTANCE()) {
      GlassHandRenderer.compositePlain();
    }
    if (ViewModelModule.canINSTANCE()
        || ShaderHandsModule.isRenderModeForGlowSettingBooleanSetting()) {
      GlassHandRenderer.updateHandMask();
    }
    HandOutlineRenderer.getColorAttachmentView();
  }

  @WrapOperation(
      method =
          "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/item/ItemRenderState;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;III)V"),
      require = 0)
  private void waterclient_stampOutline(
      ItemRenderState itemRenderState,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int intValue,
      int intValue2,
      int intValue3,
      Operation<Void> operation) {
    int intValue4 = intValue3;
    if (this.waterclient_outlineHand != null
        && ViewModelModule.getINSTANCE(this.waterclient_outlineHand) > 0.001F) {
      HandOutlineRenderer.ensureInitialized();
      intValue4 = -1;
    }
    if (this.waterclient_outlineHand != null
        && ViewModelModule.canINSTANCEAndINSTANCEForINSTANCE()) {
      Vec3d center = itemRenderState.getModelBoundingBox().getCenter();
      if (this.waterclient_outlineHand == Hand.MAIN_HAND) {
        this.waterclient_mainCx = (float) center.x;
        this.waterclient_mainCy = (float) center.y;
        this.waterclient_mainCz = (float) center.z;
        this.waterclient_mainCenterSet = true;
      } else {
        this.waterclient_offCx = (float) center.x;
        this.waterclient_offCy = (float) center.y;
        this.waterclient_offCz = (float) center.z;
        this.waterclient_offCenterSet = true;
      }
    }
    ClientPlayerEntity clientPlayerEntity;
    if (ShaderHandsModule.canINSTANCEForFlameSettingBooleanSetting()
        && this.waterclient_outlineHand != null
        && (clientPlayerEntity = MinecraftClient.getInstance().player) != null) {
      HandBoundsCapture.capture(
          waterclient_handDisplayContext(clientPlayerEntity, this.waterclient_outlineHand),
          matrixStack,
          itemRenderState);
    }
    operation.call(
        itemRenderState, matrixStack, orderedRenderCommandQueue, intValue, intValue2, intValue4);
  }

  @Unique
  private static ItemDisplayContext waterclient_handDisplayContext(
      ClientPlayerEntity clientPlayerEntity, Hand waterclient_outlineHand2) {
    boolean flag =
        waterclient_outlineHand2
            == Hand.MAIN_HAND
            == (clientPlayerEntity.getMainArm() == Arm.RIGHT);
    return flag
        ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND
        : ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
  }

  @Unique
  private void waterclient_markCustomSwing(
      MatrixStack waterclient_customSwingMatrices2,
      Hand waterclient_customSwingHand2,
      float waterclient_customSwingProgress2) {
    this.waterclient_customSwingMatrices = waterclient_customSwingMatrices2;
    this.waterclient_customSwingHand = waterclient_customSwingHand2;
    this.waterclient_customSwingProgress = waterclient_customSwingProgress2;
  }

  @Unique
  private boolean waterclient_consumeCustomSwing(
      MatrixStack matrixStack, Hand hand, float floatValue) {
    boolean flag =
        this.waterclient_customSwingMatrices == matrixStack
            && this.waterclient_customSwingHand == hand
            && Float.compare(this.waterclient_customSwingProgress, floatValue) == 0;
    if (flag) {
      this.waterclient_clearCustomSwing();
    }
    return flag;
  }

  @Unique
  private void waterclient_clearCustomSwing() {
    this.waterclient_customSwingMatrices = null;
    this.waterclient_customSwingHand = null;
    this.waterclient_customSwingProgress = 0.0F;
  }

  @Unique
  private static Throwable computeThrowable(Throwable throwable) {
    return throwable;
  }
}
