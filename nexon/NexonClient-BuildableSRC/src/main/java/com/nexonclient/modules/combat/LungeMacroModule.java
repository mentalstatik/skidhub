package com.nexonclient.modules.combat;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.Keys;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PiercingWeaponComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class LungeMacroModule extends Module {
   public final KeybindSetting key = this.addSetting(new KeybindSetting("Key", "Press this to lunge with your spear.", -1));
   public final BooleanSetting waitForCharge = this.addSetting(
      new BooleanSetting("Wait for charge", "Jab as soon as the spear is charged enough (switching resets it).", true)
   );
   public final SliderSetting maxWait = this.addSetting(
      new SliderSetting(
         "Max wait",
         "Give up if the spear isn't ready after this long. Switching items resets the charge, and a spear takes over a second to charge.",
         10.0F,
         100.0F,
         60.0F,
         1.0F,
         " ticks"
      )
   );
   public final BooleanSetting fromInventory = this.addSetting(
      new BooleanSetting("From inventory", "No spear in your hotbar: swap one in from your inventory, lunge, swap it back.", true)
   );
   public final BooleanSetting switchBack = this.addSetting(new BooleanSetting("Switch back", "Go back to what you were holding after the lunge.", true));
   private LungeMacroModule.Step step = LungeMacroModule.Step.IDLE;
   private boolean wasDown;
   private boolean requested;
   private int waited;
   private int restoreSelected = -1;
   private int swappedInventorySlot = -1;
   private int swappedHotbarSlot = -1;

   public LungeMacroModule() {
      super("Lunge Macro", "COMBAT", "One key swaps to your spear, lunges with it and switches back.");
      this.setEnabled(true);
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   public void fire() {
      this.requested = true;
   }

   private void tick(MinecraftClient mc) {
      ClientPlayerEntity p = mc.player;
      if (true && p != null && mc.interactionManager != null) {
         int k = this.key.getValue();
         boolean down = k > 0 && mc.currentScreen == null && Keys.isDown(mc.getWindow().getHandle(), k);
         if (down && !this.wasDown) {
            this.requested = true;
         }

         this.wasDown = down;
         switch (this.step) {
            case IDLE:
               if (this.requested && mc.currentScreen == null && canLunge(p) && this.takeSpear(mc, p)) {
                  this.step = LungeMacroModule.Step.WAIT;
                  this.waited = 0;
                  this.tryJab(mc, p);
               }

               this.requested = false;
               break;
            case WAIT:
               this.tryJab(mc, p);
               break;
            case DONE:
               this.putBack(mc, p);
               this.step = LungeMacroModule.Step.IDLE;
         }
      } else {
         this.requested = false;
         this.wasDown = false;
         this.step = LungeMacroModule.Step.IDLE;
         this.restoreSelected = this.swappedInventorySlot = this.swappedHotbarSlot = -1;
      }
   }

   private void tryJab(MinecraftClient mc, ClientPlayerEntity p) {
      ItemStack held = p.getMainHandStack();
      PiercingWeaponComponent spear = held.isEmpty() ? null : held.get(DataComponentTypes.PIERCING_WEAPON);
      if (spear == null) {
         this.putBack(mc, p);
         this.step = LungeMacroModule.Step.IDLE;
      } else {
         boolean blocked = p.isUsingItem() || p.hasVehicle() || mc.interactionManager.isFlyingLocked();
         boolean charged = !this.waitForCharge.get() || !p.isBelowMinimumAttackCharge(held, 0);
         if (!blocked && charged) {
            mc.interactionManager.attackWithPiercingWeapon(spear);
            p.swingHand(Hand.MAIN_HAND);
            this.step = LungeMacroModule.Step.DONE;
         } else {
            if (++this.waited > this.maxWait.getInt()) {
               say(blocked ? "Can't lunge right now (using an item or riding)." : "Your spear wasn't charged in time. Raise Max wait.");
               this.putBack(mc, p);
               this.step = LungeMacroModule.Step.IDLE;
            }
         }
      }
   }

   private static boolean canLunge(ClientPlayerEntity p) {
      String why = null;
      if (p.hasVehicle()) {
         why = "Can't lunge while riding.";
      } else if (p.isGliding()) {
         why = "Can't lunge while gliding.";
      } else if (p.isTouchingWater()) {
         why = "Can't lunge in water.";
      } else if (!p.getHungerManager().canSprint() && !p.getAbilities().allowFlying) {
         why = "Too hungry to lunge (needs more than 3 hunger bars).";
      }

      if (why != null) {
         say(why);
      }

      return why == null;
   }

   private boolean takeSpear(MinecraftClient mc, ClientPlayerEntity p) {
      PlayerInventory inv = p.getInventory();
      int held = inv.getSelectedSlot();
      this.restoreSelected = this.swappedInventorySlot = this.swappedHotbarSlot = -1;
      int hotbar = pick(inv, held);
      if (hotbar >= 0) {
         if (!hasLunge(inv.getStack(hotbar))) {
            say("That spear has no Lunge: it will only jab.");
         }

         inv.setSelectedSlot(hotbar);
         if (hotbar != held && this.switchBack.get()) {
            this.restoreSelected = held;
         }

         return true;
      } else {
         if (this.fromInventory.get()) {
            int best = -1;

            for (int i = 9; i < 36 && best < 0; i++) {
               if (isSpear(inv.getStack(i)) && hasLunge(inv.getStack(i))) {
                  best = i;
               }
            }

            for (int ix = 9; ix < 36 && best < 0; ix++) {
               if (isSpear(inv.getStack(ix))) {
                  best = ix;
               }
            }

            if (best >= 0) {
               if (!hasLunge(inv.getStack(best))) {
                  say("That spear has no Lunge: it will only jab.");
               }

               mc.interactionManager.clickSlot(p.playerScreenHandler.syncId, best, held, SlotActionType.SWAP, p);
               if (this.switchBack.get()) {
                  this.swappedInventorySlot = best;
                  this.swappedHotbarSlot = held;
               }

               return true;
            }
         }

         say(this.fromInventory.get() ? "No spear on you." : "No spear in your hotbar.");
         return false;
      }
   }

   private void putBack(MinecraftClient mc, ClientPlayerEntity p) {
      if (this.swappedInventorySlot >= 0) {
         mc.interactionManager.clickSlot(p.playerScreenHandler.syncId, this.swappedInventorySlot, this.swappedHotbarSlot, SlotActionType.SWAP, p);
      }

      if (this.restoreSelected >= 0) {
         p.getInventory().setSelectedSlot(this.restoreSelected);
      }

      this.restoreSelected = this.swappedInventorySlot = this.swappedHotbarSlot = -1;
   }

   private static boolean isSpear(ItemStack s) {
      return s != null && !s.isEmpty() && s.get(DataComponentTypes.PIERCING_WEAPON) != null;
   }

   private static boolean hasLunge(ItemStack s) {
      for (RegistryEntry<Enchantment> e : s.getEnchantments().getEnchantments()) {
         if (e.matchesKey(Enchantments.LUNGE)) {
            return true;
         }
      }

      return false;
   }

   private static int pick(PlayerInventory inv, int held) {
      if (isSpear(inv.getStack(held)) && hasLunge(inv.getStack(held))) {
         return held;
      } else {
         for (int i = 0; i < 9; i++) {
            if (isSpear(inv.getStack(i)) && hasLunge(inv.getStack(i))) {
               return i;
            }
         }

         if (isSpear(inv.getStack(held))) {
            return held;
         } else {
            for (int ix = 0; ix < 9; ix++) {
               if (isSpear(inv.getStack(ix))) {
                  return ix;
               }
            }

            return -1;
         }
      }
   }

   private static void say(String text) {
      Notifications.push("Lunge Macro", text, Icons.Type.INFO, -1876643, 2500L);
   }

   private static enum Step {
      IDLE,
      WAIT,
      DONE;
   }
}
