package water.client.legacy.module;

import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.hit.EntityHitResult;
import water.client.internal.ActionSetting;
import water.client.internal.BooleanSetting;
import water.client.internal.CrosshairEditorScreen;
import water.client.internal.DragCoordinates;
import water.client.internal.GuiRenderEvent;
import water.client.internal.LegacyClickGuiScreen;
import water.client.internal.ModeValue;
import water.client.internal.NumberSetting;
import water.client.internal.OutlineColorRange;
import water.client.internal.RectangleCommand;
import water.client.internal.Render2D;
import water.client.internal.Subscribe;
import water.client.internal.TextSetting;
import water.client.internal.ThemeSettings;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public class CrosshairModule extends LegacyModule {
  private final ModeValue appearanceSetting =
      this.getRunnable(
          new ModeValue("Внешний вид", "Тип прицела.", "Крестик", "Крестик", "Кружок", "Свой"));
  private final NumberSetting attackOffsetSetting;
  private final NumberSetting indentSetting;
  private final NumberSetting lengthSetting;
  private final NumberSetting thicknessSetting;
  private final BooleanSetting drawDotSetting;
  private final BooleanSetting followMouseMovementSetting;
  private final ActionSetting openSetting;
  private final ModeValue colorSetting;
  private final NumberSetting scaleSetting;
  private final BooleanSetting outlineSetting;
  private final BooleanSetting customTargetReactSetting;
  private final TextSetting customPixelsSetting;
  private float amount;
  private float yaw;
  private float pitch;
  private boolean enabled;
  private long updatedAtNanos;
  private static final long o = 4000L;

  public CrosshairModule() {
    super("Crosshair", "Изменяет внешний вид прицела.", LegacyCategory.VISUALS);
    NumberSetting numberSetting =
        new NumberSetting("Отступ атаки", "Разброс лучей по кулдауну предмета.")
            .computeAmount(0, 20)
            .setValue(10.0F);
    this.attackOffsetSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  return this.appearanceSetting.is("Крестик");
                }));
    numberSetting =
        new NumberSetting("Отступ", "Отступ лучей от центра экрана.")
            .computeAmount(0, 5)
            .setValue(0.0F);
    this.indentSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  return this.appearanceSetting.is("Крестик");
                }));
    numberSetting =
        new NumberSetting("Длина", "Длина линий прицела.")
            .computeAmount(2.0F, 10.0F)
            .computeAmount(0.5F)
            .setValue(4.0F);
    this.lengthSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  return this.appearanceSetting.is("Крестик");
                }));
    numberSetting =
        new NumberSetting("Толщина", "Толщина линий прицела.")
            .computeAmount(1.0F, 4.0F)
            .computeAmount(0.5F)
            .setValue(1.0F);
    this.thicknessSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  return this.appearanceSetting.is("Крестик");
                }));
    BooleanSetting booleanSetting =
        new BooleanSetting("Рисовать точку", "Центральная точка под перекрестием.", false);
    this.drawDotSetting =
        this.getRunnable(
            booleanSetting.visibleWhen(
                () -> {
                  return this.appearanceSetting.is("Крестик");
                }));
    BooleanSetting booleanSetting2 =
        new BooleanSetting(
            "Изменять позицию при движении мыши", "Инерция прицела при повороте камеры.", true);
    this.followMouseMovementSetting =
        this.getRunnable(
            booleanSetting2.visibleWhen(
                () -> {
                  return this.appearanceSetting.is("Кружок");
                }));
    ActionSetting actionSetting =
        new ActionSetting("Редактор", "Нарисовать свой прицел по пикселям.")
            .computeActionSetting("Открыть");
    ActionSetting actionSetting2 = actionSetting.onClick(this::setScreen);
    this.openSetting =
        this.getRunnable(
            actionSetting2.computeActionSetting(
                () -> {
                  return this.appearanceSetting.is("Свой");
                }));
    ModeValue modeValue =
        new ModeValue("Цвет", "Цвет пиксельного прицела.", "Белый", "Белый", "Тема", "Радуга");
    this.colorSetting =
        this.getRunnable(
            modeValue.computeModeValue(
                () -> {
                  return this.appearanceSetting.is("Свой");
                }));
    numberSetting =
        new NumberSetting("Масштаб", "Размер одного пикселя прицела.")
            .computeAmount(0.5F, 3.0F)
            .computeAmount(0.5F)
            .setValue(1.0F);
    this.scaleSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  return this.appearanceSetting.is("Свой");
                }));
    BooleanSetting booleanSetting3 =
        new BooleanSetting("Обводка", "Тёмная обводка вокруг пикселей.", true);
    this.outlineSetting =
        this.getRunnable(
            booleanSetting3.visibleWhen(
                () -> {
                  return this.appearanceSetting.is("Свой");
                }));
    BooleanSetting booleanSetting4 =
        new BooleanSetting("Реакция на цель", "Прицел краснеет при наведении на сущность.", true);
    this.customTargetReactSetting =
        this.getRunnable(
            booleanSetting4.visibleWhen(
                () -> {
                  return this.appearanceSetting.is("Свой");
                }));
    this.customPixelsSetting =
        this.getRunnable(
            new TextSetting("Пиксели", "Данные пиксельного прицела.")
                .setText(getAppend())
                .computeTextSetting(() -> false));
    this.amount = 1.0F;
    this.updatedAtNanos = System.nanoTime();
  }

  private static float max(float floatValue, float rainGradient, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  @Override
  protected void onEnable() {
    this.enabled = false;
  }

  private void setScreen() {
    CrosshairEditorScreen screen = new CrosshairEditorScreen(this, LegacyClickGuiScreen.INSTANCE);
    if (this.instance.currentScreen == LegacyClickGuiScreen.INSTANCE) {
      LegacyClickGuiScreen.setScreen(screen);
    } else {
      this.instance.setScreen(screen);
    }
  }

  private void getRectangleRenderer(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      int intValue) {
    float floatValue8 = floatValue - floatValue7 - floatValue5 / 2.0F;
    float floatValue9 = floatValue2 - floatValue3 - floatValue6 - floatValue5 / 2.0F;
    float floatValue10 = floatValue4 + floatValue5;
    float floatValue11 = floatValue3 + floatValue5;
    getRectangleRenderer(floatValue8, floatValue9, floatValue10, floatValue11, intValue);
    floatValue8 = floatValue - floatValue7 - floatValue5 / 2.0F;
    floatValue9 = floatValue2 + floatValue6 - floatValue5 / 2.0F;
    floatValue10 = floatValue4 + floatValue5;
    floatValue11 = floatValue3 + floatValue5;
    getRectangleRenderer(floatValue8, floatValue9, floatValue10, floatValue11, intValue);
    floatValue8 = floatValue - floatValue3 - floatValue6 - floatValue5 / 2.0F;
    floatValue9 = floatValue2 - floatValue7 - floatValue5 / 2.0F;
    floatValue10 = floatValue3 + floatValue5;
    floatValue11 = floatValue4 + floatValue5;
    getRectangleRenderer(floatValue8, floatValue9, floatValue10, floatValue11, intValue);
    floatValue8 = floatValue + floatValue6 - floatValue5 / 2.0F;
    floatValue9 = floatValue2 - floatValue7 - floatValue5 / 2.0F;
    floatValue10 = floatValue3 + floatValue5;
    floatValue11 = floatValue4 + floatValue5;
    getRectangleRenderer(floatValue8, floatValue9, floatValue10, floatValue11, intValue);
  }

  private static void getRectangleRenderer(
      float x, float y, float width, float height, int intValue) {
    if (!(width <= 0.0F) && !(height <= 0.0F)) {
      Render2D.getRectangleRenderer(
          new RectangleCommand(x, y, width, height, 0.0F, intValue).withSmoothness(0.0F));
    }
  }

  private static float computeAmount(float floatValue) {
    float floatValue2 = floatValue * 2.0F;
    return floatValue2 <= 1.0F ? floatValue2 : 2.0F - floatValue2;
  }

  public boolean[] getText() {
    String text = this.customPixelsSetting.getText();
    boolean[] flags = new boolean[225];
    if (text == null || text.length() != flags.length) {
      text = getAppend();
    }
    for (int index = 0; index < flags.length; index++) {
      flags[index] = text.charAt(index) == '1';
    }
    return flags;
  }

  public static String getAppend() {
    StringBuilder builder = new StringBuilder(225);
    for (int index = 0; index < 225; index++) {
      int intValue = index / 15;
      int intValue2 = index % 15;
      builder.append(
          (char)
              (!(intValue2 == 7
                          && (intValue >= 2 && intValue <= 5 || intValue >= 9 && intValue <= 12))
                      && !(intValue == 7
                          && (intValue2 >= 2 && intValue2 <= 5
                              || intValue2 >= 9 && intValue2 <= 12))
                      && !(intValue == 7 && intValue2 == 7)
                  ? 48
                  : 49));
    }
    return builder.toString();
  }

  private static int computeCount(float floatValue) {
    int intValue = Math.min(255, Math.round(255.0F / Math.max(1.0E-4F, floatValue)));
    return -65536 | intValue << 8 | intValue;
  }

  public void getRectangleRenderer(
      boolean[] flags, float floatValue, float floatValue2, float width, float floatValue3) {
    float floatValue4 = Math.round(floatValue - (15.0F * width * 0.5F));
    float floatValue5 = Math.round(floatValue2 - (15.0F * width * 0.5F));
    if (this.outlineSetting.getValue()) {
      float floatValue6 = Math.min(0.5F, width * 0.5F);
      for (int index = 0; index < flags.length; index++) {
        if (flags[index]) {
          int intValue = index / 15;
          int intValue2 = index % 15;
          getRectangleRenderer(
              (floatValue4 + intValue2 * width - floatValue6),
              (floatValue5 + intValue * width - floatValue6),
              (width + floatValue6 * 2.0F),
              (width + floatValue6 * 2.0F),
              -939524096);
        }
      }
    }
    for (int index2 = 0; index2 < flags.length; index2++) {
      if (flags[index2]) {
        int intValue3 = index2 / 15;
        int intValue4 = index2 % 15;
        int intValue5 = this.is(intValue4, floatValue3);
        getRectangleRenderer(
            (floatValue4 + intValue4 * width),
            (floatValue5 + intValue3 * width),
            width,
            width,
            intValue5);
      }
    }
  }

  private void getText(float floatValue, float floatValue2, float floatValue3) {
    float floatValue4 =
        this.customTargetReactSetting.getValue()
                && this.instance.crosshairTarget instanceof EntityHitResult
            ? 5.0F
            : 1.0F;
    this.amount = (this.amount + (floatValue4 - this.amount) * Math.min(1.0F, floatValue3 * 10.0F));
    boolean[] text = this.getText();
    float value = this.scaleSetting.getValue();
    this.getRectangleRenderer(text, (floatValue * 0.5F), (floatValue2 * 0.5F), value, this.amount);
  }

  private void getInt(float floatValue, float floatValue2, float baseTime, float floatValue3) {
    float floatValue4 = this.instance.crosshairTarget instanceof EntityHitResult ? 5.0F : 1.0F;
    float floatValue5 = Math.min(1.0F, floatValue3 * 10.0F);
    this.amount = (this.amount + (floatValue4 - this.amount) * floatValue5);
    float amount3 = this.amount;
    int intValue = computeCount(amount3);
    float floatValue6 = floatValue / 2.0F;
    float floatValue7 = floatValue2 / 2.0F;
    float value = this.attackOffsetSetting.getInt();
    float floatValue8 =
        value
            - this.attackOffsetSetting.getInt()
                * this.instance.player.getAttackCooldownProgress(baseTime);
    float value2 = this.lengthSetting.getValue();
    float value3 = this.thicknessSetting.getValue();
    float floatValue9 = value3 / 2.0F;
    float floatValue10 = this.indentSetting.getInt() + floatValue8;
    if (this.drawDotSetting.getValue()) {
      getRectangleRenderer((floatValue6 - 1.0F), (floatValue7 - 1.0F), 2.0F, 2.0F, -16777216);
      getRectangleRenderer((floatValue6 - 0.5F), (floatValue7 - 0.5F), 1.0F, 1.0F, intValue);
    }
    this.getRectangleRenderer(
        floatValue6, floatValue7, value2, value3, 1.0F, floatValue10, floatValue9, -16777216);
    this.getRectangleRenderer(
        floatValue6, floatValue7, value2, value3, 0.0F, floatValue10, floatValue9, intValue);
  }

  private void isFinite(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float tickProgress,
      float floatValue5) {
    if (this.followMouseMovementSetting.getValue()) {
      float yaw2 = this.instance.player.getYaw();
      float pitch2 = this.instance.player.getPitch();
      if (!this.enabled) {
        this.yaw = yaw2;
        this.pitch = pitch2;
        this.enabled = true;
      }
      float floatValue6 = (yaw2 - this.yaw) * 0.5F;
      float floatValue7 = (pitch2 - this.pitch) * 0.5F;
      if (Float.isFinite(floatValue6)) {
        floatValue += floatValue6;
      }
      if (Float.isFinite(floatValue7)) {
        floatValue2 += floatValue7;
      }
      floatValue = max(floatValue, 50.0F, (floatValue3 - 50.0F));
      floatValue2 = max(floatValue2, 50.0F, (floatValue4 - 50.0F));
      float floatValue10 = 1.0F - (float) Math.exp(-floatValue5 * 3.6F);
      this.yaw = (this.yaw + (yaw2 - this.yaw) * floatValue10);
      this.pitch = (this.pitch + (pitch2 - this.pitch) * floatValue10);
    } else {
      this.enabled = false;
    }
    if (!Float.isFinite(floatValue)) {
      floatValue = floatValue3 * 0.5F;
    }
    if (!Float.isFinite(floatValue2)) {
      floatValue2 = floatValue4 * 0.5F;
    }
    float floatValue11;
    floatValue11 =
        (floatValue11 = this.instance.player.getHandSwingProgress(tickProgress)) > 0.5F
            ? 1.0F - floatValue11
            : floatValue11;
    if (!Float.isFinite(floatValue11)) {
      floatValue11 = 0.0F;
    }
    Render2D.applyRender2D(
        floatValue - 5.0F, floatValue2 - 5.0F, 10.0F, 10.0F, 5.0F, 1.6F, -938997752);
    float floatValue12 = 360.0F * Math.max(0.0F, 1.0F - floatValue11 * 2.0F);
    computeCount(floatValue, floatValue2, floatValue12);
  }

  public void setCustomPixels(boolean[] flags) {
    StringBuilder builder = new StringBuilder(225);
    for (int index = 0; index < 225; index++) {
      builder.append((char) (index < flags.length && flags[index] ? 49 : 48));
    }
    this.customPixelsSetting.setText(builder.toString());
  }

  @Subscribe
  private void onHudRender(GuiRenderEvent guiRenderEvent) {
    if (this.isEnabled() && this.instance.player != null && this.instance.world != null) {
      if (this.instance.options.getPerspective().isFirstPerson()) {
        DrawContext drawContext = guiRenderEvent.getDrawContext();
        float tickProgress = guiRenderEvent.getTickProgress();
        long updatedAtNanos2 = System.nanoTime();
        float floatValue = Math.min(0.1F, (float) (updatedAtNanos2 - this.updatedAtNanos) / 1.0E9F);
        this.updatedAtNanos = updatedAtNanos2;
        float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
        float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
        Render2D.getBatchedBlurRenderer(drawContext);
        if (this.appearanceSetting.is("Крестик")) {
          this.getInt(
              windowAndFramebufferWidth, windowAndFramebufferHeight, tickProgress, floatValue);
        } else {
          if (this.appearanceSetting.is("Свой")) {
            this.getText(windowAndFramebufferWidth, windowAndFramebufferHeight, floatValue);
          } else {
            this.isFinite(
                (windowAndFramebufferWidth * 0.5F),
                (windowAndFramebufferHeight * 0.5F),
                windowAndFramebufferWidth,
                windowAndFramebufferHeight,
                tickProgress,
                floatValue);
          }
        }
        Render2D.flush();
      }
    }
  }

  private int is(int intValue, float floatValue) {
    int intValue2;
    if (this.colorSetting.is("Тема")) {
      float floatValue2 = intValue / 14.0F;
      intValue2 = ThemeSettings.computeCount(computeAmount(floatValue2), 255.0F);
    } else {
      if (this.colorSetting.is("Радуга")) {
        float floatValue3 = (float) (System.currentTimeMillis() % o) / 4000.0F + intValue * 0.03F;
        intValue2 = Color.HSBtoRGB(floatValue3 - (float) Math.floor(floatValue3), 0.65F, 1.0F);
      } else {
        intValue2 = -1;
      }
    }
    float floatValue4 = (floatValue - 1.0F) / 4.0F;
    float floatValue5 = max(floatValue4, 0.0F, 1.0F);
    int intValue3;
    if (floatValue5 <= 0.001F) {
      intValue3 = intValue2;
    } else {
      intValue3 = intValue2 | 0xFF000000;
      intValue3 = ThemeSettings.computeCountWithCountAmount(intValue3, floatValue5);
    }
    return intValue3;
  }

  private static void computeCount(float floatValue, float floatValue2, float floatValue3) {
    if (!(floatValue3 < 1.0F)) {
      float floatValue4 = Math.min(14.0F, floatValue3 * 0.5F);
      boolean flag = floatValue3 >= 359.999F;
      ArrayList ranges = new ArrayList(16);
      for (int index = 0; index < 16; index++) {
        float startDegrees = (flag ? 11.25F : 0.0F) + floatValue3 * index / 16.0F;
        float endDegrees = (flag ? 11.25F : 0.0F) + floatValue3 * (index + 1) / 16.0F;
        float floatValue5 = index / 16.0F;
        int count = ThemeSettings.computeCount(computeAmount(floatValue5), 255.0F);
        float floatValue6 = (index + 1) / 16.0F;
        int count2 = ThemeSettings.computeCount(computeAmount(floatValue6), 255.0F);
        float blendStartDegrees = !flag && index == 0 ? floatValue4 : 0.0F;
        float blendEndDegrees = !flag && index == 15 ? floatValue4 : 0.0F;
        ranges.add(
            OutlineColorRange.computeOutlineColorRange(
                startDegrees, endDegrees, count, count2, blendStartDegrees, blendEndDegrees));
      }
      int defaultColor =
          flag
              ? ThemeSettings.computeCountForThemeSettings(255.0F)
              : ThemeSettings.computeCountForThemeSettings(1.0F);
      Render2D.applyRender2D(
          floatValue - 5.0F, floatValue2 - 5.0F, 10.0F, 10.0F, 5.0F, 1.6F, defaultColor, ranges);
    }
  }
}
