package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class LightDebug extends Module {
   private static final int[] DARK;
   private static final int[] MID;
   private static final int[] BRIGHT;
   private static final int[] NONE = new int[0];
   private final Map<Long, int[]> lit;
   private final Map<Long, Long> scannedAt;
   private final Mutable probe;
   private final Color color;
   private World lastWorld;

   public LightDebug() {
      super(LarpAddon.BASEFINDING, "light-debug", "pretty useless but why not add it");
      HashMap var11 = new HashMap();
      this.lit = var11;
      HashMap var12 = new HashMap();
      this.scannedAt = var12;
      Mutable var13 = new Mutable();
      this.probe = var13;
      Color var14 = new Color();
      this.color = var14;
   }

   private void clear() {
      this.lit.clear();
      this.scannedAt.clear();
   }

   private static boolean isEmpty(ChunkSection[] var0, int var1) {
      if (var1 >= 0) {
         int var11 = var0.length;
         if (var1 < var11 && var0[var1] != null && !var0[var1].isEmpty()) {
            return false;
         }
      }

      return true;
   }

   private void scan(long var1, WorldChunk var3) {
      int var25 = this.mc.world.getBottomY();
      int var28 = var3.getPos().getStartX();
      int var31 = var3.getPos().getStartZ();
      ChunkSection[] var33 = var3.getSectionArray();
      int[] var15 = new int[64];
      int var16 = 0;

      for (int var17 = 0; var17 < var33.length; var17++) {
         if (!isEmpty(var33, var17) || !isEmpty(var33, var17 - 1) || !isEmpty(var33, var17 + 1)) {
            int var46 = var25 + (var17 << 4);

            for (int var19 = 0; var19 < 16; var19++) {
               for (int var20 = 0; var20 < 16; var20++) {
                  for (int var21 = 0; var21 < 16; var21++) {
                     ClientWorld var10000 = this.mc.world;
                     Mutable var89 = this.probe.set(var28 + var20, var46 + var19, var31 + var21);
                     int var56 = var10000.getLightLevel(LightType.BLOCK, var89);
                     if (var56 != 0) {
                        if (var16 == var15.length) {
                           var15 = Arrays.copyOf(var15, var16 * 2);
                        }

                        var15[var16++] = var20 | var21 << 4 | var46 + var19 - var25 << 8 | var56 << 17;
                     }
                  }
               }
            }
         }
      }

      Map<Long, int[]> var63 = this.lit;
      int[] var97;
      if (var16 == 0) {
         var97 = NONE;
      } else {
         var97 = Arrays.copyOf(var15, var16);
      }

      var63.put(var1, var97);
   }

   private static boolean inRange(long var0, ChunkPos var2, int var3) {
      return Math.max(Math.abs(ChunkPos.getPackedX(var0) - var2.x), Math.abs(ChunkPos.getPackedZ(var0) - var2.z)) <= var3;
   }

   @EventHandler
   private void onChunkData(ChunkDataEvent var1) {
      if (var1.chunk() != null) {
         this.scannedAt.remove(var1.chunk().getPos().toLong());
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.mc.world != null && this.mc.player != null) {
         if (this.mc.world != this.lastWorld) {
            this.lastWorld = this.mc.world;
            this.clear();
         }

         int var33 = this.mc.options.getViewDistance().getValue();
         ChunkPos var37 = this.mc.player.getChunkPos();
         this.lit.keySet().removeIf(var2x -> !inRange(var2x, var37, var33));
         this.scannedAt.keySet().removeIf(var2x -> !inRange(var2x, var37, var33));
         long var9 = System.currentTimeMillis();
         long var11 = System.nanoTime() + 2000000L;

         for (int var13 = 0; var13 < 8; var13++) {
            long var14 = this.nearestPending(var37, var33, var9);
            if (var14 == Long.MIN_VALUE) {
               return;
            }

            this.scannedAt.put(var14, var9);
            WorldChunk var67 = this.mc.world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(var14), ChunkPos.getPackedZ(var14));
            if (var67 != null) {
               this.scan(var14, var67);
            }

            if (System.nanoTime() >= var11) {
               return;
            }
         }
      }
   }

   @Override
   public void onActivate() {
      this.clear();
   }

   private void shade(int var1) {
      int[] var29;
      if (var1 < 8) {
         var29 = DARK;
      } else {
         var29 = MID;
      }

      int[] var16;
      if (var1 < 8) {
         var16 = MID;
      } else {
         var16 = BRIGHT;
      }

      double var30;
      if (var1 < 8) {
         var30 = (var1 - 1) / 7.0;
      } else {
         var30 = (var1 - 8) / 7.0;
      }

      this.color
         .set(
            (int)Math.round(var29[0] + (var16[0] - var29[0]) * var30),
            (int)Math.round(var29[1] + (var16[1] - var29[1]) * var30),
            (int)Math.round(var29[2] + (var16[2] - var29[2]) * var30),
            77
         );
   }

   @Override
   public void onDeactivate() {
      this.clear();
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      if (this.mc.world != null && !this.lit.isEmpty()) {
         int var37 = this.mc.world.getBottomY();

         for (Entry var46 : this.lit.entrySet()) {
            int var53 = ChunkPos.getPackedX((Long)var46.getKey()) << 4;
            int var60 = ChunkPos.getPackedZ((Long)var46.getKey()) << 4;

            for (int var69 : (int[])var46.getValue()) {
               int var71 = var53 + (var69 & 15);
               int var73 = var60 + (var69 >> 4 & 15);
               int var77 = (var69 >> 8 & 511) + var37;
               int var94 = var69 >>> 17 & 15;
               this.shade(var94);
               var1.renderer.box(var71, var77, var73, var71 + 1, var77 + 1, var73 + 1, this.color, this.color, ShapeMode.Sides, 0);
            }
         }
      }
   }

   private long nearestPending(ChunkPos var1, int var2, long var3) {
      long var9 = Long.MIN_VALUE;
      int var11 = Integer.MAX_VALUE;

      for (int var12 = var1.x - var2; var12 <= var1.x + var2; var12++) {
         for (int var13 = var1.z - var2; var13 <= var1.z + var2; var13++) {
            int var32 = var12 - var1.x;
            int var34 = var13 - var1.z;
            int var37 = var32 * var32 + var34 * var34;
            if (var37 < var11) {
               long var17 = ChunkPos.toLong(var12, var13);
               Long var45 = this.scannedAt.get(var17);
               if (var45 != null) {
                  long var82 = var45;
                  if (var3 - var82 < 20000L) {
                     continue;
                  }
               }

               if (this.mc.world.isChunkLoaded(var12, var13)) {
                  var9 = var17;
                  var11 = var37;
               }
            }
         }
      }

      return var9;
   }

   static {
      int[] var20 = new int[]{10, 40, 130};
      DARK = var20;
      int[] var22 = new int[]{120, 190, 255};
      MID = var22;
      int[] var24 = new int[]{255, 255, 255};
      BRIGHT = var24;
   }
}
