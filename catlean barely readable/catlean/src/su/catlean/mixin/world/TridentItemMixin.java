package su.catlean.mixin.world;

import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.player.TridentUseEvent;
import su.catlean.event.events.player.TridentWeatherEvent;

@Mixin({TridentItem.class})
public abstract class TridentItemMixin {
   public TridentItemMixin() {
   }

   @Inject(
      method = {"releaseUsing"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void onStoppedUsingHook(ItemStack var1, Level var2, LivingEntity var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      if (var3 == Minecraft.getInstance().player
         && EnchantmentHelper.getTridentSpinAttackStrength(var1, Minecraft.getInstance().player) > 0.0F
         && TridentUseEvent.INSTANCE.call()) {
         var5.cancel();
         var5.setReturnValue(true);
      }
   }

   @Inject(
      method = {"use"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void useHook(Level var1, Player var2, InteractionHand var3, CallbackInfoReturnable<InteractionResult> var4) {
      ItemStack itemstack = var2.getItemInHand(var3);
      if (EnchantmentHelper.getTridentSpinAttackStrength(itemstack, var2) > 0.0F && !var2.isInWaterOrRain() && TridentWeatherEvent.INSTANCE.call()) {
         var2.startUsingItem(var3);
         var4.setReturnValue(InteractionResult.CONSUME);
      }
   }
}
