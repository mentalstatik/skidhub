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
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.KelpBlock;
import net.minecraft.block.TwistingVinesBlock;
import net.minecraft.block.TwistingVinesPlantBlock;
import net.minecraft.block.VineBlock;
import net.minecraft.block.WeepingVinesBlock;
import net.minecraft.block.WeepingVinesPlantBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.PillagerEntity;
import net.minecraft.entity.mob.ZombieVillagerEntity;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.passive.WanderingTraderEntity;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class SuspiciousESP extends Module {
   private final Setting<Boolean> wanderingTraders;
   private final Setting<Boolean> villagers;
   private final Setting<Boolean> llamas;
   private final Setting<Boolean> pillagers;
   private final Setting<Boolean> deepslate;
   private final Setting<Boolean> rotatedDeepslate;
   private final Setting<Integer> deepslateMinY;
   private final Setting<Integer> deepslateMaxY;
   private final Setting<Boolean> vines;
   private final Setting<Boolean> amethyst;
   private final Setting<Boolean> kelp;
   private final Setting<Integer> kelpThreshold;
   private final Setting<ShapeMode> shapeMode;
   private final Setting<Boolean> tracers;
   private final Setting<Color> traderColor;
   private final Setting<Color> villagerColor;
   private final Setting<Color> llamaColor;
   private final Setting<Color> deepslateColor;
   private final Setting<Color> rotatedColor;
   private final Setting<Color> vineColor;
   private final Setting<Color> amethystColor;
   private final Setting<Color> kelpColor;
   private final Map<ChunkPos, Map<BlockPos, SuspiciousESP.BlockType>> blocks;
   private final Set<ChunkPos> kelpChunks;
   private int ticks;
   private final ChunkScanner scanner;

   public SuspiciousESP() {
      super("Suspicious ESP", "Highlights suspicious entities and blocks.", Category.BASE_FINDING);
      this.group("Entities");
      this.wanderingTraders = this.add(new BoolSetting("Wandering Traders", "Highlights wandering traders.", true));
      this.villagers = this.add(new BoolSetting("Villagers", "Villagers and zombie villagers.", true));
      this.llamas = this.add(new BoolSetting("Llamas", "Highlights llamas.", true));
      this.pillagers = this.add(new BoolSetting("Pillagers", "Highlights pillagers.", true));
      this.group("Blocks");
      this.deepslate = this.add(new BoolSetting("Deepslate", "Deepslate inside the Y range (doesn't generate above Y 8).", true)).onChanged(v -> this.rescan());
      this.rotatedDeepslate = this.add(new BoolSetting("Rotated Deepslate", "Sideways placed deepslate inside the Y range.", true))
         .onChanged(v -> this.rescan());
      this.deepslateMinY = this.add(new IntSetting("Deepslate Min Y", "Lower end of the deepslate Y range.", 16, -64, 320))
         .visible(() -> this.deepslate.get() || this.rotatedDeepslate.get())
         .onChanged(v -> this.rescan());
      this.deepslateMaxY = this.add(new IntSetting("Deepslate Max Y", "Upper end of the deepslate Y range.", 128, -64, 320))
         .visible(() -> this.deepslate.get() || this.rotatedDeepslate.get())
         .onChanged(v -> this.rescan());
      this.vines = this.add(new BoolSetting("Vines", "Vines, twisting and weeping vines.", true)).onChanged(v -> this.rescan());
      this.amethyst = this.add(new BoolSetting("Amethyst Clusters", "Highlights amethyst clusters.", true)).onChanged(v -> this.rescan());
      this.kelp = this.add(new BoolSetting("Kelp Chunks", "Chunks with lots of fully grown kelp.", true)).onChanged(v -> this.rescan());
      this.kelpThreshold = this.add(new IntSetting("Kelp Threshold", "Fully grown kelp needed to mark a chunk.", 10, 1, 50))
         .visible(this.kelp::get)
         .onChanged(v -> this.rescan());
      this.group("Render");
      this.shapeMode = this.add(new EnumSetting<>("Shape Mode", "How boxes are drawn.", ShapeMode.Both));
      this.tracers = this.add(new BoolSetting("Tracers", "Draws lines to everything found.", false));
      this.traderColor = this.add(new ColorSetting("Trader Color", "Wandering traders and pillagers.", new Color(255, 0, 0, 150)));
      this.villagerColor = this.add(new ColorSetting("Villager Color", "Villagers and zombie villagers.", new Color(0, 255, 0, 150)));
      this.llamaColor = this.add(new ColorSetting("Llama Color", "Llamas.", new Color(255, 165, 0, 150)));
      this.deepslateColor = this.add(new ColorSetting("Deepslate Color", "Deepslate.", new Color(0, 200, 255, 150)));
      this.rotatedColor = this.add(new ColorSetting("Rotated Color", "Rotated deepslate.", new Color(255, 0, 255, 150)));
      this.vineColor = this.add(new ColorSetting("Vine Color", "Vines.", new Color(0, 255, 0, 150)));
      this.amethystColor = this.add(new ColorSetting("Amethyst Color", "Amethyst clusters.", new Color(180, 0, 255, 150)));
      this.kelpColor = this.add(new ColorSetting("Kelp Color", "Kelp chunks.", new Color(0, 255, 255, 150)));
      this.blocks = new ConcurrentHashMap<>();
      this.kelpChunks = ConcurrentHashMap.newKeySet();
      this.scanner = new ChunkScanner("SuspiciousESP", this::scanChunk);
   }

   @Override
   public void onEnable() {
      this.blocks.clear();
      this.kelpChunks.clear();
      this.scanner.start();
      if (mc.world != null) {
         this.scanner.submitLoaded();
      }
   }

   @Override
   public void onDisable() {
      this.scanner.stop();
      this.blocks.clear();
      this.kelpChunks.clear();
   }

   private void rescan() {
      if (this.isActive()) {
         this.onEnable();
      }
   }

   @Override
   public void onGameLeft() {
      this.blocks.clear();
      this.kelpChunks.clear();
   }

   @Override
   public void onChunkLoad(WorldChunk chunk) {
      this.scanner.submit(chunk);
   }

   @Override
   public void onBlockUpdate(BlockPos pos, BlockState oldState, BlockState newState) {
      SuspiciousESP.BlockType type = this.classify(newState, pos.getY());
      ChunkPos chunk = new ChunkPos(pos);
      if (type != null) {
         this.blocks.computeIfAbsent(chunk, k -> new ConcurrentHashMap<>()).put(pos.toImmutable(), type);
      } else {
         Map<BlockPos, SuspiciousESP.BlockType> map = this.blocks.get(chunk);
         if (map != null) {
            map.remove(pos);
         }
      }
   }

   @Override
   public void onTick() {
      if (++this.ticks % 100 == 0 && mc.player != null && mc.world != null) {
         ChunkPos here = mc.player.getChunkPos();
         int keep = mc.options.getClampedViewDistance() + 2;
         this.blocks
            .keySet()
            .removeIf(p -> (Math.abs(p.x - here.x) > keep || Math.abs(p.z - here.z) > keep) && !mc.world.getChunkManager().isChunkLoaded(p.x, p.z));
         this.kelpChunks.removeIf(p -> (Math.abs(p.x - here.x) > keep || Math.abs(p.z - here.z) > keep) && !mc.world.getChunkManager().isChunkLoaded(p.x, p.z));
      }
   }

   private void scanChunk(WorldChunk chunk) {
      if (mc.world != null) {
         ChunkPos chunkPos = chunk.getPos();
         ChunkSection[] sections = chunk.getSectionArray();
         int bottomSection = chunk.getBottomSectionCoord();
         Map<BlockPos, SuspiciousESP.BlockType> found = new HashMap<>();
         int grownKelp = 0;

         for (int i = 0; i < sections.length; i++) {
            ChunkSection section = sections[i];
            if (section != null && !section.isEmpty()) {
               int sectionY = bottomSection + i << 4;
               if (section.hasAny(s -> this.isRelevant(s.getBlock()))) {
                  for (int x = 0; x < 16; x++) {
                     for (int y = 0; y < 16; y++) {
                        for (int z = 0; z < 16; z++) {
                           BlockState state = section.getBlockState(x, y, z);
                           int blockY = sectionY + y;
                           SuspiciousESP.BlockType type = this.classify(state, blockY);
                           if (type != null) {
                              found.put(new BlockPos(chunkPos.getStartX() + x, blockY, chunkPos.getStartZ() + z), type);
                           }

                           if (this.kelp.get() && state.isOf(Blocks.KELP) && (Integer)state.get(KelpBlock.AGE) == 25) {
                              grownKelp++;
                           }
                        }
                     }
                  }
               }
            }
         }

         if (found.isEmpty()) {
            this.blocks.remove(chunkPos);
         } else {
            this.blocks.put(chunkPos, new ConcurrentHashMap<>(found));
         }

         if (this.kelp.get() && grownKelp >= this.kelpThreshold.get()) {
            this.kelpChunks.add(chunkPos);
         } else {
            this.kelpChunks.remove(chunkPos);
         }
      }
   }

   private boolean isRelevant(Block block) {
      return block == Blocks.KELP || block == Blocks.AMETHYST_CLUSTER || isVine(block) || isDeepslateType(block);
   }

   private SuspiciousESP.BlockType classify(BlockState state, int y) {
      Block block = state.getBlock();
      if (this.amethyst.get() && block == Blocks.AMETHYST_CLUSTER) {
         return SuspiciousESP.BlockType.AMETHYST;
      } else if (this.vines.get() && isVine(block)) {
         return SuspiciousESP.BlockType.VINE;
      } else {
         boolean inRange = y >= this.deepslateMinY.get() && y <= this.deepslateMaxY.get();
         if (!inRange) {
            return null;
         } else if (this.rotatedDeepslate.get() && isDeepslateType(block) && state.contains(Properties.AXIS) && state.get(Properties.AXIS) != Axis.Y) {
            return SuspiciousESP.BlockType.ROTATED_DEEPSLATE;
         } else {
            return this.deepslate.get() && block == Blocks.DEEPSLATE ? SuspiciousESP.BlockType.DEEPSLATE : null;
         }
      }
   }

   private static boolean isDeepslateType(Block block) {
      return block == Blocks.DEEPSLATE
         || block == Blocks.POLISHED_DEEPSLATE
         || block == Blocks.DEEPSLATE_BRICKS
         || block == Blocks.DEEPSLATE_TILES
         || block == Blocks.CHISELED_DEEPSLATE;
   }

   private static boolean isVine(Block block) {
      return block instanceof VineBlock
         || block instanceof TwistingVinesBlock
         || block instanceof TwistingVinesPlantBlock
         || block instanceof WeepingVinesBlock
         || block instanceof WeepingVinesPlantBlock;
   }

   @Override
   public void onRender(Render3D renderer) {
      if (mc.world != null && mc.player != null) {
         int playerChunkX = mc.player.getBlockX() >> 4;
         int playerChunkZ = mc.player.getBlockZ() >> 4;
         int viewDistance = mc.options.getClampedViewDistance();

         for (Entry<ChunkPos, Map<BlockPos, SuspiciousESP.BlockType>> chunk : this.blocks.entrySet()) {
            ChunkPos chunkPos = chunk.getKey();
            if (Math.abs(chunkPos.x - playerChunkX) <= viewDistance && Math.abs(chunkPos.z - playerChunkZ) <= viewDistance) {
               for (Entry<BlockPos, SuspiciousESP.BlockType> entry : chunk.getValue().entrySet()) {
                  BlockPos pos = entry.getKey();
                  Color color = this.blockColor(entry.getValue());
                  renderer.box(pos, color, color, this.shapeMode.get());
                  if (this.tracers.get()) {
                     renderer.tracer(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, color);
                  }
               }
            }
         }

         if (this.kelp.get()) {
            for (ChunkPos pos : this.kelpChunks) {
               if (Math.abs(pos.x - playerChunkX) <= viewDistance && Math.abs(pos.z - playerChunkZ) <= viewDistance) {
                  renderer.box(
                     pos.getStartX(),
                     63.0,
                     pos.getStartZ(),
                     pos.getStartX() + 16,
                     63.1,
                     pos.getStartZ() + 16,
                     this.kelpColor.get(),
                     this.kelpColor.get(),
                     this.shapeMode.get()
                  );
               }
            }
         }

         for (Entity entity : mc.world.getEntities()) {
            Color color = this.entityColor(entity);
            if (color != null) {
               Box box = entity.getBoundingBox();
               renderer.box(box, color, color, this.shapeMode.get());
               if (this.tracers.get()) {
                  renderer.tracer(box.getCenter().x, box.getCenter().y, box.getCenter().z, color);
               }
            }
         }
      }
   }

   private Color entityColor(Entity entity) {
      if (this.wanderingTraders.get() && entity instanceof WanderingTraderEntity) {
         return this.traderColor.get();
      } else if (this.pillagers.get() && entity instanceof PillagerEntity) {
         return this.traderColor.get();
      } else if (!this.villagers.get() || !(entity instanceof VillagerEntity) && !(entity instanceof ZombieVillagerEntity)) {
         return this.llamas.get() && entity instanceof LlamaEntity ? this.llamaColor.get() : null;
      } else {
         return this.villagerColor.get();
      }
   }

   private Color blockColor(SuspiciousESP.BlockType type) {
      return switch (type) {
         case DEEPSLATE -> (Color)this.deepslateColor.get();
         case ROTATED_DEEPSLATE -> (Color)this.rotatedColor.get();
         case VINE -> (Color)this.vineColor.get();
         case AMETHYST -> (Color)this.amethystColor.get();
      };
   }

   private enum BlockType {
      DEEPSLATE,
      ROTATED_DEEPSLATE,
      VINE,
      AMETHYST;
   }
}
