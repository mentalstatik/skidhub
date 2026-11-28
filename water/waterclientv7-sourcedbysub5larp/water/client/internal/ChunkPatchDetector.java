package water.client.internal;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.PriorityQueue;
import java.util.Set;

public final class ChunkPatchDetector {
  private ChunkPatchDetector() {}

  public static Set<Long> getRemove(Map<Long, Double> map, int intValue) {
    return getRemove(map, map.keySet(), intValue);
  }

  public static Set<Long> getRemove(Map<Long, Double> map, Set<Long> set, int intValue) {
    HashSet hashSet = new HashSet(map.keySet());
    HashSet hashSet2 = new HashSet();
    Comparator comparator =
        Comparator.<Long>comparingDouble(map::get).reversed().thenComparingLong(Long::longValue);
    while (!hashSet.isEmpty()) {
      long longValue = (Long) hashSet.iterator().next();
      HashSet hashSet3 = new HashSet();
      ArrayDeque arrayDeque = new ArrayDeque();
      arrayDeque.add(longValue);
      hashSet.remove(longValue);
      while (!arrayDeque.isEmpty()) {
        long longValue2 = (Long) arrayDeque.removeFirst();
        hashSet3.add(longValue2);
        for (long longValue3 : computeTimestamp(longValue2)) {
          if (hashSet.remove(longValue3)) {
            arrayDeque.addLast(longValue3);
          }
        }
      }
      long longValue4 = (Long) hashSet3.stream().min(comparator).orElseThrow();
      PriorityQueue priorityQueue = new PriorityQueue(comparator);
      HashSet hashSet4 = new HashSet();
      priorityQueue.add(longValue4);
      hashSet4.add(longValue4);
      HashSet hashSet5 = new HashSet();
      int index = 0;
      int intValue2 = Math.max(1, intValue);
      while (!priorityQueue.isEmpty() && index < intValue2) {
        long longValue5 = (Long) priorityQueue.remove();
        hashSet5.add(longValue5);
        index++;
        for (long longValue6 : computeTimestamp(longValue5)) {
          if (hashSet3.contains(longValue6) && hashSet4.add(longValue6)) {
            priorityQueue.add(longValue6);
          }
        }
      }
      if (!Collections.disjoint(hashSet5, set)) {
        hashSet2.addAll(hashSet5);
      }
    }
    return hashSet2;
  }

  public static Set<Long> strongestPatch(Map<Long, Double> map, Set<Long> set, int intValue) {
    if (!map.isEmpty() && !set.isEmpty()) {
      long longValue =
          set.stream()
              .filter(map::containsKey)
              .max(Comparator.<Long>comparingDouble(map::get).thenComparingLong(Long::longValue))
              .orElse(Long.MIN_VALUE);
      if (longValue == Long.MIN_VALUE && !map.containsKey(longValue)) {
        return Set.of();
      }
      int intValue2 = (int) longValue;
      int intValue3 = (int) (longValue >> 32);
      int intValue4 = Math.max(1, intValue);
      double doubleValue = map.get(longValue);
      double doubleValue2 = Math.max(24.0, doubleValue * 0.42);
      var comparator =
          Comparator.<Long>comparingInt(
                  longValue2 ->
                      Math.abs((int) longValue2.longValue() - intValue2)
                          + Math.abs((int) (longValue2 >> 32) - intValue3))
              .thenComparing(Comparator.<Long>comparingDouble(map::get).reversed())
              .thenComparingLong(Long::longValue);
      PriorityQueue priorityQueue = new PriorityQueue(comparator);
      HashSet hashSet = new HashSet();
      LinkedHashSet linkedHashSet = new LinkedHashSet();
      priorityQueue.add(longValue);
      hashSet.add(longValue);
      while (!priorityQueue.isEmpty() && linkedHashSet.size() < intValue4) {
        long longValue3 = (Long) priorityQueue.remove();
        linkedHashSet.add(longValue3);
        for (long longValue4 : computeTimestamp(longValue3)) {
          if (map.getOrDefault(longValue4, Double.NEGATIVE_INFINITY) >= doubleValue2
              && hashSet.add(longValue4)) {
            priorityQueue.add(longValue4);
          }
        }
      }
      int intValue5 = Math.min(intValue4, doubleValue >= 70.0 ? 6 : 4);
      double doubleValue3 = 0.0;
      double doubleValue4 = 0.0;
      double doubleValue5 = 0.0;
      for (Entry entry : map.entrySet()) {
        int intValue6 = (int) ((Long) entry.getKey()).longValue();
        int intValue7 = (int) ((Long) entry.getKey() >> 32);
        if (Math.max(Math.abs(intValue6 - intValue2), Math.abs(intValue7 - intValue3)) <= 3) {
          double doubleValue6 = Math.max(1.0, (Double) entry.getValue());
          doubleValue3 += doubleValue6;
          doubleValue4 += intValue6 * doubleValue6;
          doubleValue5 += intValue7 * doubleValue6;
        }
      }
      if (doubleValue3 > 0.0) {
        doubleValue4 /= doubleValue3;
        doubleValue5 /= doubleValue3;
      } else {
        doubleValue4 = intValue2;
        doubleValue5 = intValue3;
      }
      while (linkedHashSet.size() < intValue5) {
        long MIN_VALUE = Long.MIN_VALUE;
        double POSITIVE_INFINITY = Double.POSITIVE_INFINITY;
        for (long longValue5 :
            (java.lang.Iterable<Long>) (java.lang.Iterable<?>) new ArrayList(linkedHashSet)) {
          for (long longValue6 : computeTimestamp(longValue5)) {
            if (!linkedHashSet.contains(longValue6)) {
              int intValue8 = (int) longValue6;
              int intValue9 = (int) (longValue6 >> 32);
              double doubleValue7 =
                  Math.abs(intValue8 - intValue2) + Math.abs(intValue9 - intValue3);
              double doubleValue8 =
                  Math.abs(intValue8 - doubleValue4) + Math.abs(intValue9 - doubleValue5);
              double orDefault = map.getOrDefault(longValue6, 0.0);
              double doubleValue9 = doubleValue7 * 2.0 + doubleValue8 - orDefault * 0.025;
              if (doubleValue9 < POSITIVE_INFINITY
                  || doubleValue9 == POSITIVE_INFINITY && longValue6 < MIN_VALUE) {
                MIN_VALUE = longValue6;
                POSITIVE_INFINITY = doubleValue9;
              }
            }
          }
        }
        if (MIN_VALUE == Long.MIN_VALUE) {
          break;
        }
        linkedHashSet.add(MIN_VALUE);
      }
      return linkedHashSet;
    } else {
      return Set.of();
    }
  }

  public static boolean matchesCollection(
      Collection<Long> collection, int intValue, int intValue2, int intValue3) {
    if (collection.isEmpty()) {
      return true;
    }
    int intValue4 = Math.max(1, intValue3);
    for (long longValue : collection) {
      if (Math.max(
              Math.abs((int) longValue - intValue), Math.abs((int) (longValue >> 32) - intValue2))
          <= intValue4) {
        return false;
      }
    }
    return true;
  }

  private static long computeTimestamp(int intValue, int intValue2) {
    return intValue & 4294967295L | (long) intValue2 << 32;
  }

  private static long[] computeTimestamp(long longValue) {
    int intValue = (int) longValue;
    int intValue2 = (int) (longValue >> 32);
    long[] longValues = new long[4];
    int intValue3 = intValue - 1;
    longValues[0] = computeTimestamp(intValue3, intValue2);
    intValue3 = intValue + 1;
    longValues[1] = computeTimestamp(intValue3, intValue2);
    longValues[2] = computeTimestamp(intValue, (intValue2 - 1));
    longValues[3] = computeTimestamp(intValue, (intValue2 + 1));
    return longValues;
  }
}
