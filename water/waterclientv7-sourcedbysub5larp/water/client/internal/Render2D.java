package water.client.internal;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.Identifier;
import water.client.module.FeatureModule;

public final class Render2D {
  private static boolean enabled;
  private static boolean primaryEnabled;

  private Render2D() {}

  public static void flush() {
    if (primaryEnabled) {
      primaryEnabled = false;
      getBatchedBlurRenderer().flush();
      getGlassRenderer().flush();
      getShapeRenderer().flush();
      getGlassOutlineRenderer().flush();
      getCircleRenderer().flush();
      getArcDividerRenderer().flush();
      getRadialGlassRenderer().flush();
      getColorPickerRenderer().flush();
      getRectangleRenderer().flush();
      getHalfIconRectangleRenderer().flush();
      getHalftoneRectangleRenderer().flush();
      getZippyRenderer().flush();
      getOutlineRenderer().flush();
      getAngularOutlineRenderer().flush();
      getFontRenderer().flush();
      getMsdfTextRenderer().flush();
      getShimmerRenderer().flush();
      getImageRenderer().flush();
      getLineRenderer().flush();
      getEffectIconRenderer().flush();
      getRippleRenderer().flush();
      getGlowRenderer().flush();
    }
  }

  public static void enqueue(float x1, float y1, float x2, float y2, float thickness, int color) {
    getLineRenderer().enqueue(new LineCommand(x1, y1, x2, y2, thickness, color));
  }

  public static void enqueue(
      float x1,
      float y1,
      float x2,
      float y2,
      float thickness,
      int color,
      float feather,
      float smoothness) {
    getLineRenderer()
        .enqueue(new LineCommand(x1, y1, x2, y2, thickness, color, feather, smoothness));
  }

  private static LineRenderer getLineRenderer() {
    return LineRenderer.getLineRenderer();
  }

  public static void resetGpuBuffer() {
    BatchedBlurRenderer.resetINSTANCE();
    GlassRenderer.resetINSTANCE();
    ShapeRenderer.resetINSTANCE();
    GlassOutlineRenderer.resetINSTANCE();
    CircleRenderer.resetINSTANCE();
    ArcDividerRenderer.resetINSTANCE();
    RadialGlassRenderer.resetINSTANCE();
    SectorMaskRenderer.resetINSTANCE();
    ColorPickerRenderer.resetINSTANCE();
    RectangleRenderer.resetINSTANCE();
    HalfIconRectangleRenderer.resetINSTANCE();
    HalftoneRectangleRenderer.resetINSTANCE();
    ZippyRenderer.resetINSTANCE();
    OutlineRenderer.resetINSTANCE();
    AngularOutlineRenderer.resetINSTANCE();
    FontRenderer.resetINSTANCE();
    MsdfTextRenderer.resetINSTANCE();
    ShimmerRenderer.resetINSTANCE();
    ImageRenderer.resetINSTANCE();
    LineRenderer.resetINSTANCE();
    EffectIconRenderer.resetINSTANCE();
    RippleRenderer.resetINSTANCE();
    GlowRenderer.resetINSTANCE();
    ClientPaletteBuffer.resetGpuBuffer();
    ClientLog.logger.info("[Render2D] Render2D closed");
  }

  public static void registerReloadListenerForLogger() {
    registerReloadListener();
    ClientLog.logger.info("[Render2D] Render2D initialized");
  }

  public static void enqueue(
      String id,
      String text,
      float x,
      float y,
      float size,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft,
      float rotationDegrees,
      float rotationOriginX,
      float rotationOriginY) {
    getImageRendererAndBarrier();
    getFontRenderer()
        .enqueue(
            new TextCommand(
                id,
                text,
                x,
                y,
                size,
                colorTopLeft,
                colorTopRight,
                colorBottomRight,
                colorBottomLeft,
                rotationDegrees,
                rotationOriginX,
                rotationOriginY,
                false,
                false,
                0.0F,
                0.0F,
                0.0F,
                0.0F,
                0.0F,
                true));
  }

  public static void enqueue(
      String id,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft) {
    getImageRendererAndBarrier();
    String fontName = isBlank(id);
    if (fontName != null) {
      MsdfTextRenderer msdfTextRenderer = getMsdfTextRenderer();
      msdfTextRenderer.enqueue(
          new MsdfTextCommand(
              fontName,
              text,
              floatValue,
              floatValue2,
              floatValue3,
              colorTopLeft,
              colorTopRight,
              colorBottomRight,
              colorBottomLeft));
    } else {
      getFontRenderer()
          .enqueue(
              new TextCommand(
                  id,
                  text,
                  floatValue,
                  floatValue2,
                  floatValue3,
                  colorTopLeft,
                  colorTopRight,
                  colorBottomRight,
                  colorBottomLeft));
    }
  }

  public static void enqueue(
      String id,
      String text,
      float x,
      float y,
      float size,
      int colorTopLeft,
      float rotationDegrees,
      float rotationOriginX,
      float rotationOriginY) {
    getImageRendererAndBarrier();
    getFontRenderer()
        .enqueue(
            new TextCommand(
                id,
                text,
                x,
                y,
                size,
                colorTopLeft,
                colorTopLeft,
                colorTopLeft,
                colorTopLeft,
                rotationDegrees,
                rotationOriginX,
                rotationOriginY,
                false,
                false,
                0.0F,
                0.0F,
                0.0F,
                0.0F,
                0.0F,
                true));
  }

  public static void enqueue(
      String id,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue) {
    getImageRendererAndBarrier();
    String fontName = isBlank(id);
    if (fontName != null) {
      MsdfTextRenderer msdfTextRenderer = getMsdfTextRenderer();
      msdfTextRenderer.enqueue(
          new MsdfTextCommand(fontName, text, floatValue, floatValue2, floatValue3, intValue));
    } else {
      getFontRenderer()
          .enqueue(new TextCommand(id, text, floatValue, floatValue2, floatValue3, intValue));
    }
  }

  public static void enqueue(
      DrawContext drawContext,
      String id,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue) {
    getBatchedBlurRenderer(drawContext);
    enqueue(id, text, floatValue, floatValue2, floatValue3, intValue);
    flush();
  }

  public static void enqueue(TextCommand textCommand) {
    getImageRendererAndBarrier();
    if (textCommand != null
        && !textCommand.hasHorizontalFade()
        && Math.abs(textCommand.rotationDegrees()) < 0.001F) {
      String text = textCommand.fontName();
      String fontName;
      if ((fontName = isBlank(text)) != null) {
        MsdfTextRenderer msdfTextRenderer = getMsdfTextRenderer();
        String text2 = textCommand.text();
        float floatValue = textCommand.x();
        float floatValue2 = textCommand.y();
        float size = textCommand.size();
        int colorTopLeft = textCommand.colorTopLeft();
        int colorTopRight = textCommand.colorTopRight();
        int colorBottomRight = textCommand.colorBottomRight();
        int colorBottomLeft = textCommand.colorBottomLeft();
        msdfTextRenderer.enqueue(
            new MsdfTextCommand(
                fontName,
                text2,
                floatValue,
                floatValue2,
                size,
                colorTopLeft,
                colorTopRight,
                colorBottomRight,
                colorBottomLeft));
        return;
      }
    }
    getFontRenderer().enqueue(textCommand);
  }

  private static FontRenderer getFontRenderer() {
    return FontRenderer.getFontRenderer();
  }

  public static void enqueue(
      String texture,
      float x,
      float y,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue) {
    getImageRenderer()
        .enqueue(new ImageCommand(texture, x, y, floatValue, floatValue2, floatValue3, intValue));
  }

  public static void enqueue(
      String texture,
      float x,
      float y,
      float floatValue,
      float radiusTR,
      float radiusBR,
      float radiusBL,
      int colorTopLeft) {
    getImageRenderer()
        .enqueue(
            new ImageCommand(
                texture,
                x,
                y,
                floatValue,
                0.0F,
                radiusTR,
                radiusBR,
                radiusBL,
                colorTopLeft,
                colorTopLeft,
                colorTopLeft,
                colorTopLeft));
  }

  public static void enqueue(
      String texture, float x, float y, float floatValue, float floatValue2, int... intValues) {
    getImageRenderer()
        .enqueue(new ImageCommand(texture, x, y, floatValue, floatValue2).withColors(intValues));
  }

  public static void enqueue(
      String texture, float x, float y, float floatValue, float floatValue2) {
    getImageRenderer().enqueue(new ImageCommand(texture, x, y, floatValue, floatValue2));
  }

  private static ImageRenderer getImageRenderer() {
    return ImageRenderer.getImageRenderer();
  }

  private static GlowRenderer getGlowRenderer() {
    return GlowRenderer.getGlowRenderer();
  }

  public static void getGlowRenderer(GlowCommand glow) {
    getGlowRenderer().enqueue(glow);
  }

  public static void enqueue(HalftoneRectangleCommand halftoneRectangleCommand) {
    getImageRendererAndBarrier();
    getHalftoneRectangleRenderer().enqueue(halftoneRectangleCommand);
  }

  public static void enqueue(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft,
      int dotColor,
      float dotSize,
      float dotSpacing) {
    getImageRendererAndBarrier();
    getHalftoneRectangleRenderer()
        .enqueue(
            new HalftoneRectangleCommand(
                x,
                y,
                width2,
                height,
                radiusTopLeft,
                radiusTopRight,
                radiusBottomRight,
                radiusBottomLeft,
                colorTopLeft,
                colorTopRight,
                colorBottomRight,
                colorBottomLeft,
                0.0F,
                dotColor,
                dotSize,
                dotSpacing));
  }

  public static void enqueue(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      int intValue,
      int dotColor,
      float dotSize,
      float dotSpacing) {
    getImageRendererAndBarrier();
    getHalftoneRectangleRenderer()
        .enqueue(
            new HalftoneRectangleCommand(
                x,
                y,
                width2,
                height,
                radiusTopLeft,
                radiusTopRight,
                radiusBottomRight,
                radiusBottomLeft,
                intValue,
                dotColor,
                dotSize,
                dotSpacing));
  }

  public static void enqueue(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft,
      int dotColor,
      float dotSize,
      float dotSpacing) {
    enqueue(
        x,
        y,
        width2,
        height,
        radiusTopLeft,
        radiusTopLeft,
        radiusTopLeft,
        radiusTopLeft,
        colorTopLeft,
        colorTopRight,
        colorBottomRight,
        colorBottomLeft,
        dotColor,
        dotSize,
        dotSpacing);
  }

  public static void enqueue(
      float x,
      float y,
      float width2,
      float height,
      float floatValue,
      int intValue,
      int dotColor,
      float dotSize,
      float dotSpacing) {
    getImageRendererAndBarrier();
    getHalftoneRectangleRenderer()
        .enqueue(
            new HalftoneRectangleCommand(
                x, y, width2, height, floatValue, intValue, dotColor, dotSize, dotSpacing));
  }

  private static void registerReloadListener() {
    if (!enabled) {
      Identifier identifier = Identifier.of("waterclient", "render2d_msdf_cache");
      ResourceLoader.get(ResourceType.CLIENT_RESOURCES)
          .registerReloader(
              identifier,
              (SynchronousResourceReloader) (resourceManager -> MsdfTextRenderer.clear()));
      enabled = true;
    }
  }

  public static void enqueue(
      float x,
      float y,
      float width2,
      float height,
      float squirt,
      float distortStrength,
      float floatValue,
      float thickness,
      int color) {
    float[] floatValues =
        new float[] {
          floatValue * squirt / 2.0F,
          floatValue * squirt / 2.0F,
          floatValue * squirt / 2.0F,
          floatValue * squirt / 2.0F
        };
    float globalAlpha = (color >>> 24 & 0xFF) / 255.0F;
    enqueue(
        x,
        y,
        width2,
        height,
        floatValues,
        thickness,
        color,
        globalAlpha,
        (height == 240.0F ? 100.0F : 50.0F),
        (color | 0xFF000000),
        1.0F,
        0.0F,
        distortStrength,
        squirt);
  }

  public static void enqueue(float x, float y, float radius, float thickness, int color) {
    getImageRendererAndBarrier();
    getCircleRenderer().enqueue(new CircleCommand(x, y, radius, color).withThickness(thickness));
  }

  public static void enqueueWithAmountAmountAmount(
      float x,
      float y,
      float width2,
      float height,
      float floatValue,
      int intValue,
      int dotColor,
      float dotSize,
      float dotSpacing) {
    enqueue(x, y, width2, height, floatValue, intValue, dotColor, dotSize, dotSpacing);
  }

  public static void enqueue(float x, float y, float w, float h, int solidColor, float alpha) {
    getImageRendererAndBarrier();
    getColorPickerRenderer().enqueue(ColorPickerCommand.alpha(x, y, w, h, solidColor, alpha));
  }

  private static String isBlank(String text) {
    if (text != null && !text.isBlank()) {
      String text2;
      switch (text.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_')) {
        case "montserrat":
        case "montserrat_regular":
          text2 = "montserrat-regular";
          break;
        case "montserrat_medium":
          text2 = "montserrat-medium";
          break;
        case "montserrat_semibold":
        case "montserrat_semi_bold":
          text2 = "montserrat-semibold";
          break;
        case "montserrat_bold":
          text2 = "montserrat-bold";
          break;
        case "montserrat_extrabold":
        case "montserrat_extra_bold":
          text2 = "montserrat-extrabold";
          break;
        case "montserrat_black":
          text2 = "montserrat-black";
          break;
        case "montserrat_light":
          text2 = "montserrat-light";
          break;
        case "montserrat_extralight":
        case "montserrat_extra_light":
          text2 = "montserrat-extralight";
          break;
        case "montserrat_thin":
          text2 = "montserrat-thin";
          break;
        case "sf":
        case "sf_regular":
          text2 = "sf-regular";
          break;
        case "sf_medium":
          text2 = "sf-medium";
          break;
        case "sf_bold":
          text2 = "sf-bold";
          break;
        case "waterclient":
          text2 = "waterclient";
          break;
        case "event_icons":
        case "events_icons":
        case "eventicons":
          text2 = "event-icons";
          break;
        case "inv_icons":
        case "inventory_icons":
        case "invicons":
          text2 = "inv-icons";
          break;
        default:
          text2 = null;
      }
      return text2;
    } else {
      return null;
    }
  }

  private static HalfIconRectangleRenderer getHalfIconRectangleRenderer() {
    return HalfIconRectangleRenderer.getHalfIconRectangleRenderer();
  }

  public static void enqueue(
      float x,
      float y,
      float width2,
      float height,
      float[] floatValues,
      float thickness,
      int color,
      float globalAlpha,
      float fresnelPower,
      int fresnelColor,
      float baseAlpha,
      float fresnelMix,
      float distortStrength,
      float squirt) {
    getImageRendererAndBarrier();
    getGlassOutlineRenderer()
        .enqueue(
            new GlassOutlineCommand(
                x,
                y,
                width2,
                height,
                floatValues,
                thickness,
                color,
                globalAlpha,
                fresnelPower,
                fresnelColor,
                baseAlpha,
                true,
                fresnelMix,
                distortStrength,
                squirt,
                0.0F));
  }

  public static void enqueue(GlassOutlineCommand glassOutlineCommand) {
    getImageRendererAndBarrier();
    getGlassOutlineRenderer().enqueue(glassOutlineCommand);
  }

  private static GlassOutlineRenderer getGlassOutlineRenderer() {
    return GlassOutlineRenderer.getGlassOutlineRenderer();
  }

  public static void enqueue(RadialGlassCommand radialGlassCommand) {
    getImageRendererAndBarrier();
    getRadialGlassRenderer().enqueue(radialGlassCommand);
  }

  private static RadialGlassRenderer getRadialGlassRenderer() {
    return RadialGlassRenderer.getRadialGlassRenderer();
  }

  public static void getHalfIconRectangleRenderer(
      HalfIconRectangleCommand halfIconRectangleCommand) {
    getImageRendererAndBarrier();
    if (halfIconRectangleCommand.backgroundVisible()) {
      applyRender2D(
          halfIconRectangleCommand.x(),
          halfIconRectangleCommand.y(),
          halfIconRectangleCommand.width(),
          halfIconRectangleCommand.height(),
          halfIconRectangleCommand.radiusTopLeft(),
          halfIconRectangleCommand.radiusTopRight(),
          halfIconRectangleCommand.radiusBottomRight(),
          halfIconRectangleCommand.radiusBottomLeft(),
          halfIconRectangleCommand.colorTopLeft(),
          halfIconRectangleCommand.colorTopRight(),
          halfIconRectangleCommand.colorBottomRight(),
          halfIconRectangleCommand.colorBottomLeft());
    }
    if (halfIconRectangleCommand.iconsVisible()) {
      getHalfIconRectangleRenderer().enqueue(halfIconRectangleCommand);
    }
  }

  public static void getHalfIconRectangleRenderer(
      float x,
      float y,
      float width2,
      float height,
      float floatValue,
      int intValue,
      int iconColor,
      String fontName,
      String icon,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float rotationMaxDegrees) {
    getHalfIconRectangleRenderer(
        new HalfIconRectangleCommand(
            x,
            y,
            width2,
            height,
            floatValue,
            intValue,
            fontName,
            icon,
            floatValue2,
            iconColor,
            floatValue3,
            floatValue4,
            rotationMaxDegrees));
  }

  public static void getHalfIconRectangleRenderer(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      int colorTopLeft,
      int iconColor,
      String fontName,
      String icon,
      float iconSize,
      float spacingX,
      float spacingY,
      float paddingX,
      float paddingY,
      float jitterX,
      float jitterY,
      float rotationMaxDegrees,
      long seed) {
    getHalfIconRectangleRenderer(
        new HalfIconRectangleCommand(
            x,
            y,
            width2,
            height,
            radiusTopLeft,
            radiusTopRight,
            radiusBottomRight,
            radiusBottomLeft,
            colorTopLeft,
            colorTopLeft,
            colorTopLeft,
            colorTopLeft,
            0.0F,
            fontName,
            icon,
            iconSize,
            iconColor,
            spacingX,
            spacingY,
            paddingX,
            paddingY,
            jitterX,
            jitterY,
            rotationMaxDegrees,
            seed));
  }

  public static BlurCommandBuilder getBlurCommandBuilder() {
    return new BlurCommandBuilder();
  }

  private static HalftoneRectangleRenderer getHalftoneRectangleRenderer() {
    return HalftoneRectangleRenderer.getHalftoneRectangleRenderer();
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float squirt,
      float distortStrength,
      float floatValue,
      int intValue) {
    float[] floatValues =
        new float[] {
          floatValue * squirt / 2.0F,
          floatValue * squirt / 2.0F,
          floatValue * squirt / 2.0F,
          floatValue * squirt / 2.0F
        };
    float globalAlpha = (intValue >>> 24 & 0xFF) / 255.0F;
    applyRender2D(
        x,
        y,
        width2,
        height,
        floatValues,
        intValue,
        globalAlpha,
        (height == 240.0F ? 100.0F : 50.0F),
        (intValue | 0xFF000000),
        distortStrength,
        squirt);
    FeatureModule.ensureInitialized();
  }

  public static OutlineColorRange computeOutlineColorRange(
      float startDegrees, float endDegrees, int intValue) {
    return OutlineColorRange.computeOutlineColorRange(startDegrees, endDegrees, intValue);
  }

  private static void getImageRendererAndBarrier() {
    ImageRenderer.getImageRenderer().barrier();
    EffectIconRenderer.getEffectIconRenderer().barrier();
  }

  public static void getMatrices(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    if (drawContext == null) {
      ScissorStack.applyScissorStack(floatValue, floatValue2, floatValue3, floatValue4);
    } else {
      ScissorStack.transformEachVertex(
          GuiTransforms.getMatrices(drawContext),
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4);
      ScreenRect screenRect = ScissorStack.peek();
      drawContext.getMatrices().pushMatrix();
      drawContext.getMatrices().identity();
      drawContext.enableScissor(
          screenRect.getLeft(), screenRect.getTop(), screenRect.getRight(), screenRect.getBottom());
      drawContext.getMatrices().popMatrix();
    }
  }

  public static void applyRender2D(
      String id,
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
    getImageRendererAndBarrier();
    MsdfTextRenderer msdfTextRenderer = getMsdfTextRenderer();
    msdfTextRenderer.enqueue(
        new MsdfTextCommand(id, text, floatValue, floatValue2, floatValue3, intValue)
            .withHorizontalFade(fadeLeftX, fadeRightX, fadeWidth, floatValue4, floatValue5));
  }

  public static void getImageRenderer(
      String texture,
      float x,
      float y,
      float floatValue,
      float radiusTL,
      float radiusTR,
      float radiusBR,
      float radiusBL,
      float smoothness,
      float u0,
      float v0,
      float u1,
      float v1,
      int colorTopLeft) {
    if (!(floatValue <= 0.0F)) {
      getImageRenderer()
          .enqueue(
              new ImageCommand(
                      texture,
                      x,
                      y,
                      floatValue,
                      radiusTL,
                      radiusTR,
                      radiusBR,
                      radiusBL,
                      colorTopLeft,
                      colorTopLeft,
                      colorTopLeft,
                      colorTopLeft)
                  .withSmoothness(smoothness)
                  .withUv(u0, v0, u1, v1)
                  .withNearest());
    }
  }

  public static void getImageRenderer(
      String texture,
      float x,
      float y,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float smoothness,
      float u0,
      float v0,
      float u1,
      float v1,
      int intValue) {
    if (!(floatValue <= 0.0F) && !(floatValue2 <= 0.0F)) {
      getImageRenderer()
          .enqueue(
              new ImageCommand(texture, x, y, floatValue, floatValue2, floatValue3, intValue)
                  .withSmoothness(smoothness)
                  .withUv(u0, v0, u1, v1)
                  .withNearest());
    }
  }

  public static void applyRender2D(
      String id,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7) {
    getImageRendererAndBarrier();
    getMsdfTextRenderer()
        .enqueueShimmer(
            new MsdfTextCommand(id, text, floatValue, floatValue2, floatValue3, intValue),
            floatValue4,
            floatValue5,
            floatValue6,
            floatValue7);
  }

  public static void applyRender2D(
      String id,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7) {
    getImageRendererAndBarrier();
    getMsdfTextRenderer()
        .enqueueShimmer(
            new MsdfTextCommand(id, text, floatValue, floatValue2, floatValue3, -1),
            floatValue4,
            floatValue5,
            floatValue6,
            floatValue7);
  }

  public static void getImageRenderer(
      String texture,
      float x,
      float y,
      float floatValue,
      float floatValue2,
      float rotationDegrees,
      float rotationOriginX,
      float rotationOriginY,
      int intValue) {
    getImageRenderer()
        .enqueue(
            new ImageCommand(texture, x, y, floatValue, floatValue2, intValue)
                .withRotation(rotationDegrees, rotationOriginX, rotationOriginY));
  }

  private static MsdfTextRenderer getMsdfTextRenderer() {
    return MsdfTextRenderer.getMsdfTextRenderer();
  }

  public static void applyRender2D(
      float x, float y, float width2, float height, float floatValue, float blurRadius) {
    applyRender2DWithAmountAmountAmount(x, y, width2, height, floatValue, blurRadius, 1.0F, -1);
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float floatValue,
      float blurRadius,
      float smoothness,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft) {
    getImageRendererAndBarrier();
    getBatchedBlurRenderer()
        .enqueue(
            new BlurCommand(x, y, width2, height, floatValue, smoothness, blurRadius)
                .withColors(colorTopLeft, colorTopRight, colorBottomRight, colorBottomLeft));
  }

  private static BatchedBlurRenderer getBatchedBlurRenderer() {
    return BatchedBlurRenderer.getBatchedBlurRenderer();
  }

  public static void applyRender2D(float x, float y, float width2, float height, float floatValue) {
    applyRender2DWithAmountAmountAmount(x, y, width2, height, floatValue, 16.0F, 1.0F, -1);
  }

  public static void applyRender2D(BlurCommand blurCommand) {
    getImageRendererAndBarrier();
    getBatchedBlurRenderer().enqueue(blurCommand);
  }

  public static void applyRender2D(
      DrawContext drawContext,
      float x,
      float y,
      float width2,
      float height,
      float floatValue,
      float blurRadius) {
    getBatchedBlurRenderer(drawContext);
    applyRender2D(x, y, width2, height, floatValue, blurRadius);
    flush();
  }

  public static void applyRender2DWithAmountAmountAmount(
      float x,
      float y,
      float width2,
      float height,
      float floatValue,
      float blurRadius,
      float smoothness,
      int intValue) {
    getImageRendererAndBarrier();
    getBatchedBlurRenderer()
        .enqueue(
            new BlurCommand(x, y, width2, height, floatValue, smoothness, blurRadius)
                .withColor(intValue));
  }

  public static void enqueue() {
    getShimmerRenderer()
        .enqueue(new ShimmerCommand(-20.0F, 0.0F, 2.0F, 2.0F, 0.5F, 0.35F, 0.5F, 33554431));
  }

  private static ShimmerRenderer getShimmerRenderer() {
    return ShimmerRenderer.getShimmerRenderer();
  }

  private static CircleRenderer getCircleRenderer() {
    return CircleRenderer.getCircleRenderer();
  }

  public static void applyRender2D(float x, float y, float radius, float smoothness, int color) {
    getImageRendererAndBarrier();
    getCircleRenderer().enqueue(new CircleCommand(x, y, radius, color).withSmoothness(smoothness));
  }

  public static void applyRender2D(float x, float y, float radius, int color) {
    getImageRendererAndBarrier();
    getCircleRenderer().enqueue(new CircleCommand(x, y, radius, color));
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float floatValue,
      float thickness,
      int defaultColor,
      List<OutlineColorRange> ranges) {
    getImageRendererAndBarrier();
    getAngularOutlineRenderer()
        .enqueue(
            new AngularOutlineCommand(
                x, y, width2, height, floatValue, thickness, defaultColor, ranges));
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float floatValue,
      float thickness,
      int defaultColor,
      OutlineColorRange... outlineColorRangeArray) {
    getImageRendererAndBarrier();
    applyRender2D(
        x,
        y,
        width2,
        height,
        floatValue,
        thickness,
        defaultColor,
        Arrays.asList(outlineColorRangeArray));
  }

  private static AngularOutlineRenderer getAngularOutlineRenderer() {
    return AngularOutlineRenderer.getAngularOutlineRenderer();
  }

  public static void applyRender2D(AngularOutlineCommand angularOutlineCommand) {
    getImageRendererAndBarrier();
    getAngularOutlineRenderer().enqueue(angularOutlineCommand);
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      float thickness,
      int defaultColor,
      List<OutlineColorRange> ranges) {
    getImageRendererAndBarrier();
    getAngularOutlineRenderer()
        .enqueue(
            new AngularOutlineCommand(
                x,
                y,
                width2,
                height,
                radiusTopLeft,
                radiusTopRight,
                radiusBottomRight,
                radiusBottomLeft,
                thickness,
                defaultColor,
                ranges));
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      float thickness,
      int defaultColor,
      OutlineColorRange... outlineColorRangeArray) {
    getImageRendererAndBarrier();
    applyRender2D(
        x,
        y,
        width2,
        height,
        radiusTopLeft,
        radiusTopRight,
        radiusBottomRight,
        radiusBottomLeft,
        thickness,
        defaultColor,
        Arrays.asList(outlineColorRangeArray));
  }

  public static void enqueue(
      RegistryEntry<StatusEffect> effect, float x, float y, float floatValue, int intValue) {
    getEffectIconRenderer().enqueue(new EffectIconBuilder(effect, x, y, floatValue, intValue));
  }

  public static void enqueue(
      RegistryEntry<StatusEffect> effect, float x, float y, float floatValue) {
    getEffectIconRenderer().enqueue(new EffectIconBuilder(effect, x, y, floatValue));
  }

  public static void enqueue(
      StatusEffectInstance statusEffectInstance, float x, float y, float floatValue) {
    if (statusEffectInstance != null && statusEffectInstance.shouldShowIcon()) {
      getEffectIconRenderer()
          .enqueue(new EffectIconBuilder(statusEffectInstance, x, y, floatValue));
    }
  }

  public static void enqueue(
      StatusEffectInstance statusEffectInstance, float x, float y, float floatValue, int intValue) {
    if (statusEffectInstance != null && statusEffectInstance.shouldShowIcon()) {
      getEffectIconRenderer()
          .enqueue(new EffectIconBuilder(statusEffectInstance, x, y, floatValue, intValue));
    }
  }

  private static EffectIconRenderer getEffectIconRenderer() {
    return EffectIconRenderer.getEffectIconRenderer();
  }

  public static void getRippleRendererForRender2D() {
    getRippleRendererAndEnqueue();
  }

  private static RippleRenderer getRippleRenderer() {
    return RippleRenderer.getRippleRenderer();
  }

  public static void getRippleRendererAndEnqueue() {
    getRippleRenderer()
        .enqueue(
            new RippleCommandBuilder(
                -20.0F, 0.0F, 2.0F, 2.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.5F, 1.0F, 1.0F, 0.5F, 25.0F,
                33554431, 33554431, false));
  }

  private static ArcDividerRenderer getArcDividerRenderer() {
    return ArcDividerRenderer.getArcDividerRenderer();
  }

  public static void applyRender2D(
      float x, float y, float halfWidth, float lift, float thickness, int color) {
    getImageRendererAndBarrier();
    getArcDividerRenderer()
        .enqueue(new ArcDividerCommand(x, y, halfWidth, lift, thickness, 0.85F, color));
  }

  private static RectangleRenderer getRectangleRenderer() {
    return RectangleRenderer.getRectangleRenderer();
  }

  private static ZippyRenderer getZippyRenderer() {
    return ZippyRenderer.getZippyRenderer();
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      int color) {
    getImageRendererAndBarrier();
    getZippyRenderer()
        .enqueue(
            new ZippyCommand(
                x,
                y,
                width2,
                height,
                radiusTopLeft,
                radiusTopRight,
                radiusBottomRight,
                radiusBottomLeft,
                color));
  }

  public static void applyRender2D() {
    getImageRendererAndBarrier();
    getZippyRenderer().enqueue(new ZippyCommand(-20.0F, 0.0F, 2.0F, 2.0F, 1.0F, 33554431));
  }

  public static void applyRender2D(ZippyCommand zippyCommand) {
    getImageRendererAndBarrier();
    getZippyRenderer().enqueue(zippyCommand);
  }

  private static ColorPickerRenderer getColorPickerRenderer() {
    return ColorPickerRenderer.getColorPickerRenderer();
  }

  public static void getRippleRenderer(
      float x,
      float y,
      float floatValue,
      float floatValue2,
      float intensity,
      float intensity2,
      float intensity3,
      float intensity4,
      int intValue,
      int intValue2) {
    getRippleRenderer()
        .enqueue(
            new RippleCommandBuilder(
                x,
                y,
                floatValue,
                floatValue2,
                intensity,
                intensity,
                intensity,
                intensity,
                0.5F,
                intensity2,
                intensity3,
                intensity4,
                25.0F,
                intValue,
                intValue2,
                true));
  }

  public static float[] glyphBounds(String id, String icon, float floatValue) {
    return getMsdfTextRenderer().glyphBounds(id, icon, floatValue);
  }

  public static boolean isTextureResolvable(String text) {
    return getImageRenderer().isTextureResolvable(text);
  }

  public static void applyRender2D(
      String id,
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
    getImageRendererAndBarrier();
    getFontRenderer()
        .enqueue(
            new TextCommand(id, text, floatValue, floatValue2, floatValue3, intValue)
                .withHorizontalFade(fadeLeftX, fadeRightX, fadeWidth, flag, flag2));
  }

  public static void applyRender2DWithStringStringAmount(
      String id,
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
    getImageRendererAndBarrier();
    getFontRenderer()
        .enqueue(
            new TextCommand(id, text, floatValue, floatValue2, floatValue3, intValue)
                .withHorizontalFade(fadeLeftX, fadeRightX, fadeWidth, floatValue4, floatValue5));
  }

  public static void applyRender2D(
      String id,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft) {
    getImageRendererAndBarrier();
    MsdfTextRenderer msdfTextRenderer = getMsdfTextRenderer();
    msdfTextRenderer.enqueue(
        new MsdfTextCommand(
            id,
            text,
            floatValue,
            floatValue2,
            floatValue3,
            colorTopLeft,
            colorTopRight,
            colorBottomRight,
            colorBottomLeft));
  }

  public static void applyRender2D(MsdfTextCommand msdfTextCommand) {
    getImageRendererAndBarrier();
    if (msdfTextCommand != null) {
      MsdfTextRenderer msdfTextRenderer = getMsdfTextRenderer();
      String fontName = msdfTextCommand.fontName();
      String text = msdfTextCommand.text();
      float x = msdfTextCommand.x();
      float y = msdfTextCommand.y();
      float size = msdfTextCommand.size();
      int colorTopLeft = msdfTextCommand.colorTopLeft();
      int colorTopRight = msdfTextCommand.colorTopRight();
      int colorBottomRight = msdfTextCommand.colorBottomRight();
      int colorBottomLeft = msdfTextCommand.colorBottomLeft();
      msdfTextRenderer.enqueue(
          new MsdfTextCommand(
                  fontName,
                  text,
                  x,
                  y,
                  size,
                  colorTopLeft,
                  colorTopRight,
                  colorBottomRight,
                  colorBottomLeft,
                  msdfTextCommand.rotationDegrees(),
                  msdfTextCommand.rotationOriginX(),
                  msdfTextCommand.rotationOriginY())
              .withHorizontalFade(
                  msdfTextCommand.fadeLeftX(),
                  msdfTextCommand.fadeRightX(),
                  msdfTextCommand.fadeWidth(),
                  msdfTextCommand.fadeLeftStrength(),
                  msdfTextCommand.fadeRightStrength()));
    }
  }

  public static void applyRender2D(
      String id,
      String text,
      float x,
      float y,
      float floatValue,
      int intValue,
      float rotationDegrees,
      float rotationOriginX,
      float rotationOriginY) {
    getImageRendererAndBarrier();
    MsdfTextRenderer msdfTextRenderer = getMsdfTextRenderer();
    msdfTextRenderer.enqueue(
        new MsdfTextCommand(
            id,
            text,
            x,
            y,
            floatValue,
            intValue,
            rotationDegrees,
            rotationOriginX,
            rotationOriginY));
  }

  public static void applyRender2D(
      String fontName,
      String icon,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int color) {
    getImageRendererAndBarrier();
    MsdfTextRenderer msdfTextRenderer = getMsdfTextRenderer();
    msdfTextRenderer.enqueue(
        new MsdfTextCommand(fontName, icon, floatValue, floatValue2, floatValue3, color));
  }

  public static float width(String id, String text, float floatValue) {
    return getMsdfTextRenderer().width(id, text, floatValue);
  }

  private static float computeAmount(float floatValue, float floatValue2, float floatValue3) {
    float floatValue4;
    float floatValue5 =
        (floatValue4 = Math.max(0.0F, Math.min(1.0F, floatValue))) < 0.5F
            ? floatValue2
            : floatValue3;
    float floatValue6 = 1.0F - Math.abs(floatValue4 - 0.5F) * 2.0F;
    return floatValue5 + (1.0F - floatValue5) * floatValue6;
  }

  public static void applyRender2D(
      String fontName,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int colorTopLeft,
      int colorBottomRight,
      float wavePhase) {
    getImageRendererAndBarrier();
    getMsdfTextRenderer()
        .enqueueWave(
            new MsdfTextCommand(
                fontName,
                text,
                floatValue,
                floatValue2,
                floatValue3,
                colorTopLeft,
                colorTopLeft,
                colorBottomRight,
                colorBottomRight),
            wavePhase);
  }

  public static void applyRender2D(
      String id,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      float wavePhase) {
    getImageRendererAndBarrier();
    MsdfTextRenderer msdfTextRenderer = getMsdfTextRenderer();
    msdfTextRenderer.enqueueWave(
        new MsdfTextCommand(id, text, floatValue, floatValue2, floatValue3, intValue), wavePhase);
  }

  public static void applyRender2DWithAmountAmountAmount(
      float x, float y, float w, float floatValue, float alpha) {
    getImageRendererAndBarrier();
    getColorPickerRenderer()
        .enqueue(ColorPickerCommand.computeColorPickerCommand(x, y, w, floatValue, alpha));
  }

  public static void enqueue(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float thickness,
      int color,
      float floatValue5,
      float floatValue6,
      int intValue) {
    float floatValue7 = floatValue3 - floatValue;
    float floatValue8 = floatValue4 - floatValue2;
    float floatValue9 = (float) Math.sqrt(floatValue7 * floatValue7 + floatValue8 * floatValue8);
    if (!(floatValue9 < 0.01F) && color >>> 24 != 0 && !(thickness <= 0.0F)) {
      float floatValue10 = floatValue7 / floatValue9;
      float floatValue11 = floatValue8 / floatValue9;
      float floatValue12 = Math.max(0.5F, floatValue5 + floatValue6);
      int intValue2 = (int) Math.ceil(floatValue9 / floatValue12);
      if (intValue > 0 && intValue2 > intValue) {
        intValue2 = intValue;
      }
      for (int index = 0; index < intValue2; index++) {
        float floatValue13 = index * floatValue12;
        float floatValue14 = Math.min(floatValue13 + floatValue5, floatValue9);
        if (!(floatValue14 <= floatValue13)) {
          enqueue(
              floatValue + floatValue10 * floatValue13,
              floatValue2 + floatValue11 * floatValue13,
              floatValue + floatValue10 * floatValue14,
              floatValue2 + floatValue11 * floatValue14,
              thickness,
              color);
        }
      }
    }
  }

  public static void computeAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float thickness,
      int color,
      float floatValue5,
      float floatValue6,
      int intValue,
      float floatValue7,
      float floatValue8) {
    float floatValue9 = floatValue3 - floatValue;
    float floatValue10 = floatValue4 - floatValue2;
    float floatValue11 = (float) Math.sqrt(floatValue9 * floatValue9 + floatValue10 * floatValue10);
    if (!(floatValue11 < 0.01F) && color >>> 24 != 0 && !(thickness <= 0.0F)) {
      float floatValue12 = floatValue9 / floatValue11;
      float floatValue13 = floatValue10 / floatValue11;
      float floatValue14 = Math.max(0.5F, floatValue5 + floatValue6);
      int intValue2 = (int) Math.ceil(floatValue11 / floatValue14);
      if (intValue > 0 && intValue2 > intValue) {
        intValue2 = intValue;
      }
      for (int index = 0; index < intValue2; index++) {
        float floatValue15 = index * floatValue14;
        float floatValue16 = Math.min(floatValue15 + floatValue5, floatValue11);
        if (!(floatValue16 <= floatValue15)) {
          float floatValue17 = floatValue15 / floatValue11;
          float feather = computeAmount(floatValue17, floatValue7, floatValue8);
          floatValue17 = floatValue16 / floatValue11;
          float smoothness = computeAmount(floatValue17, floatValue7, floatValue8);
          enqueue(
              floatValue + floatValue12 * floatValue15,
              floatValue2 + floatValue13 * floatValue15,
              floatValue + floatValue12 * floatValue16,
              floatValue2 + floatValue13 * floatValue16,
              thickness,
              color,
              feather,
              smoothness);
        }
      }
    }
  }

  public static void getImageRendererWithStringAmountAmount(
      String texture,
      float x,
      float y,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float smoothness,
      float u0,
      float v0,
      float u1,
      float v1,
      int intValue) {
    if (!(floatValue <= 0.0F) && !(floatValue2 <= 0.0F)) {
      getImageRenderer()
          .enqueue(
              new ImageCommand(texture, x, y, floatValue, floatValue2, floatValue3, intValue)
                  .withSmoothness(smoothness)
                  .withUv(u0, v0, u1, v1));
    }
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft) {
    applyRender2D(
        x,
        y,
        width2,
        height,
        radiusTopLeft,
        radiusTopLeft,
        radiusTopLeft,
        radiusTopLeft,
        colorTopLeft,
        colorTopRight,
        colorBottomRight,
        colorBottomLeft);
  }

  public static void applyRender2DWithAmountAmountAmount(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      int intValue) {
    getImageRendererAndBarrier();
    getRectangleRenderer()
        .enqueue(
            new RectangleCommand(
                x,
                y,
                width2,
                height,
                radiusTopLeft,
                radiusTopRight,
                radiusBottomRight,
                radiusBottomLeft,
                intValue));
  }

  public static void applyRender2DWithAmountAmountAmount(
      float x, float y, float width2, float height, float floatValue, int intValue) {
    getImageRendererAndBarrier();
    getRectangleRenderer()
        .enqueue(new RectangleCommand(x, y, width2, height, floatValue, intValue));
  }

  public static void applyRender2DWithAmountAmountAmount(
      float x, float y, float width2, float height, int intValue) {
    applyRender2DWithAmountAmountAmount(x, y, width2, height, 0.0F, intValue);
  }

  public static void getRectangleRenderer(RectangleCommand rectangleCommand) {
    getRectangleRenderer().enqueue(rectangleCommand);
  }

  public static void applyRender2D(
      DrawContext drawContext,
      float x,
      float y,
      float width2,
      float height,
      float floatValue,
      int intValue) {
    getBatchedBlurRenderer(drawContext);
    applyRender2DWithAmountAmountAmount(x, y, width2, height, floatValue, intValue);
    flush();
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft) {
    getImageRendererAndBarrier();
    getRectangleRenderer()
        .enqueue(
            new RectangleCommand(
                x,
                y,
                width2,
                height,
                radiusTopLeft,
                radiusTopRight,
                radiusBottomRight,
                radiusBottomLeft,
                colorTopLeft,
                colorTopRight,
                colorBottomRight,
                colorBottomLeft,
                0.7F));
  }

  public static void disableScissor(DrawContext drawContext) {
    ScissorStack.applyScissorStack();
    if (drawContext != null) {
      drawContext.disableScissor();
    }
  }

  public static float isBlank(String id, String text, float floatValue) {
    String text2 = isBlank(id);
    return text2 != null
        ? getMsdfTextRenderer().width(text2, text, floatValue)
        : getFontRenderer().width(id, text, floatValue);
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float[] floatValues,
      int intValue,
      float globalAlpha,
      float fresnelPower,
      int fresnelColor,
      float distortStrength,
      float squirt) {
    getImageRendererAndBarrier();
    getGlassRenderer()
        .enqueue(
            new GlassCommand(
                x,
                y,
                width2,
                height,
                floatValues,
                intValue,
                globalAlpha,
                fresnelPower,
                fresnelColor,
                1.0F,
                true,
                0.0F,
                distortStrength,
                squirt,
                0.0F));
  }

  public static void applyRender2D(GlassCommand glassCommand) {
    getImageRendererAndBarrier();
    getGlassRenderer().enqueue(glassCommand);
  }

  private static GlassRenderer getGlassRenderer() {
    return GlassRenderer.getGlassRenderer();
  }

  public static void applyRender2DForRender2D() {
    applyRender2DAndImageRendererAndBarrier();
  }

  public static void applyRender2DAndImageRendererAndBarrier() {
    getImageRendererAndBarrier();
    getGlassRenderer()
        .enqueue(
            new GlassCommand(
                -20.0F, 0.0F, 2.0F, 2.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0, 1.0F, 25.0F, 33554431, 0.5F,
                true, 0.5F, 0.1F, 1.0F, 0.0F));
  }

  public static void getBatchedBlurRenderer(DrawContext drawContext) {
    if (!primaryEnabled) {
      primaryEnabled = true;
      getBatchedBlurRenderer().beginFrame(drawContext);
      getGlassRenderer().beginFrame(drawContext);
      getShapeRenderer().beginFrame(drawContext);
      getGlassOutlineRenderer().beginFrame(drawContext);
      getCircleRenderer().beginFrame(drawContext);
      getArcDividerRenderer().beginFrame(drawContext);
      getRadialGlassRenderer().beginFrame(drawContext);
      getColorPickerRenderer().beginFrame(drawContext);
      getRectangleRenderer().beginFrame(drawContext);
      getHalfIconRectangleRenderer().beginFrame(drawContext);
      getHalftoneRectangleRenderer().beginFrame(drawContext);
      getZippyRenderer().beginFrame(drawContext);
      getOutlineRenderer().beginFrame(drawContext);
      getAngularOutlineRenderer().beginFrame(drawContext);
      getFontRenderer().beginFrame(drawContext);
      getMsdfTextRenderer().beginFrame(drawContext);
      getShimmerRenderer().beginFrame(drawContext);
      getImageRenderer().beginFrame(drawContext);
      getLineRenderer().beginFrame(drawContext);
      getEffectIconRenderer().beginFrame(drawContext);
      getRippleRenderer().beginFrame(drawContext);
      getGlowRenderer().beginFrame(drawContext);
    }
  }

  public static void applyRender2D(ShapeCommand shapeCommand) {
    getImageRendererAndBarrier();
    getShapeRenderer().enqueue(shapeCommand);
  }

  private static ShapeRenderer getShapeRenderer() {
    return ShapeRenderer.getShapeRenderer();
  }

  public static void applyRender2D(float x, float y, int intValue) {
    getImageRendererAndBarrier();
    getOutlineRenderer()
        .enqueue(new OutlineCommand(x, y, 148.5F, 35.0F, 4.0F, 4.0F, 4.0F, 4.0F, 0.6F, intValue));
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      float thickness,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft) {
    applyRender2D(
        x,
        y,
        width2,
        height,
        radiusTopLeft,
        radiusTopLeft,
        radiusTopLeft,
        radiusTopLeft,
        thickness,
        colorTopLeft,
        colorTopRight,
        colorBottomRight,
        colorBottomLeft);
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float floatValue,
      float thickness,
      int intValue) {
    getImageRendererAndBarrier();
    getOutlineRenderer()
        .enqueue(new OutlineCommand(x, y, width2, height, floatValue, thickness, intValue));
  }

  private static OutlineRenderer getOutlineRenderer() {
    return OutlineRenderer.getOutlineRenderer();
  }

  public static void applyRender2D(OutlineCommand outlineCommand) {
    getImageRendererAndBarrier();
    getOutlineRenderer().enqueue(outlineCommand);
  }

  public static void getBatchedBlurRenderer(
      DrawContext drawContext,
      float x,
      float y,
      float width2,
      float height,
      float floatValue,
      float thickness,
      int intValue) {
    getBatchedBlurRenderer(drawContext);
    applyRender2D(x, y, width2, height, floatValue, thickness, intValue);
    flush();
  }

  public static void applyRender2D(
      float x,
      float y,
      float width2,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      float thickness,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft) {
    getImageRendererAndBarrier();
    getOutlineRenderer()
        .enqueue(
            new OutlineCommand(
                x,
                y,
                width2,
                height,
                radiusTopLeft,
                radiusTopRight,
                radiusBottomRight,
                radiusBottomLeft,
                thickness,
                colorTopLeft,
                colorTopRight,
                colorBottomRight,
                colorBottomLeft,
                0.5F));
  }
}
