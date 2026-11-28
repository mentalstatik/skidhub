package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import dev.nova.client.util.TripleValue;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemModelManager.class)
public class ItemModelManagerUpdateForLivingEntityMixin {
   @ModifyVariable(
      method = {"updateForLivingEntity", "updateForNonLivingEntity", "clearAndUpdate", "update"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0,
      require = 0
   )
   private ItemStack onUpdateForLivingEntity(ItemStack var1) {
      ItemStack var2 = FakeSkeletonSpawner.D().G(var1);
      return TripleValue.E().B(var2);
   }
}
