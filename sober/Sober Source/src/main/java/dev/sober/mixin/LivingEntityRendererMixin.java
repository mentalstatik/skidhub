package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.sober.fx.CombatFx;
import dev.sober.modules.CustomSkin;
import dev.sober.modules.Glass;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.ModelCommandRenderer.CrumblingOverlayCommand;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.ElytraFeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.HeldItemFeatureRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
   @ModifyExpressionValue(method = "setupTransforms", at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;deathTime:F"), require = 0)
   private float sober$uprightDeath(float deathTime, @Local(argsOnly = true) LivingEntityRenderState state) {
      return CombatFx.dissolves(state) ? 0.0F : deathTime;
   }

   @Inject(method = "setupTransforms", at = @At("TAIL"), require = 0)
   private void sober$dissolve(LivingEntityRenderState state, MatrixStack matrices, float bodyYaw, float baseHeight, CallbackInfo ci) {
      CombatFx.dissolve(state, matrices);
   }

   @WrapOperation(
      method = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/RenderLayer;IIILnet/minecraft/client/texture/Sprite;ILnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)V"
      )
   )
   private void sober$customSkin(
      OrderedRenderCommandQueue queue,
      Model<?> model,
      Object state,
      MatrixStack matrices,
      RenderLayer layer,
      int light,
      int overlay,
      int tint,
      Sprite sprite,
      int outline,
      CrumblingOverlayCommand crumbling,
      Operation<Void> original
   ) {
      if (state instanceof PlayerEntityRenderState player && Glass.applies(player)) {
         original.call(new Object[]{queue, model, state, matrices, Glass.layer(player), light, overlay, Glass.tint(), sprite, outline, crumbling});
      } else if (!(state instanceof PlayerEntityRenderState player && CustomSkin.render(player, matrices, queue, overlay))) {
         original.call(new Object[]{queue, model, state, matrices, layer, light, overlay, tint, sprite, outline, crumbling});
      }
   }

   @WrapOperation(
      method = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/LivingEntityRenderer;shouldRenderFeatures(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;)Z")
   )
   private boolean sober$skinFeatures(LivingEntityRenderer<?, ?, ?> renderer, LivingEntityRenderState state, Operation<Boolean> original) {
      return CustomSkin.hidesFeatures(state) && !CustomSkin.showsElytra() ? false : (Boolean)original.call(new Object[]{renderer, state});
   }

   @WrapOperation(
      method = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/entity/feature/FeatureRenderer;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/EntityRenderState;FF)V"
      )
   )
   private void sober$skinFeature(
      FeatureRenderer<?, ?> feature,
      MatrixStack matrices,
      OrderedRenderCommandQueue queue,
      int light,
      EntityRenderState state,
      float limbAngle,
      float limbDistance,
      Operation<Void> original
   ) {
      boolean glass = !(feature instanceof HeldItemFeatureRenderer) && Glass.glassGear(state);
      Glass.gear(glass);

      try {
         if (!CustomSkin.hidesFeatures(state)) {
            original.call(new Object[]{feature, matrices, queue, light, state, limbAngle, limbDistance});
            return;
         }

         if (!(feature instanceof ElytraFeatureRenderer) || !CustomSkin.showsElytra()) {
            return;
         }

         matrices.push();
         CustomSkin.elytraOffset(matrices);
         original.call(new Object[]{feature, matrices, queue, light, state, limbAngle, limbDistance});
         matrices.pop();
      } finally {
         if (glass) {
            Glass.gear(false);
         }
      }
   }
}
