package com.nexonclient.combat;

import com.nexonclient.modules.combat.CriticalsModule;
import com.nexonclient.modules.combat.MaceSwapModule;
import com.nexonclient.modules.combat.ShieldBreakerModule;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;

public final class AttackHooks {
   private static int returnSlot = -1;
   private static int returnIn;

   private AttackHooks() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(mc -> {
         if (returnSlot >= 0 && mc.player != null) {
            if (--returnIn <= 0) {
               mc.player.getInventory().setSelectedSlot(returnSlot);
               returnSlot = -1;
            }
         }
      });
   }

   public static void beforeAttack(Entity target) {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientPlayerEntity p = mc.player;
      if (p != null && mc.getNetworkHandler() != null) {
         ShieldBreakerModule sb = ShieldBreakerModule.getActive();
         if (sb != null && target instanceof PlayerEntity t && t.isBlocking() && !sb.isHoldingAxe(mc)) {
            int axe = sb.findAxeSlot(mc);
            if (axe >= 0) {
               switchFor(p, axe, sb.switchBack.get(), Math.max(1, sb.switchDelay.getInt() / 50));
            }
         }

         MaceSwapModule ms = MaceSwapModule.getActive();
         if (ms != null
            && target instanceof LivingEntity
            && p.fallDistance >= ms.minFall.getFloat()
            && !p.isOnGround()
            && !p.getMainHandStack().isOf(Items.MACE)) {
            int mace = -1;

            for (int i = 0; i < 9; i++) {
               if (p.getInventory().getStack(i).isOf(Items.MACE)) {
                  mace = i;
               }
            }

            if (mace >= 0) {
               switchFor(p, mace, ms.switchBack.get(), Math.max(1, ms.switchDelay.getInt()));
            }
         }

         CriticalsModule crit = CriticalsModule.getActive();
         if (crit != null && target instanceof LivingEntity && p.isOnGround() && !p.isTouchingWater() && !p.isInLava() && !p.isClimbing() && !p.hasVehicle()) {
            double x = p.getX();
            double y = p.getY();
            double z = p.getZ();
            boolean hc = p.horizontalCollision;
            double up = crit.mode.is("Mini packet") ? 1.1E-6 : 0.0625;
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(x, y + up, z, false, hc));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(x, y, z, false, hc));
         }
      }
   }

   private static void switchFor(ClientPlayerEntity p, int slot, boolean back, int ticks) {
      int current = p.getInventory().getSelectedSlot();
      if (current != slot) {
         if (back && returnSlot < 0) {
            returnSlot = current;
            returnIn = ticks;
         }

         p.getInventory().setSelectedSlot(slot);
      }
   }
}
