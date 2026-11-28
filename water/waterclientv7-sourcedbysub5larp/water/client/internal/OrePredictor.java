package water.client.internal;

import it.unimi.dsi.fastutil.longs.Long2ByteMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
final class OrePredictor {
  static final int COUNT = Integer.getInteger("astral.oreStates", 1024);
  static final int primaryCOUNT = Integer.getInteger("astral.oreWork", 30000);
  private static final int[][] COUNT_ARRAY_ARRAY =
      new int[][] {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};

  private OrePredictor() {}

  static OrePredictor.OreCluster getLongKey(
      OrePlacement orePlacement2,
      int intValue,
      int intValue2,
      OrePredictor.PlacementAccess placementAccess) {
    WorldgenRandom worldgenRandom = new WorldgenRandom();
    long timestamp =
        worldgenRandom.setPopulationSeed(placementAccess.seed(), intValue << 4, intValue2 << 4);
    worldgenRandom.setDecoratorSeed(timestamp, orePlacement2.index(), orePlacement2.step());
    StructureBlockClassifier.ensureInitialized();
    OrePredictor.OreCluster oreCluster =
        new OrePredictor.OreCluster(orePlacement2, intValue, intValue2);
    int intValue3 = orePlacement2.sampleCount(worldgenRandom);
    List list = new ArrayList();
    list.add(worldgenRandom);
    Long2ByteOpenHashMap long2ByteOpenHashMap2 = oreCluster.long2ByteOpenHashMap;
    Long2ByteOpenHashMap long2ByteOpenHashMap3 = new Long2ByteOpenHashMap();
    int intValue4 = 0;
    for (int index = 0; index < intValue3; index++) {
      ArrayList arrayList = new ArrayList(list.size() + 2);
      Long2ByteOpenHashMap long2ByteOpenHashMap4 = new Long2ByteOpenHashMap();
      LongOpenHashSet longOpenHashSet = null;
      for (WorldgenRandom worldgenRandom2 :
          (java.lang.Iterable<WorldgenRandom>) (java.lang.Iterable<?>) list) {
        long2ByteOpenHashMap3.clear();
        sampleY(
            orePlacement2,
            intValue,
            intValue2,
            placementAccess,
            worldgenRandom2,
            long2ByteOpenHashMap2,
            long2ByteOpenHashMap3,
            arrayList);
        LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
        var objectIterator = long2ByteOpenHashMap3.long2ByteEntrySet().fastIterator();
        while (objectIterator.hasNext()) {
          Entry entry = objectIterator.next();
          long2ByteOpenHashMap4.put(entry.getLongKey(), (byte) 2);
          if (entry.getByteValue() == 1) {
            longOpenHashSet2.add(entry.getLongKey());
          }
        }
        if (longOpenHashSet == null) {
          longOpenHashSet = longOpenHashSet2;
        } else {
          longOpenHashSet.retainAll(longOpenHashSet2);
        }
      }
      var objectIterator2 = long2ByteOpenHashMap4.long2ByteEntrySet().fastIterator();
      while (objectIterator2.hasNext()) {
        long longKey = objectIterator2.next().getLongKey();
        if (long2ByteOpenHashMap2.get(longKey) != 1) {
          long2ByteOpenHashMap2.put(longKey, (byte) 2);
        }
      }
      if (longOpenHashSet != null) {
        LongIterator iterator = longOpenHashSet.iterator();
        while (iterator.hasNext()) {
          long longValue = iterator.next();
          long2ByteOpenHashMap2.put(longValue, (byte) 1);
        }
      }
      intValue4 += list.size();
      list = distinct(arrayList);
      if ((list.size() > COUNT || intValue4 > primaryCOUNT) && index + 1 < intValue3) {
        oreCluster.secondaryCount = index + 1;
        break;
      }
    }
    return oreCluster;
  }

  private static void sampleY(
      OrePlacement orePlacement2,
      int intValue,
      int intValue2,
      OrePredictor.PlacementAccess placementAccess,
      WorldgenRandom worldgenRandom,
      Long2ByteOpenHashMap long2ByteOpenHashMap2,
      Long2ByteOpenHashMap long2ByteOpenHashMap3,
      List list) {
    int intValue3 = worldgenRandom.nextInt(16) + (intValue << 4);
    StructureBlockClassifier.ensureInitialized();
    int intValue4 = worldgenRandom.nextInt(16) + (intValue2 << 4);
    int intValue5 = orePlacement2.sampleY(worldgenRandom);
    if (!placementAccess.inBiome(orePlacement2, intValue3, intValue5, intValue4)) {
      list.add(worldgenRandom);
    } else {
      int size = orePlacement2.size();
      float floatValue = worldgenRandom.nextFloat() * 3.1415927F;
      float value2 = size / 8.0F;
      int intValue6 = MathHelper.ceil((size / 16.0F * 2.0F + 1.0F) / 2.0F);
      double start = intValue3 + Math.sin(floatValue) * value2;
      double end = intValue3 - Math.sin(floatValue) * value2;
      double start2 = intValue4 + Math.cos(floatValue) * value2;
      double end2 = intValue4 - Math.cos(floatValue) * value2;
      double start3 = intValue5 + worldgenRandom.nextInt(3) - 2;
      double end3 = intValue5 + worldgenRandom.nextInt(3) - 2;
      int intValue7 = intValue3 - MathHelper.ceil(value2) - intValue6;
      int intValue8 = intValue4 - MathHelper.ceil(value2) - intValue6;
      int intValue9 = 2 * (MathHelper.ceil(value2) + intValue6);
      byte byteValue =
          computeByteValue(
              placementAccess, (intValue5 - 2 - intValue6), intValue7, intValue8, intValue9);
      if (byteValue == 0) {
        list.add(worldgenRandom);
      } else {
        if (byteValue == 2) {
          list.add(worldgenRandom.copy());
        }
        lerp(
            orePlacement2,
            intValue,
            intValue2,
            placementAccess,
            worldgenRandom,
            long2ByteOpenHashMap2,
            long2ByteOpenHashMap3,
            (byteValue == 2),
            start,
            end,
            start2,
            end2,
            start3,
            end3,
            intValue7,
            (intValue5 - 2 - intValue6),
            intValue8,
            intValue9,
            (2 * (2 + intValue6)),
            list);
      }
    }
  }

  private static byte computeByteValue(
      OrePredictor.PlacementAccess placementAccess,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    boolean flag = false;
    StructureBlockClassifier.ensureInitialized();
    for (int index = intValue2; index <= intValue2 + intValue4; index++) {
      for (int index2 = intValue3; index2 <= intValue3 + intValue4; index2++) {
        if (intValue <= placementAccess.gateLow(index, index2)) {
          return 1;
        }
        if (intValue <= placementAccess.gateHigh(index, index2)) {
          flag = true;
        }
      }
    }
    return (byte) (flag ? 2 : 0);
  }

  private static void lerp(
      OrePlacement orePlacement2,
      int intValue,
      int intValue2,
      OrePredictor.PlacementAccess placementAccess,
      WorldgenRandom worldgenRandom,
      Long2ByteOpenHashMap long2ByteOpenHashMap2,
      Long2ByteOpenHashMap long2ByteOpenHashMap3,
      boolean flag,
      double start,
      double end,
      double start2,
      double end2,
      double start3,
      double end3,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7,
      List list) {
    int size = orePlacement2.size();
    StructureBlockClassifier.ensureInitialized();
    double[] doubleValues = new double[size * 4];
    for (int index = 0; index < size; index++) {
      float delta = (float) index / size;
      double doubleValue = MathHelper.lerp(delta, start, end);
      double doubleValue2 = MathHelper.lerp(delta, start3, end3);
      double doubleValue3 = MathHelper.lerp(delta, start2, end2);
      double doubleValue4 = worldgenRandom.nextDouble() * size / 16.0;
      double doubleValue5 =
          ((MathHelper.sin(3.1415927F * delta) + 1.0F) * doubleValue4 + 1.0) / 2.0;
      doubleValues[index * 4] = doubleValue;
      doubleValues[index * 4 + 1] = doubleValue2;
      doubleValues[index * 4 + 2] = doubleValue3;
      doubleValues[index * 4 + 3] = doubleValue5;
    }
    for (int index2 = 0; index2 < size - 1; index2++) {
      if (!(doubleValues[index2 * 4 + 3] <= 0.0)) {
        for (int index3 = index2 + 1; index3 < size; index3++) {
          if (!(doubleValues[index3 * 4 + 3] <= 0.0)) {
            double doubleValue6 = doubleValues[index2 * 4] - doubleValues[index3 * 4];
            double doubleValue7 = doubleValues[index2 * 4 + 1] - doubleValues[index3 * 4 + 1];
            double doubleValue8 = doubleValues[index2 * 4 + 2] - doubleValues[index3 * 4 + 2];
            double doubleValue9 = doubleValues[index2 * 4 + 3] - doubleValues[index3 * 4 + 3];
            if (doubleValue9 * doubleValue9
                > doubleValue6 * doubleValue6
                    + doubleValue7 * doubleValue7
                    + doubleValue8 * doubleValue8) {
              if (doubleValue9 > 0.0) {
                doubleValues[index3 * 4 + 3] = -1.0;
              } else {
                doubleValues[index2 * 4 + 3] = -1.0;
              }
            }
          }
        }
      }
    }
    boolean flag2 = orePlacement2.drawsOnTerrain();
    float floatValue = orePlacement2.discard();
    boolean flag3 = OreBlobKinds.matchesByteValue(orePlacement2.kind());
    WorldgenRandom worldgenRandom2 = flag2 ? worldgenRandom.copy() : null;
    int index4 = 0;
    int index5 = 0;
    boolean flag4 = false;
    BitSet bitSet = new BitSet(intValue6 * intValue7 * intValue6);
    for (int index6 = 0; index6 < size; index6++) {
      double doubleValue10 = doubleValues[index6 * 4 + 3];
      if (!(doubleValue10 < 0.0)) {
        double doubleValue11 = doubleValues[index6 * 4];
        double doubleValue12 = doubleValues[index6 * 4 + 1];
        double doubleValue13 = doubleValues[index6 * 4 + 2];
        int intValue8 = Math.max(MathHelper.floor(doubleValue11 - doubleValue10), intValue3);
        int intValue9 = Math.max(MathHelper.floor(doubleValue12 - doubleValue10), intValue4);
        int intValue10 = Math.max(MathHelper.floor(doubleValue13 - doubleValue10), intValue5);
        int intValue11 = Math.max(MathHelper.floor(doubleValue11 + doubleValue10), intValue8);
        int intValue12 = Math.max(MathHelper.floor(doubleValue12 + doubleValue10), intValue9);
        int intValue13 = Math.max(MathHelper.floor(doubleValue13 + doubleValue10), intValue10);
        for (int index7 = intValue8; index7 <= intValue11; index7++) {
          double doubleValue14 = (index7 + 0.5 - doubleValue11) / doubleValue10;
          if (!(doubleValue14 * doubleValue14 >= 1.0)) {
            for (int index8 = intValue9; index8 <= intValue12; index8++) {
              double doubleValue15 = (index8 + 0.5 - doubleValue12) / doubleValue10;
              if (!(doubleValue14 * doubleValue14 + doubleValue15 * doubleValue15 >= 1.0)) {
                for (int index9 = intValue10; index9 <= intValue13; index9++) {
                  double doubleValue16 = (index9 + 0.5 - doubleValue13) / doubleValue10;
                  if (!(doubleValue14 * doubleValue14
                              + doubleValue15 * doubleValue15
                              + doubleValue16 * doubleValue16
                          >= 1.0)
                      && index8 >= -64
                      && index8 <= 319) {
                    int intValue14 =
                        index7
                            - intValue3
                            + (index8 - intValue4) * intValue6
                            + (index9 - intValue5) * intValue6 * intValue7;
                    if (!bitSet.get(intValue14)) {
                      bitSet.set(intValue14);
                      if (Math.abs((index7 >> 4) - intValue) <= 1
                          && Math.abs((index9 >> 4) - intValue2) <= 1) {
                        long longValue = BlockPos.asLong(index7, index8, index9);
                        byte byteValue =
                            base(
                                placementAccess,
                                long2ByteOpenHashMap2,
                                flag3,
                                index7,
                                index8,
                                index9,
                                longValue);
                        if (byteValue != 0) {
                          if (byteValue == 2) {
                            if (flag2) {
                              index5++;
                              flag4 = true;
                            }
                            long2ByteOpenHashMap3.put(longValue, (byte) 2);
                          } else {
                            byte byteValue2;
                            if (floatValue <= 0.0F) {
                              byteValue2 = 1;
                            } else if (floatValue >= 1.0F) {
                              byteValue2 =
                                  computeByteValue(
                                      placementAccess,
                                      long2ByteOpenHashMap2,
                                      index7,
                                      index8,
                                      index9);
                            } else {
                              index4++;
                              if (!flag4) {
                                byte byteValue3;
                                if (worldgenRandom.nextFloat() >= floatValue) {
                                  byteValue3 = 1;
                                } else {
                                  byteValue3 =
                                      computeByteValue(
                                          placementAccess,
                                          long2ByteOpenHashMap2,
                                          index7,
                                          index8,
                                          index9);
                                }
                                byteValue2 = byteValue3;
                              } else {
                                byteValue2 =
                                    (byte)
                                        (computeByteValue(
                                                    placementAccess,
                                                    long2ByteOpenHashMap2,
                                                    index7,
                                                    index8,
                                                    index9)
                                                == 1
                                            ? 1
                                            : 2);
                              }
                            }
                            if (byteValue2 == 1) {
                              long2ByteOpenHashMap3.put(longValue, (byte) (flag ? 2 : 1));
                            } else if (byteValue2 == 2) {
                              long2ByteOpenHashMap3.put(longValue, (byte) 2);
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    if (!flag2) {
      list.add(worldgenRandom);
    } else {
      for (int index10 = 0; index10 <= index5; index10++) {
        WorldgenRandom worldgenRandom3 =
            index10 == index5 ? worldgenRandom2 : worldgenRandom2.copy();
        worldgenRandom3.skip(index4 + index10);
        list.add(worldgenRandom3);
      }
    }
  }

  private static byte base(
      OrePredictor.PlacementAccess placementAccess,
      Long2ByteOpenHashMap long2ByteOpenHashMap2,
      boolean flag,
      int intValue,
      int intValue2,
      int intValue3,
      long longValue) {
    StructureBlockClassifier.ensureInitialized();
    byte byteValue = long2ByteOpenHashMap2.get(longValue);
    return byteValue != 0 && !flag
        ? (byte) (byteValue == 1 ? 0 : 2)
        : placementAccess.base(intValue, intValue2, intValue3);
  }

  private static byte computeByteValue(
      OrePredictor.PlacementAccess placementAccess,
      Long2ByteOpenHashMap long2ByteOpenHashMap2,
      int intValue,
      int intValue2,
      int intValue3) {
    byte byteValue = 1;
    StructureBlockClassifier.ensureInitialized();
    for (int[] intValues : COUNT_ARRAY_ARRAY) {
      int x = intValue + intValues[0];
      int y = intValue2 + intValues[1];
      int z = intValue3 + intValues[2];
      if (y < -64 || y > 319) {
        return 0;
      }
      if (long2ByteOpenHashMap2.get(BlockPos.asLong(x, y, z)) != 1) {
        byte byteValue2 = placementAccess.air(x, y, z);
        if (byteValue2 == 1) {
          return 0;
        }
        if (byteValue2 == 2) {
          byteValue = 2;
        }
      }
    }
    return byteValue;
  }

  private static List distinct(List list) {
    StructureBlockClassifier.ensureInitialized();
    if (list.size() <= 1) {
      return list;
    }
    HashMap hashMap = new HashMap();
    ArrayList arrayList = new ArrayList(list.size());
    for (WorldgenRandom worldgenRandom :
        (java.lang.Iterable<WorldgenRandom>) (java.lang.Iterable<?>) list) {
      List list2 =
          (java.util.List)
              hashMap.computeIfAbsent(worldgenRandom.stateHash(), value2 -> new ArrayList(1));
      boolean flag = false;
      for (WorldgenRandom worldgenRandom2 :
          (java.lang.Iterable<WorldgenRandom>) (java.lang.Iterable<?>) list2) {
        if (worldgenRandom2.hasSameState(worldgenRandom)) {
          flag = true;
          break;
        }
      }
      if (!flag) {
        list2.add(worldgenRandom);
        arrayList.add(worldgenRandom);
      }
    }
    return arrayList;
  }

  @Environment(EnvType.CLIENT)
  static final class OreCluster {
    final OrePlacement orePlacement;
    final int count;
    final int primaryCount;
    final Long2ByteOpenHashMap long2ByteOpenHashMap = new Long2ByteOpenHashMap();
    int secondaryCount = -1;

    OreCluster(OrePlacement orePlacement2, int count2, int primaryCount2) {
      this.orePlacement = orePlacement2;
      this.count = count2;
      this.primaryCount = primaryCount2;
    }

    boolean matchesState() {
      StructureBlockClassifier.ensureInitialized();
      return this.secondaryCount >= 0;
    }

    int[] getCountArray() {
      int intValue = this.orePlacement.halfWidth();
      StructureBlockClassifier.ensureInitialized();
      int intValue2 = this.orePlacement.reach();
      int intValue3 = this.count << 4;
      int intValue4 = this.primaryCount << 4;
      return new int[] {
        Math.max(intValue3 - intValue, intValue3 - 16),
        Math.max(Math.min(this.orePlacement.yMin(), this.orePlacement.yMax()) - 2 - intValue2, -64),
        Math.max(intValue4 - intValue, intValue4 - 16),
        Math.min(intValue3 + 15 + intValue, intValue3 + 31),
        Math.min(Math.max(this.orePlacement.yMin(), this.orePlacement.yMax()) + 2 + intValue2, 319),
        Math.min(intValue4 + 15 + intValue, intValue4 + 31)
      };
    }
  }

  @Environment(EnvType.CLIENT)
  interface PlacementAccess {
    long seed();

    int gateLow(int intValue, int intValue2);

    int gateHigh(int intValue, int intValue2);

    byte base(int intValue, int intValue2, int intValue3);

    byte air(int intValue, int intValue2, int intValue3);

    boolean inBiome(OrePlacement orePlacement2, int intValue, int intValue2, int intValue3);
  }
}
