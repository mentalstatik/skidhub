package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.BlockHelper;
import com.nexonclient.util.InventoryHelper;
import java.util.Random;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import org.lwjgl.glfw.GLFW;

public class AnchorMacroModule extends Module {
   public final SliderSetting switchDelay;
   public final SliderSetting glowstoneDelay;
   public final SliderSetting explodeDelay;
   public final SliderSetting totemSlot;
   public final BooleanSetting autoSwitchBack;
   public final SliderSetting switchBackDelay;
   public final SliderSetting randomize;
   public final BooleanSetting blockExtraAnchors;
   private final Random random = new Random();
   private int jitter;
   private static AnchorMacroModule instance;
   private int state = 0;
   private int stateTicks = 0;
   private int previousSlot = -1;

   public AnchorMacroModule() {
      super("Anchor Macro", "COMBAT", "Charges and detonates a respawn anchor while holding right click.");
      this.switchDelay = this.addSetting(new SliderSetting("Switch Delay", 0.0F, 20.0F, 0.0F, 1.0F, " tick"));
      this.glowstoneDelay = this.addSetting(new SliderSetting("Glowstone Delay", 0.0F, 20.0F, 0.0F, 1.0F, " tick"));
      this.explodeDelay = this.addSetting(new SliderSetting("Explode Delay", 0.0F, 20.0F, 0.0F, 1.0F, " tick"));
      this.totemSlot = this.addSetting(new SliderSetting("Totem Slot", 1.0F, 9.0F, 1.0F, 1.0F));
      this.autoSwitchBack = this.addSetting(new BooleanSetting("Auto Switch Back", true));
      this.switchBackDelay = this.addSetting(new SliderSetting("Switch Back Delay", 0.0F, 20.0F, 2.0F, 1.0F, " tick"));
      this.randomize = this.addSetting(new SliderSetting("Random extra delay", 0.0F, 3.0F, 1.0F, 1.0F, " tick"));
      this.blockExtraAnchors = this.addSetting(
         new BooleanSetting("One anchor per level", "Stops you placing another anchor while one on your level is still there", true)
      );
      instance = this;
   }

   @Override
   protected void onEnable() {
      this.resetState();
   }

   @Override
   protected void onDisable() {
      this.resetState();
   }

   private void resetState() {
      this.state = 0;
      this.stateTicks = 0;
      this.previousSlot = -1;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.interactionManager != null && mc.crosshairTarget != null) {
         boolean rightHeld = GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), 1) == 1;
         if (!(rightHeld && mc.crosshairTarget instanceof BlockHitResult hit)) {
            this.resetState();
         } else if (!BlockHelper.isAnchorUncharged(hit.getBlockPos()) && !BlockHelper.isAnchorCharged(hit.getBlockPos())) {
            this.resetState();
         } else {
            if (this.previousSlot < 0) {
               this.previousSlot = mc.player.getInventory().getSelectedSlot();
            }

            switch (this.state) {
               case 0:
                  if (this.advance(this.switchDelay.getInt())) {
                     InventoryHelper.swapToItem(Items.GLOWSTONE);
                     this.state = 1;
                     this.stateTicks = 0;
                  }
                  break;
               case 1:
                  if (this.advance(this.glowstoneDelay.getInt())) {
                     if (!BlockHelper.isAnchorCharged(hit.getBlockPos())) {
                        mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
                     }

                     InventoryHelper.selectHotbarSlot(this.totemSlot.getInt() - 1);
                     this.state = 2;
                     this.stateTicks = 0;
                  }
                  break;
               case 2:
                  if (this.advance(this.explodeDelay.getInt())) {
                     mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
                     this.state = 3;
                     this.stateTicks = 0;
                  }
                  break;
               case 3:
                  if (this.autoSwitchBack.get()) {
                     if (this.advance(this.switchBackDelay.getInt())) {
                        InventoryHelper.selectHotbarSlot(this.previousSlot);
                        this.resetState();
                     }
                  } else {
                     this.resetState();
                  }
                  break;
               default:
                  this.resetState();
            }
         }
      }
   }

   private boolean advance(int threshold) {
      if (this.stateTicks == 0) {
         this.jitter = this.random.nextInt(this.randomize.getInt() + 1);
      }

      this.stateTicks++;
      return this.stateTicks > Math.max(0, threshold) + this.jitter;
   }

   public static boolean blocksAnchorPlacement() {
      AnchorMacroModule m = instance;
      if (m != null && m.isEnabled() && m.blockExtraAnchors.get()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null && mc.world != null) {
            BlockPos feet = mc.player.getBlockPos();
            Mutable p = new Mutable();

            for (int dx = -6; dx <= 6; dx++) {
               for (int dz = -6; dz <= 6; dz++) {
                  p.set(feet.getX() + dx, feet.getY(), feet.getZ() + dz);
                  if (mc.world.getBlockState(p).isOf(Blocks.RESPAWN_ANCHOR)) {
                     return true;
                  }
               }
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
