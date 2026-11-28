package su.catlean.event.events.player;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class HealthEvent extends Event {
   @NotNull
   public static final HealthEvent INSTANCE = new HealthEvent();
   @NotNull
   private static final ReadWriteProperty health$delegate = Delegates.INSTANCE.notNull();

   private HealthEvent() {
   }

   public final float getHealth() {
      return ((Number)health$delegate.getValue(this, $$delegatedProperties[0])).floatValue();
   }

   public final void setHealth(float var1) {
      health$delegate.setValue(this, $$delegatedProperties[0], var1);
   }

   public final boolean call(float var1) {
      this.setHealth(var1);
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }

   static {
      KProperty[] akproperty = new KProperty[]{new MutablePropertyReference1Impl(HealthEvent.class, "health", "getHealth()F", 0)};
      $$delegatedProperties = akproperty;
   }
}
