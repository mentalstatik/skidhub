package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.HumanoidArm;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class EquipArmEvent extends Event {
   @NotNull
   public static final EquipArmEvent INSTANCE = new EquipArmEvent();
   @NotNull
   private static final ReadWriteProperty progress$delegate = Delegates.INSTANCE.notNull();
   public static HumanoidArm arm;

   private EquipArmEvent() {
   }

   public final float getProgress() {
      return ((Number)progress$delegate.getValue(this, $$delegatedProperties[0])).floatValue();
   }

   public final void setProgress(float var1) {
      progress$delegate.setValue(this, $$delegatedProperties[0], var1);
   }

   @NotNull
   public final HumanoidArm getArm() {
      if (arm != null) {
         return arm;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("arm");
         return null;
      }
   }

   public final void setArm(@NotNull HumanoidArm var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      arm = var1;
   }

   public final boolean call(float var1, @NotNull HumanoidArm var2) {
      Intrinsics.checkNotNullParameter(var2, "arm");
      this.setCancelled(false);
      this.setProgress(var1);
      this.setArm(var2);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }

   static {
      KProperty[] akproperty = new KProperty[]{new MutablePropertyReference1Impl(EquipArmEvent.class, "progress", "getProgress()F", 0)};
      $$delegatedProperties = akproperty;
   }
}
