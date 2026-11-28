package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ColorSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import dev.sober.util.ChunkScanner;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;

public class SpawnerBeam extends Module {
   private final Setting<Color> color;
   private final Setting<Boolean> rainbow;
   private final Setting<Integer> height;
   private final Setting<Integer> width;
   private final Setting<Boolean> pulse;
   private final Setting<Boolean> outline;
   private final Setting<Boolean> throughWalls;
   private final Setting<Boolean> tracers;
   private final Setting<Boolean> notify;
   private final Map<BlockPos, Long> spawners;
   private final ArrayDeque<ChunkPos> queue;
   private int perTick;
   private int ticks;
   private int pendingAlerts;
   private BlockPos pendingPos;

   public SpawnerBeam() {
      super("Spawner Beam", "Shoots a beacon like beam into the sky above every mob spawner.", Category.BASE_FINDING);
      this.group("Beam");
      this.color = this.add(new ColorSetting("Beam Color", "Color of the beam above spawners.", new Color(170, 110, 255, 255)));
      this.rainbow = this.add(new BoolSetting("Rainbow", "Rainbow colored beams.", false));
      this.height = this.add(new IntSetting("Beam Height", "Height of the beam in blocks.", 120, 10, 320));
      this.width = this.add(new IntSetting("Beam Width", "Thickness of the beam in tenths of a block.", 4, 1, 10));
      this.pulse = this.add(new BoolSetting("Pulse", "The beam slowly breathes.", true));
      this.outline = this.add(new BoolSetting("Outline", "Box around the spawner itself.", true));
      this.throughWalls = this.add(new BoolSetting("Through Walls", "Beams are visible through blocks.", true));
      this.tracers = this.add(new BoolSetting("Tracers", "Line from your crosshair to every spawner.", false));
      this.group("Alerts");
      this.notify = this.add(new BoolSetting("Notify", "Notification when a new spawner is found.", true));
      this.spawners = new HashMap<>();
      this.queue = new ArrayDeque<>();
      this.perTick = 16;
   }

   @Override
   public void onEnable() {
      this.spawners.clear();
      this.ticks = 0;

      for (WorldChunk chunk : ChunkScanner.loadedChunks()) {
         this.scan(chunk, false);
      }
   }

   @Override
   public void onDisable() {
      this.spawners.clear();
   }

   @Override
   public void onGameLeft() {
      this.spawners.clear();
      this.pendingAlerts = 0;
      this.pendingPos = null;
   }

   @Override
   public void onChunkLoad(WorldChunk chunk) {
      this.scan(chunk, true);
   }

   @Override
   public void onBlockUpdate(BlockPos pos, BlockState oldState, BlockState newState) {
      if (newState.isOf(Blocks.SPAWNER)) {
         this.found(pos, true);
      } else if (oldState.isOf(Blocks.SPAWNER)) {
         this.spawners.remove(pos);
      }
   }

   @Override
   public void onTick() {
      if (this.ticks % 60 == 0) {
         this.flushAlerts();
      }

      this.ticks++;
      if (mc.player != null && mc.world != null) {
         if (this.queue.isEmpty() && this.ticks % 100 == 0) {
            for (WorldChunk chunk : ChunkScanner.loadedChunks()) {
               this.queue.add(chunk.getPos());
            }

            this.perTick = Math.max(16, (this.queue.size() + 37) / 38);
         }

         for (int i = 0; i < this.perTick && !this.queue.isEmpty(); i++) {
            ChunkPos pos = this.queue.poll();
            if (mc.world.getChunkManager().isChunkLoaded(pos.x, pos.z)) {
               this.scan(mc.world.getChunk(pos.x, pos.z), true);
            }
         }

         if (this.ticks % 40 == 0) {
            ChunkPos center = mc.player.getChunkPos();
            int range = mc.options.getClampedViewDistance() + 2;
            Iterator<BlockPos> it = this.spawners.keySet().iterator();

            while (it.hasNext()) {
               BlockPos pos = it.next();
               if (Math.abs((pos.getX() >> 4) - center.x) <= range && Math.abs((pos.getZ() >> 4) - center.z) <= range) {
                  if (mc.world.isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4) && !mc.world.getBlockState(pos).isOf(Blocks.SPAWNER)) {
                     it.remove();
                  }
               } else {
                  it.remove();
               }
            }
         }
      }
   }

   private void scan(WorldChunk chunk, boolean alert) {
      for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
         if (blockEntity instanceof MobSpawnerBlockEntity) {
            this.found(blockEntity.getPos().toImmutable(), alert);
         }
      }
   }

   private void found(BlockPos pos, boolean alert) {
      if (this.spawners.putIfAbsent(pos, System.currentTimeMillis()) == null) {
         if (alert && this.notify.get()) {
            this.pendingAlerts++;
            if (this.pendingPos == null
               || mc.player != null && mc.player.squaredDistanceTo(pos.toCenterPos()) < mc.player.squaredDistanceTo(this.pendingPos.toCenterPos())) {
               this.pendingPos = pos;
            }
         }
      }
   }

   private void flushAlerts() {
      if (this.pendingAlerts != 0 && this.pendingPos != null) {
         if (this.pendingAlerts == 1) {
            this.info("Spawner found at %d, %d, %d", this.pendingPos.getX(), this.pendingPos.getY(), this.pendingPos.getZ());
         } else {
            this.info("%d spawners found, closest at %d, %d, %d", this.pendingAlerts, this.pendingPos.getX(), this.pendingPos.getY(), this.pendingPos.getZ());
         }

         this.pendingAlerts = 0;
         this.pendingPos = null;
      }
   }

   @Override
   public void onRender(Render3D renderer) {
      if (!this.spawners.isEmpty()) {
         long now = System.currentTimeMillis();
         renderer.setDepthTest(!this.throughWalls.get());

         for (Entry<BlockPos, Long> entry : this.spawners.entrySet()) {
            BlockPos pos = entry.getKey();
            double appear = Math.min(1.0, (now - entry.getValue()) / 900.0);
            appear = 1.0 - Math.pow(1.0 - appear, 3.0);
            double phase = (pos.getX() * 0.37 + pos.getZ() * 0.61) % (Math.PI * 2);
            double wave = this.pulse.get() ? 0.5 + 0.5 * Math.sin(now / 1000.0 * Math.PI * 2.0 / 2.4 + phase) : 0.5;
            Color base = this.rainbow.get() ? Color.rainbow(phase / (Math.PI * 2), 0.12, 0.75F, 1.0F, 255) : this.color.get().withAlpha(255);
            double cx = pos.getX() + 0.5;
            double cz = pos.getZ() + 0.5;
            double bottom = pos.getY() + 1;
            double top = bottom + this.height.get().intValue() * appear;
            double radius = this.width.get().intValue() / 20.0 * (0.9 + 0.1 * wave);
            renderer.beam(cx, cz, bottom, top, radius, base.scaleAlpha(appear), 0.75 + 0.25 * wave);
            if (this.outline.get()) {
               renderer.boxSides(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1, pos.getY() + 1, pos.getZ() + 1, base.scaleAlpha(0.14 * appear));
               renderer.setLineWidth(2.0F + (float)wave);
               renderer.boxLines(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1, pos.getY() + 1, pos.getZ() + 1, base.scaleAlpha(appear));
            }

            if (this.tracers.get()) {
               renderer.tracer(cx, pos.getY() + 0.5, cz, base.scaleAlpha(0.8 * appear));
            }
         }

         renderer.setLineWidth(2.0F);
         renderer.setDepthTest(false);
      }
   }

   @Override
   public String getInfoString() {
      return this.spawners.isEmpty() ? null : String.valueOf(this.spawners.size());
   }
}
