package dev.nova.client.mixin.rigging;

import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.entity.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntityRenderer.class)
public class ItemEntityRendererUpdateRenderStateMixin {
   @Inject(method = "updateRenderState", at = @At("HEAD"), require = 0)
   private void onUpdateRenderState(ItemEntity var1, ItemEntityRenderState var2, float var3, CallbackInfo var4) {
      BlackjackRig.R().A(var1.getId(), var1.getStack());
   }

   @Inject(method = "updateRenderState", at = @At("TAIL"), require = 0)
   private void onUpdateRenderState2(ItemEntity var1, ItemEntityRenderState var2, float var3, CallbackInfo var4) {
      if (FakeSkeletonSpawner.D().A(var1)) {
         var2.invisible = true;
      }

      BlackjackRig.R().D();
   }
}
