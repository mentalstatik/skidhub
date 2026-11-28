package dev.nova.client.module.spawner;

import java.util.Iterator;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.BlockPos;

public final class SpawnerTooltipValues {
   private static final double A = 0.35;
   private static final int C = 20;
   private static final Random B;

   private SpawnerTooltipValues() {
   }

   public static void A(WorldRenderContext var0) {
      if (var0 != null) {
         FakeSkeletonSpawner var1 = FakeSkeletonSpawner.D();
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var1.N() && var2 != null && var2.world != null && var2.player != null) {
            long var3 = var2.world.getTime();
            if (var3 % 20L == 0L) {
               Iterator var5 = BlockPos.iterateOutwards(var2.player.getBlockPos(), 16, 8, 16).iterator();

               while (true) {
                  boolean var6 = var5.hasNext();
                  if (!var6) {
                     return;
                  }

                  Object var7 = var5.next();
                  boolean var8 = var1.L((BlockPos)var7);
                  if (var8) {
                     long var9 = ((BlockPos)var7).asLong();
                     long var11 = Math.floorMod(var9, 3L);
                     long var16 = var3 / 20L;
                     long var18 = var16 % 3L;
                     if (var11 == var18) {
                        int var13 = ((BlockPos)var7).getX();
                        double var14 = var13 + 0.5;
                        int var20 = ((BlockPos)var7).getY();
                        double var21 = var20 + 0.35;
                        int var23 = ((BlockPos)var7).getZ();
                        double var24 = var23 + 0.5;
                        A(var14, var21, var24);
                     }
                  }
               }
            }
         }
      }
   }

   private static void A(double var0, double var2, double var4) {
      MinecraftClient var6 = MinecraftClient.getInstance();
      if (var6 != null && var6.particleManager != null) {
         double var7 = var0 + (B.nextDouble() - 0.5) * 0.45;
         double var9 = var2 + B.nextDouble() * 0.45;
         double var11 = var4 + (B.nextDouble() - 0.5) * 0.45;
         Particle var13 = var6.particleManager.addParticle(ParticleTypes.FLAME, var7, var9, var11, 0.0, 0.006, 0.0);
         if (B.nextInt(4) == 0) {
            Particle var14 = var6.particleManager.addParticle(ParticleTypes.SMOKE, var7, var9 + 0.02, var11, 0.0, 0.004, 0.0);
         }
      }
   }

   static {
      Random var0 = new Random();
      B = var0;
   }
}
