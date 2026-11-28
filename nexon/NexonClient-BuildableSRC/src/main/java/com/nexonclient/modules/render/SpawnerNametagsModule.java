package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;

public class SpawnerNametagsModule extends Module {
   public final SliderSetting range;
   public final SliderSetting scale;
   public final BooleanSetting throughWalls;
   public final BooleanSetting distance;
   public final SliderSetting background;
   private final List<SpawnerNametagsModule.Spawner> spawners = new ArrayList<>();
   private int tickCounter;

   public SpawnerNametagsModule() {
      super("Spawner Nametags", "RENDER", "Shows a plate above spawners with the mob they spawn.");
      this.range = this.addSetting(new SliderSetting("Range", 8.0F, 128.0F, 48.0F, 4.0F, " blocks"));
      this.scale = this.addSetting(new SliderSetting("Size", 0.5F, 2.5F, 1.0F, 0.05F, "x"));
      this.throughWalls = this.addSetting(new BooleanSetting("Through walls", true));
      this.distance = this.addSetting(new BooleanSetting("Show distance", false));
      this.background = this.addSetting(new SliderSetting("Background opacity", 20.0F, 100.0F, 75.0F, 5.0F, "%"));
   }

   public List<SpawnerNametagsModule.Spawner> getSpawners() {
      return this.spawners;
   }

   @Override
   protected void onDisable() {
      this.spawners.clear();
      this.tickCounter = 0;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null && mc.player != null) {
         if (++this.tickCounter % 10 == 0) {
            this.spawners.clear();
            int chunks = (int)Math.ceil(this.range.getFloat() / 16.0F);
            int pcx = mc.player.getBlockX() >> 4;
            int pcz = mc.player.getBlockZ() >> 4;
            double rangeSq = this.range.getFloat() * this.range.getFloat();

            for (int cx = pcx - chunks; cx <= pcx + chunks; cx++) {
               for (int cz = pcz - chunks; cz <= pcz + chunks; cz++) {
                  WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(cx, cz, false);
                  if (chunk != null) {
                     for (BlockEntity be : chunk.getBlockEntities().values()) {
                        if (be instanceof MobSpawnerBlockEntity spawner) {
                           BlockPos pos = be.getPos();
                           if (!(mc.player.squaredDistanceTo(pos.toCenterPos()) > rangeSq)) {
                              Entity mob = renderedEntity(spawner, pos);
                              this.spawners
                                 .add(new SpawnerNametagsModule.Spawner(pos, mob == null ? "Empty" : mob.getType().getName().getString(), mobColor(mob)));
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static Entity renderedEntity(MobSpawnerBlockEntity spawner, BlockPos pos) {
      try {
         return spawner.getLogic().getRenderedEntity(MinecraftClient.getInstance().world, pos);
      } catch (Throwable var3) {
         return null;
      }
   }

   private static int mobColor(Entity e) {
      if (e == null) {
         return -6643546;
      } else {
         return switch (e.getType().getSpawnGroup()) {
            case MONSTER -> -38037;
            case CREATURE -> -8592501;
            case WATER_CREATURE, WATER_AMBIENT, UNDERGROUND_WATER_CREATURE, AXOLOTLS -> -10696449;
            default -> -3563265;
         };
      }
   }

   public record Spawner(BlockPos pos, String mob, int color) {
   }
}
