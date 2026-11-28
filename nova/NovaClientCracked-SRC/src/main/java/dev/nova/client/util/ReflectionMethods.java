package dev.nova.client.util;

import dev.nova.client.config.NovaSettings;
import java.util.Iterator;
import java.util.Random;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.BlockPos;

@Environment(EnvType.CLIENT)
public final class ReflectionMethods {
   private static final Random A;

   private ReflectionMethods() {
   }

   public static void A(MinecraftClient var0) {
      if (var0 != null && var0.world != null && var0.player != null && NovaSettings.D()) {
         NovaSettings.A(var0.player);
         NovaSettings.A(var0.world);
         NovaSettings.B(var0.world);
         long var2 = var0.world.getTime();
         if (var2 % 5L == 0L) {
            Iterator var4 = NovaSettings.G().iterator();

            while (true) {
               boolean var18 = var4.hasNext();
               if (!var18) {
                  return;
               }

               Object var19 = var4.next();
               ClientPlayerEntity var30 = var0.player;
               BlockPos var31 = var30.getBlockPos();
               double var20 = ((BlockPos)var19).getSquaredDistance(var31);
               if (!(var20 > 256.0)) {
                  int var22 = ((BlockPos)var19).getX();
                  double var5 = var22 + 0.5;
                  int var23 = ((BlockPos)var19).getY();
                  double var7 = var23 + 0.35;
                  int var24 = ((BlockPos)var19).getZ();
                  double var9 = var24 + 0.5;

                  for (int var11 = 0; var11 < 3; var11++) {
                     Random var35 = A;
                     double var36 = var35.nextDouble();
                     double var38 = var36 - 0.5;
                     double var40 = var38 * 0.6;
                     double var12 = var5 + var40;
                     Random var42 = A;
                     double var43 = var42.nextDouble();
                     double var45 = var43 * 0.6;
                     double var14 = var7 + var45;
                     Random var47 = A;
                     double var48 = var47.nextDouble();
                     double var50 = var48 - 0.5;
                     double var52 = var50 * 0.6;
                     double var16 = var9 + var52;
                     ClientWorld var25 = var0.world;
                     SimpleParticleType var32 = ParticleTypes.FLAME;
                     var25.addParticleClient(var32, var12, var14, var16, 0.0, 0.02, 0.0);
                     ClientWorld var26 = var0.world;
                     SimpleParticleType var33 = ParticleTypes.SMOKE;
                     var26.addParticleClient(var33, var12, var14, var16, 0.0, 0.01, 0.0);
                  }

                  long var27 = var2 % 10L;
                  if (var27 == 0L) {
                     ClientWorld var29 = var0.world;
                     ParticleType var1 = ParticleTypes.ITEM;
                     Item var57 = Items.SKELETON_SKULL;
                     ItemStack var54 = new ItemStack(var57);
                     ItemStackParticleEffect var34 = new ItemStackParticleEffect(var1, var54);
                     double var55 = var7 + 0.22;
                     var29.addParticleClient(var34, var5, var55, var9, 0.0, 0.004, 0.0);
                  }
               }
            }
         }
      }
   }

   static {
      Random var0 = new Random();
      A = var0;
   }
}
