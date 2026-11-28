package su.catlean.event.events.world;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class WaterPushEvent extends Event {
   @NotNull
   public static final WaterPushEvent INSTANCE = new WaterPushEvent();
   private static BlockPos pos;
   private static FluidState state;
   private static Fluid fluid;
   public static Vec3 vec;

   private WaterPushEvent() {
   }

   @NotNull
   public final BlockPos getPos() {
      if (pos != null) {
         return pos;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("pos");
         return null;
      }
   }

   @NotNull
   public final FluidState getState() {
      if (state != null) {
         return state;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("state");
         return null;
      }
   }

   @NotNull
   public final Fluid getFluid() {
      if (fluid != null) {
         return fluid;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("fluid");
         return null;
      }
   }

   @NotNull
   public final Vec3 getVec() {
      if (vec != null) {
         return vec;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("vec");
         return null;
      }
   }

   public final void setVec(@NotNull Vec3 var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      vec = var1;
   }

   public final boolean call(@NotNull BlockPos var1, @NotNull Fluid var2, @NotNull FluidState var3, @NotNull Vec3 var4) {
      Intrinsics.checkNotNullParameter(var1, "pos");
      Intrinsics.checkNotNullParameter(var2, "fluid");
      Intrinsics.checkNotNullParameter(var3, "state");
      Intrinsics.checkNotNullParameter(var4, "vec");
      this.setCancelled(false);
      pos = var1;
      this.setVec(var4);
      fluid = var2;
      state = var3;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
