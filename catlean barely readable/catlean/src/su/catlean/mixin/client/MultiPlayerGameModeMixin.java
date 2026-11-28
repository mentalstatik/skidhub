package su.catlean.mixin.client;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.player.AttackBlockEvent;
import su.catlean.event.events.player.BreakBlockEvent;
import su.catlean.event.events.player.ClickSlotEvent;
import su.catlean.event.events.player.InteractBlockEvent;
import su.catlean.event.events.player.PickUpBlockEvent;
import su.catlean.event.events.player.PostInteractItemEvent;
import su.catlean.event.events.player.PreInteractItemEvent;
import su.catlean.event.events.player.StopUsingItemEvent;
import su.catlean.event.events.world.UpdateBlockBreakingProgressEvent;

@Mixin({MultiPlayerGameMode.class})
public class MultiPlayerGameModeMixin {
   public MultiPlayerGameModeMixin() {
   }

   @Inject(
      method = {"continueDestroyBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void updateBlockBreakingProgress(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (UpdateBlockBreakingProgressEvent.INSTANCE.call()) {
         var3.setReturnValue(false);
      }
   }

   @Inject(
      method = {"startDestroyBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void attackBlockHook(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (AttackBlockEvent.INSTANCE.call(var2, var1)) {
         var3.setReturnValue(false);
      }
   }

   @Inject(
      method = {"destroyBlock"},
      at = {@At("RETURN")},
      cancellable = true
   )
   public void breakBlockHook(BlockPos var1, CallbackInfoReturnable<Boolean> var2) {
      if (BreakBlockEvent.INSTANCE.call(var1)) {
         var2.setReturnValue(false);
      }
   }

   @Inject(
      method = {"handleContainerInput"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void clickSlotHook(int var1, int var2, int var3, ContainerInput var4, Player var5, CallbackInfo var6) {
      if (ClickSlotEvent.INSTANCE.call(var4, var2, var3, var1)) {
         var6.cancel();
      }
   }

   @Inject(
      method = {"releaseUsingItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void stopUsingItemHook(Player var1, CallbackInfo var2) {
      if (StopUsingItemEvent.INSTANCE.call()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"useItemOn"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void interactBlockHook(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      if (InteractBlockEvent.INSTANCE.call(var2, var3)) {
         var4.setReturnValue(InteractionResult.PASS);
      }
   }

   @Inject(
      method = {"useItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void preInteractItemHook(Player var1, InteractionHand var2, CallbackInfoReturnable<InteractionResult> var3) {
      if (PreInteractItemEvent.INSTANCE.call(var2)) {
         var3.setReturnValue(InteractionResult.PASS);
         var3.cancel();
      }
   }

   @Inject(
      method = {"useItem"},
      at = {@At("RETURN")}
   )
   private void postInteractItemHook(Player var1, InteractionHand var2, CallbackInfoReturnable<InteractionResult> var3) {
      PostInteractItemEvent.INSTANCE.call();
   }

   @Inject(
      method = {"handlePickItemFromBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void pickItemFromBlockHook(BlockPos var1, boolean var2, CallbackInfo var3) {
      if (PickUpBlockEvent.INSTANCE.call()) {
         var3.cancel();
      }
   }
}
