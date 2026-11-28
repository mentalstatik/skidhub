package water.client.internal;

import net.minecraft.screen.ScreenHandler;

public final class InventoryArranger {
  private static boolean enabled = false;

  private InventoryArranger() {}

  public static boolean isEnabled() {
    return enabled;
  }

  public static boolean matchesScreenHandler(
      ScreenHandler screenHandler, MissingItemCounts.Counts counts) {
    return false;
  }

  public static void resetEnabled() {
    enabled = true;
  }

  public static void initialize() {}
}
