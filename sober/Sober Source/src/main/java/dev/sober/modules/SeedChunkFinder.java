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
import dev.sober.setting.StringSetting;
import dev.sober.util.ChunkScanner;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.random.RandomSplitter;
import net.minecraft.util.math.random.Xoroshiro128PlusPlusRandom;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;

public class SeedChunkFinder extends Module {
   private final Setting<String> seed = this.add(new StringSetting("Server Seed", "The numeric world seed of the server. Re-enable after changing it.", ""));
   private final Setting<Boolean> notify = this.add(new BoolSetting("Notify", "Shows a notification with the coordinates of new suspicious chunks.", true));
   private final Setting<ShapeMode> shapeMode;
   private final Setting<Color> color;
   private final Setting<Integer> renderY;
   private final Set<ChunkPos> suspiciousChunks;
   private final ChunkScanner scanner;
   private volatile RandomSplitter deepslateRandom;

   public SeedChunkFinder() {
      super("Seed Chunk Finder", "Finds player placed deepslate using the server seed.", Category.BASE_FINDING);
      this.group("Render");
      this.shapeMode = this.add(new EnumSetting<>("Shape Mode", "How chunks are drawn.", ShapeMode.Both));
      this.color = this.add(new ColorSetting("Color", "Color of suspicious chunks.", new Color(0, 255, 0, 150)));
      this.renderY = this.add(new IntSetting("Render Y", "Y level the chunk markers are drawn at.", 63, -64, 320));
      this.suspiciousChunks = ConcurrentHashMap.newKeySet();
      this.scanner = new ChunkScanner("SeedChunkFinder", this::analyzeChunk);
   }

   @Override
   public void onEnable() {
      long worldSeed;
      try {
         worldSeed = Long.parseLong(this.seed.get().trim());
      } catch (NumberFormatException e) {
         this.error("Set a valid numeric server seed first.");
         this.setEnabled(false);
         return;
      }

      this.deepslateRandom = new Xoroshiro128PlusPlusRandom(worldSeed).nextSplitter().split("minecraft:deepslate").nextSplitter();
      this.suspiciousChunks.clear();
      this.scanner.start();
      if (mc.world != null) {
         this.scanner.submitLoaded();
      }
   }

   @Override
   public void onDisable() {
      this.scanner.stop();
      this.suspiciousChunks.clear();
   }

   @Override
   public void onGameLeft() {
      this.suspiciousChunks.clear();
   }

   @Override
   public void onChunkLoad(WorldChunk chunk) {
      this.scanner.submit(chunk);
   }

   private boolean shouldBeDeepslate(int x, int y, int z) {
      if (y <= 0) {
         return true;
      }

      if (y >= 8) {
         return false;
      }

      double chance = 1.0 - y / 8.0;
      return this.deepslateRandom.split(x, y, z).nextFloat() < chance;
   }

   private void analyzeChunk(WorldChunk chunk) {
      if (mc.world != null && mc.world.getRegistryKey() == World.OVERWORLD) {
         ChunkPos chunkPos = chunk.getPos();
         Mutable pos = new Mutable();

         for (int x = chunkPos.getStartX(); x < chunkPos.getStartX() + 16; x++) {
            for (int z = chunkPos.getStartZ(); z < chunkPos.getStartZ() + 16; z++) {
               for (int y = 1; y < 8; y++) {
                  pos.set(x, y, z);
                  if (chunk.getBlockState(pos).isOf(Blocks.DEEPSLATE) && !this.shouldBeDeepslate(x, y, z)) {
                     if (this.suspiciousChunks.add(chunkPos) && this.notify.get()) {
                        this.info("Suspicious chunk at X: %d Z: %d", chunkPos.getStartX(), chunkPos.getStartZ());
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   @Override
   public void onRender(Render3D renderer) {
      if (mc.world != null) {
         this.suspiciousChunks.removeIf(p -> !mc.world.getChunkManager().isChunkLoaded(p.x, p.z));
         double y = this.renderY.get().intValue();

         for (ChunkPos pos : this.suspiciousChunks) {
            renderer.box(
               pos.getStartX(),
               y,
               pos.getStartZ(),
               pos.getStartX() + 16,
               y + 0.1,
               pos.getStartZ() + 16,
               this.color.get(),
               this.color.get(),
               this.shapeMode.get()
            );
         }
      }
   }
}
