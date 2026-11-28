package water.client.internal;

import org.joml.Matrix4f;

public final class GuiCaptureHooks {
  private static GuiCaptureHooks.CaptureListener captureListener;

  private GuiCaptureHooks() {}

  public static Matrix4f getCaptureWorldMatrix(int intValue, int intValue2) {
    SharedGuiCompositor.ensureInitialized();
    return captureListener == null ? null : captureListener.captureWorldMatrix(intValue, intValue2);
  }

  public static float getCaptureScale() {
    SharedGuiCompositor.ensureInitialized();
    return captureListener != null ? captureListener.captureScale() : 1.0F;
  }

  public static boolean matchesCaptureListener(GuiCaptureHooks.CaptureListener captureListener2) {
    SharedGuiCompositor.ensureInitialized();
    return captureListener == captureListener2;
  }

  public static void setCaptureListener(GuiCaptureHooks.CaptureListener captureListener2) {
    captureListener = captureListener2;
  }

  public static boolean canCaptureBetweenMarkers() {
    SharedGuiCompositor.ensureInitialized();
    return captureListener != null && captureListener.captureBetweenMarkers();
  }

  public static boolean canCaptureActive() {
    SharedGuiCompositor.ensureInitialized();
    return captureListener != null && captureListener.captureActive();
  }

  public static float getCaptureBlurRadius() {
    SharedGuiCompositor.ensureInitialized();
    return captureListener != null ? captureListener.captureBlurRadius() : 0.0F;
  }

  public static float getAmount() {
    SharedGuiCompositor.ensureInitialized();
    return captureListener != null ? captureListener.shatterProgress() : 0.0F;
  }

  public static boolean matchesState() {
    SharedGuiCompositor.ensureInitialized();
    if (captureListener != null) {
      captureListener.matchesStateForCaptureListener();
    }
    return true;
  }

  public interface CaptureListener {
    default Matrix4f captureWorldMatrix(int intValue, int intValue2) {
      return null;
    }

    default boolean captureBetweenMarkers() {
      return false;
    }

    float shatterProgress();

    float captureScale();

    boolean captureActive();

    float captureBlurRadius();

    default boolean matchesStateForCaptureListener() {
      return true;
    }
  }
}
