package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class RotatedDeepslateEsp extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> tracer;
   private static final Color HIGHLIGHT = new Color(255, 255, 255, 255);
   private final Long2ObjectMap<LongSet> chunks;
   private final ExecutorService workerThread;

   public RotatedDeepslateEsp() {
      super(LarpAddon.MISC, "rotated-deepslate-esp", "shows you rotated deepslate");
      SettingGroup var13 = this.settings.getDefaultGroup();
      this.sgGeneral = var13;
      Setting var16 = this.sgGeneral.add(new Builder().name("tracer").description("tracer-desc").defaultValue(true).build());
      this.tracer = var16;
      Long2ObjectOpenHashMap var17 = new Long2ObjectOpenHashMap();
      this.chunks = var17;
      ExecutorService var18 = Executors.newSingleThreadExecutor();
      this.workerThread = var18;
   }

   @EventHandler
   private void onChunkData(ChunkDataEvent var1) {
      WorldChunk var4 = var1.chunk();
      this.searchChunk(var4);
   }

   @EventHandler
   private void onBlockUpdate(BlockUpdateEvent var1) {
      int var21 = var1.pos.getX();
      int var24 = var1.pos.getY();
      int var27 = var1.pos.getZ();
      boolean var30 = isRotated(var1.newState);
      boolean var47;
      if (!var30 && isRotated(var1.oldState)) {
         var47 = true;
      } else {
         var47 = false;
      }

      if (var30 || var47) {
         long var16 = ChunkPos.toLong(var21 >> 4, var27 >> 4);
         long var10000 = BlockPos.asLong(var21, var24, var27);
         ExecutorService var45 = this.workerThread;
         Runnable var52 = () -> {
            Long2ObjectMap var14x = this.chunks;
            synchronized (var14x) {
               if (var30) {
                  int var48 = var21 >> 4;
                  int var54 = var27 >> 4;
                  if (this.outOfRange(var48, var54)) {
                     return;
                  }

                  this.chunks.computeIfAbsent(var16, var0 -> new LongOpenHashSet()).add(var10000);
               } else {
                  LongSet var19 = this.chunks.get(var16);
                  if (var19 == null) {
                     return;
                  }

                  var19.remove(var10000);
                  if (var19.isEmpty()) {
                     this.chunks.remove(var16);
                  }
               }
            }
         };
         var45.submit(var52);
      }
   }

   private void searchChunk(Chunk var1) {
      this.workerThread.submit(() -> {
         if (this.isActive()) {
            ChunkPos var16 = var1.getPos();
            int var56 = var16.x;
            int var76 = var16.z;
            if (!this.outOfRange(var56, var76)) {
               LongOpenHashSet var19 = new LongOpenHashSet();
               Mutable var20 = new Mutable();

               for (int var9 = var16.getStartX(); var9 <= var16.getEndX(); var9++) {
                  for (int var10 = var16.getStartZ(); var10 <= var16.getEndZ(); var10++) {
                     int var43 = var1.getHeightmap(Type.WORLD_SURFACE).get(var9 - var16.getStartX(), var10 - var16.getStartZ());

                     for (int var12 = this.mc.world.getBottomY(); var12 < var43; var12++) {
                        var20.set(var9, var12, var10);
                        if (isRotated(var1.getBlockState(var20))) {
                           var19.add(var20.asLong());
                        }
                     }
                  }
               }

               Long2ObjectMap var25 = this.chunks;
               synchronized (var25) {
                  if (var19.isEmpty()) {
                     this.chunks.remove(var16.toLong());
                  } else {
                     this.chunks.put(var16.toLong(), var19);
                  }
               }
            }
         }
      });
   }

   private static boolean isRotated(BlockState var0) {
      return var0.isOf(Blocks.DEEPSLATE) && var0.get(Properties.AXIS) != Axis.Y;
   }

   @Override
   public void onActivate() {
      Long2ObjectMap var4 = this.chunks;
      synchronized (var4) {
         this.chunks.clear();
      }

      for (Chunk var17 : Utils.chunks()) {
         this.searchChunk(var17);
      }
   }

   @Override
   public void onDeactivate() {
      Long2ObjectMap var4 = this.chunks;
      synchronized (var4) {
         this.chunks.clear();
      }
   }

   @Override
   public String getInfoString() {
      return null;
   }

   private boolean outOfRange(int var1, int var2) {
      if (this.mc.player == null) {
         return true;
      } else {
         int var13 = Utils.getRenderDistance() + 1;
         int var19 = ChunkSectionPos.getSectionCoord(this.mc.player.getBlockPos().getX());
         int var25 = ChunkSectionPos.getSectionCoord(this.mc.player.getBlockPos().getZ());
         int var32 = var19 + var13;
         if (var1 <= var32) {
            int var34 = var19 - var13;
            if (var1 >= var34) {
               int var36 = var25 + var13;
               if (var2 <= var36) {
                  int var38 = var25 - var13;
                  if (var2 >= var38) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      Long2ObjectMap var33 = this.chunks;
      synchronized (var33) {
         ObjectIterator var37 = this.chunks.long2ObjectEntrySet().iterator();

         while (var37.hasNext()) {
            Entry var42 = (Entry)var37.next();
            long var21 = var42.getLongKey();
            int var90 = ChunkPos.getPackedX(var21);
            int var96 = ChunkPos.getPackedZ(var21);
            if (this.outOfRange(var90, var96)) {
               var37.remove();
            } else {
               LongIterator var55 = ((LongSet)var42.getValue()).iterator();

               while (var55.hasNext()) {
                  long var24 = var55.next();
                  double var26 = BlockPos.unpackLongX(var24);
                  double var28 = BlockPos.unpackLongY(var24);
                  double var30 = BlockPos.unpackLongZ(var24);
                  var1.renderer.boxLines(var26, var28, var30, var26 + 1.0, var28 + 1.0, var30 + 1.0, HIGHLIGHT, 0);
                  if (this.tracer.get()) {
                     var1.renderer.line(RenderUtils.center.x, RenderUtils.center.y, RenderUtils.center.z, var26 + 0.5, var28 + 0.5, var30 + 0.5, HIGHLIGHT);
                  }
               }
            }
         }
      }
   }
}
