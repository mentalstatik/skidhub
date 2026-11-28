package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.item.Items;

public class AutoDoubleHand extends Module {
   private final Setting<Integer> health = this.add(
      new IntSetting("Health", "Holds a totem in your main hand at or below this many hearts. 0 only reacts to pops.", 4, 0, 20) {
         @Override
         public String display() {
            return this.value == 0 ? "Off" : this.value + " hearts";
         }
      }
   );
   private final Setting<Boolean> onPop = this.add(new BoolSetting("On Pop", "Grabs a totem from your hotbar right after your offhand totem pops.", true));
   private final Setting<Boolean> switchBack = this.add(
      new BoolSetting("Switch Back", "Goes back to the slot you held once you are above the health again.", true)
   );
   private boolean hadOffhandTotem;
   private int previous = -1;

   public AutoDoubleHand() {
      super("Auto Double Hand", "Puts a totem in your main hand too when you are low or your offhand totem just popped.", Category.COMBAT);
   }

   @Override
   public void onDisable() {
      this.previous = -1;
   }

   @Override
   public void onTick() {
      if (mc.player != null && !mc.player.isCreative() && !mc.player.isSpectator() && mc.currentScreen == null) {
         boolean offhandTotem = mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING);
         boolean popped = this.hadOffhandTotem && !offhandTotem && mc.player.hurtTime > 0;
         this.hadOffhandTotem = offhandTotem;
         float hp = mc.player.getHealth() + mc.player.getAbsorptionAmount();
         boolean low = this.health.get() > 0 && hp <= this.health.get().intValue() * 2.0F;
         if ((low || this.onPop.get() && popped) && !mc.player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            int slot = CombatItems.hotbarSlot(stack -> stack.isOf(Items.TOTEM_OF_UNDYING));
            if (slot >= 0) {
               if (this.previous < 0) {
                  this.previous = mc.player.getInventory().getSelectedSlot();
               }

               mc.player.getInventory().setSelectedSlot(slot);
            }
         } else {
            if (!low && !popped && this.previous >= 0 && mc.player.hurtTime == 0) {
               if (this.switchBack.get()) {
                  mc.player.getInventory().setSelectedSlot(this.previous);
               }

               this.previous = -1;
            }
         }
      }
   }
}
