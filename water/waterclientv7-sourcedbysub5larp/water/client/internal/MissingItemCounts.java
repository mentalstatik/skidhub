package water.client.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.item.ItemStack;

public final class MissingItemCounts {
  private MissingItemCounts() {}

  public static boolean matchesCount(int intValue) {
    return false;
  }

  public static ItemStack getIcon(int intValue) {
    return ItemStack.EMPTY;
  }

  public static Map<String, MissingItemCounts.RemainingCount> emptyMap() {
    return Collections.emptyMap();
  }

  public static ItemStack getIcon(MissingItemCounts.ItemRequirement itemRequirement) {
    return ItemStack.EMPTY;
  }

  public static String computeString(MissingItemCounts.ItemRequirement itemRequirement) {
    return itemRequirement != null ? itemRequirement.string : "";
  }

  public static class Counts {
    public Map<Integer, MissingItemCounts.ItemRequirement> itemRequirementsByInteger =
        new HashMap<>();
  }

  public static class ItemRequirement {
    public String string = "";
    public int count = 1;
  }

  public static class RemainingCount {
    public int count = 0;
  }
}
