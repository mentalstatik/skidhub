package dev.larp.addon.shot;

import dev.larp.addon.modules.PlayerBypassV3;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.ChunkPos;

public final class ShotStore {
   private static final int AIR = Block.getRawIdFromState(Blocks.AIR.getDefaultState());
   private final Map<Long, int[][]> shots;
   private final Set<Long> covered;
   private final Map<Long, Integer> barren;
   private final AtomicInteger revision;

   public ShotStore() {
      ConcurrentHashMap var2 = new ConcurrentHashMap();
      this.shots = var2;
      KeySetView var7 = ConcurrentHashMap.newKeySet();
      this.covered = var7;
      ConcurrentHashMap var8 = new ConcurrentHashMap();
      this.barren = var8;
      AtomicInteger var9 = new AtomicInteger();
      this.revision = var9;
   }

   public int put(int var1, int var2, int[][] var3) {
      long var8 = ChunkPos.toLong(var1, var2);
      boolean var17 = this.covered.contains(var8);
      this.shots.put(var8, var3);
      boolean var11 = false;

      for (int var12 = 6; var12 <= 23 && var12 < var3.length; var12++) {
         if (var3[var12] != null) {
            var11 = true;
            break;
         }
      }

      if (var11) {
         if (this.covered.add(var8)) {
            this.revision.incrementAndGet();
         }

         this.barren.remove(var8);
         return 1;
      } else {
         if (this.covered.remove(var8)) {
            this.revision.incrementAndGet();
         }

         this.barren.merge(var8, 1, Integer::sum);
         return var17 ? -1 : 0;
      }
   }

   private static boolean blank(int[][] var0) {
      for (int var3 = 6; var3 <= 23 && var3 < var0.length; var3++) {
         int[] var13 = var0[var3];
         if (var13 != null) {
            int[] var15 = var13;
            int var17 = var13.length;

            for (int var7 = 0; var7 < var17; var7++) {
               if (var15[var7] != AIR) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public void drop(long var1) {
      if (this.shots.remove(var1) != null || this.covered.remove(var1) || this.barren.remove(var1) != null) {
         this.revision.incrementAndGet();
      }
   }

   public Set<Long> covered() {
      return this.covered;
   }

   public int revision() {
      return this.revision.get();
   }

   void loadShot(long var1, int[][] var3) {
      if (this.shots.putIfAbsent(var1, var3) == null && !blank(var3) && this.covered.add(var1)) {
         this.revision.incrementAndGet();
      }
   }

   void removeShot(long var1) {
      if (this.shots.remove(var1) != null || this.covered.remove(var1)) {
         this.revision.incrementAndGet();
      }
   }

   public boolean exhausted(long var1) {
      return this.barren.getOrDefault(var1, 0) >= 3;
   }

   public boolean ticked(int var1, int var2, int[][] var3) {
      int[][] var17 = this.shots.get(ChunkPos.toLong(var1, var2));
      if (var17 != null && !blank(var17)) {
         for (int var8 = 6; var8 <= 23; var8++) {
            int[] var58;
            if (var8 < var17.length) {
               var58 = var17[var8];
            } else {
               var58 = null;
            }

            int[] var9 = var58;
            int[] var56;
            if (var8 < var3.length) {
               var56 = var3[var8];
            } else {
               var56 = null;
            }

            int[] var10 = var56;
            if (var58 != null || var56 != null) {
               if (var58 != null && var56 != null) {
                  if (!Arrays.equals(var58, var56)) {
                     for (int var11 = 0; var11 < var9.length; var11++) {
                        if (var9[var11] != var10[var11] && PlayerBypassV3.isTickMark(var9[var11], var10[var11])) {
                           return true;
                        }
                     }
                  }
               } else {
                  int[] var52;
                  if (var58 != null) {
                     var52 = var58;
                  } else {
                     var52 = var56;
                  }

                  int[] var86 = var52;

                  for (int var12 = 0; var12 < var86.length; var12++) {
                     int var45;
                     if (var9 != null) {
                        var45 = var9[var12];
                     } else {
                        var45 = 0;
                     }

                     byte var13 = (byte)var45;
                     int var57;
                     if (var10 != null) {
                        var57 = var10[var12];
                     } else {
                        var57 = 0;
                     }

                     if (var13 != var57 && PlayerBypassV3.isTickMark(var13, var57)) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   public boolean holds(long var1) {
      return this.covered.contains(var1);
   }

   public void wipe() {
      this.shots.clear();
      this.covered.clear();
      this.barren.clear();
   }

   Set<Entry<Long, int[][]>> shotEntries() {
      return this.shots.entrySet();
   }
}
