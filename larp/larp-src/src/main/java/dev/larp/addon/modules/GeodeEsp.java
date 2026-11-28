package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.geode.Geode;
import dev.larp.addon.geode.GeodePredictTask;
import dev.larp.addon.geode.GeodeResult;
import dev.larp.addon.geode.GeodeResults;
import dev.larp.addon.geode.GeodeScanTask;
import dev.larp.addon.geode.GeodeSimulator;
import dev.larp.addon.scan.AmethystChunkData;
import dev.larp.addon.scan.ConfirmedSets;
import dev.larp.addon.util.StepBudget;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongListIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;

public class GeodeEsp extends Module {
   private static final SettingColor AMETHYST = new SettingColor(200, 30, 255, 60);
   private static final SettingColor MISSING = new SettingColor(255, 40, 40, 60);
   private final SettingGroup sgGeneral;
   public final Setting<Boolean> seedSim;
   private final LongLinkedOpenHashSet scans;
   private final LongLinkedOpenHashSet refreshes;
   private final LongLinkedOpenHashSet simulations;
   private final LongSet simulated;
   private final LongSet tracked;
   public final Long2ObjectMap<AmethystChunkData> chunks;
   public final Long2ObjectMap<Geode> predicted;
   private final Long2ObjectMap<ConfirmedSets> draw;
   private final LongArrayFIFOQueue maintenance;
   private final ConcurrentLinkedQueue<GeodeResults> completed;
   private final StepBudget budget;
   private ExecutorService worker;
   public ClientWorld world;
   private GeodeSimulator sim;
   private boolean simFailed;
   private boolean simulationBusy;
   private long busyGeneration;
   private long generation;
   private int discoverTimer;
   private GeodeScanTask scan;
   private GeodePredictTask refresh;
   private boolean nextScan;

   public GeodeEsp() {
      super(LarpAddon.MISC, "geode-esp", "esp for geode amethyst, checked against the world seed");
      SettingGroup var23 = this.settings.getDefaultGroup();
      this.sgGeneral = var23;
      Setting var26 = this.sgGeneral
         .add(
            new Builder()
               .name("seed-sim")
               .description("check amethyst against the geode worldgen, and show the blocks that are missing")
               .defaultValue(false)
               .onChanged(this::onSeedSimChanged)
               .build()
         );
      this.seedSim = var26;
      LongLinkedOpenHashSet var27 = new LongLinkedOpenHashSet();
      this.scans = var27;
      LongLinkedOpenHashSet var28 = new LongLinkedOpenHashSet();
      this.refreshes = var28;
      LongLinkedOpenHashSet var29 = new LongLinkedOpenHashSet();
      this.simulations = var29;
      LongOpenHashSet var30 = new LongOpenHashSet();
      this.simulated = var30;
      LongOpenHashSet var31 = new LongOpenHashSet();
      this.tracked = var31;
      Long2ObjectOpenHashMap var32 = new Long2ObjectOpenHashMap();
      this.chunks = var32;
      Long2ObjectOpenHashMap var33 = new Long2ObjectOpenHashMap();
      this.predicted = var33;
      Long2ObjectOpenHashMap var34 = new Long2ObjectOpenHashMap();
      this.draw = var34;
      LongArrayFIFOQueue var35 = new LongArrayFIFOQueue();
      this.maintenance = var35;
      ConcurrentLinkedQueue var36 = new ConcurrentLinkedQueue();
      this.completed = var36;
      StepBudget var37 = new StepBudget();
      this.budget = var37;
      this.busyGeneration = -1L;
   }

   public static long column(long var0) {
      return column(BlockPos.unpackLongX(var0), BlockPos.unpackLongZ(var0));
   }

   private static long column(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   private Chunk loaded(long var1) {
      if (this.world != null && !this.outOfRange(var1)) {
         int var14 = ChunkPos.getPackedX(var1);
         int var17 = ChunkPos.getPackedZ(var1);
         return this.world.isChunkLoaded(var14, var17) ? this.world.getChunk(var14, var17) : null;
      } else {
         return null;
      }
   }

   private void dirtyPredictedAround(long var1) {
      int var13 = ChunkPos.getPackedX(var1);
      int var16 = ChunkPos.getPackedZ(var1);

      for (int var9 = -2; var9 <= 2; var9++) {
         for (int var10 = -2; var10 <= 2; var10++) {
            long var11 = ChunkPos.toLong(var13 + var9, var16 + var10);
            if (this.chunks.containsKey(var11)) {
               this.refreshes.add(var11);
            }
         }
      }
   }

   private void prune() {
      int var52 = this.maintenance.size();

      for (int var3 = Math.min(32, var52); var3 > 0; var3--) {
         long var4 = this.maintenance.dequeueLong();
         AmethystChunkData var17 = this.chunks.get(var4);
         Chunk var19 = this.loaded(var4);
         if (var19 == null || var17 != null && var19 != var17.chunk()) {
            this.tracked.remove(var4);
            this.chunks.remove(var4);
            this.draw.remove(var4);
            this.scans.remove(var4);
            this.refreshes.remove(var4);
            this.simulations.remove(var4);
            this.simulated.remove(var4);
            if (this.predicted.remove(var4) != null) {
               this.dirtyPredictedAround(var4);
            }

            this.dirtyAround(var4);
         } else {
            this.maintenance.enqueue(var4);
         }
      }
   }

   @EventHandler
   private void onChunkData(ChunkDataEvent var1) {
      if (this.world != this.mc.world) {
         this.resetWorld(this.mc.world);
      }

      long var6 = var1.chunk().getPos().toLong();
      if (!this.outOfRange(var6)) {
         this.track(var6);
         this.scans.add(var6);
         if (this.scan != null && this.scan.key == var6) {
            this.scan = null;
         }

         if (this.seedSim.get() && !this.simulated.contains(var6)) {
            this.simulations.add(var6);
            return;
         }
      }
   }

   @EventHandler
   private void onBlockUpdate(BlockUpdateEvent var1) {
      if (this.world != null && this.world == this.mc.world) {
         long var5 = ChunkPos.toLong(var1.pos.getX() >> 4, var1.pos.getZ() >> 4);
         if (this.outOfRange(var5)) {
            return;
         }

         if (isAmethyst(var1.oldState) != isAmethyst(var1.newState) || isCalcite(var1.oldState) != isCalcite(var1.newState)) {
            this.track(var5);
            this.scans.add(var5);
            if (this.scan != null && this.scan.key == var5) {
               this.scan = null;
            }
         }

         if (this.seedSim.get()) {
            this.dirtyAround(var5);
            return;
         }
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.world != this.mc.world) {
         this.resetWorld(this.mc.world);
      }

      if (this.world != null && this.mc.player != null) {
         int var58 = this.discoverTimer + 1;
         this.discoverTimer = var58;
         if (var58 >= 20) {
            this.discoverTimer = 0;
            this.discoverChunks();
         }

         this.prune();
         this.acceptPrediction();
         if (this.seedSim.get() && this.sim == null && !this.simFailed) {
            try {
               GeodeSimulator var63 = GeodeSimulator.build(6608149111735331168L);
               this.sim = var63;
            } catch (Throwable var71) {
               this.simFailed = true;
               Object[] var72 = new Object[]{var71};
               this.warning("could not build the geode sim: %s", var72);
            }
         }

         this.startPrediction();
         this.budget.start();

         while (this.budget.allow()) {
            boolean var69;
            if (!this.nextScan) {
               var69 = true;
            } else {
               var69 = false;
            }

            this.nextScan = var69;
            boolean var40;
            if (this.nextScan) {
               var40 = this.scanStep();
            } else {
               var40 = this.refreshStep();
            }

            boolean var7 = var40;
            if (!var40) {
               boolean var45;
               if (this.nextScan) {
                  var45 = this.refreshStep();
               } else {
                  var45 = this.scanStep();
               }

               var7 = var45;
            }

            if (!var7) {
               return;
            }
         }
      }
   }

   @Override
   public void onActivate() {
      this.simulationBusy = false;
      this.busyGeneration = -1L;
      ExecutorService var9 = Executors.newSingleThreadExecutor(var0 -> {
         Thread var1x = new Thread(var0, "GeodeEsp-Worker");
         var1x.setDaemon(true);
         return var1x;
      });
      this.worker = var9;
      this.resetWorld(this.mc.world);
   }

   private void track(long var1) {
      if (this.tracked.add(var1)) {
         this.maintenance.enqueue(var1);
      }
   }

   private static void drawBlock(Render3DEvent var0, long var1, SettingColor var3) {
      double var21 = BlockPos.unpackLongX(var1);
      double var23 = BlockPos.unpackLongY(var1);
      double var25 = BlockPos.unpackLongZ(var1);
      var0.renderer.boxSides(var21, var23, var25, var21 + 1.0, var23 + 1.0, var25 + 1.0, var3, 0);
   }

   @Override
   public void onDeactivate() {
      if (this.worker != null) {
         this.worker.shutdownNow();
      }

      this.worker = null;
      this.resetWorld(null);
   }

   @Override
   public String getInfoString() {
      return null;
   }

   public static boolean isAmethyst(BlockState var0) {
      return var0.isOf(Blocks.AMETHYST_BLOCK) || var0.isOf(Blocks.BUDDING_AMETHYST);
   }

   public static boolean isCalcite(BlockState var0) {
      return var0.isOf(Blocks.CALCITE);
   }

   private boolean outOfRange(long var1) {
      if (this.mc.player == null) {
         return true;
      } else {
         int var14 = Utils.getRenderDistance() + 1;
         int var10000 = ChunkPos.getPackedX(var1);
         int var20 = ChunkPos.getPackedZ(var1);
         int var32 = this.mc.player.getBlockPos().getZ() >> 4;
         return Math.abs(var10000 - (this.mc.player.getBlockPos().getX() >> 4)) > var14 || Math.abs(var20 - var32) > var14;
      }
   }

   private void resetWorld(ClientWorld var1) {
      long var32 = this.generation + 1L;
      this.generation = var32;
      this.world = var1;
      this.scans.clear();
      this.refreshes.clear();
      this.simulations.clear();
      this.simulated.clear();
      this.tracked.clear();
      this.chunks.clear();
      this.predicted.clear();
      this.draw.clear();
      this.maintenance.clear();
      this.scan = null;
      this.refresh = null;
      this.discoverTimer = 0;
      if (this.world != null) {
         this.discoverChunks();
      }
   }

   private boolean scanStep() {
      if (this.scan == null) {
         if (this.scans.isEmpty()) {
            return false;
         }

         long var68 = this.scans.removeFirstLong();
         Chunk var38 = this.loaded(var68);
         if (var38 != null) {
            GeodeScanTask var56 = new GeodeScanTask(var68, var38);
            this.scan = var56;
            return true;
         }
      } else {
         long var43 = this.scan.key;
         if (this.loaded(var43) != this.scan.chunk) {
            this.scan = null;
         } else if (this.scan.step()) {
            long var8 = this.scan.key;
            this.chunks.put(var8, new AmethystChunkData(this.scan.chunk, this.scan.amethyst, this.scan.calcite, this.scan.columns));
            this.dirtyAround(var8);
            this.scan = null;
            return true;
         }
      }

      return true;
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      if (this.world != null && this.world == this.mc.world && this.mc.player != null) {
         for (Entry var24 : this.draw.long2ObjectEntrySet()) {
            long var61 = var24.getLongKey();
            if (this.loaded(var61) != null) {
               LongIterator var31 = ((ConfirmedSets)var24.getValue()).purple().iterator();

               while (var31.hasNext()) {
                  long var65 = var31.next();
                  drawBlock(var1, var65, AMETHYST);
               }

               if (this.seedSim.get()) {
                  LongIterator var43 = ((ConfirmedSets)var24.getValue()).red().iterator();

                  while (var43.hasNext()) {
                     long var63 = var43.next();
                     drawBlock(var1, var63, MISSING);
                  }
               }
            }
         }
      }
   }

   private static void clearMissing(Long2ObjectMap<ConfirmedSets> var0) {
      ObjectIterator var9 = var0.long2ObjectEntrySet().iterator();

      while (var9.hasNext()) {
         Entry var14 = (Entry)var9.next();
         ConfirmedSets var17 = (ConfirmedSets)var14.getValue();
         if (!var17.red().isEmpty()) {
            if (var17.purple().isEmpty()) {
               var9.remove();
            } else {
               LongSet var27 = var17.purple();
               LongSet var4 = LongSet.of();
               var14.setValue(new ConfirmedSets(var27, var4));
            }
         }
      }
   }

   private void dirtyAround(long var1) {
      int var13 = ChunkPos.getPackedX(var1);
      int var16 = ChunkPos.getPackedZ(var1);

      for (int var9 = -1; var9 <= 1; var9++) {
         for (int var10 = -1; var10 <= 1; var10++) {
            long var11 = ChunkPos.toLong(var13 + var9, var16 + var10);
            if (this.chunks.containsKey(var11)) {
               this.refreshes.add(var11);
            }
         }
      }
   }

   private void discoverChunks() {
      for (Chunk var16 : Utils.chunks()) {
         long var8 = var16.getPos().toLong();
         if (!this.outOfRange(var8)) {
            this.track(var8);
            AmethystChunkData var27 = this.chunks.get(var8);
            if ((var27 == null || var27.chunk() != var16) && (this.scan == null || this.scan.key != var8 || this.scan.chunk != var16)) {
               this.scans.add(var8);
            }

            if (this.seedSim.get() && !this.simulated.contains(var8)) {
               this.simulations.add(var8);
            }
         }
      }
   }

   public boolean nearCalcite(long var1, boolean var3) {
      int var22 = BlockPos.unpackLongX(var1);
      int var25 = BlockPos.unpackLongY(var1);
      int var28 = BlockPos.unpackLongZ(var1);
      long var12 = 0L;
      boolean var14 = false;
      AmethystChunkData var15 = null;

      for (int var16 = -3; var16 <= 3; var16++) {
         for (int var17 = -3; var17 <= 3; var17++) {
            int var38 = var22 + var16;
            int var40 = var28 + var17;
            long var20 = ChunkPos.toLong(var38 >> 4, var40 >> 4);
            if (!var14 || var20 != var12) {
               var15 = this.chunks.get(var20);
               if (var15 != null && this.loaded(var20) != var15.chunk()) {
                  var15 = null;
               }

               var12 = var20;
               var14 = true;
            }

            if (var15 != null) {
               if (var3) {
                  if (var15.calcite().contains(BlockPos.asLong(var38, var25, var40))) {
                     return true;
                  }
               } else if (var15.columns().contains(column(var38, var40))) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void acceptPrediction() {
      label34:
      while (true) {
         GeodeResults var9 = this.completed.poll();
         if (var9 != null) {
            if (var9.generation() == this.busyGeneration) {
               this.simulationBusy = false;
            }

            if (var9.generation() != this.generation || !this.seedSim.get()) {
               continue;
            }

            Iterator var26 = var9.results().iterator();

            while (true) {
               if (!var26.hasNext()) {
                  continue label34;
               }

               GeodeResult var31 = (GeodeResult)var26.next();
               long var47 = var31.key();
               if (this.loaded(var47) != null) {
                  this.simulated.add(var31.key());
                  if (var31.failure() == null && var31.geode() != null) {
                     this.predicted.put(var31.key(), var31.geode());
                     long var56 = var31.key();
                     this.dirtyPredictedAround(var56);
                  }
               }
            }
         }

         return;
      }
   }

   private void onSeedSimChanged(boolean var1) {
      if (this.isActive()) {
         long var39 = this.generation + 1L;
         this.generation = var39;
         this.simulations.clear();
         this.simulated.clear();
         this.predicted.clear();
         clearMissing(this.draw);
         this.refresh = null;
         LongIterator var22 = this.chunks.keySet().iterator();

         while (var22.hasNext()) {
            long var6 = var22.next();
            this.refreshes.add(var6);
            if (var1) {
               this.simulations.add(var6);
            }
         }
      }
   }

   private boolean refreshStep() {
      if (this.refresh == null) {
         if (this.refreshes.isEmpty()) {
            return false;
         }

         long var6 = this.refreshes.removeFirstLong();
         AmethystChunkData var47 = this.chunks.get(var6);
         if (this.loaded(var6) != null && var47 != null) {
            if (!this.seedSim.get() && var47.amethyst().isEmpty()) {
               this.draw.remove(var6);
               return true;
            }

            GeodePredictTask var87 = new GeodePredictTask(this, var6);
            this.refresh = var87;
            return true;
         }
      } else {
         long var65 = this.refresh.key;
         if (this.loaded(var65) == null) {
            this.draw.remove(this.refresh.key);
            this.refresh = null;
         } else if (this.refresh.step()) {
            if (this.refresh.purple.isEmpty() && this.refresh.red.isEmpty()) {
               this.draw.remove(this.refresh.key);
            } else {
               this.draw.put(this.refresh.key, new ConfirmedSets(this.refresh.purple, this.refresh.red));
            }

            this.refresh = null;
            return true;
         }
      }

      return true;
   }

   private void startPrediction() {
      if (this.seedSim.get() && this.sim != null && !this.simulationBusy && this.worker != null) {
         LongArrayList var21 = new LongArrayList(32);

         for (int var7 = 0; var7 < 32 && !this.simulations.isEmpty(); var7++) {
            long var8 = this.simulations.removeFirstLong();
            if (!this.simulated.contains(var8) && this.loaded(var8) != null) {
               var21.add(var8);
            }
         }

         if (!var21.isEmpty()) {
            this.simulationBusy = true;
            long var62 = this.generation;
            this.busyGeneration = var62;
            GeodeSimulator var10 = this.sim;
            this.worker.execute(() -> {
               int var45 = var21.size();
               ArrayList var5x = new ArrayList(var45);
               LongListIterator var19 = var21.iterator();

               while (var19.hasNext()) {
                  long var13 = var19.next();
                  if (Thread.currentThread().isInterrupted()) {
                     break;
                  }

                  Geode var15 = null;
                  Throwable var16 = null;

                  try {
                     int var43 = ChunkPos.getPackedX(var13);
                     int var48 = ChunkPos.getPackedZ(var13);
                     var15 = var10.simulate(var43, var48);
                  } catch (Throwable var14) {
                     var16 = var14;
                  }

                  var5x.add(new GeodeResult(var13, var15, var16));
               }

               this.completed.add(new GeodeResults(var62, var5x));
            });
         }
      }
   }
}
