package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.hud.OffsetAnimator;
import dev.larp.addon.scan.AmethystScanner;
import dev.larp.addon.util.ScoreMath;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Receive;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.events.world.ServerConnectBeginEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.text.TextRenderer;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.NametagUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Vector3d;

public class AmethystChunkFinder extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Integer> spreadRadius;
   private final Setting<Integer> sensitivity;
   private final Setting<Boolean> numbers;
   private final Setting<Boolean> autoAdjust;
   private final Setting<Boolean> pinpoint;
   private static final Color CHUNK_CLR = new Color(200, 130, 255, 80);
   private static final Color CHUNK_LINE = new Color(200, 130, 255, 255);
   private static final double OUTLINE_STEP = 0.12;
   private static final double LABEL_SCALE = 2.0;
   private static final Color LABEL_CLR = new Color(255, 170, 190, 255);
   private ChunkPos logoffChunk;
   private ChunkPos lastUndergroundChunk;
   private ClientWorld scanWorld;
   private final Map<ChunkPos, Integer> qho;
   private final Map<ChunkPos, Integer> eqd;
   private final Map<Integer, String> labels;
   private volatile AmethystScanner lightScan;
   private final ExecutorService scanExecutor;
   private int appliedRange;
   private long appliedRevision;
   private final OffsetAnimator<ChunkPos> slide;

   public AmethystChunkFinder() {
      super(LarpAddon.BASEFINDING, "amethyst-chunk-finder", "basically sus chunk but with a different method");
      SettingGroup var22 = this.settings.getDefaultGroup();
      this.sgGeneral = var22;
      Setting var25 = this.sgGeneral
         .add(new Builder().name("spread-radius").description("spread radius").defaultValue(4).min(2).max(16).sliderRange(2, 16).build());
      this.spreadRadius = var25;
      Setting var28 = this.sgGeneral
         .add(new Builder().name("sensitivity").description("min score to show a chunk").defaultValue(3).min(1).max(20).sliderRange(1, 20).build());
      this.sensitivity = var28;
      Setting var31 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("numbers")
               .description("show score number or not")
               .defaultValue(true)
               .build()
         );
      this.numbers = var31;
      Setting var34 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("auto-adjust")
               .description("basically smart adjust")
               .defaultValue(false)
               .build()
         );
      this.autoAdjust = var34;
      SettingGroup var10000 = this.sgGeneral;
      meteordevelopment.meteorclient.settings.BoolSetting.Builder var10001 = new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
         .name("pinpoint")
         .description("further smart adjust")
         .defaultValue(false);
      Setting<Boolean> var136 = this.autoAdjust;
      Setting var37 = var10000.add(var10001.visible(var136::get).build());
      this.pinpoint = var37;
      HashMap var38 = new HashMap();
      this.qho = var38;
      HashMap var39 = new HashMap();
      this.eqd = var39;
      HashMap var40 = new HashMap();
      this.labels = var40;
      ExecutorService var42 = Executors.newSingleThreadExecutor(var0 -> {
         Thread var1x = new Thread(var0, "amethyst-chunk-scan");
         var1x.setDaemon(true);
         var1x.setPriority(4);
         return var1x;
      });
      this.scanExecutor = var42;
      this.appliedRange = -1;
      this.appliedRevision = -1L;
      OffsetAnimator<ChunkPos> var46 = new OffsetAnimator<>(var0 -> var0.x * 16.0, var0 -> var0.z * 16.0);
      this.slide = var46;
   }

   private void spread(ChunkPos var1, int var2, int var3) {
      for (int var9 = -var3; var9 <= var3; var9++) {
         for (int var10 = -var3; var10 <= var3; var10++) {
            int var38 = var1.x + var9;
            int var45 = var1.z + var10;
            ChunkPos var18 = new ChunkPos(var38, var45);
            int var24 = this.qho.getOrDefault(var18, 0) + var2;
            if (var24 <= 0) {
               this.qho.remove(var18);
            } else {
               this.qho.put(var18, var24);
            }
         }
      }
   }

   private Set<ChunkPos> visible() {
      if (this.mc.world != null && this.mc.player != null) {
         int var24 = this.sensitivity.get();
         int var29 = this.mc.player.getChunkPos().x;
         int var34 = this.mc.player.getChunkPos().z;
         ChunkPos var7 = this.logoffChunk;
         int var38;
         if (var7 != null) {
            int var123 = this.spreadRadius.get();
            var38 = 1 + var123;
         } else {
            var38 = 0;
         }

         int var8 = var38;
         HashMap var39 = new HashMap();

         for (Entry var68 : this.qho.entrySet()) {
            ChunkPos var71 = (ChunkPos)var68.getKey();
            int var75 = (Integer)var68.getValue();
            if (Math.max(Math.abs(var71.x - var29), Math.abs(var71.z - var34)) <= 32
               && (var7 == null || Math.abs(var71.x - var7.x) > var8 || Math.abs(var71.z - var7.z) > var8)
               && ScoreMath.visible(var75, 10, var24)) {
               int var117 = var71.x;
               int var129 = var71.z;
               if (this.onScreen(var117, var129)) {
                  var39.put(var71, var75);
               }
            }
         }

         HashMap var46 = new HashMap();
         boolean var57;
         if (this.autoAdjust.get() && this.pinpoint.get()) {
            var57 = true;
         } else {
            var57 = false;
         }

         Set var59 = selectChunks(var39, this.autoAdjust.get(), var57, var46);
         if (var57) {
            this.slide.sync(var46, System.nanoTime());
         } else {
            this.slide.clear();
         }

         return var59;
      } else {
         return Set.of();
      }
   }

   private void dirty(int var1, int var2) {
      AmethystScanner var6 = this.lightScan;
      if (var6 != null) {
         var6.enqueueChunk(var1, var2);
         var6.kick();
      }
   }

   public void scanChunk(WorldChunk var1) {
      if (var1 != null && this.isActive()) {
         int var9 = var1.getPos().x;
         int var11 = var1.getPos().z;
         this.dirty(var9, var11);
      }
   }

   @EventHandler
   private void onServerConnectBegin(ServerConnectBeginEvent var1) {
      if (this.lastUndergroundChunk != null) {
         this.logoffChunk = this.lastUndergroundChunk;
      }

      this.lastUndergroundChunk = null;
      this.clearAll();
   }

   private void clearAll() {
      AmethystScanner var3 = this.lightScan;
      this.lightScan = null;
      if (var3 != null) {
         var3.close();
      }

      this.qho.clear();
      this.eqd.clear();
      this.labels.clear();
      this.slide.clear();
      this.scanWorld = this.mc.world;
      this.appliedRange = -1;
      this.appliedRevision = -1L;
   }

   @EventHandler
   private void onChunkData(ChunkDataEvent var1) {
      WorldChunk var4 = var1.chunk();
      this.scanChunk(var4);
   }

   @EventHandler
   private void onBlockUpdate(BlockUpdateEvent var1) {
      int var8 = var1.pos.getX() >> 4;
      int var12 = var1.pos.getZ() >> 4;
      this.dirty(var8, var12);
   }

   @EventHandler
   private void onPacket(Receive var1) {
      if (var1.packet instanceof LightUpdateS2CPacket var12) {
         int var24 = var12.getChunkX();
         int var28 = var12.getChunkZ();
         this.dirty(var24, var28);
      } else if (var1.packet instanceof UnloadChunkS2CPacket var19) {
         AmethystScanner var33 = this.lightScan;
         if (var33 != null) {
            var33.unload(var19.pos().x, var19.pos().z);
         }
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.scanWorld != this.mc.world) {
         this.clearAll();
      }

      if (this.mc.world != null && this.mc.player != null) {
         if (this.mc.player.getY() <= 0.0) {
            ChunkPos var55 = this.mc.player.getChunkPos();
            this.lastUndergroundChunk = var55;
         }

         ChunkPos var31 = this.mc.player.getChunkPos();
         if (this.lightScan == null) {
            ClientWorld var76 = this.mc.world;
            ExecutorService var77 = this.scanExecutor;
            int var78 = var31.x;
            int var79 = var31.z;
            AmethystScanner var56 = new AmethystScanner(var76, var77, var78, var79);
            this.lightScan = var56;
            this.lightScan.enqueueFullScan(var31.x, var31.z);
         }

         this.lightScan.tick(var31.x, var31.z);
         long var11 = this.lightScan.revision();
         if (var11 != this.appliedRevision || this.appliedRange != this.spreadRadius.get()) {
            this.syncScores();
            this.appliedRevision = var11;
            return;
         }
      }
   }

   @EventHandler
   private void onGameLeft(GameLeftEvent var1) {
      this.clearAll();
      this.scanWorld = null;
   }

   @Override
   public void onActivate() {
      this.clearAll();
   }

   @EventHandler
   private void onRender2D(Render2DEvent var1) {
      if (this.numbers.get() && this.mc.world != null && this.mc.world == this.scanWorld && this.mc.player != null && !this.qho.isEmpty()) {
         int var47 = this.mc.player.getBlockPos().getX() >> 4;
         int var53 = this.mc.player.getBlockPos().getZ() >> 4;
         TextRenderer var54 = TextRenderer.get();

         for (ChunkPos var62 : this.visible()) {
            Integer var66 = this.qho.get(var62);
            if (var66 != null) {
               int var104 = var62.x;
               int var119 = var62.z;
               if (this.onScreen(var104, var119)) {
                  int var71 = var66;
                  int var76 = Math.max(Math.abs(var62.x - var47), Math.abs(var62.z - var53));
                  int var82;
                  if (var76 < 5) {
                     var82 = (int)(LABEL_CLR.a * (var76 / 5.0F));
                  } else {
                     var82 = LABEL_CLR.a;
                  }

                  if (var82 > 0) {
                     double var130 = var62.x * 16.0 + 8.0 + this.slide.offsetX(var62);
                     double var174 = var62.z * 16.0 + 8.0 + this.slide.offsetZ(var62);
                     Vector3d var84 = new Vector3d(var130, 64.5, var174);
                     if (NametagUtils.to2D(var84, 2.0, true)) {
                        int var133 = LABEL_CLR.r;
                        int var143 = LABEL_CLR.g;
                        int var154 = LABEL_CLR.b;
                        Color var87 = new Color(var133, var143, var154, var82);
                        String var91 = this.labels.computeIfAbsent(var71, var0 -> ScoreMath.label(var0, 10));
                        NametagUtils.begin(var84);
                        var54.beginBig();
                        double var140 = -var54.getWidth(var91, true) / 2.0;
                        double var163 = -var54.getHeight(true) / 2.0;
                        var54.render(var91, var140, var163, var87, true);
                        var54.end();
                        NametagUtils.end();
                     }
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
      this.clearAll();
      this.scanWorld = null;
   }

   private boolean onScreen(int var1, int var2) {
      if (this.mc.world != null && this.mc.player != null) {
         ChunkPos var16 = this.mc.player.getChunkPos();
         if (this.mc.world.isChunkLoaded(var1, var2)) {
            int var27 = var16.x;
            int var28 = var16.z;
            if (AmethystScanner.inRange(var1, var2, var27, var28)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void syncScores() {
      int var14 = this.spreadRadius.get();
      if (this.appliedRange != var14) {
         this.qho.clear();
         this.eqd.clear();
         this.appliedRange = var14;
      }

      Map<ChunkPos, Integer> var24 = this.lightScan.chunkCounts();
      Iterator var28 = this.eqd.entrySet().iterator();

      while (var28.hasNext()) {
         Entry var33 = (Entry)var28.next();
         if (!var24.containsKey(var33.getKey())) {
            ChunkPos var67 = (ChunkPos)var33.getKey();
            int var80 = -(Integer)var33.getValue();
            this.spread(var67, var80, var14);
            var28.remove();
         }
      }

      for (Entry var45 : var24.entrySet()) {
         int var49 = (Integer)var45.getValue();
         int var54 = this.eqd.getOrDefault(var45.getKey(), 0);
         if (var49 != var54) {
            ChunkPos var73 = (ChunkPos)var45.getKey();
            int var84 = var49 - var54;
            this.spread(var73, var84, var14);
            this.eqd.put((ChunkPos)var45.getKey(), var49);
         }
      }

      this.labels.clear();
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      if (this.mc.world != null && this.mc.world == this.scanWorld && this.mc.player != null && !this.qho.isEmpty()) {
         Set<ChunkPos> var37 = this.visible();

         for (ChunkPos var44 : var37) {
            byte var20 = 0;
            int var119 = var44.x;
            int var141 = var44.z - 1;
            if (var37.contains(new ChunkPos(var119, var141))) {
               var20 = 8;
            }

            int var121 = var44.x;
            int var144 = var44.z + 1;
            if (var37.contains(new ChunkPos(var121, var144))) {
               var20 = (byte)(var20 | 16);
            }

            int var124 = var44.x - 1;
            int var147 = var44.z;
            if (var37.contains(new ChunkPos(var124, var147))) {
               var20 = (byte)(var20 | 32);
            }

            int var127 = var44.x + 1;
            int var150 = var44.z;
            if (var37.contains(new ChunkPos(var127, var150))) {
               var20 = (byte)(var20 | 64);
            }

            double var21 = var44.x * 16.0 + this.slide.offsetX(var44);
            double var23 = var44.z * 16.0 + this.slide.offsetZ(var44);
            double var162 = var21 + 16.0;
            double var196 = var23 + 16.0;
            int var227 = var20 | 8 | 16 | 32 | 64;
            var1.renderer.boxSides(var21, 63.0, var23, var162, 63.1, var196, CHUNK_CLR, var227);
            double var166 = var21 + 16.0;
            double var200 = var23 + 16.0;
            int var230 = var20 | 2 | 4;
            var1.renderer.boxSides(var21, 63.0, var23, var166, 63.1, var200, CHUNK_LINE, var230);
            double var170 = var21 + 16.0;
            double var204 = var23 + 16.0;
            var1.renderer.boxLines(var21, 63.0, var23, var170, 63.1, var204, CHUNK_LINE, var20);
            double var10001 = var21 + 0.12;
            double var160 = var23 + 0.12;
            double var178 = var21 + 16.0 - 0.12;
            double var210 = var23 + 16.0 - 0.12;
            var1.renderer.boxLines(var10001, 63.0, var160, var178, 63.1, var210, CHUNK_LINE, var20);
         }
      } else {
         this.slide.clear();
      }
   }

   private static Set<ChunkPos> selectChunks(Map<ChunkPos, Integer> var0, boolean var1, boolean var2, Map<ChunkPos, Set<ChunkPos>> var3) {
      if (!var1) {
         return var0.keySet();
      } else {
         HashSet var28 = new HashSet();
         HashSet var29 = new HashSet();

         for (ChunkPos var37 : var0.keySet()) {
            if (var28.add(var37)) {
               ArrayList<ChunkPos> var40 = new ArrayList<>();
               ArrayDeque var41 = new ArrayDeque();
               var41.add(var37);

               while (!var41.isEmpty()) {
                  ChunkPos var48 = (ChunkPos)var41.poll();
                  var40.add(var48);
                  ChunkPos[] var52 = new ChunkPos[4];
                  int var255 = var48.x + 1;
                  int var264 = var48.z;
                  ChunkPos var6 = new ChunkPos(var255, var264);
                  var52[0] = var6;
                  int var258 = var48.x - 1;
                  int var267 = var48.z;
                  ChunkPos var240 = new ChunkPos(var258, var267);
                  var52[1] = var240;
                  int var260 = var48.x;
                  int var270 = var48.z + 1;
                  ChunkPos var241 = new ChunkPos(var260, var270);
                  var52[2] = var241;
                  int var262 = var48.x;
                  int var273 = var48.z - 1;
                  ChunkPos var242 = new ChunkPos(var262, var273);
                  var52[3] = var242;

                  for (ChunkPos var58 : var52) {
                     if (var0.containsKey(var58) && var28.add(var58)) {
                        var41.add(var58);
                     }
                  }
               }

               Object var180 = var40.get(0);
               int var277 = var0.get(var180);

               for (ChunkPos var165 : var40) {
                  var277 = Math.max(var277, var0.get(var165));
               }

               if (!var2) {
                  for (ChunkPos var80 : var40) {
                     if (var0.get(var80) == var277) {
                        var29.add(var80);
                     }
                  }
               } else {
                  double var280 = 0.0;
                  double var286 = 0.0;
                  int var21 = 0;

                  for (ChunkPos var98 : var40) {
                     if (var0.get(var98) == var277) {
                        var280 += var98.x;
                        var286 += var98.z;
                        var21++;
                     }
                  }

                  double var282 = var280 / var21;
                  double var288 = var286 / var21;
                  ChunkPos var290 = null;
                  double var291 = Double.POSITIVE_INFINITY;

                  for (ChunkPos var132 : var40) {
                     if (var0.get(var132) == var277) {
                        double var26 = (var132.x - var282) * (var132.x - var282) + (var132.z - var288) * (var132.z - var288);
                        if (var290 == null || var26 < var291 || var26 == var291 && (var132.x < var290.x || var132.x == var290.x && var132.z < var290.z)) {
                           var290 = var132;
                           var291 = var26;
                        }
                     }
                  }

                  var29.add(var290);
                  HashSet var218 = new HashSet<>(var40);
                  var3.put(var290, var218);
               }
            }
         }

         return var29;
      }
   }
}
