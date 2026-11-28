package su.catlean.event.events.client;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class InputEvent extends Event {
   @NotNull
   public static final InputEvent INSTANCE = new InputEvent();
   public static InputEvent.Action action;
   public static InputEvent.Device device;
   private static int key = -1;

   private InputEvent() {
   }

   @NotNull
   public final InputEvent.Action getAction() {
      if (action != null) {
         return action;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("action");
         return null;
      }
   }

   public final void setAction(@NotNull InputEvent.Action var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      action = var1;
   }

   @NotNull
   public final InputEvent.Device getDevice() {
      if (device != null) {
         return device;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("device");
         return null;
      }
   }

   public final void setDevice(@NotNull InputEvent.Device var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      device = var1;
   }

   public final int getKey() {
      return key;
   }

   public final void setKey(int var1) {
      key = var1;
   }

   public final boolean call(int var1, @NotNull InputEvent.Device var2, @NotNull InputEvent.Action var3) {
      Intrinsics.checkNotNullParameter(var2, "device");
      Intrinsics.checkNotNullParameter(var3, "action");
      this.setCancelled(false);
      this.setDevice(var2);
      this.setAction(var3);
      key = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }

   public static enum Action {
      Press,
      Release,
      Hold;

      private Action() {
      }

      @NotNull
      public static EnumEntries<InputEvent.Action> getEntries() {
         return $ENTRIES;
      }
   }

   public static enum Device {
      Mouse,
      Keyboard;

      private Device() {
      }

      @NotNull
      public static EnumEntries<InputEvent.Device> getEntries() {
         return $ENTRIES;
      }
   }
}
