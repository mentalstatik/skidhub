package water.client.internal;

import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.gui.ScreenRect;
import org.joml.Matrix3x2f;

public final class ScissorStack {
  private static final ScreenRect SCREEN_RECT = new ScreenRect(0, 0, 0, 0);
  private static final Deque<ScreenRect> SCREEN_RECTS = new ArrayDeque<>();

  private ScissorStack() {}

  public static ScreenRect peek() {
    return SCREEN_RECTS.peek();
  }

  public static void transformEachVertex(
      Matrix3x2f matrix,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    if (matrix == null) {
      applyScissorStack(floatValue, floatValue2, floatValue3, floatValue4);
    } else {
      ScreenRect other =
          new ScreenRect(
                  Math.round(floatValue),
                  Math.round(floatValue2),
                  Math.max(0, Math.round(floatValue3)),
                  Math.max(0, Math.round(floatValue4)))
              .transformEachVertex(matrix);
      applyScissorStack(other);
    }
  }

  private static void applyScissorStack(ScreenRect other) {
    ScreenRect screenRect = SCREEN_RECTS.peek();
    ScreenRect screenRect2 = screenRect == null ? other : screenRect.intersection(other);
    SCREEN_RECTS.push(screenRect2 == null ? SCREEN_RECT : screenRect2);
  }

  public static void applyScissorStack(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    int sameAxis = GuiTransforms.round(floatValue);
    int otherAxis = GuiTransforms.round(floatValue2);
    int intValue = GuiTransforms.round(floatValue + floatValue3);
    int intValue2 = GuiTransforms.round(floatValue2 + floatValue4);
    ScreenRect other =
        new ScreenRect(
            sameAxis,
            otherAxis,
            Math.max(0, intValue - sameAxis),
            Math.max(0, intValue2 - otherAxis));
    applyScissorStack(other);
  }

  public static void applyScissorStack() {
    if (!SCREEN_RECTS.isEmpty()) {
      SCREEN_RECTS.pop();
    }
  }
}
