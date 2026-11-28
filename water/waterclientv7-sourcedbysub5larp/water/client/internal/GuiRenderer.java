package water.client.internal;

import java.util.ArrayDeque;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public class GuiRenderer {
  private final DrawContext drawContext;
  private float smoothness = 1.0F;
  private final ArrayDeque<Float> floatValues = new ArrayDeque<>();
  private final ArrayDeque<Boolean> booleanValues = new ArrayDeque<>();
  private int count;
  private String string = "inter-medium";
  private float amount = 1.0F;
  private boolean enabled;
  private float primaryAmount = 0.8F;
  private boolean primaryEnabled;

  public void image(
      String elementCodec, float x, float y, float floatValue, float floatValue2, int intValue) {
    this.getMatrices(
        () ->
            Render2D.enqueue(
                elementCodec, x, y, floatValue, floatValue2, 0.0F, this.clamp(intValue)));
  }

  private void getMatrices(Runnable runnable) {
    this.drawContext.getMatrices().pushMatrix();
    try {
      float x = 1.0F / GuiTransforms.getWindowForGuiTransforms();
      this.drawContext.getMatrices().scaleLocal(x, x);
      runnable.run();
    } finally {
      this.drawContext.getMatrices().popMatrix();
    }
  }

  private int clamp(int intValue) {
    return GuiColorMath.clamp(intValue, this.smoothness);
  }

  public static GuiRenderer getGuiRenderer() {
    return new GuiRenderer(null);
  }

  public GuiRenderer(DrawContext drawContext2) {
    this.drawContext = drawContext2;
  }

  public boolean matchesState() {
    return true;
  }

  public void getMatrices() {
    this.drawContext.getMatrices().pushMatrix();
    this.floatValues.push(this.smoothness);
    this.booleanValues.push(false);
  }

  public void getMatricesForBooleanValues() {
    if (this.booleanValues.pop()) {
      Render2D.disableScissor(this.drawContext);
    }
    this.smoothness = this.floatValues.pop();
    this.drawContext.getMatrices().popMatrix();
  }

  public void updateSmoothness(float floatValue) {
    this.smoothness *= floatValue;
  }

  public void getMatrices(float x, float waterclient_chatAnimDisplacement) {
    this.drawContext.getMatrices().translate(x, waterclient_chatAnimDisplacement);
  }

  public void getMatrices(float nativeScale) {
    this.drawContext.getMatrices().scale(nativeScale, nativeScale);
  }

  public void getMatricesForDrawContext(float ang) {
    this.drawContext.getMatrices().rotate(ang);
  }

  public void scissor(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.getMatrices(
        () ->
            Render2D.getMatrices(
                this.drawContext, floatValue, floatValue2, floatValue3, floatValue4));
    if (!this.booleanValues.isEmpty()) {
      this.booleanValues.pop();
      this.booleanValues.push(true);
    }
  }

  public void updateCount(String text2) {
    this.count++;
  }

  public void resetCount() {
    this.count--;
  }

  public void applyGuiRenderer(
      float x, float y, float floatValue, float floatValue2, float floatValue3, int intValue) {
    this.rectVaryingGradient(
        x,
        y,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue3,
        floatValue3,
        floatValue3,
        intValue,
        intValue);
  }

  public void rectVaryingGradient(
      float x,
      float y,
      float width,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      int intValue,
      int intValue2) {
    if (!(width <= 0.0F) && !(height <= 0.0F)) {
      this.getMatrices(
          () ->
              Render2D.getRectangleRenderer(
                  new RectangleCommand(
                      x,
                      y,
                      width,
                      height,
                      radiusTopLeft,
                      radiusTopRight,
                      radiusBottomRight,
                      radiusBottomLeft,
                      this.clamp(intValue),
                      this.clamp(intValue),
                      this.clamp(intValue2),
                      this.clamp(intValue2),
                      1.0F)));
    }
  }

  public void rectCorners(
      float x,
      float y,
      float width,
      float height,
      float radiusTopLeft,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    this.getMatrices(
        () ->
            Render2D.getRectangleRenderer(
                new RectangleCommand(
                    x,
                    y,
                    width,
                    height,
                    radiusTopLeft,
                    radiusTopLeft,
                    radiusTopLeft,
                    radiusTopLeft,
                    this.clamp(intValue),
                    this.clamp(intValue2),
                    this.clamp(intValue3),
                    this.clamp(intValue4),
                    1.0F)));
  }

  public void rectGradient(
      float x,
      float y,
      float width,
      float height,
      float radiusTopLeft,
      int intValue,
      int intValue2,
      boolean flag) {
    if (flag) {
      this.rectVaryingGradient(
          x,
          y,
          width,
          height,
          radiusTopLeft,
          radiusTopLeft,
          radiusTopLeft,
          radiusTopLeft,
          intValue,
          intValue2);
    } else {
      this.getMatrices(
          () ->
              Render2D.getRectangleRenderer(
                  new RectangleCommand(
                      x,
                      y,
                      width,
                      height,
                      radiusTopLeft,
                      radiusTopLeft,
                      radiusTopLeft,
                      radiusTopLeft,
                      this.clamp(intValue),
                      this.clamp(intValue2),
                      this.clamp(intValue2),
                      this.clamp(intValue),
                      1.0F)));
    }
  }

  public void rectOutline(
      float x,
      float y,
      float width,
      float height,
      float floatValue,
      float thickness,
      int intValue) {
    this.getMatrices(
        () ->
            Render2D.applyRender2D(
                x, y, width, height, floatValue, thickness, this.clamp(intValue)));
  }

  public void applyGuiRenderer(
      float floatValue, float floatValue2, float floatValue3, int intValue) {
    this.applyGuiRenderer(
        floatValue - floatValue3,
        floatValue2 - floatValue3,
        floatValue3 * 2.0F,
        floatValue3 * 2.0F,
        floatValue3,
        intValue);
  }

  public void applyGuiRenderer(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    this.rectOutline(
        floatValue - floatValue3,
        floatValue2 - floatValue3,
        2.0F * floatValue3,
        2.0F * floatValue3,
        floatValue3,
        floatValue4,
        intValue);
  }

  public void applyGuiRenderer(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    for (int index = 8; index >= 1; index--) {
      float floatValue7 = floatValue6 * index / 8.0F;
      this.applyGuiRenderer(
          floatValue - floatValue7,
          floatValue2 - floatValue7,
          floatValue3 + floatValue7 * 2.0F,
          floatValue4 + floatValue7 * 2.0F,
          floatValue5 + floatValue7,
          GuiColorMath.clamp(intValue, 0.03F));
    }
  }

  public void applyGuiRenderer(float floatValue, float floatValue2, int intValue) {
    this.applyGuiRenderer(
        floatValue - 5.0F, floatValue2 - 5.0F, 10.0F, 10.0F, 5.0F, 5.0F, intValue);
  }

  public void line(
      float x,
      float waterclient_chatAnimDisplacement,
      float floatValue,
      float floatValue2,
      float height,
      int intValue) {
    float floatValue3 =
        (float) Math.hypot((floatValue - x), (floatValue2 - waterclient_chatAnimDisplacement));
    if (!(height <= 0.0F)) {
      this.drawContext.getMatrices().pushMatrix();
      try {
        this.drawContext.getMatrices().translate(x, waterclient_chatAnimDisplacement);
        this.drawContext
            .getMatrices()
            .rotate(
                (float)
                    Math.atan2((floatValue2 - waterclient_chatAnimDisplacement), (floatValue - x)));
        this.getMatrices(
            () ->
                Render2D.getRectangleRenderer(
                    new RectangleCommand(
                            -height / 2.0F,
                            -height / 2.0F,
                            floatValue3 + height,
                            height,
                            height / 2.0F,
                            this.clamp(intValue))
                        .withSmoothness(-0.35F)));
      } finally {
        this.drawContext.getMatrices().popMatrix();
      }
    }
  }

  public void applyGuiRendererWithAmountAmountAmount(
      float floatValue, float waterclient_chatAnimDisplacement, float floatValue2, int intValue) {
    this.line(
        floatValue,
        waterclient_chatAnimDisplacement,
        floatValue + floatValue2,
        waterclient_chatAnimDisplacement + floatValue2,
        1.8F,
        intValue);
    this.line(
        floatValue + floatValue2,
        waterclient_chatAnimDisplacement,
        floatValue,
        waterclient_chatAnimDisplacement + floatValue2,
        1.8F,
        intValue);
  }

  public void applyGuiRenderer(
      float floatValue,
      float waterclient_chatAnimDisplacement,
      float floatValue2,
      float floatValue3,
      int intValue,
      boolean flag) {
    this.line(
        floatValue - floatValue2 / 2.0F,
        waterclient_chatAnimDisplacement - floatValue2,
        floatValue + floatValue2 / 2.0F,
        waterclient_chatAnimDisplacement,
        floatValue3,
        intValue);
    this.line(
        floatValue + floatValue2 / 2.0F,
        waterclient_chatAnimDisplacement,
        floatValue - floatValue2 / 2.0F,
        waterclient_chatAnimDisplacement + floatValue2,
        floatValue3,
        intValue);
    FeatureModule.ensureInitialized();
  }

  private String text(String text2) {
    if (this.count == 0) {
      return EnglishGuiLabels.text(text2);
    }
    String text3;
    switch (text2) {
      case "a":
        text3 = "+";
        break;
      case "p":
        text3 = "O";
        break;
      case "d":
        text3 = "D";
        break;
      case "r":
        text3 = "*";
        break;
      case "j":
        text3 = "W";
        break;
      default:
        text3 = "=";
    }
    return text3;
  }

  public void clamp() {
    this.primaryAmount = Math.clamp(1.0F, 0.5F, 1.5F);
  }

  public void setPrimaryEnabled(boolean primaryEnabled2) {
    this.primaryEnabled = primaryEnabled2;
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  private boolean matchesStateForGuiRenderer() {
    return this.enabled && this.count == 0;
  }

  private float computeAmount(float floatValue) {
    return floatValue * this.primaryAmount / 9.0F;
  }

  private float isBlank(String text2, float floatValue) {
    return this.matchesStateForGuiRenderer()
        ? MinecraftClient.getInstance().textRenderer.getWidth(text2)
            * this.computeAmount(floatValue)
        : Render2D.isBlank(this.getString(), text2, floatValue);
  }

  private void getMatrices(
      String text2, float x, float floatValue, float floatValue2, int intValue) {
    if (this.drawContext != null && this.clamp(intValue) >>> 24 != 0) {
      TextRenderer textRenderer = MinecraftClient.getInstance().textRenderer;
      float amount2 = this.computeAmount(floatValue2);
      this.drawContext.getMatrices().pushMatrix();
      try {
        this.drawContext.getMatrices().translate(x, floatValue - 9.0F * amount2 / 2.0F);
        this.drawContext.getMatrices().scale(amount2, amount2);
        this.drawContext.drawText(textRenderer, text2, 0, 0, this.clamp(intValue), false);
      } finally {
        this.drawContext.getMatrices().popMatrix();
      }
    }
  }

  public void clampForGuiRenderer() {
    this.amount = Math.clamp(0.88F, 0.75F, 1.25F);
  }

  public String setString(String string2) {
    String string3 = this.string;
    this.string = string2;
    return string3;
  }

  private String getString() {
    return this.primaryEnabled && this.count == 0 ? "startup-silkscreen" : this.string;
  }

  public float matchesState(String c, float floatValue) {
    String text2 = this.text(c);
    float floatValue2 = floatValue * this.amount;
    return this.isBlank(text2, floatValue2);
  }

  public float text(
      String c, float floatValue, float floatValue2, float floatValue3, int intValue) {
    if (this.matchesStateForGuiRenderer()) {
      String text2 = this.text(c);
      float floatValue4 = floatValue3 * this.amount;
      this.getMatrices(text2, floatValue, floatValue2, floatValue4, intValue);
      return this.matchesState(c, floatValue3);
    }
    if (this.clamp(intValue) >>> 24 != 0) {
      int intValue2 = intValue;
      float floatValue5 = floatValue3;
      float floatValue6 = floatValue2;
      float floatValue7 = floatValue;
      String text3 = c;
      this.getMatrices(
          () -> {
            String string2 = this.getString();
            Render2D.enqueue(
                string2,
                this.text(text3),
                floatValue7,
                floatValue6 - floatValue5 * this.amount / 2.0F,
                floatValue5 * this.amount,
                this.clamp(intValue2));
          });
    }
    return this.matchesState(c, floatValue3);
  }

  public void textGradient(
      String text2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      int intValue2) {
    if (this.matchesStateForGuiRenderer()) {
      String text3 = this.text(text2);
      float floatValue4 = floatValue3 * this.amount;
      this.getMatrices(text3, floatValue, floatValue2, floatValue4, intValue);
    } else {
      if ((this.clamp(intValue) | this.clamp(intValue2)) >>> 24 != 0) {
        int intValue3 = intValue2;
        int intValue4 = intValue;
        float floatValue5 = floatValue3;
        float floatValue6 = floatValue2;
        float floatValue7 = floatValue;
        String text4 = text2;
        this.getMatrices(
            () -> {
              String string2 = this.getString();
              Render2D.enqueue(
                  string2,
                  this.text(text4),
                  floatValue7,
                  floatValue6 - floatValue5 / 2.0F,
                  floatValue5,
                  this.clamp(intValue4),
                  this.clamp(intValue3),
                  this.clamp(intValue3),
                  this.clamp(intValue4));
            });
      }
    }
  }

  public void matchesState(
      String message,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      float floatValue4) {
    String c = this.text(message);
    while (!c.isEmpty() && this.matchesState(c, floatValue3) > floatValue4) {
      c = c.substring(0, c.length() - 1);
    }
    this.text(c, floatValue, floatValue2, floatValue3, intValue);
  }

  public float matchesStateWithStringAmount(String text2, float floatValue) {
    return this.isBlank(text2, floatValue);
  }

  public float textLiteral(
      String text2, float floatValue, float floatValue2, float floatValue3, int intValue) {
    if (this.matchesStateForGuiRenderer()) {
      this.getMatrices(text2, floatValue, floatValue2, floatValue3, intValue);
      return this.matchesStateWithStringAmount(text2, floatValue3);
    }
    if (this.clamp(intValue) >>> 24 != 0) {
      int intValue2 = intValue;
      float floatValue4 = floatValue3;
      float floatValue5 = floatValue2;
      float floatValue6 = floatValue;
      String text3 = text2;
      this.getMatrices(
          () ->
              Render2D.enqueue(
                  this.getString(),
                  text3,
                  floatValue6,
                  floatValue5 - floatValue4 / 2.0F,
                  floatValue4,
                  this.clamp(intValue2)));
    }
    return this.matchesStateWithStringAmount(text2, floatValue3);
  }

  public void panelGlass(
      float x,
      float y,
      float width,
      float height,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue) {
    this.getMatrices(
        () ->
            PanelDrawing.clamp(
                x,
                y,
                width,
                height,
                floatValue,
                floatValue2,
                floatValue3,
                intValue,
                this.smoothness));
  }

  public void clamp(
      float x,
      float y,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue,
      int intValue2) {
    if (!(floatValue <= 0.0F) && !(floatValue2 <= 0.0F)) {
      float floatValue6 = Math.clamp(floatValue4, 0.0F, 2.0F);
      this.applyGuiRenderer(
          x + 4.0F,
          y + 7.0F,
          floatValue - 8.0F,
          floatValue2 - 10.0F,
          floatValue3,
          Math.min(22.0F, 10.0F + floatValue5 * 0.35F),
          GuiColorMath.clamp(-16777216, 0.42F));
      this.panelGlass(
          x, y, floatValue, floatValue2, floatValue3, floatValue6, floatValue5, intValue);
      this.rectGradient(
          x + 1.0F,
          y + 1.0F,
          floatValue - 2.0F,
          Math.min(floatValue2 * 0.34F, 52.0F),
          Math.max(0.0F, floatValue3 - 1.0F),
          GuiColorMath.clamp(-1, 0.055F + 0.035F * Math.min(1.0F, floatValue6)),
          GuiColorMath.clamp(-1, 0.0F),
          true);
      this.rectGradient(
          x + floatValue3,
          y + 1.0F,
          Math.max(0.0F, floatValue - floatValue3 * 2.0F),
          1.2F,
          0.0F,
          GuiColorMath.clamp(-1, 0.25F),
          GuiColorMath.clamp(intValue2, 0.1F),
          false);
      this.rectOutline(
          x,
          y,
          floatValue,
          floatValue2,
          floatValue3,
          0.75F,
          GuiColorMath.clamp(-1, 0.13F + 0.04F * Math.min(1.0F, floatValue6)));
      this.rectOutline(
          x + 1.0F,
          y + 1.0F,
          floatValue - 2.0F,
          floatValue2 - 2.0F,
          Math.max(0.0F, floatValue3 - 1.0F),
          0.6F,
          GuiColorMath.clamp(intValue2, 0.08F));
    }
  }

  public void clamp(
      float x,
      float y,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      boolean flag) {
    int intValue2 = flag ? GuiColorMath.clamp(intValue, 0.16F) : -1709564638;
    int intValue3 = flag ? GuiColorMath.clamp(intValue, 0.07F) : -1525673450;
    this.rectGradient(x, y, floatValue, floatValue2, floatValue3, intValue2, intValue3, true);
    this.rectOutline(
        x,
        y,
        floatValue,
        floatValue2,
        floatValue3,
        0.7F,
        flag ? GuiColorMath.clamp(intValue, 0.42F) : 385875967);
    this.rectGradient(
        x + floatValue3,
        y + 1.0F,
        Math.max(0.0F, floatValue - floatValue3 * 2.0F),
        1.0F,
        0.0F,
        620756991,
        16777215,
        false);
  }

  public void clampWithAmountAmountAmount(
      float x,
      float y,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      boolean flag) {
    this.rectGradient(
        x,
        y,
        floatValue,
        floatValue2,
        floatValue3,
        flag ? GuiColorMath.clamp(intValue, 0.13F) : -1256711392,
        -1257369580,
        true);
    this.rectOutline(
        x,
        y,
        floatValue,
        floatValue2,
        floatValue3,
        0.75F,
        flag ? GuiColorMath.clamp(intValue, 0.72F) : 419430399);
  }

  public void blur(
      float x, float y, float width, float height, float floatValue, float blurRadius) {
    this.getMatrices(
        () ->
            Render2D.applyRender2DWithAmountAmountAmount(
                x, y, width, height, floatValue, blurRadius, this.smoothness, -1));
  }

  public void image(
      int intValue, float x, float y, float floatValue, float floatValue2, int intValue2) {
    String string2 = CategoryIcons.computeString(intValue);
    if (string2 != null) {
      this.getMatrices(
          () ->
              Render2D.enqueue(
                  string2, x, y, floatValue, floatValue2, 0.0F, this.clamp(intValue2)));
    }
  }
}
