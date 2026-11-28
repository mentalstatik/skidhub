package su.catlean.event.events.render;

import com.mojang.blaze3d.vertex.PoseStack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.HumanoidArm;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class SwingArmEvent extends Event {
   @NotNull
   public static final SwingArmEvent INSTANCE = new SwingArmEvent();
   @NotNull
   private static final ReadWriteProperty swingProgress$delegate = Delegates.INSTANCE.notNull();
   public static PoseStack matrices;
   @NotNull
   private static final ReadWriteProperty armX$delegate = Delegates.INSTANCE.notNull();
   public static HumanoidArm arm;

   private SwingArmEvent() {
   }

   public final float getSwingProgress() {
      return ((Number)swingProgress$delegate.getValue(this, $$delegatedProperties[0])).floatValue();
   }

   public final void setSwingProgress(float var1) {
      swingProgress$delegate.setValue(this, $$delegatedProperties[0], var1);
   }

   @NotNull
   public final PoseStack getMatrices() {
      if (matrices != null) {
         return matrices;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("matrices");
         return null;
      }
   }

   public final void setMatrices(@NotNull PoseStack var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      matrices = var1;
   }

   private final int getArmX() {
      return ((Number)armX$delegate.getValue(this, $$delegatedProperties[1])).intValue();
   }

   private final void setArmX(int var1) {
      armX$delegate.setValue(this, $$delegatedProperties[1], var1);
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

   public final boolean call(float var1, @NotNull PoseStack var2, int var3, @NotNull HumanoidArm var4) {
      Intrinsics.checkNotNullParameter(var2, "matrices");
      Intrinsics.checkNotNullParameter(var4, "arm");
      this.setCancelled(false);
      this.setSwingProgress(var1);
      this.setMatrices(var2);
      this.setArm(var4);
      this.setArmX(var3);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }

   static {
      KProperty[] akproperty = new KProperty[]{
         new MutablePropertyReference1Impl(SwingArmEvent.class, "swingProgress", "getSwingProgress()F", 0),
         new MutablePropertyReference1Impl(SwingArmEvent.class, "armX", "getArmX()I", 0)
      };
      $$delegatedProperties = akproperty;
   }
}
