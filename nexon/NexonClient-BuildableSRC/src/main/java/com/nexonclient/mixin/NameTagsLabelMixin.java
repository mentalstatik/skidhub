package com.nexonclient.mixin;

import com.nexonclient.modules.render.NameTagsModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({EntityRenderer.class})
public abstract class NameTagsLabelMixin {
   @Inject(
      method = {"hasLabel(Lnet/minecraft/entity/Entity;D)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$forceLabel(Entity entity, double squaredDistance, CallbackInfoReturnable<Boolean> cir) {
      if (nexon$drawnByNameTags(entity)) {
         cir.setReturnValue(Boolean.FALSE);
      } else {
         if (NameTagsModule.shouldSeeThrough(entity)) {
            cir.setReturnValue(Boolean.TRUE);
         }
      }
   }

   private static boolean nexon$drawnByNameTags(Entity entity) {
      if (!NameTagsModule.isActive()) {
         return false;
      } else {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player == null) {
            return false;
         } else if (entity == mc.player && !NameTagsModule.self) {
            return false;
         } else if (entity instanceof PlayerEntity && !NameTagsModule.players) {
            return false;
         } else if (entity instanceof ItemEntity && !NameTagsModule.items) {
            return false;
         } else {
            return !(entity instanceof LivingEntity) && !(entity instanceof ItemEntity)
               ? false
               : mc.player.squaredDistanceTo(entity) <= NameTagsModule.range * NameTagsModule.range;
         }
      }
   }
}
