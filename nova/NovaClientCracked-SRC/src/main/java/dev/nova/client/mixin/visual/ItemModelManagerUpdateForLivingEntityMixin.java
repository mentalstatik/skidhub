package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Environment(EnvType.CLIENT)
@Mixin(ItemModelManager.class)
public abstract class ItemModelManagerUpdateForLivingEntityMixin {
   @ModifyVariable(method = "updateForLivingEntity", at = @At("HEAD"), argsOnly = true)
   private ItemStack onUpdateForLivingEntity(ItemStack var1) {
      return NovaSettings.J(var1);
   }

   @ModifyVariable(method = "updateForNonLivingEntity", at = @At("HEAD"), argsOnly = true)
   private ItemStack onUpdateForNonLivingEntity(ItemStack var1, ItemRenderState var2, ItemStack var3, ItemDisplayContext var4, Entity var5) {
      return var5 instanceof ItemEntity && NovaSettings.A((ItemEntity)var5) ? ItemStack.EMPTY : NovaSettings.J(var1);
   }

   @ModifyVariable(method = "clearAndUpdate", at = @At("HEAD"), argsOnly = true)
   private ItemStack onClearAndUpdate(ItemStack var1) {
      return NovaSettings.J(var1);
   }

   @ModifyVariable(method = "update", at = @At("HEAD"), argsOnly = true)
   private ItemStack onUpdate(ItemStack var1) {
      return NovaSettings.J(var1);
   }
}
