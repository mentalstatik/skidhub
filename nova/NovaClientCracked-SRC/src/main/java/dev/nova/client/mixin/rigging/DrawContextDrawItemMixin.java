package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import dev.nova.client.util.TripleValue;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(DrawContext.class)
public class DrawContextDrawItemMixin {
   @ModifyVariable(
      method = {"drawItem", "drawItem", "drawItemWithoutEntity", "drawItemWithoutEntity", "drawItem"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0,
      require = 0
   )
   private ItemStack onDrawItem(ItemStack var1) {
      ItemStack var2 = FakeSkeletonSpawner.D().G(var1);
      return TripleValue.E().B(var2);
   }
}
