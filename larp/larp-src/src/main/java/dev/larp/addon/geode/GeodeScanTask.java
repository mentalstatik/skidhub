package dev.larp.addon.geode;

import dev.larp.addon.modules.GeodeEsp;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;

public final class GeodeScanTask {
   public final long key;
   public final Chunk chunk;
   public final LongSet amethyst;
   public final LongSet calcite;
   public final LongSet columns;
   int sectionIndex;
   int index;

   public GeodeScanTask(long var1, Chunk var3) {
      LongOpenHashSet var5 = new LongOpenHashSet();
      this.amethyst = var5;
      LongOpenHashSet var11 = new LongOpenHashSet();
      this.calcite = var11;
      LongOpenHashSet var12 = new LongOpenHashSet();
      this.columns = var12;
      this.key = var1;
      this.chunk = var3;
   }

   public boolean step() {
      ChunkSection[] var16 = this.chunk.getSectionArray();
      if (this.sectionIndex == var16.length) {
         return true;
      } else {
         ChunkSection var20 = var16[this.sectionIndex];
         if (this.index != 0 || var20 != null && !var20.isEmpty() && var20.hasAny(var0 -> GeodeEsp.isAmethyst(var0) || GeodeEsp.isCalcite(var0))) {
            int var32 = this.index & 15;
            int var36 = this.index >>> 4 & 15;
            int var39 = this.index >>> 8;
            BlockState var41 = var20.getBlockState(var32, var39, var36);
            boolean var43 = GeodeEsp.isAmethyst(var41);
            boolean var45 = GeodeEsp.isCalcite(var41);
            if (var43 || var45) {
               long var13 = BlockPos.asLong(
                  this.chunk.getPos().getStartX() + var32, this.chunk.getBottomY() + (this.sectionIndex << 4) + var39, this.chunk.getPos().getStartZ() + var36
               );
               if (var43) {
                  this.amethyst.add(var13);
               } else {
                  this.calcite.add(var13);
                  this.columns.add(GeodeEsp.column(var13));
               }
            }

            int var90 = this.index + 1;
            this.index = var90;
            if (var90 == 4096) {
               this.index = 0;
               int var94 = this.sectionIndex + 1;
               this.sectionIndex = var94;
               return false;
            }
         } else {
            int var75 = this.sectionIndex + 1;
            this.sectionIndex = var75;
         }

         return false;
      }
   }
}
