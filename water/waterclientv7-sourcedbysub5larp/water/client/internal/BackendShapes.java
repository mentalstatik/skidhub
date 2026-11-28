package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
final class BackendShapes {
  private final GlRenderBackend glRenderBackend;

  BackendShapes(GlRenderBackend glRenderBackend2) {
    this.glRenderBackend = glRenderBackend2;
  }

  void applyGlRenderBackend(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      float[] floatValues) {
    this.glRenderBackend.applyGlRenderBackend(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        intValue,
        floatValues);
  }

  void applyGlRenderBackend(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      float floatValue9,
      float[] floatValues) {
    this.glRenderBackend.applyGlRenderBackend(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        intValue,
        floatValue9,
        floatValues);
  }

  void applyGlRenderBackend(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float[] floatValues) {
    this.glRenderBackend.applyGlRenderBackend(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        intValue,
        intValue2,
        intValue3,
        intValue4,
        floatValues);
  }

  void applyGlRenderBackend(
      float floatValue, float floatValue2, float floatValue3, int intValue, float[] floatValues) {
    this.glRenderBackend.applyGlRenderBackend(
        floatValue, floatValue2, floatValue3, intValue, floatValues);
  }

  void bindBuffer() {
    this.glRenderBackend.bindBuffer();
  }
}
