package dev.larp.addon.scan;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;

public final class BlockScanner {
   private BlockScanner() {
   }

   public static Long2ObjectMap<BlockState> scan(Chunk var0, Set<Block> var1, int var2, BooleanSupplier var3) {
      Long2ObjectOpenHashMap var4 = new Long2ObjectOpenHashMap();
      if (var1.isEmpty()) {
         return var4;
      } else {
         ChunkPos var22 = var0.getPos();
         ChunkSection[] var24 = var0.getSectionArray();

         for (int var11 = 0; var11 < var24.length; var11++) {
            if (var3.getAsBoolean()) {
               return null;
            }

            int var32 = (var0.getBottomSectionCoord() + var11) * 16;
            if (var32 > var2) {
               break;
            }

            ChunkSection var36 = var24[var11];
            if (var36 != null && !var36.isEmpty() && var36.hasAny(var1xx -> {
               Block var5x = var1xx.getBlock();
               return var1.contains(var5x);
            })) {
               for (int var14 = 0; var14 < 16 && var32 + var14 <= var2; var14++) {
                  if (var3.getAsBoolean()) {
                     return null;
                  }

                  for (int var15 = 0; var15 < 16; var15++) {
                     for (int var16 = 0; var16 < 16; var16++) {
                        BlockState var53 = var36.getBlockState(var16, var14, var15);
                        Block var75 = var53.getBlock();
                        if (var1.contains(var75)) {
                           var4.put(BlockPos.asLong(var22.getStartX() + var16, var32 + var14, var22.getStartZ() + var15), var53);
                        }
                     }
                  }
               }
            }
         }

         return var4;
      }
   }
}
