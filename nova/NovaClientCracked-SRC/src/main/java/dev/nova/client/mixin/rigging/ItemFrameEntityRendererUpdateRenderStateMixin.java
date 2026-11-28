package dev.nova.client.mixin.rigging;

import dev.nova.client.module.rigging.BlackjackRig;
import net.minecraft.client.render.entity.ItemFrameEntityRenderer;
import net.minecraft.client.render.entity.state.ItemFrameEntityRenderState;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemFrameEntityRenderer.class)
public class ItemFrameEntityRendererUpdateRenderStateMixin {
   @Inject(
      method = "updateRenderState(Lnet/minecraft/entity/decoration/ItemFrameEntity;Lnet/minecraft/client/render/entity/state/ItemFrameEntityRenderState;F)V",
      at = @At("HEAD"),
      require = 0
   )
   private void onUpdateRenderState(ItemFrameEntity var1, ItemFrameEntityRenderState var2, float var3, CallbackInfo var4) {
      BlackjackRig.R().D(var1);
   }

   @Redirect(
      method = "updateRenderState(Lnet/minecraft/entity/decoration/ItemFrameEntity;Lnet/minecraft/client/render/entity/state/ItemFrameEntityRenderState;F)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/entity/decoration/ItemFrameEntity;getMapId(Lnet/minecraft/item/ItemStack;)Lnet/minecraft/component/type/MapIdComponent;"
      ),
      require = 0
   )
   private MapIdComponent onUpdateRenderState(ItemFrameEntity var1, ItemStack var2) {
      MapIdComponent var3 = var1.getMapId(var2);
      return BlackjackRig.R().A(var1, var2, var3);
   }
}
