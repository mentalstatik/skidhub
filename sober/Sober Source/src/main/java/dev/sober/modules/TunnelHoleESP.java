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
import dev.sober.util.Shafts;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;

public class TunnelHoleESP extends Module {
   private final Setting<Integer> minDepth = this.add(new IntSetting("Min Depth", "Minimum height of a shaft to be shown.", 4, 1, 20))
      .onChanged(v -> this.rescan());
   private final Setting<Boolean> holes1x1 = this.add(new BoolSetting("1x1 Holes", "Shows 1x1 shafts.", true)).onChanged(v -> this.rescan());
   private final Setting<Boolean> holes3x1 = this.add(new BoolSetting("3x1 Holes", "Shows 3x1 shafts.", true)).onChanged(v -> this.rescan());
   private final Setting<ShapeMode> shapeMode;
   private final Setting<Color> color1x1;
   private final Setting<Color> color3x1;
   private final Map<ChunkPos, List<Shafts.Shaft>> holes;
   private int ticks;
   private final ChunkScanner scanner;

   public TunnelHoleESP() {
      super("Tunnel Hole ESP", "Shows long vertical 1x1 and 3x1 shafts to check if someone already found a base.", Category.BASE_FINDING);
      this.group("Render");
      this.shapeMode = this.add(new EnumSetting<>("Shape Mode", "How shafts are drawn.", ShapeMode.Both));
      this.color1x1 = this.add(new ColorSetting("1x1 Color", "Color of 1x1 shafts.", new Color(255, 0, 0, 150)));
      this.color3x1 = this.add(new ColorSetting("3x1 Color", "Color of 3x1 shafts.", new Color(255, 165, 0, 150)));
      this.holes = new ConcurrentHashMap<>();
      this.scanner = new ChunkScanner("TunnelHoleESP", this::scanChunk);
   }

   @Override
   public void onEnable() {
      this.holes.clear();
      this.scanner.start();
      if (mc.world != null) {
         this.scanner.submitLoaded();
      }
   }

   @Override
   public void onDisable() {
      this.scanner.stop();
      this.holes.clear();
   }

   private void rescan() {
      if (this.isActive()) {
         this.onEnable();
      }
   }

   @Override
   public void onGameLeft() {
      this.holes.clear();
   }

   @Override
   public void onChunkLoad(WorldChunk chunk) {
      this.scanner.submit(chunk);
   }

   @Override
   public void onTick() {
      if (++this.ticks % 100 == 0 && mc.player != null && mc.world != null) {
         ChunkPos here = mc.player.getChunkPos();
         int keep = mc.options.getClampedViewDistance() + 2;
         this.holes
            .keySet()
            .removeIf(p -> (Math.abs(p.x - here.x) > keep || Math.abs(p.z - here.z) > keep) && !mc.world.getChunkManager().isChunkLoaded(p.x, p.z));
      }
   }

   private void scanChunk(WorldChunk chunk) {
      if (mc.world != null && this.isActive()) {
         ChunkPos chunkPos = chunk.getPos();
         List<Shafts.Shaft> found = Shafts.find(mc.world, chunkPos, this.minDepth.get(), this.holes1x1.get(), this.holes3x1.get());
         if (found.isEmpty()) {
            this.holes.remove(chunkPos);
         } else {
            this.holes.put(chunkPos, found);
         }
      }
   }

   @Override
   public void onRender(Render3D renderer) {
      if (mc.world != null && mc.player != null) {
         int playerChunkX = mc.player.getBlockX() >> 4;
         int playerChunkZ = mc.player.getBlockZ() >> 4;
         int viewDistance = mc.options.getClampedViewDistance();

         for (Entry<ChunkPos, List<Shafts.Shaft>> entry : this.holes.entrySet()) {
            ChunkPos pos = entry.getKey();
            if (Math.abs(pos.x - playerChunkX) <= viewDistance && Math.abs(pos.z - playerChunkZ) <= viewDistance) {
               for (Shafts.Shaft hole : entry.getValue()) {
                  Color color = hole.shape() == Shafts.Shape.ONE ? this.color1x1.get() : this.color3x1.get();
                  renderer.box(
                     hole.x(),
                     hole.minY(),
                     hole.z(),
                     hole.x() + hole.shape().sizeX,
                     hole.maxY(),
                     hole.z() + hole.shape().sizeZ,
                     color,
                     color,
                     this.shapeMode.get()
                  );
               }
            }
         }
      }
   }
}
