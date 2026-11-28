package su.catlean.model.types;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.AfterElytraEvent;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PreElytraEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.event.events.player.SetPoseEvent;
import su.catlean.event.events.world.FireWorkVelocityEvent;

public interface qf {
   void M(@NotNull PreSyncEvent var1, long var2);

   void M(int var1, short var2, @NotNull PreElytraEvent var3, int var4);

   void l(byte var1, long var2, @NotNull AfterElytraEvent var4);

   void L(@NotNull MoveEvent var1, long var2);

   void b(long var1, @NotNull AfterSendPacket var3);

   void N(@NotNull ReceivePacket var1, long var2);

   void I(@NotNull PlayerUpdateEvent var1, long var2);

   void m(long var1);

   void l(int var1, short var2, short var3);

   void o(int var1, int var2, @NotNull FireWorkVelocityEvent var3, int var4);

   void b(@NotNull SetPoseEvent var1);

   void W(@NotNull ReceivePacket var1, long var2, int var4);
}
