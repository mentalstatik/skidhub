package dev.nova.client.mixin.rigging;

import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.module.rigging.RigInventoryTracker;
import dev.nova.client.module.rigging.RigItemSwap;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererRenderItemMixin {
   private Hand A;

   @ModifyVariable(
      method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0,
      require = 0
   )
   private ItemStack onRenderItem(ItemStack var1) {
      return RigItemSwap.A(var1);
   }

   @Inject(
      method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("HEAD"),
      require = 0
   )
   private void onRenderItem(
      LivingEntity var1, ItemStack var2, ItemDisplayContext var3, MatrixStack var4, OrderedRenderCommandQueue var5, int var6, CallbackInfo var7
   ) {
      BlackjackRig.R().P(var2);
   }

   @Inject(
      method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("RETURN"),
      require = 0
   )
   private void onRenderItem2(
      LivingEntity var1, ItemStack var2, ItemDisplayContext var3, MatrixStack var4, OrderedRenderCommandQueue var5, int var6, CallbackInfo var7
   ) {
      BlackjackRig.R().I();
   }

   @Inject(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("HEAD"),
      require = 0
   )
   private void onRenderFirstPersonItem(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      OrderedRenderCommandQueue var9,
      int var10,
      CallbackInfo var11
   ) {
      this.A = var4;
      BlackjackRig.R().P(var6);
   }

   @Inject(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("RETURN"),
      require = 0
   )
   private void onRenderFirstPersonItem2(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      OrderedRenderCommandQueue var9,
      int var10,
      CallbackInfo var11
   ) {
      BlackjackRig.R().I();
      this.A = null;
   }

   @Inject(
      method = "renderFirstPersonMap(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/item/ItemStack;)V",
      at = @At("HEAD"),
      require = 0
   )
   private void onRenderFirstPersonMap(MatrixStack var1, OrderedRenderCommandQueue var2, int var3, ItemStack var4, CallbackInfo var5) {
      BlackjackRig.R().P(var4);
   }

   @Inject(
      method = "renderFirstPersonMap(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/item/ItemStack;)V",
      at = @At("RETURN"),
      require = 0
   )
   private void onRenderFirstPersonMap2(MatrixStack var1, OrderedRenderCommandQueue var2, int var3, ItemStack var4, CallbackInfo var5) {
      BlackjackRig.R().I();
   }

   @Redirect(
      method = "renderFirstPersonMap(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/item/ItemStack;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;get(Lnet/minecraft/component/ComponentType;)Ljava/lang/Object;"),
      require = 0
   )
   private Object onRenderFirstPersonMap(ItemStack var1, ComponentType<?> var2) {
      MapIdComponent var3;
      return var2 == DataComponentTypes.MAP_ID && (var3 = RigInventoryTracker.A(var1, this.A)) != null ? var3 : var1.getComponents().get(var2);
   }

   @Inject(
      method = "renderMapInOneHand(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;IFLnet/minecraft/util/Arm;FLnet/minecraft/item/ItemStack;)V",
      at = @At("HEAD"),
      require = 0
   )
   private void onRenderMapInOneHand(
      MatrixStack var1, OrderedRenderCommandQueue var2, int var3, float var4, Arm var5, float var6, ItemStack var7, CallbackInfo var8
   ) {
      BlackjackRig.R().P(var7);
   }

   @Inject(
      method = "renderMapInOneHand(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;IFLnet/minecraft/util/Arm;FLnet/minecraft/item/ItemStack;)V",
      at = @At("RETURN"),
      require = 0
   )
   private void onRenderMapInOneHand2(
      MatrixStack var1, OrderedRenderCommandQueue var2, int var3, float var4, Arm var5, float var6, ItemStack var7, CallbackInfo var8
   ) {
      BlackjackRig.R().I();
   }

   @Inject(
      method = "applyEatOrDrinkTransformation(Lnet/minecraft/client/util/math/MatrixStack;FLnet/minecraft/util/Arm;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/PlayerEntity;)V",
      at = @At("HEAD"),
      require = 0
   )
   private void onApplyEatOrDrinkTransformation(MatrixStack var1, float var2, Arm var3, ItemStack var4, PlayerEntity var5, CallbackInfo var6) {
      BlackjackRig.R().P(var4);
   }

   @Inject(
      method = "applyEatOrDrinkTransformation(Lnet/minecraft/client/util/math/MatrixStack;FLnet/minecraft/util/Arm;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/PlayerEntity;)V",
      at = @At("RETURN"),
      require = 0
   )
   private void onApplyEatOrDrinkTransformation2(MatrixStack var1, float var2, Arm var3, ItemStack var4, PlayerEntity var5, CallbackInfo var6) {
      BlackjackRig.R().I();
   }
}
