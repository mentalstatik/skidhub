package dev.sober.mixin.feature;

import dev.sober.modules.Jesus;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class JesusEntityMixin {
   @Inject(method = "onBubbleColumnSurfaceCollision", at = @At("HEAD"))
   private void sober$jesusAboveBubbleColumn(CallbackInfo ci) {
      this.sober$jesusMarkBubbleColumn();
   }

   @Inject(method = "onBubbleColumnCollision", at = @At("HEAD"))
   private void sober$jesusInsideBubbleColumn(CallbackInfo ci) {
      this.sober$jesusMarkBubbleColumn();
   }

   @Unique
   private void sober$jesusMarkBubbleColumn() {
      Jesus jesus = Jesus.active;
      if (jesus != null && ((Object)this) == MinecraftClient.getInstance().player) {
         jesus.markInBubbleColumn();
      }
   }
}
