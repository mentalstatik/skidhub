package water.client.internal;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvents;
import water.client.module.FeatureModule;

public final class ChunkFinderHud {
  private static final ItemStack item = new ItemStack(Items.CHEST);
  private static final Set<ItemGuiElementRenderState> ITEM_GUI_ELEMENT_RENDER_STATES =
      Collections.newSetFromMap(new WeakHashMap<>());
  private static boolean enabled;
  private static Object object;
  private static long updatedAtNanos;
  private static String c;
  private static int count;

  public static void applyChunkFinderHud(ItemGuiElementRenderState itemGuiElementRenderState) {
    NotificationManager.ensureInitialized();
    if (enabled) {
      ITEM_GUI_ELEMENT_RENDER_STATES.add(itemGuiElementRenderState);
    }
  }

  public static boolean matchesItemGuiElementRenderState(
      ItemGuiElementRenderState itemGuiElementRenderState) {
    return ITEM_GUI_ELEMENT_RENDER_STATES.contains(itemGuiElementRenderState);
  }

  private ChunkFinderHud() {}

  public static void getSoundManager(Object value, int intValue, int intValue2) {
    getSoundManagerForBLOCK_NOTE_BLOCK_CHIME(value, intValue, intValue2);
  }

  public static void getSoundManagerForBLOCK_NOTE_BLOCK_CHIME(
      Object object2, int intValue, int intValue2) {
    object = object2;
    NotificationManager.ensureInitialized();
    updatedAtNanos = 0L;
    count = ThreadLocalRandom.current().nextInt(60, 101);
    c = ("X " + (intValue * 16 + 8) + "   Z " + (intValue2 * 16 + 8));
    MinecraftClient.getInstance()
        .getSoundManager()
        .play(PositionedSoundInstance.ui(SoundEvents.BLOCK_NOTE_BLOCK_CHIME.value(), 1.2F, 1.0F));
    FeatureModule.ensureInitialized();
  }

  public static void resetObject() {
    Object object2 = null;
    object = object2;
    Object value = null;
    c = (String) value;
  }

  public static void getMatrices(DrawContext drawContext) {
    NotificationManager.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (object != null) {
      if (instance.world != object) {
        resetObject();
      } else if (!instance.options.hudHidden) {
        long updatedAtNanos2 = System.nanoTime();
        if (updatedAtNanos == 0L) {
          updatedAtNanos = updatedAtNanos2;
        }
        long longValue = updatedAtNanos2 - updatedAtNanos;
        if (longValue >= 5000000000L) {
          resetObject();
        } else {
          float floatValue = Math.clamp((float) (5000000000L - longValue) / 7.0E7F, 0.0F, 1.0F);
          float floatValue2 = 1.0F - (float) Math.pow(1.0F - Math.min(1.0F, floatValue), 3.0);
          float nativeScale =
              Math.min(
                  water.client.module.features.HudModule.getAmount(),
                  Math.max(0.5F, (instance.getWindow().getScaledWidth() - 16) / 220.0F));
          float x =
              (instance.getWindow().getScaledWidth() - 10) / nativeScale
                  - 220.0F
                  + (1.0F - floatValue2) * 236.0F;
          float y = 10.0F / nativeScale;
          Render2D.flush();
          drawContext.createNewRootLayer();
          Render2D.getBatchedBlurRenderer(drawContext);
          GuiRenderer guiRenderer = new GuiRenderer(drawContext);
          guiRenderer.getMatrices();
          try {
            guiRenderer.getMatrices(nativeScale);
            water.client.module.features.HudModule.clamp(
                drawContext, guiRenderer, x, y, 220.0F, 60.0F, 10.0F);
            guiRenderer.applyGuiRenderer(x + 8.0F, y + 10.0F, 36.0F, 36.0F, 8.0F, 609288048);
            guiRenderer.text("OG CHUNK FINDER", x + 52.0F, y + 15.0F, 10.0F, -920069);
            guiRenderer.text(c, x + 52.0F, y + 31.0F, 9.0F, -6624336);
            guiRenderer.text("Packet Passing " + count, x + 52.0F, y + 44.0F, 8.0F, -7170402);
            guiRenderer.applyGuiRenderer(x + 10.0F, y + 54.0F, 200.0F, 2.0F, 1.0F, 687865855);
            guiRenderer.applyGuiRenderer(
                x + 10.0F,
                y + 54.0F,
                200.0F * (1.0F - (float) longValue / 5.0E9F),
                2.0F,
                1.0F,
                -11468944);
            getMatrices(drawContext, (x + 11.0F), (y + 14.0F));
          } finally {
            guiRenderer.getMatricesForBooleanValues();
            Render2D.flush();
          }
        }
      }
    }
  }

  private static void getMatrices(
      DrawContext drawContext, float floatValue, float waterclient_chatAnimDisplacement) {
    Render2D.flush();
    drawContext.getMatrices().pushMatrix();
    try {
      drawContext.getMatrices().translate(floatValue + 1.0F, waterclient_chatAnimDisplacement);
      drawContext.getMatrices().scale(1.75F, 1.75F);
      enabled = true;
      drawContext.drawItem(item, 0, 0);
    } finally {
      enabled = false;
      drawContext.getMatrices().popMatrix();
    }
  }
}
