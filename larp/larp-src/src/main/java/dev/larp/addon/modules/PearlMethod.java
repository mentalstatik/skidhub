package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Send;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;

public class PearlMethod extends Module {
   private int t = 0;

   public PearlMethod() {
      super(LarpAddon.MISC, "pearl-method", "rtps if youre underground and you throw a pearl");
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.t > 0) {
         int var7 = this.t - 1;
         this.t = var7;
      }
   }

   @Override
   public void onActivate() {
      this.t = 0;
   }

   @EventHandler
   private void onSend(Send var1) {
      if (this.t <= 0
         && var1.packet instanceof PlayerInteractItemC2SPacket var14
         && this.mc.player != null
         && !(this.mc.player.getY() >= -5.0)
         && this.mc.player.getStackInHand(var14.getHand()).isOf(Items.ENDER_PEARL)) {
         ChatUtils.sendPlayerMsg("/rtp");
         this.t = 20;
      }
   }
}
