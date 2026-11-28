package water.client.internal;

import java.awt.Font;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Supplier;

final class FontLoader implements AutoCloseable {
  private final Map<String, FontFallbackResolver> fontFallbackResolversByString =
      new LinkedHashMap<>();
  private final List<Supplier<Font>> fonts = new ArrayList<>();
  private final Map<String, Font> fontsByString = new HashMap<>();
  private final Map<FontLoader.FontKey, FontLayoutEngine> fontLayoutEnginesByFontKey;
  private final Font lambda$loadSystemFallbacks$4;
  private Supplier<Font> fontsSupplier;

  FontLoader() {
    this.fontLayoutEnginesByFontKey =
        new LinkedHashMap<FontLoader.FontKey, FontLayoutEngine>() {
          @Override
          protected boolean removeEldestEntry(Entry<FontLoader.FontKey, FontLayoutEngine> entry) {
            FontRenderer.ensureInitialized();
            if (this.size() <= 96) {
              return false;
            }
            entry.getValue().close();
            return true;
          }
        };
    this.lambda$loadSystemFallbacks$4 = new Font("SansSerif", 0, 1);
    this.load();
  }

  private void load() {
    Supplier supplier =
        () -> {
          return this.lambda$loadSystemFallbacks$4;
        };
    FontLoader fontLoader = this;
    String text = "SegoeProDisplay-Semibold.ttf";
    Supplier supplier2 = this.fontAsset(text, supplier);
    fontLoader = this;
    text = "semi_bold.otf";
    Supplier supplier3 = this.fontAsset(text, supplier2);
    fontLoader = this;
    text = "open-sans.bold.ttf";
    Supplier supplier4 = this.fontAsset(text, supplier2);
    fontLoader = this;
    text = "open-sans.semibold.ttf";
    Supplier supplier5 = this.fontAsset(text, supplier4);
    fontLoader = this;
    text = "bold.otf";
    Supplier supplier6 = this.fontAsset(text, supplier4);
    fontLoader = this;
    text = "medium.otf";
    Supplier supplier7 = this.fontAsset(text, supplier3);
    fontLoader = this;
    text = "ZenterSPDemo-Black.otf";
    Supplier supplier8 = this.fontAsset(text, supplier2);
    fontLoader = this;
    text = "icons.ttf";
    Supplier supplier9 = this.fontAsset(text, supplier2);
    fontLoader = this;
    text = "NotoSans-Regular.ttf";
    Supplier fontsSupplier2 = this.fontAsset(text, supplier2);
    fontLoader = this;
    text = "NotoSansSymbols-Regular.ttf";
    Supplier supplier10 = this.fontAsset(text, supplier2);
    fontLoader = this;
    text = "NotoSansSymbols2-Regular.ttf";
    Supplier supplier11 = this.fontAsset(text, supplier2);
    fontLoader = this;
    text = "NotoNaskhArabic-Regular.ttf";
    Supplier supplier12 = this.fontAsset(text, supplier2);
    this.fontsSupplier = fontsSupplier2;
    Supplier[] supplierArray =
        new Supplier[] {supplier9, supplier10, supplier11, supplier12, supplier2, fontsSupplier2};
    fontLoader = this;
    this.loadSystemFallbacks(supplierArray);
    Supplier supplier13 = this.fontAsset("jersey-m54.ttf", supplier2);
    fontLoader = this;
    text = "jersey-m54";
    this.isBlank(text, supplier13);
    Supplier supplier14 = this.fontAsset("one-slice.otf", supplier2);
    fontLoader = this;
    text = "one-slice";
    this.isBlank(text, supplier14);
    Supplier supplier15 = this.fontAsset("startup-silkscreen.ttf", supplier2);
    fontLoader = this;
    text = "startup-silkscreen";
    this.isBlank(text, supplier15);
    Supplier supplier16 = this.fontAsset("Inter-Medium.ttf", supplier2);
    fontLoader = this;
    text = "inter-medium";
    this.isBlank(text, supplier16);
    Supplier supplier17 = this.fontAsset("clean-inter.ttf", supplier2);
    fontLoader = this;
    text = "clean-inter";
    this.isBlank(text, supplier17);
    Supplier supplier18 = this.fontAsset("ubuntu.ttf", supplier2);
    fontLoader = this;
    text = "ubuntu";
    this.isBlank(text, supplier18);
    fontLoader = this;
    text = "default";
    this.isBlank(text, supplier2);
    fontLoader = this;
    text = "segoe";
    this.isBlank(text, supplier2);
    fontLoader = this;
    text = "segoe_semibold";
    this.isBlank(text, supplier2);
    fontLoader = this;
    text = "semi_bold";
    this.isBlank(text, supplier3);
    fontLoader = this;
    text = "semibold";
    this.isBlank(text, supplier3);
    fontLoader = this;
    text = "open_sans_bold";
    this.isBlank(text, supplier4);
    fontLoader = this;
    text = "opensans_bold";
    this.isBlank(text, supplier4);
    fontLoader = this;
    text = "open_sans_semibold";
    this.isBlank(text, supplier5);
    fontLoader = this;
    text = "opensans_semibold";
    this.isBlank(text, supplier5);
    fontLoader = this;
    text = "open_sans";
    this.isBlank(text, supplier5);
    fontLoader = this;
    text = "opensans";
    this.isBlank(text, supplier5);
    fontLoader = this;
    text = "bold";
    this.isBlank(text, supplier6);
    fontLoader = this;
    text = "bold_otf";
    this.isBlank(text, supplier6);
    fontLoader = this;
    text = "medium";
    this.isBlank(text, supplier7);
    fontLoader = this;
    text = "medium_otf";
    this.isBlank(text, supplier7);
    fontLoader = this;
    text = "zenter";
    this.isBlank(text, supplier8);
    fontLoader = this;
    text = "zenter_black";
    this.isBlank(text, supplier8);
    fontLoader = this;
    text = "noto";
    this.isBlank(text, fontsSupplier2);
    fontLoader = this;
    text = "noto_sans";
    this.isBlank(text, fontsSupplier2);
    fontLoader = this;
    text = "noto_symbols";
    this.isBlank(text, supplier10);
    fontLoader = this;
    text = "noto_symbols_1";
    this.isBlank(text, supplier10);
    fontLoader = this;
    text = "noto_symbols_2";
    this.isBlank(text, supplier11);
    fontLoader = this;
    text = "noto_symbols2";
    this.isBlank(text, supplier11);
    fontLoader = this;
    text = "noto_arabic";
    this.isBlank(text, supplier12);
    fontLoader = this;
    text = "arabic";
    this.isBlank(text, supplier12);
    fontLoader = this;
    text = "noto_cjk_sc";
    this.isBlank(text, fontsSupplier2);
    fontLoader = this;
    text = "noto_chinese";
    this.isBlank(text, fontsSupplier2);
    fontLoader = this;
    text = "chinese";
    this.isBlank(text, fontsSupplier2);
    fontLoader = this;
    text = "noto_cjk_kr";
    this.isBlank(text, fontsSupplier2);
    fontLoader = this;
    text = "noto_korean";
    this.isBlank(text, fontsSupplier2);
    fontLoader = this;
    text = "korean";
    this.isBlank(text, fontsSupplier2);
    fontLoader = this;
    text = "noto_cjk_jp";
    this.isBlank(text, fontsSupplier2);
    fontLoader = this;
    text = "noto_japanese";
    this.isBlank(text, fontsSupplier2);
    fontLoader = this;
    text = "japanese";
    this.isBlank(text, fontsSupplier2);
    fontLoader = this;
    text = "icons";
    this.isBlank(text, supplier9);
    fontLoader = this;
    text = "icon";
    this.isBlank(text, supplier9);
  }

  @Override
  public void close() {
    FontRenderer.ensureInitialized();
    for (FontLayoutEngine fontLayoutEngine : this.fontLayoutEnginesByFontKey.values()) {
      fontLayoutEngine.close();
    }
    this.fontLayoutEnginesByFontKey.clear();
    this.fontFallbackResolversByString.clear();
    this.fonts.clear();
    this.fontsByString.clear();
  }

  private void isBlank(String text, Supplier supplier) {
    var fontFallbackResolversByString2 = this.fontFallbackResolversByString;
    String text2 = isBlank(text);
    String text3 = isBlank(text);
    fontFallbackResolversByString2.put(
        text2, new FontFallbackResolver(text3, supplier, this.fonts, this::matchesCount));
  }

  FontFallbackResolver family(String text) {
    FontRenderer.ensureInitialized();
    FontFallbackResolver fontFallbackResolver =
        this.fontFallbackResolversByString.get(isBlank(text));
    if (fontFallbackResolver != null) {
      return fontFallbackResolver;
    }
    return this.fontFallbackResolversByString.get("default");
  }

  private Supplier fontAsset(String text, Supplier supplier) {
    Supplier supplier2 = supplier;
    String val$block = text;
    return () -> {
      return this.getResourceAsStream(val$block, supplier2);
    };
  }

  private Font getResourceAsStream(String text, Font font) {
    FontRenderer.ensureInitialized();
    try (InputStream inputStream =
        ProtectedResources.decode(
            FontLoader.class.getResourceAsStream("/assets/waterclient/fonts/" + text))) {
      if (inputStream == null) {
        ClientLog.logger.debug("[FontRenderer] Font asset not found, using fallback: {}", text);
        return font;
      } else {
        return Font.createFont(0, inputStream).deriveFont(0, 1.0F);
      }
    } catch (Exception failure) {
      ClientLog.logger.warn("[FontRenderer] Failed to load font asset: {}", text, failure);
      return font;
    }
  }

  private static boolean matchesCountWithCount(int intValue) {
    FontRenderer.ensureInitialized();
    return intValue >= 13312 && intValue <= 19903
        || intValue >= 19968 && intValue <= 40959
        || intValue >= 63744 && intValue <= 64255
        || intValue >= 131072 && intValue <= 195103;
  }

  private synchronized Font getResourceAsStream(String val$block, Supplier supplier) {
    FontRenderer.ensureInitialized();
    Font font = this.fontsByString.get(val$block);
    if (font != null) {
      return font;
    }
    Font font2 = (Font) supplier.get();
    Font resourceAsStream = this.getResourceAsStream(val$block, font2);
    this.fontsByString.put(val$block, resourceAsStream);
    return resourceAsStream;
  }

  private static boolean matchesCountForFontLoader(int intValue) {
    FontRenderer.ensureInitialized();
    return intValue >= 4352 && intValue <= 4607
        || intValue >= 12592 && intValue <= 12687
        || intValue >= 43360 && intValue <= 43391
        || intValue >= 44032 && intValue <= 55215;
  }

  private static boolean primaryMatchesCount(int intValue) {
    FontRenderer.ensureInitialized();
    return intValue >= 12352 && intValue <= 12543 || intValue >= 12784 && intValue <= 12799;
  }

  private Font lazyFont(String val$block) {
    Supplier supplier =
        () -> {
          FontRenderer.ensureInitialized();
          Font font;
          if (this.fontsSupplier != null) {
            font = this.fontsSupplier.get();
          } else {
            font = this.lambda$loadSystemFallbacks$4;
          }
          return font;
        };
    return this.getResourceAsStream(val$block, supplier);
  }

  FontLayoutEngine strike(String text, float floatValue) {
    String text2 = isBlank(text);
    FontFallbackResolver fontFallbackResolver = this.family(text2);
    float size2 = max(floatValue);
    FontLoader.FontKey fontKey = new FontLoader.FontKey(fontFallbackResolver.getString(), size2);
    return this.fontLayoutEnginesByFontKey.computeIfAbsent(
        fontKey, fontKey2 -> new FontLayoutEngine(fontFallbackResolver, size2));
  }

  private void applyFontLoader(Supplier supplier) {
    if (supplier != null) {
      this.fonts.add(supplier);
    }
  }

  private List matchesCount(int intValue) {
    FontRenderer.ensureInitialized();
    if (matchesCountForFontLoader(intValue)) {
      return Collections.singletonList(this.lazyFont("NotoSansCJKkr-Regular.otf"));
    } else {
      if (primaryMatchesCount(intValue)) {
        return Collections.singletonList(this.lazyFont("NotoSansCJKjp-Regular.otf"));
      } else {
        if (matchesCountWithCount(intValue)) {
          return Collections.singletonList(this.lazyFont("NotoSansCJKsc-Regular.otf"));
        } else {
          return List.of();
        }
      }
    }
  }

  private void loadSystemFallbacks(Supplier... supplierArray) {
    this.fonts.clear();
    int length = supplierArray.length;
    FontRenderer.ensureInitialized();
    for (int index = 0; index < length; index++) {
      Supplier supplier = supplierArray[index];
      this.applyFontLoader(supplier);
    }
    Supplier supplier2 =
        () -> {
          return this.lambda$loadSystemFallbacks$4;
        };
    this.applyFontLoader(supplier2);
  }

  private static float max(float floatValue) {
    return Math.max(1.0F, Math.min(512.0F, Math.round(floatValue * 4.0F) / 4.0F));
  }

  private static String isBlank(String text) {
    FontRenderer.ensureInitialized();
    return text != null && !text.isBlank()
        ? text.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_')
        : "default";
  }

  public record FontKey(String name, float size) {
    public String name() {
      return this.name;
    }

    public float size() {
      return this.size;
    }
  }
}
