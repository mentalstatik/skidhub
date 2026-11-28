package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ColorSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Locale;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BrewingStandBlock;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SpawnerBlock;
import net.minecraft.block.TrappedChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

public class StorageESP extends Module {
   private static final int OPENED_COLOR = 6579300;
   private static final double INSET = 0.0625;
   private final Setting<StorageESP.Mode> mode = this.add(new EnumSetting<>("Mode", "Box style — hollow outline or translucent fill", StorageESP.Mode.Outline));
   private final Setting<Integer> range = this.add(new IntSetting("Range", "Max distance a container is highlighted", 128, 16, 256));
   private final Setting<Integer> maxY = this.add(new IntSetting("Max Y Level", "Only scan containers at or below this Y level", 319, -64, 319));
   private final Setting<Integer> alpha = this.add(new IntSetting("Highlight Alpha", "Box opacity (0-255)", 200, 0, 255));
   private final Setting<Boolean> tracers = this.add(new BoolSetting("Tracers", "Thin lines from the crosshair to nearby containers", false));
   private final Setting<Boolean>[] enabled;
   private final Setting<Color>[] colors;
   private final Setting<Boolean> hideOpened;
   private final LongOpenHashSet opened;

   public StorageESP() {
      super("Storage ESP", "Highlights chests, barrels, shulkers", Category.BASE_FINDING);
      this.group("Containers");
      this.enabled = new Setting[StorageESP.Kind.values().length];
      this.colors = new Setting[StorageESP.Kind.values().length];

      for (StorageESP.Kind kind : StorageESP.Kind.values()) {
         Setting<Boolean> on = this.add(new BoolSetting(kind.label, "Highlights every " + kind.label.toLowerCase(Locale.ROOT) + ".", kind.on));
         this.enabled[kind.ordinal()] = on;
         this.colors[kind.ordinal()] = this.add(
               new ColorSetting(kind.label + " Color", "Color of the " + kind.label.toLowerCase(Locale.ROOT) + " boxes.", Color.fromPacked(kind.color))
            )
            .visible(on::get);
      }

      this.group("General");
      this.hideOpened = this.add(new BoolSetting("Hide Opened", "Don't highlight containers you've already opened", false));
      this.opened = new LongOpenHashSet();
   }

   @Override
   public void onEnable() {
      this.opened.clear();
   }

   @Override
   public void onTick() {
      if (mc.world != null && mc.player != null) {
         this.rememberOpened();
      }
   }

   private void rememberOpened() {
      if (mc.currentScreen instanceof HandledScreen && !(mc.currentScreen instanceof InventoryScreen) && !(mc.currentScreen instanceof CreativeInventoryScreen)
         )
       {
         if (mc.crosshairTarget instanceof BlockHitResult hit && hit.getType() == Type.BLOCK) {
            BlockPos pos = hit.getBlockPos();
            if (!this.opened.contains(pos.asLong())) {
               BlockState state = mc.world.getBlockState(pos);
               if (kindOf(state.getBlock()) != null) {
                  this.opened.add(pos.asLong());
                  if (state.getBlock() instanceof ChestBlock && state.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE) {
                     Direction facing = (Direction)state.get(ChestBlock.FACING);
                     this.opened.add(pos.offset(otherHalf(facing, (ChestType)state.get(ChestBlock.CHEST_TYPE))).asLong());
                  }
               }
            }
         }
      }
   }

   private static Direction otherHalf(Direction facing, ChestType type) {
      return type == ChestType.LEFT ? facing.rotateYClockwise() : facing.rotateYCounterclockwise();
   }

   private static StorageESP.Kind kindOf(Block block) {
      if (block instanceof TrappedChestBlock) {
         return StorageESP.Kind.TRAPPED;
      } else if (block instanceof ChestBlock) {
         return StorageESP.Kind.CHEST;
      } else if (block instanceof EnderChestBlock) {
         return StorageESP.Kind.ENDER;
      } else if (block instanceof ShulkerBoxBlock) {
         return StorageESP.Kind.SHULKER;
      } else if (block instanceof BarrelBlock) {
         return StorageESP.Kind.BARREL;
      } else if (block instanceof SpawnerBlock) {
         return StorageESP.Kind.SPAWNER;
      } else if (block instanceof HopperBlock) {
         return StorageESP.Kind.HOPPER;
      } else if (block instanceof AbstractFurnaceBlock) {
         return StorageESP.Kind.FURNACE;
      } else if (block instanceof BrewingStandBlock) {
         return StorageESP.Kind.FURNACE;
      } else {
         return block instanceof DispenserBlock ? StorageESP.Kind.HOPPER : null;
      }
   }

   @Override
   public void onRender(Render3D renderer) {
      ClientPlayerEntity player = mc.player;
      if (mc.world != null && player != null) {
         boolean full = this.mode.get() == StorageESP.Mode.Full;
         int boxAlpha = Math.max(0, Math.min(255, this.alpha.get()));
         boolean hide = this.hideOpened.get();
         double reach = this.range.get().intValue();
         double reachSq = reach * reach;
         int top = this.maxY.get();
         boolean lines = this.tracers.get();
         Vec3d origin = player.getLerpedPos(mc.getRenderTickCounter().getTickProgress(true));
         int radius = Math.min((int)Math.ceil(reach / 16.0), (Integer)mc.options.getViewDistance().getValue() + 1);
         ChunkPos center = player.getChunkPos();

         for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
               if (mc.world.getChunkManager().getChunk(center.x + dx, center.z + dz, ChunkStatus.FULL, false) instanceof WorldChunk chunk) {
                  for (BlockEntity entity : chunk.getBlockEntities().values()) {
                     BlockPos pos = entity.getPos();
                     if (pos.getY() <= top && !(origin.squaredDistanceTo(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > reachSq)) {
                        BlockState state = chunk.getBlockState(pos);
                        StorageESP.Kind kind = kindOf(state.getBlock());
                        if (kind != null && this.enabled[kind.ordinal()].get()) {
                           this.draw(renderer, pos, state, kind, full, boxAlpha, hide, lines);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void draw(Render3D renderer, BlockPos pos, BlockState state, StorageESP.Kind kind, boolean full, int boxAlpha, boolean hide, boolean lines) {
      BlockPos other = null;
      if (state.getBlock() instanceof ChestBlock && state.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE) {
         if (state.get(ChestBlock.CHEST_TYPE) == ChestType.RIGHT) {
            return;
         }

         other = pos.offset(otherHalf((Direction)state.get(ChestBlock.FACING), (ChestType)state.get(ChestBlock.CHEST_TYPE)));
      }

      boolean wasOpened = this.opened.contains(pos.asLong()) || other != null && this.opened.contains(other.asLong());
      if (!wasOpened || !hide) {
         int rgb = wasOpened ? 6579300 : this.colors[kind.ordinal()].get().packed() & 16777215;
         Color color = Color.fromPacked(boxAlpha << 24 | rgb);
         double x1 = pos.getX();
         double y1 = pos.getY();
         double z1 = pos.getZ();
         double x2 = x1 + 1.0;
         double y2 = y1 + 1.0;
         double z2 = z1 + 1.0;
         if (other != null) {
            x1 = Math.min(x1, other.getX());
            z1 = Math.min(z1, other.getZ());
            x2 = Math.max(x2, other.getX() + 1.0);
            z2 = Math.max(z2, other.getZ() + 1.0);
         }

         if (kind == StorageESP.Kind.CHEST || kind == StorageESP.Kind.TRAPPED || kind == StorageESP.Kind.ENDER) {
            x1 += 0.0625;
            z1 += 0.0625;
            x2 -= 0.0625;
            z2 -= 0.0625;
            y2 -= 0.125;
         }

         if (full) {
            renderer.boxSides(x1 - 0.002, y1 - 0.002, z1 - 0.002, x2 + 0.002, y2 + 0.002, z2 + 0.002, color);
         } else {
            renderer.boxLines(x1, y1, z1, x2, y2, z2, color);
         }

         if (lines) {
            renderer.tracer((x1 + x2) * 0.5, (y1 + y2) * 0.5, (z1 + z2) * 0.5, Color.fromPacked(-1275068416 | rgb), 1.0F, false);
         }
      }
   }

   private enum Kind {
      CHEST("Chest", -22016, true),
      TRAPPED("Trapped Chest", -65536, true),
      ENDER("Ender Chest", -8912641, true),
      SHULKER("Shulker Box", -47873, true),
      BARREL("Barrel", -7842560, true),
      SPAWNER("Spawner", -16711936, true),
      HOPPER("Hopper", -7829368, false),
      FURNACE("Furnace", -7566196, false);

      final String label;
      final int color;
      final boolean on;

      Kind(String label, int color, boolean on) {
         this.label = label;
         this.color = color;
         this.on = on;
      }
   }

   public enum Mode {
      Outline,
      Full;
   }
}
