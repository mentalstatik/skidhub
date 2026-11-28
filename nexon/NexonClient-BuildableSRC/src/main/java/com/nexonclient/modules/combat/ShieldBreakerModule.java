package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

public class ShieldBreakerModule extends Module {
   public final BooleanSetting switchBack = this.addSetting(new BooleanSetting("Switch Back", true));
   public final ModeSetting axePriority = this.addSetting(new ModeSetting("Axe Priority", new String[]{"Best", "Nearest"}, "Best"));
   public final SliderSetting switchDelay = this.addSetting(new SliderSetting("Switch Delay", 0.0F, 500.0F, 150.0F, 10.0F, "ms"));
   private int previousSlot = -1;
   private int tickCounter;
   private boolean waitingToSwapBack;
   private static ShieldBreakerModule instance;

   public ShieldBreakerModule() {
      super("Shield Breaker", "COMBAT", "Auto-switch to axe when target is blocking.");
      instance = this;
   }

   public static ShieldBreakerModule getActive() {
      return instance != null && instance.isEnabled() ? instance : null;
   }

   public static ShieldBreakerModule getInstance() {
      return instance;
   }

   @Override
   protected void onEnable() {
      this.resetState();
   }

   @Override
   protected void onDisable() {
      this.resetState();
   }

   public boolean isHoldingAxe(MinecraftClient mc) {
      ItemStack held = mc.player.getStackInHand(Hand.MAIN_HAND);
      return held.getItem() instanceof AxeItem;
   }

   public int findAxeSlot(MinecraftClient mc) {
      if (this.axePriority.is("Nearest")) {
         for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && stack.getItem() instanceof AxeItem) {
               return i;
            }
         }

         return -1;
      } else {
         int bestSlot = -1;
         float bestTier = -1.0F;

         for (int ix = 0; ix < 9; ix++) {
            ItemStack stack = mc.player.getInventory().getStack(ix);
            if (!stack.isEmpty() && stack.getItem() instanceof AxeItem) {
               float tier = this.getAxeTier((AxeItem)stack.getItem());
               if (tier > bestTier) {
                  bestTier = tier;
                  bestSlot = ix;
               }
            }
         }

         return bestSlot;
      }
   }

   private float getAxeTier(AxeItem axe) {
      return 1.0F;
   }

   private void swapToSlot(int slot) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (slot >= 0 && slot <= 8 && mc.player != null) {
         mc.player.getInventory().setSelectedSlot(slot);
      }
   }

   private void resetState() {
      this.previousSlot = -1;
      this.tickCounter = 0;
      this.waitingToSwapBack = false;
   }
}
