package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import dev.nova.client.util.TripleValue;
import java.util.List;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Rarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackGetNameMixin {
   @Inject(method = "getName", at = @At("HEAD"), cancellable = true, require = 0)
   private void onGetName(CallbackInfoReturnable<Text> var1) {
      ItemStack var2 = (ItemStack)(Object)this;
      if (FakeSkeletonSpawner.D().B(var2)) {
         var1.setReturnValue(FakeSkeletonSpawner.D().K());
      } else if (TripleValue.E().A(var2)) {
         var1.setReturnValue(TripleValue.E().D());
      }
   }

   @Inject(method = "getTooltip", at = @At("HEAD"), cancellable = true, require = 0)
   private void onGetTooltip(TooltipContext var1, PlayerEntity var2, TooltipType var3, CallbackInfoReturnable<List<Text>> var4) {
      ItemStack var5 = (ItemStack)(Object)this;
      if (FakeSkeletonSpawner.D().B(var5)) {
         var4.setReturnValue(FakeSkeletonSpawner.D().J(((ItemStack)(Object)this).getCount()));
      }
   }

   @Inject(method = "getTooltip", at = @At("RETURN"), cancellable = true, require = 0)
   private void onGetTooltip2(TooltipContext var1, PlayerEntity var2, TooltipType var3, CallbackInfoReturnable<List<Text>> var4) {
      ItemStack var5 = (ItemStack)(Object)this;
      var4.setReturnValue(FakeSkeletonSpawner.D().A(var5, (List<Text>)var4.getReturnValue()));
   }

   @Inject(method = "hasGlint", at = @At("HEAD"), cancellable = true, require = 0)
   private void onHasGlint(CallbackInfoReturnable<Boolean> var1) {
      ItemStack var2 = (ItemStack)(Object)this;
      if (FakeSkeletonSpawner.D().B(var2)) {
         var1.setReturnValue(FakeSkeletonSpawner.D().H());
      }
   }

   @Inject(method = "getRarity", at = @At("HEAD"), cancellable = true, require = 0)
   private void onGetRarity(CallbackInfoReturnable<Rarity> var1) {
      ItemStack var2 = (ItemStack)(Object)this;
      if (FakeSkeletonSpawner.D().B(var2)) {
         var1.setReturnValue(Rarity.COMMON);
      } else if (TripleValue.E().A(var2)) {
         var1.setReturnValue(TripleValue.E().B());
      }
   }
}
