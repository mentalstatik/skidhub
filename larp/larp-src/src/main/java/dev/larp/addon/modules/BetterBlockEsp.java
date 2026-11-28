package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.esp.BlockConfig;
import dev.larp.addon.esp.ChunkBlocks;
import dev.larp.addon.esp.EspBlock;
import dev.larp.addon.esp.EspBlockGroup;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrays;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadPoolExecutor.AbortPolicy;
import java.util.function.BooleanSupplier;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BlockListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.meteorclient.utils.render.color.RainbowColors;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class BetterBlockEsp extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<List<Block>> blocks;
   private final Setting<BlockConfig> defaultBlockConfig;
   private final Setting<Map<Block, BlockConfig>> blockConfigs;
   private final Setting<Double> boxScale;
   private final Setting<Double> tracerThickness;
   private final Setting<Integer> yMax;
   private final Setting<Boolean> overrideAlpha;
   private final Setting<Integer> lineAlpha;
   private final Setting<Integer> sideAlpha;
   private final Setting<Boolean> tracers;
   private final Setting<Boolean> tracerPerBlock;
   private final Long2ObjectMap<ChunkBlocks> chunks;
   private final Set<EspBlockGroup> groups;
   private final List<ChunkBlocks> painters;
   private final List<EspBlockGroup> ordered;
   private static final int SEARCH_THREADS;
   private final ThreadPoolExecutor workerThread;
   private final Set<Long> pendingSearches;
   private final Set<Long> queuedSearches;
   private final Object searchLock;
   private volatile long generation;
   private ClientWorld scanWorld;

   public BetterBlockEsp() {
      super(LarpAddon.MISC, "better-block-esp", "its like block esp but better");
      SettingGroup var40 = this.settings.getDefaultGroup();
      this.sgGeneral = var40;
      Setting var43 = this.sgGeneral.add(new Builder().name("blocks").description("placeholder").onChanged(var1x -> {
         if (this.isActive() && Utils.canUpdate()) {
            this.onActivate();
         }
      }).build());
      this.blocks = var43;
      SettingGroup var10000 = this.sgGeneral;
      meteordevelopment.meteorclient.settings.GenericSetting.Builder<BlockConfig> var10001 = (meteordevelopment.meteorclient.settings.GenericSetting.Builder<BlockConfig>)((meteordevelopment.meteorclient.settings.GenericSetting.Builder<BlockConfig>)new meteordevelopment.meteorclient.settings.GenericSetting.Builder<BlockConfig>()
            .name("default-block-config"))
         .description("defalt");
      SettingColor var7 = new SettingColor(0, 255, 200);
      SettingColor var323 = new SettingColor(0, 255, 200, 25);
      SettingColor var328 = new SettingColor(0, 255, 200, 125);
      Setting var46 = var10000.add(var10001.defaultValue(new BlockConfig(ShapeMode.Lines, var7, var323, true, var328)).build());
      this.defaultBlockConfig = var46;
      Setting var49 = this.sgGeneral
         .add(
            ((meteordevelopment.meteorclient.settings.BlockDataSetting.Builder)((meteordevelopment.meteorclient.settings.BlockDataSetting.Builder)new meteordevelopment.meteorclient.settings.BlockDataSetting.Builder()
                     .name("block-configs"))
                  .description("yep"))
               .defaultData(this.defaultBlockConfig)
               .build()
         );
      this.blockConfigs = var49;
      Setting var52 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
               .name("box-scale")
               .description("1 is full block")
               .defaultValue(0.8)
               .min(0.05)
               .max(1.0)
               .sliderRange(0.05, 1.0)
               .build()
         );
      this.boxScale = var52;
      Setting var55 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
               .name("tracer-thickness")
               .description("bigger tracer")
               .defaultValue(1.0)
               .range(0.1, 5.0)
               .sliderRange(0.1, 5.0)
               .build()
         );
      this.tracerThickness = var55;
      Setting var58 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.IntSetting.Builder()
               .name("y-max")
               .description("placeholder")
               .defaultValue(15)
               .range(-64, 319)
               .sliderRange(-64, 319)
               .onChanged(var1x -> {
                  if (this.isActive() && Utils.canUpdate()) {
                     this.onActivate();
                  }
               })
               .build()
         );
      this.yMax = var58;
      Setting var61 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.BoolSetting.Builder().name("override-alpha").description("yea").defaultValue(true).build());
      this.overrideAlpha = var61;
      var10000 = this.sgGeneral;
      meteordevelopment.meteorclient.settings.IntSetting.Builder var336 = new meteordevelopment.meteorclient.settings.IntSetting.Builder()
         .name("line-alpha")
         .description("placeholder")
         .defaultValue(255)
         .range(0, 255)
         .sliderRange(0, 255);
      Setting<Boolean> var254 = this.overrideAlpha;
      Setting var64 = var10000.add(var336.visible(var254::get).build());
      this.lineAlpha = var64;
      var10000 = this.sgGeneral;
      meteordevelopment.meteorclient.settings.IntSetting.Builder var337 = new meteordevelopment.meteorclient.settings.IntSetting.Builder()
         .name("side-alpha")
         .description("placeholder")
         .defaultValue(255)
         .range(0, 255)
         .sliderRange(0, 255);
      Setting<Boolean> var265 = this.overrideAlpha;
      Setting var67 = var10000.add(var337.visible(var265::get).build());
      this.sideAlpha = var67;
      Setting var70 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.BoolSetting.Builder().name("tracers").description("idk bro").defaultValue(false).build());
      this.tracers = var70;
      var10000 = this.sgGeneral;
      meteordevelopment.meteorclient.settings.BoolSetting.Builder var338 = new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
         .name("tracer-per-block")
         .description("aura")
         .defaultValue(false);
      Setting<Boolean> var280 = this.tracers;
      Setting var73 = var10000.add(var338.visible(var280::get).build());
      this.tracerPerBlock = var73;
      Long2ObjectOpenHashMap var74 = new Long2ObjectOpenHashMap();
      this.chunks = var74;
      ReferenceOpenHashSet var75 = new ReferenceOpenHashSet();
      this.groups = var75;
      ArrayList var76 = new ArrayList();
      this.painters = var76;
      ArrayList var77 = new ArrayList();
      this.ordered = var77;
      TimeUnit var324 = TimeUnit.MILLISECONDS;
      ArrayBlockingQueue var326 = new ArrayBlockingQueue(1024);
      AbortPolicy var332 = new AbortPolicy();
      ThreadPoolExecutor var78 = new ThreadPoolExecutor(SEARCH_THREADS, SEARCH_THREADS, 0L, var324, var326, var0 -> {
         Thread var1x = new Thread(var0, "better-block-esp-search");
         var1x.setDaemon(true);
         return var1x;
      }, var332);
      this.workerThread = var78;
      LinkedHashSet var79 = new LinkedHashSet();
      this.pendingSearches = var79;
      HashSet var80 = new HashSet();
      this.queuedSearches = var80;
      Object var81 = new Object();
      this.searchLock = var81;
      RainbowColors.register(this::onTickRainbow);
   }

   public EspBlock getBlock(int var1, int var2, int var3) {
      ChunkBlocks var11 = this.chunks.get(ChunkPos.toLong(var1 >> 4, var3 >> 4));
      return var11 == null ? null : var11.get(var1, var2, var3);
   }

   @EventHandler
   private void onLeave(GameLeftEvent var1) {
      this.onDeactivate();
   }

   @EventHandler
   private void onChunkData(ChunkDataEvent var1) {
      WorldChunk var4 = var1.chunk();
      this.searchChunk(var4);
   }

   private void onTickRainbow() {
      if (this.isActive()) {
         this.defaultBlockConfig.get().tickRainbow();
         Iterator var14 = this.blockConfigs.get().values().iterator();

         while (var14.hasNext()) {
            ((BlockConfig)var14.next()).tickRainbow();
         }
      }
   }

   public BlockConfig getBlockData(Block var1) {
      BlockConfig var9 = this.blockConfigs.get().get(var1);
      return var9 == null ? this.defaultBlockConfig.get() : var9;
   }

   @EventHandler
   private void onBlockUpdate(BlockUpdateEvent var1) {
      if (var1.pos.getY() <= this.yMax.get()
         && this.mc.world != null
         && (this.blocks.get().contains(var1.newState.getBlock()) || this.blocks.get().contains(var1.oldState.getBlock()))) {
         Object var24 = this.searchLock;
         synchronized (var24) {
            this.pendingSearches.add(ChunkPos.toLong(var1.pos.getX() >> 4, var1.pos.getZ() >> 4));
         }
      }
   }

   public void removeGroup(EspBlockGroup var1) {
      Long2ObjectMap var5 = this.chunks;
      synchronized (var5) {
         this.groups.remove(var1);
      }
   }

   private void searchChunk(Chunk var1) {
      if (var1 != null && this.mc.world != null) {
         Object var9 = this.searchLock;
         synchronized (var9) {
            this.pendingSearches.add(var1.getPos().toLong());
         }
      }
   }

   @Override
   public void onActivate() {
      this.onDeactivate();
      this.scanWorld = this.mc.world;
      if (Utils.canUpdate()) {
         for (Chunk var14 : Utils.chunks()) {
            this.searchChunk(var14);
         }

         this.admitSearches();
      }
   }

   public EspBlockGroup newGroup(Block var1) {
      Long2ObjectMap var7 = this.chunks;
      synchronized (var7) {
         EspBlockGroup var8 = new EspBlockGroup(var1);
         this.groups.add(var8);
         return var8;
      }
   }

   @EventHandler
   private void onPostTick(Post var1) {
      if (this.scanWorld != this.mc.world) {
         this.onActivate();
      }

      if (Utils.canUpdate()) {
         this.admitSearches();
         Long2ObjectMap var13 = this.chunks;
         synchronized (var13) {
            ObjectIterator var17 = this.chunks.values().iterator();

            while (var17.hasNext()) {
               ChunkBlocks var26 = (ChunkBlocks)var17.next();
               if (var26.shouldBeDeleted()) {
                  var17.remove();
                  var26.detach();
               }
            }
         }
      }
   }

   @Override
   public void onDeactivate() {
      Long2ObjectMap var7 = this.chunks;
      synchronized (var7) {
         long var37 = this.generation + 1L;
         this.generation = var37;
         this.chunks.clear();
         this.groups.clear();
         this.painters.clear();
         this.ordered.clear();
      }

      Object var19 = this.searchLock;
      synchronized (var19) {
         this.pendingSearches.clear();
         this.queuedSearches.clear();
         this.workerThread.getQueue().clear();
      }

      this.scanWorld = null;
   }

   @Override
   public String getInfoString() {
      return null;
   }

   public int lineAlpha() {
      return this.lineAlpha.get();
   }

   public boolean hiddenByY(int var1) {
      int var8 = this.yMax.get();
      return var1 > var8;
   }

   public double boxScale() {
      return this.boxScale.get();
   }

   private static int distanceSq(long var0, ChunkPos var2) {
      int var10 = ChunkPos.getPackedX(var0) - var2.x;
      int var14 = ChunkPos.getPackedZ(var0) - var2.z;
      return var10 * var10 + var14 * var14;
   }

   public int sideAlpha() {
      return this.sideAlpha.get();
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      if (Utils.canUpdate() && this.scanWorld == this.mc.world) {
         Long2ObjectMap var12 = this.chunks;
         synchronized (var12) {
            this.painters.clear();
            this.painters.addAll(this.chunks.values());
            Vec3d var22 = this.mc.gameRenderer.getCamera().getCameraPos();
            this.painters.sort((var1x, var2x) -> Double.compare(var2x.distanceSq(var22), var1x.distanceSq(var22)));
            Iterator var27 = this.painters.iterator();

            while (var27.hasNext()) {
               ((ChunkBlocks)var27.next()).render(var1);
            }

            if (this.tracers.get()) {
               this.ordered.clear();
               this.ordered.addAll(this.groups);
               this.ordered.sort((var1x, var2x) -> Double.compare(var2x.distanceSq(var22), var1x.distanceSq(var22)));
               Iterator var51 = this.ordered.iterator();

               while (var51.hasNext()) {
                  ((EspBlockGroup)var51.next()).render(var1);
               }
            }
         }
      }
   }

   public boolean tracerPerBlock() {
      return this.tracerPerBlock.get();
   }

   private void updateBorder(int var1, int var2, int var3, boolean var4) {
      ChunkBlocks var13 = this.chunks.get(ChunkPos.toLong(var1, var2));
      if (var13 != null && var13.blocks != null) {
         for (EspBlock var25 : var13.blocks.values()) {
            int var28;
            if (var4) {
               var28 = var25.x;
            } else {
               var28 = var25.z;
            }

            if ((var28 & 15) == var3) {
               var25.update();
            }
         }
      }
   }

   public boolean tracerBlockedByY(double var1) {
      double var12 = this.yMax.get().intValue();
      return var1 > var12;
   }

   private void admitSearches() {
      if (Utils.canUpdate()) {
         ClientWorld var8 = this.mc.world;
         long var9 = this.generation;
         int var36 = this.yMax.get();
         ChunkPos var40 = this.mc.player.getChunkPos();
         int var42 = Utils.getRenderDistance() + 1;
         Object var44 = this.searchLock;
         synchronized (var44) {
            if (!this.pendingSearches.isEmpty()) {
               long[] var51 = new long[this.pendingSearches.size()];
               int var16 = 0;
               Iterator var55 = this.pendingSearches.iterator();

               while (var55.hasNext()) {
                  long var18 = (Long)var55.next();
                  if (!this.queuedSearches.contains(var18)) {
                     int var10000 = ChunkPos.getPackedX(var18) - var40.x;
                     int var73 = ChunkPos.getPackedZ(var18) - var40.z;
                     if (Math.abs(var10000) <= var42 && Math.abs(var73) <= var42) {
                        var51[var16++] = var18;
                     } else {
                        var55.remove();
                     }
                  }
               }

               if (var16 != 0) {
                  LongArrays.quickSort(var51, 0, var16, (var1x, var3) -> Integer.compare(distanceSq(var1x, var40), distanceSq(var3, var40)));
                  Collection var145 = this.blocks.get();
                  ReferenceOpenHashSet var86 = new ReferenceOpenHashSet(var145);

                  for (int var155 = 0; var155 < var16; var155++) {
                     long var20 = var51[var155];
                     WorldChunk var94 = var8.getChunkManager().getWorldChunk(ChunkPos.getPackedX(var20), ChunkPos.getPackedZ(var20), false);
                     if (var94 == null) {
                        this.pendingSearches.remove(var20);
                     } else {
                        this.queuedSearches.add(var20);

                        try {
                           this.submitSearch(var94, var8, var9, var86, var36);
                           this.pendingSearches.remove(var20);
                        } catch (RejectedExecutionException var20x) {
                           this.queuedSearches.remove(var20);
                           break;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean overrideAlpha() {
      return this.overrideAlpha.get();
   }

   public double tracerThickness() {
      return this.tracerThickness.get();
   }

   private void submitSearch(Chunk var1, ClientWorld var2, long var3, Set<Block> var5, int var6) {
      long var10000 = var1.getPos().toLong();
      ThreadPoolExecutor var23 = this.workerThread;
      Runnable var24 = () -> {
         label98: {
            label99: {
               try {
                  BooleanSupplier var167 = () -> this.generation != var3;
                  ChunkBlocks var24x = ChunkBlocks.searchChunk(var1, var5, var6, var167);
                  if (var24x == null) {
                     break label98;
                  }

                  Long2ObjectMap var40 = this.chunks;
                  synchronized (var40) {
                     if (this.generation == var3 && this.mc.world == var2) {
                        ChunkBlocks var51 = this.chunks.remove(var10000);
                        if (var51 != null) {
                           var51.detach();
                        }

                        if (var24x.size() != 0) {
                           this.chunks.put(var10000, var24x);
                           var24x.update();
                        }

                        int var121 = var1.getPos().x - 1;
                        int var148 = var1.getPos().z;
                        this.updateBorder(var121, var148, 15, true);
                        int var125 = var1.getPos().x + 1;
                        int var152 = var1.getPos().z;
                        this.updateBorder(var125, var152, 0, true);
                        int var128 = var1.getPos().x;
                        int var156 = var1.getPos().z - 1;
                        this.updateBorder(var128, var156, 15, false);
                        int var131 = var1.getPos().x;
                        int var160 = var1.getPos().z + 1;
                        this.updateBorder(var131, var160, 0, false);
                        break label99;
                     }
                  }
               } catch (Throwable var32) {
                  Object var80 = this.searchLock;
                  synchronized (var80) {
                     if (this.generation == var3) {
                        this.queuedSearches.remove(var10000);
                     }
                  }

                  throw var32;
               }

               Object var98 = this.searchLock;
               synchronized (var98) {
                  if (this.generation == var3) {
                     this.queuedSearches.remove(var10000);
                  }

                  return;
               }
            }

            Object var66 = this.searchLock;
            synchronized (var66) {
               if (this.generation == var3) {
                  this.queuedSearches.remove(var10000);
               }

               return;
            }
         }

         Object var27 = this.searchLock;
         synchronized (var27) {
            if (this.generation == var3) {
               this.queuedSearches.remove(var10000);
            }
         }
      };
      var23.execute(var24);
   }

   static {
      int var50 = Runtime.getRuntime().availableProcessors() / 2;
      int var38 = Math.min(6, var50);
      SEARCH_THREADS = Math.max(2, var38);
   }
}
