package su.catlean.mixin.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.EquipArmEvent;
import su.catlean.event.events.render.HandModifyEvent;
import su.catlean.event.events.render.SwingArmEvent;

@Mixin({ItemInHandRenderer.class})
public class ItemInHandRendererMixin {
   public ItemInHandRendererMixin() {
   }

   @Inject(
      method = {"submitArmWithItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
      )}
   )
   private void onRenderItem(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10,
      CallbackInfo var11
   ) {
      HandModifyEvent.INSTANCE.call(var4, var8, var6, false);
   }

   @Inject(
      method = {"applyEatTransform"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void applyEatOrDrinkTransformationHook(PoseStack var1, float var2, HumanoidArm var3, ItemStack var4, Player var5, CallbackInfo var6) {
      if (HandModifyEvent.INSTANCE
         .call(
            Minecraft.getInstance().options.mainHand().get() == HumanoidArm.RIGHT
               ? (var3 == HumanoidArm.RIGHT ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND)
               : (var3 == HumanoidArm.RIGHT ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND),
            var1,
            var4,
            true
         )) {
         var6.cancel();
      }
   }

   @Inject(
      method = {"swingArm(FLcom/mojang/blaze3d/vertex/PoseStack;ILnet/minecraft/world/entity/HumanoidArm;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void swingArmHook(float var1, PoseStack var2, int var3, HumanoidArm var4, CallbackInfo var5) {
      if (SwingArmEvent.INSTANCE.call(var1, var2, var3, var4)) {
         var5.cancel();
      }
   }

   @Inject(
      method = {"applyItemArmTransform"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void swingArmHook(PoseStack var1, HumanoidArm var2, float var3, CallbackInfo var4) {
      if (EquipArmEvent.INSTANCE.call(var3, var2)) {
         var4.cancel();
      }
   }
}
