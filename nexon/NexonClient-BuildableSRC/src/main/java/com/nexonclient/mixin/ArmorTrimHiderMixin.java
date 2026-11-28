package com.nexonclient.mixin;

import com.nexonclient.modules.misc.ArmorTrimHiderModule;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ArmorFeatureRenderer.class})
public abstract class ArmorTrimHiderMixin {
   @Inject(
      method = {"render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/BipedEntityRenderState;FF)V"},
      at = {@At("HEAD")}
   )
   private void nexon(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, BipedEntityRenderState state, float yaw, float pitch, CallbackInfo ci) {
      ArmorTrimHiderModule module = ArmorTrimHiderModule.getActive();
      if (module != null && module.hideTrim()) {
         if (state.equippedChestStack != null && !state.equippedChestStack.isEmpty()) {
            state.equippedChestStack = nexon(state.equippedChestStack);
         }

         if (state.equippedLegsStack != null && !state.equippedLegsStack.isEmpty()) {
            state.equippedLegsStack = nexon(state.equippedLegsStack);
         }

         if (state.equippedFeetStack != null && !state.equippedFeetStack.isEmpty()) {
            state.equippedFeetStack = nexon(state.equippedFeetStack);
         }

         if (state.equippedHeadStack != null && !state.equippedHeadStack.isEmpty()) {
            state.equippedHeadStack = nexon(state.equippedHeadStack);
         }
      }
   }

   private static ItemStack nexon(ItemStack stack) {
      ItemStack copy = stack.copy();
      copy.remove(DataComponentTypes.TRIM);
      return copy;
   }
}
