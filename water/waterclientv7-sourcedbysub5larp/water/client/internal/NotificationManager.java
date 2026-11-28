package water.client.internal;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Util;
import water.client.module.features.WaterModule;

public final class NotificationManager {
  public static final NotificationManager INSTANCE = new NotificationManager();
  private final List<NotificationManager.Notification> notifications = new CopyOnWriteArrayList<>();

  private NotificationManager() {}

  public void acceptString(String text2, boolean flag) {}

  public void initialize() {}

  public void renderWithDrawContext(DrawContext drawContext) {
    this.render(drawContext);
  }

  public void copy(String text2, String text3, ItemStack icon, int intValue) {
    var notifications2 = this.notifications;
    ItemStack icon2 = icon == null ? ItemStack.EMPTY : icon.copy();
    long measuringTimeMs = Util.getMeasuringTimeMs();
    notifications2.add(
        0,
        new NotificationManager.Notification(
            (text2 == null ? "" : text2),
            (text3 == null ? "" : text3),
            icon2,
            intValue,
            measuringTimeMs));
    while (true) {
      if (this.notifications.size() <= 5) {
        return;
      }
      this.notifications.remove(this.notifications.size() - 1);
    }
  }

  public void render(DrawContext drawContext) {
    if (!this.notifications.isEmpty()) {
      MinecraftClient instance = MinecraftClient.getInstance();
      long measuringTimeMs = Util.getMeasuringTimeMs();
      this.notifications.removeIf(
          notification -> {
            return notification.matchesTimestamp(measuringTimeMs);
          });
      if (!this.notifications.isEmpty()) {
        drawContext.createNewRootLayer();
        float floatValue = instance.getWindow().getScaledWidth() - 170.0F - 8.0F;
        float floatValue2 = instance.getWindow().getScaledHeight() - 36.0F - 8.0F;
        float naN = WaterModule.isNaN();
        int index = 0;
        while (true) {
          if (index >= this.notifications.size()) {
            return;
          }
          NotificationManager.Notification notification2 = this.notifications.get(index);
          float amount = notification2.computeAmount(measuringTimeMs);
          if (!(amount <= 0.0F)) {
            float floatValue3 = floatValue + (1.0F - amount) * 184.0F;
            float floatValue4 = floatValue2 - index * 41.0F;
            int count2 = notification2.count;
            computeCount(count2, amount);
            int alphaAndBackground = WaterModule.getAlphaAndBackground();
            float floatValue5 = amount * 0.97F;
            int intValue = computeCount(alphaAndBackground, floatValue5);
            int intValue2 = computeCount(-16777216, (amount * 0.45F));
            int alphaAndBackground2 = WaterModule.getAlphaAndBackground();
            int count3 = notification2.count;
            int intValue3 = computeCount(alphaAndBackground2, count3);
            int intValue4 = computeCount(intValue3, amount);
            floatValue5 = floatValue4 + 2.0F;
            Immediate2D.drawRoundedRect(
                drawContext, (floatValue3 + 2.0F), floatValue5, 170.0F, 36.0F, naN, intValue2);
            Immediate2D.drawRoundedRect(
                drawContext, floatValue3, floatValue4, 170.0F, 36.0F, naN, intValue);
            Immediate2D.drawOutline(
                drawContext, floatValue3, floatValue4, 170.0F, 36.0F, naN, 1.0F, intValue4);
            float floatValue8 = floatValue3 + 7.0F + 3.0F;
            int intValue5 = computeCount(-15724528, (amount * 0.7F));
            floatValue5 = (floatValue4 + 10.0F) - 2.0F;
            Immediate2D.drawRoundedRect(
                drawContext,
                (floatValue8 - 2.0F),
                floatValue5,
                20.0F,
                20.0F,
                (naN * 0.5F),
                intValue5);
            if (!notification2.item.isEmpty()) {
              drawContext.drawItem(
                  notification2.item, (int) floatValue8, (int) (floatValue4 + 10.0F));
            }
            AwtFont INSTANCE2 = AwtFont.INSTANCE;
            int color = computeCount(-1, amount);
            int intValue6 = notification2.count | 0xFF000000;
            int color2 = computeCount(intValue6, amount);
            INSTANCE2.getClear("A");
            INSTANCE2.getGlTextureView(
                drawContext,
                notification2.text,
                (floatValue8 + 16.0F + 6.0F),
                floatValue4 + 8.0F,
                color);
            INSTANCE2.getGlTextureView(
                drawContext,
                notification2.textString,
                (floatValue8 + 16.0F + 6.0F),
                floatValue4 + 20.0F,
                color2);
          }
          index++;
        }
      }
    }
  }

  private static int computeCount(int intValue, float floatValue) {
    int intValue2 = Math.max(0, Math.min(255, Math.round((intValue >>> 24 & 0xFF) * floatValue)));
    return intValue & 16777215 | intValue2 << 24;
  }

  private static int computeCount(int intValue, int intValue2) {
    int intValue3 =
        (int)
            ((intValue >> 16 & 0xFF)
                + ((intValue2 >> 16 & 0xFF) - (intValue >> 16 & 0xFF)) * 0.25F);
    int intValue4 =
        (int) ((intValue >> 8 & 0xFF) + ((intValue2 >> 8 & 0xFF) - (intValue >> 8 & 0xFF)) * 0.25F);
    int intValue5 = (int) ((intValue & 0xFF) + ((intValue2 & 0xFF) - (intValue & 0xFF)) * 0.25F);
    return 0xFF000000 | intValue3 << 16 | intValue4 << 8 | intValue5;
  }

  public static void ensureInitialized() {}

  private static final class Notification {
    private final String text;
    private final String textString;
    private final ItemStack item;
    private final int count;
    private final long timestamp;

    private Notification(
        String text2, String textString2, ItemStack icon, int intValue, long timestamp2) {
      this.text = text2;
      this.textString = textString2;
      this.item = icon;
      this.count = intValue | -16777216;
      this.timestamp = timestamp2;
    }

    private boolean matchesTimestamp(long longValue) {
      NotificationManager.ensureInitialized();
      return longValue - this.timestamp >= 3500L;
    }

    private float computeAmount(long longValue) {
      NotificationManager.ensureInitialized();
      long longValue2 = longValue - this.timestamp;
      if (longValue2 <= 0L) {
        return 0.0F;
      } else if (longValue2 < 220L) {
        float floatValue = (float) longValue2 / 220.0F;
        return this.computeAmount(floatValue);
      } else if (longValue2 > 3280L) {
        float floatValue2 = Math.max(0.0F, 1.0F - (float) (longValue2 - 3280L) / 220.0F);
        return this.computeAmount(floatValue2);
      } else {
        return 1.0F;
      }
    }

    private float computeAmount(float floatValue) {
      float floatValue2 = 1.0F - Math.max(0.0F, Math.min(1.0F, floatValue));
      return 1.0F - floatValue2 * floatValue2 * floatValue2;
    }
  }
}
