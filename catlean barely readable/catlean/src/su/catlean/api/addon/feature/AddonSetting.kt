package su.catlean.api.addon.feature;

import kotlin.enums.EnumEntries
import kotlin.reflect.KProperty

public class AddonSetting<T> internal constructor(id: String,
   defaultValue: Any,
   kind: su.catlean.api.addon.feature.AddonSetting.Kind,
   range: ClosedFloatingPointRange<Float>? = null
) {
   public final val id: String
   public final val defaultValue: Any
   internal final val kind: su.catlean.api.addon.feature.AddonSetting.Kind
   internal final val range: ClosedFloatingPointRange<Float>?

   public final var value: Any
      internal final set(value) {
         this.value = (T)var1;
      }

   init {
      this.id = var1;
      this.defaultValue = (T)var2;
      this.kind = var3;
      this.range = var4;
      this.value = this.defaultValue;
   }

   public fun set(value: Any) {
      this.value = (T)var1;
   }

   public operator fun getValue(thisRef: Any?, property: KProperty<*>): Any {
      return this.value;
   }

   public operator fun setValue(thisRef: Any?, property: KProperty<*>, value: Any) {
      this.set((T)var3);
   }

   public enum class Kind {
      BOOLEAN,
      INT,
      FLOAT,
      STRING,
      ENUM
      @JvmStatic
      fun getEntries(): EnumEntries<AddonSetting.Kind> {
         return $ENTRIES;
      }
   }
}
