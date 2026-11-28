package water.client.internal;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class MsdfFonts {
  private static final Map<String, String> STRINGS_BY_STRING = new HashMap<>();
  private static final Map<String, MsdfFontData> MSDF_FONT_DATAS_BY_STRING = new HashMap<>();
  private static final Map<String, Boolean> BOOLEAN_VALUES_BY_STRING = new HashMap<>();

  private MsdfFonts() {}

  public static void clear() {
    MSDF_FONT_DATAS_BY_STRING.clear();
    BOOLEAN_VALUES_BY_STRING.clear();
  }

  public static MsdfFontData isBlank(String text) {
    MsdfTextRenderer.ensureInitialized();
    String text2 = text != null && !text.isBlank() ? text.toLowerCase(Locale.ROOT) : "montserrat";
    MsdfFontData msdfFontData = MSDF_FONT_DATAS_BY_STRING.get(text2);
    if (msdfFontData != null) {
      return msdfFontData;
    } else if (Boolean.TRUE.equals(BOOLEAN_VALUES_BY_STRING.get(text2))) {
      return text2.equals("montserrat") ? null : isBlank("montserrat");
    } else {
      String text3 = STRINGS_BY_STRING.get(text2);
      if (text3 == null) {
        BOOLEAN_VALUES_BY_STRING.put(text2, true);
        return text2.equals("montserrat") ? null : isBlank("montserrat");
      } else {
        MsdfFontData asJsonObject = MsdfFontLoader.getAsJsonObject(text3);
        if (asJsonObject == null) {
          BOOLEAN_VALUES_BY_STRING.put(text2, true);
          return text2.equals("montserrat") ? null : isBlank("montserrat");
        } else {
          MSDF_FONT_DATAS_BY_STRING.put(text2, asJsonObject);
          return asJsonObject;
        }
      }
    }
  }

  private static void applyMsdfFonts(String text, String text2) {
    STRINGS_BY_STRING.put(text.toLowerCase(Locale.ROOT), text2);
  }

  static {
    String text = "montserrat";
    applyMsdfFonts(text, "fonts/monsterat/montserrat-regular");
    text = "montserrat-regular";
    applyMsdfFonts(text, "fonts/monsterat/montserrat-regular");
    text = "montserrat-medium";
    applyMsdfFonts(text, "fonts/monsterat/montserrat-medium");
    text = "montserrat-semibold";
    applyMsdfFonts(text, "fonts/monsterat/montserrat-semibold");
    text = "montserrat-bold";
    applyMsdfFonts(text, "fonts/monsterat/montserrat-bold");
    text = "icons";
    applyMsdfFonts(text, "fonts/icons/icons");
    text = "waterclient";
    applyMsdfFonts(text, "fonts/waterclient/waterclient");
    text = "event-icons";
    applyMsdfFonts(text, "fonts/event-icons/event-icons");
    text = "heart";
    applyMsdfFonts(text, "fonts/heart/heart");
    text = "mainmenu";
    applyMsdfFonts(text, "fonts/mainmenu/mainmenu");
    text = "sf";
    applyMsdfFonts(text, "fonts/sf-pro/sf-pro-regular");
    text = "sf-regular";
    applyMsdfFonts(text, "fonts/sf-pro/sf-pro-regular");
    text = "sf-medium";
    applyMsdfFonts(text, "fonts/sf-pro/sf-pro-medium");
    text = "small-pixel";
    applyMsdfFonts(text, "fonts/smallpixel/small-pixel");
  }
}
