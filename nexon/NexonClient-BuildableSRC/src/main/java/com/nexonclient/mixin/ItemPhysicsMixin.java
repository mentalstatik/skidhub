package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.ItemPhysicsModule;
import com.nexonclient.render.ItemPhysicsState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Box;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ItemEntityRenderer.class})
public class ItemPhysicsMixin {
   @Unique
   private static ItemEntityRenderState nexon$state;

   @Inject(
      method = {"updateRenderState(Lnet/minecraft/entity/ItemEntity;Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;F)V"},
      at = {@At("TAIL")}
   )
   private void nexon$noteGround(ItemEntity item, ItemEntityRenderState state, float tickDelta, CallbackInfo ci) {
      ((ItemPhysicsState)state).nexon$set(item.isOnGround(), item.isTouchingWater());
   }

   @Inject(
      method = {"render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void nexon$grab(ItemEntityRenderState state, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState camera, CallbackInfo ci) {
      nexon$state = state;
   }

   @Redirect(
      method = {"render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V"
      )}
   )
   private void nexon$lift(MatrixStack matrices, float x, float y, float z) {
      ItemEntityRenderState state = nexon$state;
      if (ItemPhysicsModule.active() && state != null && ((ItemPhysicsState)state).nexon$grounded()) {
         Box box = state.itemRenderState.getModelBoundingBox();
         float lift;
         if (nexon$flat(box)) {
            float depth = (float)box.getLengthZ();
            lift = (float)box.maxZ + Math.max(0, state.renderedAmount - 1) * depth * 0.75F;
         } else {
            lift = (float)(-box.minY) + (state.renderedAmount > 1 ? 0.06F : 0.0F);
         }

         matrices.translate(0.0F, lift + 0.005F, 0.0F);
      } else {
         matrices.translate(x, y, z);
      }
   }

   @Unique
   private static boolean nexon$flat(Box box) {
      return box.getLengthZ() <= 0.0625;
   }

   @Redirect(
      method = {"render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/util/math/MatrixStack;multiply(Lorg/joml/Quaternionfc;)V"
      )}
   )
   private void nexon$turn(MatrixStack matrices, Quaternionfc spin) {
      ItemEntityRenderState state = nexon$state;
      if (ItemPhysicsModule.active() && state != null) {
         ItemPhysicsState extra = (ItemPhysicsState)state;
         float age = state.age;
         float seed = state.uniqueOffset;
         boolean flat = nexon$flat(state.itemRenderState.getModelBoundingBox());
         Quaternionf q = new Quaternionf().rotationY(seed);
         float half = (float) (Math.PI / 2);
         float rock = (float)Math.sin(age * 0.12F + seed) * 0.22F;
         if (extra.nexon$grounded()) {
            if (flat) {
               q.rotateX(half);
            }
         } else if (extra.nexon$wet()) {
            q.rotateX(flat ? half + rock : rock * 0.6F);
         } else {
            q.rotateX(age * ItemPhysicsModule.spinSpeed() + seed);
         }

         matrices.multiply(q);
      } else {
         matrices.multiply(spin);
      }
   }
}
