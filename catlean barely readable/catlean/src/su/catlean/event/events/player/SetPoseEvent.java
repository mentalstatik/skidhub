package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.Pose;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class SetPoseEvent extends Event {
   @NotNull
   public static final SetPoseEvent INSTANCE = new SetPoseEvent();
   @NotNull
   private static Pose pose = Pose.STANDING;

   private SetPoseEvent() {
   }

   @NotNull
   public final Pose getPose() {
      return pose;
   }

   public final void setPose(@NotNull Pose var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      pose = var1;
   }
}
