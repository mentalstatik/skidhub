package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.toast.ChunkFoundToastV3;
import dev.larp.addon.util.ChunkUtil;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;

public class LarpChunkFinderV3 extends ChunkFinderBase {
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> tracers;
   private final Setting<Boolean> toast;
   private final Setting<Boolean> stopMoving;
   private volatile ItemStack ᓚᘏᗢ️︌️;
   private long h;
   private final Object stateLock;
   private long generation;
   private final AtomicBoolean scanning;
   private ExecutorService worker;
   private long lastFrame;

   public LarpChunkFinderV3() {
      super(LarpAddon.BASEFINDING, "larp-chunk-finder-v3", "basically a refined and improved chunkfinder v2");
      SettingGroup var16 = this.settings.getDefaultGroup();
      this.sgGeneral = var16;
      Setting var19 = this.sgGeneral.add(new Builder().name("tracers").description("tracers").defaultValue(false).build());
      this.tracers = var19;
      Setting var22 = this.sgGeneral.add(new Builder().name("toast").description("toast").defaultValue(false).build());
      this.toast = var22;
      Setting var25 = this.sgGeneral
         .add(new Builder().name("stop moving!").description("puts a limit on relocations so it deoesnt follow you").defaultValue(false).build());
      this.stopMoving = var25;
      this.h = 0L;
      Object var28 = new Object();
      this.stateLock = var28;
      AtomicBoolean var29 = new AtomicBoolean();
      this.scanning = var29;
   }

   @Override
   public void onActivate() {
      Object var8 = this.stateLock;
      synchronized (var8) {
         if (this.h == 0L) {
            long var29 = ᓚᘏᗢ︋︍︎();
            this.h = var29;
            if (this.h != 0L) {
               long var33 = this.generation + 1L;
               this.generation = var33;
               this.scanning.set(false);
               this.lastFrame = 0L;
               ExecutorService var39 = Executors.newSingleThreadExecutor(var0 -> {
                  Thread var1x = new Thread(var0, "worker");
                  var1x.setDaemon(true);
                  return var1x;
               });
               this.worker = var39;
            }
         }
      }
   }

   @Override
   public void onDeactivate() {
      Object var9 = this.stateLock;
      ExecutorService var6;
      synchronized (var9) {
         long var33 = this.generation + 1L;
         this.generation = var33;
         var6 = this.worker;
         this.worker = null;
         if (this.h != 0L) {
            ᓚᘏᗢ︀︆︌(this.h);
            this.h = 0L;
         }

         this.scanning.set(false);
      }

      if (var6 != null) {
         var6.shutdownNow();
      }
   }

   @Override
   public String getInfoString() {
      return null;
   }

   private static native void ᓚᘏᗢ︋︃︊(long var0, int var2, int var3, int[] var4, int var5, int var6, int[] var7);

   public ItemStack ᓚᘏᗢ️︌️() {
      ItemStack var4 = this.ᓚᘏᗢ️︌️;
      if (var4 == null) {
         var4 = new ItemStack(Items.PLAYER_HEAD);
         ProfileComponent var16 = ProfileComponent.ofDynamic("sub5larp");
         var4.set(DataComponentTypes.PROFILE, var16);
         this.ᓚᘏᗢ️︌️ = var4;
      }

      return var4;
   }

   @EventHandler
   private void ᓚᘏᗢ️️︃(GameJoinedEvent var1) {
      Object var9 = this.stateLock;
      synchronized (var9) {
         long var26 = this.generation + 1L;
         this.generation = var26;
         this.scanning.set(false);
         if (this.h != 0L) {
            ᓚᘏᗢ︈︉︅(this.h);
         }
      }
   }

   private static native int[] ᓚᘏᗢ︁︅︅(long var0, double var2, double var4, int var6);

   @EventHandler
   private void ᓚᘏᗢ︁︊︈(Render3DEvent var1) {
      if (this.mc.world != null && this.mc.player != null) {
         Object var47 = this.stateLock;
         int var58;
         double[] var78;
         synchronized (var47) {
            if (this.h == 0L) {
               return;
            }

            byte var176;
            if (this.stopMoving.get()) {
               var176 = 4;
            } else {
               var176 = 5;
            }

            long var178 = this.h;
            dispatch(1, var176, var178);
            long var181 = this.h;
            var58 = (int)dispatch(1, 3, var181);
            long var23 = System.nanoTime();
            long var26 = this.lastFrame;
            this.lastFrame = var23;
            ChunkPos var68 = this.mc.player.getChunkPos();
            boolean var137;
            if (this.tracers.get() && RenderUtils.center != null) {
               var137 = true;
            } else {
               var137 = false;
            }

            long var76 = this.h;
            double var203;
            if (var26 == 0L) {
               var203 = 0.0;
            } else {
               var203 = (var23 - var26) / 1.0E9;
            }

            int var218 = var68.x;
            int var227 = var68.z;
            int var245 = this.mc.options.getViewDistance().getValue();
            byte var248;
            if (var137) {
               var248 = 1;
            } else {
               var248 = 0;
            }

            double var257;
            if (var137) {
               var257 = RenderUtils.center.x;
            } else {
               var257 = 0.0;
            }

            double var266;
            if (var137) {
               var266 = RenderUtils.center.y;
            } else {
               var266 = 0.0;
            }

            double var275;
            if (var137) {
               var275 = RenderUtils.center.z;
            } else {
               var275 = 0.0;
            }

            var78 = ᓚᘏᗢ︇︅︊(var76, var203, var218, var227, var245, var248, var257, var266, var275);
         }

         if (var58 > 0 && this.toast.get() && this.mc.getToastManager() != null) {
            for (int var283 = 0; var283 < Math.min(var58, 5); var283++) {
               this.mc.execute(() -> this.mc.getToastManager().add(new ChunkFoundToastV3(this)));
            }
         }

         if (var78 == null) {
            return;
         }

         for (int var284 = 0; var284 + 7 < var78.length; var284 += 8) {
            int var10000 = (int)var78[var284];
            int var104 = (int)var78[var284 + 7];
            int var190 = var104 >>> 16 & 0xFF;
            int var208 = var104 >>> 8 & 0xFF;
            int var222 = var104 & 0xFF;
            int var231 = var104 >>> 24 & 0xFF;
            Color var105 = new Color(var190, var208, var222, var231);
            double var28 = var78[var284 + 1];
            double var287 = var78[var284 + 2];
            double var33 = var78[var284 + 3];
            double var35 = var78[var284 + 4];
            double var37 = var78[var284 + 5];
            double var39 = var78[var284 + 6];
            switch (var10000) {
               case 0:
                  var1.renderer.boxSides(var28, var287, var33, var35, var37, var39, var105, 120);
                  break;
               case 1:
                  var1.renderer.boxSides(var28, var287, var33, var35, var37, var39, var105, 6);
                  break;
               case 2:
                  var1.renderer.boxLines(var28, var287, var33, var35, var37, var39, var105, 0);
                  break;
               default:
                  var1.renderer.line(var28, var287, var33, var35, var37, var39, var105);
            }
         }
      }
   }

   @EventHandler
   private void ᓚᘏᗢ︀︎︇(Post var1) {
      if (this.mc.world != null && this.mc.player != null) {
         ClientWorld var10 = this.mc.world;
         Object var28 = this.stateLock;
         long var11;
         ExecutorService var13;
         int[] var41;
         synchronized (var28) {
            if (this.h == 0L || this.worker == null || this.worker.isShutdown()) {
               return;
            }

            var41 = ᓚᘏᗢ︁︅︅(this.h, this.mc.player.getX(), this.mc.player.getZ(), this.mc.options.getViewDistance().getValue());
            if (var41 == null || var41.length == 0) {
               return;
            }

            if (!this.scanning.compareAndSet(false, true)) {
               return;
            }

            var11 = this.generation;
            var13 = this.worker;
         }

         ArrayList<WorldChunk> var54 = new ArrayList<>();

         for (int var16 = 0; var16 + 1 < var41.length; var16 += 2) {
            WorldChunk var75 = var10.getChunkManager().getWorldChunk(var41[var16], var41[var16 + 1], false);
            if (var75 != null && !var75.isEmpty()) {
               var54.add(var75);
            }
         }

         try {
            var13.submit(() -> {
               try {
                  for (WorldChunk var23x : var54) {
                     if (Thread.currentThread().isInterrupted()) {
                        break;
                     }

                     Object var66 = this.stateLock;
                     synchronized (var66) {
                        if (this.h == 0L || this.generation != var11 || this.mc.world != var10) {
                           break;
                        }
                     }

                     this.ᓚᘏᗢ︆︁︉(var23x, var11, var10);
                  }
               } catch (Throwable var231) {
               } finally {
                  synchronized (this.stateLock) {
                     if (this.generation == var11) {
                        this.scanning.set(false);
                     }
                  }
               }
            });
         } catch (Throwable var14) {
            Object var62 = this.stateLock;
            synchronized (var62) {
               if (this.generation == var11) {
                  this.scanning.set(false);
               }
            }
         }
      }
   }

   private static native double[] ᓚᘏᗢ︇︅︊(long var0, double var2, int var4, int var5, int var6, int var7, double var8, double var10, double var12);

   private static void ᓚᘏᗢ︈︉︅(long var0) {
      dispatch(1, 2, var0);
   }

   private static long ᓚᘏᗢ︋︍︎() {
      return dispatch(1, 0, 0L);
   }

   private static void ᓚᘏᗢ︀︆︌(long var0) {
      dispatch(1, 1, var0);
   }

   private void ᓚᘏᗢ︆︁︉(WorldChunk var1, long var2, ClientWorld var4) {
      int var22 = var1.getPos().x;
      int var25 = var1.getPos().z;
      int[] var27 = ChunkUtil.e(var1);
      int var30 = var1.getSectionArray().length;
      int var32 = var1.getBottomSectionCoord();
      int[] var34 = ChunkUtil.q(var1);
      Object var36 = this.stateLock;
      synchronized (var36) {
         if (this.h != 0L && this.generation == var2 && this.mc.world == var4) {
            ᓚᘏᗢ︋︃︊(this.h, var22, var25, var27, var30, var32, var34);
         }
      }
   }
}
