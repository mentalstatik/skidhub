package com.nexonclient.mixin;

import com.nexonclient.modules.misc.ArmorTrimHiderModule;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({ItemModelManager.class})
public class ArmorTrimItemMixin {
   @ModifyVariable(
      method = {"update(Lnet/minecraft/client/render/item/ItemRenderState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/world/World;Lnet/minecraft/util/HeldItemContext;I)V"},
      at = {@At("HEAD")},
      argsOnly = true,
      require = 0
   )
   private ItemStack nexon$stripTrim(ItemStack stack) {
      if (stack != null && !stack.isEmpty() && ArmorTrimHiderModule.hideOnItems() && stack.contains(DataComponentTypes.TRIM)) {
         ItemStack copy = stack.copy();
         copy.remove(DataComponentTypes.TRIM);
         return copy;
      } else {
         return stack;
      }
   }
}
