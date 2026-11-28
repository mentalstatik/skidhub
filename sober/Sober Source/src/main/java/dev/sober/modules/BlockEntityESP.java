package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.render.ShapeMode;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ColorSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

public class BlockEntityESP extends Module {
   private static final Map<BlockEntityType<?>, BlockEntityESP.Group> GROUPS = new IdentityHashMap<>();
   private static final int MAX_FOUND = 4096;
   private final Setting<ShapeMode> shape = this.add(new EnumSetting<>("Shape", "Lines draws the edges, Sides fills the box, Both does both.", ShapeMode.Both));
   private final Setting<Integer> range = this.add(new IntSetting("Range", "Block entities closer than this many blocks get a box.", 128, 16, 256));
   private final Setting<Boolean> tracers = this.add(new BoolSetting("Tracers", "Lines from your crosshair to every box.", false));
   private final Setting<Boolean>[] shown;
   private final Setting<Color>[] colors;
   private final List<BlockEntityESP.Found> found;
   private int rescan;

   private static void put(BlockEntityESP.Group group, BlockEntityType<?>... types) {
      for (BlockEntityType<?> type : types) {
         GROUPS.put(type, group);
      }
   }

   public BlockEntityESP() {
      super("BlockEntity ESP", "Draws boxes around chests, furnaces, signs and every other block entity near you.", Category.BASE_FINDING);
      this.group("Show");
      this.shown = new Setting[BlockEntityESP.Group.values().length];
      this.colors = new Setting[BlockEntityESP.Group.values().length];

      for (BlockEntityESP.Group group : BlockEntityESP.Group.values()) {
         Setting<Boolean> on = this.add(new BoolSetting(group.label, "Boxes around " + group.what + ".", group.on));
         this.shown[group.ordinal()] = on;
         this.colors[group.ordinal()] = this.add(
               new ColorSetting(
                  group.label + " Color", "Color of the " + group.label.toLowerCase(Locale.ROOT) + " boxes.", Color.fromPacked(0xFF000000 | group.color)
               )
            )
            .visible(on::get);
      }

      this.found = new ArrayList<>();
   }

   @Override
   public void onEnable() {
      this.found.clear();
      this.rescan = 0;
   }

   @Override
   public void onDisable() {
      this.found.clear();
   }

   @Override
   public void onGameLeft() {
      this.found.clear();
   }

   @Override
   public void onTick() {
      if (mc.world != null && mc.player != null && --this.rescan <= 0) {
         this.rescan = 10;
         this.found.clear();
         double max = (double)this.range.get().intValue() * this.range.get().intValue();
         int radius = Math.min((int)Math.ceil(this.range.get().intValue() / 16.0) + 1, mc.options.getClampedViewDistance() + 1);
         ChunkPos center = mc.player.getChunkPos();

         for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
               WorldChunk chunk = mc.world.getChunkManager().getChunk(center.x + dx, center.z + dz, ChunkStatus.FULL, false);
               if (chunk != null) {
                  for (BlockEntity entity : chunk.getBlockEntities().values()) {
                     BlockEntityESP.Group group = GROUPS.get(entity.getType());
                     if (group != null && this.shown[group.ordinal()].get()) {
                        BlockPos pos = entity.getPos();
                        if (!(mc.player.squaredDistanceTo(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > max)) {
                           this.found.add(new BlockEntityESP.Found(pos.toImmutable(), group));
                           if (this.found.size() >= 4096) {
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onRender(Render3D renderer) {
      ShapeMode mode = this.shape.get();
      boolean lines = this.tracers.get();

      for (BlockEntityESP.Found entry : this.found) {
         Color color = this.colors[entry.group().ordinal()].get();
         BlockPos pos = entry.pos();
         renderer.box(pos, color, color, mode);
         if (lines) {
            renderer.tracer(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, color, 1.0F, false);
         }
      }
   }

   @Override
   public String getInfoString() {
      return this.found.isEmpty() ? null : String.valueOf(this.found.size());
   }

   static {
      put(
         BlockEntityESP.Group.STORAGE,
         BlockEntityType.CHEST,
         BlockEntityType.TRAPPED_CHEST,
         BlockEntityType.BARREL,
         BlockEntityType.SHULKER_BOX,
         BlockEntityType.ENDER_CHEST
      );
      put(BlockEntityESP.Group.UTILITY, BlockEntityType.HOPPER, BlockEntityType.DROPPER, BlockEntityType.DISPENSER, BlockEntityType.CRAFTER);
      put(BlockEntityESP.Group.FURNACE, BlockEntityType.FURNACE, BlockEntityType.BLAST_FURNACE, BlockEntityType.SMOKER);
      put(BlockEntityESP.Group.SIGN, BlockEntityType.SIGN, BlockEntityType.HANGING_SIGN);
      put(BlockEntityESP.Group.BED, BlockEntityType.BED);
      put(BlockEntityESP.Group.BANNER, BlockEntityType.BANNER);
      put(BlockEntityESP.Group.HEAD, BlockEntityType.SKULL);
      put(
         BlockEntityESP.Group.WORKSHOP,
         BlockEntityType.BREWING_STAND,
         BlockEntityType.ENCHANTING_TABLE,
         BlockEntityType.BEACON,
         BlockEntityType.CONDUIT,
         BlockEntityType.LECTERN,
         BlockEntityType.JUKEBOX,
         BlockEntityType.CAMPFIRE,
         BlockEntityType.DECORATED_POT,
         BlockEntityType.CHISELED_BOOKSHELF,
         BlockEntityType.COMPARATOR,
         BlockEntityType.DAYLIGHT_DETECTOR,
         BlockEntityType.SHELF
      );
      put(
         BlockEntityESP.Group.NATURAL,
         BlockEntityType.MOB_SPAWNER,
         BlockEntityType.TRIAL_SPAWNER,
         BlockEntityType.VAULT,
         BlockEntityType.BEEHIVE,
         BlockEntityType.BELL,
         BlockEntityType.BRUSHABLE_BLOCK,
         BlockEntityType.SCULK_SENSOR,
         BlockEntityType.SCULK_SHRIEKER,
         BlockEntityType.SCULK_CATALYST,
         BlockEntityType.CALIBRATED_SCULK_SENSOR,
         BlockEntityType.END_GATEWAY,
         BlockEntityType.END_PORTAL,
         BlockEntityType.PISTON
      );
   }

   private record Found(BlockPos pos, BlockEntityESP.Group group) {
   }

   private enum Group {
      STORAGE("Storage", "chests, trapped chests, barrels, shulker boxes and ender chests", 16755200, true),
      UTILITY("Hoppers & Droppers", "hoppers, droppers, dispensers and crafters", 10395294, true),
      FURNACE("Furnaces", "furnaces, blast furnaces and smokers", 16740419, true),
      SIGN("Signs", "signs and hanging signs", 14136183, true),
      BED("Beds", "beds", 15022389, true),
      BANNER("Banners", "banners", 4367861, true),
      HEAD("Heads", "player and mob heads", 11225020, true),
      WORKSHOP(
         "Workshop", "brewing stands, enchanting tables, beacons, lecterns, jukeboxes, campfires, pots, bookshelves, shelves and redstone parts", 2541274, true
      ),
      NATURAL("Natural", "spawners, vaults, bee nests, bells, sculk and other blocks that also generate on their own", 6732650, false);

      final String label;
      final String what;
      final int color;
      final boolean on;

      Group(String label, String what, int color, boolean on) {
         this.label = label;
         this.what = what;
         this.color = color;
         this.on = on;
      }
   }
}
