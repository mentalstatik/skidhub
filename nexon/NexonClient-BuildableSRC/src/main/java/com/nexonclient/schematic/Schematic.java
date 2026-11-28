package com.nexonclient.schematic;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Property;

public final class Schematic {
   public final String name;
   public final int sizeX;
   public final int sizeY;
   public final int sizeZ;
   public final List<Schematic.Block> blocks;
   public final int unknown;
   private static Map<String, net.minecraft.block.Block> blocksById;

   private Schematic(String name, int sizeX, int sizeY, int sizeZ, List<Schematic.Block> blocks, int unknown) {
      this.name = name;
      this.sizeX = sizeX;
      this.sizeY = sizeY;
      this.sizeZ = sizeZ;
      this.blocks = List.copyOf(blocks);
      this.unknown = unknown;
   }

   public static Schematic load(Path file) throws IOException {
      Map<String, Object> root = Nbt.read(file);
      String name = file.getFileName().toString();
      if (root.containsKey("Regions")) {
         return litematic(name, root);
      } else {
         Map<String, Object> s = root.containsKey("Schematic") ? Nbt.map(root.get("Schematic")) : root;
         if (!s.containsKey("Blocks") && !s.containsKey("BlockData")) {
            throw new IOException("only .litematic and .schem (Sponge) files are supported");
         } else {
            return sponge(name, s);
         }
      }
   }

   private static Schematic sponge(String name, Map<String, Object> s) throws IOException {
      int w = Nbt.num(s.get("Width")) & 65535;
      int h = Nbt.num(s.get("Height")) & 65535;
      int l = Nbt.num(s.get("Length")) & 65535;
      Map<String, Object> palette;
      Object data;
      if (s.get("Blocks") instanceof Map) {
         Map<String, Object> blocks = Nbt.map(s.get("Blocks"));
         palette = Nbt.map(blocks.get("Palette"));
         data = blocks.get("Data");
      } else {
         palette = Nbt.map(s.get("Palette"));
         data = s.get("BlockData");
      }

      if (!(data instanceof byte[] bytes)) {
         throw new IOException("schematic has no block data");
      } else {
         int max = 0;

         for (Object v : palette.values()) {
            max = Math.max(max, Nbt.num(v));
         }

         BlockState[] states = new BlockState[max + 1];
         String[] ids = new String[max + 1];
         int unknown = 0;

         for (Entry<String, Object> e : palette.entrySet()) {
            int id = Nbt.num(e.getValue());
            String key = e.getKey();
            int bracket = key.indexOf(91);
            String blockId = bracket < 0 ? key : key.substring(0, bracket);
            Map<String, String> props = new HashMap<>();
            if (bracket >= 0 && key.endsWith("]")) {
               for (String pair : key.substring(bracket + 1, key.length() - 1).split(",")) {
                  int eq = pair.indexOf(61);
                  if (eq > 0) {
                     props.put(pair.substring(0, eq), pair.substring(eq + 1));
                  }
               }
            }

            states[id] = state(blockId, props);
            ids[id] = blockId;
         }

         List<Schematic.Block> out = new ArrayList<>();
         int i = 0;
         int index = 0;

         while (i < bytes.length) {
            int value = 0;
            int shift = 0;

            byte b;
            do {
               b = bytes[i++];
               value |= (b & 127) << shift;
               shift += 7;
            } while ((b & 128) != 0 && i < bytes.length);

            int x = index % w;
            int z = index / w % l;
            int y = index / (w * l);
            index++;
            if (value < states.length) {
               BlockState st = states[value];
               if (st == null) {
                  if (ids[value] != null && !isAirId(ids[value])) {
                     unknown++;
                  }
               } else if (!st.isAir()) {
                  out.add(new Schematic.Block(x, y, z, st, ids[value]));
               }
            }
         }

         return new Schematic(name, w, h, l, out, unknown);
      }
   }

   private static Schematic litematic(String name, Map<String, Object> root) {
      List<Schematic.Block> raw = new ArrayList<>();
      int minX = Integer.MAX_VALUE;
      int minY = Integer.MAX_VALUE;
      int minZ = Integer.MAX_VALUE;
      int maxX = Integer.MIN_VALUE;
      int maxY = Integer.MIN_VALUE;
      int maxZ = Integer.MIN_VALUE;
      int unknown = 0;

      for (Object o : Nbt.map(root.get("Regions")).values()) {
         Map<String, Object> region = Nbt.map(o);
         Map<String, Object> pos = Nbt.map(region.get("Position"));
         Map<String, Object> size = Nbt.map(region.get("Size"));
         int sx = Nbt.num(size.get("x"));
         int sy = Nbt.num(size.get("y"));
         int sz = Nbt.num(size.get("z"));
         int ax = Math.abs(sx);
         int ay = Math.abs(sy);
         int az = Math.abs(sz);
         if (ax != 0 && ay != 0 && az != 0) {
            int ox = Nbt.num(pos.get("x")) + (sx < 0 ? sx + 1 : 0);
            int oy = Nbt.num(pos.get("y")) + (sy < 0 ? sy + 1 : 0);
            int oz = Nbt.num(pos.get("z")) + (sz < 0 ? sz + 1 : 0);
            minX = Math.min(minX, ox);
            minY = Math.min(minY, oy);
            minZ = Math.min(minZ, oz);
            maxX = Math.max(maxX, ox + ax - 1);
            maxY = Math.max(maxY, oy + ay - 1);
            maxZ = Math.max(maxZ, oz + az - 1);
            List<Object> palette = Nbt.list(region.get("BlockStatePalette"));
            BlockState[] states = new BlockState[palette.size()];
            String[] ids = new String[palette.size()];

            for (int p = 0; p < palette.size(); p++) {
               Map<String, Object> entry = Nbt.map(palette.get(p));
               String blockId = String.valueOf(entry.get("Name"));
               Map<String, String> props = new HashMap<>();

               for (Entry<String, Object> e : Nbt.map(entry.get("Properties")).entrySet()) {
                  props.put(e.getKey(), String.valueOf(e.getValue()));
               }

               states[p] = state(blockId, props);
               ids[p] = blockId;
            }

            if (region.get("BlockStates") instanceof long[] longs && !palette.isEmpty()) {
               int bits = Math.max(2, 32 - Integer.numberOfLeadingZeros(palette.size() - 1));
               long mask = (1L << bits) - 1L;

               for (int y = 0; y < ay; y++) {
                  for (int z = 0; z < az; z++) {
                     for (int x = 0; x < ax; x++) {
                        long idx = ((long)y * az + z) * ax + x;
                        int v = packed(longs, idx, bits, mask);
                        if (v >= 0 && v < states.length) {
                           if (states[v] == null) {
                              if (!isAirId(ids[v])) {
                                 unknown++;
                              }
                           } else if (!states[v].isAir()) {
                              raw.add(new Schematic.Block(ox + x, oy + y, oz + z, states[v], ids[v]));
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      if (minX == Integer.MAX_VALUE) {
         return new Schematic(name, 0, 0, 0, List.of(), unknown);
      } else {
         List<Schematic.Block> out = new ArrayList<>(raw.size());

         for (Schematic.Block b : raw) {
            out.add(new Schematic.Block(b.x() - minX, b.y() - minY, b.z() - minZ, b.state(), b.id()));
         }

         return new Schematic(name, maxX - minX + 1, maxY - minY + 1, maxZ - minZ + 1, out, unknown);
      }
   }

   private static int packed(long[] longs, long index, int bits, long mask) {
      long startBit = index * bits;
      int start = (int)(startBit >> 6);
      int end = (int)((index + 1L) * bits - 1L >> 6);
      int offset = (int)(startBit & 63L);
      if (start >= longs.length || end >= longs.length) {
         return -1;
      } else {
         return start == end ? (int)(longs[start] >>> offset & mask) : (int)((longs[start] >>> offset | longs[end] << 64 - offset) & mask);
      }
   }

   private static boolean isAirId(String id) {
      return id == null
         || id.equals("minecraft:air")
         || id.equals("minecraft:cave_air")
         || id.equals("minecraft:void_air")
         || id.equals("minecraft:structure_void");
   }

   private static BlockState state(String id, Map<String, String> props) {
      net.minecraft.block.Block block = blocks().get(id.contains(":") ? id : "minecraft:" + id);
      if (block == null) {
         return null;
      } else {
         BlockState st = block.getDefaultState();

         for (Entry<String, String> e : props.entrySet()) {
            Property<?> p = block.getStateManager().getProperty(e.getKey());
            if (p != null) {
               st = with(st, p, e.getValue());
            }
         }

         return st;
      }
   }

   private static <T extends Comparable<T>> BlockState with(BlockState st, Property<T> p, String value) {
      return p.parse(value).map(v -> st.with(p, v)).orElse(st);
   }

   public static net.minecraft.block.Block block(String id) {
      return blocks().get(id);
   }

   private static synchronized Map<String, net.minecraft.block.Block> blocks() {
      if (blocksById == null) {
         Map<String, net.minecraft.block.Block> m = new HashMap<>();

         for (net.minecraft.block.Block b : Registries.BLOCK) {
            m.put(Registries.BLOCK.getId(b).toString(), b);
         }

         blocksById = m;
      }

      return blocksById;
   }

   public record Block(int x, int y, int z, BlockState state, String id) {
   }
}
