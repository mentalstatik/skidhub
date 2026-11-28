package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.collection.DefaultedList;
import water.client.legacy.module.ShulkerPreviewModule;
import water.client.module.FeatureModule;

public final class ShulkerPreview {
  private static ItemStack itemStack;
  private static float amount = 0.0F;
  private static float primaryAmount = 0.0F;
  private static ItemStack primaryItemStack;
  private static float secondaryAmount = 0.0F;
  private static float tertiaryAmount = 0.0F;
  private static long updatedAtMillis = 0L;
  private static final long h = 200L;

  private ShulkerPreview() {}

  public static boolean matchesState() {
    return itemStack != null;
  }

  public static void copy() {
    long longValue = System.currentTimeMillis();
    if (primaryItemStack != null && canItem(primaryItemStack) && longValue - updatedAtMillis < h) {
      itemStack = primaryItemStack.copy();
      amount = secondaryAmount;
      primaryAmount = tertiaryAmount;
    }
  }

  public static void resetItemStack() {
    Object value = null;
    itemStack = (ItemStack) value;
  }

  public static ItemStack getItemStack() {
    return itemStack;
  }

  public static float getPrimaryAmount() {
    return primaryAmount;
  }

  public static boolean canWindow() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null
        && instance.getWindow() != null
        && InputUtil.isKeyPressed(instance.getWindow(), 340);
  }

  public static int getItem(ItemStack itemStack2) {
    DyeColor dyeColor = null;
    if (itemStack2.getItem() instanceof BlockItem blockItem
        && blockItem.getBlock() instanceof ShulkerBoxBlock shulkerBoxBlock) {
      dyeColor = shulkerBoxBlock.getColor();
    }
    int intValue;
    if (dyeColor == null) {
      intValue = 9922455;
    } else {
      intValue = getEntityColor(dyeColor);
    }
    return 0xFF000000 | intValue;
  }

  public static boolean canWindowAndWindow() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null
        && instance.getWindow() != null
        && InputUtil.isKeyPressed(instance.getWindow(), 341);
  }

  public static float getAmount() {
    return amount;
  }

  public static boolean matchesState(ItemStack itemStack2) {
    if (!canItem(itemStack2)) {
      return false;
    } else {
      return matchesState() ? false : canWindow();
    }
  }

  public static List<Text> getStyle(ItemStack itemStack2) {
    if (!canItem(itemStack2)) {
      return List.of();
    }
    MutableText mutableText =
        Text.literal("Shift")
            .setStyle(Style.EMPTY.withColor(Formatting.YELLOW))
            .append(Text.literal(": preview").setStyle(Style.EMPTY.withColor(Formatting.GRAY)));
    MutableText mutableText2 =
        Text.literal("  Ctrl")
            .setStyle(Style.EMPTY.withColor(Formatting.YELLOW))
            .append(Text.literal(": pin  ").setStyle(Style.EMPTY.withColor(Formatting.GRAY)))
            .append(Text.literal("Shift+Ctrl").setStyle(Style.EMPTY.withColor(Formatting.YELLOW)))
            .append(Text.literal(": item info").setStyle(Style.EMPTY.withColor(Formatting.GRAY)));
    return List.of(
        Text.translatable("container.shulkerbox.contains", copyOfWithItemStack(itemStack2)),
        mutableText,
        mutableText2);
  }

  public static List<ItemStack> copyOf(ItemStack itemStack2) {
    var stacks = DefaultedList.ofSize(27, ItemStack.EMPTY);
    ContainerComponent containerComponent = itemStack2.get(DataComponentTypes.CONTAINER);
    if (containerComponent != null) {
      containerComponent.copyTo(stacks);
    }
    return List.copyOf(stacks);
  }

  private static boolean canCopyTo(ItemStack itemStack2) {
    ContainerComponent containerComponent = itemStack2.get(DataComponentTypes.CONTAINER);
    if (containerComponent == null) {
      return false;
    }
    var stacks = DefaultedList.ofSize(27, ItemStack.EMPTY);
    containerComponent.copyTo(stacks);
    for (ItemStack itemStack3 : (java.lang.Iterable<ItemStack>) (java.lang.Iterable<?>) stacks) {
      if (!itemStack3.isEmpty() && itemStack3.getItem() != Items.AIR) {
        return true;
      }
    }
    return false;
  }

  public static List<ItemStack> getCompactItems(ItemStack itemStack2) {
    ArrayList arrayList = new ArrayList();
    for (ItemStack right : copyOf(itemStack2)) {
      if (!right.isEmpty() && right.getItem() != Items.AIR) {
        List list = arrayList;
        ItemStack itemStack3 = computeItemStack(list, right);
        if (itemStack3 == null) {
          arrayList.add(right.copy());
        } else {
          itemStack3.increment(right.getCount());
        }
      }
    }
    arrayList.sort(
        (value, value2) ->
            Integer.compare(
                ((net.minecraft.item.ItemStack) value2).getCount(),
                ((net.minecraft.item.ItemStack) value).getCount()));
    FeatureModule.ensureInitialized();
    return arrayList;
  }

  public static int copyOfWithItemStack(ItemStack itemStack2) {
    int index = 0;
    for (ItemStack itemStack3 : copyOf(itemStack2)) {
      if (!itemStack3.isEmpty() && itemStack3.getItem() != Items.AIR) {
        index++;
      }
    }
    return index;
  }

  public static void updatePrimaryItemStack(
      ItemStack primaryItemStack2, int intValue, int intValue2) {
    primaryItemStack = primaryItemStack2;
    float secondaryAmount2 = intValue;
    secondaryAmount = secondaryAmount2;
    float tertiaryAmount2 = intValue2;
    tertiaryAmount = tertiaryAmount2;
    updatedAtMillis = System.currentTimeMillis();
  }

  private static ItemStack computeItemStack(List list, ItemStack right) {
    for (ItemStack left : (java.lang.Iterable<ItemStack>) (java.lang.Iterable<?>) list) {
      if (ItemStack.areEqual(left, right)) {
        return left;
      }
    }
    return null;
  }

  private static int getEntityColor(DyeColor dyeColor) {
    int entityColor = dyeColor.getEntityColor();
    int intValue = Math.max(38, entityColor >> 16 & 0xFF);
    int intValue2 = Math.max(38, entityColor >> 8 & 0xFF);
    int intValue3 = Math.max(38, entityColor & 0xFF);
    return intValue << 16 | intValue2 << 8 | intValue3;
  }

  public static boolean canItem(ItemStack itemStack2) {
    Item item;
    if (ShulkerPreviewModule.canINSTANCE()
        && itemStack2 != null
        && !itemStack2.isEmpty()
        && (item = itemStack2.getItem()) instanceof BlockItem
        && ((BlockItem) item).getBlock() instanceof ShulkerBoxBlock
        && itemStack2.get(DataComponentTypes.CONTAINER) != null) {
      if (canCopyTo(itemStack2)) {
        return true;
      }
    }
    return false;
  }

  static {
    Object value = null;
    itemStack = (ItemStack) value;
    Object value2 = null;
    primaryItemStack = (ItemStack) value2;
  }

  public static void ensureInitialized() {}
}
