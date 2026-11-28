package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.IconListSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.EspBoxRenderer;
import com.nexonclient.util.Colors;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.HopperBlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.entity.TrappedChestBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public class BlockEntityEspModule extends Module {
   public final IconListSetting blockEntities;
   public final ModeSetting mode;
   public final SliderSetting range;
   public final SliderSetting highlightAlpha;
   public final BooleanSetting tracers;
   public final BooleanSetting showGhosts;
   public final ColorSetting ghostTint;
   private static BlockEntityEspModule instance;
   private List<BlockEntityEspModule.Found> found = List.of();
   private final Map<BlockPos, String> ghosts = new HashMap<>();
   private int tick;

   public BlockEntityEspModule() {
      super("Block Entity ESP", "RENDER", "Highlights storage blocks and other block entities.");
      instance = this;
      this.blockEntities = this.addSetting(new IconListSetting("Block Entities", "Block entities to highlight."));
      this.mode = this.addSetting(new ModeSetting("Mode", new String[]{"Box", "Outline"}, "Outline"));
      this.range = this.addSetting(new SliderSetting("Range", 16.0F, 512.0F, 128.0F, 8.0F));
      this.highlightAlpha = this.addSetting(new SliderSetting("Alpha", 0.0F, 255.0F, 180.0F, 1.0F));
      this.tracers = this.addSetting(new BooleanSetting("Tracers", false));
      this.showGhosts = this.addSetting(new BooleanSetting("Show Ghosts", true));
      this.ghostTint = this.addSetting(new ColorSetting("Ghost Tint", -922791856));
      this.ghostTint.visibleWhen(this.showGhosts::get);
      this.blockEntities.add("chest", "Chest", Items.CHEST, true, -22016);
      this.blockEntities.add("trapped", "Trapped Chest", Items.TRAPPED_CHEST, true, -65536);
      this.blockEntities.add("ender", "Ender Chest", Items.ENDER_CHEST, true, -8912641);
      this.blockEntities.add("shulker", "Shulker Box", Items.SHULKER_BOX, true, -47873);
      this.blockEntities.add("barrel", "Barrel", Items.BARREL, true, -7842560);
      this.blockEntities.add("spawner", "Spawner", Items.SPAWNER, true, -16711936);
      this.blockEntities.add("hopper", "Hopper", Items.HOPPER, false, -7829368);
      this.blockEntities.add("furnace", "Furnace", Items.FURNACE, false, -7566196);
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(client -> {
         if (instance != null && instance.isEnabled()) {
            instance.scan(client);
         }
      });
      WorldRenderEvents.AFTER_ENTITIES.register(context -> {
         if (instance != null && instance.isEnabled()) {
            instance.render(context);
         }
      });
      ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
         if (instance != null) {
            instance.found = List.of();
            instance.ghosts.clear();
         }
      });
   }

   @Override
   protected void onDisable() {
      this.found = List.of();
   }

   private static String classify(BlockEntity be) {
      if (be instanceof TrappedChestBlockEntity) {
         return "trapped";
      } else if (be instanceof ChestBlockEntity) {
         return "chest";
      } else if (be instanceof EnderChestBlockEntity) {
         return "ender";
      } else if (be instanceof ShulkerBoxBlockEntity) {
         return "shulker";
      } else if (be instanceof BarrelBlockEntity) {
         return "barrel";
      } else if (be instanceof MobSpawnerBlockEntity) {
         return "spawner";
      } else if (be instanceof HopperBlockEntity) {
         return "hopper";
      } else {
         return be instanceof AbstractFurnaceBlockEntity ? "furnace" : null;
      }
   }

   private void scan(MinecraftClient client) {
      if (client.world != null && client.player != null && ++this.tick % 10 == 0) {
         double maxDist = this.range.getFloat();
         int chunks = (int)Math.ceil(maxDist / 16.0) + 1;
         ChunkPos here = client.player.getChunkPos();
         double px = client.player.getX();
         double py = client.player.getY();
         double pz = client.player.getZ();
         double maxSq = maxDist * maxDist;
         ArrayList<BlockEntityEspModule.Found> next = new ArrayList<>();

         for (int cx = here.x - chunks; cx <= here.x + chunks; cx++) {
            for (int cz = here.z - chunks; cz <= here.z + chunks; cz++) {
               WorldChunk chunk = client.world.getChunkManager().getWorldChunk(cx, cz, false);
               if (chunk != null) {
                  if (!this.ghosts.isEmpty()) {
                     int fx = cx;
                     int fz = cz;
                     this.ghosts.keySet().removeIf(p -> p.getX() >> 4 == fx && p.getZ() >> 4 == fz);
                  }

                  for (BlockEntity be : chunk.getBlockEntities().values()) {
                     String key = classify(be);
                     if (key != null) {
                        BlockPos pos = be.getPos();
                        double dx = pos.getX() + 0.5 - px;
                        double dy = pos.getY() + 0.5 - py;
                        double dz = pos.getZ() + 0.5 - pz;
                        if (!(dx * dx + dy * dy + dz * dz > maxSq)) {
                           if (key.equals("chest")
                              || key.equals("trapped")
                              || key.equals("ender")
                              || key.equals("shulker")
                              || key.equals("barrel")
                              || key.equals("spawner")) {
                              this.ghosts.put(pos.toImmutable(), key);
                           }

                           if (this.blockEntities.isEnabled(key)) {
                              next.add(new BlockEntityEspModule.Found(pos.toImmutable(), key));
                           }
                        }
                     }
                  }
               }
            }
         }

         if (this.ghosts.size() > 4000) {
            this.ghosts.clear();
         }

         this.found = next;
      }
   }

   private void render(WorldRenderContext context) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.world != null && client.player != null) {
         if (!this.found.isEmpty() || this.showGhosts.get() && !this.ghosts.isEmpty()) {
            Matrix4f matrix = Esp3D.matrix(context);
            VertexConsumer quads = Esp3D.quads(context);
            VertexConsumer lines = Esp3D.lines(context);
            float alpha = this.highlightAlpha.getFloat() / 255.0F;
            boolean box = this.mode.is("Box");
            boolean tracers = this.tracers.get();

            for (BlockEntityEspModule.Found f : this.found) {
               draw(quads, lines, matrix, f.pos(), this.blockEntities.color(f.key()) | 0xFF000000, alpha, box);
               if (tracers) {
                  EspBoxRenderer.tracerFromEye(
                     lines,
                     matrix,
                     f.pos().getX() + 0.5,
                     f.pos().getY() + 0.5,
                     f.pos().getZ() + 0.5,
                     Colors.withAlpha(this.blockEntities.color(f.key()) | 0xFF000000, Math.min(1.0F, alpha + 0.2F)),
                     1.4F
                  );
               }
            }

            if (this.showGhosts.get()) {
               int tint = this.ghostTint.get();

               for (Entry<BlockPos, String> g : this.ghosts.entrySet()) {
                  if (this.blockEntities.isEnabled(g.getValue())) {
                     BlockPos p = g.getKey();
                     if (client.world.getChunkManager().getWorldChunk(p.getX() >> 4, p.getZ() >> 4, false) == null) {
                        draw(quads, lines, matrix, p, tint | 0xFF000000, alpha * 0.6F, false);
                     }
                  }
               }
            }
         }
      }
   }

   private static void draw(VertexConsumer quads, VertexConsumer lines, Matrix4f m, BlockPos p, int color, float alpha, boolean box) {
      double x = p.getX();
      double y = p.getY();
      double z = p.getZ();
      if (box) {
         EspBoxRenderer.fill(quads, m, x + 0.05, y, z + 0.05, x + 0.95, y + 0.9, z + 0.95, Colors.withAlpha(color, alpha * 0.45F));
      }

      EspBoxRenderer.outline(lines, m, x + 0.05, y, z + 0.05, x + 0.95, y + 0.9, z + 0.95, Colors.withAlpha(color, Math.min(1.0F, alpha + 0.15F)), 2.0F);
   }

   private record Found(BlockPos pos, String key) {
   }
}
