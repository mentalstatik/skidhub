package su.catlean.event.events.render;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class CrystalYOffsetEvent extends Event {
   @NotNull
   public static final CrystalYOffsetEvent INSTANCE = new CrystalYOffsetEvent();
   private static float offset;
   @NotNull
   private static final ReadWriteProperty age$delegate = Delegates.INSTANCE.notNull();

   private CrystalYOffsetEvent() {
   }

   public final float getOffset() {
      return offset;
   }

   public final void setOffset(float var1) {
      offset = var1;
   }

   public final float getAge() {
      return ((Number)age$delegate.getValue(this, $$delegatedProperties[0])).floatValue();
   }

   public final void setAge(float var1) {
      age$delegate.setValue(this, $$delegatedProperties[0], var1);
   }

   public final boolean call(float var1) {
      this.setAge(var1);
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }

   static {
      KProperty[] akproperty = new KProperty[]{new MutablePropertyReference1Impl(CrystalYOffsetEvent.class, "age", "getAge()F", 0)};
      $$delegatedProperties = akproperty;
   }
}
