package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.ItemSetting;
import dev.sober.setting.Setting;
import dev.sober.setting.StringSetting;
import dev.sober.util.DonutUtils;
import dev.sober.util.InvUtil;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public class AutoSell extends Module {
   private final Setting<AutoSell.Mode> mode = this.add(
      new EnumSetting<>("Mode", "Sell: /sell GUI. Order: deliver to the best paying /order.", AutoSell.Mode.Sell)
   );
   private final Setting<Item> item = this.add(new ItemSetting("Item", "Item to sell (item id, e.g. sea_pickle).", Items.SEA_PICKLE));
   private final Setting<String> targetPlayer = this.add(new StringSetting("Order Player", "Only deliver to orders of this player (empty = anyone).", ""))
      .visible(() -> this.mode.get() == AutoSell.Mode.Order);
   private final Setting<Integer> delay = this.add(new IntSetting("Delay", "Delay in ticks between moving stacks.", 2, 0, 20));
   private final Setting<Boolean> quickDeliver = this.add(new BoolSetting("Quick Deliver", "Move all matching stacks in a single tick.", true));
   private int wait;

   public AutoSell() {
      super("Auto Sell", "Automatically sells the chosen item via /sell or /order.", Category.DONUT);
   }

   @Override
   public void onEnable() {
      this.wait = 0;
   }

   @Override
   public void onTick() {
      if (this.wait > 0) {
         this.wait--;
      } else if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler container) {
         switch (container.getRows()) {
            case 3:
               if (this.mode.get() == AutoSell.Mode.Order) {
                  DonutUtils.click(container.syncId, 15, 1, SlotActionType.QUICK_MOVE);
                  this.wait = 10;
               }
               break;
            case 4:
               this.depositItems(container);
            case 5:
            default:
               break;
            case 6:
               if (this.mode.get() == AutoSell.Mode.Order) {
                  this.pickOrder(container);
               }
         }
      } else {
         this.openGui();
      }
   }

   private void openGui() {
      if (!InvUtil.has(this.item.get())) {
         this.wait = 20;
      } else {
         if (this.mode.get() == AutoSell.Mode.Sell) {
            DonutUtils.command("sell");
         } else {
            String name = this.item.get() == Items.BONE ? "Bones" : this.item.get().getName().getString();
            if (!this.targetPlayer.get().isBlank()) {
               name = name + " " + this.targetPlayer.get().trim();
            }

            DonutUtils.command("order " + name);
         }

         this.wait = 20;
      }
   }

   private void depositItems(GenericContainerScreenHandler container) {
      int containerSize = container.getRows() * 9;
      List<Integer> slots = new ArrayList<>();
      ItemStack reference = ItemStack.EMPTY;

      for (int slot = containerSize; slot < container.slots.size(); slot++) {
         ItemStack stack = container.getSlot(slot).getStack();
         if (!stack.isEmpty() && stack.getItem() == this.item.get()) {
            if (reference.isEmpty()) {
               reference = stack;
            }

            if (ItemStack.areItemsAndComponentsEqual(reference, stack)) {
               slots.add(slot);
            }
         }
      }

      if (slots.isEmpty()) {
         mc.player.closeHandledScreen();
         this.wait = 10;
      } else {
         if (!this.quickDeliver.get() && this.delay.get() != 0) {
            DonutUtils.click(container.syncId, slots.getFirst(), 0, SlotActionType.QUICK_MOVE);
            this.wait = this.delay.get();
         } else {
            for (int slot : slots) {
               DonutUtils.click(container.syncId, slot, 0, SlotActionType.QUICK_MOVE);
            }

            this.wait = 5;
         }
      }
   }

   private void pickOrder(GenericContainerScreenHandler container) {
      ItemStack sortButton = container.getSlot(47).getStack();
      if (sortButton.isEmpty()) {
         this.wait = 2;
      } else if (!DonutUtils.isSortActive(sortButton, "Most Money Per Item")) {
         DonutUtils.click(container.syncId, 47, 1, SlotActionType.QUICK_MOVE);
         this.wait = 5;
      } else {
         for (int slot = 0; slot < 45; slot++) {
            if (container.getSlot(slot).getStack().isOf(this.item.get())) {
               DonutUtils.click(container.syncId, slot, 1, SlotActionType.QUICK_MOVE);
               this.wait = 10;
               return;
            }
         }

         mc.player.closeHandledScreen();
         this.wait = 40;
      }
   }

   public enum Mode {
      Sell,
      Order;
   }
}
