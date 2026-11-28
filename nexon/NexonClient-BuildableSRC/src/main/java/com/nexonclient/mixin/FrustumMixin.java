package com.nexonclient.mixin;

import com.nexonclient.modules.render.FreecamModule;
import com.nexonclient.modules.render.FreelookModule;
import net.minecraft.client.render.Frustum;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Frustum.class})
public abstract class FrustumMixin {
   private static final int INSIDE = -2;

   @Inject(
      method = {"isVisible(Lnet/minecraft/util/math/Box;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$alwaysVisible(Box box, CallbackInfoReturnable<Boolean> cir) {
      if (FreecamModule.isActive() || FreelookModule.seeThroughWalls()) {
         cir.setReturnValue(true);
      }
   }

   @Inject(
      method = {"intersectAab(DDDDDD)I"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$intersectDoubles(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, CallbackInfoReturnable<Integer> cir) {
      if (FreecamModule.isActive() || FreelookModule.seeThroughWalls()) {
         cir.setReturnValue(-2);
      }
   }

   @Inject(
      method = {"intersectAab(Lnet/minecraft/util/math/BlockBox;)I"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$intersectBlockBox(BlockBox box, CallbackInfoReturnable<Integer> cir) {
      if (FreecamModule.isActive() || FreelookModule.seeThroughWalls()) {
         cir.setReturnValue(-2);
      }
   }
}
