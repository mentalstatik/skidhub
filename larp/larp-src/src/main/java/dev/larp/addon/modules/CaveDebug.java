package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.noise.DensityFunction;
import dev.larp.addon.noise.DensityParser;
import dev.larp.addon.noise.NoiseRegistry;
import dev.larp.addon.scan.PackedChunk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CaveDebug extends Module {
   private static final Logger LOG = LoggerFactory.getLogger(CaveDebug.class);
   private static final Color SIDE = new Color(255, 255, 255, 20);
   private static final Color LINE = new Color(255, 255, 255, 255);
   private final SettingGroup sgGeneral;
   private final Setting<Integer> minSize;
   private final Setting<Integer> scanRadius;
   private final Setting<Integer> renderDistance;
   private final Map<Long, long[]> airCache;
   private volatile List<PackedChunk> pieces;
   private volatile ChunkPos centre;
   private volatile boolean overworld;
   private Thread worker;

   public CaveDebug() {
      super(LarpAddon.MISC, "cave-debug", "useless module and it drops your fps too");
      SettingGroup var15 = this.settings.getDefaultGroup();
      this.sgGeneral = var15;
      Setting var18 = this.sgGeneral
         .add(new Builder().name("min-size").description("placeholder").defaultValue(5000).min(50).max(200000).sliderRange(50, 50000).build());
      this.minSize = var18;
      Setting var21 = this.sgGeneral
         .add(new Builder().name("scan-radius").description("placeholder").defaultValue(6).min(1).max(32).sliderRange(1, 32).build());
      this.scanRadius = var21;
      Setting var24 = this.sgGeneral
         .add(new Builder().name("render-distance").description("placeholder").defaultValue(64).min(16).max(768).sliderRange(16, 768).build());
      this.renderDistance = var24;
      ConcurrentHashMap var25 = new ConcurrentHashMap();
      this.airCache = var25;
      List var26 = List.of();
      this.pieces = var26;
   }

   private void run() {
      DensityFunction var17;
      try {
         NoiseRegistry var2 = new NoiseRegistry(6608149111735331168L);
         var17 = new DensityParser(var2, true).finalDensity();
      } catch (Throwable var16) {
         LOG.error("cave debug could not build the noise router", var16);
         return;
      }

      ChunkPos var141 = null;
      int var8 = -1;
      int var9 = -1;

      while (!Thread.currentThread().isInterrupted()) {
         ChunkPos var10 = this.centre;
         int var31 = this.scanRadius.get();
         int var36 = this.minSize.get();
         if (var10 != null && this.overworld) {
            ArrayList<ChunkPos> var40 = new ArrayList<>();

            for (int var14 = -var31; var14 <= var31; var14++) {
               for (int var15 = -var31; var15 <= var31; var15++) {
                  int var124 = var10.x + var14;
                  int var133 = var10.z + var15;
                  ChunkPos var47 = new ChunkPos(var124, var133);
                  if (!this.airCache.containsKey(var47.toLong())) {
                     var40.add(var47);
                  }
               }
            }

            var40.sort((var1x, var2x) -> Integer.compare(dist2(var1x, var10), dist2(var2x, var10)));
            if (var40.isEmpty()) {
               if (var10.equals(var141) && var31 == var8 && var36 == var9) {
                  sleep(200);
               } else {
                  this.rebuild(var10, var31, var36);
                  var141 = var10;
                  var8 = var31;
                  var9 = var36;
               }
            } else {
               if (this.airCache.size() > 20000) {
                  this.airCache.clear();
               }

               int var142 = 0;

               for (ChunkPos var77 : var40) {
                  if (Thread.currentThread().isInterrupted()) {
                     return;
                  }

                  if (!var10.equals(this.centre) || var31 != this.scanRadius.get()) {
                     break;
                  }

                  Map<Long, long[]> var10000 = this.airCache;
                  Long var10001 = var77.toLong();
                  int var139 = var77.x;
                  int var140 = var77.z;
                  var10000.put(var10001, this.scanChunk(var17, var139, var140));
                  if (++var142 % 96 == 0) {
                     this.rebuild(var10, var31, var36);
                     var141 = null;
                  }
               }
            }
         } else {
            sleep(200);
         }
      }
   }

   private static boolean get(long[] var0, int var1) {
      int var13 = var1 >> 6;
      long var10000 = var0[var13];
      int var20 = var1 & 63;
      return (var10000 & 1L << var20) != 0L;
   }

   private static void set(long[] var0, int var1) {
      int var9 = var1 >> 6;
      long var10000 = var0[var9];
      int var16 = var1 & 63;
      long var12 = var10000 | 1L << var16;
      var0[var9] = var12;
   }

   private static void sleep(int var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var2) {
         Thread.currentThread().interrupt();
      }
   }

   private void publish(ChunkPos var1, int var2, int var3, int var4, long[] var5) {
      int var22 = 2 * var2 + 1;
      int[] var25 = new int[var22 * var22];
      int[][] var28 = new int[var22 * var22][];

      for (int var15 = 0; var15 < 2; var15++) {
         for (int var255 = 0; var255 < 64; var255++) {
            for (int var257 = 0; var257 < var3; var257++) {
               for (int var258 = 0; var258 < var4; var258++) {
                  int var121 = (var255 * var3 + var257) * var4 + var258;
                  if (get(var5, var121)) {
                     int var19 = 0;
                     if (var255 + 1 < 64) {
                        int var129 = ((var255 + 1) * var3 + var257) * var4 + var258;
                        if (get(var5, var129)) {
                           var19 = 2;
                        }
                     }

                     if (var255 > 0) {
                        int var136 = ((var255 - 1) * var3 + var257) * var4 + var258;
                        if (get(var5, var136)) {
                           var19 |= 4;
                        }
                     }

                     if (var258 > 0) {
                        int var143 = (var255 * var3 + var257) * var4 + var258 - 1;
                        if (get(var5, var143)) {
                           var19 |= 8;
                        }
                     }

                     if (var258 + 1 < var4) {
                        int var152 = (var255 * var3 + var257) * var4 + var258 + 1;
                        if (get(var5, var152)) {
                           var19 |= 16;
                        }
                     }

                     if (var257 > 0) {
                        int var159 = (var255 * var3 + var257 - 1) * var4 + var258;
                        if (get(var5, var159)) {
                           var19 |= 32;
                        }
                     }

                     if (var257 + 1 < var3) {
                        int var168 = (var255 * var3 + var257 + 1) * var4 + var258;
                        if (get(var5, var168)) {
                           var19 |= 64;
                        }
                     }

                     if (var19 != 126) {
                        int var94 = (var257 >> 4) * var22 + (var258 >> 4);
                        if (var15 == 0) {
                           int var218 = var25[var94] + 1;
                           var25[var94] = var218;
                        } else {
                           int[] var10000 = var28[var94];
                           int var233 = var25[var94] - 1;
                           var25[var94] = var233;
                           int var224 = var257 & 15 | (var258 & 15) << 4 | var255 << 8 | var19 << 14;
                           var10000[var233] = var224;
                        }
                     }
                  }
               }
            }
         }

         if (var15 == 0) {
            for (int var256 = 0; var256 < var25.length; var256++) {
               if (var25[var256] > 0) {
                  var28[var256] = new int[var25[var256]];
               }
            }
         }
      }

      ArrayList var31 = new ArrayList();

      for (int var16 = 0; var16 < var22; var16++) {
         for (int var17 = 0; var17 < var22; var17++) {
            int[] var37 = var28[var16 * var22 + var17];
            if (var37 != null) {
               long var228 = ChunkPos.toLong(var1.x - var2 + var16, var1.z - var2 + var17);
               var31.add(new PackedChunk(var228, var37));
            }
         }
      }

      this.pieces = var31;
   }

   private long[] scanChunk(DensityFunction var1, int var2, int var3) {
      long[] var24 = new long[256];
      int var26 = var2 << 4;
      int var28 = var3 << 4;

      for (int var14 = -64; var14 < 0; var14 += 8) {
         for (int var15 = 0; var15 < 16; var15 += 4) {
            for (int var16 = 0; var16 < 16; var16 += 4) {
               for (int var17 = 0; var17 < 8; var17++) {
                  for (int var18 = 0; var18 < 4; var18++) {
                     for (int var19 = 0; var19 < 4; var19++) {
                        int var43 = var15 + var18;
                        int var45 = var16 + var19;
                        int var47 = var14 + var17;
                        int var68 = var26 + var43;
                        int var85 = var28 + var45;
                        if (!(var1.compute(var68, var47, var85) >= 0.0)) {
                           int var56 = var47 - -64 << 8 | var43 << 4 | var45;
                           int var75 = var56 >> 6;
                           long var10000 = var24[var75];
                           int var90 = var56 & 63;
                           long var83 = var10000 | 1L << var90;
                           var24[var75] = var83;
                        }
                     }
                  }
               }
            }
         }
      }

      return var24;
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.mc.player != null && this.mc.world != null) {
         boolean var19;
         if (this.mc.world.getRegistryKey() == World.OVERWORLD) {
            var19 = true;
         } else {
            var19 = false;
         }

         this.overworld = var19;
         ChunkPos var18 = this.mc.player.getChunkPos();
         this.centre = var18;
      }
   }

   @Override
   public void onActivate() {
      List var2 = List.of();
      this.pieces = var2;
      this.centre = null;
      Thread var15 = new Thread(this::run, "CaveDebug-Scan");
      this.worker = var15;
      this.worker.setDaemon(true);
      this.worker.setPriority(3);
      this.worker.start();
   }

   @Override
   public void onDeactivate() {
      if (this.worker != null) {
         this.worker.interrupt();
      }

      this.worker = null;
      List var8 = List.of();
      this.pieces = var8;
   }

   private static int dist2(ChunkPos var0, ChunkPos var1) {
      int var8 = var0.x - var1.x;
      int var11 = var0.z - var1.z;
      return var8 * var8 + var11 * var11;
   }

   private void rebuild(ChunkPos var1, int var2, int var3) {
      int var37 = 2 * var2 + 1;
      int var39 = var37 * 16;
      int var41 = var37 * 16;
      long var16 = var39 * 64L * var41;
      if (var16 <= 2147483647L) {
         long[] var59 = new long[(int)(var16 + 63L >> 6)];

         for (int var19 = 0; var19 < var37; var19++) {
            for (int var280 = 0; var280 < var37; var280++) {
               int var262 = var1.x - var2 + var19;
               int var268 = var1.z - var2 + var280;
               long[] var138 = this.airCache.get(new ChunkPos(var262, var268).toLong());
               if (var138 != null) {
                  for (int var282 = 0; var282 < 64; var282++) {
                     for (int var283 = 0; var283 < 16; var283++) {
                        for (int var285 = 0; var285 < 16; var285++) {
                           int var149 = var282 << 8 | var283 << 4 | var285;
                           long var10000 = var138[var149 >> 6];
                           int var270 = var149 & 63;
                           if ((var10000 & 1L << var270) != 0L) {
                              int var162 = (var282 * var39 + var19 * 16 + var283) * var41 + var280 * 16 + var285;
                              int var226 = var162 >> 6;
                              var10000 = var59[var226];
                              int var278 = var162 & 63;
                              long var257 = var10000 | 1L << var278;
                              var59[var226] = var257;
                           }
                        }
                     }
                  }
               }
            }
         }

         long[] var64 = new long[var59.length];
         long[] var67 = new long[var59.length];
         int[] var21 = new int[65536];
         int[] var22 = new int[65536];

         for (int var23 = 0; var23 < var16; var23++) {
            if (Thread.currentThread().isInterrupted()) {
               return;
            }

            if (get(var59, var23) && !get(var64, var23)) {
               int var25 = 0;
               int var284 = 1;
               var21[0] = var23;
               set(var64, var23);

               while (var284 > 0) {
                  int var93 = var21[--var284];
                  if (var25 == var22.length) {
                     var22 = Arrays.copyOf(var22, var25 * 2);
                  }

                  var22[var25++] = var93;
                  int var99 = var93 % var41;
                  int var101 = var93 / var41;
                  int var103 = var101 % var39;
                  int var105 = var101 / var39;

                  for (int var31 = 0; var31 < 6; var31++) {
                     int var32 = var103;
                     int var33 = var105;
                     int var34 = var99;
                     switch (var31) {
                        case 0:
                           var32 = var103 + -1;
                           break;
                        case 1:
                           var32 = var103 + 1;
                           break;
                        case 2:
                           var33 = var105 + -1;
                           break;
                        case 3:
                           var33 = var105 + 1;
                           break;
                        case 4:
                           var34 = var99 + -1;
                           break;
                        default:
                           var34 = var99 + 1;
                     }

                     if (var32 >= 0 && var32 < var39 && var33 >= 0 && var33 < 64 && var34 >= 0 && var34 < var41) {
                        int var122 = (var33 * var39 + var32) * var41 + var34;
                        if (get(var59, var122) && !get(var64, var122)) {
                           set(var64, var122);
                           if (var284 == var21.length) {
                              var21 = Arrays.copyOf(var21, var284 * 2);
                           }

                           int var287 = var284++;
                           var21[var287] = var122;
                        }
                     }
                  }
               }

               if (var25 >= var3) {
                  for (int var26 = 0; var26 < var25; var26++) {
                     set(var67, var22[var26]);
                  }
               }
            }
         }

         this.publish(var1, var2, var39, var41, var67);
      }
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      List<PackedChunk> var21 = this.pieces;
      if (!var21.isEmpty() && this.mc.player != null && this.overworld) {
         double var22 = this.mc.player.getX();
         double var24 = this.mc.player.getY();
         double var26 = this.mc.player.getZ();
         double var28 = this.renderDistance.get().intValue();
         double var30 = var28 * var28;
         int var32 = 0;

         for (PackedChunk var95 : var21) {
            int var100 = ChunkPos.getPackedX(var95.chunk()) << 4;
            int var105 = ChunkPos.getPackedZ(var95.chunk()) << 4;
            double var37 = Math.max(Math.abs(var22 - (var100 + 8)) - 8.0, 0.0);
            double var39 = Math.max(Math.abs(var26 - (var105 + 8)) - 8.0, 0.0);
            if (!(var37 * var37 + var39 * var39 > var30)) {
               for (int var140 : var95.packed()) {
                  int var142 = var100 + (var140 & 15);
                  int var144 = var105 + (var140 >> 4 & 15);
                  int var148 = (var140 >> 8 & 63) + -64;
                  double var48 = var22 - (var142 + 0.5);
                  double var50 = var24 - (var148 + 0.5);
                  double var52 = var26 - (var144 + 0.5);
                  if (!(var48 * var48 + var50 * var50 + var52 * var52 > var30)) {
                     double var10001 = var142;
                     double var10002 = var148;
                     double var10003 = var144;
                     double var10004 = var142 + 1;
                     double var10005 = var148 + 1;
                     double var10006 = var144 + 1;
                     int var267 = var140 >>> 14;
                     var1.renderer.box(var10001, var10002, var10003, var10004, var10005, var10006, SIDE, LINE, ShapeMode.Both, var267);
                     if (++var32 >= 400000) {
                        return;
                     }
                  }
               }
            }
         }
      }
   }
}
