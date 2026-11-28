package water.client.module.features;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

public final class GambleRigModule extends FeatureModule {
  private final SettingValue<Float> myResultSetting =
      new SettingValue<>("My Result", 9.0F, 1.0F, 9.0F);
  private final SettingValue<Boolean> autoSlotSwapSetting =
      new SettingValue<>("Auto Slot Swap", true);
  private static boolean enabled = false;
  private static BlockPos blockPos;
  private static BlockPos primaryBlockPos;
  private static final Map<Integer, ItemStack> ITEM_STACKS_BY_INTEGER = new LinkedHashMap<>();
  private static ItemStack itemStack;
  private static Item item;
  private static int count = -1;
  private static boolean primaryEnabled = false;
  private static boolean secondaryEnabled = false;
  private static int primaryCount = -1;
  private static int secondaryCount = -1;
  private static boolean tertiaryEnabled = false;
  private static int tertiaryCount = -1;

  public GambleRigModule() {
    super("Gamble Rig", FeatureCategory.MISC);
    this.addSetting(this.myResultSetting);
    this.addSetting(this.autoSlotSwapSetting);
  }

  @Override
  public void onEnable() {
    this.clear();
    enabled = true;
    if (instance.player != null) {
      instance.player.sendMessage(Text.literal("§d[GR] §fRight-click your dropper"), true);
    }
  }

  @Override
  public void onDisable() {
    this.clear();
  }

  private void clear() {
    this.clearForITEM_STACKS_BY_INTEGER();
    enabled = false;
    Object value = null;
    blockPos = (BlockPos) value;
    Object value2 = null;
    item = (Item) value2;
    secondaryCount = -1;
  }

  private void clearForITEM_STACKS_BY_INTEGER() {
    primaryEnabled = false;
    secondaryEnabled = false;
    count = -1;
    primaryCount = -1;
    Object value = null;
    itemStack = (ItemStack) value;
    tertiaryEnabled = false;
    ITEM_STACKS_BY_INTEGER.clear();
  }

  @Override
  public void onTick() {
    if (instance.player != null && instance.world != null) {
      this.clearForSlots();
      if (blockPos != null) {
        secondaryCount = Math.round(this.myResultSetting.getValue());
      }
    }
  }

  public static boolean canBlockState(BlockPos blockPos2) {
    FeatureModule string = ModuleManager.INSTANCE.computeString("Gamble Rig");
    if (string != null && string.isEnabled() && enabled) {
      MinecraftClient instance2 = MinecraftClient.getInstance();
      if (instance2.world == null) {
        return false;
      }
      if (!instance2.world.getBlockState(blockPos2).isOf(Blocks.DROPPER)
          && !instance2.world.getBlockState(blockPos2).isOf(Blocks.DISPENSER)) {
        return false;
      }
      blockPos = blockPos2.toImmutable();
      enabled = false;
      if (instance2.player != null) {
        instance2.player.sendMessage(Text.literal("§d[GR] §a✔ Dropper set — ready!"), true);
      }
      return true;
    } else {
      return false;
    }
  }

  private void clearForSlots() {
    if (!(instance.currentScreen instanceof HandledScreen)) {
      if (primaryEnabled || secondaryEnabled) {
        this.clearForITEM_STACKS_BY_INTEGER();
      }
    } else {
      ScreenHandler currentScreenHandler = instance.player.currentScreenHandler;
      if (currentScreenHandler != null && currentScreenHandler.slots.size() == 45) {
        if (!secondaryEnabled) {
          secondaryEnabled = true;
          this.getStack(currentScreenHandler);
        }
        if (primaryEnabled && !tertiaryEnabled) {
          boolean flag = false;
          for (int index = 0; index < 9; index++) {
            if (index != count) {
              Slot slot = currentScreenHandler.slots.get(index);
              if (!slot.hasStack() || slot.getStack().isEmpty()) {
                flag = true;
                break;
              }
            }
          }
          if (!flag) {
            tertiaryEnabled = true;
          }
        }
      }
    }
  }

  public static void hasStack() {
    if (!secondaryEnabled && !primaryEnabled) {
      MinecraftClient instance2 = MinecraftClient.getInstance();
      if (instance2.player != null) {
        ScreenHandler currentScreenHandler = instance2.player.currentScreenHandler;
        if (currentScreenHandler != null && currentScreenHandler.slots.size() == 45) {
          boolean flag = false;
          for (int index = 0; index < 9; index++) {
            Slot slot = currentScreenHandler.slots.get(index);
            if (slot.hasStack() && !slot.getStack().isEmpty()) {
              flag = true;
              break;
            }
          }
          if (flag) {
            FeatureModule string = ModuleManager.INSTANCE.computeString("Gamble Rig");
            if (string != null && string.isEnabled()) {
              secondaryEnabled = true;
              GambleRigModule gambleRigModule = (GambleRigModule) string;
              gambleRigModule.getStack(currentScreenHandler);
            }
          }
        }
      }
    }
  }

  private void getStack(ScreenHandler screenHandler) {
    if (primaryBlockPos != null && blockPos != null) {
      if (primaryBlockPos.equals(blockPos)) {
        int primaryCount2 = Math.round(this.myResultSetting.getValue());
        int count2 = Math.max(0, Math.min(8, primaryCount2 - 1));
        ITEM_STACKS_BY_INTEGER.clear();
        Object value = null;
        itemStack = (ItemStack) value;
        tertiaryEnabled = false;
        for (int index = 0; index < 9; index++) {
          Slot slot = screenHandler.slots.get(index);
          if (slot.hasStack() && !slot.getStack().isEmpty()) {
            ITEM_STACKS_BY_INTEGER.put(index, slot.getStack().copy());
            if (itemStack == null) {
              itemStack = slot.getStack().copy();
            }
            if (item == null) {
              item = slot.getStack().getItem();
            }
          }
        }
        if (itemStack != null && ITEM_STACKS_BY_INTEGER.containsKey(count2)) {
          count = count2;
          primaryCount = primaryCount2;
          primaryEnabled = true;
        }
      }
    }
  }

  public static void updatePrimaryBlockPos(BlockPos blockPos2) {
    primaryBlockPos = (blockPos2 != null ? blockPos2.toImmutable() : null);
  }

  public static boolean isPrimaryEnabled() {
    return primaryEnabled;
  }

  public static int getCount() {
    return count;
  }

  public static int getPrimaryCount() {
    return primaryCount;
  }

  public static ItemStack getItemStack() {
    return itemStack;
  }

  public static Item getItem() {
    return item;
  }

  public static boolean isTertiaryEnabled() {
    return tertiaryEnabled;
  }

  public static void resetTertiaryEnabled() {
    tertiaryEnabled = true;
  }

  public static void setTertiaryCount(int tertiaryCount2) {
    tertiaryCount = tertiaryCount2;
  }

  public static boolean canComputeString() {
    if (primaryEnabled && !tertiaryEnabled) {
      FeatureModule string = ModuleManager.INSTANCE.computeString("Gamble Rig");
      if (string != null && string.isEnabled()) {
        GambleRigModule gambleRigModule = (GambleRigModule) string;
        if (gambleRigModule.autoSlotSwapSetting.getValue()) {
          return true;
        }
      }
      return false;
    } else {
      return false;
    }
  }

  public static int hasStack(ScreenHandler screenHandler) {
    if (screenHandler == null) {
      return -1;
    }
    for (int index = 0; index < 9; index++) {
      if (index != count) {
        Slot slot = screenHandler.slots.get(index);
        if (!slot.hasStack() || slot.getStack().isEmpty()) {
          return index;
        }
      }
    }
    return -1;
  }

  public static boolean canComputeString(ItemStack itemStack2) {
    if (tertiaryCount >= 0 && tertiaryCount <= 8) {
      return false;
    }
    if (secondaryCount < 1 || item == null) {
      return false;
    }
    if (itemStack2.isEmpty()) {
      return false;
    }
    FeatureModule string = ModuleManager.INSTANCE.computeString("Gamble Rig");
    return string != null && string.isEnabled() ? itemStack2.getItem() == item : false;
  }

  public static Text literal() {
    return Text.literal(secondaryCount + "");
  }

  public static Text literalForGambleRigModule() {
    return Text.literal(secondaryCount + "");
  }

  public static boolean isPrimaryEnabledForPrimaryEnabled() {
    return primaryEnabled;
  }

  public static ItemStack computeItemStack(int intValue) {
    return ITEM_STACKS_BY_INTEGER.get(intValue);
  }

  public static ItemStack computeItemStackForITEM_STACKS_BY_INTEGER(int intValue) {
    return ITEM_STACKS_BY_INTEGER.get(intValue);
  }

  public static boolean matchesState() {
    return secondaryCount > 0;
  }

  public static int getSecondaryCount() {
    return secondaryCount;
  }

  public static int computeCount(ItemStack itemStack2) {
    return -1;
  }

  static {
    Object value = null;
    blockPos = (BlockPos) value;
    Object value2 = null;
    primaryBlockPos = (BlockPos) value2;
    Object value3 = null;
    itemStack = (ItemStack) value3;
    Object value4 = null;
    item = (Item) value4;
  }
}
