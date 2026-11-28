package dev.larp.addon.scan;

import dev.larp.addon.modules.ChunkFinderBase;
import dev.larp.addon.modules.LarpChunkfinderV4;
import dev.larp.addon.util.ChunkUtil;
import dev.larp.addon.util.ScheduledLoop;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;
import org.slf4j.LoggerFactory;

public final class NativeFinderWorker {
   public final ClientWorld world;
   private final LinkedHashMap<Long, WorldChunk> pending;
   public final AtomicInteger announcements;
   public final ScheduledLoop loop;
   public volatile FinderView view;
   public volatile double[] rows;
   private long handle;
   private long lastFrame;
   private long lastRebuild;
   private int lastMethod;
   private int initialAt;
   private final int initialX;
   private final int initialZ;
   private final int initialRadius;
   private final int initialWidth;
   final LarpChunkfinderV4 this$0;

   public NativeFinderWorker(LarpChunkfinderV4 var1, ClientWorld var2, ChunkPos var3, int var4) {
      this.this$0 = var1;
      LinkedHashMap var18 = new LinkedHashMap();
      this.pending = var18;
      AtomicInteger var19 = new AtomicInteger();
      this.announcements = var19;
      this.lastMethod = -1;
      this.world = var2;
      int var23 = var3.x;
      this.initialX = var23;
      int var25 = var3.z;
      this.initialZ = var25;
      this.initialRadius = var4;
      int var29 = var4 * 2 + 1;
      this.initialWidth = var29;
      ScheduledLoop var30 = new ScheduledLoop(() -> {
         if (this.handle != 0L) {
            LarpChunkfinderV4.ᓚᘏᗢ︀︊︎(this.handle);
            this.handle = 0L;
         }
      });
      this.loop = var30;
   }

   public void start() {
      this.loop.start(this::pump, var0 -> LoggerFactory.getLogger("larp-addon").error("chunkfinder v4 worker stopped", var0));
   }

   public void close() {
      this.loop.close();
      LinkedHashMap<Long, WorldChunk> var6 = this.pending;
      synchronized (var6) {
         this.pending.clear();
      }

      this.rows = null;
   }

   public void offer(WorldChunk var1) {
      if (var1 != null && !this.loop.isClosed()) {
         LinkedHashMap<Long, WorldChunk> var12 = this.pending;
         synchronized (var12) {
            long var5 = var1.getPos().toLong();
            if (this.pending.containsKey(var5) || this.pending.size() < 8192) {
               this.pending.put(var5, var1);
            }
         }
      }
   }

   private void pump() {
      if (!this.loop.isClosed() && LarpChunkfinderV4.access$000(this.this$0).world == this.world) {
         if (this.handle == 0L) {
            long var147 = LarpChunkfinderV4.ᓚᘏᗢ︀︄︇();
            this.handle = var147;
            if (this.handle == 0L) {
               throw new IllegalStateException("native allocation failed");
            }
         }

         long var15 = System.nanoTime() + 4000000L;

         do {
            WorldChunk var46 = this.nextChunk();
            if (var46 == null) {
               break;
            }

            ChunkPos var113 = var46.getPos();
            if (this.world.getChunkManager().getWorldChunk(var113.x, var113.z, false) == var46) {
               int[] var119 = ChunkUtil.e(var46);
               int[] var121 = ChunkUtil.p(var46);
               if (this.loop.isClosed()) {
                  return;
               }

               if (LarpChunkfinderV4.access$100(this.this$0).world != this.world) {
                  return;
               }

               ClientPlayNetworkHandler var132 = LarpChunkfinderV4.access$200(this.this$0).getNetworkHandler();
               String var135;
               if (var132 == null) {
                  var135 = null;
               } else {
                  var135 = var132.getBrand();
               }

               LarpChunkfinderV4.ᓚᘏᗢ︈︊︋(this.handle, var113.x, var113.z, var119, var121, var46.getSectionArray().length, var46.getBottomSectionCoord(), var135);
            }
         } while (!this.loop.isClosed() && System.nanoTime() < var15);

         FinderView var237 = this.view;
         if (var237 != null && !this.loop.isClosed()) {
            if (LarpChunkfinderV4.access$300(this.this$0).world != this.world) {
               return;
            }

            long var18 = System.nanoTime();
            if (var18 - this.lastFrame < 16000000L) {
               return;
            }

            byte var168;
            if (var237.stop()) {
               var168 = 4;
            } else {
               var168 = 5;
            }

            long var184 = this.handle;
            ChunkFinderBase.dispatch(2, var168, var184);
            if ((LarpChunkfinderV4.ᓚᘏᗢ︌️︋(this.handle) != 0 || var237.method() != this.lastMethod) && var18 - this.lastRebuild >= 150000000L) {
               long var80 = this.handle;
               byte var217;
               if (var237.toast()) {
                  var217 = 1;
               } else {
                  var217 = 0;
               }

               int var218 = var237.method();
               LarpChunkfinderV4.ᓚᘏᗢ︈︇︁(var80, var18, var217, var218);
               this.lastRebuild = var18;
               int var158 = var237.method();
               this.lastMethod = var158;
               this.announcements.addAndGet(LarpChunkfinderV4.ᓚᘏᗢ︈︄︄(this.handle));
            }

            double var110;
            if (this.lastFrame == 0L) {
               var110 = 0.0;
            } else {
               var110 = (var18 - this.lastFrame) / 1.0E9;
            }

            this.lastFrame = var18;
            long var93 = this.handle;
            int var215 = var237.cx();
            int var220 = var237.cz();
            int var222 = var237.distance();
            byte var229;
            if (var237.trace()) {
               var229 = 1;
            } else {
               var229 = 0;
            }

            double var230 = var237.x();
            double var233 = var237.y();
            double var235 = var237.z();
            double[] var95 = LarpChunkfinderV4.ᓚᘏᗢ︈︍︉(var93, var110, var215, var220, var222, var229, var230, var233, var235, var18);
            if (!this.loop.isClosed() && LarpChunkfinderV4.access$400(this.this$0).world == this.world) {
               this.rows = var95;
               return;
            }
         }
      } else {
         this.close();
      }
   }

   private WorldChunk nextChunk() {
      LinkedHashMap<Long, WorldChunk> var8 = this.pending;
      synchronized (var8) {
         Iterator var12 = this.pending.entrySet().iterator();
         if (var12.hasNext()) {
            WorldChunk var33 = (WorldChunk)((Entry)var12.next()).getValue();
            var12.remove();
            return var33;
         }
      }

      while (this.initialAt < this.initialWidth * this.initialWidth) {
         int var39 = this.initialAt;
         int var46 = var39 + 1;
         this.initialAt = var46;
         ClientChunkManager var10000 = this.world.getChunkManager();
         int var10001 = this.initialX - this.initialRadius;
         int var57 = this.initialWidth;
         var10001 += var39 % var57;
         int var10002 = this.initialZ - this.initialRadius;
         int var63 = this.initialWidth;
         WorldChunk var23 = var10000.getWorldChunk(var10001, var10002 + var39 / var63, false);
         if (var23 != null) {
            return var23;
         }
      }

      return null;
   }
}
