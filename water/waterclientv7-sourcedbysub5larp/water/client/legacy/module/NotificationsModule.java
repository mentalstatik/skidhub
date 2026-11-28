package water.client.legacy.module;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import water.client.internal.ConfigManager;
import water.client.internal.DragCoordinates;
import water.client.internal.GlStateSnapshot;
import water.client.internal.GuiRenderEvent;
import water.client.internal.HudDrawing;
import water.client.internal.InformationHud;
import water.client.internal.InformationHudModule;
import water.client.internal.LegacyModuleToggleEvent;
import water.client.internal.Render2D;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;
import water.client.module.FeatureModule;

public class NotificationsModule extends LegacyModule {
  private static NotificationsModule INSTANCE;
  private final List<NotificationsModule.ActiveNotification> activeNotifications =
      new ArrayList<>();
  private final ConcurrentLinkedQueue<NotificationsModule.TimedSegments> timedSegmentss =
      new ConcurrentLinkedQueue<>();
  private NotificationsModule.ActiveNotification FUTURE;
  private float amount;
  private final NotificationsModule.ActiveNotification[] activeNotificationArray =
      new NotificationsModule.ActiveNotification[32];
  private final float[] amountArray = new float[32];
  private final float[] primaryAmountArray = new float[32];
  private final float[] spans = new float[128];
  private static float floatValue = Float.NaN;

  public NotificationsModule() {
    super("Notifications", "Тосты-уведомления в правом нижнем углу.", LegacyCategory.DISPLAY);
    INSTANCE = this;
    FeatureModule.ensureInitialized();
  }

  @Override
  public boolean defaultEnabled() {
    return true;
  }

  public static void isPrimaryEnabled(String text2, long h) {
    if (!ConfigManager.isPrimaryEnabled()) {
      NotificationsModule notificationsModule =
          INSTANCE != null
              ? INSTANCE
              : LegacyModuleManager.getINSTANCE().isInstance(NotificationsModule.class);
      if (notificationsModule != null
          && notificationsModule.isEnabled()
          && text2 != null
          && !text2.isBlank()) {
        notificationsModule.timedSegmentss.add(
            new NotificationsModule.TimedSegments(
                new NotificationsModule.Segment[] {new NotificationsModule.Segment(text2, -1)},
                Math.max(500L, h)));
      }
    }
  }

  private static float computeAmount(float floatValue2) {
    float floatValue3 = computeAmountAndMin(floatValue2);
    return floatValue3 * floatValue3;
  }

  private static float computeAmount(NotificationsModule.Segment[] segmentArray2) {
    float floatValue2 = 0.0F;
    for (NotificationsModule.Segment segment : segmentArray2) {
      floatValue2 += Render2D.width("montserrat-bold", segment.text(), 7.0F);
    }
    return floatValue2;
  }

  private static float computeAmountAndMin(float floatValue2) {
    return floatValue2 < 0.0F ? 0.0F : Math.min(floatValue2, 1.0F);
  }

  private static float isNaN() {
    if (Float.isNaN(floatValue)) {
      float[] floatValues = Render2D.glyphBounds("montserrat-bold", "АНmT", 7.0F);
      floatValue = ((floatValues[1] + floatValues[3]) * 0.5F);
    }
    return floatValue;
  }

  private static int computeCount(int intValue) {
    int intValue2 = Math.round((intValue >> 16 & 0xFF) * 0.25F);
    int intValue3 = Math.round((intValue >> 8 & 0xFF) * 0.25F);
    int intValue4 = Math.round((intValue & 0xFF) * 0.25F);
    return (intValue >>> 24 & 0xFF) << 24 | intValue2 << 16 | intValue3 << 8 | intValue4;
  }

  private void getMatrices(
      DrawContext drawContext,
      NotificationsModule.ActiveNotification activeNotification,
      float floatValue2,
      float waterclient_chatAnimDisplacement,
      float rainGradient) {
    float floatValue3 = computeAmountAndMin(rainGradient);
    if (!(floatValue3 <= 0.004F)) {
      NotificationsModule.Segment[] segmentArray2 = activeNotification.segmentArray;
      float floatValue4 = computeAmount(segmentArray2);
      float width = floatValue4 + 14.0F;
      float floatValue5 = Math.min(6.0F, Math.min(width, 15.0F) * 0.5F);
      float y = Math.max(rainGradient, 1.0E-4F);
      drawContext.getMatrices().pushMatrix();
      drawContext.getMatrices().translate(0.0F, waterclient_chatAnimDisplacement);
      drawContext.getMatrices().scale(1.0F, y);
      drawContext.getMatrices().translate(0.0F, -waterclient_chatAnimDisplacement);
      HudDrawing.getFloat(
          (floatValue2 - width),
          (waterclient_chatAnimDisplacement - 15.0F),
          width,
          15.0F,
          floatValue5,
          floatValue3);
      float floatValue6 = (waterclient_chatAnimDisplacement - 15.0F) + 7.5F - isNaN();
      float floatValue7 = (floatValue2 - width) + 7.0F;
      for (NotificationsModule.Segment segment : activeNotification.segmentArray) {
        String text2 = segment.text();
        int count = GlStateSnapshot.computeCount(segment.color(), floatValue3);
        applyRender2D(text2, floatValue7, floatValue6, count);
        floatValue7 += Render2D.width("montserrat-bold", segment.text(), 7.0F);
      }
      drawContext.getMatrices().popMatrix();
    }
  }

  @Subscribe
  private void onHud(GuiRenderEvent guiRenderEvent) {
    long updatedAtMillis2 = System.currentTimeMillis();
    while (true) {
      NotificationsModule.TimedSegments timedSegments;
      if ((timedSegments = this.timedSegmentss.poll()) == null) {
        NotificationsModule notificationsModule = this;
        this.updateEnabled(updatedAtMillis2);
        if (this.activeNotifications.isEmpty()) {
          return;
        }
        float floatValue2 = Math.max(1.0F, DragCoordinates.getWindowAndFramebufferWidth());
        float floatValue3 = Math.max(1.0F, DragCoordinates.getWindowAndFramebufferHeight());
        boolean flag = this.instance.currentScreen instanceof ChatScreen;
        float floatValue4 = 6.0F;
        InformationHudModule instance =
            LegacyModuleManager.getINSTANCE().isInstance(InformationHudModule.class);
        boolean flag2 = instance != null && instance.isEnabled();
        if (flag2) {
          InformationHud.ensureInitialized();
          floatValue4 = Math.max(6.0F, 36.0F);
        }
        this.amount = (this.amount + ((flag && !flag2 ? 14.0F : 0.0F) - this.amount) * 0.25F);
        float floatValue5 = floatValue3 - floatValue4;
        float floatValue6 = floatValue5 - this.amount;
        DrawContext drawContext = guiRenderEvent.getDrawContext();
        int index = 0;
        int index2 = 0;
        float MAX_VALUE = Float.MAX_VALUE;
        float MAX_VALUE2 = Float.MAX_VALUE;
        float floatValue7 = -3.4028235E38F;
        float floatValue8 = -3.4028235E38F;
        float floatValue9 = 0.0F;
        var iterator = this.activeNotifications.iterator();
        while (iterator.hasNext()) {
          NotificationsModule.ActiveNotification activeNotification = iterator.next();
          long longValue = updatedAtMillis2 - activeNotification.timestamp;
          if (!activeNotification.enabled
              && !activeNotification.primaryEnabled
              && longValue >= activeNotification.primaryTimestamp) {
            activeNotification.enabled = true;
            activeNotification.updatedAtMillis = updatedAtMillis2;
          }
          float floatValue10 = (float) longValue / 250.0F;
          float floatValue11 = computeAmountAndMin(floatValue10);
          float floatValue12;
          if (activeNotification.enabled) {
            float floatValue13 =
                (float) (updatedAtMillis2 - activeNotification.updatedAtMillis) / 250.0F;
            floatValue12 = computeAmountAndMin(floatValue13);
          } else {
            floatValue12 = 0.0F;
          }
          float floatValue14 = floatValue12;
          if (floatValue14 >= 1.0F) {
            iterator.remove();
          } else {
            float floatValue15 = computeAmountWithAmount(floatValue11);
            float floatValue16 = floatValue15 * (1.0F - computeAmount(floatValue14));
            float floatValue17 = floatValue6;
            floatValue6 -= 19.0F * floatValue16;
            if (!(floatValue16 <= 0.004F) && index < 32) {
              this.activeNotificationArray[index] = activeNotification;
              this.amountArray[index] = floatValue17;
              this.primaryAmountArray[index] = floatValue16;
              index++;
              NotificationsModule.Segment[] segmentArray2 = activeNotification.segmentArray;
              float floatValue18 = computeAmount(segmentArray2) + 14.0F;
              float floatValue19 = (floatValue2 - 6.0F) - floatValue18;
              float floatValue20 = Math.max(floatValue16, 1.0E-4F);
              int index3 = index2 * 4;
              this.spans[index3] = floatValue19;
              this.spans[index3 + 1] = floatValue19 + floatValue18;
              this.spans[index3 + 2] = (floatValue17 - 15.0F * floatValue20);
              this.spans[index3 + 3] = floatValue17;
              index2++;
              MAX_VALUE = Math.min(MAX_VALUE, floatValue19);
              floatValue7 = Math.max(floatValue7, floatValue19 + floatValue18);
              MAX_VALUE2 = Math.min(MAX_VALUE2, (floatValue17 - 15.0F * floatValue20));
              floatValue8 = Math.max(floatValue8, floatValue17);
              floatValue9 = Math.max(floatValue9, floatValue16);
            }
          }
        }
        Render2D.getBatchedBlurRenderer(drawContext);
        if (index2 > 0) {
          for (int index4 = 0; index4 < index2; index4++) {
            int intValue;
            int index5 = intValue = index4 * 4;
            this.spans[index5] = this.spans[index5] - MAX_VALUE;
            int index6 = intValue + 1;
            this.spans[index6] = this.spans[index6] - MAX_VALUE;
            int index7 = intValue + 2;
            this.spans[index7] = this.spans[index7] - MAX_VALUE2;
            int index8 = intValue + 3;
            this.spans[index8] = this.spans[index8] - MAX_VALUE2;
          }
          float width = floatValue7 - MAX_VALUE;
          float height = floatValue8 - MAX_VALUE2;
          HudDrawing.getFloat(
              MAX_VALUE, MAX_VALUE2, width, height, floatValue9, this.spans, index2);
        }
        for (int index9 = 0; index9 < index; index9++) {
          NotificationsModule.ActiveNotification activeNotification2 =
              this.activeNotificationArray[index9];
          float waterclient_chatAnimDisplacement = this.amountArray[index9];
          float rainGradient = this.primaryAmountArray[index9];
          notificationsModule = this;
          this.getMatrices(
              drawContext,
              activeNotification2,
              (floatValue2 - 6.0F),
              waterclient_chatAnimDisplacement,
              rainGradient);
          this.activeNotificationArray[index9] = null;
        }
        Render2D.flush();
        return;
      }
      NotificationsModule.Segment[] segmentArray3 = timedSegments.segs();
      long longValue2 = timedSegments.duration();
      this.updateEnabled(segmentArray3, longValue2, updatedAtMillis2, false);
    }
  }

  @Override
  protected void onDisable() {
    this.activeNotifications.clear();
    this.timedSegmentss.clear();
    Object value = null;
    this.FUTURE = (NotificationsModule.ActiveNotification) value;
  }

  @Subscribe
  private void onModuleToggle(LegacyModuleToggleEvent legacyModuleToggleEvent) {
    if (!ConfigManager.isPrimaryEnabled()) {
      LegacyModule legacyModule = legacyModuleToggleEvent.getLegacyModule();
      if (legacyModule != this) {
        boolean enabled2 = legacyModuleToggleEvent.isEnabled();
        NotificationsModule.Segment[] segs2 =
            new NotificationsModule.Segment[] {
              new NotificationsModule.Segment(legacyModule.getString(), -1),
              new NotificationsModule.Segment(
                  enabled2 ? " enabled" : " disabled", enabled2 ? -11141291 : -43691)
            };
        this.timedSegmentss.add(new NotificationsModule.TimedSegments(segs2, 1500L));
      }
    }
  }

  private void updateEnabled(
      NotificationsModule.Segment[] segmentArray2,
      long longValue,
      long updatedAtMillis2,
      boolean primaryEnabled2) {
    int index = 0;
    for (NotificationsModule.ActiveNotification activeNotification : this.activeNotifications) {
      if (!activeNotification.enabled) {
        index++;
      }
    }
    for (int index2 = this.activeNotifications.size() - 1; index2 >= 0 && index >= 6; index2--) {
      NotificationsModule.ActiveNotification activeNotification2 =
          this.activeNotifications.get(index2);
      if (!activeNotification2.enabled) {
        activeNotification2.enabled = true;
        activeNotification2.updatedAtMillis = updatedAtMillis2;
        index--;
      }
    }
    NotificationsModule.ActiveNotification FUTURE2 =
        new NotificationsModule.ActiveNotification(segmentArray2, updatedAtMillis2, longValue);
    FUTURE2.primaryEnabled = primaryEnabled2;
    this.activeNotifications.add(0, FUTURE2);
    if (primaryEnabled2) {
      this.FUTURE = FUTURE2;
    }
  }

  private static void applyRender2D(String icon, float floatValue2, float floatValue3, int color2) {
    int color3 = computeCount(color2);
    Render2D.applyRender2D("montserrat-bold", icon, floatValue2, floatValue3 + 0.5F, 7.0F, color3);
    Render2D.applyRender2D("montserrat-bold", icon, floatValue2, floatValue3 - 0.5F, 7.0F, color3);
    Render2D.applyRender2D("montserrat-bold", icon, floatValue2 + 0.5F, floatValue3, 7.0F, color3);
    Render2D.applyRender2D("montserrat-bold", icon, floatValue2 - 0.5F, floatValue3, 7.0F, color3);
    Render2D.applyRender2D("montserrat-bold", icon, floatValue2, floatValue3, 7.0F, color2);
  }

  private void updateEnabled(long updatedAtMillis2) {
    boolean flag = this.instance.currentScreen instanceof ChatScreen;
    int index = 0;
    for (NotificationsModule.ActiveNotification activeNotification : this.activeNotifications) {
      if (!activeNotification.primaryEnabled && !activeNotification.enabled) {
        index++;
      }
    }
    boolean flag2;
    label35:
    {
      if (this.FUTURE != null) {
        if (this.activeNotifications.contains(this.FUTURE)) {
          if (!this.FUTURE.enabled) {
            flag2 = true;
            break label35;
          }
        }
      }
      flag2 = false;
    }
    boolean flag3 = flag2;
    if (flag && index == 0) {
      if (!flag3) {
        NotificationsModule.Segment[] segmentArray2 =
            new NotificationsModule.Segment[] {
              new NotificationsModule.Segment("Module", -1),
              new NotificationsModule.Segment(" enabled", -11141291)
            };
        this.updateEnabled(segmentArray2, 2500L, updatedAtMillis2, true);
      }
    } else if (flag3) {
      this.FUTURE.enabled = true;
      this.FUTURE.updatedAtMillis = updatedAtMillis2;
    }
  }

  private static float computeAmountWithAmount(float floatValue2) {
    float floatValue3 = 1.0F - computeAmountAndMin(floatValue2);
    return 1.0F - floatValue3 * floatValue3;
  }

  public static final class ActiveNotification {
    final NotificationsModule.Segment[] segmentArray;
    final long timestamp;
    final long primaryTimestamp;
    boolean enabled;
    boolean primaryEnabled;
    long updatedAtMillis;

    ActiveNotification(
        NotificationsModule.Segment[] segmentArray2, long timestamp2, long primaryTimestamp2) {
      this.segmentArray = segmentArray2;
      this.timestamp = timestamp2;
      this.primaryTimestamp = primaryTimestamp2;
    }
  }

  public record Segment(String text, int color) {
    public String text() {
      return this.text;
    }

    public int color() {
      return this.color;
    }
  }

  public record TimedSegments(NotificationsModule.Segment[] segs, long duration) {
    public NotificationsModule.Segment[] segs() {
      return this.segs;
    }

    public long duration() {
      return this.duration;
    }
  }
}
