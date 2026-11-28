package su.catlean.event.events.render;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class SetCrystalScaleEvent extends Event {
   @NotNull
   public static final SetCrystalScaleEvent INSTANCE = new SetCrystalScaleEvent();
   private static float scale = 1.0F;
   @NotNull
   private static final ReadWriteProperty age$delegate = Delegates.INSTANCE.notNull();

   private SetCrystalScaleEvent() {
   }

   public final float getScale() {
      return scale;
   }

   public final void setScale(float var1) {
      scale = var1;
   }

   public final float getAge() {
      return ((Number)age$delegate.getValue(this, $$delegatedProperties[0])).floatValue();
   }

   public final void setAge(float var1) {
      age$delegate.setValue(this, $$delegatedProperties[0], var1);
   }

   public final boolean call(float var1) {
      scale = 1.0F;
      this.setCancelled(false);
      this.setAge(var1);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }

   static {
      KProperty[] akproperty = new KProperty[]{new MutablePropertyReference1Impl(SetCrystalScaleEvent.class, "age", "getAge()F", 0)};
      $$delegatedProperties = akproperty;
   }
}
