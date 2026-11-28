package dev.larp.addon.util;

import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class ChunkUtil {
   public ChunkUtil() {
   }

   public static int[] e(Chunk var0) {
      ChunkSection[] var15 = var0.getSectionArray();
      int var17 = var15.length;
      int[] var20 = new int[var17 * 4096];

      for (int var10 = 0; var10 < var17; var10++) {
         ChunkSection var25 = var15[var10];
         if (var25 != null) {
            for (int var12 = 0; var12 < 16; var12++) {
               for (int var13 = 0; var13 < 16; var13++) {
                  for (int var14 = 0; var14 < 16; var14++) {
                     var20[var10 * 4096 + var12 * 256 + var13 * 16 + var14] = Block.getRawIdFromState(var25.getBlockState(var14, var12, var13));
                  }
               }
            }
         }
      }

      return var20;
   }

   public static int[] s(WorldChunk var0) {
      if (var0 == null) {
         return new int[2];
      } else {
         int[] var7 = new int[2];
         int var10 = var0.getSectionArray().length;
         var7[0] = var10;
         int var12 = var0.getBottomSectionCoord();
         var7[1] = var12;
         return var7;
      }
   }

   public static int n() {
      MinecraftClient var0 = cl();
      ClientWorld var7;
      if (var0 == null) {
         var7 = null;
      } else {
         var7 = var0.world;
      }

      ClientWorld var3 = var7;
      if (var7 == null) {
         return 0;
      } else {
         try {
            Identifier var12 = var3.getRegistryKey().getValue();
            if (var12 != null) {
               String var26 = var12.getNamespace();
               if ("minecraft".equals(var26)) {
                  String var29 = var12.getPath();
                  if ("the_nether".equals(var29)) {
                     return 1;
                  }
               }
            }

            return 0;
         } catch (Throwable var6) {
            return 0;
         }
      }
   }

   public static int h(int var0, int var1, int var2) {
      MinecraftClient var3 = cl();
      ClientWorld var17;
      if (var3 == null) {
         var17 = null;
      } else {
         var17 = var3.world;
      }

      return var17 == null ? -1 : Block.getRawIdFromState(var17.getBlockState(new BlockPos(var0, var1, var2)));
   }

   public static int[] f(int var0, int var1) {
      MinecraftClient var2 = cl();
      ClientWorld var19;
      if (var2 == null) {
         var19 = null;
      } else {
         var19 = var2.world;
      }

      if (var19 != null && var19.isChunkLoaded(var0, var1)) {
         WorldChunk var14 = var19.getChunk(var0, var1);
         return var14 == null ? null : e(var14);
      } else {
         return null;
      }
   }

   public static int[] l(World var0, WorldChunk var1) {
      ChunkSection[] var23 = var1.getSectionArray();
      int var25 = var23.length;
      int var27 = var1.getBottomSectionCoord();
      int[] var30 = new int[var25 * 4096];
      int var33 = var1.getPos().getStartX();
      int var36 = var1.getPos().getStartZ();

      for (int var17 = 0; var17 < var25; var17++) {
         ChunkSection var41 = var23[var17];
         if (var41 != null && !var41.isEmpty()) {
            int var47 = (var27 + var17) * 16;

            for (int var20 = 0; var20 < 16; var20++) {
               for (int var21 = 0; var21 < 16; var21++) {
                  for (int var22 = 0; var22 < 16; var22++) {
                     int var10001 = var17 * 4096 + var20 * 256 + var21 * 16 + var22;
                     int var76 = var33 + var22;
                     int var78 = var47 + var20;
                     int var80 = var36 + var21;
                     BlockPos var6 = new BlockPos(var76, var78, var80);
                     var30[var10001] = var0.getLightLevel(LightType.BLOCK, var6);
                  }
               }
            }
         }
      }

      return var30;
   }

   private static MinecraftClient cl() {
      return MinecraftClient.getInstance();
   }

   public static int o(int var0, int var1, int var2) {
      MinecraftClient var3 = cl();
      ClientWorld var18;
      if (var3 == null) {
         var18 = null;
      } else {
         var18 = var3.world;
      }

      if (var18 == null) {
         return 0;
      } else {
         return var18.getBlockState(new BlockPos(var0, var1, var2)).isOpaque() ? 1 : 0;
      }
   }

   public static int[] p(Chunk var0) {
      ArrayList var1 = new ArrayList();

      for (ChunkSection var24 : var0.getSectionArray()) {
         byte var51;
         if (var24 != null && !var24.isEmpty()) {
            var51 = 0;
         } else {
            var51 = 1;
         }

         Integer var45 = Integer.valueOf(var51);
         var1.add(var45);
         int var28 = var1.size();
         var1.add(0);
         if (var24 != null) {
            var24.getBlockStateContainer().hasAny(var1xx -> {
               Integer var7x = Block.getRawIdFromState(var1xx);
               var1.add(var7x);
               return false;
            });
         }

         var1.set(var28, var1.size() - var28 - 1);
      }

      int[] var18 = new int[var1.size()];

      for (int var63 = 0; var63 < var18.length; var63++) {
         var18[var63] = (Integer)var1.get(var63);
      }

      return var18;
   }

   public static int[] q(WorldChunk var0) {
      ArrayList var1 = new ArrayList();

      for (BlockEntity var16 : var0.getBlockEntities().values()) {
         BlockPos var43 = var16.getPos();
         var1.add(Block.getRawIdFromState(var0.getBlockState(var43)));
         Integer var39;
         if (var16 instanceof BeehiveBlockEntity) {
            var39 = ((BeehiveBlockEntity)var16).getBeeCount();
         } else {
            var39 = -1;
         }

         var1.add(var39);
      }

      int[] var23 = new int[var1.size()];

      for (int var49 = 0; var49 < var23.length; var49++) {
         var23[var49] = (Integer)var1.get(var49);
      }

      return var23;
   }

   public static WorldChunk w(int var0, int var1) {
      MinecraftClient var2 = cl();
      ClientWorld var15;
      if (var2 == null) {
         var15 = null;
      } else {
         var15 = var2.world;
      }

      return var15 == null ? null : var15.getChunkManager().getWorldChunk(var0, var1, false);
   }

   public static int u(int var0, int var1) {
      MinecraftClient var2 = cl();
      ClientWorld var13;
      if (var2 == null) {
         var13 = null;
      } else {
         var13 = var2.world;
      }

      return var13 != null && var13.isChunkLoaded(var0, var1) ? 1 : 0;
   }

   public static int[] r(int var0, int var1, int var2) {
      MinecraftClient var3 = cl();
      if (var3 != null && var3.world != null) {
         int[] var27 = new int[729];
         Arrays.fill(var27, -1);
         WorldChunk[] var30 = new WorldChunk[4];
         int var32 = var0 >> 4;
         int var34 = var2 >> 4;

         for (int var15 = 0; var15 < 2; var15++) {
            for (int var103 = 0; var103 < 2; var103++) {
               var30[var15 * 2 + var103] = var3.world.getChunkManager().getWorldChunk(var32 + var103, var34 + var15, false);
            }
         }

         Mutable var37 = new Mutable();
         int var16 = 0;

         for (int var17 = 0; var17 < 9; var17++) {
            for (int var18 = 0; var18 < 9; var18++) {
               for (int var19 = 0; var19 < 9; var19++) {
                  int var46 = var0 + var19;
                  int var48 = var2 + var18;
                  WorldChunk var50 = var30[((var48 >> 4) - var34) * 2 + (var46 >> 4) - var32];
                  if (var50 != null) {
                     var27[var16] = Block.getRawIdFromState(var50.getBlockState(var37.set(var46, var1 + var17, var48)));
                  }

                  var16++;
               }
            }
         }

         return var27;
      } else {
         return null;
      }
   }
}
