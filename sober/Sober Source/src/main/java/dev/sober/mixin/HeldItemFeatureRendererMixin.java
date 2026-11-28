package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.sober.SoberClient;
import dev.sober.modules.CsPickaxe;
import dev.sober.modules.CustomModels;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel.ArmPose;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(HeldItemFeatureRenderer.class)
public abstract class HeldItemFeatureRendererMixin {
   @WrapOperation(
      method = "renderItem",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/ItemRenderState;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;III)V"),
      require = 0
   )
   private void sober$customModel(
      ItemRenderState state,
      MatrixStack matrices,
      OrderedRenderCommandQueue queue,
      int light,
      int overlay,
      int outline,
      Operation<Void> original,
      @Local(argsOnly = true) ArmedEntityRenderState entityState,
      @Local(argsOnly = true) ItemStack stack,
      @Local(argsOnly = true) Arm arm
   ) {
      try {
         if (CsPickaxe.renderThirdPerson(stack, arm == Arm.LEFT, matrices, queue, light)) {
            return;
         }

         CustomModels models = SoberClient.MODULES.get(CustomModels.class);
         ItemDisplayContext context = arm == Arm.LEFT ? ItemDisplayContext.THIRD_PERSON_LEFT_HAND : ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
         ArmPose pose = arm == Arm.LEFT ? entityState.leftArmPose : entityState.rightArmPose;
         if (models != null && models.render(stack, context, matrices, queue, light, pose == ArmPose.THROW_TRIDENT)) {
            return;
         }
      } catch (RuntimeException e) {
         SoberClient.LOG.error("Custom model failed", e);
      }

      original.call(new Object[]{state, matrices, queue, light, overlay, outline});
   }
}
