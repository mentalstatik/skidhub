package dev.larp.addon.scan;

import dev.larp.addon.util.IntList;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.world.chunk.ChunkSection;

public record ChunkSnapshot(int cx, int cz, int bottom, ChunkSection[] sections, int[] heights, int[] occupants, int[][] biomes, byte[][] light) {
   public int[] encode() {
      IntList var1 = new IntList();
      int var72 = this.cx;
      var1.add(var72);
      int var74 = this.cz;
      var1.add(var74);
      int var76 = this.bottom;
      var1.add(var76);
      int var79 = this.sections.length;
      var1.add(var79);

      for (int var6 = 0; var6 < this.sections.length; var6++) {
         ChunkSection var41 = this.sections[var6];
         if (var41 != null && !var41.isEmpty()) {
            ArrayList var45 = new ArrayList();
            var41.getBlockStateContainer().count((var1x, var2x) -> {
               if (var2x > 0) {
                  Integer var8x = Block.getRawIdFromState(var1x);
                  var45.add(var8x);
               }
            });
            if (var45.size() == 1) {
               var1.add(1);
               var1.add((Integer)var45.get(0));
            } else {
               var1.add(4096);

               for (int var122 = 0; var122 < 16; var122++) {
                  for (int var10 = 0; var10 < 16; var10++) {
                     for (int var11 = 0; var11 < 16; var11++) {
                        var1.add(Block.getRawIdFromState(var41.getBlockState(var11, var122, var10)));
                     }
                  }
               }
            }
         } else {
            var1.add(0);
         }

         for (int var66 : this.biomes[var6]) {
            var1.add(var66);
         }
      }

      for (int var25 : this.heights) {
         var1.add(var25);
      }

      var1.add(this.occupants.length);

      for (int var35 : this.occupants) {
         var1.add(var35);
      }

      return var1.array();
   }
}
