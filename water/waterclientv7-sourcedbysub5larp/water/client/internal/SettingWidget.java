package water.client.internal;

import net.minecraft.client.gui.DrawContext;

public interface SettingWidget {
  String name();

  float height();

  default void renderOverlay(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {}

  void render(float floatValue, float floatValue2, float floatValue3, float floatValue4);

  default boolean isVisible() {
    return true;
  }

  boolean click(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, float floatValue5);

  default void releaseDrag() {}

  default boolean middleClick(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    return false;
  }

  default void closeOverlay() {}

  default boolean isOverlayOpen() {
    return false;
  }

  default boolean scrollOverlay(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      double doubleValue) {
    return false;
  }

  default boolean clickOverlay(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    return false;
  }

  default boolean hasOverlay() {
    return false;
  }

  default float preferredWidth() {
    return 120.0F;
  }
}
