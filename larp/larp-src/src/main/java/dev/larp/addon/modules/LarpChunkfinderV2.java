package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.toast.ChunkFoundToastV2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class LarpChunkfinderV2 extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> tracer;
   private final Setting<Boolean> toast;
   private final Setting<Integer> sensitivity;
   public static final ItemStack HEAD = new ItemStack(Items.PLAYER_HEAD);
   private final Set<ChunkPos> foundChunks;
   private final AtomicBoolean scanning;
   private ExecutorService executor;
   private long lastFullScanTime;
   private long lastMarkTime;
   private long outOfRangeSince;
   private static final double OUTLINE_STEP = 0.12;
   private static final double SLAB = 0.1;
   private static final Color OUTER_FILL = new Color(30, 70, 200, 70);
   private static final Color OUTER_EDGE = new Color(30, 70, 200, 255);
   private static final Color INNER_FILL = new Color(110, 170, 255, 130);
   private static final Color INNER_EDGE = new Color(110, 170, 255, 255);

   public LarpChunkfinderV2() {
      super(LarpAddon.BASEFINDING, "larp-chunkfinder-v2", "improved chunkfinder");
      SettingGroup var18 = this.settings.getDefaultGroup();
      this.sgGeneral = var18;
      Setting var21 = this.sgGeneral.add(new Builder().name("tracer").description("tracer").defaultValue(false).build());
      this.tracer = var21;
      Setting var24 = this.sgGeneral.add(new Builder().name("toast").description("toast").defaultValue(false).build());
      this.toast = var24;
      Setting var27 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.IntSetting.Builder()
               .name("sensitivity")
               .description("more = more score needed to show chunk")
               .defaultValue(1)
               .min(1)
               .max(3)
               .sliderRange(1, 3)
               .build()
         );
      this.sensitivity = var27;
      KeySetView var28 = ConcurrentHashMap.newKeySet();
      this.foundChunks = var28;
      AtomicBoolean var29 = new AtomicBoolean(false);
      this.scanning = var29;
      this.lastFullScanTime = 0L;
      this.lastMarkTime = 0L;
      this.outOfRangeSince = 0L;
   }

   private static ChunkPos offset(ChunkPos var0) {
      int var7 = var0.x + ((var0.x & 3) - 1);
      int var13 = var0.z + ((var0.z & 3) - 1);
      return new ChunkPos(var7, var13);
   }

   private boolean inRange(ChunkPos var1) {
      if (this.mc.world != null && this.mc.player != null) {
         ChunkPos var14 = this.mc.player.getChunkPos();
         return this.mc.world.isChunkLoaded(var1.x, var1.z)
            && Math.max(Math.abs(var1.x - var14.x), Math.abs(var1.z - var14.z)) <= this.mc.options.getViewDistance().getValue();
      } else {
         return false;
      }
   }

   private static void slab(Render3DEvent var0, double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14) {
      var0.renderer.boxSides(var1, var3, var5, var7, var9, var11, var13, 120);
      var0.renderer.boxSides(var1, var3, var5, var7, var9, var11, var14, 6);
      var0.renderer.boxLines(var1, var3, var5, var7, var9, var11, var14, 0);
      double var10001 = var1 + 0.12;
      double var59 = var5 + 0.12;
      double var69 = var7 - 0.12;
      double var85 = var11 - 0.12;
      var0.renderer.boxLines(var10001, var3, var59, var69, var9, var85, var14, 0);
   }

   private ExecutorService getOrCreateExecutor(String var1) {
      if (this.executor == null || this.executor.isShutdown()) {
         ExecutorService var12 = Executors.newSingleThreadExecutor(var1xx -> {
            Thread var2x = new Thread(var1xx, var1);
            var2x.setDaemon(true);
            return var2x;
         });
         this.executor = var12;
      }

      return this.executor;
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.mc.world != null && this.mc.player != null) {
         long var6 = System.currentTimeMillis();
         if (!this.foundChunks.isEmpty()) {
            if (this.foundChunks.stream().anyMatch(this::inRange)) {
               this.outOfRangeSince = 0L;
               return;
            }

            if (this.outOfRangeSince == 0L) {
               this.outOfRangeSince = var6;
            } else if (var6 - this.outOfRangeSince >= 10000L) {
               this.foundChunks.clear();
               this.outOfRangeSince = 0L;
            }
         }

         if (var6 - this.lastFullScanTime >= 10000L && this.scanning.compareAndSet(false, true)) {
            this.lastFullScanTime = var6;
            this.fullScan();
            return;
         }
      }
   }

   @Override
   public void onActivate() {
      this.foundChunks.clear();
      this.lastFullScanTime = 0L;
      this.scanning.set(false);
   }

   @EventHandler
   private void onRender3D(Render3DEvent var1) {
      if (this.mc.world != null && !this.foundChunks.isEmpty()) {
         boolean var48;
         if (this.tracer.get() && RenderUtils.center != null) {
            var48 = true;
         } else {
            var48 = false;
         }

         boolean var18 = var48;

         for (ChunkPos var56 : this.foundChunks) {
            if (this.inRange(var56)) {
               double var21 = var56.x * 16.0;
               double var23 = var56.z * 16.0;
               double var25 = var21 - 16.0;
               double var27 = var23 - 16.0;
               double var29 = var21 + 32.0;
               double var10000 = var23 + 32.0;
               double var139 = 63.1;
               slab(var1, var25, 63.0, var27, var29, var139, var10000, OUTER_FILL, OUTER_EDGE);
               double var35 = 63.120000000000005;
               double var133 = var21 + 16.0;
               double var145 = var35 + 0.1;
               double var157 = var23 + 16.0;
               slab(var1, var21, var35, var23, var133, var145, var157, INNER_FILL, INNER_EDGE);
               if (var18) {
                  var1.renderer.line(RenderUtils.center.x, RenderUtils.center.y, RenderUtils.center.z, var21 + 8.0, var35, var23 + 8.0, INNER_EDGE);
               }
            }
         }
      }
   }

   @Override
   public void onDeactivate() {
      this.foundChunks.clear();
      if (this.executor != null) {
         this.executor.shutdownNow();
      }

      this.scanning.set(false);
   }

   private boolean checkVines(WorldChunk var1) {
      int var6 = 0;

      for (ChunkSection var22 : var1.getSectionArray()) {
         if (var22 != null && !var22.isEmpty() && var22.hasAny(var0 -> var0.isOf(Blocks.VINE))) {
            for (int var11 = 0; var11 < 16; var11++) {
               for (int var12 = 0; var12 < 16; var12++) {
                  for (int var13 = 0; var13 < 16; var13++) {
                     if (var22.getBlockState(var11, var12, var13).isOf(Blocks.VINE)) {
                        var6++;
                        int var52 = this.sensitivity.get();
                        if (var6 >= 150 * var52) {
                           return true;
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private void fullScan() {
      if (this.mc.world != null && this.mc.player != null) {
         ArrayList var14 = new ArrayList();
         ArrayList var15 = new ArrayList();
         this.collectChunks(var14, var15);
         this.getOrCreateExecutor("larp-v2-full-scan").submit(() -> {
            label64: {
               try {
                  int var6 = 0;

                  while (true) {
                     if (var6 >= var14.size()) {
                        break label64;
                     }

                     WorldChunk var15x = (WorldChunk)var15.get(var6);
                     boolean var17 = this.checkHive(var15x);
                     boolean var57;
                     if (!var17 && this.checkVines(var15x)) {
                        var57 = true;
                     } else {
                        var57 = false;
                     }

                     boolean var25;
                     if (!var17 && !var57 && this.checkSeagrass(var15x)) {
                        var25 = true;
                     } else {
                        var25 = false;
                     }

                     if (var17 || var57 || var25) {
                        if (System.currentTimeMillis() - this.lastMarkTime >= 50000L) {
                           long var66 = System.currentTimeMillis();
                           this.lastMarkTime = var66;
                           this.foundChunks.clear();
                           this.foundChunks.add(offset((ChunkPos)var14.get(var6)));
                           this.outOfRangeSince = 0L;
                           if (this.toast.get() && this.mc.getToastManager() != null) {
                              this.mc.execute(() -> this.mc.getToastManager().add(new ChunkFoundToastV2()));
                           }
                        }
                        break;
                     }

                     var6++;
                  }
               } catch (Throwable var10) {
                  this.scanning.set(false);
                  throw var10;
               }

               this.scanning.set(false);
               return;
            }

            this.scanning.set(false);
         });
      } else {
         this.scanning.set(false);
      }
   }

   private boolean checkHive(WorldChunk var1) {
      int var4 = 0;

      for (BlockEntity var16 : var1.getBlockEntities().values()) {
         if (var16 instanceof BeehiveBlockEntity && ((BeehiveBlockEntity)var16).getBeeCount() > 0) {
            if (++var4 >= this.sensitivity.get()) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean checkSeagrass(WorldChunk var1) {
      int var7 = 0;
      int var17 = var1.getBottomY();
      ChunkSection[] var19 = var1.getSectionArray();

      for (int var10 = 0; var10 < var19.length && var17 + var10 * 16 <= 70; var10++) {
         ChunkSection var25 = var19[var10];
         if (var25 != null && !var25.isEmpty() && var25.hasAny(var0 -> var0.isOf(Blocks.SEAGRASS) || var0.isOf(Blocks.TALL_SEAGRASS))) {
            for (int var12 = 0; var12 < 16; var12++) {
               for (int var13 = 0; var13 < 16; var13++) {
                  for (int var14 = 0; var14 < 16; var14++) {
                     BlockState var38 = var25.getBlockState(var12, var13, var14);
                     if (var38.isOf(Blocks.SEAGRASS) || var38.isOf(Blocks.TALL_SEAGRASS)) {
                        var7++;
                        int var65 = this.sensitivity.get();
                        if (var7 >= 30 * var65) {
                           return true;
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private void collectChunks(List<ChunkPos> var1, List<WorldChunk> var2) {
      ChunkPos var16 = this.mc.player.getChunkPos();
      int var24 = Math.min(this.mc.options.getViewDistance().getValue(), 32);
      ArrayList<ChunkPos> var25 = new ArrayList<>();

      for (int var11 = -var24; var11 <= var24; var11++) {
         for (int var12 = -var24; var12 <= var24; var12++) {
            int var67 = var16.x + var11;
            int var70 = var16.z + var12;
            var25.add(new ChunkPos(var67, var70));
         }
      }

      var25.sort(Comparator.comparingInt(var1x -> Math.max(Math.abs(var1x.x - var16.x), Math.abs(var1x.z - var16.z))));

      for (ChunkPos var41 : var25) {
         WorldChunk var46 = this.mc.world.getChunkManager().getWorldChunk(var41.x, var41.z);
         if (var46 != null && !var46.isEmpty()) {
            var1.add(var41);
            var2.add(var46);
         }
      }
   }

   static {
      ProfileComponent var57 = ProfileComponent.ofDynamic("sub5larp");
      HEAD.set(DataComponentTypes.PROFILE, var57);
   }
}
