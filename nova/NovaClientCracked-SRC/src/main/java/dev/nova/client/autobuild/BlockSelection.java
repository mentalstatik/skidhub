package dev.nova.client.autobuild;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;

public final class BlockSelection {
   public static BlockPos A;
   public static boolean B;

   public static BlockPos E() {
      BlockPos var0;
      if (A != null) {
         var0 = A;
      } else {
         var0 = D();
      }

      return var0;
   }

   public static BlockPos D() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      BlockPos var1;
      if (var0.player != null) {
         var1 = var0.player.getBlockPos();
      } else {
         var1 = BlockPos.ORIGIN;
      }

      return var1;
   }

   public static BlockPos C() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.player == null) {
         return D();
      }

      HitResult var1 = var0.crosshairTarget;
      return var0.crosshairTarget instanceof BlockHitResult && ((BlockHitResult)var1).getType() == Type.BLOCK
         ? ((BlockHitResult)var1).getBlockPos()
         : var0.player
            .getBlockPos()
            .add(
               var0.player.getHorizontalFacing().getOffsetX() * 3,
               var0.player.getHorizontalFacing().getOffsetY() * 3,
               var0.player.getHorizontalFacing().getOffsetZ() * 3
            );
   }

   public static void B() {
      A = D();
      B = true;
   }

   public static void A() {
      A = C();
      B = true;
   }
}
