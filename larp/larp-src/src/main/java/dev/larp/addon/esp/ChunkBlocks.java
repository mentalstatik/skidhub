package dev.larp.addon.esp;

import dev.larp.addon.scan.BlockScanner;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.BooleanSupplier;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.Chunk;

public class ChunkBlocks {
   private final int x;
   private final int z;
   public Long2ObjectMap<EspBlock> blocks;

   public ChunkBlocks(int var1, int var2) {
      this.x = var1;
      this.z = var2;
   }

   public void remove(BlockPos var1) {
      if (this.blocks != null) {
         EspBlock var9 = this.blocks.remove(EspBlock.getKey(var1));
         if (var9 != null) {
            var9.group.remove(var9);
         }
      }
   }

   public int size() {
      return this.blocks == null ? 0 : this.blocks.size();
   }

   public EspBlock get(int var1, int var2, int var3) {
      return this.blocks == null ? null : this.blocks.get(EspBlock.getKey(var1, var2, var3));
   }

   public void update(int var1, int var2, int var3) {
      if (this.blocks != null) {
         EspBlock var13 = this.blocks.get(EspBlock.getKey(var1, var2, var3));
         if (var13 != null) {
            var13.update();
         }
      }
   }

   public void update() {
      if (this.blocks != null) {
         ObjectIterator var8 = this.blocks.values().iterator();

         while (var8.hasNext()) {
            ((EspBlock)var8.next()).update();
         }
      }
   }

   public void add(BlockPos var1, boolean var2) {
      int var20 = var1.getX();
      int var21 = var1.getY();
      int var24 = var1.getZ();
      EspBlock var3 = new EspBlock(var20, var21, var24);
      if (this.blocks == null) {
         Long2ObjectOpenHashMap var16 = new Long2ObjectOpenHashMap(64);
         this.blocks = var16;
      }

      this.blocks.put(EspBlock.getKey(var1), var3);
      if (var2) {
         var3.update();
      }
   }

   public void add(BlockPos var1) {
      this.add(var1, true);
   }

   public void detach() {
      if (this.blocks != null) {
         ReferenceOpenHashSet var6 = new ReferenceOpenHashSet();

         for (EspBlock var23 : this.blocks.values()) {
            if (var23.group != null) {
               var6.add(var23.group);
            }

            var23.group = null;
            var23.loaded = false;
         }

         Iterator var14 = var6.iterator();

         while (var14.hasNext()) {
            ((EspBlockGroup)var14.next()).removeUnloaded();
         }
      }
   }

   @EventHandler
   public void render(Render3DEvent var1) {
      if (this.blocks != null) {
         ObjectIterator var10 = this.blocks.values().iterator();

         while (var10.hasNext()) {
            ((EspBlock)var10.next()).render(var1);
         }
      }
   }

   public boolean shouldBeDeleted() {
      int var7 = Utils.getRenderDistance() + 1;
      int var12 = ChunkSectionPos.getSectionCoord(MeteorClient.mc.player.getBlockPos().getX());
      int var17 = ChunkSectionPos.getSectionCoord(MeteorClient.mc.player.getBlockPos().getZ());
      return !MeteorClient.mc.world.isChunkLoaded(this.x, this.z)
         || this.x > var12 + var7
         || this.x < var12 - var7
         || this.z > var17 + var7
         || this.z < var17 - var7;
   }

   public static ChunkBlocks searchChunk(Chunk var0, Set<Block> var1, int var2, BooleanSupplier var3) {
      Long2ObjectMap<BlockState> var17 = BlockScanner.scan(var0, var1, var2, var3);
      if (var17 == null) {
         return null;
      } else {
         int var51 = var0.getPos().x;
         int var59 = var0.getPos().z;
         ChunkBlocks var19 = new ChunkBlocks(var51, var59);
         if (!var17.isEmpty()) {
            int var61 = var17.size();
            var19.blocks = new Long2ObjectOpenHashMap<>(var61);

            for (Long2ObjectMap.Entry<BlockState> var30 : var17.long2ObjectEntrySet()) {
               long var14 = var30.getLongKey();
               int var54 = BlockPos.unpackLongX(var14);
               int var64 = BlockPos.unpackLongY(var14);
               int var68 = BlockPos.unpackLongZ(var14);
               EspBlock var34 = new EspBlock(var54, var64, var68);
               BlockState var44 = (BlockState)var30.getValue();
               var34.state = var44;
               var19.blocks.put(EspBlock.getKey(var34.x, var34.y, var34.z), var34);
            }
         }

         return var19;
      }
   }

   public double distanceSq(Vec3d var1) {
      double var7 = (this.x << 4) + 8 - var1.x;
      double var9 = (this.z << 4) + 8 - var1.z;
      return var7 * var7 + var9 * var9;
   }
}
