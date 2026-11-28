package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2f;

public final class GuiRenderTransform {
  private static float scissorX;
  private static float scissorY;
  private static float scissorWidth;
  private static float scissorHeight;
  private static float scissorRadiusTopLeft;
  private static float scissorRadiusTopRight;
  private static float scissorRadiusBottomRight;
  private static float scissorRadiusBottomLeft;
  private static float scissorCos = 1.0F;
  private static float scissorSin;
  private static boolean active;
  private static float localX;
  private static float localY;
  private static float localWidth;
  private static float localHeight;
  private static Matrix3x2f capturedTransform;

  private GuiRenderTransform() {}

  public static float getScissorSin() {
    return scissorSin;
  }

  public static float getScissorCos() {
    return scissorCos;
  }

  public static float getScissorX() {
    return scissorX;
  }

  public static boolean isActive() {
    return active;
  }

  public static float getScissorY() {
    return scissorY;
  }

  public static void captureUntransformed(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    float windowForGuiTransforms = GuiTransforms.getWindowForGuiTransforms();
    GuiSamplers.ensureInitialized();
    scissorX = (floatValue * windowForGuiTransforms);
    scissorY = (floatValue2 * windowForGuiTransforms);
    scissorWidth = (floatValue3 * windowForGuiTransforms);
    scissorHeight = (floatValue4 * windowForGuiTransforms);
    scissorRadiusTopLeft = (0.0F * windowForGuiTransforms);
    scissorRadiusTopRight = (floatValue5 * windowForGuiTransforms);
    scissorRadiusBottomRight = (12.0F * windowForGuiTransforms);
    scissorRadiusBottomLeft = (0.0F * windowForGuiTransforms);
    scissorCos = 1.0F;
    scissorSin = 0.0F;
    Object value = null;
    capturedTransform = (Matrix3x2f) value;
    active = true;
  }

  public static void capture(
      DrawContext drawContext,
      float localX2,
      float localY2,
      float localWidth2,
      float localHeight2,
      float floatValue) {
    GuiSamplers.ensureInitialized();
    if (drawContext == null) {
      captureUntransformed(localX2, localY2, localWidth2, localHeight2, floatValue);
    } else {
      Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext);
      float floatValue2 =
          (float) Math.sqrt(matrices.m00() * matrices.m00() + matrices.m01() * matrices.m01());
      float floatValue3 =
          (float) Math.sqrt(matrices.m10() * matrices.m10() + matrices.m11() * matrices.m11());
      float floatValue4 =
          matrices.m00() * (localX2 + localWidth2 * 0.5F)
              + matrices.m10() * (localY2 + localHeight2 * 0.5F)
              + matrices.m20();
      float floatValue5 =
          matrices.m01() * (localX2 + localWidth2 * 0.5F)
              + matrices.m11() * (localY2 + localHeight2 * 0.5F)
              + matrices.m21();
      scissorWidth = (localWidth2 * floatValue2);
      scissorHeight = (localHeight2 * floatValue3);
      scissorX = (floatValue4 - scissorWidth * 0.5F);
      scissorY = (floatValue5 - scissorHeight * 0.5F);
      if (floatValue2 > 1.0E-5F) {
        scissorCos = (matrices.m00() / floatValue2);
        scissorSin = (matrices.m01() / floatValue2);
      } else {
        scissorCos = 1.0F;
        scissorSin = 0.0F;
      }
      localX = localX2;
      localY = localY2;
      localWidth = localWidth2;
      localHeight = localHeight2;
      capturedTransform = new Matrix3x2f(matrices);
      float floatValue6 = Math.min(floatValue2, floatValue3);
      scissorRadiusTopLeft = (0.0F * floatValue6);
      scissorRadiusTopRight = (floatValue * floatValue6);
      scissorRadiusBottomRight = (12.0F * floatValue6);
      scissorRadiusBottomLeft = (0.0F * floatValue6);
      active = true;
    }
  }

  public static void reset() {
    active = false;
    Object value = null;
    capturedTransform = (Matrix3x2f) value;
  }

  public static float getScissorWidth() {
    return scissorWidth;
  }

  public static float getScissorHeight() {
    return scissorHeight;
  }

  public static float getScissorRadiusBottomLeft() {
    return scissorRadiusBottomLeft;
  }

  public static float getScissorRadiusTopLeft() {
    return scissorRadiusTopLeft;
  }

  public static float getScissorRadiusBottomRight() {
    return scissorRadiusBottomRight;
  }

  public static float getScissorRadiusTopRight() {
    return scissorRadiusTopRight;
  }

  public static float[] getLocalBounds(Matrix3x2f obj) {
    GuiSamplers.ensureInitialized();
    if (!active || capturedTransform == null || obj == null || !capturedTransform.equals(obj)) {
      return null;
    } else {
      return !(localWidth <= 0.0F) && !(localHeight <= 0.0F)
          ? new float[] {localX, localY, localX + localWidth, localY + localHeight}
          : null;
    }
  }
}
