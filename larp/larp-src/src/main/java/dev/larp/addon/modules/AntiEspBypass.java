package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.esp.BlockSighting;
import dev.larp.addon.util.ScanTarget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.render.blockesp.ESPBlockData;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.RainbowColors;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class AntiEspBypass extends Module {
   private static final Set<Block> BAIT = Set.of(
      Blocks.VAULT, Blocks.SUSPICIOUS_SAND, Blocks.SUSPICIOUS_GRAVEL, Blocks.SCULK_SENSOR, Blocks.CALIBRATED_SCULK_SENSOR
   );
   private final SettingGroup sgGeneral;
   private final Setting<ScanTarget> method;
   private final Setting<List<Block>> blocks;
   private final Setting<ESPBlockData> defaultBlockConfig;
   private final Setting<Map<Block, ESPBlockData>> blockConfigs;
   private final Setting<Integer> alpha;
   private final Setting<Boolean> tracers;
   private volatile List<BlockSighting> marks;
   private final Color fill;
   private final Color line;
   private final AtomicBoolean scanning;
   private ExecutorService worker;
   private int timer;

   public AntiEspBypass() {
      super(LarpAddon.BASEFINDING, "anti-esp-bypass", "tries to bypass antiesp");
      SettingGroup var31 = this.settings.getDefaultGroup();
      this.sgGeneral = var31;
      Setting var34 = this.sgGeneral
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("method")).description("the method to gather data from")).defaultValue(ScanTarget.BlockEntity))
               .build()
         );
      this.method = var34;
      SettingGroup var10000 = this.sgGeneral;
      meteordevelopment.meteorclient.settings.BlockListSetting.Builder var10001 = new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
         .name("blocks")
         .description("blocks");
      Block[] var128 = new Block[]{
         Blocks.ENDER_CHEST,
         Blocks.SHULKER_BOX,
         Blocks.WHITE_SHULKER_BOX,
         Blocks.ORANGE_SHULKER_BOX,
         Blocks.MAGENTA_SHULKER_BOX,
         Blocks.LIGHT_BLUE_SHULKER_BOX,
         Blocks.YELLOW_SHULKER_BOX,
         Blocks.LIME_SHULKER_BOX,
         Blocks.PINK_SHULKER_BOX,
         Blocks.GRAY_SHULKER_BOX,
         Blocks.LIGHT_GRAY_SHULKER_BOX,
         Blocks.CYAN_SHULKER_BOX,
         Blocks.PURPLE_SHULKER_BOX,
         Blocks.BLUE_SHULKER_BOX,
         Blocks.BROWN_SHULKER_BOX,
         Blocks.GREEN_SHULKER_BOX,
         Blocks.RED_SHULKER_BOX,
         Blocks.BLACK_SHULKER_BOX
      };
      Setting var37 = var10000.add(var10001.defaultValue(List.of(var128)).visible(() -> this.method.get() == ScanTarget.Exploit).build());
      this.blocks = var37;
      var10000 = this.sgGeneral;
      meteordevelopment.meteorclient.settings.GenericSetting.Builder<ESPBlockData> var220 = (meteordevelopment.meteorclient.settings.GenericSetting.Builder<ESPBlockData>)((meteordevelopment.meteorclient.settings.GenericSetting.Builder<ESPBlockData>)new meteordevelopment.meteorclient.settings.GenericSetting.Builder<ESPBlockData>()
            .name("default-block-config"))
         .description("default-config");
      SettingColor var214 = new SettingColor(0, 255, 200);
      SettingColor var215 = new SettingColor(0, 255, 200, 25);
      SettingColor var218 = new SettingColor(0, 255, 200, 125);
      Setting var40 = var10000.add(
         var220.defaultValue(new ESPBlockData(ShapeMode.Both, var214, var215, true, var218)).visible(() -> this.method.get() == ScanTarget.Exploit).build()
      );
      this.defaultBlockConfig = var40;
      Setting var43 = this.sgGeneral
         .add(
            ((meteordevelopment.meteorclient.settings.BlockDataSetting.Builder<ESPBlockData>)((meteordevelopment.meteorclient.settings.BlockDataSetting.Builder<ESPBlockData>)new meteordevelopment.meteorclient.settings.BlockDataSetting.Builder<ESPBlockData>()
                     .name("block-configs"))
                  .description("block"))
               .defaultData(this.defaultBlockConfig)
               .visible(() -> this.method.get() == ScanTarget.Exploit)
               .build()
         );
      this.blockConfigs = var43;
      Setting var46 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.IntSetting.Builder()
               .name("alpha")
               .description("opacity")
               .defaultValue(80)
               .min(0)
               .max(255)
               .sliderRange(0, 255)
               .visible(() -> this.method.get() == ScanTarget.BlockEntity)
               .build()
         );
      this.alpha = var46;
      Setting var49 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("tracers")
               .description("tracer")
               .defaultValue(false)
               .visible(() -> this.method.get() == ScanTarget.BlockEntity)
               .build()
         );
      this.tracers = var49;
      List var50 = List.of();
      this.marks = var50;
      Color var51 = new Color();
      this.fill = var51;
      Color var52 = new Color();
      this.line = var52;
      AtomicBoolean var53 = new AtomicBoolean();
      this.scanning = var53;
      RainbowColors.register(this::tickRainbow);
   }

   private void tickRainbow() {
      this.defaultBlockConfig.get().tickRainbow();
      Iterator var12 = this.blockConfigs.get().values().iterator();

      while (var12.hasNext()) {
         ((ESPBlockData)var12.next()).tickRainbow();
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.mc.world != null && this.mc.player != null) {
         int var64 = this.timer + 1;
         this.timer = var64;
         if (var64 < 20) {
            return;
         }

         this.timer = 0;
         if (this.worker != null) {
            if (this.worker.isShutdown()) {
               return;
            }

            if (!this.scanning.compareAndSet(false, true)) {
               return;
            }

            ArrayList var25 = new ArrayList();
            int var32 = this.mc.options.getViewDistance().getValue();
            ChunkPos var36 = this.mc.player.getChunkPos();

            for (int var8 = var36.x - var32; var8 <= var36.x + var32; var8++) {
               for (int var9 = var36.z - var32; var9 <= var36.z + var32; var9++) {
                  if (this.mc.world.isChunkLoaded(var8, var9)) {
                     var25.add(this.mc.world.getChunk(var8, var9));
                  }
               }
            }

            boolean var54;
            if (this.method.get() == ScanTarget.Exploit) {
               var54 = true;
            } else {
               var54 = false;
            }

            boolean var92 = var54;
            List var59 = List.copyOf(this.blocks.get());
            this.worker.submit(() -> {
               try {
                  List var23;
                  if (var92) {
                     var23 = readPalettes(var25, var59);
                  } else {
                     var23 = readBlockEntities(var25);
                  }

                  this.marks = var23;
               } catch (Throwable var8x) {
               } finally {
                  this.scanning.set(false);
               }
            });
            return;
         }
      }
   }

   @Override
   public void onActivate() {
      List var2 = List.of();
      this.marks = var2;
      this.timer = 0;
      this.scanning.set(false);
      ExecutorService var10 = Executors.newSingleThreadExecutor(var0 -> {
         Thread var1x = new Thread(var0, "anti-esp-bypass-scan");
         var1x.setDaemon(true);
         return var1x;
      });
      this.worker = var10;
   }

   @Override
   public void onDeactivate() {
      if (this.worker != null) {
         this.worker.shutdownNow();
      }

      this.worker = null;
      List var9 = List.of();
      this.marks = var9;
   }

   @Override
   public String getInfoString() {
      return null;
   }

   private static int[][] rings(int var0) {
      ArrayList<int[]> var1 = new ArrayList<>();

      for (int var6 = 0; var1.size() < var0; var6++) {
         for (int var7 = var6; var7 <= var6 * 2; var7++) {
            for (int var8 = -var6; var8 <= var6; var8++) {
               for (int var9 = -var6; var9 <= var6; var9++) {
                  if (Math.max(Math.abs(var8), Math.abs(var9)) == var6 && Math.abs(var8) + Math.abs(var9) == var7) {
                     int[] var44 = new int[]{var8, var9};
                     var1.add(var44);
                  }
               }
            }
         }
      }

      return var1.toArray(new int[0][]);
   }

   private ESPBlockData configFor(Block var1) {
      ESPBlockData var9 = this.blockConfigs.get().get(var1);
      return var9 == null ? this.defaultBlockConfig.get() : var9;
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      List<BlockSighting> var21 = this.marks;
      if (!var21.isEmpty() && this.mc.world != null) {
         boolean var94;
         if (this.method.get() == ScanTarget.BlockEntity) {
            var94 = true;
         } else {
            var94 = false;
         }

         boolean var22 = var94;
         boolean var95;
         if (RenderUtils.center != null) {
            var95 = true;
         } else {
            var95 = false;
         }

         boolean var23 = var95;
         if (var94) {
            int var48 = this.alpha.get();
            this.line.set(255, 255, 255, var48);
            this.fill.set(255, 255, 255, var48);
         }

         for (BlockSighting var61 : var21) {
            double var26 = var61.x();
            double var28 = var61.y();
            double var30 = var61.z();
            if (var22) {
               var1.renderer.box(var26, var28, var30, var26 + 1.0, var28 + 1.0, var30 + 1.0, this.fill, this.line, ShapeMode.Both, 0);
               if (this.tracers.get() && var23) {
                  var1.renderer.line(RenderUtils.center.x, RenderUtils.center.y, RenderUtils.center.z, var26 + 0.5, var28 + 0.5, var30 + 0.5, this.line);
               }
            } else {
               Block var99 = var61.block();
               ESPBlockData var76 = this.configFor(var99);
               var1.renderer
                  .box(
                     var26, var28, var30, var26 + 1.0, this.mc.world.getTopYInclusive() + 1, var30 + 1.0, var76.sideColor, var76.lineColor, var76.shapeMode, 0
                  );
               if (var76.tracer && var23) {
                  var1.renderer
                     .line(RenderUtils.center.x, RenderUtils.center.y, RenderUtils.center.z, var26 + 0.5, var28 + 0.5, var30 + 0.5, var76.tracerColor);
               }
            }
         }
      }
   }

   private static List<BlockSighting> readBlockEntities(List<WorldChunk> var0) {
      ArrayList var1 = new ArrayList();

      for (WorldChunk var19 : var0) {
         Iterator var23 = var19.getBlockEntities().values().iterator();

         while (var23.hasNext()) {
            BlockPos var30 = ((BlockEntity)var23.next()).getPos();
            if (var30.getY() < 0) {
               Block var41 = var19.getBlockState(var30).getBlock();
               if (!BAIT.contains(var41)) {
                  int var43 = var30.getX();
                  int var44 = var30.getY();
                  int var45 = var30.getZ();
                  var1.add(new BlockSighting(var43, var44, var45, null));
               }
            }
         }
      }

      return List.copyOf(var1);
   }

   private static List<BlockSighting> readPalettes(List<WorldChunk> var0, List<Block> var1) {
      if (var1.isEmpty()) {
         return List.of();
      } else {
         ArrayList var23 = new ArrayList();
         int[][] var26 = rings(var1.size());

         for (WorldChunk var35 : var0) {
            ChunkSection[] var37 = var35.getSectionArray();
            int var39 = var35.getBottomSectionCoord();
            ChunkPos var41 = var35.getPos();

            for (int var15 = 0; var15 < var37.length; var15++) {
               ChunkSection var45 = var37[var15];
               if (var45 != null) {
                  int var49 = var39 + var15 << 4;
                  if (var49 < 0) {
                     int var18 = 0;

                     for (Block var58 : var1) {
                        if (var45.getBlockStateContainer().hasAny(var1x -> var1x.isOf(var58))) {
                           if (var18 >= var26.length) {
                              break;
                           }

                           int[] var64 = var26[var18++];
                           int var81 = var41.getStartX() + 8 + var64[0] * 2;
                           int var86 = var49 + 8;
                           int var92 = var41.getStartZ() + 8 + var64[1] * 2;
                           var23.add(new BlockSighting(var81, var86, var92, var58));
                        }
                     }
                  }
               }
            }
         }

         return List.copyOf(var23);
      }
   }
}
