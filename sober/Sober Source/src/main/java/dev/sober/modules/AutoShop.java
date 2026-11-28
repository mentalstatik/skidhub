package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.ItemSetting;
import dev.sober.setting.Setting;
import dev.sober.util.DonutUtils;
import dev.sober.util.InvUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public class AutoShop extends Module {
   private static final Map<Item, int[]> SHOP_SLOTS = new LinkedHashMap<>();
   private final Setting<Item> item = this.add(
      new ItemSetting("Item", "Item to buy from /shop (item id, e.g. ender_pearl).", Items.SHULKER_BOX, SHOP_SLOTS::containsKey)
   );
   private final Setting<AutoShop.Mode> mode = this.add(
      new EnumSetting<>("Mode", "Drop: throw the bought items. Order: deliver them to the best paying /order.", AutoShop.Mode.Drop)
   );
   private final Setting<Integer> amount = this.add(new IntSetting("Amount", "Stacks of 64 to buy before emptying the inventory.", 36, 1, 36));
   private final Setting<Integer> delay = this.add(new IntSetting("Delay", "Ticks between actions.", 2, 0, 20));
   private final Setting<Integer> dropDelay = this.add(new IntSetting("Drop Delay", "Ticks between dropped stacks.", 1, 0, 20))
      .visible(() -> this.mode.get() == AutoShop.Mode.Drop);
   private int wait;
   private int bought;
   private boolean buying;
   private boolean emptying;
   private int categorySyncId = -1;
   private int orderSyncId = -1;

   public AutoShop() {
      super("Auto Shop", "Automatically buys the chosen item from /shop.", Category.DONUT);
   }

   @Override
   public void onEnable() {
      this.wait = 0;
      this.bought = 0;
      this.buying = false;
      this.emptying = false;
      this.categorySyncId = -1;
      this.orderSyncId = -1;
   }

   @Override
   public void onTick() {
      if (this.wait > 0) {
         this.wait--;
      } else {
         int[] slots = SHOP_SLOTS.get(this.item.get());
         if (slots != null) {
            if (this.emptying) {
               if (this.mode.get() == AutoShop.Mode.Drop) {
                  this.dropItems();
               } else {
                  this.deliverItems();
               }
            } else if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler container) {
               if (container.getRows() != 3) {
                  mc.player.closeHandledScreen();
                  this.wait = 10;
               } else if (this.buying) {
                  if (container.syncId == this.categorySyncId) {
                     this.wait = 1;
                  } else if (!container.getSlot(slots[1]).getStack().isOf(this.item.get())) {
                     DonutUtils.click(container.syncId, 17, 0, SlotActionType.PICKUP);
                     DonutUtils.click(container.syncId, 23, 0, SlotActionType.PICKUP);
                     this.wait = this.delay.get();
                     if (++this.bought >= this.amount.get()) {
                        this.bought = 0;
                        this.buying = false;
                        this.emptying = true;
                     }
                  } else {
                     this.buying = false;
                  }
               } else if (container.getSlot(slots[1]).getStack().isOf(this.item.get())) {
                  DonutUtils.click(container.syncId, slots[1], 0, SlotActionType.PICKUP);
                  this.buying = true;
                  this.categorySyncId = container.syncId;
                  this.wait = this.delay.get();
               } else {
                  DonutUtils.click(container.syncId, slots[0], 0, SlotActionType.PICKUP);
                  this.wait = this.delay.get();
               }
            } else {
               this.buying = false;
               this.categorySyncId = -1;
               DonutUtils.command("shop");
               this.wait = 20;
            }
         }
      }
   }

   private void dropItems() {
      if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler) {
         mc.player.closeHandledScreen();
         this.wait = 3;
      } else if (mc.currentScreen == null) {
         mc.setScreen(new InventoryScreen(mc.player));
         this.wait = 1;
      } else {
         for (int i = 0; i < 36; i++) {
            if (mc.player.getInventory().getStack(i).isOf(this.item.get())) {
               int slot = i < 9 ? i + 36 : i;
               DonutUtils.click(mc.player.playerScreenHandler.syncId, slot, 1, SlotActionType.THROW);
               if (this.dropDelay.get() > 0) {
                  this.wait = this.dropDelay.get();
                  return;
               }
            }
         }

         mc.setScreen(null);
         this.emptying = false;
      }
   }

   private void deliverItems() {
      if (!InvUtil.has(this.item.get())) {
         if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler) {
            mc.player.closeHandledScreen();
         }

         this.emptying = false;
         this.orderSyncId = -1;
         this.wait = 10;
      } else if (!(mc.player.currentScreenHandler instanceof GenericContainerScreenHandler container)) {
         DonutUtils.command("order " + this.item.get().getName().getString());
         this.wait = 20;
      } else {
         switch (container.getRows()) {
            case 3:
               DonutUtils.click(container.syncId, 15, 0, SlotActionType.PICKUP);
               this.orderSyncId = -1;
               this.wait = 10;
               break;
            case 4:
               int start = container.getRows() * 9;

               for (int slot = start; slot < container.slots.size(); slot++) {
                  if (container.getSlot(slot).getStack().isOf(this.item.get())) {
                     DonutUtils.click(container.syncId, slot, 1, SlotActionType.QUICK_MOVE);
                     this.wait = this.delay.get();
                     return;
                  }
               }

               mc.player.closeHandledScreen();
               this.wait = 10;
               break;
            case 5:
            default:
               mc.player.closeHandledScreen();
               this.wait = 10;
               break;
            case 6:
               this.pickOrder(container);
         }
      }
   }

   private void pickOrder(GenericContainerScreenHandler container) {
      if (container.syncId == this.orderSyncId) {
         this.wait = 2;
      } else {
         ItemStack sortButton = container.getSlot(47).getStack();
         if (sortButton.isEmpty()) {
            mc.player.closeHandledScreen();
            this.emptying = false;
            this.wait = 5;
         } else if (!DonutUtils.isSortActive(sortButton, "Most Money Per Item")) {
            DonutUtils.click(container.syncId, 47, 1, SlotActionType.QUICK_MOVE);
            this.wait = 2;
         } else {
            for (int slot = 0; slot < 45; slot++) {
               if (container.getSlot(slot).getStack().isOf(this.item.get())) {
                  DonutUtils.click(container.syncId, slot, 1, SlotActionType.QUICK_MOVE);
                  this.orderSyncId = container.syncId;
                  this.wait = 2;
                  return;
               }
            }

            mc.player.closeHandledScreen();
            this.emptying = false;
            this.wait = 10;
         }
      }
   }

   static {
      SHOP_SLOTS.put(Items.ENDER_CHEST, new int[]{11, 9});
      SHOP_SLOTS.put(Items.ENDER_PEARL, new int[]{11, 10});
      SHOP_SLOTS.put(Items.END_STONE, new int[]{11, 11});
      SHOP_SLOTS.put(Items.DRAGON_BREATH, new int[]{11, 12});
      SHOP_SLOTS.put(Items.END_ROD, new int[]{11, 13});
      SHOP_SLOTS.put(Items.CHORUS_FRUIT, new int[]{11, 14});
      SHOP_SLOTS.put(Items.POPPED_CHORUS_FRUIT, new int[]{11, 15});
      SHOP_SLOTS.put(Items.SHULKER_SHELL, new int[]{11, 16});
      SHOP_SLOTS.put(Items.SHULKER_BOX, new int[]{11, 17});
      SHOP_SLOTS.put(Items.BLAZE_ROD, new int[]{12, 9});
      SHOP_SLOTS.put(Items.NETHER_WART, new int[]{12, 10});
      SHOP_SLOTS.put(Items.GLOWSTONE_DUST, new int[]{12, 11});
      SHOP_SLOTS.put(Items.MAGMA_CREAM, new int[]{12, 12});
      SHOP_SLOTS.put(Items.GHAST_TEAR, new int[]{12, 13});
      SHOP_SLOTS.put(Items.QUARTZ, new int[]{12, 14});
      SHOP_SLOTS.put(Items.SOUL_SAND, new int[]{12, 15});
      SHOP_SLOTS.put(Items.MAGMA_BLOCK, new int[]{12, 16});
      SHOP_SLOTS.put(Items.CRYING_OBSIDIAN, new int[]{12, 17});
      SHOP_SLOTS.put(Items.OBSIDIAN, new int[]{13, 9});
      SHOP_SLOTS.put(Items.END_CRYSTAL, new int[]{13, 10});
      SHOP_SLOTS.put(Items.RESPAWN_ANCHOR, new int[]{13, 11});
      SHOP_SLOTS.put(Items.GLOWSTONE, new int[]{13, 12});
      SHOP_SLOTS.put(Items.TOTEM_OF_UNDYING, new int[]{13, 13});
      SHOP_SLOTS.put(Items.GOLDEN_APPLE, new int[]{13, 15});
      SHOP_SLOTS.put(Items.EXPERIENCE_BOTTLE, new int[]{13, 16});
      SHOP_SLOTS.put(Items.TIPPED_ARROW, new int[]{13, 17});
      SHOP_SLOTS.put(Items.POTATO, new int[]{14, 9});
      SHOP_SLOTS.put(Items.SWEET_BERRIES, new int[]{14, 10});
      SHOP_SLOTS.put(Items.MELON_SLICE, new int[]{14, 11});
      SHOP_SLOTS.put(Items.CARROT, new int[]{14, 12});
      SHOP_SLOTS.put(Items.APPLE, new int[]{14, 13});
      SHOP_SLOTS.put(Items.COOKED_CHICKEN, new int[]{14, 14});
      SHOP_SLOTS.put(Items.COOKED_BEEF, new int[]{14, 15});
      SHOP_SLOTS.put(Items.GOLDEN_CARROT, new int[]{14, 16});
      SHOP_SLOTS.put(Items.ENCHANTED_GOLDEN_APPLE, new int[]{14, 17});
   }

   public enum Mode {
      Drop,
      Order;
   }
}
