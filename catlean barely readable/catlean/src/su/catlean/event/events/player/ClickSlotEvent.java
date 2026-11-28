package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.inventory.ContainerInput;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class ClickSlotEvent extends Event {
   @NotNull
   public static final ClickSlotEvent INSTANCE = new ClickSlotEvent();
   @NotNull
   private static ContainerInput action = ContainerInput.PICKUP;
   private static int id;
   private static int button;
   private static int syncId;

   private ClickSlotEvent() {
   }

   @NotNull
   public final ContainerInput getAction() {
      return action;
   }

   public final void setAction(@NotNull ContainerInput var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      action = var1;
   }

   public final int getId() {
      return id;
   }

   public final void setId(int var1) {
      id = var1;
   }

   public final int getButton() {
      return button;
   }

   public final void setButton(int var1) {
      button = var1;
   }

   public final int getSyncId() {
      return syncId;
   }

   public final void setSyncId(int var1) {
      syncId = var1;
   }

   public final boolean call(@NotNull ContainerInput var1, int var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "action");
      this.setCancelled(false);
      action = var1;
      id = var2;
      button = var3;
      syncId = var4;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
