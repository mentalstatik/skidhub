package su.catlean.api.addon.feature;

import java.util.ArrayList

public class AddonSettings {
   internal final val entries: MutableList<AddonSetting<*>> = (new ArrayList()) as java.util.List

   public fun boolean(id: String, defaultValue: Boolean): AddonSetting<Boolean> {
      return this.add(new AddonSetting<>(var1, var2, AddonSetting.Kind.BOOLEAN, null, 8, null));
   }

   public fun int(id: String, defaultValue: Int, range: IntRange): AddonSetting<Int> {
      return this.add(new AddonSetting<>(var1, var2, AddonSetting.Kind.INT, RangesKt.rangeTo((float)var3.getFirst(), (float)var3.getLast())));
   }

   public fun float(id: String, defaultValue: Float, range: ClosedFloatingPointRange<Float>): AddonSetting<Float> {
      return this.add(new AddonSetting<>(var1, var2, AddonSetting.Kind.FLOAT, var3));
   }

   public fun string(id: String, defaultValue: String): AddonSetting<String> {
      return this.add(new AddonSetting<>(var1, var2, AddonSetting.Kind.STRING, null, 8, null));
   }

   public fun <E : Enum<E>> enum(id: String, defaultValue: E): AddonSetting<E> {
      return this.add(new AddonSetting(var1, var2, AddonSetting.Kind.ENUM, null, 8, null));
   }

   private fun <T> add(setting: AddonSetting<T>): AddonSetting<T> {
      this.entries.add(var1);
      return var1;
   }
}
