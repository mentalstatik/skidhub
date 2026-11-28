package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public enum FontFamily {
  MONTSERRAT_REGULAR("montserrat-regular"),
  MONTSERRAT_MEDIUM("montserrat-medium"),
  MONTSERRAT_SEMIBOLD("montserrat-semibold"),
  MONTSERRAT_BOLD("montserrat-bold"),
  SF("sf-regular"),
  SF_MEDIUM("sf-medium"),
  WATERCLIENT("waterclient"),
  EVENT_ICONS("event-icons"),
  SMALL_PIXEL("small-pixel"),
  MAINMENU("mainmenu");

  private final String id;

  FontFamily(String id2) {
    this.id = id2;
  }

  public String id() {
    return this.id;
  }

  public float width(String elementCodec, float floatValue) {
    return Render2D.isBlank(this.id, elementCodec, floatValue);
  }

  public void wave(
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      float wavePhase) {
    Render2D.applyRender2D(
        this.id, text, floatValue, floatValue2, floatValue3, intValue, wavePhase);
  }

  public void fade(
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      float fadeLeftX,
      float fadeRightX,
      float fadeWidth,
      boolean flag,
      boolean flag2) {
    Render2D.applyRender2D(
        this.id,
        text,
        floatValue,
        floatValue2,
        floatValue3,
        intValue,
        fadeLeftX,
        fadeRightX,
        fadeWidth,
        flag,
        flag2);
  }

  public void fade(
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      float fadeLeftX,
      float fadeRightX,
      float fadeWidth,
      float floatValue4,
      float floatValue5) {
    Render2D.applyRender2DWithStringStringAmount(
        this.id,
        text,
        floatValue,
        floatValue2,
        floatValue3,
        intValue,
        fadeLeftX,
        fadeRightX,
        fadeWidth,
        floatValue4,
        floatValue5);
  }

  public void msdf(
      String text,
      float x,
      float y,
      float floatValue,
      int intValue,
      float rotationDegrees,
      float rotationOriginX,
      float rotationOriginY) {
    Render2D.applyRender2D(
        this.id,
        text,
        x,
        y,
        floatValue,
        intValue,
        rotationDegrees,
        rotationOriginX,
        rotationOriginY);
  }

  public void msdf(
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft) {
    Render2D.applyRender2D(
        this.id,
        text,
        floatValue,
        floatValue2,
        floatValue3,
        colorTopLeft,
        colorTopRight,
        colorBottomRight,
        colorBottomLeft);
  }

  public void msdf(String icon, float floatValue, float floatValue2, float floatValue3, int color) {
    Render2D.applyRender2D(this.id, icon, floatValue, floatValue2, floatValue3, color);
  }

  public void shimmer(
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7) {
    Render2D.applyRender2D(
        this.id,
        text,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7);
  }

  public void shimmer(
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7) {
    Render2D.applyRender2D(
        this.id,
        text,
        floatValue,
        floatValue2,
        floatValue3,
        intValue,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7);
  }

  public float[] msdfBounds(String icon, float floatValue) {
    return Render2D.glyphBounds(this.id, icon, floatValue);
  }

  public float msdfWidth(String text, float floatValue) {
    return Render2D.width(this.id, text, floatValue);
  }

  public void draw(
      DrawContext drawContext,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue) {
    Render2D.enqueue(drawContext, this.id, text, floatValue, floatValue2, floatValue3, intValue);
  }

  public void draw(
      String elementCodec, float floatValue, float floatValue2, float floatValue3, int intValue) {
    Render2D.enqueue(this.id, elementCodec, floatValue, floatValue2, floatValue3, intValue);
  }

  public void draw(
      String text,
      float x,
      float y,
      float floatValue,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft,
      float rotationDegrees,
      float rotationOriginX,
      float rotationOriginY) {
    Render2D.enqueue(
        this.id,
        text,
        x,
        y,
        floatValue,
        colorTopLeft,
        colorTopRight,
        colorBottomRight,
        colorBottomLeft,
        rotationDegrees,
        rotationOriginX,
        rotationOriginY);
  }

  public void draw(
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft) {
    Render2D.enqueue(
        this.id,
        text,
        floatValue,
        floatValue2,
        floatValue3,
        colorTopLeft,
        colorTopRight,
        colorBottomRight,
        colorBottomLeft);
  }

  public void draw(
      String text,
      float x,
      float y,
      float floatValue,
      int intValue,
      float rotationDegrees,
      float rotationOriginX,
      float rotationOriginY) {
    Render2D.enqueue(
        this.id,
        text,
        x,
        y,
        floatValue,
        intValue,
        rotationDegrees,
        rotationOriginX,
        rotationOriginY);
  }

  public void msdfFade(
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      float fadeLeftX,
      float fadeRightX,
      float fadeWidth,
      float floatValue4,
      float floatValue5) {
    Render2D.applyRender2D(
        this.id,
        text,
        floatValue,
        floatValue2,
        floatValue3,
        intValue,
        fadeLeftX,
        fadeRightX,
        fadeWidth,
        floatValue4,
        floatValue5);
    FeatureModule.ensureInitialized();
  }
}
