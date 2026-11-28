package dev.larp.addon.scan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class JavaEngine implements NoiseEngine {
   private static final double MIN_PLAYER_Y = 40.0;
   private static final long TTL_TICKS = 600L;
   private static final long WARMUP_MS = 10000L;
   private static final long TOAST_HIGH_MS = 180000L;
   private static final long TOAST_LOW_MS = 300000L;
   private static final int ZERO_SKY_FIRST_SECTION = -4;
   private static final int ZERO_SKY_LAST_SECTION = 2;
   private static final int MAX_CHUNK = 1875000;
   private static final int BOTTOM_PROBE_Y = -63;
   private static final int LIGHT_BYTES = 2048;
   private final String[] stateNames;
   private final String[] biomeNames;
   private final String[] entityNames;
   private final boolean[] naturalBottom;
   private final Map<Long, JavaEngine.ChunkInfo> chunks = new HashMap<>();
   private final Map<Long, JavaEngine.LightInfo> lights = new HashMap<>();
   private final Set<Long> active = new HashSet<>();
   private final Map<Long, JavaEngine.Mark> marks = new LinkedHashMap<>();
   private boolean closed;
   private boolean haveContext;
   private long firstContextMs;
   private long tick;
   private long nowMs;
   private double px;
   private double py;
   private double pz;
   private int range;
   private long lastHighToastMs = -2305843009213693952L;
   private long lastLowToastMs = -2305843009213693952L;

   public JavaEngine(ChunkCapture capture) {
      this(capture.states, capture.biomes, capture.entities);
   }

   public JavaEngine(String[] states, String[] biomes, String[] entities) {
      this.stateNames = states == null ? new String[0] : states;
      this.biomeNames = biomes == null ? new String[0] : biomes;
      this.entityNames = entities == null ? new String[0] : entities;
      this.naturalBottom = new boolean[this.stateNames.length];

      for (int i = 0; i < this.stateNames.length; i++) {
         String n = this.stateNames[i];
         this.naturalBottom[i] = n != null && isNaturalBottomName(n);
      }
   }

   private static boolean isNaturalBottomName(String stateName) {
      int end = stateName.indexOf(59);
      String id = end < 0 ? stateName : stateName.substring(0, end);
      return id.startsWith("minecraft:deepslate")
         || id.equals("minecraft:bedrock")
         || id.equals("minecraft:lava")
         || id.equals("minecraft:tuff")
         || id.equals("minecraft:cave_air")
         || id.equals("minecraft:air")
         || id.equals("minecraft:water")
         || id.equals("minecraft:calcite")
         || id.equals("minecraft:smooth_basalt")
         || id.equals("minecraft:dripstone_block")
         || id.startsWith("minecraft:amethyst")
         || id.endsWith("_ore");
   }

   @Override
   public synchronized double[] accept(int op, int[] ints, double[] values, byte[][] bytes) {
      if (this.closed) {
         throw new IllegalStateException("Detector closed");
      } else {
         if (ints == null) {
            ints = new int[0];
         }

         if (values == null) {
            values = new double[0];
         }

         switch (op) {
            case 0:
               this.context(ints, values);
               break;
            case 1:
               this.chunk(ints, bytes);
               break;
            case 2:
               this.lighting(ints, bytes);
               break;
            case 3:
            default:
               throw new IllegalArgumentException("operation");
            case 4:
               this.unload(ints);
               break;
            case 5:
               this.reset();
         }

         return this.buildFrame();
      }
   }

   @Override
   public synchronized void close() {
      this.closed = true;
      this.chunks.clear();
      this.lights.clear();
      this.active.clear();
      this.marks.clear();
   }

   private void context(int[] ints, double[] v) {
      if (v.length >= 14 && ints.length <= 32768 && (ints.length & 1) == 0) {
         for (double d : v) {
            if (Double.isNaN(d) || Double.isInfinite(d)) {
               throw new IllegalArgumentException("nonfinite context");
            }
         }

         double playersD = v[12];
         if (!(playersD < 0.0) && !(playersD > 4096.0) && playersD == Math.floor(playersD)) {
            int players = (int)playersD;
            int entCountIdx = 13 + players * 2;
            if (entCountIdx >= v.length) {
               throw new IllegalArgumentException("players");
            } else {
               double entD = v[entCountIdx];
               if (!(entD < 0.0) && !(entD > 16384.0) && entD == Math.floor(entD)) {
                  int entities = (int)entD;
                  if (v.length != entities * 11 + players * 2 + 14) {
                     throw new IllegalArgumentException("entities");
                  } else if (Math.abs(v[2]) > 3.0000016E7 || Math.abs(v[4]) > 3.0000016E7 || Math.abs(v[3]) > 1.0E7 || v[5] < 0.0 || v[5] > 64.0) {
                     throw new IllegalArgumentException("context bounds");
                  } else if (!(Math.abs(v[0]) > 9.0E15) && !(Math.abs(v[1]) > 9.0E15)) {
                     int base = entCountIdx + 1;

                     for (int e = 0; e < entities; e++) {
                        int o = base + e * 11;
                        double type = v[o];
                        if (type < 0.0
                           || type > 200000.0
                           || type != Math.floor(type)
                           || Math.abs(v[o + 2]) > 3.0000016E7
                           || Math.abs(v[o + 4]) > 3.0000016E7
                           || Math.abs(v[o + 3]) > 1.0E7) {
                           throw new IllegalArgumentException("entity bounds");
                        }
                     }

                     this.active.clear();

                     for (int i = 0; i < ints.length; i += 2) {
                        if (Math.abs((long)ints[i]) > 1875000L || Math.abs((long)ints[i + 1]) > 1875000L) {
                           throw new IllegalArgumentException("chunk coordinates");
                        }

                        this.active.add(key(ints[i], ints[i + 1]));
                     }

                     this.tick = (long)v[0];
                     this.nowMs = (long)v[1];
                     this.px = v[2];
                     this.py = v[3];
                     this.pz = v[4];
                     this.range = (int)v[5];
                     if (!this.haveContext) {
                        this.haveContext = true;
                        this.firstContextMs = this.nowMs;
                     }

                     this.chunks.keySet().retainAll(this.active);
                     this.lights.keySet().retainAll(this.active);
                     this.marks.keySet().retainAll(this.active);
                     Iterator<JavaEngine.Mark> it = this.marks.values().iterator();

                     while (it.hasNext()) {
                        JavaEngine.Mark m = it.next();
                        if (m.transientMark && m.expiryTick <= this.tick) {
                           it.remove();
                        }
                     }
                  } else {
                     throw new IllegalArgumentException("clock bounds");
                  }
               } else {
                  throw new IllegalArgumentException("entities");
               }
            }
         } else {
            throw new IllegalArgumentException("players");
         }
      } else {
         throw new IllegalArgumentException("context size");
      }
   }

   private void chunk(int[] a, byte[][] light) {
      if (a.length >= 4 && Math.abs((long)a[0]) <= 1875000L && Math.abs((long)a[1]) <= 1875000L && a[2] >= -2048 && a[2] <= 2047 && a[3] >= 1 && a[3] <= 64) {
         int cx = a[0];
         int cz = a[1];
         int bottom = a[2];
         int sections = a[3];
         int pos = 4;
         boolean unusual = false;
         int probeSection = Math.floorDiv(-63, 16) - bottom;
         int probeLocalY = Math.floorMod(-63, 16);

         for (int s = 0; s < sections; s++) {
            if (pos >= a.length) {
               throw new IllegalArgumentException("section");
            }

            int n = a[pos++];
            if (n > 1 && n != 4096 || n < 0 || pos + n + 64 > a.length) {
               throw new IllegalArgumentException("section size");
            }

            for (int i = 0; i < n; i++) {
               if (a[pos + i] < 0 || a[pos + i] >= this.stateNames.length) {
                  throw new IllegalArgumentException("state id");
               }
            }

            if (s == probeSection && n > 0) {
               if (n == 1) {
                  unusual = !this.naturalBottom[a[pos]];
               } else {
                  for (int z = 0; z < 16 && !unusual; z++) {
                     for (int x = 0; x < 16; x++) {
                        if (!this.naturalBottom[a[pos + probeLocalY * 256 + z * 16 + x]]) {
                           unusual = true;
                           break;
                        }
                     }
                  }
               }
            }

            pos += n;

            for (int ix = 0; ix < 64; ix++) {
               int b = a[pos + ix];
               if (b < -1 || b >= this.biomeNames.length) {
                  throw new IllegalArgumentException("biome id");
               }
            }

            pos += 64;
         }

         if (a.length < pos + 257) {
            throw new IllegalArgumentException("heightmap");
         } else {
            pos += 256;
            int occupants = a[pos++];
            if (occupants >= 0 && occupants <= 8192 && (occupants & 1) == 0 && pos + occupants == a.length) {
               long key = key(cx, cz);
               JavaEngine.ChunkInfo info = new JavaEngine.ChunkInfo();
               info.bottom = bottom;
               info.sections = sections;
               info.unusualBottom = unusual;
               this.chunks.put(key, info);
               if (light != null && light.length >= sections) {
                  JavaEngine.LightInfo li = new JavaEngine.LightInfo(bottom, sections);

                  for (int s = 0; s < sections && s < light.length; s++) {
                     byte[] arr = light[s];
                     if (arr != null && arr.length != 0 && arr.length != 2048) {
                        throw new IllegalArgumentException("light array size");
                     }

                     li.arrays[1 + s] = arr != null && arr.length != 0 ? (byte[])arr.clone() : null;
                  }

                  JavaEngine.LightInfo old = this.lights.get(key);
                  if (old == null) {
                     this.lights.put(key, li);
                  } else {
                     old.mergeBlock(li);
                  }
               }

               return;
            } else {
               throw new IllegalArgumentException("occupants");
            }
         }
      } else {
         throw new IllegalArgumentException("chunk header");
      }
   }

   private void lighting(int[] a, byte[][] bytes) {
      if (a.length == 5 && Math.abs((long)a[0]) <= 1875000L && Math.abs((long)a[1]) <= 1875000L && a[2] >= -2048 && a[2] <= 2047 && a[3] >= 1 && a[3] <= 64) {
         int cx = a[0];
         int cz = a[1];
         int bottom = a[2];
         int sections = a[3];
         boolean fromChunkData = a[4] != 0;
         int expected = (sections + 2) * 2;
         if (bytes != null && bytes.length == expected) {
            for (byte[] arr : bytes) {
               if (arr != null && arr.length != 0 && arr.length != 2048) {
                  throw new IllegalArgumentException("lighting section size");
               }
            }

            long key = key(cx, cz);
            JavaEngine.LightInfo prev = this.lights.get(key);
            if (prev != null && (prev.bottom != bottom || prev.sections != sections)) {
               prev = null;
            }

            JavaEngine.LightInfo next = prev == null ? new JavaEngine.LightInfo(bottom, sections) : prev;
            boolean changed = false;

            for (int i = 0; i < expected; i++) {
               byte[] arrx = bytes[i];
               if (arrx != null && arrx.length != 0) {
                  byte[] old = next.arrays[i];
                  if (!fromChunkData && old != null && old.length == 2048 && !Arrays.equals(old, arrx)) {
                     changed = true;
                  }

                  next.arrays[i] = (byte[])arrx.clone();
               }
            }

            this.lights.put(key, next);
            if (this.active.contains(key)) {
               boolean zeroSky = this.hasZeroSky(next);
               if (zeroSky || changed) {
                  this.score(cx, cz, !changed);
               }
            }
         } else {
            throw new IllegalArgumentException("lighting size");
         }
      } else {
         throw new IllegalArgumentException("lighting size");
      }
   }

   private boolean hasZeroSky(JavaEngine.LightInfo li) {
      int skyBase = li.sections + 2;

      for (int i = 1; i <= li.sections; i++) {
         int section = li.bottom + i - 1;
         if (section >= -4 && section <= 2) {
            byte[] arr = li.arrays[skyBase + i];
            if (arr != null && arr.length == 2048 && isZero(arr)) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean isZero(byte[] arr) {
      for (byte b : arr) {
         if (b != 0) {
            return false;
         }
      }

      return true;
   }

   private void unload(int[] a) {
      if (a.length != 2) {
         throw new IllegalArgumentException("unload");
      } else {
         long key = key(a[0], a[1]);
         this.chunks.remove(key);
         this.lights.remove(key);
         this.marks.remove(key);
      }
   }

   private void reset() {
      this.chunks.clear();
      this.lights.clear();
      this.active.clear();
      this.marks.clear();
      this.haveContext = false;
   }

   private void score(int cx, int cz, boolean zeroSkyOnly) {
      if (this.haveContext && !(this.py < 40.0) && this.nowMs - this.firstContextMs >= 10000L) {
         if (Math.abs(cx - Math.floorDiv((int)Math.floor(this.px), 16)) <= this.range + 4
            && Math.abs(cz - Math.floorDiv((int)Math.floor(this.pz), 16)) <= this.range + 4) {
            long key = key(cx, cz);
            JavaEngine.ChunkInfo info = this.chunks.get(key);
            if (info != null) {
               boolean high;
               boolean persistent;
               if (zeroSkyOnly) {
                  persistent = true;
                  high = info.unusualBottom;
               } else {
                  if (!info.unusualBottom) {
                     return;
                  }

                  persistent = false;
                  high = false;
               }

               double dx = this.px - (cx * 16.0 + 8.0);
               double dz = this.pz - (cz * 16.0 + 8.0);
               double q = Math.floor(Math.atan2(dx, dz) / (Math.PI / 2) + 0.5);
               double angle = ((int)q % 4 + 4) % 4 * (Math.PI / 2);
               JavaEngine.Mark m = this.marks.get(key);
               boolean created = m == null;
               if (created) {
                  m = new JavaEngine.Mark(cx, cz);
                  this.marks.put(key, m);
               }

               boolean upgraded = !created && high && !m.high;
               m.angle = angle;
               m.high = m.high || high;
               m.transientMark = created ? !persistent : m.transientMark && !persistent;
               m.expiryTick = this.tick + 600L;
               if (created || upgraded) {
                  m.fresh = this.toastAllowed(m.high);
               }
            }
         }
      }
   }

   private boolean toastAllowed(boolean high) {
      if (high) {
         if (this.nowMs - this.lastHighToastMs > 179999L) {
            this.lastHighToastMs = this.nowMs;
            return true;
         } else {
            return false;
         }
      } else if (this.nowMs - this.lastLowToastMs > 299999L) {
         this.lastLowToastMs = this.nowMs;
         return true;
      } else {
         return false;
      }
   }

   private double[] buildFrame() {
      List<JavaEngine.Mark> list = new ArrayList<>(this.marks.values());
      double[] out = new double[list.size() * 5];
      int o = 0;

      for (JavaEngine.Mark m : list) {
         out[o++] = m.cx;
         out[o++] = m.cz;
         out[o++] = m.angle;
         out[o++] = m.high ? 1.0 : 0.0;
         out[o++] = m.fresh ? 1.0 : 0.0;
         m.fresh = false;
      }

      return out;
   }

   private static long key(int cx, int cz) {
      return cx & 4294967295L | (long)cz << 32;
   }

   private static final class ChunkInfo {
      int bottom;
      int sections;
      boolean unusualBottom;

      private ChunkInfo() {
      }
   }

   private static final class LightInfo {
      final int bottom;
      final int sections;
      final byte[][] arrays;

      LightInfo(int bottom, int sections) {
         this.bottom = bottom;
         this.sections = sections;
         this.arrays = new byte[(sections + 2) * 2][];
      }

      void mergeBlock(JavaEngine.LightInfo other) {
         for (int i = 0; i < this.sections + 2; i++) {
            if (other.arrays[i] != null) {
               this.arrays[i] = other.arrays[i];
            }
         }
      }
   }

   private static final class Mark {
      final int cx;
      final int cz;
      double angle;
      boolean high;
      boolean fresh;
      boolean transientMark;
      long expiryTick;

      Mark(int cx, int cz) {
         this.cx = cx;
         this.cz = cz;
      }
   }
}
