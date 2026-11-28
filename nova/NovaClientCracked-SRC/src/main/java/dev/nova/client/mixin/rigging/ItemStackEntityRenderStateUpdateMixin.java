package dev.nova.client.mixin.rigging;

import dev.nova.client.module.rigging.RigItemSwap;
import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import dev.nova.client.util.TripleValue;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.entity.state.ItemStackEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemStackEntityRenderState.class)
public class ItemStackEntityRenderStateUpdateMixin {
   @ModifyVariable(method = "update", at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 0)
   private ItemStack onUpdate(ItemStack var1, Entity var2, ItemStack var3, ItemModelManager var4) {
      ItemStack var5 = RigItemSwap.A(var2, var1);
      var5 = FakeSkeletonSpawner.D().G(var5);
      return TripleValue.E().B(var5);
   }
}
