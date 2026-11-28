package dev.larp.addon.geode;

import dev.larp.addon.modules.GeodeEsp;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongIterators;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.block.BlockState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos.Mutable;

public final class GeodePredictTask {
   public final long key;
   public final LongSet purple;
   public final LongSet red;
   final LongIterator amethyst;
   final LongSet seenPredicted;
   final Mutable at;
   LongIterator candidates;
   int origin;
   boolean purpleDone;
   final GeodeEsp this$0;

   public GeodePredictTask(GeodeEsp var1, long var2) {
      this.this$0 = var1;
      LongOpenHashSet var14 = new LongOpenHashSet();
      this.purple = var14;
      LongOpenHashSet var15 = new LongOpenHashSet();
      this.red = var15;
      LongOpenHashSet var16 = new LongOpenHashSet();
      this.seenPredicted = var16;
      Mutable var17 = new Mutable();
      this.at = var17;
      this.candidates = LongIterators.EMPTY_ITERATOR;
      this.key = var2;
      LongIterator var26 = var1.chunks.get(var2).amethyst().iterator();
      this.amethyst = var26;
   }

   public boolean step() {
      if (!this.purpleDone) {
         if (this.amethyst.hasNext()) {
            long var151 = this.amethyst.nextLong();
            if (this.this$0.nearCalcite(var151, false)) {
               this.purple.add(var151);
            }

            return false;
         }

         this.purpleDone = true;
      }

      if (!this.this$0.seedSim.get()) {
         return true;
      } else if (this.candidates.hasNext()) {
         long var149 = this.candidates.nextLong();
         int var51 = BlockPos.unpackLongX(var149);
         int var54 = BlockPos.unpackLongY(var149);
         int var57 = BlockPos.unpackLongZ(var149);
         if (ChunkPos.toLong(var51 >> 4, var57 >> 4) == this.key && this.seenPredicted.add(var149)) {
            if (this.this$0.world.isOutOfHeightLimit(var54)) {
               return false;
            }

            if (!this.this$0.nearCalcite(var149, true)) {
               return false;
            }

            BlockState var77 = this.this$0.world.getBlockState(this.at.set(var51, var54, var57));
            if (!GeodeEsp.isAmethyst(var77) && !var77.isIn(BlockTags.FEATURES_CANNOT_REPLACE)) {
               this.red.add(var149);
               return false;
            }
         }

         return false;
      } else if (this.origin == 25) {
         return true;
      } else {
         int var32 = this.origin % 5 - 2;
         int var36 = this.origin / 5 - 2;
         int var105 = this.origin + 1;
         this.origin = var105;
         Geode var42 = this.this$0.predicted.get(ChunkPos.toLong(ChunkPos.getPackedX(this.key) + var32, ChunkPos.getPackedZ(this.key) + var36));
         Object var134;
         if (var42 == null) {
            var134 = LongIterators.EMPTY_ITERATOR;
         } else {
            var134 = var42.amethyst.iterator();
         }

         this.candidates = (LongIterator)var134;
         return false;
      }
   }
}
