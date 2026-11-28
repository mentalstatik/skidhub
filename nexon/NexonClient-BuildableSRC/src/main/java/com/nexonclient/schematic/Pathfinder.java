package com.nexonclient.schematic;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;

public final class Pathfinder {
   private static final int[][] CARDINAL = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
   private static final int[][] DIAGONAL = new int[][]{{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
   public static int maxDrop = 3;
   public static Predicate<BlockPos> stayOn;
   private static final Map<Long, Boolean> openCache = new HashMap<>();

   private Pathfinder() {
   }

   public static List<BlockPos> find(
      ClientWorld world, BlockPos start, Predicate<BlockPos> goal, ToDoubleFunction<BlockPos> heuristic, Set<BlockPos> avoid, int maxNodes
   ) {
      BlockPos from = standFrom(world, start);
      if (from == null) {
         return null;
      } else {
         openCache.clear();
         PriorityQueue<Pathfinder.Node> open = new PriorityQueue<>();
         Map<Long, Double> best = new HashMap<>();
         open.add(new Pathfinder.Node(from, null, 0.0, heuristic.applyAsDouble(from)));
         best.put(from.asLong(), 0.0);
         int expanded = 0;

         while (!open.isEmpty() && expanded < maxNodes) {
            Pathfinder.Node n = open.poll();
            Double known = best.get(n.pos.asLong());
            if (known == null || !(known < n.g)) {
               if (goal.test(n.pos)) {
                  return unwind(n);
               }

               expanded++;

               for (Pathfinder.Step step : neighbours(world, n.pos)) {
                  BlockPos m = step.pos();
                  if (stayOn == null || stayOn.test(m)) {
                     double cost = step.cost() + (!avoid.contains(m) && !avoid.contains(m.up()) ? 0.0 : 3.0);
                     double g = n.g + cost;
                     Double prev = best.get(m.asLong());
                     if (prev == null || !(prev <= g)) {
                        best.put(m.asLong(), g);
                        open.add(new Pathfinder.Node(m, n, g, g + heuristic.applyAsDouble(m)));
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   private static List<BlockPos> unwind(Pathfinder.Node n) {
      List<BlockPos> out = new ArrayList<>();

      for (Pathfinder.Node c = n; c != null; c = c.parent) {
         out.add(c.pos);
      }

      Collections.reverse(out);
      return out;
   }

   private static List<Pathfinder.Step> neighbours(ClientWorld world, BlockPos p) {
      List<Pathfinder.Step> out = new ArrayList<>(12);
      boolean headroom = passable(world, p.add(0, 2, 0));

      for (int[] d : CARDINAL) {
         BlockPos n = p.add(d[0], 0, d[1]);
         if (standable(world, n)) {
            out.add(new Pathfinder.Step(n, 1.0));
         } else if (headroom && standable(world, n.up())) {
            out.add(new Pathfinder.Step(n.up(), 2.2));
         } else if (passable(world, n) && passable(world, n.up())) {
            for (int k = 1; k <= maxDrop; k++) {
               BlockPos m = n.add(0, -k, 0);
               if (standable(world, m)) {
                  if (k == 1 || openLanding(world, m, p.getY())) {
                     out.add(new Pathfinder.Step(m, 1.0 + 0.6 * k + (k > 3 ? 4.0 * (k - 3) : 0.0)));
                  }
                  break;
               }

               if (!passable(world, m)) {
                  break;
               }
            }
         }
      }

      for (int[] dx : DIAGONAL) {
         BlockPos n = p.add(dx[0], 0, dx[1]);
         if (standable(world, n)) {
            BlockPos a = p.add(dx[0], 0, 0);
            BlockPos b = p.add(0, 0, dx[1]);
            if (passable(world, a) && passable(world, a.up()) && passable(world, b) && passable(world, b.up())) {
               out.add(new Pathfinder.Step(n, 1.42));
            }
         }
      }

      return out;
   }

   private static boolean openLanding(ClientWorld world, BlockPos m, int y) {
      return openCache.computeIfAbsent(m.asLong() * 31L + y, k -> canClimbBack(world, m, y));
   }

   private static boolean canClimbBack(ClientWorld world, BlockPos from, int y) {
      ArrayDeque<BlockPos> todo = new ArrayDeque<>();
      HashSet<Long> seen = new HashSet<>();
      todo.add(from);
      seen.add(from.asLong());

      while (!todo.isEmpty()) {
         if (seen.size() >= 48) {
            return true;
         }

         BlockPos c = todo.poll();
         if (c.getY() >= y) {
            return true;
         }

         boolean headroom = passable(world, c.add(0, 2, 0));

         for (int[] d : CARDINAL) {
            BlockPos n = c.add(d[0], 0, d[1]);
            BlockPos next = standable(world, n) ? n : (headroom && standable(world, n.up()) ? n.up() : null);
            if (next != null && seen.add(next.asLong())) {
               todo.add(next);
            }
         }
      }

      return false;
   }

   public static BlockPos standFrom(ClientWorld world, BlockPos feet) {
      if (!passable(world, feet) && standable(world, feet.up())) {
         return feet.up();
      } else {
         for (int k = 0; k <= 3; k++) {
            BlockPos p = feet.add(0, -k, 0);
            if (standable(world, p)) {
               return p;
            }
         }

         return null;
      }
   }

   public static boolean standable(ClientWorld world, BlockPos feet) {
      BlockPos below = feet.down();
      return passable(world, feet) && passable(world, feet.up()) && solid(world, below, world.getBlockState(below));
   }

   public static boolean passable(ClientWorld world, BlockPos p) {
      BlockState s = world.getBlockState(p);
      Block b = s.getBlock();
      String id = id(b);
      if (b != Blocks.LAVA && !id.contains("fire") && !id.equals("powder_snow") && !id.equals("sweet_berry_bush") && !id.contains("cobweb")) {
         VoxelShape shape = s.getCollisionShape(world, p);
         return shape.isEmpty() || shape.getMax(Axis.Y) <= 0.2;
      } else {
         return false;
      }
   }

   public static boolean solid(ClientWorld world, BlockPos p, BlockState s) {
      VoxelShape shape = s.getCollisionShape(world, p);
      if (!shape.isEmpty() && !(shape.getMax(Axis.Y) < 0.5)) {
         String id = id(s.getBlock());
         return !id.contains("fence") && !id.endsWith("_wall") && !id.equals("magma_block") && !id.equals("cactus") && !id.contains("campfire");
      } else {
         return false;
      }
   }

   public static boolean straightWalk(ClientWorld world, ClientPlayerEntity p, BlockPos c) {
      double sx = p.getX();
      double sz = p.getZ();
      double ex = c.getX() + 0.5;
      double ez = c.getZ() + 0.5;
      double len = Math.hypot(ex - sx, ez - sz);
      if (len < 0.001) {
         return true;
      } else {
         double nx = -(ez - sz) / len * 0.32;
         double nz = (ex - sx) / len * 0.32;
         int steps = (int)Math.ceil(len / 0.25);

         for (int i = 1; i <= steps; i++) {
            double f = (double)i / steps;
            double x = sx + (ex - sx) * f;
            double z = sz + (ez - sz) * f;

            for (int side = -1; side <= 1; side++) {
               BlockPos cell = new BlockPos((int)Math.floor(x + nx * side), c.getY(), (int)Math.floor(z + nz * side));
               if (!standable(world, cell)) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   public static String id(Block b) {
      return Registries.BLOCK.getId(b).getPath();
   }

   private static final class Node implements Comparable<Pathfinder.Node> {
      final BlockPos pos;
      final Pathfinder.Node parent;
      final double g;
      final double f;

      Node(BlockPos pos, Pathfinder.Node parent, double g, double f) {
         this.pos = pos;
         this.parent = parent;
         this.g = g;
         this.f = f;
      }

      public int compareTo(Pathfinder.Node o) {
         return Double.compare(this.f, o.f);
      }
   }

   private record Step(BlockPos pos, double cost) {
   }
}
