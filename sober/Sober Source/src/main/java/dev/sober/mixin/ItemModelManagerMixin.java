package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.sober.modules.CustomTotems;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemModelManager.class)
public abstract class ItemModelManagerMixin {
   @WrapOperation(
      method = "update",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;get(Lnet/minecraft/component/ComponentType;)Ljava/lang/Object;"),
      require = 0
   )
   private Object sober$totemStyle(ItemStack stack, ComponentType<?> type, Operation<Object> original) {
      Object value = original.call(new Object[]{stack, type});
      return type == DataComponentTypes.ITEM_MODEL && value instanceof Identifier model ? CustomTotems.model(stack, model) : value;
   }
}
