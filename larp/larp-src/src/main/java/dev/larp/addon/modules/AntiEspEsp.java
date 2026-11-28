package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.util.FlagTracker;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.Renderer3D;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos.Mutable;

public class AntiEspEsp extends Module {
   private static final Color TRANSPARENT = new Color(0, 0, 0, 0);
   private static final Color WHITE = new Color(255, 255, 255, 255);
   private volatile int[] flaggedChunks;
   private ClientWorld flaggedWorld;
   private ClientWorld scanWorld;
   private volatile int generation;
   private long flagRevision;
   private int tickCounter;
   private ExecutorService scanExecutor;
   private AtomicBoolean scanning;

   public AntiEspEsp() {
      super(LarpAddon.MISC, "anti-esp-esp", "useful for relog (only works on donut)");
      int[] var11 = new int[0];
      this.flaggedChunks = var11;
      this.tickCounter = 0;
      AtomicBoolean var13 = new AtomicBoolean(false);
      this.scanning = var13;
   }

   @EventHandler
   private void onJoin(GameJoinedEvent var1) {
      this.resetFlags();
   }

   @EventHandler
   private void onLeave(GameLeftEvent var1) {
      this.resetFlags();
   }

   public boolean hasFlagWithinThreeChunks(ClientWorld var1, int var2, int var3) {
      if (this.isActive() && var1 != null && var1 == this.mc.world && this.flaggedWorld == var1) {
         int[] var10 = this.flaggedChunks;

         for (int var11 = 0; var11 + 1 < var10.length; var11 += 2) {
            int var38 = var10[var11];
            int var43 = var10[var11 + 1];
            if (withinThreeChunks(var2, var3, var38, var43)) {
               int var37 = var10[var11];
               int var41 = var10[var11 + 1];
               if (var1.isChunkLoaded(var37, var41)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void resetFlags() {
      int var12 = this.generation + 1;
      this.generation = var12;
      int[] var14 = new int[0];
      this.flaggedChunks = var14;
      long var17 = this.flagRevision + 1L;
      this.flagRevision = var17;
      this.flaggedWorld = null;
      this.scanWorld = this.mc.world;
      this.tickCounter = 0;
      AtomicBoolean var24 = new AtomicBoolean(false);
      this.scanning = var24;
   }

   private int[] runScan(ClientWorld var1, int var2, int var3, int var4, int var5) {
      int var21 = var3 >> 4;
      int var23 = var4 >> 4;
      Mutable var24 = new Mutable();
      ArrayList<int[]> var25 = new ArrayList<>();

      for (int var15 = var21 - var5; var15 <= var21 + var5; var15++) {
         for (int var121 = var23 - var5; var121 <= var23 + var5; var121++) {
            if (Thread.currentThread().isInterrupted()) {
               return null;
            }

            boolean var10000 = this.isActive();
            int var109 = this.generation;
            if (!sameScan(var10000, this.mc.world, var1, var109, var2)) {
               return null;
            }

            if (var1.isChunkLoaded(var15, var121)) {
               boolean var122 = false;

               for (int var123 = 0; var123 < 16 && !var122; var123++) {
                  for (int var19 = 0; var19 < 16 && !var122; var19++) {
                     int var10001 = var15 * 16 + var123;
                     int var112 = var121 * 16 + var19;
                     var24.set(var10001, -63, var112);
                     BlockState var65 = var1.getBlockState(var24);
                     if (!var65.isAir() && !var65.isOf(Blocks.DEEPSLATE)) {
                        var122 = true;
                     }
                  }
               }

               if (var122) {
                  int[] var96 = new int[]{var15, var121};
                  var25.add(var96);
               }
            }
         }
      }

      int[] var32 = new int[var25.size() * 2];
      int var16 = 0;

      for (int[] var41 : var25) {
         int var120 = var16 + 1;
         var32[var16] = var41[0];
         var16 = var120 + 1;
         int var100 = var41[1];
         var32[var120] = var100;
      }

      return var32;
   }

   private static boolean sameScan(boolean var0, Object var1, Object var2, int var3, int var4) {
      return var0 && var2 != null && var1 == var2 && var3 == var4;
   }

   private void band(Render3DEvent var1, double var2, double var4, double var6, double var8) {
      if (var2 == var6) {
         Renderer3D var76 = var1.renderer;
         double var77 = var2 - 0.05;
         double var48 = Math.min(var4, var8);
         double var56 = var2 + 0.05;
         double var70 = Math.max(var4, var8);
         var76.box(var77, 64.0, var48, var56, 64.001, var70, WHITE, TRANSPARENT, ShapeMode.Sides, 0);
      } else {
         Renderer3D var10000 = var1.renderer;
         double var10001 = Math.min(var2, var6);
         double var52 = var4 - 0.05;
         double var62 = Math.max(var2, var6);
         double var74 = var4 + 0.05;
         var10000.box(var10001, 64.0, var52, var62, 64.001, var74, WHITE, TRANSPARENT, ShapeMode.Sides, 0);
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.scanWorld != this.mc.world) {
         this.resetFlags();
      }

      if (this.mc.world != null && this.mc.player != null) {
         int var57 = this.tickCounter + 1;
         this.tickCounter = var57;
         if (var57 >= 10) {
            this.tickCounter = 0;
            AtomicBoolean var9 = this.scanning;
            if (var9.compareAndSet(false, true)) {
               ClientWorld var10 = this.mc.world;
               int var33 = this.generation;
               int var38 = this.mc.player.getBlockPos().getX();
               int var43 = this.mc.player.getBlockPos().getZ();
               int var50 = this.mc.options.getViewDistance().getValue();
               this.scanExecutor.submit(() -> {
                  label28: {
                     label27: {
                        try {
                           try {
                              int[] var15 = this.runScan(var10, var33, var38, var43, var50);
                              if (var15 != null) {
                                 this.mc.execute(() -> {
                                    boolean var10000 = this.isActive();
                                    int var25 = this.generation;
                                    if (sameScan(var10000, this.mc.world, var10, var25, var33)) {
                                       long var26 = System.nanoTime();
                                       FlagTracker.SHARED.publish(var10, var15, var26);
                                       this.flaggedChunks = var15;
                                       this.flaggedWorld = var10;
                                       long var22 = this.flagRevision + 1L;
                                       this.flagRevision = var22;
                                    }
                                 });
                                 break label27;
                              }
                           } catch (Throwable var8x) {
                              var8x.printStackTrace();
                              break label28;
                           }
                        } catch (Throwable var9x) {
                           var9.set(false);
                           throw var9x;
                        }

                        var9.set(false);
                        return;
                     }

                     var9.set(false);
                     return;
                  }

                  var9.set(false);
               });
            }
         }
      }
   }

   @Override
   public void onActivate() {
      this.resetFlags();
      ExecutorService var4 = Executors.newSingleThreadExecutor(var0 -> {
         Thread var1x = new Thread(var0, "AntiEspEsp-Scan");
         var1x.setDaemon(true);
         return var1x;
      });
      this.scanExecutor = var4;
   }

   @Override
   public void onDeactivate() {
      this.resetFlags();
      if (this.scanExecutor != null) {
         this.scanExecutor.shutdownNow();
      }

      this.scanExecutor = null;
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      int[] var13 = this.flaggedChunks;
      if (var13.length != 0 && this.mc.world != null && this.flaggedWorld == this.mc.world) {
         for (int var14 = 0; var14 < var13.length; var14 += 2) {
            if (this.mc.world.isChunkLoaded(var13[var14], var13[var14 + 1])) {
               double var15 = var13[var14] * 16.0;
               double var17 = var13[var14 + 1] * 16.0;
               double var92 = var15 + 16.0;
               this.band(var1, var15, var17, var92, var17);
               double var84 = var17 + 16.0;
               double var98 = var15 + 16.0;
               double var112 = var17 + 16.0;
               this.band(var1, var15, var84, var98, var112);
               double var116 = var17 + 16.0;
               this.band(var1, var15, var17, var15, var116);
               double var77 = var15 + 16.0;
               double var104 = var15 + 16.0;
               double var122 = var17 + 16.0;
               this.band(var1, var77, var17, var104, var122);
            }
         }
      }
   }

   public long flagRevision() {
      return this.flagRevision;
   }

   private static boolean withinThreeChunks(int var0, int var1, int var2, int var3) {
      return Math.abs((long)var0 - var2) <= 3L && Math.abs((long)var1 - var3) <= 3L;
   }
}
