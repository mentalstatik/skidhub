package water.client.internal;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.features.WaterModule;

@Environment(EnvType.CLIENT)
public final class FontRegistry {
  private static final Map<String, MsdfFont> MSDF_FONTS_BY_STRING = new HashMap<>();
  private static final Map<String, FontObject> FONT_OBJECTS_BY_STRING = new HashMap<>();
  private static GlRenderBackend glRenderBackend;
  private static boolean enabled = false;
  private static boolean primaryEnabled = false;
  public static FontObject fontObject;
  public static FontObject primaryFontObject;
  public static FontObject secondaryFontObject;
  public static FontObject tertiaryFontObject;
  public static FontObject quaternaryFontObject;
  public static FontObject quinaryFontObject;
  private static FontObject senaryFontObject;
  private static FontObject septenaryFontObject;

  private FontRegistry() {}

  public static synchronized void setGlRenderBackend(
      GlRenderBackend glRenderBackend2, Renderer2D renderer2D) {
    containsKey(glRenderBackend2);
    TextureLoader.setGlRenderBackend(glRenderBackend2);
    Objects.requireNonNull(renderer2D, "renderer");
    if (!primaryEnabled) {
      renderer2D.applyRenderer2D(fontObject, getApplyFontRegistry(fontObject));
      renderer2D.applyRenderer2D(primaryFontObject, getApplyFontRegistry(primaryFontObject));
      renderer2D.applyRenderer2D(secondaryFontObject, getApplyFontRegistry(secondaryFontObject));
      renderer2D.applyRenderer2D(tertiaryFontObject, getApplyFontRegistry(tertiaryFontObject));
      renderer2D.applyRenderer2D(quaternaryFontObject, getApplyFontRegistry(quaternaryFontObject));
      renderer2D.applyRenderer2D(quinaryFontObject, getApplyFontRegistry(quinaryFontObject));
      primaryEnabled = true;
    }
  }

  public static synchronized FontObject containsKey(
      String val$block, String resourcePath, String resourcePath2) {
    applyFontRegistry();
    Objects.requireNonNull(val$block, "id");
    Objects.requireNonNull(resourcePath, "jsonResourcePath");
    Objects.requireNonNull(resourcePath2, "textureResourcePath");
    if (MSDF_FONTS_BY_STRING.containsKey(val$block)) {
      throw new IllegalStateException("Font already registered: " + val$block);
    }
    MsdfFont msdfFont = MsdfFont.has(glRenderBackend, resourcePath, resourcePath2);
    MSDF_FONTS_BY_STRING.put(val$block, msdfFont);
    FontObject fontObject2 = new FontObject(val$block);
    FONT_OBJECTS_BY_STRING.put(val$block, fontObject2);
    return fontObject2;
  }

  public static synchronized MsdfLayout getApplyFontRegistry(FontObject fontObject2) {
    applyFontRegistry();
    MsdfFont msdfFont = getApplyFontRegistryForMSDF_FONTS_BY_STRING(fontObject2);
    return new MsdfLayout(glRenderBackend, msdfFont);
  }

  public static synchronized float computeGlyph(FontObject fontObject2, float floatValue) {
    applyFontRegistry();
    if (fontObject2 != null && !(floatValue <= 0.0F)) {
      MsdfFont msdfFont = getApplyFontRegistryForMSDF_FONTS_BY_STRING(fontObject2);
      MsdfFont.Glyph glyph = msdfFont.computeGlyph(48);
      if (glyph != null && glyph.enabled) {
        float floatValue2 = Math.max(1.0E-6F, msdfFont.getPrimaryAmount());
        float floatValue3 = floatValue / floatValue2;
        return (glyph.quaternaryAmount + glyph.secondaryAmount) * 0.5F * floatValue3;
      } else {
        return 0.0F;
      }
    } else {
      return 0.0F;
    }
  }

  public static synchronized FontObject getApplyFontRegistry(String text) {
    applyFontRegistry();
    FontObject fontObject2 = FONT_OBJECTS_BY_STRING.get(text);
    if (fontObject2 == null) {
      throw new IllegalArgumentException("Font not registered: " + text);
    } else {
      return fontObject2;
    }
  }

  static synchronized MsdfFont getApplyFontRegistryForMSDF_FONTS_BY_STRING(FontObject fontObject2) {
    applyFontRegistry();
    MsdfFont msdfFont = MSDF_FONTS_BY_STRING.get(fontObject2.msdfFont);
    if (msdfFont == null) {
      throw new IllegalStateException("Font not registered: " + fontObject2.msdfFont);
    } else {
      return msdfFont;
    }
  }

  private static void containsKey(GlRenderBackend glRenderBackend2) {
    Objects.requireNonNull(glRenderBackend2, "backend");
    if (enabled) {
      if (glRenderBackend != glRenderBackend2) {
        throw new IllegalStateException(
            "FontRegistry already initialized with a different backend instance");
      }
    } else {
      glRenderBackend = glRenderBackend2;
      enabled = true;
      containsKey();
    }
  }

  private static void containsKey() {
    fontObject =
        containsKey(
            "inter_medium",
            "assets/waterclient/fonts/medium.json",
            "assets/waterclient/fonts/medium.png");
    primaryFontObject =
        containsKey(
            "icons", "assets/waterclient/fonts/icons.json", "assets/waterclient/fonts/icons.png");
    secondaryFontObject =
        containsKey(
            "icons1",
            "assets/waterclient/fonts/icons1.json",
            "assets/waterclient/fonts/icons1.png");
    tertiaryFontObject =
        containsKey(
            "inter_semibold",
            "assets/waterclient/fonts/semibold.json",
            "assets/waterclient/fonts/semibold.png");
    quaternaryFontObject =
        containsKey(
            "nevo", "assets/waterclient/fonts/nevo.json", "assets/waterclient/fonts/nevo.png");
    quinaryFontObject =
        containsKey(
            "boldric",
            "assets/waterclient/fonts/boldric.json",
            "assets/waterclient/fonts/boldric.png");
    senaryFontObject = fontObject;
    septenaryFontObject = tertiaryFontObject;
  }

  public static synchronized void getSettings() {
    if (enabled && senaryFontObject != null) {
      AwtFont.Typeface settings = WaterModule.getGuiTypeface();
      FontObject fontObject2;
      switch (settings) {
        case NEVO:
          fontObject2 = quaternaryFontObject;
          break;
        case BOLDRIC:
          fontObject2 = quinaryFontObject;
          break;
        default:
          fontObject2 = senaryFontObject;
      }
      fontObject = fontObject2;
      tertiaryFontObject =
          settings != AwtFont.Typeface.NEVO && settings != AwtFont.Typeface.BOLDRIC
              ? septenaryFontObject
              : fontObject2;
    }
  }

  public static synchronized FontObject getSettings(FontObject fontObject2) {
    if (fontObject2 == null) {
      return null;
    }
    String msdfFont = fontObject2.msdfFont;
    if (!"inter_medium".equals(msdfFont) && !"inter_semibold".equals(msdfFont)) {
      return fontObject2;
    }
    AwtFont.Typeface settings = WaterModule.getGuiTypeface();
    FontObject fontObject3;
    switch (settings) {
      case NEVO:
        fontObject3 = quaternaryFontObject != null ? quaternaryFontObject : fontObject2;
        break;
      case BOLDRIC:
        fontObject3 = quinaryFontObject != null ? quinaryFontObject : fontObject2;
        break;
      default:
        fontObject3 = fontObject2;
    }
    return fontObject3;
  }

  private static void applyFontRegistry() {
    if (!enabled || glRenderBackend == null) {
      throw new IllegalStateException(
          "FontRegistry.initialize(backend, renderer) must be called before use");
    }
  }

  public static void ensureInitialized() {}
}
