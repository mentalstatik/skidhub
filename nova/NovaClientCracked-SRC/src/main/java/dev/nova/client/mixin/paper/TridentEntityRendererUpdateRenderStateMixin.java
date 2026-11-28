package dev.nova.client.mixin.paper;

import dev.nova.client.render.accessor.TridentItemRenderStateAccess;
import dev.nova.client.paper.PaperGameClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.TridentEntityRenderer;
import net.minecraft.client.render.entity.state.TridentEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TridentEntityRenderer.class)
public abstract class TridentEntityRendererUpdateRenderStateMixin {
   @Unique
   private final Random A = Random.create();

   @Inject(
      method = "updateRenderState(Lnet/minecraft/entity/projectile/TridentEntity;Lnet/minecraft/client/render/entity/state/TridentEntityRenderState;F)V",
      at = @At("TAIL")
   )
   private void onUpdateRenderState(TridentEntity var1, TridentEntityRenderState var2, float var3, CallbackInfo var4) {
      ItemStack var5 = PaperGameClient.A(var1);
      TridentItemRenderStateAccess var6 = (TridentItemRenderStateAccess)var2;
      boolean var7 = !var5.isEmpty() && !var5.isOf(Items.TRIDENT);
      var6.nova$setCustomItemRendering(var7);
      if (var7) {
         var6.nova$getItemRenderState().update(var1, var5, MinecraftClient.getInstance().getItemModelManager());
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/render/entity/state/TridentEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void onRender(TridentEntityRenderState var1, MatrixStack var2, OrderedRenderCommandQueue var3, CameraRenderState var4, CallbackInfo var5) {
      TridentItemRenderStateAccess var6 = (TridentItemRenderStateAccess)var1;
      if (var6.nova$isCustomItemRendering()) {
         var2.push();
         ItemEntityRenderer.render(var2, var3, var1.light, var6.nova$getItemRenderState(), this.A);
         var2.pop();
         var5.cancel();
      }
   }
}
