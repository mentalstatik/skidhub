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
import dev.sober.util.ChunkScanner;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class BedrockVoidESP extends Module {
   private final Setting<Boolean> onlyVoid = this.add(
         new BoolSetting(
            "Only Void",
            "Only shows real openings you can look or fall through. Off also shows any other block that replaced bedrock in the bottom layer.",
            true
         )
      )
      .onChanged(v -> this.rescan());
   private final Setting<Boolean> netherRoof = this.add(new BoolSetting("Nether Roof", "Also shows holes in the top bedrock layer of the Nether roof.", false))
      .onChanged(v -> this.rescan());
   private final Setting<ShapeMode> shapeMode;
   private final Setting<Color> color;
   private final Setting<Boolean> beam;
   private final Setting<Integer> beamHeight;
   private final Setting<Boolean> throughWalls;
   private final Setting<Boolean> tracers;
   private final Setting<Boolean> notify;
   private final Map<BlockPos, Long> holes;
   private final ArrayDeque<ChunkPos> queue;
   private int perTick;
   private int ticks;
   private int pendingAlerts;
   private BlockPos pendingPos;

   public BedrockVoidESP() {
      super("Bedrock Void ESP", "Shows holes in the bedrock floor where you can look or fall into the void.", Category.BASE_FINDING);
      this.group("Render");
      this.shapeMode = this.add(new EnumSetting<>("Shape Mode", "How the holes are drawn.", ShapeMode.Both));
      this.color = this.add(new ColorSetting("Color", "Color of the holes.", new Color(160, 90, 255, 140)));
      this.beam = this.add(new BoolSetting("Beam", "A beam above the holes so you see them from far away. Holes close together share one beam.", true));
      this.beamHeight = this.add(new IntSetting("Beam Height", "Height of the beam in blocks.", 80, 10, 320)).visible(this.beam::get);
      this.throughWalls = this.add(new BoolSetting("Through Walls", "Holes are visible through blocks.", true));
      this.tracers = this.add(new BoolSetting("Tracers", "Line from your crosshair to every hole.", false));
      this.group("Alerts");
      this.notify = this.add(new BoolSetting("Notify", "Chat message when a new hole is found.", true));
      this.holes = new HashMap<>();
      this.queue = new ArrayDeque<>();
      this.perTick = 16;
   }

   @Override
   public void onEnable() {
      this.holes.clear();
      this.queue.clear();
      this.ticks = 0;

      for (WorldChunk chunk : ChunkScanner.loadedChunks()) {
         this.scan(chunk, false);
      }
   }

   @Override
   public void onDisable() {
      this.holes.clear();
      this.queue.clear();
   }

   @Override
   public void onGameLeft() {
      this.holes.clear();
      this.queue.clear();
      this.pendingAlerts = 0;
      this.pendingPos = null;
   }

   private void rescan() {
      if (this.isActive()) {
         this.onEnable();
      }
   }

   @Override
   public void onChunkLoad(WorldChunk chunk) {
      this.scan(chunk, true);
   }

   @Override
   public void onBlockUpdate(BlockPos pos, BlockState oldState, BlockState newState) {
      if (mc.world != null && this.watched(pos.getY())) {
         if (this.isHole(newState)) {
            this.found(pos.toImmutable(), true);
         } else {
            this.holes.remove(pos);
         }
      }
   }

   private boolean scannable() {
      return mc.world != null && mc.world.getRegistryKey() != World.END;
   }

   private int floorY() {
      return mc.world.getBottomY();
   }

   private int roofY() {
      return mc.world.getDimension().logicalHeight() - 1;
   }

   private boolean roofActive() {
      return this.netherRoof.get() && mc.world.getRegistryKey() == World.NETHER;
   }

   private boolean watched(int y) {
      return !this.scannable() ? false : y == this.floorY() || this.roofActive() && y == this.roofY();
   }

   private boolean isHole(BlockState state) {
      if (state.isOf(Blocks.BEDROCK)) {
         return false;
      } else {
         return !this.onlyVoid.get() ? true : state.isAir() || state.isReplaceable();
      }
   }

   private void scan(WorldChunk chunk, boolean alert) {
      if (this.scannable()) {
         this.scanLayer(chunk, this.floorY(), alert);
         if (this.roofActive()) {
            this.scanLayer(chunk, this.roofY(), alert);
         }
      }
   }

   private void scanLayer(WorldChunk chunk, int y, boolean alert) {
      int index = chunk.getSectionIndex(y);
      if (index >= 0 && index < chunk.getSectionArray().length) {
         ChunkSection section = chunk.getSectionArray()[index];
         ChunkPos chunkPos = chunk.getPos();
         Mutable pos = new Mutable();
         if (section != null && !section.isEmpty()) {
            for (int x = 0; x < 16; x++) {
               for (int z = 0; z < 16; z++) {
                  pos.set(chunkPos.getStartX() + x, y, chunkPos.getStartZ() + z);
                  if (this.isHole(chunk.getBlockState(pos))) {
                     this.found(pos.toImmutable(), alert);
                  } else {
                     this.holes.remove(pos);
                  }
               }
            }
         } else {
            for (int x = 0; x < 16; x++) {
               for (int z = 0; z < 16; z++) {
                  this.holes.remove(pos.set(chunkPos.getStartX() + x, y, chunkPos.getStartZ() + z));
               }
            }
         }
      }
   }

   private void found(BlockPos pos, boolean alert) {
      if (this.holes.putIfAbsent(pos, System.currentTimeMillis()) == null) {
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
            this.info("Bedrock hole found at %d, %d, %d", this.pendingPos.getX(), this.pendingPos.getY(), this.pendingPos.getZ());
         } else {
            this.info(
               "%d bedrock holes found, closest at %d, %d, %d", this.pendingAlerts, this.pendingPos.getX(), this.pendingPos.getY(), this.pendingPos.getZ()
            );
         }

         this.pendingAlerts = 0;
         this.pendingPos = null;
      }
   }

   @Override
   public void onTick() {
      if (this.ticks % 60 == 0) {
         this.flushAlerts();
      }

      this.ticks++;
      if (mc.player != null && mc.world != null) {
         if (this.queue.isEmpty() && this.ticks % 200 == 0) {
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
            Iterator<BlockPos> it = this.holes.keySet().iterator();

            while (it.hasNext()) {
               BlockPos pos = it.next();
               if (Math.abs((pos.getX() >> 4) - center.x) > range || Math.abs((pos.getZ() >> 4) - center.z) > range) {
                  it.remove();
               } else if (!this.watched(pos.getY())) {
                  it.remove();
               }
            }
         }
      }
   }

   @Override
   public void onRender(Render3D renderer) {
      if (!this.holes.isEmpty() && mc.world != null) {
         long now = System.currentTimeMillis();
         renderer.setDepthTest(!this.throughWalls.get());
         Color base = this.color.get();
         Set<Long> beamed = new HashSet<>();

         for (Entry<BlockPos, Long> entry : this.holes.entrySet()) {
            BlockPos pos = entry.getKey();
            double appear = Math.min(1.0, (now - entry.getValue()) / 700.0);
            appear = 1.0 - Math.pow(1.0 - appear, 3.0);
            Color shown = base.scaleAlpha(appear);
            renderer.box(
               pos.getX(),
               pos.getY(),
               pos.getZ(),
               pos.getX() + 1,
               pos.getY() + 1,
               pos.getZ() + 1,
               shown,
               base.withAlpha(255).scaleAlpha(appear),
               this.shapeMode.get()
            );
            double cx = pos.getX() + 0.5;
            double cz = pos.getZ() + 0.5;
            if (this.beam.get() && beamed.add((long)(pos.getX() >> 3) << 32 ^ pos.getZ() >> 3 & 4294967295L ^ (long)pos.getY() << 58)) {
               double phase = (pos.getX() * 0.37 + pos.getZ() * 0.61) % (Math.PI * 2);
               double wave = 0.5 + 0.5 * Math.sin(now / 1000.0 * Math.PI * 2.0 / 2.4 + phase);
               double bottom = pos.getY() + 1;
               double top = bottom + this.beamHeight.get().intValue() * appear;
               renderer.beam(cx, cz, bottom, top, 0.2 * (0.9 + 0.1 * wave), base.withAlpha(255).scaleAlpha(appear), 0.75 + 0.25 * wave);
            }

            if (this.tracers.get()) {
               renderer.tracer(cx, pos.getY() + 0.5, cz, base.withAlpha(255).scaleAlpha(0.8 * appear));
            }
         }

         renderer.setDepthTest(false);
      }
   }

   @Override
   public String getInfoString() {
      return this.holes.isEmpty() ? null : String.valueOf(this.holes.size());
   }
}
