package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.Window;
import org.joml.Matrix3x2f;

public final class GuiTransforms {
  private GuiTransforms() {}

  public static Matrix3x2f getMatrices(DrawContext drawContext) {
    float xy = getWindowForGuiTransforms();
    Matrix3x2f right = new Matrix3x2f(drawContext.getMatrices());
    return xy == 1.0F ? right : new Matrix3x2f().scale(xy).mul(right);
  }

  public static int getWindow() {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance == null) {
      return 1;
    }
    Window window = instance.getWindow();
    return window == null ? 1 : Math.max(1, window.getScaleFactor());
  }

  public static float getWindowForGuiTransforms() {
    return 2.0F / getWindow();
  }

  public static void getWindow(Matrix3x2f right) {
    float xy = getWindowForGuiTransforms();
    if (xy != 1.0F) {
      right.set(new Matrix3x2f().scale(xy).mul(right));
    }
  }

  public static float getWindow(float floatValue) {
    return floatValue * getWindowForGuiTransforms();
  }

  public static int round(float floatValue) {
    return Math.round(getWindow(floatValue));
  }
}
