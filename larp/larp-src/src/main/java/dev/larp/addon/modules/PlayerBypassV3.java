package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.scan.ChunkBounds;
import dev.larp.addon.scan.ZoneState;
import dev.larp.addon.shot.JournalEntry;
import dev.larp.addon.shot.ShotJournal;
import dev.larp.addon.shot.ShotStore;
import dev.larp.addon.util.PlayerBypassMethod;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class PlayerBypassV3 extends Module {
   private static final double ACTIVE_RING_Y = 63.2;
   private static final Color ZONE_FILL = new Color(170, 60, 255, 40);
   private static final Color ZONE_EDGE = new Color(170, 60, 255, 255);
   private static final Color HIT_FILL = new Color(55, 12, 95, 25);
   private static final Color HIT_EDGE = new Color(95, 25, 160, 200);
   private static final Color COVERAGE_EDGE = new Color(0, 0, 0, 255);
   private static final Color SCAN_RING = new Color(255, 0, 255, 255);
   private static final Color CLUSTER_FILL = new Color(60, 255, 90, 12);
   private static final Color CLUSTER_EDGE = new Color(60, 255, 90, 255);
   private static final Color CENTRE_FILL = new Color(255, 40, 40, 70);
   private static final Color CENTRE_EDGE = new Color(255, 40, 40, 255);
   private static final double OUTLINE_STEP = 0.12;
   private static final Map<Block, Set<Block>> TICK_MARKS = buildTickMarks();
   private final SettingGroup sgGeneral;
   private final Setting<PlayerBypassMethod> method;
   private final Setting<Integer> usage;
   private final Setting<Boolean> showMappedChunks;
   private final Setting<Boolean> saveToDisk;
   private final ShotStore archive;
   private PlayerBypassMethod lastMethod;
   private final Set<Long> inside;
   private final ArrayBlockingQueue<JournalEntry> diskOps;
   private final AtomicBoolean halt;
   private final AtomicBoolean opsDropped;
   private volatile Thread saver;
   private boolean diskWanted;
   private volatile boolean diskDead;
   private String fileSessionHost;
   private final Set<Long> inFlight;
   private final Set<Long> hitChunks;
   private volatile List<ZoneState> suspects;
   private final List<Long> strays;
   private long fed;
   private volatile Set<Long> comparable;
   private volatile long[] edgeKeys;
   private volatile int[] edgeFaces;
   private int edgeCount;
   private int edgeTimer;
   private ChunkPos anchor;
   private World knownWorld;
   private String knownHost;
   private int crossings;
   private int sweptRadius;
   private volatile ExecutorService[] pool;
   private final AtomicInteger queued;

   public PlayerBypassV3() {
      super(LarpAddon.BASEFINDING, "player-bypass-v3", "saves chunks you render to ram then re-checks them later if it has been ticking or not");
      SettingGroup var32 = this.settings.getDefaultGroup();
      this.sgGeneral = var32;
      Setting var35 = this.sgGeneral
         .add(((Builder)((Builder)((Builder)new Builder().name("method")).description("which method to use")).defaultValue(PlayerBypassMethod.Passive)).build());
      this.method = var35;
      Setting var38 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.IntSetting.Builder()
               .name("usage")
               .description("more = less ram/cpu usage but smaller render and less checks")
               .defaultValue(0)
               .min(0)
               .max(10)
               .sliderRange(0, 10)
               .build()
         );
      this.usage = var38;
      Setting var41 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("show-mapped-chunks")
               .description("show an outline for which chunks are fingerprinted")
               .defaultValue(true)
               .build()
         );
      this.showMappedChunks = var41;
      Setting var44 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("save-to-disk")
               .description("save to disk instead of ram")
               .defaultValue(false)
               .build()
         );
      this.saveToDisk = var44;
      ShotStore var45 = new ShotStore();
      this.archive = var45;
      this.lastMethod = PlayerBypassMethod.Passive;
      KeySetView var47 = ConcurrentHashMap.newKeySet();
      this.inside = var47;
      ArrayBlockingQueue var48 = new ArrayBlockingQueue(32768);
      this.diskOps = var48;
      AtomicBoolean var49 = new AtomicBoolean();
      this.halt = var49;
      AtomicBoolean var50 = new AtomicBoolean();
      this.opsDropped = var50;
      this.fileSessionHost = "";
      KeySetView var52 = ConcurrentHashMap.newKeySet();
      this.inFlight = var52;
      KeySetView var53 = ConcurrentHashMap.newKeySet();
      this.hitChunks = var53;
      List var54 = List.of();
      this.suspects = var54;
      ArrayList var55 = new ArrayList();
      this.strays = var55;
      Set var56 = Set.of();
      this.comparable = var56;
      long[] var58 = new long[0];
      this.edgeKeys = var58;
      int[] var60 = new int[0];
      this.edgeFaces = var60;
      this.edgeCount = -1;
      this.knownHost = "";
      this.sweptRadius = -1;
      AtomicInteger var64 = new AtomicInteger();
      this.queued = var64;
   }

   private void enqueue(long var1, Runnable var3) {
      ExecutorService[] var9 = this.pool;
      if (var9 != null) {
         int var30 = var9.length;
         ExecutorService var15 = var9[Math.floorMod(var1, var30)];
         if (!var15.isShutdown()) {
            try {
               this.queued.incrementAndGet();
               var15.submit(() -> {
                  try {
                     if (this.mc.world != null) {
                        var3.run();
                     }
                  } catch (Throwable var3x) {
                     this.queued.decrementAndGet();
                     return;
                  }

                  this.queued.decrementAndGet();
               });
            } catch (RejectedExecutionException var8) {
               this.queued.decrementAndGet();
            }
         }
      }
   }

   private static void mark(Map<Block, Set<Block>> var0, Block var1, Block... var2) {
      var0.computeIfAbsent(var1, var0x -> new HashSet<>()).addAll(Set.of(var2));
   }

   private void inspect(ChunkPos var1, Chunk var2) {
      int[][] var9 = photograph(var2);
      if (this.archive.ticked(var1.x, var1.z, var9)) {
         this.hitChunks.add(var1.toLong());
         this.sight(var1);
      }

      int var26 = this.archive.put(var1.x, var1.z, var9);
      long var31 = var1.toLong();
      this.persistOp(var26, var31, var9);
   }

   private static void slab(Render3DEvent var0, long var1, Color var3, Color var4, ShapeMode var5, int var6) {
      double var28 = ChunkPos.getPackedX(var1) * 16.0;
      double var30 = ChunkPos.getPackedZ(var1) * 16.0;
      double var48 = var28 + 16.0;
      double var52 = var30 + 16.0;
      var0.renderer.box(var28, 63.0, var30, var48, 63.1, var52, var3, var4, var5, var6);
   }

   private void recheck(int var1, int var2, long var3, Chunk var5) {
      try {
         if (this.mc.world != null) {
            if (!this.mc.world.isChunkLoaded(var1, var2)) {
               return;
            }

            int[][] var19 = photograph(var5);
            if (this.archive.ticked(var1, var2, var19)) {
               this.hitChunks.add(var3);
               ChunkPos var35 = new ChunkPos(var1, var2);
               this.sight(var35);
            }

            this.archive.put(var1, var2, var19);
            return;
         }
      } catch (Throwable var8) {
      }
   }

   @EventHandler
   private void onChunkData(ChunkDataEvent var1) {
      if (this.method.get() == PlayerBypassMethod.Passive && !this.wrongDimension() && var1.chunk() != null) {
         ChunkPos var17 = var1.chunk().getPos();
         if (this.comparable.contains(var17.toLong())) {
            WorldChunk var22 = var1.chunk();
            long var29 = var17.toLong();
            this.enqueue(var29, () -> this.inspect(var17, var22));
         }
      }
   }

   private static File dataFile() {
      return new File(MeteorClient.FOLDER, "player-bypass-v3.dat");
   }

   @EventHandler
   private void onTick(Post var1) {
      if (!this.wrongDimension()) {
         PlayerBypassMethod var27 = this.method.get();
         if (var27 != this.lastMethod) {
            this.lastMethod = var27;
            if (var27 == PlayerBypassMethod.Active) {
               if (this.saveToDisk.get() && this.diskWanted) {
                  this.stopSaver();
                  this.fileSessionHost = "";
               }

               this.archive.wipe();
               this.inside.clear();
               this.inFlight.clear();
               this.hitChunks.clear();
               List var175 = List.of();
               this.suspects = var175;
               this.strays.clear();
               this.fed = 0L;
               this.edgeCount = -1;
               this.refreshEdges();
            } else {
               this.fileSessionHost = "";
            }
         }

         boolean var58 = this.saveToDisk.get();
         boolean var180 = this.diskWanted;
         if (var58 != var180) {
            this.diskWanted = var58;
            if (var58) {
               this.diskDead = false;
            } else {
               this.stopSaver();
            }
         }

         if (var58 && !this.diskDead && var27 == PlayerBypassMethod.Passive && (this.saver == null || !this.saver.isAlive())) {
            String var185 = this.currentHost();
            this.startSaver(var185);
         }

         if (this.mc.world != this.knownWorld) {
            this.knownWorld = this.mc.world;
            this.inFlight.clear();
            this.inside.clear();
            Set var191 = Set.of();
            this.comparable = var191;
            this.anchor = null;
            this.sweptRadius = -1;
            this.edgeCount = -1;
            this.edgeTimer = 0;
            this.refreshEdges();
         }

         ChunkPos var90 = this.mc.player.getChunkPos();
         int var92 = this.reachOut();
         if (var27 == PlayerBypassMethod.Passive && (!var90.equals(this.anchor) || var92 != this.sweptRadius)) {
            Set var202 = buildComparable(var90, var92);
            this.comparable = var202;
            this.sweptRadius = var92;
            if (!var90.equals(this.anchor)) {
               int var207 = this.crossings + 1;
               this.crossings = var207;
            }

            this.anchor = var90;
         }

         int var210 = this.edgeTimer + 1;
         this.edgeTimer = var210;
         if (var210 >= 20) {
            this.edgeTimer = 0;
            this.refreshEdges();
         }

         if (var27 == PlayerBypassMethod.Passive) {
            if (this.usage.get() > 0 && this.crossings < this.usage.get()) {
               return;
            }

            this.crossings = 0;
         } else {
            this.recheckNearby();
         }

         int var115 = this.mc.options.getViewDistance().getValue() + 1;
         int var15 = 0;

         for (int var16 = -var115; var16 <= var115; var16++) {
            for (int var17 = -var115; var17 <= var115; var17++) {
               int var125 = var90.x + var16;
               int var128 = var90.z + var17;
               long var20 = ChunkPos.toLong(var125, var128);
               if (this.mc.world.isChunkLoaded(var125, var128)) {
                  var15 = Math.max(var15, Math.max(Math.abs(var16), Math.abs(var17)));
               }

               if (!this.archive.holds(var20)
                  && !this.archive.exhausted(var20)
                  && !this.inFlight.contains(var20)
                  && this.mc.world.isChunkLoaded(var125, var128)) {
                  WorldChunk var154 = this.mc.world.getChunk(var125, var128);
                  if (var154 != null) {
                     this.inFlight.add(var20);
                     Runnable var254 = () -> {
                        try {
                           int[][] var13x = photograph(var154);
                           int var24 = this.archive.put(var125, var128, var13x);
                           this.persistOp(var24, var20, var13x);
                        } catch (Throwable var8x) {
                           this.inFlight.remove(var20);
                           throw var8x;
                        }

                        this.inFlight.remove(var20);
                     };
                     this.enqueue(var20, var254);
                  }
               }
            }
         }
      }
   }

   @Override
   public void onActivate() {
      String var7 = this.currentHost();
      if (!var7.equals(this.knownHost)) {
         this.archive.wipe();
         this.diskOps.clear();
         this.knownHost = var7;
      }

      this.inFlight.clear();
      this.hitChunks.clear();
      this.inside.clear();
      List var63 = List.of();
      this.suspects = var63;
      Set var64 = Set.of();
      this.comparable = var64;
      long[] var66 = new long[0];
      this.edgeKeys = var66;
      int[] var68 = new int[0];
      this.edgeFaces = var68;
      this.edgeCount = -1;
      this.edgeTimer = 0;
      this.anchor = null;
      this.knownWorld = null;
      this.crossings = 0;
      this.sweptRadius = -1;
      this.queued.set(0);
      ExecutorService[] var77 = new ExecutorService[shardCount()];
      this.pool = var77;

      for (int var5 = 0; var5 < this.pool.length; var5++) {
         ExecutorService[] var60 = this.pool;
         int shard = var5;
         ExecutorService var89 = Executors.newSingleThreadExecutor(var1x -> {
            String var13 = "player-activity-scan-" + shard;
            Thread var2x = new Thread(var1x, var13);
            var2x.setDaemon(true);
            var2x.setPriority(3);
            return var2x;
         });
         var60[var5] = var89;
      }

      if (this.saveToDisk.get()) {
         this.diskWanted = true;
         this.diskDead = false;
         if (this.mc.world != null && this.method.get() == PlayerBypassMethod.Passive) {
            this.startSaver(var7);
         }
      }

      if (this.method.get() == PlayerBypassMethod.Active) {
         this.archive.wipe();
         this.inside.clear();
         this.edgeCount = -1;
      }
   }

   @EventHandler
   private void onRender3D(Render3DEvent var1) {
      if (!this.wrongDimension()) {
         if (this.showMappedChunks.get()) {
            long[] var10 = this.edgeKeys;
            int[] var11 = this.edgeFaces;

            for (int var12 = 0; var12 < var10.length; var12++) {
               long var70 = var10[var12];
               int var93 = var11[var12];
               slab(var1, var70, COVERAGE_EDGE, COVERAGE_EDGE, ShapeMode.Lines, var93);
            }
         }

         for (ZoneState var32 : this.suspects) {
            if (var32.zone() != null) {
               ChunkBounds var72 = var32.zone();
               this.paintZone(var1, var72, ZONE_FILL, ZONE_EDGE);
            }
         }

         Set<Long> var60 = this.hitChunks;
         paint(var1, var60, HIT_FILL, HIT_EDGE);
         if (this.method.get() != PlayerBypassMethod.Passive) {
            this.drawScanRing(var1);
            return;
         }

         for (ZoneState var48 : this.suspects) {
            if (var48.sightings().size() >= 3) {
               ChunkBounds var53 = var48.flags();
               paintRect(var1, var53, CLUSTER_FILL, CLUSTER_EDGE);
               int var68 = (var53.minX() + var53.maxX()) / 2;
               int var81 = (var53.minZ() + var53.maxZ()) / 2;
               slabFaces(var1, var68, var81, CENTRE_FILL, CENTRE_EDGE, 0);
            }
         }
      }
   }

   @Override
   public void onDeactivate() {
      this.stopSaver();
      ExecutorService[] var3 = this.pool;
      this.pool = null;
      if (var3 != null) {
         ExecutorService[] var12 = var3;
         int var14 = var3.length;

         for (int var6 = 0; var6 < var14; var6++) {
            var12[var6].shutdownNow();
         }
      }

      this.queued.set(0);
   }

   @Override
   public String getInfoString() {
      return null;
   }

   private void appendOp(ShotJournal var1, JournalEntry var2) throws IOException {
      if (var2.kind() == 1) {
         long var16 = var2.key();
         int[][] var18 = var2.shot();
         var1.appendPut(var16, var18);
      } else if (var2.kind() == 2) {
         long var13 = var2.key();
         var1.appendDelete(var13);
      }
   }

   private void stopSaver() {
      Thread var3 = this.saver;
      if (var3 != null && var3.isAlive()) {
         this.halt.set(true);

         try {
            var3.join(3000L);
         } catch (InterruptedException var3x) {
            Thread.currentThread().interrupt();
         }

         if (!var3.isAlive()) {
            this.saver = null;
            return;
         }
      } else {
         this.saver = null;
      }
   }

   public static boolean isTickMark(int var0, int var1) {
      Block var8 = Block.getStateFromRawId(var0).getBlock();
      Block var11 = Block.getStateFromRawId(var1).getBlock();
      Set var4 = Set.of();
      return TICK_MARKS.getOrDefault(var8, var4).contains(var11);
   }

   private int reachOut() {
      int var11 = this.usage.get();
      int var7 = 2 * var11;
      int var6 = 32 - var7;
      return Math.max(1, var6);
   }

   private static void paintRect(Render3DEvent var0, ChunkBounds var1, Color var2, Color var3) {
      for (int var10 = var1.minX(); var10 <= var1.maxX(); var10++) {
         for (int var11 = var1.minZ(); var11 <= var1.maxZ(); var11++) {
            int var12 = 0;
            int var50 = var11 - 1;
            if (var1.holds(var10, var50)) {
               var12 = 8;
            }

            int var52 = var11 + 1;
            if (var1.holds(var10, var52)) {
               var12 |= 16;
            }

            int var44 = var10 - 1;
            if (var1.holds(var44, var11)) {
               var12 |= 32;
            }

            int var47 = var10 + 1;
            if (var1.holds(var47, var11)) {
               var12 |= 64;
            }

            slabFaces(var0, var10, var11, var2, var3, var12);
         }
      }
   }

   private void startSaver(String var1) {
      Thread var7 = this.saver;
      if (var7 == null || !var7.isAlive()) {
         this.halt.set(false);
         Thread var15 = new Thread(() -> this.runSaver(var1), "player-activity-save");
         this.saver = var15;
         var15.setDaemon(true);
         var15.start();
      }
   }

   private void paintZone(Render3DEvent var1, ChunkBounds var2, Color var3, Color var4) {
      for (int var11 = var2.minX(); var11 <= var2.maxX(); var11++) {
         for (int var12 = var2.minZ(); var12 <= var2.maxZ(); var12++) {
            if (!this.hitChunks.contains(ChunkPos.toLong(var11, var12))) {
               int var13 = 0;
               int var63 = var12 - 1;
               if (this.inZone(var2, var11, var63)) {
                  var13 = 8;
               }

               int var65 = var12 + 1;
               if (this.inZone(var2, var11, var65)) {
                  var13 |= 16;
               }

               int var59 = var11 - 1;
               if (this.inZone(var2, var59, var12)) {
                  var13 |= 32;
               }

               int var61 = var11 + 1;
               if (this.inZone(var2, var61, var12)) {
                  var13 |= 64;
               }

               slabFaces(var1, var11, var12, var3, var4, var13);
            }
         }
      }
   }

   private void persistOp(int var1, long var2, int[][] var4) {
      if (var1 != 0 && this.saveToDisk.get() && this.method.get() == PlayerBypassMethod.Passive) {
         byte var28;
         if (var1 > 0) {
            var28 = 1;
         } else {
            var28 = 2;
         }

         JournalEntry var11 = new JournalEntry(var28, var2, var4);
         if (!this.diskOps.offer(var11)) {
            this.opsDropped.set(true);
            return;
         }
      }
   }

   private void sight(ChunkPos var1) {
      ChunkBounds var19 = ChunkBounds.around(var1.x, var1.z, 12);
      long var9 = ChunkPos.toLong(var1.x, var1.z);
      ArrayList<ZoneState> var24 = new ArrayList<>();
      boolean var12 = false;

      for (ZoneState var33 : this.suspects) {
         ChunkBounds var35;
         if (var12) {
            var35 = null;
         } else {
            var35 = var33.zone().meet(var19);
         }

         if (var35 == null) {
            var24.add(var33);
         } else {
            List var150 = var33.sightings();
            ArrayList var39 = new ArrayList(var150);
            Long var119 = var9;
            var39.add(var119);

            while (var39.size() > 32) {
               var39.remove(0);
            }

            long var167 = this.fed + 1L;
            this.fed = var167;
            var24.add(suspectOf(var39, var35, var167));
            var12 = true;
         }
      }

      if (var12) {
         this.strays.clear();
      } else {
         if (!this.strays.isEmpty()
            && ChunkBounds.around(ChunkPos.getPackedX(this.strays.get(0)), ChunkPos.getPackedZ(this.strays.get(0)), 12).meet(var19) == null) {
            this.strays.clear();
         }

         this.strays.add(var9);
         if (this.strays.size() >= 2) {
            ChunkBounds var175 = var19;

            for (long var179 : this.strays) {
               ChunkBounds var84 = var175.meet(ChunkBounds.around(ChunkPos.getPackedX(var179), ChunkPos.getPackedZ(var179), 12));
               if (var84 != null) {
                  var175 = var84;
               }
            }

            ArrayList var10001 = new ArrayList<>(this.strays);
            long var171 = this.fed + 1L;
            this.fed = var171;
            var24.add(suspectOf(var10001, var175, var171));
            this.strays.clear();
         }
      }

      while (var24.size() > 6) {
         ZoneState var176 = var24.get(0);

         for (ZoneState var105 : var24) {
            if (var105.lastFed() < var176.lastFed()) {
               var176 = var105;
            }
         }

         var24.remove(var176);
      }

      List var146 = List.copyOf(var24);
      this.suspects = var146;
   }

   private static int shardCount() {
      int var7 = Runtime.getRuntime().availableProcessors() - 2;
      int var5 = Math.min(4, var7);
      return Math.max(1, var5);
   }

   private static void slabFaces(Render3DEvent var0, int var1, int var2, Color var3, Color var4, int var5) {
      double var24 = var1 * 16.0;
      double var26 = var2 * 16.0;
      double var28 = var24 + 16.0;
      double var30 = var26 + 16.0;
      int var121 = var5 | 8 | 16 | 32 | 64;
      var0.renderer.boxSides(var24, 63.0, var26, var28, 63.1, var30, var3, var121);
      int var124 = var5 | 2 | 4;
      var0.renderer.boxSides(var24, 63.0, var26, var28, 63.1, var30, var4, var124);
      var0.renderer.boxLines(var24, 63.0, var26, var28, 63.1, var30, var4, var5);
      double var10001 = var24 + 0.12;
      double var85 = var26 + 0.12;
      double var95 = var28 - 0.12;
      double var111 = var30 - 0.12;
      var0.renderer.boxLines(var10001, 63.0, var85, var95, 63.1, var111, var4, var5);
   }

   private static ZoneState suspectOf(List<Long> var0, ChunkBounds var1, long var2) {
      int var14 = Integer.MAX_VALUE;
      int var15 = Integer.MAX_VALUE;
      int var16 = Integer.MIN_VALUE;
      int var17 = Integer.MIN_VALUE;

      for (long var19 : var0) {
         int var38 = ChunkPos.getPackedX(var19);
         int var41 = ChunkPos.getPackedZ(var19);
         var14 = Math.min(var14, var38);
         var16 = Math.max(var16, var38);
         var15 = Math.min(var15, var41);
         var17 = Math.max(var17, var41);
      }

      ChunkBounds var9 = new ChunkBounds(var14, var15, var16, var17);
      return new ZoneState(var0, var1, var2, var9);
   }

   private void runSaver(String var1) {
      ShotJournal var5 = null;

      try {
         File var3 = dataFile();
         var5 = new ShotJournal(var3, var1);
         var5.deleteStaleTmp();
         if (!this.fileSessionHost.equals(var1)) {
            var5.loadOrReset(this.archive);
            this.fileSessionHost = var1;
         }

         var5.open();
         int var6 = 0;

         while (!this.halt.get()) {
            JournalEntry var7;
            try {
               TimeUnit var76 = TimeUnit.MILLISECONDS;
               var7 = this.diskOps.poll(250L, var76);
            } catch (InterruptedException var9) {
               break;
            }

            if (var7 != null) {
               do {
                  this.appendOp(var5, var7);
                  if (++var6 >= 128) {
                     var5.flush();
                     var6 = 0;
                     this.maybeCompact(var5);
                  }

                  var7 = this.diskOps.poll();
               } while (var7 != null);

               var5.flush();
               this.maybeCompact(var5);
            }
         }

         while (true) {
            JournalEntry var52 = this.diskOps.poll();
            if (var52 == null) {
               var5.flush();
               var5.compact(this.archive);
               var5.close();
               return;
            }

            this.appendOp(var5, var52);
         }
      } catch (Throwable var10) {
         this.diskDead = true;
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var8) {
            }
         }

         String var32 = String.valueOf(var10);

         try {
            this.mc.execute(() -> {
               String var7xx = "save-to-disk failed (" + var32 + "); keeping fingerprints in ram only";
               Object[] var11x = new Object[0];
               this.warning(var7xx, var11x);
            });
         } catch (Throwable var7x) {
         }
      }
   }

   private static int[][] photograph(Chunk var0) {
      ChunkSection[] var16 = var0.getSectionArray();
      int[][] var19 = new int[var16.length][];
      Reference2IntOpenHashMap var20 = new Reference2IntOpenHashMap(64);
      var20.defaultReturnValue(-1);

      for (int var7 = 6; var7 <= 23 && var7 < var16.length; var7++) {
         ChunkSection var27 = var16[var7];
         if (var27 != null && !var27.isEmpty()) {
            int[] var32 = new int[4096];
            int var10 = 0;

            for (int var11 = 0; var11 < 16; var11++) {
               for (int var12 = 0; var12 < 16; var12++) {
                  for (int var13 = 0; var13 < 16; var13++) {
                     BlockState var42 = var27.getBlockState(var13, var11, var12);
                     int var15 = var20.getInt(var42);
                     if (var15 == -1) {
                        var15 = Block.getRawIdFromState(var42);
                        var20.put(var42, var15);
                     }

                     var32[var10++] = var15;
                  }
               }
            }

            var19[var7] = var32;
         }
      }

      return var19;
   }

   private boolean inZone(ChunkBounds var1, int var2, int var3) {
      return var1.holds(var2, var3) && !this.hitChunks.contains(ChunkPos.toLong(var2, var3));
   }

   private static void paint(Render3DEvent var0, Set<Long> var1, Color var2, Color var3) {
      for (long var11 : var1) {
         int var26 = ChunkPos.getPackedX(var11);
         int var29 = ChunkPos.getPackedZ(var11);
         byte var15 = 0;
         int var70 = var29 - 1;
         Long var50 = ChunkPos.toLong(var26, var70);
         if (var1.contains(var50)) {
            var15 = 8;
         }

         Long var55 = ChunkPos.toLong(var26, var29 + 1);
         if (var1.contains(var55)) {
            var15 = (byte)(var15 | 16);
         }

         Long var61 = ChunkPos.toLong(var26 - 1, var29);
         if (var1.contains(var61)) {
            var15 = (byte)(var15 | 32);
         }

         Long var67 = ChunkPos.toLong(var26 + 1, var29);
         if (var1.contains(var67)) {
            var15 = (byte)(var15 | 64);
         }

         slabFaces(var0, var26, var29, var2, var3, var15);
      }
   }

   private static Map<Block, Set<Block>> buildTickMarks() {
      HashMap var0 = new HashMap();
      Block[] var50 = new Block[]{Blocks.KELP};
      mark(var0, Blocks.KELP_PLANT, var50);
      Block[] var52 = new Block[]{Blocks.KELP};
      mark(var0, Blocks.WATER, var52);
      Block[] var54 = new Block[]{Blocks.GRASS_BLOCK};
      mark(var0, Blocks.DIRT, var54);
      Block[] var56 = new Block[]{Blocks.AIR};
      mark(var0, Blocks.FIRE, var56);
      Block[] var58 = new Block[]{Blocks.COCOA};
      mark(var0, Blocks.COCOA, var58);
      Block[] var60 = new Block[]{Blocks.SWEET_BERRY_BUSH};
      mark(var0, Blocks.SWEET_BERRY_BUSH, var60);
      Block[] var62 = new Block[]{Blocks.BEEHIVE};
      mark(var0, Blocks.BEEHIVE, var62);
      Block[] var64 = new Block[]{Blocks.BEE_NEST};
      mark(var0, Blocks.BEE_NEST, var64);

      for (Block var24 : new Block[]{Blocks.AIR, Blocks.CAVE_AIR}) {
         Block[] var68 = new Block[]{Blocks.VINE, Blocks.SUGAR_CANE, Blocks.SNOW, Blocks.BAMBOO, Blocks.FIRE};
         mark(var0, var24, var68);
      }

      for (Block var34 : new Block[]{
         Blocks.OAK_LEAVES,
         Blocks.SPRUCE_LEAVES,
         Blocks.BIRCH_LEAVES,
         Blocks.JUNGLE_LEAVES,
         Blocks.ACACIA_LEAVES,
         Blocks.DARK_OAK_LEAVES,
         Blocks.MANGROVE_LEAVES,
         Blocks.CHERRY_LEAVES,
         Blocks.PALE_OAK_LEAVES,
         Blocks.AZALEA_LEAVES,
         Blocks.FLOWERING_AZALEA_LEAVES
      }) {
         Block[] var81 = new Block[]{Blocks.AIR};
         mark(var0, var34, var81);
      }

      return var0;
   }

   private String currentHost() {
      ServerInfo var5 = this.mc.getCurrentServerEntry();
      return var5 == null ? "singleplayer" : var5.address;
   }

   @EventHandler
   private void drawScanRing(Render3DEvent var1) {
      double var18 = this.mc.player.getX();
      double var20 = this.mc.player.getZ();
      double var86 = 144.0;
      double var27 = (Math.PI * 2) / var86;
      double var29 = var18 + 128.0;
      double var31 = var20;

      for (int var33 = 1; var33 <= 144; var33++) {
         double var34 = var27 * var33;
         double var36 = var18 + Math.cos(var34) * 128.0;
         double var38 = var20 + Math.sin(var34) * 128.0;
         var1.renderer.line(var29, 63.2, var31, var36, 63.2, var38, SCAN_RING);
         var29 = var36;
         var31 = var38;
      }
   }

   private void maybeCompact(ShotJournal var1) throws IOException {
      if (var1.size() > 50331648L) {
         var1.compact(this.archive);
      } else if (this.opsDropped.get() && this.diskOps.isEmpty()) {
         this.opsDropped.set(false);
         var1.compact(this.archive);
         return;
      }
   }

   private void unloadChunk(ChunkPos var1) {
      if (this.method.get() == PlayerBypassMethod.Active && !this.wrongDimension()) {
         long var4 = var1.toLong();
         this.inFlight.remove(var4);
         this.inside.remove(var4);
         this.archive.drop(var4);
      }
   }

   private boolean wrongDimension() {
      return this.mc.world == null || this.mc.player == null || this.mc.world.getRegistryKey() != World.OVERWORLD;
   }

   private static Set<Long> buildComparable(ChunkPos var0, int var1) {
      HashSet var2 = new HashSet();

      for (int var6 = -var1; var6 <= var1; var6++) {
         int var28 = Math.abs(var6);
         int var16 = var1 - var28;
         int var30 = 3 - var16;
         int var18 = Math.max(0, var30);
         int var20 = var1 - var18;

         for (int var10 = -var20; var10 <= var20; var10++) {
            var2.add(ChunkPos.toLong(var0.x + var10, var0.z + var6));
         }
      }

      return var2;
   }

   private void refreshEdges() {
      Set<Long> var16 = this.archive.covered();
      if (this.archive.revision() != this.edgeCount) {
         int var69 = this.archive.revision();
         this.edgeCount = var69;
         long[] var23 = new long[var16.size()];
         int[] var26 = new int[var23.length];
         int var8 = 0;

         for (long var10 : var16) {
            if (var8 == var23.length) {
               break;
            }

            int var40 = ChunkPos.getPackedX(var10);
            int var43 = ChunkPos.getPackedZ(var10);
            byte var14 = 0;
            int var101 = var43 - 1;
            if (var16.contains(ChunkPos.toLong(var40, var101))) {
               var14 = 8;
            }

            if (var16.contains(ChunkPos.toLong(var40, var43 + 1))) {
               var14 = (byte)(var14 | 16);
            }

            if (var16.contains(ChunkPos.toLong(var40 - 1, var43))) {
               var14 = (byte)(var14 | 32);
            }

            if (var16.contains(ChunkPos.toLong(var40 + 1, var43))) {
               var14 = (byte)(var14 | 64);
            }

            if (var14 != 120) {
               var23[var8] = var10;
               var26[var8] = var14;
               var8++;
            }
         }

         long[] var98 = Arrays.copyOf(var23, var8);
         this.edgeKeys = var98;
         int[] var100 = Arrays.copyOf(var26, var8);
         this.edgeFaces = var100;
      }
   }

   private void recheckNearby() {
      if (!this.archive.covered().isEmpty()) {
         ChunkPos var38 = this.mc.player.getChunkPos();
         double var12 = this.mc.player.getX();
         double var14 = this.mc.player.getZ();
         double var18 = 16384.0;
         HashSet var55 = new HashSet();

         for (int var21 = -8; var21 <= 8; var21++) {
            for (int var22 = -8; var22 <= 8; var22++) {
               int var65 = var38.x + var21;
               int var68 = var38.z + var22;
               double var25 = var65 * 16.0 + 8.0 - var12;
               double var27 = var68 * 16.0 + 8.0 - var14;
               if (!(var25 * var25 + var27 * var27 > var18)) {
                  long var29 = ChunkPos.toLong(var65, var68);
                  var55.add(var29);
                  if (!this.inside.contains(var29) && this.archive.holds(var29) && !this.inFlight.contains(var29) && this.mc.world.isChunkLoaded(var65, var68)) {
                     WorldChunk var115 = this.mc.world.getChunk(var65, var68);
                     if (var115 != null) {
                        this.inside.add(var29);
                        Runnable var167 = () -> this.recheck(var65, var68, var29, var115);
                        this.enqueue(var29, var167);
                     }
                  }
               }
            }
         }

         this.inside.retainAll(var55);
      }
   }

   public static void onChunkUnloaded(ChunkPos var0) {
      if (Modules.get() != null) {
         PlayerBypassV3 var6 = Modules.get().get(PlayerBypassV3.class);
         if (var6 != null) {
            var6.unloadChunk(var0);
            return;
         }
      }
   }
}
