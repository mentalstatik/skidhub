package com.nexonclient.render;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.render.StorageESPModule;
import com.nexonclient.util.Colors;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public final class StorageEspRenderer {
   private static final List<StorageEspRenderer.Hit> results = new ArrayList<>();
   private static List<StorageEspRenderer.Draw> draws = List.of();
   private static final Set<BlockPos> interactedBlocks = new HashSet<>();
   private static int tickCounter;

   public static void clear() {
      results.clear();
      draws = List.of();
      interactedBlocks.clear();
   }

   private static StorageESPModule getModule() {
      return (StorageESPModule)NexonClient.moduleManager.find("Storage ESP").orElse(null);
   }

   public static void scan(MinecraftClient client) {
      StorageESPModule module = getModule();
      if (module != null && module.isEnabled()) {
         if (++tickCounter % 20 == 0) {
            results.clear();
            if (client.world != null && client.player != null) {
               float range = module.range.getFloat();
               double rangeSq = range * range;
               int chunkRadius = (int)Math.ceil(range / 16.0) + 1;
               int centerX = (int)Math.floor(client.player.getX()) >> 4;
               int centerZ = (int)Math.floor(client.player.getZ()) >> 4;

               for (int cx = centerX - chunkRadius; cx <= centerX + chunkRadius; cx++) {
                  for (int cz = centerZ - chunkRadius; cz <= centerZ + chunkRadius; cz++) {
                     WorldChunk chunk = client.world.getChunk(cx, cz);
                     if (chunk != null) {
                        for (BlockEntity be : chunk.getBlockEntities().values()) {
                           StorageESPModule.StorageType type = StorageESPModule.classify(be.getCachedState().getBlock());
                           if (type != null && module.isTypeEnabled(type)) {
                              BlockPos pos = be.getPos();
                              if (!(client.player.squaredDistanceTo(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > rangeSq)) {
                                 results.add(new StorageEspRenderer.Hit(pos.getX(), pos.getY(), pos.getZ(), type));
                              }
                           }
                        }
                     }
                  }
               }

               draws = buildDraws(client, module);
            }
         }
      }
   }

   private static List<StorageEspRenderer.Draw> buildDraws(MinecraftClient client, StorageESPModule module) {
      List<StorageEspRenderer.Draw> out = new ArrayList<>(results.size());

      for (StorageEspRenderer.Hit hit : results) {
         BlockPos pos = new BlockPos(hit.x(), hit.y(), hit.z());
         BlockState state = client.world.getBlockState(pos);
         VoxelShape shape = state.getOutlineShape(client.world, pos);
         if (shape.isEmpty()) {
            shape = VoxelShapes.fullCube();
         }

         boolean chest = state.getBlock() instanceof ChestBlock;
         if (chest && state.contains(ChestBlock.CHEST_TYPE)) {
            ChestType chestType = state.get(ChestBlock.CHEST_TYPE);
            if (chestType != ChestType.SINGLE) {
               if (chestType == ChestType.RIGHT) {
                  continue;
               }

               Direction dir = ChestBlock.getFacing(state);
               BlockPos other = pos.offset(dir);
               VoxelShape otherShape = client.world
                  .getBlockState(other)
                  .getOutlineShape(client.world, other)
                  .offset(dir.getOffsetX(), dir.getOffsetY(), dir.getOffsetZ());
               shape = VoxelShapes.union(shape, otherShape);
            }
         }

         VoxelShape s = shape.offset(pos.getX(), pos.getY(), pos.getZ());
         List<Box> list = s.getBoundingBoxes();
         Box bounds = s.getBoundingBox();
         Box latch = null;
         String id = state.toString();
         if (chest || id.contains("ender_chest")) {
            latch = latch(bounds, facing(id));
         }

         out.add(new StorageEspRenderer.Draw(pos, list.toArray(new Box[0]), latch, module.colorOf(hit.type()), bounds.getCenter()));
      }

      return out;
   }

   public static void render(WorldRenderContext context) {
      StorageESPModule module = getModule();
      List<StorageEspRenderer.Draw> list = draws;
      if (module != null && module.isEnabled() && !list.isEmpty()) {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.world != null && client.player != null) {
            Matrix4f matrix = Esp3D.matrix(context);
            VertexConsumer quads = Esp3D.quads(context);
            VertexConsumer lines = Esp3D.lines(context);
            float strength = module.fillOpacity.getFloat() / 100.0F;
            boolean hideOpened = module.hideOpened.get();
            boolean tracers = module.tracers.get();

            for (StorageEspRenderer.Draw d : list) {
               if (!hideOpened || !interactedBlocks.contains(d.pos())) {
                  int color = d.color();
                  int fill = Colors.withAlpha(color, Math.min(1.0F, strength));

                  for (Box b : d.boxes()) {
                     EspBoxRenderer.fillSolid(quads, matrix, b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ, fill);
                  }

                  Box latch = d.latch();
                  if (latch != null) {
                     EspBoxRenderer.fillSolid(
                        quads,
                        matrix,
                        latch.minX,
                        latch.minY,
                        latch.minZ,
                        latch.maxX,
                        latch.maxY,
                        latch.maxZ,
                        Colors.withAlpha(Colors.lighten(color, 0.45F), Math.min(1.0F, strength + 0.25F))
                     );
                  }

                  if (tracers) {
                     Vec3d c = d.center();
                     EspBoxRenderer.tracerFromEye(lines, matrix, c.x, c.y, c.z, color, 1.2F);
                  }
               }
            }
         }
      }
   }

   private static Direction facing(String state) {
      for (Direction d : new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}) {
         if (state.contains("facing=" + d.toString())) {
            return d;
         }
      }

      return null;
   }

   private static Box latch(Box body, Direction front) {
      if (front == null) {
         return null;
      } else {
         double px = 0.0625;
         double y1 = body.minY + 7.0 * px;
         double y2 = body.minY + 11.0 * px;
         double cx = (body.minX + body.maxX) * 0.5;
         double cz = (body.minZ + body.maxZ) * 0.5;

         return switch (front) {
            case NORTH -> new Box(cx - px, y1, body.minZ - px, cx + px, y2, body.minZ);
            case SOUTH -> new Box(cx - px, y1, body.maxZ, cx + px, y2, body.maxZ + px);
            case WEST -> new Box(body.minX - px, y1, cz - px, body.minX, y2, cz + px);
            case EAST -> new Box(body.maxX, y1, cz - px, body.maxX + px, y2, cz + px);
            default -> null;
         };
      }
   }

   public static void trackInteraction(BlockPos pos) {
      if (pos != null) {
         interactedBlocks.add(pos.toImmutable());
      }
   }

   public static boolean isInteracted(BlockPos pos) {
      return interactedBlocks.contains(pos);
   }

   private record Draw(BlockPos pos, Box[] boxes, Box latch, int color, Vec3d center) {
   }

   private record Hit(int x, int y, int z, StorageESPModule.StorageType type) {
   }
}
