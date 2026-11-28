package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.FakeMediaModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.PlayerLikeEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({PlayerEntityRenderer.class})
public class FakeMediaNameplateMixin {
   @Inject(
      method = {"hasLabel(Lnet/minecraft/entity/PlayerLikeEntity;D)Z"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void nexon$labelSelf(PlayerLikeEntity entity, double distance, CallbackInfoReturnable<Boolean> cir) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (FakeMediaModule.active() && mc.player != null && entity == mc.player) {
         cir.setReturnValue(true);
      }
   }

   @Inject(
      method = {"renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V"},
      at = {@At("HEAD")},
      require = 0
   )
   private void nexon$mediaNameplate(
      PlayerEntityRenderState state, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState camera, CallbackInfo ci
   ) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (FakeMediaModule.active() && state.displayName != null && mc.player != null) {
         if (state.id == mc.player.getId()) {
            state.displayName = FakeMediaModule.decorate(state.displayName);
         }
      }
   }
}
