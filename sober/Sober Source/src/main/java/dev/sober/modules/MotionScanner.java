package dev.sober.modules;

import dev.sober.event.ListenerHandle;
import dev.sober.event.impl.PacketReceiveNettyEvent;
import dev.sober.gui.Notifications;
import dev.sober.gui.OverlayCanvas;
import dev.sober.gui.WorldLabel;
import dev.sober.module.Category;
import dev.sober.module.HudOverlayProvider;
import dev.sober.module.Module;
import dev.sober.render.ChunkHighlight;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ColorSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.AbstractFireBlock;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.AbstractPlantPartBlock;
import net.minecraft.block.AmethystClusterBlock;
import net.minecraft.block.BambooBlock;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.BeehiveBlock;
import net.minecraft.block.BigDripleafBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.BubbleColumnBlock;
import net.minecraft.block.CactusBlock;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.ChorusFlowerBlock;
import net.minecraft.block.ChorusPlantBlock;
import net.minecraft.block.CocoaBlock;
import net.minecraft.block.DaylightDetectorBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.FarmlandBlock;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.FrostedIceBlock;
import net.minecraft.block.IceBlock;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.Oxidizable;
import net.minecraft.block.PistonBlock;
import net.minecraft.block.PlantBlock;
import net.minecraft.block.PointedDripstoneBlock;
import net.minecraft.block.PowderSnowBlock;
import net.minecraft.block.RedstoneOreBlock;
import net.minecraft.block.SculkSpreadable;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SnowBlock;
import net.minecraft.block.SpreadableBlock;
import net.minecraft.block.SugarCaneBlock;
import net.minecraft.block.TurtleEggBlock;
import net.minecraft.block.VineBlock;
import net.minecraft.entity.EntityType;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEventS2CPacket;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundCategory;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;

public class MotionScanner extends Module implements HudOverlayProvider {
   private final Setting<Integer> threshold;
   private final Setting<Integer> memory;
   private final Setting<Integer> ignoreNear;
   private final Setting<Boolean> containers;
   private final Setting<Boolean> doors;
   private final Setting<Boolean> furnaces;
   private final Setting<Boolean> building;
   private final Setting<Boolean> redstone;
   private final Setting<Boolean> entities;
   private final Setting<Boolean> sounds;
   private final Setting<Boolean> notify;
   private final Setting<Integer> cooldown;
   private final Setting<Boolean> chat;
   private final Setting<Color> color;
   private final Setting<Color> hotColor;
   private final Setting<Boolean> labels;
   private final Setting<Boolean> beams;
   private final Setting<Boolean> tracers;
   private final ConcurrentLinkedQueue<Packet<?>> incoming;
   private final ConcurrentLinkedQueue<MotionScanner.Event> events;
   private final Long2ObjectOpenHashMap<MotionScanner.Spot> spots;
   private final Long2LongOpenHashMap notified;
   private final List<MotionScanner.Label> shown;
   private ListenerHandle<PacketReceiveNettyEvent> listener;
   private long lastDecay;

   public MotionScanner() {
      super(
         "Motion Scanner",
         "Lights up chunks where something is happening right now: chests and doors opening, furnaces running, blocks being placed or broken, items, carts and block sounds.",
         Category.BASE_FINDING
      );
      this.group("Find");
      this.threshold = this.add(
         new IntSetting("Sensitivity", "Activity points a chunk needs before it lights up. Lower finds more, higher only shows busy chunks.", 12, 2, 80)
      );
      this.memory = this.add(new IntSetting("Memory", "Seconds until old activity has faded away.", 60, 10, 600));
      this.ignoreNear = this.add(
         new IntSetting("Ignore Near Me", "Activity closer to you than this many blocks is ignored, so your own building does not count.", 24, 0, 96)
      );
      this.containers = this.add(new BoolSetting("Containers", "Chests, barrels and shulker boxes opening.", true));
      this.doors = this.add(new BoolSetting("Doors", "Doors, trapdoors and fence gates opening and closing.", true));
      this.furnaces = this.add(new BoolSetting("Furnaces", "Furnaces, smokers and blast furnaces turning on.", true));
      this.building = this.add(new BoolSetting("Building", "Blocks placed or broken. Growing plants, water, lava, fire and leaves are ignored.", true));
      this.redstone = this.add(new BoolSetting("Redstone", "Pistons, lamps, repeaters and other redstone parts switching.", true));
      this.entities = this.add(new BoolSetting("Items & Carts", "Dropped items, experience, minecarts and TNT showing up.", true));
      this.sounds = this.add(new BoolSetting("Sounds", "Block sounds the server sends you, for example someone mining out of sight.", true));
      this.group("Alerts");
      this.notify = this.add(new BoolSetting("Notify", "Notification when a chunk lights up.", true));
      this.cooldown = this.add(new IntSetting("Cooldown", "Seconds before the same chunk can notify again.", 120, 10, 900)).visible(this.notify::get);
      this.chat = this.add(new BoolSetting("Chat Message", "Also writes the find into the chat.", false)).visible(this.notify::get);
      this.group("Look");
      this.color = this.add(new ColorSetting("Color", "Color of chunks with some activity. Pick any color on the wheel.", new Color(120, 200, 255, 200)));
      this.hotColor = this.add(new ColorSetting("Busy Color", "Color of chunks with a lot of activity.", new Color(255, 80, 120, 230)));
      this.labels = this.add(new BoolSetting("Labels", "Shows what happened above every chunk.", true));
      this.beams = this.add(new BoolSetting("Beams", "A beam above every active chunk.", true));
      this.tracers = this.add(new BoolSetting("Tracers", "Lines to every active chunk.", false));
      this.incoming = new ConcurrentLinkedQueue<>();
      this.events = new ConcurrentLinkedQueue<>();
      this.spots = new Long2ObjectOpenHashMap();
      this.notified = new Long2LongOpenHashMap();
      this.shown = new ArrayList<>();
   }

   @Override
   public void onEnable() {
      this.spots.clear();
      this.notified.clear();
      this.incoming.clear();
      this.events.clear();
      this.lastDecay = System.currentTimeMillis();
      this.listener = PacketReceiveNettyEvent.TYPE
         .listen(
            this,
            event -> {
               Packet<?> packet = event.packet;
               if (packet instanceof BlockEventS2CPacket
                  || packet instanceof EntitySpawnS2CPacket
                  || packet instanceof PlaySoundS2CPacket
                  || packet instanceof BundleS2CPacket) {
                  this.incoming.add(packet);
               }
            }
         );
   }

   @Override
   public void onDisable() {
      if (this.listener != null) {
         PacketReceiveNettyEvent.TYPE.unregister(this.listener);
      }

      this.listener = null;
      this.spots.clear();
      this.shown.clear();
      this.incoming.clear();
      this.events.clear();
   }

   @Override
   public void onGameLeft() {
      this.spots.clear();
      this.notified.clear();
   }

   @Override
   public void onBlockUpdate(BlockPos pos, BlockState oldState, BlockState newState) {
      if (oldState != newState) {
         MotionScanner.Reason reason = this.classify(oldState, newState);
         if (reason != null) {
            this.events.add(new MotionScanner.Event(reason, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5));
         }
      }
   }

   private MotionScanner.Reason classify(BlockState oldState, BlockState newState) {
      Block oldBlock = oldState.getBlock();
      Block newBlock = newState.getBlock();
      if (natural(oldBlock) || natural(newBlock)) {
         return null;
      }

      if (oldBlock == newBlock) {
         if (newState.contains(Properties.OPEN) && oldState.get(Properties.OPEN) != newState.get(Properties.OPEN)) {
            return newBlock instanceof BarrelBlock
               ? (this.containers.get() ? MotionScanner.Reason.CONTAINER : null)
               : (this.doors.get() ? MotionScanner.Reason.DOOR : null);
         } else if (newBlock instanceof AbstractFurnaceBlock && newState.contains(Properties.LIT)) {
            return this.furnaces.get() && newState.get(Properties.LIT) ? MotionScanner.Reason.FURNACE : null;
         } else if (!newState.contains(Properties.POWERED)
            && !newState.contains(Properties.LIT)
            && !newState.contains(Properties.POWER)
            && !newState.contains(Properties.EXTENDED)) {
            return null;
         } else {
            return this.redstone.get() ? MotionScanner.Reason.REDSTONE : null;
         }
      } else {
         return this.building.get() ? MotionScanner.Reason.BUILD : null;
      }
   }

   private static boolean natural(Block block) {
      return block instanceof FluidBlock
         || block instanceof AbstractFireBlock
         || block instanceof LeavesBlock
         || block instanceof PlantBlock
         || block instanceof AbstractPlantPartBlock
         || block instanceof SpreadableBlock
         || block instanceof FarmlandBlock
         || block instanceof SnowBlock
         || block instanceof IceBlock
         || block instanceof FrostedIceBlock
         || block instanceof VineBlock
         || block instanceof SugarCaneBlock
         || block instanceof CactusBlock
         || block instanceof BambooBlock
         || block instanceof AmethystClusterBlock
         || block instanceof Oxidizable
         || block instanceof CocoaBlock
         || block instanceof ChorusFlowerBlock
         || block instanceof ChorusPlantBlock
         || block instanceof PointedDripstoneBlock
         || block instanceof DaylightDetectorBlock
         || block instanceof TurtleEggBlock
         || block instanceof SculkSpreadable
         || block instanceof BeehiveBlock
         || block instanceof BubbleColumnBlock
         || block instanceof PowderSnowBlock
         || block == Blocks.DIRT
         || block instanceof RedstoneOreBlock
         || block instanceof BigDripleafBlock;
   }

   private void handle(Packet<?> packet) {
      if (packet instanceof BundleS2CPacket bundle) {
         for (Packet<?> inner : bundle.getPackets()) {
            this.handle(inner);
         }
      } else if (packet instanceof BlockEventS2CPacket blockEvent) {
         Block block = blockEvent.getBlock();
         BlockPos pos = blockEvent.getPos();
         if (!(block instanceof ChestBlock) && !(block instanceof EnderChestBlock) && !(block instanceof ShulkerBoxBlock)) {
            if (block instanceof PistonBlock && this.redstone.get()) {
               this.events.add(new MotionScanner.Event(MotionScanner.Reason.REDSTONE, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5));
            }
         } else if (this.containers.get() && blockEvent.getType() == 1 && blockEvent.getData() > 0) {
            this.events.add(new MotionScanner.Event(MotionScanner.Reason.CONTAINER, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5));
         }
      } else if (packet instanceof EntitySpawnS2CPacket spawn && this.entities.get()) {
         EntityType<?> type = spawn.getEntityType();
         MotionScanner.Reason reason = type == EntityType.ITEM || type == EntityType.EXPERIENCE_ORB
            ? MotionScanner.Reason.ITEMS
            : (
               type != EntityType.TNT
                     && type != EntityType.FALLING_BLOCK
                     && type != EntityType.MINECART
                     && type != EntityType.CHEST_MINECART
                     && type != EntityType.HOPPER_MINECART
                     && type != EntityType.TNT_MINECART
                     && type != EntityType.FURNACE_MINECART
                  ? null
                  : MotionScanner.Reason.VEHICLE
            );
         if (reason != null) {
            this.events.add(new MotionScanner.Event(reason, spawn.getX(), spawn.getY(), spawn.getZ()));
         }
      } else if (packet instanceof PlaySoundS2CPacket sound && this.sounds.get() && sound.getCategory() == SoundCategory.BLOCKS) {
         this.events.add(new MotionScanner.Event(MotionScanner.Reason.SOUND, sound.getX(), sound.getY(), sound.getZ()));
      }
   }

   @Override
   public void onTick() {
      if (mc.player != null) {
         Packet<?> packet;
         while ((packet = this.incoming.poll()) != null) {
            this.handle(packet);
         }

         long now = System.currentTimeMillis();
         double near = (double)this.ignoreNear.get().intValue() * this.ignoreNear.get().intValue();

         MotionScanner.Event event;
         while ((event = this.events.poll()) != null) {
            if (!(mc.player.squaredDistanceTo(event.x(), mc.player.getY(), event.z()) < near)) {
               long key = ChunkPos.toLong((int)Math.floor(event.x()) >> 4, (int)Math.floor(event.z()) >> 4);
               MotionScanner.Spot spot = (MotionScanner.Spot)this.spots.computeIfAbsent(key, k -> new MotionScanner.Spot());
               spot.score = spot.score + event.reason().weight;
               spot.ySum = spot.ySum + event.y() * event.reason().weight;
               spot.yWeight = spot.yWeight + event.reason().weight;
               spot.last = now;
               spot.reasons.merge(event.reason(), 1, Integer::sum);
               if (this.notify.get()
                  && spot.score >= this.threshold.get().intValue()
                  && now - this.notified.getOrDefault(key, 0L) > this.cooldown.get().intValue() * 1000L) {
                  this.notified.put(key, now);
                  this.announce(key, spot);
               }
            }
         }

         double factor = Math.exp(-(now - this.lastDecay) / (this.memory.get().intValue() * 1000.0 / 3.0));
         this.lastDecay = now;
         this.spots.values().removeIf(spotx -> {
            spotx.score *= factor;
            return spotx.score < 0.3;
         });
      }
   }

   private void announce(long key, MotionScanner.Spot spot) {
      ChunkPos pos = new ChunkPos(key);
      int x = pos.getStartX() + 8;
      int z = pos.getStartZ() + 8;
      int distance = (int)Math.round(Math.sqrt(mc.player.squaredDistanceTo(x, mc.player.getY(), z)));
      String message = "Activity at "
         + x
         + " "
         + Math.round(spot.ySum / Math.max(1.0E-6, spot.yWeight))
         + " "
         + z
         + " ("
         + distance
         + "m): "
         + summary(spot, 3);
      Notifications.push("Motion Scanner", message, Notifications.Type.WARNING);
      if (this.chat.get()) {
         this.info(message);
      }
   }

   private static String summary(MotionScanner.Spot spot, int max) {
      List<Entry<MotionScanner.Reason, Integer>> entries = new ArrayList<>(spot.reasons.entrySet());
      entries.sort((a, b) -> Double.compare(b.getValue().intValue() * b.getKey().weight, a.getValue().intValue() * a.getKey().weight));
      StringBuilder text = new StringBuilder();

      for (int i = 0; i < entries.size() && i < max; i++) {
         if (i > 0) {
            text.append(" · ");
         }

         text.append(entries.get(i).getValue()).append(' ').append(entries.get(i).getKey().label);
      }

      return text.toString();
   }

   @Override
   public void onRender(Render3D renderer) {
      this.shown.clear();
      if (!this.spots.isEmpty() && mc.player != null) {
         int limit = this.threshold.get();
         ObjectIterator var3 = this.spots.long2ObjectEntrySet().iterator();

         while (var3.hasNext()) {
            it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry<MotionScanner.Spot> entry = (it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry<MotionScanner.Spot>)var3.next();
            MotionScanner.Spot spot = (MotionScanner.Spot)entry.getValue();
            if (!(spot.score < limit * 0.5)) {
               ChunkPos pos = new ChunkPos(entry.getLongKey());
               double heat = Math.min(1.0, Math.max(0.0, (spot.score - limit * 0.5) / (limit * 2.5)));
               double y = spot.ySum / Math.max(1.0E-6, spot.yWeight) + 0.05;
               Color c = this.color.get().lerp(this.hotColor.get(), heat);
               ChunkHighlight.draw(renderer, pos.x, pos.z, y, c, this.beams.get() && spot.score >= limit);
               if (this.tracers.get() && spot.score >= limit) {
                  ChunkHighlight.tracer(renderer, pos.x, pos.z, y, c.scaleAlpha(0.8));
               }

               if (this.labels.get()) {
                  this.shown
                     .add(
                        new MotionScanner.Label(
                           new Vec3d(pos.getStartX() + 8, y + 1.5, pos.getStartZ() + 8), "Activity " + Math.round(spot.score), summary(spot, 3)
                        )
                     );
               }
            }
         }
      }
   }

   @Override
   public boolean isHudOverlayEnabled() {
      return this.isActive() && this.labels.get() && !this.shown.isEmpty();
   }

   @Override
   public void renderHudOverlay(OverlayCanvas canvas, float screenW, float screenH) {
      for (MotionScanner.Label label : this.shown) {
         float[] screen = WorldLabel.project(mc, label.pos(), screenW, screenH);
         if (screen != null) {
            WorldLabel.drawText(canvas, screen[0], screen[1], label.primary(), label.secondary(), 1.0F);
         }
      }
   }

   @Override
   public String getInfoString() {
      int count = 0;
      ObjectIterator var2 = this.spots.values().iterator();

      while (var2.hasNext()) {
         MotionScanner.Spot spot = (MotionScanner.Spot)var2.next();
         if (spot.score >= this.threshold.get().intValue()) {
            count++;
         }
      }

      return count == 0 ? null : String.valueOf(count);
   }

   private record Event(MotionScanner.Reason reason, double x, double y, double z) {
   }

   private record Label(Vec3d pos, String primary, String secondary) {
   }

   private enum Reason {
      CONTAINER("containers opened", 6.0),
      DOOR("doors used", 4.0),
      FURNACE("furnaces running", 3.0),
      BUILD("blocks changed", 3.0),
      REDSTONE("redstone", 1.0),
      VEHICLE("minecarts or TNT", 2.0),
      ITEMS("items dropped", 0.5),
      SOUND("block sounds", 1.0);

      final String label;
      final double weight;

      Reason(String label, double weight) {
         this.label = label;
         this.weight = weight;
      }
   }

   private static final class Spot {
      double score;
      double ySum;
      double yWeight;
      long last;
      final EnumMap<MotionScanner.Reason, Integer> reasons = new EnumMap<>(MotionScanner.Reason.class);
   }
}
