package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.modules.CsPickaxe;
import dev.sober.modules.CustomModels;
import dev.sober.modules.SwingAnimations;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
   @Shadow
   private ItemStack mainHand;
   @Shadow
   private float equipProgressMainHand;
   @Shadow
   private float lastEquipProgressMainHand;

   @Inject(method = "updateHeldItems", at = @At("TAIL"), require = 0)
   private void sober$instantKnife(CallbackInfo ci) {
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      if (player != null) {
         ItemStack held = player.getMainHandStack();
         if (CsPickaxe.instantSwap(held)) {
            this.mainHand = held;
            this.equipProgressMainHand = 1.0F;
            this.lastEquipProgressMainHand = 1.0F;
         }
      }
   }

   private static SwingAnimations sober$module() {
      SwingAnimations module = SoberClient.MODULES.get(SwingAnimations.class);
      return module != null && module.isActive() ? module : null;
   }

   @Inject(method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V", at = @At("HEAD"), require = 0)
   private void sober$handsBegin(
      float tickProgress, MatrixStack matrices, OrderedRenderCommandQueue queue, ClientPlayerEntity player, int light, CallbackInfo ci
   ) {
      CsPickaxe.handsBegin(matrices);
   }

   @Inject(
      method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private void sober$customModel(
      LivingEntity entity, ItemStack stack, ItemDisplayContext context, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, CallbackInfo ci
   ) {
      try {
         if (CsPickaxe.renderFirstPerson(entity, stack, context, matrices, queue, light)) {
            ci.cancel();
            return;
         }

         CustomModels models = SoberClient.MODULES.get(CustomModels.class);
         if (models != null && models.render(stack, context, matrices, queue, light)) {
            ci.cancel();
         }
      } catch (RuntimeException e) {
         SoberClient.LOG.error("Custom model failed", e);
      }
   }

   @Inject(method = "swingArm", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$swing(float swingProgress, MatrixStack matrices, int side, Arm arm, CallbackInfo ci) {
      SwingAnimations module = sober$module();
      if (module != null && module.swing(matrices, swingProgress, side)) {
         ci.cancel();
      }
   }

   @ModifyVariable(method = "applyEquipOffset", at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 0)
   private float sober$equip(float equipProgress) {
      SwingAnimations module = sober$module();
      return module != null && module.noEquip.get() ? 0.0F : equipProgress;
   }

   @Inject(method = "applyEquipOffset", at = @At("TAIL"), require = 0)
   private void sober$offset(MatrixStack matrices, Arm arm, float equipProgress, CallbackInfo ci) {
      SwingAnimations module = sober$module();
      if (module != null) {
         module.offset(matrices);
      }
   }
}
