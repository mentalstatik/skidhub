package com.nexonclient.modules.combat;

import com.nexonclient.combat.LegitAim;
import com.nexonclient.combat.Rotations;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Type;

public class SurroundModule extends Module {
   public final BooleanSetting floor = this.addSetting(new BooleanSetting("Also place floor", true));
   public final BooleanSetting disableOnMove = this.addSetting(new BooleanSetting("Turn off when you move", true));
   public final SliderSetting placeDelay = this.addSetting(new SliderSetting("Place delay", 1.0F, 10.0F, 3.0F, 1.0F, " ticks"));
   public final SliderSetting turnSpeed = this.addSetting(new SliderSetting("Turn speed", 120.0F, 720.0F, 420.0F, 10.0F, " deg/s"));
   public final BooleanSetting switchBack = this.addSetting(new BooleanSetting("Switch back", true));
   private BlockPos start;
   private int wait;
   private int prevSlot = -1;

   public SurroundModule() {
      super("Surround", "COMBAT", "Surrounds your feet with obsidian, turning to each spot and placing with your crosshair.");
   }

   @Override
   protected void onEnable() {
      MinecraftClient mc = MinecraftClient.getInstance();
      this.start = mc.player == null ? null : mc.player.getBlockPos();
      this.wait = 0;
      this.prevSlot = -1;
   }

   @Override
   protected void onDisable() {
      Rotations.release(this);
      ClientPlayerEntity p = MinecraftClient.getInstance().player;
      if (this.switchBack.get() && this.prevSlot >= 0 && p != null) {
         p.getInventory().setSelectedSlot(this.prevSlot);
      }

      this.prevSlot = -1;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientPlayerEntity p = mc.player;
      if (p != null && mc.world != null && mc.interactionManager != null) {
         BlockPos feet = p.getBlockPos();
         if (this.disableOnMove.get() && this.start != null && !feet.equals(this.start)) {
            NexonToggle.off(this);
         } else {
            if (this.wait > 0) {
               this.wait--;
            }

            if (!LegitAim.busy(mc, p) && !Rotations.userOverride()) {
               List<BlockPos> todo = new ArrayList<>();
               if (this.floor.get()) {
                  todo.add(feet.down());
               }

               for (Direction d : Type.HORIZONTAL) {
                  todo.add(feet.offset(d));
               }

               double reach = p.getBlockInteractionRange();
               BlockPos bestSupport = null;
               Direction bestFace = null;
               Vec3d bestAim = null;
               float bestAngle = Float.MAX_VALUE;

               for (BlockPos pos : todo) {
                  if (mc.world.getBlockState(pos).isReplaceable() && mc.world.getOtherEntities(null, new Box(pos)).isEmpty()) {
                     for (Direction d : Direction.values()) {
                        BlockPos support = pos.offset(d);
                        if (!mc.world.getBlockState(support).isReplaceable()) {
                           Direction face = d.getOpposite();
                           Vec3d aim = Vec3d.ofCenter(support).add(face.getOffsetX() * 0.5, face.getOffsetY() * 0.5, face.getOffsetZ() * 0.5);
                           if (!(p.getEyePos().distanceTo(aim) > reach)) {
                              float angle = Rotations.lookAngle(aim);
                              if (!(angle >= bestAngle) && LegitAim.hitsBlock(mc, p, p.getEyePos(), aim, support)) {
                                 bestSupport = support;
                                 bestFace = face;
                                 bestAim = aim;
                                 bestAngle = angle;
                              }
                           }
                        }
                     }
                  }
               }

               if (bestSupport == null) {
                  Rotations.release(this);
                  if (this.switchBack.get() && this.prevSlot >= 0) {
                     p.getInventory().setSelectedSlot(this.prevSlot);
                     this.prevSlot = -1;
                  }
               } else {
                  int slot = findObsidian(p);
                  if (slot >= 0) {
                     if (p.getInventory().getSelectedSlot() != slot) {
                        if (this.prevSlot < 0) {
                           this.prevSlot = p.getInventory().getSelectedSlot();
                        }

                        p.getInventory().setSelectedSlot(slot);
                        this.wait = Math.max(this.wait, 2);
                     } else {
                        Rotations.aim(this, 8, bestAim, this.turnSpeed.getFloat(), 0.06F);
                        BlockHitResult hit = LegitAim.crosshairOn(mc, bestSupport);
                        if (hit != null && hit.getSide() == bestFace && this.wait <= 0 && LegitAim.serverSees(p)) {
                           if (mc.interactionManager.interactBlock(p, Hand.MAIN_HAND, hit).isAccepted()) {
                              p.swingHand(Hand.MAIN_HAND);
                           }

                           this.wait = this.placeDelay.getInt();
                        }
                     }
                  }
               }
            } else {
               Rotations.release(this);
            }
         }
      }
   }

   static int findObsidian(ClientPlayerEntity p) {
      for (int i = 0; i < 9; i++) {
         ItemStack s = p.getInventory().getStack(i);
         if (s.getItem() instanceof BlockItem bi) {
            Block b = bi.getBlock();
            if (b == Blocks.OBSIDIAN || b == Blocks.CRYING_OBSIDIAN) {
               return i;
            }
         }
      }

      return -1;
   }
}
