package water.client.module.features;

import java.util.ArrayList;
import java.util.Locale;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.input.MouseInput;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import water.client.internal.SettingValue;
import water.client.mixin.HandledScreenGetXMixin;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class AutoSellModule extends FeatureModule {
  private final SettingValue<Integer> loopDelayTicksSetting =
      new SettingValue<>("Loop Delay (ticks)", 10, 1, 100);
  private AutoSellModule.SellPhase sellPhase;
  private int count;
  private int primaryCount;
  private int secondaryCount;
  private int tertiaryCount;
  private int quaternaryCount;
  private int quinaryCount;
  private int senaryCount;
  private boolean enabled;

  public AutoSellModule() {
    super("Auto Sell", FeatureCategory.DONUT);
    this.addSetting(this.loopDelayTicksSetting);
  }

  @Override
  public ItemStack getModuleIcon() {
    return new ItemStack(Items.FURNACE);
  }

  @Override
  public void onEnable() {
    this.sellPhase = AutoSellModule.SellPhase.OPEN;
    this.senaryCount = 0;
    this.secondaryCount = 0;
    this.count = 0;
    this.primaryCount = 200;
    this.tertiaryCount = -1;
    this.enabled = false;
  }

  @Override
  public void onTick() {
    SpawnerProtectModule.ensureInitialized();
    if (instance.player != null && instance.world != null && instance.getNetworkHandler() != null) {
      this.count++;
      if (this.sellPhase == AutoSellModule.SellPhase.OPEN) {
        if (this.count >= this.secondaryCount) {
          if (instance.currentScreen instanceof HandledScreen handledScreen
              && handledScreen.getScreenHandler()
                  instanceof GenericContainerScreenHandler genericContainerScreenHandler
              && genericContainerScreenHandler.getRows() == 6
              && handledScreen.getTitle().getString().strip().equalsIgnoreCase("Sell")) {
            this.sellPhase = AutoSellModule.SellPhase.WAIT_MENU;
            this.primaryCount = this.count + 200;
          } else if (instance.currentScreen == null) {
            boolean flag = false;
            for (int index = 0; index < 36; index++) {
              if (instance.player.getInventory().getStack(index).isOf(Items.FURNACE)) {
                flag = true;
              }
            }
            if (flag) {
              instance.getNetworkHandler().sendChatCommand("sell");
              this.sellPhase = AutoSellModule.SellPhase.WAIT_MENU;
              this.primaryCount = this.count + 200;
            }
          }
        }
      } else if (instance.currentScreen instanceof HandledScreen handledScreen2
          && handledScreen2.getScreenHandler()
              instanceof GenericContainerScreenHandler genericContainerScreenHandler2
          && genericContainerScreenHandler2.getRows() == 6
          && handledScreen2.getTitle().getString().strip().equalsIgnoreCase("Sell")) {
        if (this.sellPhase == AutoSellModule.SellPhase.WAIT_SALE) {
          if (!genericContainerScreenHandler2.getCursorStack().isEmpty()) {
            this.resetSellPhase();
          } else if (this.count >= this.secondaryCount) {
            boolean flag2 = true;
            for (int index2 = 0; index2 < 53; index2++) {
              if (!genericContainerScreenHandler2.getSlot(index2).getStack().isEmpty()) {
                flag2 = false;
                break;
              }
            }
            if (flag2) {
              this.resetSellPhaseForLoopDelayTicksSetting();
              this.sellPhase = AutoSellModule.SellPhase.WAIT_MENU;
              this.enabled = true;
              this.primaryCount = this.count + 200;
            } else if (this.count > this.primaryCount) {
              this.resetSellPhase();
            }
          }
        } else {
          if (this.sellPhase == AutoSellModule.SellPhase.WAIT_MENU) {
            if (this.count < this.secondaryCount) {
              return;
            }
            ItemStack stack = genericContainerScreenHandler2.getSlot(53).getStack();
            if (!canString(stack)) {
              if (this.count > this.primaryCount) {
                this.resetSellPhase();
              }
              return;
            }
            this.tertiaryCount = genericContainerScreenHandler2.syncId;
            this.sellPhase = AutoSellModule.SellPhase.TRANSFER;
            this.secondaryCount = this.count + 1;
          }
          if (genericContainerScreenHandler2.syncId == this.tertiaryCount
              && genericContainerScreenHandler2.getCursorStack().isEmpty()) {
            ItemStack stack2 = genericContainerScreenHandler2.getSlot(53).getStack();
            if (canString(stack2)) {
              int quinaryCount2 = 0;
              for (int index3 = 0; index3 < 53; index3++) {
                ItemStack stack3 = genericContainerScreenHandler2.getSlot(index3).getStack();
                if (!stack3.isEmpty() && !stack3.isOf(Items.FURNACE)) {
                  this.resetSellPhase();
                  return;
                }
                quinaryCount2 += stack3.getCount();
              }
              if (this.count >= this.secondaryCount) {
                if (this.sellPhase == AutoSellModule.SellPhase.WAIT_TRANSFER) {
                  if (quinaryCount2 < this.quinaryCount + this.quaternaryCount) {
                    if (this.count > this.primaryCount) {
                      this.resetSellPhase();
                    }
                    return;
                  }
                  this.senaryCount = this.senaryCount + this.quaternaryCount;
                  this.sellPhase = AutoSellModule.SellPhase.TRANSFER;
                }
                ArrayList arrayList = new ArrayList();
                this.quaternaryCount = 0;
                for (Slot slot : genericContainerScreenHandler2.slots) {
                  if (slot.inventory == instance.player.getInventory()
                      && slot.getStack().isOf(Items.FURNACE)) {
                    arrayList.add(slot);
                    this.quaternaryCount = this.quaternaryCount + slot.getStack().getCount();
                  }
                }
                if (!arrayList.isEmpty()) {
                  this.quinaryCount = quinaryCount2;
                  this.sellPhase = AutoSellModule.SellPhase.WAIT_TRANSFER;
                  this.primaryCount = this.count + 100;
                  this.secondaryCount = this.count + 1;
                  for (Slot slot2 : (java.lang.Iterable<Slot>) (java.lang.Iterable<?>) arrayList) {
                    if (instance.currentScreen != handledScreen2
                        || genericContainerScreenHandler2.syncId != this.tertiaryCount
                        || !genericContainerScreenHandler2.getCursorStack().isEmpty()) {
                      this.resetSellPhase();
                      return;
                    }
                    if (slot2.getStack().isOf(Items.FURNACE)) {
                      this.applyAutoSellModule(handledScreen2, slot2, true);
                    }
                  }
                } else if (quinaryCount2 == 0) {
                  this.senaryCount = 0;
                  this.secondaryCount = this.count + 1;
                } else {
                  this.sellPhase = AutoSellModule.SellPhase.WAIT_SALE;
                  this.primaryCount = this.count + 200;
                  this.secondaryCount = this.count + 1;
                  Slot slot3 = genericContainerScreenHandler2.getSlot(53);
                  this.applyAutoSellModule(handledScreen2, slot3, false);
                }
              }
            } else if (this.sellPhase != AutoSellModule.SellPhase.WAIT_SALE
                || this.count >= this.primaryCount) {
              this.resetSellPhase();
            }
          } else {
            this.resetSellPhase();
          }
        }
      } else if (this.enabled && instance.currentScreen == null) {
        this.resetSellPhaseForLoopDelayTicksSetting();
      } else if (this.sellPhase != AutoSellModule.SellPhase.WAIT_MENU
          || this.count >= this.primaryCount) {
        if (this.sellPhase == AutoSellModule.SellPhase.WAIT_SALE
            && instance.currentScreen == null) {
          this.resetSellPhaseForLoopDelayTicksSetting();
        } else {
          this.resetSellPhase();
        }
      }
    } else {
      this.resetSellPhaseForLoopDelayTicksSetting();
    }
  }

  private void resetSellPhaseForLoopDelayTicksSetting() {
    this.sellPhase = AutoSellModule.SellPhase.OPEN;
    this.enabled = false;
    this.tertiaryCount = -1;
    this.quinaryCount = 0;
    this.quaternaryCount = 0;
    this.senaryCount = 0;
    this.secondaryCount = (this.count + this.loopDelayTicksSetting.getValue());
  }

  private static boolean canString(ItemStack itemStack) {
    SpawnerProtectModule.ensureInitialized();
    if (!itemStack.isEmpty() && !itemStack.isOf(Items.FURNACE)) {
      String string = itemStack.getName().getString();
      LoreComponent loreComponent = itemStack.get(DataComponentTypes.LORE);
      if (loreComponent != null) {
        for (Text text : loreComponent.lines()) {
          string = string + " " + text.getString();
        }
      }
      return string.toLowerCase(Locale.ROOT).contains("click to sell items");
    } else {
      return false;
    }
  }

  private void applyAutoSellModule(HandledScreen handledScreen, Slot slot, boolean flag) {
    SpawnerProtectModule.ensureInitialized();
    HandledScreenGetXMixin handledScreenGetXMixin = (HandledScreenGetXMixin) handledScreen;
    Click click =
        new Click(
            handledScreenGetXMixin.water$getX() + slot.x + 8,
            handledScreenGetXMixin.water$getY() + slot.y + 8,
            new MouseInput(0, flag ? 1 : 0));
    handledScreen.mouseClicked(click, false);
    if (instance.currentScreen == handledScreen) {
      handledScreen.mouseReleased(click);
    }
  }

  private void resetSellPhase() {
    SpawnerProtectModule.ensureInitialized();
    this.resetSellPhaseForLoopDelayTicksSetting();
    if (instance.currentScreen instanceof HandledScreen handledScreen
        && handledScreen.getScreenHandler()
            instanceof GenericContainerScreenHandler genericContainerScreenHandler
        && genericContainerScreenHandler.getRows() == 6
        && handledScreen.getTitle().getString().strip().equalsIgnoreCase("Sell")) {
      this.sellPhase = AutoSellModule.SellPhase.WAIT_MENU;
      this.enabled = true;
    }
    this.secondaryCount = (this.count + Math.max(20, this.loopDelayTicksSetting.getValue()));
    this.primaryCount = (this.secondaryCount + 200);
  }

  private enum SellPhase {
    OPEN,
    WAIT_MENU,
    TRANSFER,
    WAIT_TRANSFER,
    WAIT_SALE;
  }
}
