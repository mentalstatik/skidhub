package su.catlean.event.events.network;

import io.netty.channel.ChannelPipeline;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import net.minecraft.network.protocol.PacketFlow;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class AddHandlersEvent extends Event {
   @NotNull
   public static final AddHandlersEvent INSTANCE = new AddHandlersEvent();
   private static AtomicReference<ChannelPipeline> pipeline;
   private static PacketFlow side;
   @NotNull
   private static final ReadWriteProperty local$delegate = Delegates.INSTANCE.notNull();

   private AddHandlersEvent() {
   }

   @NotNull
   public final AtomicReference<ChannelPipeline> getPipeline() {
      if (pipeline != null) {
         return pipeline;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("pipeline");
         return null;
      }
   }

   @NotNull
   public final PacketFlow getSide() {
      if (side != null) {
         return side;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("side");
         return null;
      }
   }

   public final boolean getLocal() {
      return (Boolean)local$delegate.getValue(this, $$delegatedProperties[0]);
   }

   private final void setLocal(boolean var1) {
      local$delegate.setValue(this, $$delegatedProperties[0], var1);
   }

   public final boolean call(@NotNull AtomicReference<ChannelPipeline> var1, @NotNull PacketFlow var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "pipeline");
      Intrinsics.checkNotNullParameter(var2, "side");
      this.setCancelled(false);
      pipeline = var1;
      side = var2;
      this.setLocal(var3);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }

   static {
      KProperty[] akproperty = new KProperty[]{new MutablePropertyReference1Impl(AddHandlersEvent.class, "local", "getLocal()Z", 0)};
      $$delegatedProperties = akproperty;
   }
}
