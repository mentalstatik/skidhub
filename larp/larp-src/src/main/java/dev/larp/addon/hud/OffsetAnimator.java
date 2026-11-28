package dev.larp.addon.hud;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.ToDoubleFunction;

public final class OffsetAnimator<K> {
   private final ToDoubleFunction<K> x;
   private final ToDoubleFunction<K> z;
   private Map<K, AnimatedOffset> owners;
   private Map<K, AnimatedOffset> targets;
   private long last;
   private boolean started;

   public OffsetAnimator(ToDoubleFunction<K> var1, ToDoubleFunction<K> var2) {
      HashMap var4 = new HashMap();
      this.owners = var4;
      HashMap var9 = new HashMap();
      this.targets = var9;
      this.x = var1;
      this.z = var2;
   }

   public void clear() {
      this.owners.clear();
      this.targets.clear();
      this.started = false;
   }

   public void sync(Map<K, Set<K>> var1, long var2) {
      double var143;
      if (this.started) {
         long var214 = this.last;
         double var176 = Math.min((var2 - var214) / 1.0E9, 0.25);
         var143 = Math.max(0.0, var176);
      } else {
         var143 = 0.0;
      }

      this.last = var2;
      this.started = true;
      double var180 = Math.pow(0.01, var143);
      double var14 = 1.0 - var180;
      Collection<AnimatedOffset> var184 = this.targets.values();

      for (AnimatedOffset var140 : new HashSet<>(var184)) {
         double var164 = var140.x + (var140.tx - var140.x) * var14;
         var140.x = var164;
         double var168 = var140.z + (var140.tz - var140.z) * var14;
         var140.z = var168;
      }

      HashMap var45 = new HashMap();
      HashMap var46 = new HashMap();
      HashSet var47 = new HashSet();

      for (Entry var57 : var1.entrySet()) {
         Object var59 = var57.getKey();
         HashMap<AnimatedOffset, Integer> var60 = new HashMap<>();

         for (Object var68 : (Set)var57.getValue()) {
            AnimatedOffset var72 = this.owners.get(var68);
            if (var72 != null && !var47.contains(var72)) {
               var60.merge(var72, 1, Integer::sum);
            }
         }

         AnimatedOffset var235 = null;
         int var236 = 0;

         for (Entry var113 : var60.entrySet()) {
            AnimatedOffset var116 = (AnimatedOffset)var113.getKey();
            int var120 = (Integer)var113.getValue();
            if (var120 > var236 || var120 == var236 && var235 != null && (var116.tx < var235.tx || var116.tx == var235.tx && var116.tz < var235.tz)) {
               var235 = var116;
               var236 = var120;
            }
         }

         double var238 = this.x.applyAsDouble((K)var59);
         double var27 = this.z.applyAsDouble((K)var59);
         if (var235 == null) {
            var235 = new AnimatedOffset(var238, var27);
         }

         var235.tx = var238;
         var235.tz = var27;
         var47.add(var235);
         var46.put(var59, var235);

         for (Object var108 : (Set)var57.getValue()) {
            var45.put(var108, var235);
         }
      }

      this.owners = var45;
      this.targets = var46;
   }

   public double offsetX(K var1) {
      AnimatedOffset var8 = this.targets.get(var1);
      return var8 == null ? 0.0 : var8.x - var8.tx;
   }

   public double offsetZ(K var1) {
      AnimatedOffset var8 = this.targets.get(var1);
      return var8 == null ? 0.0 : var8.z - var8.tz;
   }
}
