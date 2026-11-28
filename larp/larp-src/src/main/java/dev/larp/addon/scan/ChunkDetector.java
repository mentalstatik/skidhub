package dev.larp.addon.scan;

import dev.larp.addon.modules.MeiMeiDebug;
import dev.larp.addon.toast.SuspicionToast;
import java.util.ArrayDeque;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;

public final class ChunkDetector {
   final ClientWorld scope;
   public final ChunkCapture input;
   public final int bottom;
   public final int sectionCount;
   public final ArrayBlockingQueue<EngineRequest> queue;
   public final Set<Long> pending;
   public final LinkedHashSet<ChunkPos> dirty;
   public final ArrayDeque<ChunkPos> sweep;
   final ExecutorService worker;
   public volatile EngineRequest context;
   public volatile double[] frame;
   public volatile boolean closed;
   public volatile boolean overflow;
   public int cx;
   public int cz;
   public int range;
   final MeiMeiDebug this$0;

   public ChunkDetector(MeiMeiDebug var1, ClientWorld var2) {
      this.this$0 = var1;
      ArrayBlockingQueue var20 = new ArrayBlockingQueue(512);
      this.queue = var20;
      KeySetView var21 = ConcurrentHashMap.newKeySet();
      this.pending = var21;
      LinkedHashSet var22 = new LinkedHashSet();
      this.dirty = var22;
      ArrayDeque var23 = new ArrayDeque();
      this.sweep = var23;
      double[] var25 = new double[0];
      this.frame = var25;
      this.cx = Integer.MIN_VALUE;
      this.scope = var2;
      ChunkCapture var28 = new ChunkCapture(var2);
      this.input = var28;
      int var30 = var2.getBottomSectionCoord();
      this.bottom = var30;
      int var32 = var2.countVerticalSections();
      this.sectionCount = var32;
      ExecutorService var35 = Executors.newSingleThreadExecutor(var1x -> {
         String var14 = this.this$0.getClass().getSimpleName() + "-worker";
         Thread var2x = new Thread(var1x, var14);
         var2x.setDaemon(true);
         return var2x;
      });
      this.worker = var35;
      this.worker.execute(this::run);
   }

   void run() {
      NoiseEngine var7 = null;

      label97: {
         label98: {
            label99: {
               try {
                  try {
                     this.input.prepare();
                     if (!this.closed) {
                        var7 = this.this$0.createEngine(this.input);
                        EngineRequest var8 = null;

                        while (true) {
                           if (this.closed || Thread.currentThread().isInterrupted()) {
                              break label99;
                           }

                           EngineRequest var9 = this.context;
                           if (var9 == null) {
                              Thread.sleep(5L);
                           } else {
                              if (var9 != var8) {
                                 double[] var87 = var7.accept(var9.op(), var9.ints(), var9.values(), var9.bytes());
                                 this.publish(var87);
                                 var8 = var9;
                              }

                              TimeUnit var115 = TimeUnit.MILLISECONDS;
                              EngineRequest var59 = this.queue.poll(20L, var115);
                              if (var59 != null) {
                                 if (var59.snapshot() != null) {
                                    ChunkSnapshot var11 = var59.snapshot();

                                    try {
                                       int[] var117 = var11.encode();
                                       double[] var122 = new double[0];
                                       byte[][] var127 = var11.light();
                                       double[] var91 = var7.accept(1, var117, var122, var127);
                                       this.publish(var91);
                                    } catch (Throwable var11x) {
                                       this.pending.remove(ChunkPos.toLong(var11.cx(), var11.cz()));
                                       throw var11x;
                                    }

                                    this.pending.remove(ChunkPos.toLong(var11.cx(), var11.cz()));
                                 } else {
                                    double[] var103 = var7.accept(var59.op(), var59.ints(), var59.values(), var59.bytes());
                                    this.publish(var103);
                                 }
                              }
                           }
                        }
                     }
                  } catch (InterruptedException var12) {
                     Thread.currentThread().interrupt();
                     break label98;
                  } catch (Throwable var13) {
                     if (!this.closed) {
                        MeiMeiDebug.access$000(this.this$0).execute(() -> {
                           if (this.this$0.session == this) {
                              MeiMeiDebug var10000 = this.this$0;
                              Object[] var14x = new Object[1];
                              String var15x = var13.toString();
                              var14x[0] = var15x;
                              var10000.error("Detector stopped: %s", var14x);
                           }
                        });
                     }
                     break label97;
                  }
               } catch (Throwable var14) {
                  this.closed = true;
                  if (var7 != null) {
                     var7.close();
                  }

                  throw var14;
               }

               this.closed = true;
               if (var7 != null) {
                  var7.close();
               }

               return;
            }

            this.closed = true;
            if (var7 != null) {
               var7.close();
               return;
            }

            return;
         }

         this.closed = true;
         if (var7 != null) {
            var7.close();
            return;
         }

         return;
      }

      this.closed = true;
      if (var7 != null) {
         var7.close();
      }
   }

   public void stop() {
      this.closed = true;
      this.worker.shutdownNow();
      this.queue.clear();
      this.pending.clear();
      double[] var12 = new double[0];
      this.frame = var12;
   }

   void publish(double[] var1) {
      if (!this.closed && var1 != null) {
         this.frame = var1;

         for (int var5 = 0; var5 + 4 < var1.length; var5 += 5) {
            int var29 = var5 + 4;
            if (var1[var29] != 0.0) {
               int var31 = var5 + 3;
               boolean var24;
               if (var1[var31] != 0.0) {
                  var24 = true;
               } else {
                  var24 = false;
               }

               boolean var6 = var24;
               MeiMeiDebug.access$100(this.this$0)
                  .execute(
                     () -> {
                        if (this.this$0.session == this
                           && this.this$0.world == this.scope
                           && this.this$0.toast.get()
                           && MeiMeiDebug.access$200(this.this$0).getToastManager() != null) {
                           MeiMeiDebug.access$300(this.this$0).getToastManager().add(new SuspicionToast(var6));
                        }
                     }
                  );
            }
         }
      }
   }

   public void offer(EngineRequest var1) {
      if (!this.closed && !this.queue.offer(var1)) {
         this.overflow = true;
      }
   }
}
