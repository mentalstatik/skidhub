package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.Identifier;

public final class RenderItem {
  private static boolean enabled;

  private RenderItem() {}

  public static void flush() {
    getItemRenderer().flush();
  }

  public static void resetINSTANCE() {
    ItemRenderer.resetINSTANCE();
    ClientLog.logger.info("[RenderItem] RenderItem closed");
  }

  public static void registerReloadListenerForLogger() {
    registerReloadListener();
    ClientLog.logger.info("[RenderItem] RenderItem initialized");
  }

  public static void getItemRenderOptions(
      ItemStack stack, float x, float y, float floatValue, float alpha) {
    enqueue(stack, x, y, floatValue, ItemRenderOptions.getItemRenderOptions().alpha(alpha));
  }

  public static void getItemRenderOptions(ItemStack stack, float x, float y, float floatValue) {
    enqueue(stack, x, y, floatValue, ItemRenderOptions.getItemRenderOptions());
  }

  public static void enqueue(
      ItemStack stack, float x, float y, float size, ItemRenderOptions options) {
    ItemCommand itemCommand = new ItemCommand(stack, x, y, size, options, 0);
    getItemRenderer().enqueue(itemCommand);
    computeCount(itemCommand);
  }

  public static void enqueue(
      String text, float x, float y, float floatValue, ItemRenderOptions options) {
    enqueue(isBlank(text), x, y, floatValue, options);
  }

  public static void getItemRenderOptions(String text, float x, float y, float floatValue) {
    enqueue(isBlank(text), x, y, floatValue, ItemRenderOptions.getItemRenderOptions());
  }

  private static void registerReloadListener() {
    if (!enabled) {
      Identifier identifier = Identifier.of("waterclient", "render_item_cache");
      ResourceLoader.get(ResourceType.CLIENT_RESOURCES)
          .registerReloader(
              identifier,
              (SynchronousResourceReloader) (resourceManager -> getItemRendererAndClearCaches()));
      enabled = true;
    }
  }

  private static ItemRenderer getItemRenderer() {
    return ItemRenderer.getItemRenderer();
  }

  public static void getItemRendererAndBeginGuiFrame() {
    getItemRenderer().beginGuiFrame();
  }

  public static void getItemRendererAndPrepareBuffers() {
    getItemRenderer().prepareBuffers();
  }

  public static boolean isItemPipeline(RenderPipeline renderPipeline) {
    return getItemRenderer().isItemPipeline(renderPipeline);
  }

  public static void getItemRenderer(DrawContext drawContext) {
    getItemRenderer().beginFrame(drawContext);
  }

  public static void getItemRenderer(RenderPass waterclient_currentRenderPass) {
    getItemRenderer().bindParams(waterclient_currentRenderPass);
  }

  public static void getItemRendererAndClearCaches() {
    getItemRenderer().clearCaches();
  }

  private static ItemStack isBlank(String text) {
    ItemRenderer.ensureInitialized();
    if (text != null && !text.isBlank()) {
      Identifier id =
          text.indexOf(58) >= 0
              ? Identifier.tryParse(text.trim())
              : Identifier.ofVanilla(text.trim());
      if (id == null) {
        return ItemStack.EMPTY;
      }
      Item item = Registries.ITEM.getOptionalValue(id).orElse(null);
      return item == null ? ItemStack.EMPTY : item.getDefaultStack();
    } else {
      return ItemStack.EMPTY;
    }
  }

  private static void computeCount(
      int intValue, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    String text = Integer.toString(intValue);
    float floatValue5 = Math.max(6.0F, floatValue3 * 0.34F);
    float blank = Render2D.isBlank("semi_bold", text, floatValue5);
    float floatValue6 = floatValue + floatValue3 - blank + Math.max(1.0F, floatValue3 * 0.04F);
    float floatValue7 =
        floatValue2 + floatValue3 - floatValue5 - Math.max(0.0F, floatValue3 * 0.01F);
    int intValue2 = Math.round(170.0F * floatValue4);
    int intValue3 = Math.round(255.0F * floatValue4);
    Render2D.enqueue(
        "semi_bold",
        text,
        floatValue6 + 1.0F,
        floatValue7 + 1.0F,
        floatValue5,
        GlStateSnapshot.computeCount(0, 0, 0, intValue2));
    Render2D.enqueue(
        "semi_bold",
        text,
        floatValue6,
        floatValue7,
        floatValue5,
        GlStateSnapshot.computeCount(255, 255, 255, intValue3));
  }

  private static void computeCount(
      ItemStack itemStack,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    float width = Math.max(8.0F, floatValue3 * 0.78F);
    float height = Math.max(1.5F, floatValue3 * 0.07F);
    float y = floatValue2 + floatValue3 - height - Math.max(1.0F, floatValue3 * 0.08F);
    float floatValue5 = Math.max(0.0F, Math.min(1.0F, itemStack.getItemBarStep() / 13.0F));
    int itemBarColor = itemStack.getItemBarColor();
    Render2D.applyRender2DWithAmountAmountAmount(
        (floatValue + (floatValue3 - width) * 0.5F),
        y,
        width,
        height,
        height * 0.5F,
        GlStateSnapshot.computeCount(0, 0, 0, Math.round(150.0F * floatValue4)));
    Render2D.applyRender2DWithAmountAmountAmount(
        (floatValue + (floatValue3 - width) * 0.5F),
        y,
        Math.max(1.0F, width * floatValue5),
        height,
        height * 0.5F,
        GlStateSnapshot.computeCount(
            itemBarColor >>> 16 & 0xFF,
            itemBarColor >>> 8 & 0xFF,
            itemBarColor & 0xFF,
            Math.round(240.0F * floatValue4)));
  }

  private static void computeCount(ItemCommand itemCommand) {
    ItemRenderer.ensureInitialized();
    if (itemCommand.visible()) {
      ItemStack itemStack = itemCommand.stack();
      ItemRenderOptions itemRenderOptions = itemCommand.options();
      if (itemRenderOptions.showDurability() && itemStack.isItemBarVisible()) {
        float floatValue = itemCommand.x();
        float floatValue2 = itemCommand.y();
        float size = itemCommand.size();
        float floatValue3 = itemRenderOptions.alpha();
        computeCount(itemStack, floatValue, floatValue2, size, floatValue3);
      }
      if (itemRenderOptions.showCount() && itemStack.getCount() > 1) {
        int count = itemStack.getCount();
        float floatValue4 = itemCommand.x();
        float floatValue5 = itemCommand.y();
        float size2 = itemCommand.size();
        float floatValue6 = itemRenderOptions.alpha();
        computeCount(count, floatValue4, floatValue5, size2, floatValue6);
      }
    }
  }
}
