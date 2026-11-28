package water.client.internal;

import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;

public final class ShulkerPreviewInitializer {
  private static boolean enabled;

  private ShulkerPreviewInitializer() {}

  public static void init() {
    ShulkerPreview.ensureInitialized();
    if (!enabled) {
      enabled = true;
      TooltipComponentCallback.EVENT.register(
          tooltipData -> {
            ShulkerPreview.ensureInitialized();
            return tooltipData instanceof ShulkerTooltipData shulkerTooltipData
                ? new ShulkerTooltipComponent(shulkerTooltipData)
                : null;
          });
    }
  }
}
