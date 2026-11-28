package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.world.World;

public class AnchorMacro extends Module {
   private final Setting<Boolean> useKey = this.add(new BoolSetting("Use Key", "Only works while you hold right click on the anchor.", true));
   private final Setting<Integer> explodeSlot = this.add(
      new IntSetting("Explode Slot", "Hotbar slot used to blow up the anchor. Auto takes an empty slot, a totem or another safe item.", 0, 0, 9) {
         @Override
         public String display() {
            return this.value == 0 ? "Auto" : String.valueOf(this.value);
         }
      }
   );
   private final Setting<Boolean> switchBack = this.add(new BoolSetting("Switch Back", "Goes back to the slot you held before.", true));
   private final Setting<Integer> delay = this.add(new IntSetting("Delay", "Ticks between charging and blowing up.", 2, 0, 10));
   private int previous = -1;
   private int timer;

   public AnchorMacro() {
      super("Anchor Macro", "Charges the respawn anchor you look at with glowstone and blows it up right after.", Category.COMBAT);
   }

   @Override
   public void onDisable() {
      this.restore();
   }

   @Override
   public void onTick() {
      if (mc.player != null && mc.world != null && mc.interactionManager != null) {
         if (this.useKey.get() && !mc.options.useKey.isPressed()) {
            this.restore();
         } else if (this.timer > 0) {
            this.timer--;
         } else if (mc.crosshairTarget instanceof BlockHitResult hit && hit.getType() == Type.BLOCK) {
            BlockState state = mc.world.getBlockState(hit.getBlockPos());
            if (!state.isOf(Blocks.RESPAWN_ANCHOR)) {
               this.restore();
            } else {
               PlayerInventory inventory = mc.player.getInventory();
               if ((Integer)state.get(RespawnAnchorBlock.CHARGES) == 0) {
                  for (int i = 0; i < 9; i++) {
                     if (inventory.getStack(i).isOf(Items.GLOWSTONE)) {
                        this.use(i, hit);
                        return;
                     }
                  }
               } else if (mc.world.getRegistryKey() != World.NETHER) {
                  int slot = this.explodeSlot(inventory);
                  if (slot >= 0) {
                     this.use(slot, hit);
                  }
               }
            }
         } else {
            this.restore();
         }
      }
   }

   private void use(int slot, BlockHitResult hit) {
      PlayerInventory inventory = mc.player.getInventory();
      if (this.previous < 0) {
         this.previous = inventory.getSelectedSlot();
      }

      inventory.setSelectedSlot(slot);
      mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
      mc.player.swingHand(Hand.MAIN_HAND);
      this.timer = this.delay.get();
   }

   private int explodeSlot(PlayerInventory inventory) {
      int chosen = this.explodeSlot.get() - 1;
      if (chosen >= 0) {
         return inventory.getStack(chosen).isOf(Items.GLOWSTONE) ? -1 : chosen;
      }

      for (int i = 0; i < 9; i++) {
         if (inventory.getStack(i).isEmpty()) {
            return i;
         }
      }

      for (int i = 0; i < 9; i++) {
         if (inventory.getStack(i).isOf(Items.TOTEM_OF_UNDYING)) {
            return i;
         }
      }

      for (int i = 0; i < 9; i++) {
         ItemStack stack = inventory.getStack(i);
         if (!stack.isOf(Items.GLOWSTONE) && !(stack.getItem() instanceof BlockItem)) {
            return i;
         }
      }

      return -1;
   }

   private void restore() {
      if (this.previous >= 0 && this.switchBack.get() && mc.player != null) {
         mc.player.getInventory().setSelectedSlot(this.previous);
      }

      this.previous = -1;
   }
}
