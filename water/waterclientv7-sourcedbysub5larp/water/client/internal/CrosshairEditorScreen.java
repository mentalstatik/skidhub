package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import water.client.legacy.module.CrosshairModule;

public final class CrosshairEditorScreen extends ClientPopupScreen {
  private float quaternaryAmount;

  private float tertiaryAmount;

  private float secondaryAmount;

  private float primaryAmount;

  private float amount;

  private final CrosshairModule crosshairModule;
  private final Screen INSTANCE;
  private final boolean[] enabledArray;
  private final CrosshairEditor crosshairEditor = new CrosshairEditor();
  private final SmoothStepAnimation smoothStepAnimation = new SmoothStepAnimation();
  private final SmoothStepAnimation primarySmoothStepAnimation = new SmoothStepAnimation();
  private boolean enabled;
  private boolean primaryEnabled;
  private int count;

  private long updatedAtNanos;
  private static final String c = "Crosshair Editor";

  public CrosshairEditorScreen(CrosshairModule crosshairModule2, Screen INSTANCE2) {
    super(Text.literal(c));
    this.enabled = true;
    this.primaryEnabled = false;
    this.count = -1;
    this.updatedAtNanos = System.nanoTime();
    this.crosshairModule = crosshairModule2;
    this.INSTANCE = INSTANCE2;
    this.enabledArray = crosshairModule2.getText();
    SmoothStepAnimation smoothStepAnimation2 = this.smoothStepAnimation;
    boolean enabled2 = this.enabled;
    applyCrosshairEditorScreen(smoothStepAnimation2, enabled2);
    smoothStepAnimation2 = this.primarySmoothStepAnimation;
    boolean primaryEnabled2 = this.primaryEnabled;
    applyCrosshairEditorScreen(smoothStepAnimation2, primaryEnabled2);
  }

  @Override
  protected void onClosingOverlayDropped() {
    this.crosshairEditor.resetAmount();
  }

  @Override
  protected void renderScreen(
      DrawContext drawContext, int intValue, int intValue2, float floatValue) {}

  private static void applyCrosshairEditorScreen(
      SmoothStepAnimation smoothStepAnimation2, boolean flag) {
    if (smoothStepAnimation2 != null) {
      smoothStepAnimation2.applyAnimation(
          flag ? AnimationDirection.FORWARDS : AnimationDirection.BACKWARDS);
    }
  }
}
