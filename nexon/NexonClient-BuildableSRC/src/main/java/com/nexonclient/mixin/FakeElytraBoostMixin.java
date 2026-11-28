package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.FakeElytraModule;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ClientPlayerInteractionManager.class})
public class FakeElytraBoostMixin {
   @Inject(
      method = {"interactItem"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void nexon$fakeFireworkBoost(PlayerEntity player, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
      FakeElytraModule m = FakeElytraModule.active();
      if (m != null && m.isGliding()) {
         ItemStack stack = player.getStackInHand(hand);
         if (stack.isOf(Items.FIREWORK_ROCKET)) {
            m.fakeBoost(player);
            cir.setReturnValue(ActionResult.SUCCESS);
         }
      }
   }
}
