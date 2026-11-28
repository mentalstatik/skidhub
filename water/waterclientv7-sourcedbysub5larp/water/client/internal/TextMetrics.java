package water.client.internal;

final class TextMetrics {
  private TextMetrics() {}

  static float quantizeFontSize(float fontSize) {
    return Math.round(fontSize * 2.0F) / 2.0F;
  }

  static int glyphPaddingForScale(int supersampling) {
    return Math.max(4, supersampling + 2);
  }

  static float glyphAdvanceAdjustment(float fontSize) {
    FontRenderer.ensureInitialized();
    if (fontSize <= 8.0F) {
      return 0.32F;
    } else if (fontSize <= 10.0F) {
      return 0.22F;
    } else if (fontSize <= 12.0F) {
      return 0.14F;
    } else {
      return fontSize <= 14.0F ? 0.08F : 0.0F;
    }
  }

  static int supersamplingForFontSize(float fontSize) {
    FontRenderer.ensureInitialized();
    if (fontSize <= 10.0F) {
      return 6;
    } else if (fontSize <= 14.0F) {
      return 5;
    } else if (fontSize <= 28.0F) {
      return 4;
    } else {
      return fontSize <= 64.0F ? 3 : 2;
    }
  }
}
