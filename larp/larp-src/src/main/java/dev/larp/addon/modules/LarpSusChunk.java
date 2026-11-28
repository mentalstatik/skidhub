package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.hud.OffsetAnimator;
import dev.larp.addon.scan.RotatedChunkInfo;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.renderer.text.TextRenderer;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.NametagUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Vector3d;

public class LarpSusChunk extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Integer> spreadRadius;
   private final Setting<Integer> sensitivity;
   private final Setting<Boolean> numbers;
   private final Setting<Boolean> autoAdjust;
   private final Setting<Boolean> pinpoint;
   private final Setting<Boolean> amethyst;
   private final Setting<Boolean> beeNest;
   private final Setting<Boolean> rotatedDeepslate;
   private static final Color OUTLINE = new Color(128, 128, 128, 255);
   private static final Color EDGE = new Color(255, 255, 255, 255);
   private static final double OUTLINE_STEP = 0.12;
   private static final Color LABEL = new Color(255, 255, 255, 255);
   private static final double LABEL_SCALE = 2.0;
   private final Map<ChunkPos, Integer> heat;
   private final Map<ChunkPos, Integer> vetoes;
   private final Map<ChunkPos, Integer> chunkScore;
   private final Map<ChunkPos, Boolean> chunkUngrown;
   private final Map<ChunkPos, Set<BlockPos>> chunkRotated;
   private final Set<BlockPos> rotatedPositions;
   private final Set<ChunkPos> scannedChunks;
   private ExecutorService scanner;
   private final OffsetAnimator<ChunkPos> slide;

   public LarpSusChunk() {
      super(LarpAddon.BASEFINDING, "larp-sus-chunk", "finds chunks");
      SettingGroup var26 = this.settings.getDefaultGroup();
      this.sgGeneral = var26;
      Setting var29 = this.sgGeneral.add(new Builder().name("spread-radius").description("idk").defaultValue(4).min(2).max(16).sliderRange(2, 16).build());
      this.spreadRadius = var29;
      Setting var32 = this.sgGeneral
         .add(new Builder().name("sensitivity").description("sensitivitity").defaultValue(3).min(1).max(20).sliderRange(1, 20).build());
      this.sensitivity = var32;
      Setting var35 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.BoolSetting.Builder().name("numbers").description("numbers").defaultValue(true).build());
      this.numbers = var35;
      Setting var38 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.BoolSetting.Builder().name("auto-adjust").description("idk").defaultValue(false).build());
      this.autoAdjust = var38;
      Setting var41 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("pinpoint")
               .description("shows only the one chunk in the middle of each group")
               .defaultValue(false)
               .visible(() -> this.autoAdjust.get())
               .build()
         );
      this.pinpoint = var41;
      Setting var44 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder().name("amethyst").description("holyyyyy tuff byppass").defaultValue(true).build()
         );
      this.amethyst = var44;
      Setting var47 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.BoolSetting.Builder().name("bee-nest").description("beenests").defaultValue(true).build());
      this.beeNest = var47;
      Setting var50 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.BoolSetting.Builder().name("rotated-deepslate").description("deepslate").defaultValue(true).build());
      this.rotatedDeepslate = var50;
      ConcurrentHashMap var51 = new ConcurrentHashMap();
      this.heat = var51;
      ConcurrentHashMap var52 = new ConcurrentHashMap();
      this.vetoes = var52;
      ConcurrentHashMap var53 = new ConcurrentHashMap();
      this.chunkScore = var53;
      ConcurrentHashMap var54 = new ConcurrentHashMap();
      this.chunkUngrown = var54;
      ConcurrentHashMap var55 = new ConcurrentHashMap();
      this.chunkRotated = var55;
      KeySetView var56 = ConcurrentHashMap.newKeySet();
      this.rotatedPositions = var56;
      KeySetView var57 = ConcurrentHashMap.newKeySet();
      this.scannedChunks = var57;
      OffsetAnimator<ChunkPos> var58 = new OffsetAnimator<>(var0 -> var0.x * 16.0, var0 -> var0.z * 16.0);
      this.slide = var58;
   }

   private Set<ChunkPos> visible() {
      if (this.mc.world == null) {
         return Set.of();
      } else {
         int var29 = this.sensitivity.get();
         HashMap<ChunkPos, Integer> var30 = new HashMap<>();

         for (Entry var147 : this.heat.entrySet()) {
            ChunkPos var150 = (ChunkPos)var147.getKey();
            if ((Integer)var147.getValue() >= var29 && !this.isVetoed(var150) && this.mc.world.isChunkLoaded(var150.x, var150.z)) {
               int var254 = 0;

               for (int var255 = -1; var255 <= 1; var255++) {
                  for (int var256 = -1; var256 <= 1; var256++) {
                     if (var255 != 0 || var256 != 0) {
                        int var224 = var150.x + var255;
                        int var228 = var150.z + var256;
                        if (this.scannedChunks.contains(new ChunkPos(var224, var228))) {
                           var254++;
                        }
                     }
                  }
               }

               if (var254 >= 3) {
                  var30.put(var150, (Integer)var147.getValue());
               }
            }
         }

         if (!this.autoAdjust.get()) {
            this.slide.clear();
            return var30.keySet();
         } else {
            HashMap var46 = new HashMap();
            HashSet var47 = new HashSet();
            HashSet var48 = new HashSet();

            for (ChunkPos var66 : var30.keySet()) {
               if (var47.add(var66)) {
                  ArrayList<ChunkPos> var69 = new ArrayList<>();
                  ArrayDeque var70 = new ArrayDeque();
                  var70.add(var66);

                  while (!var70.isEmpty()) {
                     ChunkPos var128 = (ChunkPos)var70.poll();
                     var69.add(var128);
                     ChunkPos[] var132 = new ChunkPos[4];
                     int var230 = var128.x + 1;
                     int var240 = var128.z;
                     ChunkPos var218 = new ChunkPos(var230, var240);
                     var132[0] = var218;
                     int var233 = var128.x - 1;
                     int var243 = var128.z;
                     ChunkPos var219 = new ChunkPos(var233, var243);
                     var132[1] = var219;
                     int var235 = var128.x;
                     int var246 = var128.z + 1;
                     ChunkPos var220 = new ChunkPos(var235, var246);
                     var132[2] = var220;
                     int var237 = var128.x;
                     int var249 = var128.z - 1;
                     ChunkPos var221 = new ChunkPos(var237, var249);
                     var132[3] = var221;

                     for (ChunkPos var138 : var132) {
                        if (var30.containsKey(var138) && var47.add(var138)) {
                           var70.add(var138);
                        }
                     }
                  }

                  int var17 = var30.get(var69.get(0));

                  for (ChunkPos var123 : var69) {
                     var17 = Math.max(var17, var30.get(var123));
                  }

                  if (!this.pinpoint.get()) {
                     for (ChunkPos var114 : var69) {
                        if (var30.get(var114) == var17) {
                           var48.add(var114);
                        }
                     }
                  } else {
                     ArrayList var88 = new ArrayList();

                     for (ChunkPos var101 : var69) {
                        if (var30.get(var101) == var17) {
                           var88.add(var101);
                        }
                     }

                     ChunkPos var94 = middle(var88);
                     var48.add(var94);
                     HashSet var207 = new HashSet<>(var69);
                     var46.put(var94, var207);
                  }
               }
            }

            if (this.pinpoint.get()) {
               this.slide.sync(var46, System.nanoTime());
            } else {
               this.slide.clear();
            }

            return var48;
         }
      }
   }

   private static ChunkPos middle(List<ChunkPos> var0) {
      double var9 = 0.0;
      double var11 = 0.0;

      for (ChunkPos var33 : var0) {
         var9 += var33.x;
         var11 += var33.z;
      }

      double var186 = var9 / var0.size();
      double var15 = var11 / var0.size();
      double var17 = Double.MAX_VALUE;
      ArrayList<ChunkPos> var52 = new ArrayList<>();

      for (ChunkPos var59 : var0) {
         double var22 = (var59.x - var186) * (var59.x - var186) + (var59.z - var15) * (var59.z - var15);
         if (var22 < var17 - 1.0E-9) {
            var17 = var22;
            var52.clear();
            var52.add(var59);
         } else if (var22 <= var17 + 1.0E-9) {
            var52.add(var59);
         }
      }

      if (var52.size() == 1) {
         return var52.get(0);
      } else {
         var52.sort(Comparator.<ChunkPos>comparingInt(var0x -> var0x.x).thenComparingInt(var0x -> var0x.z));
         long var188 = 0L;

         for (ChunkPos var94 : var52) {
            var188 = var188 * -7046029254386353131L + var94.x * 31L + var94.z;
         }

         return var52.get(Math.floorMod(var188, var52.size()));
      }
   }

   private void clearAll() {
      this.slide.clear();
      this.heat.clear();
      this.vetoes.clear();
      this.chunkScore.clear();
      this.chunkUngrown.clear();
      this.chunkRotated.clear();
      this.rotatedPositions.clear();
      this.scannedChunks.clear();
   }

   @EventHandler
   private void onChunkData(ChunkDataEvent var1) {
      WorldChunk var4 = var1.chunk();
      this.submitChunkScan(var4);
   }

   private void updateChunk(ChunkPos var1, WorldChunk var2) {
      int var19 = this.spreadRadius.get();
      int var24 = this.chunkScore.getOrDefault(var1, 0);
      boolean var26 = Boolean.TRUE.equals(this.chunkUngrown.get(var1));
      Set var30 = this.chunkRotated.remove(var1);
      if (var24 > 0) {
         for (int var13 = -var19; var13 <= var19; var13++) {
            for (int var14 = -var19; var14 <= var19; var14++) {
               int var132 = var1.x + var13;
               int var145 = var1.z + var14;
               this.heat.compute(new ChunkPos(var132, var145), (var1x, var2x) -> {
                  int var11x;
                  if (var2x == null) {
                     var11x = 0;
                  } else {
                     var11x = var2x;
                  }

                  int var6x = var11x - var24;
                  return var6x <= 0 ? null : var6x;
               });
            }
         }
      }

      if (var26) {
         for (int var161 = -var19; var161 <= var19; var161++) {
            for (int var165 = -var19; var165 <= var19; var165++) {
               int var142 = var1.x + var161;
               int var157 = var1.z + var165;
               ChunkPos var114 = new ChunkPos(var142, var157);
               this.removeVeto(var114);
            }
         }
      }

      if (var30 != null && !var30.isEmpty()) {
         this.rotatedPositions.removeAll(var30);
      }

      RotatedChunkInfo var52 = this.scoreChunk(var1, var2);
      Map var10000 = this.chunkScore;
      Integer var122 = var52.selfHeat();
      var10000.put(var1, var122);
      var10000 = this.chunkUngrown;
      Boolean var125 = var52.hasUngrown();
      var10000.put(var1, var125);
      if (var52.hasUngrown()) {
         for (int var163 = -var19; var163 <= var19; var163++) {
            for (int var15 = -var19; var15 <= var19; var15++) {
               int var135 = var1.x + var163;
               int var149 = var1.z + var15;
               ChunkPos var106 = new ChunkPos(var135, var149);
               this.addVeto(var106);
            }
         }
      }

      if (var52.selfHeat() > 0) {
         for (int var164 = -var19; var164 <= var19; var164++) {
            for (int var166 = -var19; var166 <= var19; var166++) {
               int var138 = var1.x + var164;
               int var153 = var1.z + var166;
               this.heat.merge(new ChunkPos(var138, var153), var52.selfHeat(), Integer::sum);
            }
         }
      }

      if (!var52.rotated().isEmpty()) {
         var10000 = this.chunkRotated;
         Set var130 = var52.rotated();
         var10000.put(var1, var130);
         this.rotatedPositions.addAll(var52.rotated());
      }
   }

   private void removeVeto(ChunkPos var1) {
      this.vetoes.compute(var1, (var0, var1x) -> {
         if (var1x == null) {
            return null;
         } else {
            int var7 = var1x - 1;
            return var7 <= 0 ? null : var7;
         }
      });
   }

   private RotatedChunkInfo scoreChunk(ChunkPos var1, WorldChunk var2) {
      ChunkSection[] var36 = var2.getSectionArray();
      int var38 = var2.getBottomSectionCoord();
      int var40 = var1.getStartX();
      int var42 = var1.getStartZ();
      int var12 = 0;
      int var13 = 0;
      int var14 = 0;
      int var15 = 0;
      boolean var54;
      if (this.amethyst.get() && this.isDonutFolia()) {
         var54 = true;
      } else {
         var54 = false;
      }

      boolean var16 = var54;
      boolean var17 = false;
      boolean var18 = false;
      KeySetView var57 = ConcurrentHashMap.newKeySet();

      for (int var20 = 0; var20 < var36.length; var20++) {
         ChunkSection var61 = var36[var20];
         if (var61 != null && !var61.isEmpty()) {
            int var67 = var38 + var20 << 4;
            if (var16) {
               if (!var17
                  && var61.hasAny(
                     var0 -> var0.getBlock() == Blocks.SMALL_AMETHYST_BUD
                        || var0.getBlock() == Blocks.MEDIUM_AMETHYST_BUD
                        || var0.getBlock() == Blocks.LARGE_AMETHYST_BUD
                  )) {
                  var17 = true;
               }

               if (!var18 && var61.hasAny(var0 -> var0.getBlock() == Blocks.AMETHYST_CLUSTER)) {
                  var18 = true;
               }
            }

            for (int var241 = 0; var241 < 16; var241++) {
               for (int var24 = 0; var24 < 16; var24++) {
                  for (int var25 = 0; var25 < 16; var25++) {
                     BlockState var85 = var61.getBlockState(var241, var24, var25);
                     int var87 = var40 + var241;
                     int var89 = var67 + var24;
                     int var91 = var42 + var25;
                     if (this.amethyst.get() && !var16) {
                        if (var85.isOf(Blocks.AMETHYST_CLUSTER)) {
                           var12++;
                        } else if ((var85.isOf(Blocks.SMALL_AMETHYST_BUD) || var85.isOf(Blocks.MEDIUM_AMETHYST_BUD) || var85.isOf(Blocks.LARGE_AMETHYST_BUD))
                           && var85.contains(Properties.FACING)) {
                           Direction var10000 = var85.get(Properties.FACING);
                           BlockPos var155 = new BlockPos(var87, var89, var91);
                           Direction var214 = var10000.getOpposite();
                           BlockPos var156 = var155.offset(var214);
                           if (this.mc.world.getBlockState(var156).isOf(Blocks.BUDDING_AMETHYST)) {
                              var13++;
                           } else {
                              var12++;
                           }
                        }
                     }

                     if (this.beeNest.get() && var85.isOf(Blocks.BEE_NEST) && var85.contains(Properties.HONEY_LEVEL)) {
                        if (var85.get(Properties.HONEY_LEVEL) == 5) {
                           var14++;
                        } else {
                           var15++;
                        }
                     }

                     if (this.rotatedDeepslate.get()
                        && var85.isOf(Blocks.DEEPSLATE)
                        && var85.contains(Properties.AXIS)
                        && var85.get(Properties.AXIS) != Axis.Y
                        && var89 >= 0
                        && var89 <= 60) {
                        BlockPos var126 = new BlockPos(var87, var89, var91);
                        boolean var31 = true;

                        for (Direction var134 : Direction.values()) {
                           if (this.mc.world.getBlockState(var126.offset(var134)).isAir()) {
                              var31 = false;
                              break;
                           }
                        }

                        if (var31) {
                           var57.add(var126);
                        }
                     }
                  }
               }
            }
         }
      }

      if (var16) {
         if (var17) {
            var13++;
         } else if (var18) {
            var12++;
         }
      }

      int var169;
      if (this.amethyst.get()) {
         var169 = var13;
      } else {
         var169 = 0;
      }

      int var222;
      if (this.beeNest.get()) {
         var222 = var15;
      } else {
         var222 = 0;
      }

      int var170 = var169 + var222;
      int var179;
      if (this.amethyst.get()) {
         var179 = var12;
      } else {
         var179 = 0;
      }

      int var228;
      if (this.beeNest.get()) {
         var228 = var14;
      } else {
         var228 = 0;
      }

      int var176 = var179 + var228;
      boolean var236;
      if (var170 > 0) {
         var236 = true;
      } else {
         var236 = false;
      }

      return new RotatedChunkInfo(var176, var236, var57);
   }

   private void addVeto(ChunkPos var1) {
      this.vetoes.merge(var1, 1, Integer::sum);
   }

   private boolean isVetoed(ChunkPos var1) {
      return this.vetoes.containsKey(var1);
   }

   @Override
   public void onActivate() {
      this.clearAll();
      ExecutorService var40 = Executors.newSingleThreadExecutor(var0 -> {
         Thread var1x = new Thread(var0, "LarpSusChunk-Scan");
         var1x.setDaemon(true);
         return var1x;
      });
      this.scanner = var40;
      if (this.mc.world != null && this.mc.player != null) {
         int var22 = this.mc.options.getViewDistance().getValue();
         ChunkPos var26 = this.mc.player.getChunkPos();

         for (int var7 = var26.x - var22; var7 <= var26.x + var22; var7++) {
            for (int var8 = var26.z - var22; var8 <= var26.z + var22; var8++) {
               if (this.mc.world.isChunkLoaded(var7, var8)) {
                  WorldChunk var53 = this.mc.world.getChunk(var7, var8);
                  this.submitChunkScan(var53);
               }
            }
         }
      }
   }

   @EventHandler
   private void onRender2D(Render2DEvent var1) {
      if (this.numbers.get() && this.mc.world != null && this.mc.player != null) {
         TextRenderer var28 = TextRenderer.get();

         for (ChunkPos var36 : this.visible()) {
            Integer var40 = this.heat.get(var36);
            if (var40 != null) {
               int var56 = var36.x;
               int var60 = var36.z;
               if (this.onScreen(var56, var60)) {
                  double var66 = var36.getStartX() + 8 + this.slide.offsetX(var36);
                  double var97 = var36.getStartZ() + 8 + this.slide.offsetZ(var36);
                  Vector3d var44 = new Vector3d(var66, 64.5, var97);
                  if (NametagUtils.to2D(var44, 2.0, true)) {
                     String var48 = String.valueOf(var40);
                     NametagUtils.begin(var44);
                     var28.beginBig();
                     double var73 = -var28.getWidth(var48, true) / 2.0;
                     double var90 = -var28.getHeight(true) / 2.0;
                     var28.render(var48, var73, var90, LABEL, true);
                     var28.end();
                     NametagUtils.end();
                  }
               }
            }
         }
      }
   }

   @EventHandler
   private void onGameJoined(GameJoinedEvent var1) {
      this.clearAll();
   }

   @Override
   public void onDeactivate() {
      if (this.scanner != null) {
         this.scanner.shutdownNow();
      }

      this.clearAll();
   }

   private boolean onScreen(int var1, int var2) {
      if (this.mc.world != null && this.mc.player != null) {
         ChunkPos var16 = this.mc.player.getChunkPos();
         if (this.mc.world.isChunkLoaded(var1, var2)) {
            int var27 = var16.x;
            int var10000 = Math.abs(var1 - var27);
            int var39 = var16.z;
            if (Math.max(var10000, Math.abs(var2 - var39)) <= this.mc.options.getViewDistance().getValue()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      if (this.mc.world != null) {
         Color var35 = new Color(255, 255, 255, 80);
         Set<ChunkPos> var37 = this.visible();

         for (ChunkPos var44 : var37) {
            int var24 = 0;
            int var145 = var44.x;
            int var173 = var44.z - 1;
            if (var37.contains(new ChunkPos(var145, var173))) {
               var24 = 8;
            }

            int var147 = var44.x;
            int var176 = var44.z + 1;
            if (var37.contains(new ChunkPos(var147, var176))) {
               var24 |= 16;
            }

            int var150 = var44.x - 1;
            int var179 = var44.z;
            if (var37.contains(new ChunkPos(var150, var179))) {
               var24 |= 32;
            }

            int var153 = var44.x + 1;
            int var182 = var44.z;
            if (var37.contains(new ChunkPos(var153, var182))) {
               var24 |= 64;
            }

            double var25 = var44.getStartX() + this.slide.offsetX(var44);
            double var27 = var44.getStartZ() + this.slide.offsetZ(var44);
            double var29 = var25 + 16.0;
            double var31 = var27 + 16.0;
            int var251 = var24 | 8 | 16 | 32 | 64;
            var1.renderer.boxSides(var25, 63.0, var27, var29, 63.1, var31, var35, var251);
            int var254 = var24 | 2 | 4;
            var1.renderer.boxSides(var25, 63.0, var27, var29, 63.1, var31, EDGE, var254);
            var1.renderer.boxLines(var25, 63.0, var27, var29, 63.1, var31, OUTLINE, var24);
            double var10001 = var25 + 0.12;
            double var194 = var27 + 0.12;
            double var209 = var29 - 0.12;
            double var235 = var31 - 0.12;
            var1.renderer.boxLines(var10001, 63.0, var194, var209, 63.1, var235, OUTLINE, var24);
         }

         if (!this.rotatedPositions.isEmpty()) {
            Color var93 = new Color(0, 255, 255, 80);
            this.rotatedPositions.removeIf(var1x -> !this.mc.world.isChunkLoaded(var1x.getX() >> 4, var1x.getZ() >> 4));

            for (BlockPos var104 : this.rotatedPositions) {
               var1.renderer
                  .box(var104.getX(), var104.getY(), var104.getZ(), var104.getX() + 1, var104.getY() + 1, var104.getZ() + 1, var93, var93, ShapeMode.Sides, 0);
            }
         }
      }
   }

   private boolean isDonutFolia() {
      if (this.mc.getNetworkHandler() == null) {
         return false;
      } else {
         String var11 = this.mc.getNetworkHandler().getBrand();
         return var11 != null && var11.contains("DonutFolia");
      }
   }

   private void submitChunkScan(WorldChunk var1) {
      if (this.scanner != null && !this.scanner.isShutdown() && var1 != null) {
         ChunkPos var13 = var1.getPos();
         this.scanner.submit(() -> {
            try {
               if (this.mc.world != null) {
                  this.updateChunk(var13, var1);
                  this.scannedChunks.add(var13);
               }
            } catch (Throwable var4) {
               var4.printStackTrace();
            }
         });
      }
   }
}
