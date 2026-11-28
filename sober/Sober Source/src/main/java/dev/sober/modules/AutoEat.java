package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class AutoEat extends Module {
   private final Setting<Integer> hunger = this.add(
      new IntSetting("Hunger", "Starts eating when your hunger bar is at or below this many points (20 is full).", 14, 1, 19)
   );
   private final Setting<Integer> health = this.add(
      new IntSetting("Health", "Also eats at or below this many hearts, even when you are not hungry. 0 turns it off.", 0, 0, 20) {
         @Override
         public String display() {
            return this.value == 0 ? "Off" : this.value + " hearts";
         }
      }
   );
   private final Setting<Boolean> gapples = this.add(new BoolSetting("Golden Apples", "Golden apples count as food too.", false));
   private final Setting<Boolean> pauseCombat = this.add(new BoolSetting("Pause In Combat", "Waits while you hold the attack key.", true));
   private final Setting<Boolean> switchBack = this.add(new BoolSetting("Switch Back", "Goes back to the slot you held before eating.", true));
   private boolean eating;
   private int previous = -1;

   public AutoEat() {
      super("Auto Eat", "Picks the best food in your hotbar and eats when your hunger or health gets low.", Category.COMBAT);
   }

   @Override
   public void onDisable() {
      this.stop();
   }

   @Override
   public void onGameLeft() {
      this.eating = false;
      this.previous = -1;
   }

   @Override
   public void onTick() {
      if (mc.player != null && mc.interactionManager != null && !mc.player.isCreative() && !mc.player.isSpectator()) {
         if (mc.currentScreen == null && (!this.pauseCombat.get() || !mc.options.attackKey.isPressed())) {
            if (this.eating) {
               if (this.isFood(mc.player.getMainHandStack()) && this.needsFood()) {
                  mc.options.useKey.setPressed(true);
               } else {
                  this.stop();
               }
            } else if (this.needsFood() && !mc.player.isUsingItem()) {
               int slot = this.bestFood();
               if (slot >= 0) {
                  this.previous = mc.player.getInventory().getSelectedSlot();
                  mc.player.getInventory().setSelectedSlot(slot);
                  mc.options.useKey.setPressed(true);
                  this.eating = true;
               }
            }
         } else {
            this.stop();
         }
      }
   }

   private boolean needsFood() {
      boolean hungry = mc.player.getHungerManager().getFoodLevel() <= this.hunger.get();
      boolean hurt = this.health.get() > 0 && mc.player.getHealth() <= this.health.get().intValue() * 2.0F && mc.player.getHungerManager().getFoodLevel() < 20;
      return hungry || hurt;
   }

   private void stop() {
      if (this.eating) {
         this.eating = false;
         mc.options.useKey.setPressed(false);
         if (this.switchBack.get() && this.previous >= 0 && mc.player != null) {
            mc.player.getInventory().setSelectedSlot(this.previous);
         }

         this.previous = -1;
      }
   }

   private int bestFood() {
      int best = -1;
      int bestValue = 0;

      for (int i = 0; i < 9; i++) {
         ItemStack stack = mc.player.getInventory().getStack(i);
         if (this.isFood(stack)) {
            int value = ((FoodComponent)stack.get(DataComponentTypes.FOOD)).nutrition();
            if (value > bestValue) {
               bestValue = value;
               best = i;
            }
         }
      }

      return best;
   }

   private boolean isFood(ItemStack stack) {
      FoodComponent food = (FoodComponent)stack.get(DataComponentTypes.FOOD);
      if (food == null) {
         return false;
      } else if (stack.isOf(Items.ROTTEN_FLESH)
         || stack.isOf(Items.SPIDER_EYE)
         || stack.isOf(Items.POISONOUS_POTATO)
         || stack.isOf(Items.PUFFERFISH)
         || stack.isOf(Items.CHORUS_FRUIT)
         || stack.isOf(Items.SUSPICIOUS_STEW)) {
         return false;
      } else {
         return !stack.isOf(Items.GOLDEN_APPLE) && !stack.isOf(Items.ENCHANTED_GOLDEN_APPLE) ? true : this.gapples.get();
      }
   }

   @Override
   public String getInfoString() {
      return this.eating ? "Eating" : null;
   }
}
