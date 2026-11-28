package com.nexonclient.modules.combat;

import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class NoFallModule extends Module {
   public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", new String[]{"Packet", "Water bucket"}, "Packet"));
   public final SliderSetting minFall = this.addSetting(new SliderSetting("Min fall", 2.0F, 10.0F, 3.0F, 0.5F, " blocks"));
   private int bucketSlotBack = -1;

   public NoFallModule() {
      super("No Fall", "COMBAT", "Prevents fall damage.");
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientPlayerEntity p = mc.player;
      if (p != null && mc.world != null && mc.getNetworkHandler() != null && !p.isCreative() && !p.isSpectator()) {
         if (!p.isOnGround() && !p.isTouchingWater() && !p.getAbilities().flying && !p.isGliding()) {
            if (!(p.fallDistance < this.minFall.getFloat()) && !(p.getVelocity().y >= 0.0)) {
               if (this.mode.is("Packet")) {
                  mc.getNetworkHandler().sendPacket(new OnGroundOnly(true, p.horizontalCollision));
                  p.fallDistance = 0.0;
               } else {
                  BlockHitResult hit = mc.world
                     .raycast(new RaycastContext(p.getEyePos(), p.getEyePos().add(0.0, -5.0, 0.0), ShapeType.COLLIDER, FluidHandling.ANY, p));
                  if (hit.getType() == Type.BLOCK && !(p.getY() - hit.getPos().y > 3.2)) {
                     int slot = -1;

                     for (int i = 0; i < 9; i++) {
                        if (p.getInventory().getStack(i).isOf(Items.WATER_BUCKET)) {
                           slot = i;
                        }
                     }

                     if (slot >= 0) {
                        if (this.bucketSlotBack < 0) {
                           this.bucketSlotBack = p.getInventory().getSelectedSlot();
                        }

                        p.getInventory().setSelectedSlot(slot);
                        p.setPitch(90.0F);
                        mc.interactionManager.interactItem(p, Hand.MAIN_HAND);
                     }
                  }
               }
            }
         } else {
            if (this.bucketSlotBack >= 0 && p.isOnGround()) {
               p.getInventory().setSelectedSlot(this.bucketSlotBack);
               this.bucketSlotBack = -1;
            }
         }
      }
   }
}
