package dev.larp.addon.scan;

import dev.larp.addon.modules.LarpHoleEsp;
import it.unimi.dsi.fastutil.objects.Reference2BooleanMap;
import it.unimi.dsi.fastutil.objects.Reference2BooleanOpenHashMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public final class PassabilityCache {
   private final Reference2BooleanMap<BlockState> passable;
   private Chunk cached;
   final LarpHoleEsp this$0;

   public PassabilityCache(LarpHoleEsp var1) {
      this.this$0 = var1;
      Reference2BooleanOpenHashMap var6 = new Reference2BooleanOpenHashMap();
      this.passable = var6;
   }

   public BlockState state(int var1, int var2, int var3) {
      if (LarpHoleEsp.access$000(this.this$0).world != null && !LarpHoleEsp.access$100(this.this$0).world.isOutOfHeightLimit(var2)) {
         int var21 = var1 >> 4;
         int var23 = var3 >> 4;
         if (this.cached == null || this.cached.getPos().x != var21 || this.cached.getPos().z != var23) {
            if (!LarpHoleEsp.access$200(this.this$0).world.isChunkLoaded(var21, var23)) {
               return Blocks.VOID_AIR.getDefaultState();
            }

            WorldChunk var56 = LarpHoleEsp.access$300(this.this$0).world.getChunk(var21, var23);
            this.cached = var56;
         }

         return this.cached.getBlockState(new BlockPos(var1, var2, var3));
      } else {
         return Blocks.VOID_AIR.getDefaultState();
      }
   }

   public boolean passable(BlockState var1) {
      if (this.passable.containsKey(var1)) {
         return this.passable.getBoolean(var1);
      } else {
         ClientWorld var21 = LarpHoleEsp.access$400(this.this$0).world;
         boolean var10 = var1.getCollisionShape(var21, BlockPos.ORIGIN).isEmpty();
         this.passable.put(var1, var10);
         return var10;
      }
   }
}
