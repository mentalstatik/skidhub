package dev.larp.addon.util;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

public final class ScheduledLoop implements AutoCloseable {
   private final ScheduledThreadPoolExecutor executor;
   private final AtomicBoolean closed;
   private final Runnable cleanup;

   public ScheduledLoop(Runnable var1) {
      AtomicBoolean var3 = new AtomicBoolean();
      this.closed = var3;
      this.cleanup = var1;
      ScheduledThreadPoolExecutor var16 = new ScheduledThreadPoolExecutor(1, var0 -> {
         Thread var1x = new Thread(var0, "worker");
         var1x.setDaemon(true);
         return var1x;
      });
      this.executor = var16;
      this.executor.setContinueExistingPeriodicTasksAfterShutdownPolicy(false);
      this.executor.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
      this.executor.setRemoveOnCancelPolicy(true);
   }

   public void start(Runnable var1, Consumer<Throwable> var2) {
      ScheduledThreadPoolExecutor var10000 = this.executor;
      Runnable var10001 = () -> {
         if (!this.closed.get()) {
            try {
               var1.run();
            } catch (Throwable var4x) {
               this.close();
               var2.accept(var4x);
            }
         }
      };
      TimeUnit var9 = TimeUnit.MILLISECONDS;
      var10000.scheduleWithFixedDelay(var10001, 0L, 1L, var9);
   }

   @Override
   public void close() {
      if (this.closed.compareAndSet(false, true)) {
         this.executor.execute(this.cleanup);
         this.executor.shutdown();
      }
   }

   public boolean isClosed() {
      return this.closed.get();
   }
}
