package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.AbstractSkullBlock;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererUpdateRenderStateMixin {
   @Inject(
      method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V",
      at = @At("TAIL")
   )
   private void onUpdateRenderState(LivingEntity var1, LivingEntityRenderState var2, float var3, CallbackInfo var4) {
      if (var2 instanceof BipedEntityRenderState var8) {
         var8.equippedHeadStack = NovaSettings.J(var8.equippedHeadStack);
         var8.equippedChestStack = NovaSettings.J(var8.equippedChestStack);
         var8.equippedLegsStack = NovaSettings.J(var8.equippedLegsStack);
         var8.equippedFeetStack = NovaSettings.J(var8.equippedFeetStack);
      }

      Item var5;
      ItemStack var6;
      ItemStack var7;
      if ((var7 = NovaSettings.J(var6 = var1.getEquippedStack(EquipmentSlot.HEAD))) != var6 && (var5 = var7.getItem()) instanceof BlockItem) {
         BlockItem var9 = (BlockItem)var5;
         if (var9.getBlock() instanceof AbstractSkullBlock var11) {
            var2.wearingSkullType = var11.getSkullType();
            var2.wearingSkullProfile = (ProfileComponent)var7.get(DataComponentTypes.PROFILE);
            var2.headItemRenderState.clear();
         }
      }
   }
}
