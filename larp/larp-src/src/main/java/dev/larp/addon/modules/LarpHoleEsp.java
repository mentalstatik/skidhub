package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.scan.Hole;
import dev.larp.addon.scan.PassabilityCache;
import dev.larp.addon.util.SpreadAxis;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class LarpHoleEsp extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> _1x1Holes;
   private final Setting<Boolean> _3x1Holes;
   private final Setting<Integer> alpha;
   private final Set<Hole> found1x1;
   private final Set<Hole> found3x1;
   private final Set<ChunkPos> scanned;
   private final Color side1x1;
   private final Color side3x1;
   private ExecutorService scanner;

   public static MinecraftClient access$100(LarpHoleEsp var0) {
      return var0.mc;
   }

   public LarpHoleEsp() {
      super(LarpAddon.MISC, "larp-hole-esp", "finds tunnels");
      SettingGroup var18 = this.settings.getDefaultGroup();
      this.sgGeneral = var18;
      Setting var21 = this.sgGeneral.add(new Builder().name("1x1-holes").description("1x1").defaultValue(true).build());
      this._1x1Holes = var21;
      Setting var24 = this.sgGeneral.add(new Builder().name("3x1-holes").description("3x1").defaultValue(true).build());
      this._3x1Holes = var24;
      Setting var27 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.IntSetting.Builder()
               .name("alpha")
               .description("opacity/transparency")
               .defaultValue(120)
               .min(1)
               .max(255)
               .sliderRange(1, 255)
               .build()
         );
      this.alpha = var27;
      KeySetView var28 = ConcurrentHashMap.newKeySet();
      this.found1x1 = var28;
      KeySetView var29 = ConcurrentHashMap.newKeySet();
      this.found3x1 = var29;
      KeySetView var30 = ConcurrentHashMap.newKeySet();
      this.scanned = var30;
      Color var31 = new Color();
      this.side1x1 = var31;
      Color var32 = new Color();
      this.side3x1 = var32;
   }

   private void run(PassabilityCache var1, int var2, int var3, int var4, int var5, SpreadAxis var6) {
      int var13 = 0;
      int var14 = 0;
      boolean var15 = false;

      for (int var16 = var4; var16 <= var5; var16++) {
         if (this.matches(var1, var2, var16, var3, var6)) {
            if (!var15) {
               var14 = var16;
               var15 = true;
            }

            var13++;
         } else {
            if (var15 && var13 >= 4) {
               int var46 = var14 + var13;
               this.bank(var2, var3, var14, var46, var6);
            }

            var13 = 0;
            var15 = false;
         }
      }

      if (var15 && var13 >= 4) {
         int var43 = var14 + var13;
         this.bank(var2, var3, var14, var43, var6);
      }
   }

   private void clear() {
      this.found1x1.clear();
      this.found3x1.clear();
      this.scanned.clear();
   }

   private boolean matches(PassabilityCache var1, int var2, int var3, int var4, SpreadAxis var5) {
      switch (var5) {
         case One:
            if (this.open(var1, var2, var3, var4)) {
               int var96 = var2 - 1;
               if (!this.open(var1, var96, var3, var4)) {
                  int var98 = var2 + 1;
                  if (!this.open(var1, var98, var3, var4)) {
                     int var184 = var4 - 1;
                     if (!this.open(var1, var2, var3, var184)) {
                        int var186 = var4 + 1;
                        if (!this.open(var1, var2, var3, var186)) {
                           return true;
                        }
                     }
                  }
               }
            }

            return false;
         case AlongX:
            if (this.open(var1, var2, var3, var4)) {
               int var104 = var2 + 1;
               if (this.open(var1, var104, var3, var4)) {
                  int var106 = var2 + 2;
                  if (this.open(var1, var106, var3, var4)) {
                     int var108 = var2 - 1;
                     if (!this.open(var1, var108, var3, var4)) {
                        int var110 = var2 + 3;
                        if (!this.open(var1, var110, var3, var4)) {
                           int var193 = var4 - 1;
                           if (!this.open(var1, var2, var3, var193)) {
                              int var195 = var4 + 1;
                              if (!this.open(var1, var2, var3, var195)) {
                                 int var114 = var2 + 1;
                                 int var197 = var4 - 1;
                                 if (!this.open(var1, var114, var3, var197)) {
                                    int var116 = var2 + 1;
                                    int var199 = var4 + 1;
                                    if (!this.open(var1, var116, var3, var199)) {
                                       int var118 = var2 + 2;
                                       int var201 = var4 - 1;
                                       if (!this.open(var1, var118, var3, var201)) {
                                          int var120 = var2 + 2;
                                          int var203 = var4 + 1;
                                          if (!this.open(var1, var120, var3, var203)) {
                                             return true;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            return false;
         case AlongZ:
            if (this.open(var1, var2, var3, var4)) {
               int var206 = var4 + 1;
               if (this.open(var1, var2, var3, var206)) {
                  int var208 = var4 + 2;
                  if (this.open(var1, var2, var3, var208)) {
                     int var210 = var4 - 1;
                     if (!this.open(var1, var2, var3, var210)) {
                        int var212 = var4 + 3;
                        if (!this.open(var1, var2, var3, var212)) {
                           int var127 = var2 - 1;
                           if (!this.open(var1, var127, var3, var4)) {
                              int var129 = var2 + 1;
                              if (!this.open(var1, var129, var3, var4)) {
                                 int var131 = var2 - 1;
                                 int var216 = var4 + 1;
                                 if (!this.open(var1, var131, var3, var216)) {
                                    int var133 = var2 + 1;
                                    int var218 = var4 + 1;
                                    if (!this.open(var1, var133, var3, var218)) {
                                       int var135 = var2 - 1;
                                       int var220 = var4 + 2;
                                       if (!this.open(var1, var135, var3, var220)) {
                                          int var137 = var2 + 1;
                                          int var222 = var4 + 2;
                                          if (!this.open(var1, var137, var3, var222)) {
                                             return true;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            return false;
         default:
            throw new MatchException(null, null);
      }
   }

   private boolean open(PassabilityCache var1, int var2, int var3, int var4) {
      BlockState var11 = var1.state(var2, var3, var4);
      return var1.passable(var11);
   }

   private void submit(Chunk var1) {
      if (this.scanner != null && !this.scanner.isShutdown() && var1 != null) {
         ChunkPos var21 = var1.getPos();
         if (this.scanned.add(var21)) {
            int var28 = this.mc.world.getBottomY();
            int var32 = this.mc.world.getTopYInclusive();
            boolean var37 = this._1x1Holes.get();
            boolean var42 = this._3x1Holes.get();

            try {
               this.scanner.submit(() -> {
                  try {
                     PassabilityCache var6x = new PassabilityCache(this);

                     for (int var13 = var21.getStartX(); var13 < var21.getStartX() + 16; var13++) {
                        for (int var14 = var21.getStartZ(); var14 < var21.getStartZ() + 16; var14++) {
                           if (var37) {
                              this.run(var6x, var13, var14, var28, var32, SpreadAxis.One);
                           }

                           if (var42) {
                              this.run(var6x, var13, var14, var28, var32, SpreadAxis.AlongX);
                              this.run(var6x, var13, var14, var28, var32, SpreadAxis.AlongZ);
                           }
                        }
                     }
                  } catch (Throwable var9) {
                  }
               });
            } catch (Throwable var8) {
            }
         }
      }
   }

   public static MinecraftClient access$200(LarpHoleEsp var0) {
      return var0.mc;
   }

   public static MinecraftClient access$300(LarpHoleEsp var0) {
      return var0.mc;
   }

   public static MinecraftClient access$400(LarpHoleEsp var0) {
      return var0.mc;
   }

   public static MinecraftClient access$000(LarpHoleEsp var0) {
      return var0.mc;
   }

   @EventHandler
   private void onChunkData(ChunkDataEvent var1) {
      if (this.mc.world != null && var1.chunk() != null) {
         WorldChunk var9 = var1.chunk();
         this.submit(var9);
      }
   }

   private void bank(int var1, int var2, int var3, int var4, SpreadAxis var5) {
      switch (var5) {
         case One:
            this.found1x1.add(new Hole(var1, var2, var3, var4, 1, 1));
            return;
         case AlongX:
            this.found3x1.add(new Hole(var1, var2, var3, var4, 3, 1));
            return;
         case AlongZ:
            this.found3x1.add(new Hole(var1, var2, var3, var4, 1, 3));
      }
   }

   @Override
   public void onActivate() {
      this.clear();
      int var56 = Runtime.getRuntime().availableProcessors() / 2;
      ExecutorService var41 = Executors.newFixedThreadPool(Math.max(2, var56), var0 -> {
         Thread var1x = new Thread(var0, "larp-hole-esp-scan");
         var1x.setDaemon(true);
         return var1x;
      });
      this.scanner = var41;
      if (this.mc.world != null && this.mc.player != null) {
         int var22 = this.mc.options.getViewDistance().getValue();
         ChunkPos var26 = this.mc.player.getChunkPos();

         for (int var7 = var26.x - var22; var7 <= var26.x + var22; var7++) {
            for (int var8 = var26.z - var22; var8 <= var26.z + var22; var8++) {
               if (this.mc.world.isChunkLoaded(var7, var8)) {
                  WorldChunk var54 = this.mc.world.getChunk(var7, var8);
                  this.submit(var54);
               }
            }
         }
      }
   }

   private void draw(Render3DEvent var1, Hole var2, Color var3, int var4, int var5, int var6) {
      if (Math.abs((var2.x() >> 4) - var5) <= var4 && Math.abs((var2.z() >> 4) - var6) <= var4) {
         var1.renderer.box(var2.x(), var2.startY(), var2.z(), var2.x() + var2.width(), var2.endY(), var2.z() + var2.length(), var3, var3, ShapeMode.Sides, 0);
      }
   }

   @EventHandler
   private void onGameJoined(GameJoinedEvent var1) {
      this.clear();
   }

   @Override
   public void onDeactivate() {
      if (this.scanner != null) {
         this.scanner.shutdownNow();
      }

      this.scanner = null;
      this.clear();
   }

   @Override
   public String getInfoString() {
      return null;
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      if (this.mc.world != null && this.mc.player != null) {
         int var24 = this.alpha.get();
         this.side1x1.set(120, 200, 255, var24);
         this.side3x1.set(40, 110, 220, var24);
         int var37 = this.mc.options.getViewDistance().getValue();
         int var42 = this.mc.player.getBlockX() >> 4;
         int var47 = this.mc.player.getBlockZ() >> 4;
         if (this._1x1Holes.get()) {
            for (Hole var60 : this.found1x1) {
               Color var86 = this.side1x1;
               this.draw(var1, var60, var86, var37, var42, var47);
            }
         }

         if (this._3x1Holes.get()) {
            for (Hole var74 : this.found3x1) {
               Color var88 = this.side3x1;
               this.draw(var1, var74, var88, var37, var42, var47);
            }
         }
      }
   }
}
