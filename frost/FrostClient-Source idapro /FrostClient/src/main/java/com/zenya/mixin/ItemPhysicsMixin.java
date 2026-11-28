package com.zenya.mixin;

import com.zenya.module.modules.render.ItemPhysics;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ItemEntity;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(ItemEntityRenderer.class)
public abstract class ItemPhysicsMixin {
  @Unique
  private final java.util.Map<ItemEntityRenderState, Boolean> frost$ground =
      new java.util.WeakHashMap<>();

  @Unique private ItemEntityRenderState frost$current;

  @Inject(
      method =
          "updateRenderState(Lnet/minecraft/entity/ItemEntity;Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;F)V",
      at = @At("TAIL"))
  private void frost$state(
      ItemEntity entity, ItemEntityRenderState state, float delta, CallbackInfo ci) {
    frost$ground.put(state, entity.isOnGround());
  }

  @Inject(
      method =
          "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At("HEAD"))
  private void frost$current(
      ItemEntityRenderState state,
      MatrixStack matrices,
      OrderedRenderCommandQueue queue,
      CameraRenderState camera,
      CallbackInfo ci) {
    frost$current = state;
  }

  @Unique
  private boolean frost$active() {
    return ItemPhysics.INSTANCE != null
        && ItemPhysics.INSTANCE.isEnabled()
        && frost$current != null;
  }

  @ModifyArgs(
      method =
          "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V"))
  private void frost$rest(Args args) {
    if (!frost$active()) return;
    var box = frost$current.itemRenderState.getModelBoundingBox();
    args.set(1, (float) (box.maxZ + .02));
  }

  @ModifyArg(
      method =
          "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/util/math/MatrixStack;multiply(Lorg/joml/Quaternionfc;)V"),
      index = 0)
  private Quaternionfc frost$tumble(Quaternionfc original) {
    if (!frost$active()) return original;
    boolean ground = frost$ground.getOrDefault(frost$current, false);
    float spin = ground ? 0 : frost$current.age * .12f * ItemPhysics.INSTANCE.speed.getValue();
    return new Quaternionf()
        .rotationY(frost$current.uniqueOffset)
        .rotateX((float) Math.PI / 2 + spin)
        .rotateZ(spin * .45f);
  }
}
