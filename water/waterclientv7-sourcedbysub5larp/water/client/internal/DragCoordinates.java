package water.client.internal;

import net.minecraft.client.MinecraftClient;

public final class DragCoordinates {
  private float amount;
  private float primaryAmount;

  public DragCoordinates(float amount2, float primaryAmount2) {
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
  }

  public float getAmount() {
    return this.amount;
  }

  public void updateAmount(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.amount = max(floatValue, floatValue3);
    this.primaryAmount = maxWithAmountAmount(floatValue2, floatValue4);
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }

  public static float max(float floatValue, float floatValue2) {
    float floatValue3 = Math.max(5.0F, getWindowAndFramebufferWidth() - floatValue2 - 5.0F);
    return Math.max(5.0F, Math.min(floatValue3, floatValue));
  }

  public static float maxWithAmountAmount(float floatValue, float floatValue2) {
    float floatValue3 = Math.max(5.0F, getWindowAndFramebufferHeight() - floatValue2 - 5.0F);
    return Math.max(5.0F, Math.min(floatValue3, floatValue));
  }

  public void updateAmount(float amount2, float primaryAmount2) {
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
  }

  public static float getWindow() {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance == null) {
      return 0.0F;
    }
    double scaledX = instance.mouse.getScaledX(instance.getWindow());
    return (float) (scaledX / GuiTransforms.getWindowForGuiTransforms());
  }

  public static float getWindowForMouse() {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance == null) {
      return 0.0F;
    }
    double scaledY = instance.mouse.getScaledY(instance.getWindow());
    return (float) (scaledY / GuiTransforms.getWindowForGuiTransforms());
  }

  public static float getWindowAndFramebufferWidth() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null && instance.getWindow() != null
        ? instance.getWindow().getFramebufferWidth() / 2.0F
        : 960.0F;
  }

  public static float getWindowAndFramebufferHeight() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null && instance.getWindow() != null
        ? instance.getWindow().getFramebufferHeight() / 2.0F
        : 540.0F;
  }

  public static void ensureInitialized() {}
}
