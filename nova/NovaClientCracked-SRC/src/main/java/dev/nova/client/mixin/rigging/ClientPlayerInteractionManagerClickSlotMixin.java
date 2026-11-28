package dev.nova.client.mixin.rigging;

import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.module.rigging.RigInventoryTracker;
import dev.nova.client.overlay.PaperAndBlackjackOverlay;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerClickSlotMixin {
   @Inject(method = "clickSlot(IIILnet/minecraft/screen/slot/SlotActionType;Lnet/minecraft/entity/player/PlayerEntity;)V", at = @At("HEAD"), require = 0)
   private void onClickSlot(int var1, int var2, int var3, SlotActionType var4, PlayerEntity var5, CallbackInfo var6) {
      PaperAndBlackjackOverlay.C();
      BlackjackRig.R().S();
   }

   @Inject(method = "attackEntity(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), require = 0)
   private void onAttackEntity(PlayerEntity var1, Entity var2, CallbackInfo var3) {
      if (var2 instanceof ItemFrameEntity) {
         PaperAndBlackjackOverlay.A();
         BlackjackRig.R().O();
         BlackjackRig.R().F((ItemFrameEntity)var2);
      }
   }

   @Inject(
      method = "interactEntity(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;",
      at = @At("HEAD"),
      require = 0
   )
   private void onInteractEntity(PlayerEntity var1, Entity var2, Hand var3, CallbackInfoReturnable<ActionResult> var4) {
      this.A(var1, var2, var3);
   }

   @Inject(
      method = "interactEntity(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;",
      at = @At("RETURN"),
      require = 0
   )
   private void onInteractEntity2(PlayerEntity var1, Entity var2, Hand var3, CallbackInfoReturnable<ActionResult> var4) {
      this.A(var1, var2, var4);
   }

   @Inject(
      method = "interactEntityAtLocation(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;Lnet/minecraft/util/hit/EntityHitResult;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;",
      at = @At("HEAD"),
      require = 0
   )
   private void onInteractEntityAtLocation(PlayerEntity var1, Entity var2, EntityHitResult var3, Hand var4, CallbackInfoReturnable<ActionResult> var5) {
      this.A(var1, var2, var4);
   }

   @Inject(
      method = "interactEntityAtLocation(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;Lnet/minecraft/util/hit/EntityHitResult;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;",
      at = @At("RETURN"),
      require = 0
   )
   private void onInteractEntityAtLocation2(PlayerEntity var1, Entity var2, EntityHitResult var3, Hand var4, CallbackInfoReturnable<ActionResult> var5) {
      this.A(var1, var2, var5);
   }

   private void A(PlayerEntity var1, Entity var2, Hand var3) {
      if (var2 instanceof ItemFrameEntity && var1 != null && var3 != null) {
         ItemFrameEntity var4 = (ItemFrameEntity)var2;
         ItemStack var5 = var4.getHeldItemStack();
         if (var5 == null || var5.isEmpty()) {
            BlackjackRig.R().A(var4, var1.getStackInHand(var3));
         }
      }
   }

   private void A(PlayerEntity var1, Entity var2, CallbackInfoReturnable<ActionResult> var3) {
      if (var2 instanceof ItemFrameEntity) {
         BlackjackRig.R().B((ItemFrameEntity)var2);
         ActionResult var4 = (ActionResult)var3.getReturnValue();
         if (var4 != null && var4.isAccepted()) {
            RigInventoryTracker.A(var1);
         }
      }
   }
}
