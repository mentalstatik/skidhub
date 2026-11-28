package water.client.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.gui.DrawContext;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class SharedGuiRenderer {
  private static final LegacyCategory[] LEGACY_CATEGORY_ARRAY;
  private static final LegacyCategory[] LEGACY_CATEGORY_ARRAYLegacyCategoryArray =
      new LegacyCategory[] {LegacyCategory.THEMES};
  private static final String[] STRING_ARRAY = new String[] {"Events", "Mines"};
  private static final String[] STRING_ARRAYStringArray = new String[] {"b", "m"};
  private static final Map<String, List<String>> STRINGS_BY_STRING = new HashMap<>();
  private static final Map<String, Float> FLOAT_VALUES_BY_STRING = new HashMap<>();
  private static final Map<String, List<LegacyModule>> LEGACY_MODULES_BY_STRING = new HashMap<>();
  private static final Map<String, SmoothStepAnimation> SMOOTH_STEP_ANIMATIONS_BY_STRING =
      new HashMap<>();
  private static final Map<String, SmoothStepAnimation> SMOOTH_STEP_ANIMATIONS_BY_STRINGMap =
      new HashMap<>();
  private static final Map<String, List<SettingWidget>> SETTING_WIDGETS_BY_STRING = new HashMap<>();
  private static long timestamp;

  private SharedGuiRenderer() {}

  public static void has() {
    WorldGuiRenderer.ensureInitialized();
    JsonObject jsonObject = new JsonObject();
    float floatValue =
        jsonObject.has("width") ? Math.max(1.0F, jsonObject.get("width").getAsFloat()) : 1160.0F;
    float floatValue2 =
        jsonObject.has("height") ? Math.max(1.0F, jsonObject.get("height").getAsFloat()) : 600.0F;
    float floatValue3 = 1160.0F / floatValue;
    float floatValue4 = 600.0F / floatValue2;
    float width2 =
        (jsonObject.has("panelWidth") ? jsonObject.get("panelWidth").getAsFloat() : 210.0F)
            * floatValue3;
    JsonObject jsonObject2 =
        jsonObject.has("modules") ? jsonObject.getAsJsonObject("modules") : new JsonObject();
    String[] textArray = new String[] {"COMBAT", "RENDER", "BASEFINDING", "MISC", "CLIENT"};
    String[] textArray2 = new String[] {"Combat", "Render", "Base Hunting", "Misc", "Client"};
    int intValue = getRGB(232, 198, 0, 255.0F);
    int intValue2 = getRGB(245, 245, 247, 245.0F);
    int intValue3 = getRGB(174, 174, 178, 255.0F);
    float floatValue5 =
        (jsonObject.has("headingHeight") ? jsonObject.get("headingHeight").getAsFloat() : 40.0F)
            * floatValue4;
    float floatValue6 =
        (jsonObject.has("rowHeight") ? jsonObject.get("rowHeight").getAsFloat() : 29.0F)
            * floatValue4;
    float floatValue7 =
        (jsonObject.has("columnHeight") ? jsonObject.get("columnHeight").getAsFloat() : 720.0F)
            * floatValue4;
    boolean flag =
        !jsonObject.has("categoryIcons") || jsonObject.get("categoryIcons").getAsBoolean();
    String[] textArray3 = new String[] {"combat", "render", "base_hunting", "misc", "client"};
    for (int index = 0; index < textArray.length; index++) {
      JsonObject jsonObject3 =
          jsonObject.has(textArray[index]) ? jsonObject.getAsJsonObject(textArray[index]) : null;
      float x =
          jsonObject3 != null && jsonObject3.has("x")
              ? jsonObject3.get("x").getAsFloat() * floatValue3
              : 20.0F + index * (width2 + 12.0F);
      float y =
          jsonObject3 != null && jsonObject3.has("y")
              ? jsonObject3.get("y").getAsFloat() * floatValue4
              : 30.0F;
      boolean flag2 =
          jsonObject3 != null
              && jsonObject3.has("collapsed")
              && jsonObject3.get("collapsed").getAsBoolean();
      JsonArray jsonArray =
          jsonObject2.has(textArray[index])
              ? jsonObject2.getAsJsonArray(textArray[index])
              : new JsonArray();
      float floatValue8 = Math.max(0.0F, 600.0F - y - floatValue5 - 46.0F * floatValue4);
      float floatValue9 =
          Math.min(
              jsonArray.size() * floatValue6 + 6.0F * floatValue4,
              Math.min(floatValue7 - floatValue5, floatValue8));
      Render2D.applyRender2DWithAmountAmountAmount(
          x,
          y,
          width2,
          (floatValue5 + (flag2 ? 0.0F : floatValue9)),
          14.0F,
          getRGB(5, 7, 10, 235.0F));
      float floatValue10 = Math.max(12.0F * floatValue4, Math.min(30.0F * floatValue4, 7.7000003F));
      float floatValue11 = x + floatValue10 + 6.0F * floatValue4;
      if (flag) {
        float floatValue12 = 16.0F * floatValue4;
        Render2D.enqueue(
            "water:textures/gui/categories/" + textArray3[index] + ".png",
            x + floatValue10,
            y + (floatValue5 - floatValue12) / 2.0F,
            floatValue12,
            floatValue12,
            0.0F,
            intValue);
        floatValue11 = x + floatValue10 + 26.0F * floatValue4;
      }
      FontFamily.MONTSERRAT_SEMIBOLD.draw(
          textArray2[index],
          floatValue11,
          y + floatValue5 / 2.0F - 4.0F * floatValue4,
          10.0F * floatValue4,
          intValue2);
      Render2D.applyRender2DWithAmountAmountAmount(
          x + floatValue10,
          y + floatValue5 - 1.0F * floatValue4,
          width2 - floatValue10 * 2.0F,
          0.65F,
          getRGB(255, 255, 255, 23.0F));
      FontFamily.MONTSERRAT_MEDIUM.draw(
          "⌄",
          x + width2 - 22.0F * floatValue4,
          y + floatValue5 / 2.0F - 5.0F * floatValue4,
          10.0F * floatValue4,
          intValue3);
      if (!flag2) {
        float floatValue13 = y + floatValue5 + 3.0F * floatValue4;
        for (JsonElement jsonElement : jsonArray) {
          if (floatValue13 + floatValue6 > (y + floatValue5 + floatValue9 - 3.0F * floatValue4)) {
            break;
          }
          JsonObject asJsonObject = jsonElement.getAsJsonObject();
          String asString = asJsonObject.get("name").getAsString();
          boolean flag3 = asJsonObject.has("enabled") && asJsonObject.get("enabled").getAsBoolean();
          if (flag3) {
            Render2D.applyRender2DWithAmountAmountAmount(
                x + 9.0F * floatValue4,
                floatValue13 + 2.0F * floatValue4,
                width2 - 18.0F * floatValue4,
                floatValue6 - 4.0F * floatValue4,
                Math.min(12.0F * floatValue4, (floatValue6 - 4.0F * floatValue4) / 2.0F),
                intValue);
          }
          FontFamily.MONTSERRAT_MEDIUM.draw(
              asString,
              x + 18.0F * floatValue4,
              floatValue13 + floatValue6 / 2.0F - 3.5F * floatValue4,
              8.0F * floatValue4,
              flag3 ? intValue2 : intValue3);
          floatValue13 += floatValue6;
        }
      }
    }
  }

  private static float max(float floatValue, float rainGradient, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  private static LegacyModule isBlank(String headAccessory) {
    WorldGuiRenderer.ensureInitialized();
    if (headAccessory != null && !headAccessory.isBlank()) {
      for (LegacyModule legacyModule : LegacyModuleManager.getINSTANCE().unmodifiableList()) {
        if (legacyModule.getString().equalsIgnoreCase(headAccessory)) {
          return legacyModule;
        }
      }
      return null;
    } else {
      return null;
    }
  }

  private static int getRGB(
      int intValue, int intValue2, int intValue3, int intValue4, float floatValue) {
    WorldGuiRenderer.ensureInitialized();
    int intValue5 = Math.max(0, Math.min(255, Math.round(intValue4 * floatValue)));
    return intValue5 <= 0 ? 0 : new Color(intValue, intValue2, intValue3, intValue5).getRGB();
  }

  private static void draw() {
    GifLoader.draw(321.0F, 207.0F, 60.0F, 60.0F, 8.0F, "waterclient:gif/kity.gif", 0.0F);
    float floatValue = FontFamily.MONTSERRAT_MEDIUM.width("Open a category to start", 6.0F);
    FontFamily.MONTSERRAT_MEDIUM.draw(
        "Open a category to start",
        197.0F + (308.0F - floatValue) * 0.5F,
        275.0F,
        6.0F,
        getRGB(255, 255, 255, 100, 0.0F));
  }

  private static float max(ThemePaletteState themePaletteState) {
    return Math.max(
        0.0F, Math.min(themePaletteState.cornerRadius() + 6.0F, Math.min(430.0F, 290.0F) * 0.5F));
  }

  public static void applySharedGuiRenderer(
      DrawContext drawContext, SharedGuiInput sharedGuiInput, int paletteSlot) {
    getAmount(drawContext, sharedGuiInput, paletteSlot, 0);
  }

  public static void getAmount(
      DrawContext drawContext, SharedGuiInput sharedGuiInput, int paletteSlot, int intValue) {
    getAmountForLEGACY_MODULES_BY_STRING(drawContext, sharedGuiInput, paletteSlot, intValue);
  }

  public static void getAmountForLEGACY_MODULES_BY_STRING(
      DrawContext drawContext, SharedGuiInput sharedGuiInput, int paletteSlot, int intValue) {
    WorldGuiRenderer.ensureInitialized();
    if (intValue == 2) {
      SharedPlayerGuiState sharedPlayerGuiState = sharedGuiInput.getSharedPlayerGuiState();
      sharedGuiInput.secondaryInitialize();
      if (sharedGuiInput.tertiaryGetAmount() * 1.0F > 0.01F) {
        ThemePaletteState themePaletteState = sharedGuiInput.getThemePaletteState();
        getRGB(drawContext, sharedGuiInput, themePaletteState, paletteSlot);
      }
    } else {
      SharedPlayerGuiState sharedPlayerGuiState2 = sharedGuiInput.getSharedPlayerGuiState();
      ThemePaletteState themePaletteState4 = sharedGuiInput.getThemePaletteState();
      sharedGuiInput.secondaryInitialize();
      if (!(sharedGuiInput.tertiaryGetAmount() * 1.0F <= 0.01F)) {
        long longValue = System.currentTimeMillis();
        if (longValue >= timestamp) {
          LEGACY_MODULES_BY_STRING.clear();
          timestamp = (longValue + 3000L);
        }
        getRGB(sharedPlayerGuiState2, themePaletteState4);
        applySharedGuiRenderer(themePaletteState4, paletteSlot);
        LegacyModulePanel.getRGB(85.0F, 107.0F, 110.0F, 280.0F, 12.0F, 0.0F, 0.0F, 12.0F, 1.0F);
        LegacyModulePanel.getRGB(197.0F, 107.0F, 308.0F, 280.0F, 0.0F, 12.0F, 12.0F, 0.0F, 1.0F);
        getRGB(sharedGuiInput, themePaletteState4);
        LegacyCategory legacyCategoryForVISUALS = sharedGuiInput.getLegacyCategoryForVISUALS();
        boolean flag =
            legacyCategoryForVISUALS != null
                && legacyCategoryForVISUALS != LegacyCategory.THEMES
                && legacyCategoryForVISUALS != LegacyCategory.EVENTS;
        sharedGuiInput.senaryGetAmount();
        if (flag && true) {
          String text = sharedPlayerGuiState2.search();
          List list = getByCategory(legacyCategoryForVISUALS, text);
          getRGB(drawContext, sharedGuiInput, sharedPlayerGuiState2, themePaletteState4, list);
          if (list.isEmpty()
              && sharedPlayerGuiState2.search() != null
              && !sharedPlayerGuiState2.search().isBlank()) {
            getRGB();
          }
        }
        if (legacyCategoryForVISUALS == LegacyCategory.THEMES && true) {
          getMatrices(drawContext, sharedGuiInput, sharedPlayerGuiState2, themePaletteState4);
        }
        if (legacyCategoryForVISUALS == LegacyCategory.EVENTS && true) {
          getAmount(drawContext, sharedGuiInput, sharedPlayerGuiState2, themePaletteState4);
        }
        sharedGuiInput.nonaryGetAmount();
        if (flag && true) {
          draw(drawContext, sharedPlayerGuiState2, themePaletteState4);
        }
        sharedGuiInput.denaryGetAmount();
        if (legacyCategoryForVISUALS == null
            && sharedGuiInput.getLegacyCategory() == null
            && false) {
          draw();
        }
        if (intValue == 0) {
          getRGB(drawContext, sharedGuiInput, themePaletteState4, paletteSlot);
        }
      }
    }
  }

  private static int getRGB(int intValue, int intValue2, int intValue3, float floatValue) {
    WorldGuiRenderer.ensureInitialized();
    int intValue4 = Math.max(0, Math.min(255, (int) floatValue));
    return intValue4 <= 0 ? 0 : new Color(intValue, intValue2, intValue3, intValue4).getRGB();
  }

  private static SmoothStepAnimation getAnimation() {
    SmoothStepAnimation smoothStepAnimation =
        (SmoothStepAnimation) new SmoothStepAnimation().setCount(220).getAnimation();
    smoothStepAnimation.applyAnimation(AnimationDirection.BACKWARDS);
    smoothStepAnimation.animationTimer.setUpdatedAtMillis(System.currentTimeMillis() - 10000L);
    return smoothStepAnimation;
  }

  private static char computeCharacter(LegacyCategory legacyCategory) {
    if (legacyCategory == null) {
      return 'p';
    }
    char character;
    switch (legacyCategory) {
      case COMBAT:
        character = 'a';
        break;
      case VISUALS:
        character = 'r';
        break;
      case DISPLAY:
        character = 'j';
        break;
      case UTILS:
        character = 'i';
        break;
      case DONUT:
        character = 'd';
        break;
      case EVENTS:
        character = 'B';
        break;
      case THEMES:
        character = 'p';
        break;
      default:
        throw new MatchException(null, null);
    }
    return character;
  }

  private static int max(float floatValue) {
    return Math.max(0, Math.min(255, Math.round(floatValue)));
  }

  private static List getAppend(LegacyModule legacyModule) {
    String text = legacyModule.getString() + "|" + 146;
    WorldGuiRenderer.ensureInitialized();
    var list = STRINGS_BY_STRING.get(text);
    if (list != null) {
      return list;
    }
    String text2 = legacyModule.getPrimaryString() != null ? legacyModule.getPrimaryString() : "";
    ArrayList arrayList = new ArrayList();
    if (!text2.isEmpty()) {
      StringBuilder builder = new StringBuilder();
      for (String text3 : text2.split(" ")) {
        String elementCodec = builder.length() > 0 ? builder + " " + text3 : text3;
        if (FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 6.0F) > 126.5F
            && builder.length() > 0) {
          arrayList.add(builder.toString());
          builder = new StringBuilder(text3);
        } else {
          if (builder.length() > 0) {
            builder.append(' ');
          }
          builder.append(text3);
        }
      }
      if (builder.length() > 0) {
        arrayList.add(builder.toString());
      }
    }
    STRINGS_BY_STRING.put(text, arrayList);
    return arrayList;
  }

  private static List getByCategory(LegacyCategory legacyCategory, String text) {
    WorldGuiRenderer.ensureInitialized();
    String text2;
    String text3 =
        (legacyCategory == null ? "" : legacyCategory.name())
            + "|"
            + (text2 = text == null ? "" : text.trim().toLowerCase(Locale.ROOT));
    var list = LEGACY_MODULES_BY_STRING.get(text3);
    if (list != null) {
      return list;
    }
    ArrayList arrayList = new ArrayList();
    var currentServerEntry = ServerModulePolicy.getCurrentServerEntry();
    if (text2.isEmpty()) {
      if (legacyCategory != null) {
        for (LegacyModule legacyModule :
            LegacyModuleManager.getINSTANCE().getByCategory(legacyCategory)) {
          if (!ServerModulePolicy.canClass(legacyModule, currentServerEntry)) {
            arrayList.add(legacyModule);
          }
        }
      }
    } else {
      String text5 = getAppend(text2);
      String text6 = text2.replace(" ", "");
      String text7 = text5.replace(" ", "");
      for (LegacyModule legacyModule2 : LegacyModuleManager.getINSTANCE().unmodifiableList()) {
        if (!ServerModulePolicy.canClass(legacyModule2, currentServerEntry)) {
          String text8 = legacyModule2.getString().toLowerCase(Locale.ROOT);
          String text9 = text8.replace(" ", "");
          if (text8.contains(text2)
              || text8.contains(text5)
              || text9.contains(text6)
              || text9.contains(text7)) {
            arrayList.add(legacyModule2);
          }
        }
      }
    }
    if (LEGACY_MODULES_BY_STRING.size() > 32) {
      LEGACY_MODULES_BY_STRING.clear();
    }
    LEGACY_MODULES_BY_STRING.put(text3, arrayList);
    return arrayList;
  }

  static boolean matchesLegacyCategory(LegacyCategory legacyCategory) {
    WorldGuiRenderer.ensureInitialized();
    if (legacyCategory == null) {
      return false;
    }
    for (LegacyCategory legacyCategory2 : LEGACY_CATEGORY_ARRAY) {
      if (legacyCategory2 == legacyCategory) {
        return true;
      }
    }
    return false;
  }

  private static void getRGB() {
    float floatValue = FontFamily.MONTSERRAT_MEDIUM.width("Ничего не найдено", 6.5F);
    FontFamily.MONTSERRAT_MEDIUM.draw(
        "Ничего не найдено",
        197.0F + (308.0F - floatValue) * 0.5F,
        259.0F,
        6.5F,
        getRGB(255, 255, 255, 110, 1.0F));
  }

  private static String getAppend(String text) {
    StringBuilder builder = new StringBuilder(text.length());
    WorldGuiRenderer.ensureInitialized();
    for (int index = 0; index < text.length(); index++) {
      char character = text.charAt(index);
      int intValue = "йцукенгшщзхъфывапролджэячсмитьбюё".indexOf(character);
      builder.append(
          intValue >= 0 ? "qwertyuiop[]asdfghjkl;'zxcvbnm,.`".charAt(intValue) : character);
    }
    return builder.toString();
  }

  static void pruneIdentities(Set<String> set) {
    Set set2 = SMOOTH_STEP_ANIMATIONS_BY_STRING.keySet();
    var set3 = set;
    set2.removeIf(
        value -> {
          WorldGuiRenderer.ensureInitialized();
          int intValue = ((java.lang.String) value).lastIndexOf(124);
          return intValue <= 0 || !set3.contains(((java.lang.String) value).substring(0, intValue));
        });
    set2 = SMOOTH_STEP_ANIMATIONS_BY_STRINGMap.keySet();
    var set4 = set;
    set2.removeIf(
        value2 -> {
          WorldGuiRenderer.ensureInitialized();
          int intValue2 = ((java.lang.String) value2).lastIndexOf(124);
          return intValue2 <= 0
              || !set4.contains(((java.lang.String) value2).substring(0, intValue2));
        });
  }

  private static float getAppendForFLOAT_VALUES_BY_STRING(LegacyModule legacyModule) {
    String text = legacyModule.getString() + "|" + 146;
    WorldGuiRenderer.ensureInitialized();
    Float floatValue = FLOAT_VALUES_BY_STRING.get(text);
    if (floatValue != null) {
      return floatValue;
    }
    List list = getAppend(legacyModule);
    float floatValue2 = list.isEmpty() ? 22.0F : 19.0F + list.size() * 7.0F + 7.0F;
    FLOAT_VALUES_BY_STRING.put(text, floatValue2);
    return floatValue2;
  }

  private static float getAppend(List list) {
    float floatValue = 0.0F;
    float floatValue2 = 0.0F;
    WorldGuiRenderer.ensureInitialized();
    for (int index = 0; index < list.size(); index++) {
      LegacyModule legacyModule = (LegacyModule) list.get(index);
      float floatValue3 = getAppendForFLOAT_VALUES_BY_STRING(legacyModule) + 5.0F;
      if ((index & 1) == 0) {
        floatValue += floatValue3;
      } else {
        floatValue2 += floatValue3;
      }
    }
    float floatValue4 = Math.max(floatValue, floatValue2);
    if (floatValue4 > 0.0F) {
      floatValue4 -= 5.0F;
    }
    return 10.0F + floatValue4;
  }

  private static float min(float floatValue, float floatValue2, float floatValue3) {
    float floatValue4 = (floatValue - floatValue2) / 4.0F;
    float floatValue5 = max(floatValue4, 0.0F, 1.0F);
    float floatValue6 = (floatValue3 - floatValue) / 4.0F;
    return Math.min(floatValue5, max(floatValue6, 0.0F, 1.0F));
  }

  private static boolean computeHashCode(SharedSettingState sharedSettingState) {
    String text = sharedSettingState.type();
    WorldGuiRenderer.ensureInitialized();
    boolean flag;
    switch (text) {
      case "c":
        flag = true;
        break;
      case "m":
      case "n":
        flag = !sharedSettingState.options().isEmpty();
        break;
      default:
        flag = false;
    }
    return flag;
  }

  private static float computeAmount(SharedSettingState sharedSettingState, int intValue) {
    int intValue2 = 0;
    WorldGuiRenderer.ensureInitialized();
    for (int index = 0; index < intValue; index++) {
      if ((sharedSettingState.selectedMask() & 1 << index) != 0) {
        intValue2 = index;
        break;
      }
    }
    int intValue3 = Math.max(0, intValue - 7);
    int intValue4 = Math.max(0, Math.min(intValue2 - 3, intValue3));
    return intValue4 * 12.0F;
  }

  private static int computeCount(int intValue, int intValue2, float floatValue) {
    WorldGuiRenderer.ensureInitialized();
    floatValue = floatValue < 0.0F ? 0.0F : (floatValue > 1.0F ? 1.0F : floatValue);
    int intValue3 =
        Math.round(
            (intValue >> 16 & 0xFF)
                + ((intValue2 >> 16 & 0xFF) - (intValue >> 16 & 0xFF)) * floatValue);
    int intValue4 =
        Math.round(
            (intValue >> 8 & 0xFF)
                + ((intValue2 >> 8 & 0xFF) - (intValue >> 8 & 0xFF)) * floatValue);
    int intValue5 =
        Math.round((intValue & 0xFF) + ((intValue2 & 0xFF) - (intValue & 0xFF)) * floatValue);
    return intValue3 << 16 | intValue4 << 8 | intValue5;
  }

  private static String getString(KeyBind keyBind) {
    WorldGuiRenderer.ensureInitialized();
    String string = keyBind.computeString();
    return string != null && !string.isEmpty() ? string : "?";
  }

  private static void getRGB(
      SharedPlayerGuiState sharedPlayerGuiState, ThemePaletteState themePaletteState) {
    String elementCodec = sharedPlayerGuiState.minecraftUsername();
    float floatValue = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 7.5F);
    float floatValue2 = FontFamily.WATERCLIENT.msdfWidth("x", 8.0F);
    float floatValue3 = 80.0F + (430.0F - (floatValue2 + 4.0F + floatValue)) * 0.5F;
    Render2D.applyRender2DWithAmountAmountAmount(
        floatValue3 - 7.0F,
        81.0F,
        (floatValue2 + 4.0F + floatValue) + 14.0F,
        14.0F,
        7.0F,
        getRGB(0, 0, 0, 130, 1.0F));
    applyRender2D(themePaletteState, "waterclient", "x", floatValue3, 84.5F, 8.0F, 235.0F, 0.1F);
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec,
        floatValue3 + floatValue2 + 4.0F,
        84.0F,
        7.5F,
        getRGB(255, 255, 255, 235, 1.0F));
  }

  private static void getRGB(
      DrawContext drawContext,
      SharedGuiInput sharedGuiInput,
      ThemePaletteState themePaletteState,
      int paletteSlot) {
    WorldGuiRenderer.ensureInitialized();
    SharedGuiRenderer.PopupLayout popupLayout = getAmount(sharedGuiInput);
    if (popupLayout != null) {
      float alpha = 1.0F * popupLayout.t();
      var list = popupLayout.rows();
      var list2 = popupLayout.widgets();
      float floatValue = popupLayout.contentH();
      float width2 = popupLayout.width();
      float floatValue2 = popupLayout.bodyViewH();
      float height2 = popupLayout.height();
      float x = popupLayout.px();
      float y = popupLayout.py();
      SharedGuiCompositor.createNewRootLayerWithDrawContext(drawContext);
      ThemePaletteState themePaletteState2 = themePaletteState;
      getGlowRenderer(themePaletteState, x, y, width2, height2, 8.0F, alpha);
      themePaletteState2 = themePaletteState;
      applySharedGuiRenderer(themePaletteState, paletteSlot, x, y, width2, height2, 8.0F, alpha);
      Render2D.applyRender2D(
          x, y, width2, height2, 8.0F, 0.6F, getRGB(255, 255, 255, (24.0F * alpha)));
      float floatValue3 = Math.max(0.0F, floatValue - floatValue2);
      float amountAndPopupScroll = sharedGuiInput.getAmountAndPopupScroll();
      float floatValue4 = max(amountAndPopupScroll, 0.0F, floatValue3);
      float floatValue5 = y + 7.0F;
      Render2D.getMatrices(drawContext, x, floatValue5, width2, floatValue2);
      float floatValue6 = floatValue5 - floatValue4;
      if (!list.isEmpty()) {
        for (SharedSettingState sharedSettingState :
            (java.lang.Iterable<SharedSettingState>) (java.lang.Iterable<?>) list) {
          float floatValue7 = computeHashCodeWithSharedSettingState(sharedSettingState);
          if (floatValue6 + floatValue7 >= floatValue5 - 6.0F
              && floatValue6 <= floatValue5 + floatValue2 + 6.0F) {
            themePaletteState2 = themePaletteState;
            computeHashCode(
                themePaletteState,
                sharedSettingState,
                (x + 5.0F),
                floatValue6,
                (width2 - 10.0F),
                alpha);
          }
          floatValue6 += floatValue7 + 4.0F;
        }
      } else {
        for (SettingWidget settingWidget :
            (java.lang.Iterable<SettingWidget>) (java.lang.Iterable<?>) list2) {
          if (settingWidget.isVisible()) {
            float floatValue9 = settingWidget.height();
            if (floatValue6 + floatValue9 >= floatValue5 - 6.0F
                && floatValue6 <= floatValue5 + floatValue2 + 6.0F) {
              FontFamily MONTSERRAT_MEDIUM = FontFamily.MONTSERRAT_MEDIUM;
              String elementCodec = settingWidget.name();
              float floatValue10 = x + 5.0F + 6.0F;
              float floatValue11 = floatValue6 + 5.0F;
              MONTSERRAT_MEDIUM.draw(
                  elementCodec,
                  floatValue10,
                  floatValue11,
                  6.5F,
                  getRGB(255, 255, 255, (200.0F * alpha)));
              float y2 = floatValue6 + 6.0F;
              Render2D.applyRender2DWithAmountAmountAmount(
                  (x + width2 - 5.0F - 4.0F - 19.1F - 6.0F),
                  y2,
                  30.0F,
                  4.0F,
                  2.0F,
                  getRGB(255, 255, 255, (26.0F * alpha)));
              floatValue10 = floatValue6 + 6.0F;
              themePaletteState2 = themePaletteState;
              applyRender2D(
                  themePaletteState,
                  (x + width2 - 5.0F - 4.0F - 19.1F - 6.0F),
                  floatValue10,
                  17.0F,
                  4.0F,
                  2.0F,
                  (140.0F * alpha));
            }
            floatValue6 += floatValue9 + 4.0F;
          }
        }
      }
      Render2D.disableScissor(drawContext);
      if (floatValue > floatValue2 + 0.5F) {
        float height3 = Math.max(12.0F, floatValue2 * (floatValue2 / floatValue));
        float y4 = floatValue5 + (floatValue2 - height3) * (floatValue4 / floatValue3);
        Render2D.applyRender2DWithAmountAmountAmount(
            (x + width2 - 4.5F),
            floatValue5,
            1.5F,
            floatValue2,
            0.75F,
            getRGB(255, 255, 255, (20.0F * alpha)));
        themePaletteState2 = themePaletteState;
        applyRender2DWithThemePaletteStateAmountAmount(
            themePaletteState, (x + width2 - 4.5F), y4, 1.5F, height3, 0.75F, (160.0F * alpha));
      }
      if (!list.isEmpty()) {
        float floatValue12 = floatValue5 - floatValue4;
        boolean flag = false;
        for (SharedSettingState sharedSettingState2 :
            (java.lang.Iterable<SharedSettingState>) (java.lang.Iterable<?>) list) {
          if (sharedSettingState2.open()) {
            if (computeHashCode(sharedSettingState2)) {
              if (!flag) {
                SharedGuiCompositor.createNewRootLayerWithDrawContext(drawContext);
                flag = true;
              }
              themePaletteState2 = themePaletteState;
              getRGB(
                  themePaletteState,
                  paletteSlot,
                  sharedSettingState2,
                  (x + 5.0F),
                  floatValue12,
                  (width2 - 10.0F),
                  alpha);
            }
          }
          floatValue12 += computeHashCodeWithSharedSettingState(sharedSettingState2) + 4.0F;
        }
      }
    }
  }

  private static void getRGB(
      ThemePaletteState themePaletteState,
      SharedSettingState sharedSettingState,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    LegacyModulePanel.getRGB(
        sharedSettingState.name(),
        floatValue,
        floatValue2,
        (floatValue + floatValue3 - 19.1F - 4.0F) - (floatValue + 6.0F) - 4.0F,
        floatValue4);
    float floatValue5 = sharedSettingState.fraction();
    float floatValue6 = max(floatValue5, 0.0F, 1.0F);
    getRGB(
        themePaletteState,
        (floatValue + floatValue3 - 19.1F - 4.0F),
        (floatValue2 + 2.8000002F),
        19.1F,
        10.4F,
        floatValue6,
        floatValue4);
  }

  private static float[] computeHashCode(
      SharedSettingState sharedSettingState,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    String text = sharedSettingState.type();
    WorldGuiRenderer.ensureInitialized();
    switch (text) {
      case "c":
        return new float[] {
          floatValue + floatValue3 - 82.0F - 4.0F, floatValue2 + 16.0F + 1.0F, 82.0F, 78.0F
        };
      case "m":
      case "n":
        List list = sharedSettingState.options();
        if (list.isEmpty()) {
          return null;
        }
        boolean flag = "m".equals(sharedSettingState.type());
        float floatValue4 = 0.0F;
        for (String elementCodec : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
          floatValue4 =
              Math.max(floatValue4, FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 5.5F));
        }
        boolean flag2 = flag && list.size() > 7;
        float floatValue5 =
            flag ? floatValue4 + 16.0F + (flag2 ? 5.0F : 0.0F) : floatValue4 + 20.0F;
        int intValue = flag ? Math.min(list.size(), 7) : list.size();
        float floatValue6 = intValue * 12.0F + 6.0F;
        return new float[] {
          floatValue + floatValue3 - floatValue5 - 4.0F,
          floatValue2 + 16.0F + 1.0F,
          floatValue5,
          floatValue6
        };
      default:
        return null;
    }
  }

  private static void getRGBForMONTSERRAT_MEDIUM(
      ThemePaletteState themePaletteState,
      SharedSettingState sharedSettingState,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    WorldGuiRenderer.ensureInitialized();
    float x = floatValue + floatValue3 - 92.0F - 4.0F;
    LegacyModulePanel.getRGB(
        sharedSettingState.name(),
        floatValue,
        floatValue2,
        x - (floatValue + 6.0F) - 4.0F,
        floatValue4);
    Render2D.applyRender2DWithAmountAmountAmount(
        x, (floatValue2 + 2.0F), 92.0F, 12.0F, 3.0F, getRGB(0, 0, 0, (60.0F * floatValue4)));
    String elementCodec = sharedSettingState.value();
    while (elementCodec.length() > 1
        && FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 6.0F) > 82.0F) {
      elementCodec = elementCodec.substring(1);
    }
    int intValue;
    if (sharedSettingState.fraction() > 0.5F) {
      intValue = themePaletteState.accentSoft(220.0F * floatValue4);
    } else {
      intValue = getRGB(255, 255, 255, (110.0F * floatValue4));
    }
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec, x + 5.0F, (floatValue2 + 2.0F) + 2.5F, 6.0F, intValue);
  }

  private static void getAmount(
      DrawContext drawContext,
      SharedGuiInput sharedGuiInput,
      SharedPlayerGuiState sharedPlayerGuiState,
      ThemePaletteState themePaletteState) {
    WorldGuiRenderer.ensureInitialized();
    boolean flag = sharedPlayerGuiState.eventsSub() == 1;
    List list = flag ? List.of() : getHolyWorldEventSnapshot();
    List list2 = flag ? getHolyWorldMineSnapshot() : List.of();
    int intValue = flag ? list2.size() : list.size();
    if (intValue == 0) {
      getRGB(flag);
    } else {
      float floatValue = Math.max(0.0F, (intValue * 34.0F - 3.0F) - 280.0F + 18.0F);
      float amountAndEventsScroll = sharedGuiInput.getAmountAndEventsScroll();
      float floatValue2 = max(amountAndEventsScroll, 0.0F, floatValue);
      sharedGuiInput.senaryGetAmount();
      Render2D.getMatrices(drawContext, 197.0F, 107.0F, 308.0F, 280.0F);
      GuiRenderTransform.capture(drawContext, 197.0F, 107.0F, 308.0F, 280.0F, 12.0F);
      for (int index = 0; index < intValue; index++) {
        float floatValue3 = 112.0F + index * 34.0F - floatValue2 + 0.0F;
        if (!(floatValue3 + 31.0F < 102.0F)
            && !(floatValue3 > 392.0F)
            && !(sharedGuiInput.getContentAlpha() < 0.001F)) {
          float floatValue4 = Math.min(1.0F, 1.6666666F);
          if (flag) {
            HolyWorldMine holyWorldMine = (HolyWorldMine) list2.get(index);
            getRGB(
                themePaletteState,
                holyWorldMine,
                (floatValue3 + (1.0F - floatValue4) * 6.0F),
                (1.0F * floatValue4 * floatValue4));
          } else {
            HolyWorldEvent holyWorldEvent = (HolyWorldEvent) list.get(index);
            getRGB(
                themePaletteState,
                holyWorldEvent,
                (floatValue3 + (1.0F - floatValue4) * 6.0F),
                (1.0F * floatValue4 * floatValue4));
          }
        }
      }
      sharedGuiInput.primaryInitialize();
      GuiRenderTransform.reset();
      Render2D.disableScissor(drawContext);
      if (floatValue > 0.5F) {
        float floatValue5 = LegacyModulePanel.min(308.0F, 280.0F);
        float floatValue6 =
            Math.max(0.0F, LegacyModulePanel.computeAmount(floatValue5) + 1.5F - 3.0F);
        float height2 = 274.0F - floatValue6 * 2.0F;
        float height3 = Math.max(12.0F, height2 * (280.0F / ((intValue * 34.0F - 3.0F) + 18.0F)));
        float y = (110.0F + floatValue6) + (height2 - height3) * (floatValue2 / floatValue);
        Render2D.applyRender2DWithAmountAmountAmount(
            502.5F, (110.0F + floatValue6), 1.5F, height2, 0.75F, getRGB(255, 255, 255, 20.0F));
        applyRender2DWithThemePaletteStateAmountAmount(
            themePaletteState, 502.5F, y, 1.5F, height3, 0.75F, 160.0F);
      }
    }
  }

  private static void getRGB(
      DrawContext drawContext,
      SharedGuiInput sharedGuiInput,
      SharedPlayerGuiState sharedPlayerGuiState,
      ThemePaletteState themePaletteState,
      List list) {
    WorldGuiRenderer.ensureInitialized();
    float floatValue = getAppend(list);
    float floatValue2 = Math.max(0.0F, floatValue - 250.0F);
    float amountAndListScroll = sharedGuiInput.getAmountAndListScroll();
    float floatValue4 = max(amountAndListScroll, 0.0F, floatValue2);
    var strings = sharedGuiInput.getStrings();
    var currentServerEntry = ServerModulePolicy.getCurrentServerEntry();
    String text = sharedPlayerGuiState.identityKey();
    Render2D.getMatrices(drawContext, 197.0F, 137.0F, 308.0F, 250.0F);
    GuiRenderTransform.capture(drawContext, 197.0F, 137.0F, 308.0F, 250.0F, 0.0F);
    boolean flag = WorldGuiRenderer.canScaleX(drawContext, 137.0F, 250.0F);
    sharedGuiInput.senaryGetAmount();
    float floatValue5 = 0.0F;
    float floatValue6 = 0.0F;
    for (int index = 0; index < list.size(); index++) {
      LegacyModule legacyModule = (LegacyModule) list.get(index);
      int intValue = index % 2;
      float height2 = getAppendForFLOAT_VALUES_BY_STRING(legacyModule);
      float floatValue7 = intValue == 0 ? floatValue5 : floatValue6;
      if (intValue == 0) {
        floatValue5 += height2 + 5.0F;
      } else {
        floatValue6 += height2 + 5.0F;
      }
      float x = intValue == 0 ? 202.0F : 353.5F;
      float floatValue8 = 142.0F + floatValue7 - floatValue4 + 0.0F;
      if (!(floatValue8 + height2 < 132.0F)
          && !(floatValue8 > 392.0F)
          && !(sharedGuiInput.getContentAlpha() < 0.001F)) {
        float floatValue9 = Math.min(1.0F, 1.6666666F);
        if (false) {
          amountAndListScroll = 0.0F;
        } else {
          amountAndListScroll = 0.99999994F;
        }
        boolean flag2 = false;
        float y;
        float floatValue10 = Math.max(y = floatValue8 + (1.0F - floatValue9) * 6.0F, 137.0F);
        float floatValue11 = Math.min(y + height2, 387.0F);
        boolean flag3 =
            flag2 && flag && floatValue11 - floatValue10 > 0.5F && WorldGuiRenderer.canScaleX();
        boolean flag4 =
            ServerModulePolicy.canClassWithLegacyModuleEnumSet(legacyModule, currentServerEntry);
        float floatValue12 = flag4 ? 0.35F : 1.0F;
        if (flag2) {
          if (!flag3) {
            floatValue12 *= (floatValue9 * floatValue9);
          }
          float y2 = y + height2 * 0.5F;
          drawContext.getMatrices().pushMatrix();
          drawContext.getMatrices().translate((x + 73.25F), y2);
          drawContext
              .getMatrices()
              .scale((0.85F + 0.15F * floatValue9), (0.85F + 0.15F * floatValue9));
          drawContext.getMatrices().translate(-(x + 73.25F), -y2);
        }
        float floatValue13 = floatValue12;
        float radiusBottomRight = 6.0F;
        float floatValue14;
        if (intValue == 1 && (floatValue14 = y + height2) > 371.0F) {
          float floatValue15 = Math.max(0.0F, Math.min(1.0F, (floatValue14 - 371.0F) / 16.0F));
          radiusBottomRight = 6.0F + 6.0F * floatValue15;
        }
        String string = legacyModule.getString();
        boolean flag5 = strings.contains(legacyModule.getString());
        floatValue14 = enableAnim(text, string, flag5);
        Render2D.applyRender2DWithAmountAmountAmount(
            x,
            y,
            146.5F,
            height2,
            6.0F,
            6.0F,
            radiusBottomRight,
            6.0F,
            getRGB(10, 12, 16, (72.0F * floatValue13)));
        if (floatValue14 > 0.01F) {
          int colorTopLeft = themePaletteState.gradientA(30.0F * floatValue14 * floatValue13);
          int colorTopRight = themePaletteState.gradientB(30.0F * floatValue14 * floatValue13);
          Render2D.applyRender2D(
              x,
              y,
              146.5F,
              height2,
              6.0F,
              6.0F,
              radiusBottomRight,
              6.0F,
              colorTopLeft,
              colorTopRight,
              colorTopRight,
              colorTopLeft);
        }
        int intValue2 = getRGB(255, 255, 255, (14.0F * floatValue13));
        int count =
            GlStateSnapshot.computeCount(
                intValue2, themePaletteState.gradientA(65.0F * floatValue13), floatValue14);
        int count2 =
            GlStateSnapshot.computeCount(
                intValue2, themePaletteState.gradientB(65.0F * floatValue13), floatValue14);
        Render2D.applyRender2D(
            x,
            y,
            146.5F,
            height2,
            6.0F,
            6.0F,
            radiusBottomRight,
            6.0F,
            0.6F,
            count,
            count2,
            count2,
            count);
        KeyBind instance = legacyModule.getINSTANCE();
        float floatValue16 = 0.0F;
        if (instance != null && instance.matchesStateForKeyBind()) {
          String elementCodec = getString(instance);
          float width2 =
              Math.max(10.0F, FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 5.5F) + 6.0F);
          float x2 = x + 8.0F;
          float y3 = y + 10.75F - 5.0F;
          float floatValue17 = 16.0F * floatValue12;
          Render2D.applyRender2DWithAmountAmountAmount(
              x2, y3, width2, 10.0F, 3.0F, getRGB(255, 255, 255, floatValue17));
          float floatValue18 = 30.0F * floatValue12;
          Render2D.applyRender2D(
              x2, y3, width2, 10.0F, 3.0F, 0.5F, getRGB(255, 255, 255, floatValue18));
          float floatValue19 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 5.5F);
          float floatValue20 = 205.0F * floatValue12;
          FontFamily.MONTSERRAT_MEDIUM.draw(
              elementCodec,
              (x2 + (width2 - floatValue19) * 0.5F),
              (y3 + 1.75F),
              5.5F,
              getRGB(255, 255, 255, floatValue20));
          floatValue16 = width2 + 5.0F;
        }
        float floatValue21 = x + 8.0F + floatValue16;
        FontFamily MONTSERRAT_MEDIUM = FontFamily.MONTSERRAT_MEDIUM;
        String upperCase = legacyModule.isUpperCase();
        float floatValue22 = y + 7.0F;
        float floatValue23 = (160.0F + 95.0F * floatValue14) * floatValue12;
        MONTSERRAT_MEDIUM.draw(
            upperCase, floatValue21, floatValue22, 7.5F, getRGB(255, 255, 255, floatValue23));
        List list2 = getAppend(legacyModule);
        if (!list2.isEmpty()) {
          float floatValue24 = (78.0F + 27.0F * floatValue14) * floatValue12;
          int intValue3 = getRGB(255, 255, 255, floatValue24);
          float floatValue25 = y + 19.0F;
          for (String elementCodec2 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list2) {
            FontFamily.MONTSERRAT_MEDIUM.draw(
                elementCodec2, x + 8.0F, floatValue25, 6.0F, intValue3);
            floatValue25 += 7.0F;
          }
        }
        float y4 = y + 10.75F - 4.0F;
        getRGB(
            themePaletteState,
            (x + 146.5F - 14.692308F - 8.0F),
            y4,
            14.692308F,
            8.0F,
            floatValue14,
            floatValue12);
        if (!legacyModule.getSettingGroup().unmodifiableList().isEmpty()) {
          float floatValue28 =
              legacyModule.getString().equals(sharedPlayerGuiState.popupModule()) ? 1.0F : 0.0F;
          float floatValue29 = FontFamily.WATERCLIENT.msdfWidth("f", 7.0F);
          float floatValue30 = y + 10.75F - 3.5F;
          float floatValue31 = 120.0F * floatValue12;
          int count3 =
              GlStateSnapshot.computeCount(
                  getRGB(255, 255, 255, floatValue31),
                  themePaletteState.accentSoft(235.0F * floatValue12),
                  floatValue28);
          FontFamily.WATERCLIENT.msdf(
              "f",
              ((x + 146.5F - 14.692308F - 8.0F) - 7.0F - floatValue29),
              floatValue30,
              7.0F,
              count3);
        }
        if (flag2) {
          drawContext.getMatrices().popMatrix();
        }
      }
    }
    sharedGuiInput.primaryInitialize();
    GuiRenderTransform.reset();
    Render2D.disableScissor(drawContext);
    if (flag) {
      WorldGuiRenderer.resetEnabled(drawContext);
    }
    if (floatValue2 > 0.5F) {
      float floatValue32 = LegacyModulePanel.min(308.0F, 280.0F);
      float floatValue33 =
          Math.max(0.0F, LegacyModulePanel.computeAmount(floatValue32) + 1.5F - 3.0F);
      float height3 = 244.0F - floatValue33;
      float height4 = Math.max(12.0F, height3 * (250.0F / floatValue));
      float floatValue34 = Math.max(1.0F, height3 - height4);
      float y5 = 140.0F + floatValue34 * (floatValue4 / floatValue2);
      Render2D.applyRender2DWithAmountAmountAmount(
          502.5F, 140.0F, 1.5F, height3, 0.75F, getRGB(255, 255, 255, 20.0F));
      applyRender2DWithThemePaletteStateAmountAmount(
          themePaletteState, 502.5F, y5, 1.5F, height4, 0.75F, 160.0F);
    }
  }

  private static void draw(
      DrawContext drawContext,
      SharedPlayerGuiState sharedPlayerGuiState,
      ThemePaletteState themePaletteState) {
    WorldGuiRenderer.ensureInitialized();
    LegacyModulePanel.getRGB(197.0F, 107.0F, 308.0F, 26.0F, 0.0F, 12.0F, 0.0F, 0.0F, 1.0F);
    Render2D.getMatrices(drawContext, 197.0F, 107.0F, 308.0F, 26.0F);
    getRGB(sharedPlayerGuiState);
    String elementCodec = sharedPlayerGuiState.profileUsername();
    String elementCodec2 = sharedPlayerGuiState.role() == null ? "" : sharedPlayerGuiState.role();
    float floatValue = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 6.5F);
    float floatValue2 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec2, 5.0F);
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec, 476.0F - floatValue, 113.75F, 6.5F, getRGB(255, 255, 255, 230, 1.0F));
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec2, 476.0F - floatValue2, 121.25F, 5.0F, themePaletteState.accentSoft(195.0F));
    float floatValue3 = 476.0F - Math.max(floatValue, floatValue2);
    float width2 = Math.max(60.0F, floatValue3 - 6.0F - 203.0F);
    String text = sharedPlayerGuiState.search();
    getRGB(drawContext, width2, text, themePaletteState);
    Render2D.disableScissor(drawContext);
  }

  private static void getRGB(
      int[] intValues, int[] intValues2, String icon, float y, float floatValue) {
    Render2D.applyRender2DWithAmountAmountAmount(
        201.0F, y, 300.0F, 31.0F, 5.0F, getRGB(0, 0, 0, (48.0F * floatValue)));
    int intValue = intValues[0];
    int intValue2 = intValues[1];
    int intValue3 = intValues[2];
    int colorTopLeft = getRGB(intValue, intValue2, intValue3, (175.0F * floatValue));
    intValue = intValues2[0];
    intValue2 = intValues2[1];
    intValue3 = intValues2[2];
    int rGB = getRGB(intValue, intValue2, intValue3, (175.0F * floatValue));
    int count = GlStateSnapshot.computeCount(colorTopLeft, rGB, 0.5F);
    Render2D.applyRender2D(205.0F, (y + 5.0F), 31.0F, 21.0F, 4.0F, colorTopLeft, count, rGB, count);
    float[] floatValues = Render2D.glyphBounds("event-icons", icon, 14.5F);
    float floatValue2 = 220.5F - (floatValues[0] + floatValues[2]) * 0.5F;
    float floatValue3 = (y + 5.0F) + 10.5F - (floatValues[1] + floatValues[3]) * 0.5F;
    Render2D.applyRender2D(
        "event-icons",
        icon,
        floatValue2,
        floatValue3,
        14.5F,
        getRGB(255, 255, 255, (235.0F * floatValue)));
  }

  private static void getRGB(SharedPlayerGuiState sharedPlayerGuiState) {
    WorldGuiRenderer.ensureInitialized();
    int intValue = Math.max(0, Math.min(255, Math.round(255.0F))) << 24 | 16777215;
    String texture = SharedGuiCache.texture(sharedPlayerGuiState.avatarUrl());
    if (texture != null && Render2D.isTextureResolvable(texture)) {
      Render2D.enqueue(texture, 481.0F, 111.0F, 18.0F, 18.0F, 9.0F, intValue);
    } else {
      Render2D.applyRender2DWithAmountAmountAmount(
          481.0F, 111.0F, 18.0F, 18.0F, 9.0F, getRGB(0, 0, 0, 90, 1.0F));
      Render2D.applyRender2D(
          481.0F, 111.0F, 18.0F, 18.0F, 9.0F, 0.8F, getRGB(255, 255, 255, 30, 1.0F));
    }
  }

  private static List getString(LegacyModule val$module) {
    String text = val$module.getString().toLowerCase(Locale.ROOT);
    WorldGuiRenderer.ensureInitialized();
    var list = SETTING_WIDGETS_BY_STRING.get(text);
    if (list != null) {
      return list;
    }
    List list2;
    try {
      list2 = SettingWidgetFactory.computeSettingWidget(val$module);
    } catch (Throwable failure) {
      list2 = List.of();
    }
    SETTING_WIDGETS_BY_STRING.put(text, list2);
    return list2;
  }

  private static void getRGB(
      ThemePaletteState themePaletteState,
      int paletteSlot,
      SharedSettingState sharedSettingState,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      boolean flag) {
    WorldGuiRenderer.ensureInitialized();
    var list = sharedSettingState.options();
    if (!list.isEmpty()) {
      float floatValue5 = 0.0F;
      for (String elementCodec : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
        floatValue5 = Math.max(floatValue5, FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 5.5F));
      }
      boolean flag2 = flag && list.size() > 7;
      float width2 = flag ? floatValue5 + 16.0F + (flag2 ? 5.0F : 0.0F) : floatValue5 + 20.0F;
      float x = floatValue + floatValue3 - width2 - 4.0F;
      float y = floatValue2 + 16.0F + 1.0F;
      int intValue = flag ? Math.min(list.size(), 7) : list.size();
      float height2 = intValue * 12.0F + 6.0F;
      float floatValue6 = Math.max(0.0F, list.size() - 7) * 12.0F;
      float floatValue7;
      if (flag2) {
        int size = list.size();
        floatValue7 = computeAmount(sharedSettingState, size);
      } else {
        floatValue7 = 0.0F;
      }
      float floatValue8 = floatValue7;
      applySharedGuiRenderer(
          themePaletteState, paletteSlot, x, y, width2, height2, 2.0F, floatValue4);
      float floatValue9 = y + 1.0F;
      float floatValue10 = y + height2 - 1.0F;
      for (int index = 0; index < list.size(); index++) {
        float floatValue11 = y + 3.0F + index * 12.0F - floatValue8;
        if (!((floatValue11 + 12.0F - 2.0F) <= floatValue9)
            && !((floatValue11 + 2.0F) >= floatValue10)) {
          if (flag2) {
            floatValue7 = min((floatValue11 + 2.0F), floatValue9, floatValue10);
            floatValue7 =
                Math.min(
                    floatValue7, min((floatValue11 + 12.0F - 2.0F), floatValue9, floatValue10));
          } else {
            floatValue7 = 1.0F;
          }
          float floatValue12 = floatValue7;
          if (!(floatValue12 <= 0.01F)) {
            boolean flag3 = (sharedSettingState.selectedMask() & 1 << index) != 0;
            int intValue2;
            if (flag3) {
              intValue2 = themePaletteState.accentSoft(230.0F * floatValue4 * floatValue12);
            } else {
              intValue2 = getRGB(255, 255, 255, (140.0F * floatValue4 * floatValue12));
            }
            FontFamily.MONTSERRAT_MEDIUM.draw(
                list.get(index), x + 6.0F, floatValue11 + 2.5F, 5.5F, intValue2);
            if (flag3) {
              applyRender2DWithThemePaletteStateAmountAmount(
                  themePaletteState,
                  (x + width2 - (flag && !flag2 ? 6.0F : 8.0F)),
                  (floatValue11 + 6.0F - 1.0F),
                  2.0F,
                  2.0F,
                  1.0F,
                  (200.0F * floatValue4 * floatValue12));
            }
          }
        }
      }
      if (flag2) {
        float height3 = height2 - 4.0F;
        Render2D.applyRender2DWithAmountAmountAmount(
            (x + width2 - 3.0F),
            (y + 2.0F),
            1.6F,
            height3,
            0.8F,
            getRGB(255, 255, 255, (28.0F * floatValue4)));
        float height4 = Math.max(10.0F, height3 * 7.0F / list.size());
        float y2 =
            (y + 2.0F)
                + (floatValue6 <= 0.0F ? 0.0F : floatValue8 / floatValue6 * (height3 - height4));
        Render2D.applyRender2DWithAmountAmountAmount(
            (x + width2 - 3.0F),
            y2,
            1.6F,
            height4,
            0.8F,
            themePaletteState.accentSoft(190.0F * floatValue4));
      }
    }
  }

  private static void draw(
      ThemePaletteState themePaletteState,
      SharedSettingState sharedSettingState,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    String elementCodec = sharedSettingState.value();
    float floatValue5 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 5.5F);
    float x = floatValue + floatValue3 - (12.0F + floatValue5 + 10.0F) - 4.0F;
    float y = floatValue2 + 2.0F;
    LegacyModulePanel.getRGB(
        sharedSettingState.name(),
        floatValue,
        floatValue2,
        x - (floatValue + 6.0F) - 4.0F,
        floatValue4);
    getRGB(themePaletteState, x, y, (12.0F + floatValue5 + 10.0F), floatValue4);
    int intValue = max((255.0F * floatValue4)) << 24 | sharedSettingState.rgb() & 16777215;
    Render2D.applyRender2DWithAmountAmountAmount(x + 3.0F, y + 2.0F, 8.0F, 8.0F, 2.0F, intValue);
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec,
        x + 3.0F + 8.0F + 4.0F,
        y + 3.0F,
        5.5F,
        themePaletteState.accentSoft(200.0F * floatValue4));
  }

  private static void getRGB(
      ThemePaletteState themePaletteState, float x, float y, float width2, float floatValue) {
    themePaletteState.cornerRadius();
    float floatValue2 = Math.min(Math.min(width2, 12.0F) * 0.5F, 2.5714285F);
    Render2D.applyRender2DWithAmountAmountAmount(
        x, y, width2, 12.0F, floatValue2, getRGB(0, 0, 0, (40.0F * floatValue)));
  }

  private static void applyRender2D(
      ThemePaletteState themePaletteState,
      int paletteSlot,
      float x,
      float y,
      float width2,
      float height2,
      float radiusTopLeft,
      float floatValue) {
    int intValue = themePaletteState.primaryColor();
    GlassCommand glassCommand =
        new GlassCommand(
                x,
                y,
                width2,
                height2,
                radiusTopLeft,
                radiusTopLeft,
                radiusTopLeft,
                radiusTopLeft,
                intValue,
                max(floatValue, 0.0F, 1.0F),
                themePaletteState.edgeSharpness(),
                themePaletteState.primaryColor(),
                1.0F,
                true,
                themePaletteState.edgeStrength(),
                0.0F,
                0.5F,
                0.0F)
            .withBlurRadius(themePaletteState.backdropBlur())
            .withSecondColor(themePaletteState.secondaryColor(), themePaletteState.colorOffset())
            .withPaletteSlot(paletteSlot);
    Render2D.applyRender2D(glassCommand);
  }

  private static void applySharedGuiRenderer(
      ThemePaletteState themePaletteState,
      int paletteSlot,
      float x,
      float y,
      float width2,
      float height2,
      float floatValue,
      float floatValue2) {
    themePaletteState.refraction();
    applyRender2D(themePaletteState, paletteSlot, x, y, width2, height2, floatValue, floatValue2);
  }

  private static SharedGuiRenderer.PopupLayout getAmount(SharedGuiInput sharedGuiInput) {
    WorldGuiRenderer.ensureInitialized();
    String string = sharedGuiInput.getString();
    if (string != null && !string.isBlank()) {
      float amountAndPopupModule = sharedGuiInput.getAmountAndPopupModule();
      if (amountAndPopupModule <= 0.01F) {
        return null;
      }
      var list = sharedGuiInput.getList();
      List widgets2 = List.of();
      float floatValue = 0.0F;
      float contentH2 = 0.0F;
      if (!list.isEmpty()) {
        for (SharedSettingState sharedSettingState :
            (java.lang.Iterable<SharedSettingState>) (java.lang.Iterable<?>) list) {
          floatValue =
              Math.max(floatValue, computeHashCodeForMONTSERRAT_MEDIUM(sharedSettingState));
          contentH2 += computeHashCodeWithSharedSettingState(sharedSettingState) + 4.0F;
        }
        contentH2 -= 4.0F;
      } else {
        LegacyModule val$module = isBlank(string);
        if (val$module == null) {
          return null;
        }
        widgets2 = getString(val$module);
        if (widgets2.isEmpty()) {
          return null;
        }
        int index = 0;
        for (SettingWidget settingWidget :
            (java.lang.Iterable<SettingWidget>) (java.lang.Iterable<?>) widgets2) {
          floatValue = Math.max(floatValue, settingWidget.preferredWidth());
          if (settingWidget.isVisible()) {
            contentH2 += settingWidget.height() + 4.0F;
            index++;
          }
        }
        if (index == 0) {
          return null;
        }
        contentH2 -= 4.0F;
      }
      float floatValue2 = floatValue + 10.0F + 4.0F;
      float width2 = max(floatValue2, 110.0F, 180.0F);
      float bodyViewH2 = Math.min(contentH2, 228.0F);
      float px2 = 80.0F + sharedGuiInput.getAmountForSharedPlayerGuiState();
      float py2 =
          102.0F
              + sharedGuiInput.getAmountAndPopupY()
              - 22.0F
              + (1.0F - amountAndPopupModule) * 4.0F;
      return new SharedGuiRenderer.PopupLayout(
          list,
          widgets2,
          px2,
          py2,
          width2,
          (7.0F + bodyViewH2 + 7.0F),
          bodyViewH2,
          contentH2,
          amountAndPopupModule);
    } else {
      return null;
    }
  }

  private static float computeHashCodeWithSharedSettingState(
      SharedSettingState sharedSettingState) {
    String text = sharedSettingState.type();
    WorldGuiRenderer.ensureInitialized();
    float floatValue;
    switch (text) {
      case "s":
        floatValue = 22.0F;
        break;
      case "p":
        floatValue = 18.0F;
        break;
      default:
        floatValue = 16.0F;
    }
    return floatValue;
  }

  private static List<HolyWorldMine> getHolyWorldMineSnapshot() {
    var arrayList =
        new ArrayList<>(HolyWorldEventPoller.INSTANCE.getHolyWorldMineSnapshot().mines());
    arrayList.sort(
        Comparator.comparingInt(ServerEventPanel::getAppend)
            .thenComparing(HolyWorldMine::mineName));
    return arrayList;
  }

  private static void draw(
      ThemePaletteState themePaletteState,
      String elementCodec,
      String elementCodec2,
      String elementCodec3,
      String elementCodec4,
      int intValue,
      float floatValue,
      float floatValue2) {
    float floatValue3 = FontFamily.MONTSERRAT_SEMIBOLD.width(elementCodec, 5.0F);
    WorldGuiRenderer.ensureInitialized();
    FontFamily.MONTSERRAT_SEMIBOLD.draw(
        elementCodec,
        501.0F - floatValue3 - 6.0F,
        floatValue + 6.0F,
        5.0F,
        themePaletteState.accentBright(200.0F * floatValue2));
    float floatValue4 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec2, 5.0F);
    float floatValue5 = floatValue + 17.0F;
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec2,
        (501.0F - floatValue4 - 6.0F),
        floatValue5,
        5.0F,
        getRGB(255, 255, 255, (120.0F * floatValue2)));
    if (elementCodec4 != null && !elementCodec4.isBlank()) {
      floatValue5 = floatValue + 5.0F;
      FontFamily.MONTSERRAT_MEDIUM.draw(
          elementCodec3, 243.0F, floatValue5, 6.5F, getRGB(255, 255, 255, (225.0F * floatValue2)));
      FontFamily.MONTSERRAT_MEDIUM.draw(elementCodec4, 243.0F, floatValue + 17.0F, 5.0F, intValue);
    } else {
      FontFamily.MONTSERRAT_MEDIUM.draw(
          elementCodec3,
          243.0F,
          (floatValue + 15.5F - 3.5F),
          6.5F,
          getRGB(255, 255, 255, (225.0F * floatValue2)));
    }
  }

  private static void applySharedGuiRenderer(
      ThemePaletteState themePaletteState,
      int paletteSlot,
      SharedSettingState sharedSettingState,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float alpha) {
    float x = (floatValue + floatValue3 - 82.0F - 4.0F) + 6.0F;
    float y = (floatValue2 + 16.0F + 1.0F) + 6.0F;
    float y2 = y + 50.0F + 4.0F;
    int intValue = sharedSettingState.rgb();
    float[] floatValues =
        Color.RGBtoHSB(intValue >>> 16 & 0xFF, intValue >>> 8 & 0xFF, intValue & 0xFF, null);
    float floatValue4 = floatValues[0];
    float floatValue5 = floatValues[1];
    float floatValue6 = floatValues[2];
    float floatValue7 = sharedSettingState.alpha() / 255.0F;
    float floatValue8 = max(floatValue7, 0.0F, 1.0F);
    applySharedGuiRenderer(
        themePaletteState,
        paletteSlot,
        (floatValue + floatValue3 - 82.0F - 4.0F),
        (floatValue2 + 16.0F + 1.0F),
        82.0F,
        78.0F,
        2.0F,
        alpha);
    float floatValue9 = 255.0F * alpha;
    int colorBottomRight = max(floatValue9) << 24;
    int colorTopRight = Color.HSBtoRGB(floatValue4, 1.0F, 1.0F) & 16777215 | colorBottomRight;
    floatValue9 = 220.0F * alpha;
    int intValue2 = max(floatValue9) << 24 | 16777215;
    Render2D.applyRender2D(
        x,
        y,
        70.0F,
        50.0F,
        2.0F,
        (colorBottomRight | 16777215),
        colorTopRight,
        colorTopRight,
        (colorBottomRight | 16777215));
    Render2D.applyRender2D(x, y, 70.0F, 50.0F, 2.0F, 0, 0, colorBottomRight, colorBottomRight);
    Render2D.applyRender2D(
        (x + 70.0F * floatValue5) - 3.0F,
        (y + 50.0F * (1.0F - floatValue6)) - 3.0F,
        5.0F,
        5.0F,
        3.0F,
        1.0F,
        intValue2);
    Render2D.applyRender2DWithAmountAmountAmount(x, y2, 70.0F, 4.0F, alpha);
    Render2D.applyRender2DWithAmountAmountAmount(
        x + 70.0F * floatValue4 - 1.0F, y2 - 1.0F, 2.0F, 6.0F, 1.0F, intValue2);
    Render2D.enqueue(
        x,
        (y2 + 4.0F + 4.0F),
        70.0F,
        4.0F,
        0xFF000000 | Color.HSBtoRGB(floatValue4, floatValue5, floatValue6) & 16777215,
        alpha);
    Render2D.applyRender2DWithAmountAmountAmount(
        x + 70.0F * floatValue8 - 1.0F, (y2 + 4.0F + 4.0F) - 1.0F, 2.0F, 6.0F, 1.0F, intValue2);
  }

  private static void getRGB(
      ThemePaletteState themePaletteState,
      int paletteSlot,
      SharedSettingState sharedSettingState,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float alpha) {
    String text = sharedSettingState.type();
    WorldGuiRenderer.ensureInitialized();
    switch (text) {
      case "c":
        float alpha2 = alpha;
        float floatValue4 = floatValue3;
        float floatValue5 = floatValue2;
        float floatValue6 = floatValue;
        SharedSettingState sharedSettingState2 = sharedSettingState;
        int paletteSlot2 = paletteSlot;
        ThemePaletteState themePaletteState2 = themePaletteState;
        applySharedGuiRenderer(
            themePaletteState2,
            paletteSlot2,
            sharedSettingState2,
            floatValue6,
            floatValue5,
            floatValue4,
            alpha2);
        break;
      case "m":
        float floatValue7 = alpha;
        float floatValue8 = floatValue3;
        float floatValue9 = floatValue2;
        float floatValue10 = floatValue;
        SharedSettingState sharedSettingState3 = sharedSettingState;
        int paletteSlot3 = paletteSlot;
        ThemePaletteState themePaletteState3 = themePaletteState;
        getRGB(
            themePaletteState3,
            paletteSlot3,
            sharedSettingState3,
            floatValue10,
            floatValue9,
            floatValue8,
            floatValue7,
            true);
        break;
      case "n":
        float floatValue11 = alpha;
        float floatValue12 = floatValue3;
        float floatValue13 = floatValue2;
        float floatValue14 = floatValue;
        SharedSettingState sharedSettingState4 = sharedSettingState;
        int paletteSlot4 = paletteSlot;
        ThemePaletteState themePaletteState4 = themePaletteState;
        getRGB(
            themePaletteState4,
            paletteSlot4,
            sharedSettingState4,
            floatValue14,
            floatValue13,
            floatValue12,
            floatValue11,
            false);
    }
  }

  private static void computeHashCode(
      ThemePaletteState themePaletteState,
      SharedSettingState sharedSettingState,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    String text = sharedSettingState.type();
    WorldGuiRenderer.ensureInitialized();
    switch (text) {
      case "s":
        float floatValue5 = floatValue4;
        float floatValue6 = floatValue3;
        float floatValue7 = floatValue2;
        float floatValue8 = floatValue;
        SharedSettingState sharedSettingState2 = sharedSettingState;
        ThemePaletteState themePaletteState2 = themePaletteState;
        getRGBWithThemePaletteStateSharedSettingStateAmount(
            themePaletteState2,
            sharedSettingState2,
            floatValue8,
            floatValue7,
            floatValue6,
            floatValue5);
        break;
      case "b":
        float floatValue9 = floatValue4;
        float floatValue10 = floatValue3;
        float floatValue11 = floatValue2;
        float floatValue12 = floatValue;
        SharedSettingState sharedSettingState3 = sharedSettingState;
        ThemePaletteState themePaletteState3 = themePaletteState;
        getRGB(
            themePaletteState3,
            sharedSettingState3,
            floatValue12,
            floatValue11,
            floatValue10,
            floatValue9);
        break;
      case "m":
      case "n":
      case "k":
        float floatValue13 = floatValue4;
        float floatValue14 = floatValue3;
        float floatValue15 = floatValue2;
        float floatValue16 = floatValue;
        SharedSettingState sharedSettingState4 = sharedSettingState;
        ThemePaletteState themePaletteState4 = themePaletteState;
        getRGB(
            themePaletteState4,
            sharedSettingState4,
            floatValue16,
            floatValue15,
            floatValue14,
            floatValue13,
            false);
        break;
      case "u":
        float floatValue17 = floatValue4;
        float floatValue18 = floatValue3;
        float floatValue19 = floatValue2;
        float floatValue20 = floatValue;
        SharedSettingState sharedSettingState5 = sharedSettingState;
        ThemePaletteState themePaletteState5 = themePaletteState;
        getRGB(
            themePaletteState5,
            sharedSettingState5,
            floatValue20,
            floatValue19,
            floatValue18,
            floatValue17,
            true);
        break;
      case "p":
        float floatValue21 = floatValue4;
        float floatValue22 = floatValue3;
        float floatValue23 = floatValue2;
        float floatValue24 = floatValue;
        SharedSettingState sharedSettingState6 = sharedSettingState;
        ThemePaletteState themePaletteState6 = themePaletteState;
        drawForMONTSERRAT_MEDIUM(
            themePaletteState6,
            sharedSettingState6,
            floatValue24,
            floatValue23,
            floatValue22,
            floatValue21);
        break;
      case "c":
        float floatValue25 = floatValue4;
        float floatValue26 = floatValue3;
        float floatValue27 = floatValue2;
        float floatValue28 = floatValue;
        SharedSettingState sharedSettingState7 = sharedSettingState;
        ThemePaletteState themePaletteState7 = themePaletteState;
        draw(
            themePaletteState7,
            sharedSettingState7,
            floatValue28,
            floatValue27,
            floatValue26,
            floatValue25);
        break;
      case "x":
        float floatValue29 = floatValue4;
        float floatValue30 = floatValue3;
        float floatValue31 = floatValue2;
        float floatValue32 = floatValue;
        SharedSettingState sharedSettingState8 = sharedSettingState;
        ThemePaletteState themePaletteState8 = themePaletteState;
        getRGBForMONTSERRAT_MEDIUM(
            themePaletteState8,
            sharedSettingState8,
            floatValue32,
            floatValue31,
            floatValue30,
            floatValue29);
        break;
      default:
        LegacyModulePanel.getRGB(
            sharedSettingState.name(), floatValue, floatValue2, floatValue3 - 12.0F, floatValue4);
    }
  }

  private static void getRGB(
      ThemePaletteState themePaletteState,
      float x,
      float y,
      float width2,
      float height2,
      float floatValue,
      float floatValue2) {
    float floatValue3 = height2 * 0.4615385F;
    WorldGuiRenderer.ensureInitialized();
    int colorTopLeft = getRGB(96, 99, 105, (165.0F * floatValue2 * (1.0F - floatValue)));
    int colorTopRight = getRGB(78, 81, 87, (165.0F * floatValue2 * (1.0F - floatValue)));
    int intValue = getRGB(120, 123, 129, (150.0F * floatValue2));
    int count =
        GlStateSnapshot.computeCount(
            intValue, themePaletteState.accentBright(150.0F * floatValue2), floatValue);
    if (floatValue < 0.999F) {
      Render2D.applyRender2D(
          x + 0.5F,
          y + 0.5F,
          width2 - 1.0F,
          height2 - 1.0F,
          floatValue3,
          colorTopLeft,
          colorTopRight,
          colorTopRight,
          colorTopLeft);
    }
    if (floatValue > 0.001F) {
      applyRender2D(
          themePaletteState,
          (x + 0.5F),
          (y + 0.5F),
          (width2 - 1.0F),
          (height2 - 1.0F),
          floatValue3,
          (175.0F * floatValue2 * floatValue));
    }
    Render2D.applyRender2D(x, y, width2, height2, floatValue3, 0.5F, count);
    float width3 = height2 * 0.8076923F;
    int colorTopLeft2 = getRGB(239, 252, 255, (255.0F * floatValue2));
    int colorBottomRight = getRGB(242, 250, 255, (255.0F * floatValue2));
    Render2D.applyRender2D(
        ((x + (height2 * 0.125F))
            + ((x + width2 - width3 - (height2 * 0.125F)) - (x + (height2 * 0.125F))) * floatValue),
        (y + (height2 - width3) * 0.5F),
        width3,
        width3,
        width3 * 0.5F,
        colorTopLeft2,
        colorTopLeft2,
        colorBottomRight,
        colorTopLeft2);
    Render2D.applyRender2D(
        ((x + (height2 * 0.125F))
            + ((x + width2 - width3 - (height2 * 0.125F)) - (x + (height2 * 0.125F))) * floatValue),
        (y + (height2 - width3) * 0.5F),
        width3,
        width3,
        (width3 * 0.5F),
        0.5F,
        getRGB(255, 255, 255, (210.0F * floatValue2)));
  }

  private static List getByCategory(LegacyCategory legacyCategory) {
    WorldGuiRenderer.ensureInitialized();
    if (legacyCategory == null) {
      return List.of();
    }
    return getByCategory(legacyCategory, "");
  }

  private static void applyRender2D(
      ThemePaletteState themePaletteState,
      float x,
      float y,
      float width2,
      float height2,
      float floatValue,
      float floatValue2) {
    WorldGuiRenderer.ensureInitialized();
    if (!(width2 <= 0.0F) && !(height2 <= 0.0F) && !(floatValue2 <= 0.0F)) {
      int colorTopLeft = themePaletteState.gradientColor(0.0F, floatValue2);
      int colorTopRight = themePaletteState.gradientColor(1.0F, floatValue2);
      Render2D.applyRender2D(
          x,
          y,
          width2,
          height2,
          floatValue,
          colorTopLeft,
          colorTopRight,
          colorTopRight,
          colorTopLeft);
    }
  }

  private static void getRGB(SharedGuiInput sharedGuiInput, ThemePaletteState themePaletteState) {
    int intValue = LEGACY_CATEGORY_ARRAY.length + LEGACY_CATEGORY_ARRAYLegacyCategoryArray.length;
    LegacyModulePanel.getRGB(85.0F, 107.0F, 110.0F, 26.0F, 12.0F, 0.0F, 0.0F, 0.0F, 1.0F);
    float floatValue = FontFamily.WATERCLIENT.msdfWidth("x", 11.7F);
    float floatValue2 = FontFamily.SMALL_PIXEL.msdfWidth("WATERCLIENT", 14.299999F);
    WorldGuiRenderer.ensureInitialized();
    ThemePaletteState themePaletteState2 = themePaletteState;
    String text = "waterclient";
    String text2 = "x";
    applyRender2D(
        themePaletteState,
        text,
        text2,
        (85.0F + (110.0F - (floatValue + 7.7999997F + floatValue2)) * 0.5F),
        114.65F,
        11.7F,
        225.0F,
        0.1F);
    FontFamily.SMALL_PIXEL.msdf(
        "WATERCLIENT",
        (85.0F + (110.0F - (floatValue + 7.7999997F + floatValue2)) * 0.5F)
            + floatValue
            + 7.7999997F,
        113.35F,
        14.299999F,
        getRGB(255, 255, 255, 255, 1.0F));
    sharedGuiInput.nonaryGetAmount();
    if (true) {
      int intValue2 = Math.round(16.0F);
      Render2D.applyRender2DWithAmountAmountAmount(
          89.0F, 142.5F, 102.0F, 13.333333F, 5.0F, getRGB(255, 255, 255, intValue2, 1.0F));
    }
    float floatValue3 = FontFamily.WATERCLIENT.msdfWidth("h", 8.0F);
    themePaletteState2 = themePaletteState;
    text = "waterclient";
    applyRender2D(themePaletteState, text, "h", 94.0F, 145.5F, 8.0F, 255.0F, 0.15F);
    FontFamily MONTSERRAT_MEDIUM = FontFamily.MONTSERRAT_MEDIUM;
    int intValue3 = Math.round(255.0F);
    MONTSERRAT_MEDIUM.draw(
        "Modules",
        (94.0F + floatValue3 + 6.0F),
        144.5F,
        8.0F,
        getRGB(255, 255, 255, intValue3, 1.0F));
    float floatValue4 = 162.0F + (LEGACY_CATEGORY_ARRAY.length - 1) * 18.0F + 9.0F;
    Render2D.applyRender2DWithAmountAmountAmount(
        97.0F, 171.0F, 1.0F, floatValue4 - 171.0F, 0.0F, getRGB(255, 255, 255, 36, 1.0F));
    for (int index = 0; index < LEGACY_CATEGORY_ARRAY.length; index++) {
      LegacyCategory legacyCategory = LEGACY_CATEGORY_ARRAY[index];
      float floatValue5 = 162.0F + index * 18.0F;
      float floatValue6 = floatValue5 + 9.0F;
      sharedGuiInput.quinaryGetAmount();
      int intValue5 = Math.min(255, 140 + Math.round(115.0F));
      int intValue6 = getRGB(255, 255, 255, intValue5, 1.0F);
      String text4 = String.valueOf(computeCharacter(legacyCategory));
      float floatValue7 = FontFamily.WATERCLIENT.msdfWidth(text4, 7.0F);
      if (true) {
        float width2 =
            (floatValue7
                    + 5.0F
                    + FontFamily.MONTSERRAT_MEDIUM.width(legacyCategory.getDisplayName(), 7.0F))
                * 1.0F;
        themePaletteState2 = themePaletteState;
        applyRender2D(
            themePaletteState, 106.0F, (floatValue6 + 8.5F - 2.0F), width2, 0.75F, 0.625F, 88.0F);
      }
      float floatValue8 = intValue > 1 ? (float) index / (intValue - 1) : 0.5F;
      float floatValue9 = floatValue6 - 3.5F + 1.5F - 2.0F;
      themePaletteState2 = themePaletteState;
      text = "waterclient";
      text2 = text4;
      applyRender2D(
          themePaletteState,
          text,
          text4,
          106.0F,
          floatValue9,
          7.0F,
          (intValue5 * 1.0F),
          floatValue8);
      FontFamily.MONTSERRAT_MEDIUM.draw(
          legacyCategory.getDisplayName(),
          106.0F + floatValue7 + 5.0F,
          floatValue6 - 3.5F + 0.5F - 2.0F,
          7.0F,
          intValue6);
      String elementCodec = String.valueOf(getByCategory(legacyCategory).size());
      float floatValue11 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 5.5F);
      FontFamily MONTSERRAT_MEDIUM2 = FontFamily.MONTSERRAT_MEDIUM;
      floatValue9 = floatValue6 - 2.75F + 0.5F - 2.0F;
      intValue3 = Math.round(160.0F);
      MONTSERRAT_MEDIUM2.draw(
          elementCodec,
          (185.0F - floatValue11),
          floatValue9,
          5.5F,
          getRGB(255, 255, 255, intValue3, 1.0F));
    }
    float floatValue12 = themePaletteState.isThemeMode() ? 1.0F : 0.0F;
    float floatValue13 = 162.0F + LEGACY_CATEGORY_ARRAY.length * 18.0F + 12.0F;
    for (int index2 = 0; index2 < LEGACY_CATEGORY_ARRAYLegacyCategoryArray.length; index2++) {
      LegacyCategory legacyCategory2 = LEGACY_CATEGORY_ARRAYLegacyCategoryArray[index2];
      float floatValue14 = legacyCategory2 == LegacyCategory.THEMES ? floatValue12 : 1.0F;
      if (!(floatValue14 <= 0.01F)) {
        float floatValue15 = floatValue13 + index2 * 19.0F + 9.5F;
        sharedGuiInput.quinaryGetAmount();
        int intValue8 = Math.round(Math.min(255, 140 + Math.round(115.0F)) * floatValue14);
        int intValue9 = getRGB(255, 255, 255, intValue8, 1.0F);
        String text6 = String.valueOf(computeCharacter(legacyCategory2));
        float floatValue16 = FontFamily.WATERCLIENT.msdfWidth(text6, 7.5F);
        themePaletteState2 = themePaletteState;
        text = "waterclient";
        text2 = text6;
        applyRender2D(
            themePaletteState,
            text,
            text6,
            94.0F,
            (floatValue15 - 3.75F + 1.5F - 2.0F),
            7.5F,
            (intValue8 * 1.0F),
            0.85F);
        FontFamily.MONTSERRAT_MEDIUM.draw(
            legacyCategory2.getDisplayName(),
            94.0F + floatValue16 + 6.0F,
            floatValue15 - 3.5F + 0.5F - 2.0F,
            7.0F,
            intValue9);
      }
    }
  }

  private static void getRGB(
      DrawContext drawContext,
      float width2,
      String elementCodec,
      ThemePaletteState themePaletteState) {
    WorldGuiRenderer.ensureInitialized();
    String elementCodec2 = elementCodec == null ? "" : elementCodec;
    float floatValue = elementCodec2.isBlank() ? 0.0F : 1.0F;
    int intValue = themePaletteState.accent(255.0F) & 16777215;
    int intValue2 = Math.round(40.0F + 12.0F * floatValue);
    Render2D.applyRender2DWithAmountAmountAmount(
        203.0F, 113.0F, width2, 14.0F, 4.0F, getRGB(0, 0, 0, intValue2, 1.0F));
    int intValue4 = computeCount(11842740, intValue, floatValue);
    int intValue5 = max(((125.0F + 95.0F * floatValue) * 1.0F));
    FontFamily.WATERCLIENT.msdf("q", 208.0F, 116.55F, 7.5F, intValue5 << 24 | intValue4);
    float floatValue2 = Math.max(4.0F, (203.0F + width2 - 5.0F) - 219.5F);
    Render2D.getMatrices(drawContext, 217.5F, 113.0F, floatValue2 + 2.0F, 14.0F);
    if (elementCodec2.isEmpty()) {
      FontFamily.MONTSERRAT_MEDIUM.draw(
          "Search...", 219.5F, 116.0F, 7.0F, getRGB(255, 255, 255, 95, 1.0F));
    } else {
      float floatValue3 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec2, 7.0F);
      float floatValue4 = Math.max(0.0F, floatValue3 - floatValue2 + 4.0F);
      FontFamily.MONTSERRAT_MEDIUM.draw(
          elementCodec2, 219.5F - floatValue4, 116.0F, 7.0F, getRGB(255, 255, 255, 235, 1.0F));
      float floatValue5 = (float) (Math.sin(System.currentTimeMillis() / 200.0) * 0.5 + 0.5);
      intValue2 = Math.round(70.0F + 185.0F * floatValue5);
      Render2D.applyRender2DWithAmountAmountAmount(
          (219.5F - floatValue4 + floatValue3),
          115.5F,
          0.6F,
          9.0F,
          0.0F,
          getRGB(255, 255, 255, intValue2, 1.0F));
    }
    Render2D.disableScissor(drawContext);
  }

  private static void getMatrices(
      DrawContext drawContext,
      SharedGuiInput sharedGuiInput,
      SharedPlayerGuiState sharedPlayerGuiState,
      ThemePaletteState themePaletteState) {
    WorldGuiRenderer.ensureInitialized();
    ThemePreset[] themePresetArray = ThemePreset.values();
    int intValue = (themePresetArray.length + 1) / 2;
    float floatValue = Math.max(0.0F, (intValue * 38.0F - 3.0F) - 280.0F + 8.0F);
    float amountAndThemesScroll = sharedGuiInput.getAmountAndThemesScroll();
    float floatValue3 = max(amountAndThemesScroll, 0.0F, floatValue);
    String text = sharedPlayerGuiState.identityKey();
    String text2 =
        sharedPlayerGuiState.selectedTheme() == null ? "" : sharedPlayerGuiState.selectedTheme();
    Render2D.getMatrices(drawContext, 197.0F, 107.0F, 308.0F, 280.0F);
    boolean flag = WorldGuiRenderer.canScaleX(drawContext, 107.0F, 280.0F);
    sharedGuiInput.senaryGetAmount();
    for (int index = 0; index < themePresetArray.length; index++) {
      ThemePreset themePreset = themePresetArray[index];
      int intValue2 = index % 2;
      int intValue3 = index / 2;
      float x = intValue2 == 0 ? 201.0F : 352.5F;
      float floatValue4 = 111.0F + intValue3 * 38.0F + 0.0F - floatValue3;
      if (!(floatValue4 + 35.0F < 102.0F)
          && !(floatValue4 > 392.0F)
          && !(sharedGuiInput.getContentAlpha() < 0.001F)) {
        float floatValue5 = Math.min(1.0F, 1.6666666F);
        if (false) {
          amountAndThemesScroll = 0.0F;
        } else {
          amountAndThemesScroll = 0.99999994F;
        }
        boolean flag2 = false;
        float y;
        float floatValue6 = Math.max(y = floatValue4 + (1.0F - floatValue5) * 6.0F, 107.0F);
        float floatValue7 = Math.min(y + 35.0F, 387.0F);
        boolean flag3 =
            flag2 && flag && floatValue7 - floatValue6 > 0.5F && WorldGuiRenderer.canScaleX();
        float floatValue8 = 1.0F;
        if (flag2) {
          if (!flag3) {
            floatValue8 = 1.0F * (floatValue5 * floatValue5);
          }
          float y2 = y + 17.5F;
          drawContext.getMatrices().pushMatrix();
          drawContext.getMatrices().translate((x + 74.25F), y2);
          drawContext
              .getMatrices()
              .scale((0.85F + 0.15F * floatValue5), (0.85F + 0.15F * floatValue5));
          drawContext.getMatrices().translate(-(x + 74.25F), -y2);
        }
        String text3 = themePreset.name();
        boolean flag4 = themePreset.name().equals(text2);
        float floatValue9 = selectAnim(text, text3, flag4);
        float floatValue10 = 40.0F * floatValue8;
        Render2D.applyRender2DWithAmountAmountAmount(
            x, y, 148.5F, 35.0F, 4.0F, getRGB(0, 0, 0, floatValue10));
        float floatValue11 = 14.0F * (1.0F - floatValue9) * floatValue8;
        if (floatValue11 > 0.5F) {
          int intValue4 = getRGB(255, 255, 255, floatValue11);
          Render2D.applyRender2D(x, y, intValue4);
        }
        if (floatValue9 > 0.01F) {
          int colorTopLeft = themePaletteState.gradientA(185.0F * floatValue9 * floatValue8);
          int colorBottomRight = themePaletteState.gradientB(185.0F * floatValue9 * floatValue8);
          Render2D.applyRender2D(
              x + 2.0F,
              y + 3.0F,
              1.0F,
              29.0F,
              6.0F,
              colorTopLeft,
              colorTopLeft,
              colorBottomRight,
              colorBottomRight);
          int colorTopLeft2 = themePaletteState.gradientA(110.0F * floatValue9 * floatValue8);
          int colorBottomRight2 = themePaletteState.gradientB(110.0F * floatValue9 * floatValue8);
          int intValue5 = themePaletteState.gradientA(255.0F) & 16777215;
          int intValue6 = themePaletteState.gradientB(255.0F) & 16777215;
          int intValue7 = computeCount(intValue5, intValue6, 0.5F);
          float floatValue12 = 110.0F * floatValue9 * floatValue8;
          int colorTopRight = computeCount(intValue7, floatValue12);
          Render2D.applyRender2D(
              x,
              y,
              148.5F,
              35.0F,
              4.0F,
              4.0F,
              4.0F,
              4.0F,
              0.7F,
              colorTopLeft2,
              colorTopRight,
              colorBottomRight2,
              colorTopRight);
        }
        FontFamily MONTSERRAT_MEDIUM = FontFamily.MONTSERRAT_MEDIUM;
        String elementCodec = themePreset.displayName();
        float floatValue13 = y + 6.0F;
        float floatValue14 = (200.0F + 20.0F * floatValue9) * floatValue8;
        MONTSERRAT_MEDIUM.draw(
            elementCodec,
            (x + 8.0F + floatValue9 * 3.0F),
            floatValue13,
            7.0F,
            getRGB(255, 255, 255, floatValue14));
        if (floatValue9 > 0.01F) {
          Render2D.applyRender2DWithAmountAmountAmount(
              x + 148.5F - 9.0F,
              y + 8.5F,
              3.0F,
              3.0F,
              1.5F,
              themePaletteState.accentBright(220.0F * floatValue9 * floatValue8));
        }
        int[] intValues =
            themePreset.palette().length >= 2 ? themePreset.palette() : themePreset.shades();
        float y4 = y + 35.0F - 9.0F - 7.0F;
        int intValue8 = Math.min(intValues.length, 5);
        for (int index2 = 0; index2 < intValue8; index2++) {
          float x2 = x + 8.0F + index2 * 12.0F;
          int intValue9 = intValues[index2];
          float floatValue15 = 235.0F * floatValue8;
          Render2D.applyRender2DWithAmountAmountAmount(
              x2, y4, 9.0F, 9.0F, 3.0F, computeCount(intValue9, floatValue15));
        }
        if (flag2) {
          drawContext.getMatrices().popMatrix();
        }
      }
    }
    sharedGuiInput.primaryInitialize();
    Render2D.disableScissor(drawContext);
    if (flag) {
      WorldGuiRenderer.resetEnabled(drawContext);
    }
    if (floatValue > 0.5F) {
      float floatValue16 = 280.0F / Math.max((intValue * 38.0F - 3.0F), 280.0F);
      float floatValue17 = max(floatValue16, 0.0F, 1.0F);
      float height2 = max((274.0F * floatValue17), 12.0F, 274.0F);
      float floatValue18 = Math.max(0.0F, 274.0F - height2);
      float floatValue19 = floatValue3 / Math.max(floatValue, 1.0F);
      float floatValue20 = max(floatValue19, 0.0F, 1.0F);
      Render2D.applyRender2DWithAmountAmountAmount(
          505.25F, 110.0F, 1.25F, 274.0F, 1.0F, getRGB(255, 255, 255, 18.0F));
      applyRender2DWithThemePaletteStateAmountAmount(
          themePaletteState,
          505.25F,
          (110.0F + floatValue18 * floatValue20),
          1.25F,
          height2,
          1.0F,
          165.0F);
    }
  }

  private static float computeHashCodeForMONTSERRAT_MEDIUM(SharedSettingState sharedSettingState) {
    float floatValue = FontFamily.MONTSERRAT_MEDIUM.width(sharedSettingState.name(), 6.5F);
    float floatValue2 = FontFamily.MONTSERRAT_MEDIUM.width(sharedSettingState.value(), 6.0F);
    WorldGuiRenderer.ensureInitialized();
    float floatValue3;
    switch (sharedSettingState.type()) {
      case "s":
        floatValue3 = Math.max(100.0F, 6.0F + floatValue + 6.0F + floatValue2 + 6.0F);
        break;
      case "b":
        floatValue3 = 6.0F + floatValue + 6.0F + 19.1F + 4.0F;
        break;
      case "m":
      case "n":
      case "k":
        floatValue3 = 6.0F + floatValue + 6.0F + floatValue2 + 10.0F + 8.0F;
        break;
      case "u":
        floatValue3 = 6.0F + floatValue + 6.0F + Math.max(34.0F, floatValue2 + 14.0F) + 4.0F + 4.0F;
        break;
      case "p":
        floatValue3 = FontFamily.MONTSERRAT_MEDIUM.width(sharedSettingState.name(), 6.0F) + 48.0F;
        break;
      case "c":
        floatValue3 =
            6.0F
                + floatValue
                + 6.0F
                + 8.0F
                + 4.0F
                + FontFamily.MONTSERRAT_MEDIUM.width(sharedSettingState.value(), 5.5F)
                + 10.0F
                + 8.0F;
        break;
      case "x":
        floatValue3 = 6.0F + floatValue + 6.0F + 92.0F + 8.0F;
        break;
      default:
        floatValue3 = 120.0F;
    }
    return floatValue3;
  }

  private static void getRGBWithThemePaletteStateSharedSettingStateAmount(
      ThemePaletteState themePaletteState,
      SharedSettingState sharedSettingState,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    float x = floatValue + 6.0F;
    float width2 = floatValue3 - 12.0F;
    float y = floatValue2 + 16.0F;
    String elementCodec = sharedSettingState.value();
    WorldGuiRenderer.ensureInitialized();
    float floatValue5 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 6.0F);
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec,
        (floatValue + floatValue3 - 6.0F - floatValue5),
        (floatValue2 + 5.0F + 0.25F),
        6.0F,
        getRGB(255, 255, 255, (238.0F * floatValue4)));
    LegacyModulePanel.getRGB(
        sharedSettingState.name(),
        floatValue,
        floatValue2,
        (floatValue + floatValue3 - 6.0F - floatValue5) - (floatValue + 6.0F) - 6.0F,
        floatValue4);
    float floatValue6 = sharedSettingState.fraction();
    float floatValue7 = x + width2 * max(floatValue6, 0.0F, 1.0F);
    Render2D.applyRender2DWithAmountAmountAmount(
        x, y, width2, 3.0F, 1.5F, getRGB(16, 16, 16, (64.0F * floatValue4)));
    if (floatValue7 - x > 0.6F) {
      int colorTopLeft = themePaletteState.gradientA(215.0F * floatValue4);
      int colorTopRight = themePaletteState.gradientB(215.0F * floatValue4);
      Render2D.applyRender2D(
          x,
          y,
          floatValue7 - x,
          3.0F,
          1.5F,
          colorTopLeft,
          colorTopRight,
          colorTopRight,
          colorTopLeft);
      Render2D.applyRender2D(
          x,
          y,
          floatValue7 - x,
          3.0F,
          1.5F,
          0.5F,
          themePaletteState.accentBright(150.0F * floatValue4));
    }
    float x2 = Math.max(x, Math.min(x + width2 - 6.5F, floatValue7 - 3.25F));
    Render2D.applyRender2DWithAmountAmountAmount(
        x2, (y + 1.5F - 2.0F), 6.5F, 4.0F, 2.0F, getRGB(255, 255, 255, (245.0F * floatValue4)));
    Render2D.applyRender2D(
        (x2 - 0.5F),
        ((y + 1.5F - 2.0F) - 0.5F),
        7.5F,
        5.0F,
        2.0F,
        0.5F,
        getRGB(16, 16, 16, (128.0F * floatValue4)));
  }

  private static void getRGB(
      ThemePaletteState themePaletteState,
      HolyWorldEvent holyWorldEvent,
      float y,
      float floatValue) {
    ServerEventPanel.EventAppearance hashCode = ServerEventPanel.computeHashCode(holyWorldEvent);
    int[] intValues = new int[] {hashCode.r1(), hashCode.g1(), hashCode.b1()};
    int[] intValues2 = new int[] {hashCode.r2(), hashCode.g2(), hashCode.b2()};
    String text = hashCode.icon();
    getRGB(intValues, intValues2, text, y, floatValue);
    String hashCode2 = ServerEventPanel.computeHashCode(holyWorldEvent.rarity());
    WorldGuiRenderer.ensureInitialized();
    String elementCodec = "/an" + holyWorldEvent.anarchy();
    String text3 = holyWorldEvent.name();
    int intValue = getRGB(255, 255, 255, (120.0F * floatValue));
    text = "Идёт";
    draw(themePaletteState, elementCodec, text, text3, hashCode2, intValue, y, floatValue);
    if (!hashCode2.isBlank()) {
      float floatValue2 = (float) (System.currentTimeMillis() % 4400L) / 4400.0F;
      FontFamily.MONTSERRAT_MEDIUM.shimmer(
          hashCode2,
          243.0F,
          (y + 17.0F),
          5.0F,
          getRGB(255, 255, 255, (200.0F * floatValue)),
          -0.5F + floatValue2 * 2.0F,
          0.52F,
          0.9F,
          floatValue);
    }
  }

  private static void getRGB(
      ThemePaletteState themePaletteState,
      SharedSettingState sharedSettingState,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      boolean flag) {
    String elementCodec = sharedSettingState.value();
    float floatValue5 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 6.0F);
    float width2 = flag ? Math.max(34.0F, floatValue5 + 14.0F) : floatValue5 + 10.0F;
    float x = floatValue + floatValue3 - width2 - 4.0F;
    LegacyModulePanel.getRGB(
        sharedSettingState.name(),
        floatValue,
        floatValue2,
        x - (floatValue + 6.0F) - 4.0F,
        floatValue4);
    getRGB(themePaletteState, x, (floatValue2 + 2.0F), width2, floatValue4);
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec,
        x + (width2 - floatValue5) * 0.5F,
        (floatValue2 + 2.0F) + 2.5F,
        6.0F,
        themePaletteState.accentSoft(220.0F * floatValue4));
  }

  private static void drawForMONTSERRAT_MEDIUM(
      ThemePaletteState themePaletteState,
      SharedSettingState sharedSettingState,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    String elementCodec = sharedSettingState.name();
    WorldGuiRenderer.ensureInitialized();
    float floatValue5 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 6.0F);
    float floatValue6;
    if (floatValue5 > (floatValue6 = Math.max(8.0F, floatValue3 - 24.0F))) {
      floatValue5 = floatValue6;
    }
    float floatValue7 = (floatValue + floatValue3 * 0.5F) - floatValue5 * 0.5F;
    int intValue = themePaletteState.accentSoft(210.0F * floatValue4);
    int intValue2 = themePaletteState.accentSoft(55.0F * floatValue4);
    float width2 = Math.max(0.0F, floatValue7 - 6.0F - (floatValue + 4.0F));
    float x = floatValue7 + floatValue5 + 6.0F;
    float width3 = Math.max(0.0F, floatValue + floatValue3 - 4.0F - x);
    if (width2 > 1.0F) {
      Render2D.applyRender2DWithAmountAmountAmount(
          (floatValue + 4.0F), (floatValue2 + 9.0F), width2, 1.0F, 0.5F, intValue2);
    }
    if (width3 > 1.0F) {
      Render2D.applyRender2DWithAmountAmountAmount(
          x, (floatValue2 + 9.0F), width3, 1.0F, 0.5F, intValue2);
    }
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec, floatValue7, (floatValue2 + 9.0F - 3.0F), 6.0F, intValue);
  }

  private static void getGlowRenderer(
      ThemePaletteState themePaletteState,
      float x,
      float y,
      float width2,
      float height2,
      float floatValue,
      float floatValue2) {
    WorldGuiRenderer.ensureInitialized();
    themePaletteState.glowBlend();
    if (true) {
      themePaletteState.glowIntensity();
      themePaletteState.glowRadius();
      if (true) {
        float[] radii = new float[] {floatValue, floatValue, floatValue, floatValue};
        int intValue = themePaletteState.primaryColor();
        GlowCommand glow =
            new GlowCommand(
                    x,
                    y,
                    width2,
                    height2,
                    radii,
                    intValue,
                    1.0F,
                    10.0F,
                    max(floatValue2, 0.0F, 1.0F) * 1.0F)
                .withSecondColor(
                    themePaletteState.secondaryColor(), themePaletteState.colorOffset())
                .withPalette(
                    themePaletteState.palette6(),
                    themePaletteState.phase(),
                    themePaletteState.styleId(),
                    themePaletteState.closed());
        Render2D.getGlowRenderer(glow);
      }
    }
  }

  private static void applyRender2D(
      ThemePaletteState themePaletteState,
      String id,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    WorldGuiRenderer.ensureInitialized();
    if (!(floatValue4 <= 0.0F) && text != null && !text.isEmpty()) {
      int colorTopLeft =
          themePaletteState.gradientColor(
              ((floatValue5 < 0.0F ? 0.0F : (floatValue5 > 1.0F ? 1.0F : floatValue5)) * 0.42F),
              floatValue4);
      int colorTopRight =
          themePaletteState.gradientColor(
              (0.28F
                  + (floatValue5 < 0.0F ? 0.0F : (floatValue5 > 1.0F ? 1.0F : floatValue5))
                      * 0.72F),
              floatValue4);
      Render2D.applyRender2D(
          id,
          text,
          floatValue,
          floatValue2,
          floatValue3,
          colorTopLeft,
          colorTopRight,
          colorTopRight,
          colorTopLeft);
    }
  }

  private static List<HolyWorldEvent> getHolyWorldEventSnapshot() {
    var arrayList =
        new ArrayList<>(HolyWorldEventPoller.INSTANCE.getHolyWorldEventSnapshot().current());
    arrayList.sort(
        Comparator.comparingInt(HolyWorldEvent::anarchy).thenComparing(HolyWorldEvent::name));
    return arrayList;
  }

  private static void applyRender2DWithThemePaletteStateAmountAmount(
      ThemePaletteState themePaletteState,
      float x,
      float y,
      float width2,
      float height2,
      float floatValue,
      float floatValue2) {
    WorldGuiRenderer.ensureInitialized();
    if (!(width2 <= 0.0F) && !(height2 <= 0.0F) && !(floatValue2 <= 0.0F)) {
      int colorTopLeft = themePaletteState.gradientColor(0.0F, floatValue2);
      int colorBottomRight = themePaletteState.gradientColor(1.0F, floatValue2);
      Render2D.applyRender2D(
          x,
          y,
          width2,
          height2,
          floatValue,
          colorTopLeft,
          colorTopLeft,
          colorBottomRight,
          colorBottomRight);
    }
  }

  private static void applySharedGuiRenderer(ThemePaletteState themePaletteState, int paletteSlot) {
    float floatValue = max(themePaletteState);
    ThemePaletteState themePaletteState2 = themePaletteState;
    getGlowRenderer(themePaletteState, 80.0F, 102.0F, 430.0F, 290.0F, floatValue, 1.0F);
    themePaletteState2 = themePaletteState;
    applySharedGuiRenderer(
        themePaletteState, paletteSlot, 80.0F, 102.0F, 430.0F, 290.0F, floatValue, 1.0F);
  }

  private static void getRGB(boolean flag) {
    float floatValue =
        FontFamily.MONTSERRAT_MEDIUM.width(
            (flag ? "Редких шахт сейчас нет" : "Событий пока нет"), 6.5F);
    FontFamily.MONTSERRAT_MEDIUM.draw(
        (flag ? "Редких шахт сейчас нет" : "Событий пока нет"),
        197.0F + (308.0F - floatValue) * 0.5F,
        244.0F,
        6.5F,
        getRGB(255, 255, 255, 115.0F));
  }

  private static void getRGB(
      ThemePaletteState themePaletteState, HolyWorldMine holyWorldMine, float y, float floatValue) {
    int[] countArray = ServerEventPanel.computeCountArray(holyWorldMine.rarity());
    int[] countArray2 = ServerEventPanel.computeCountArray(countArray);
    String text = "i";
    getRGB(countArray, countArray2, text, y, floatValue);
    WorldGuiRenderer.ensureInitialized();
    int append = ServerEventPanel.getAppend(holyWorldMine);
    long timestamp2 = HolyWorldEventPoller.INSTANCE.computeTimestamp(holyWorldMine);
    String text2 =
        timestamp2 > 0L ? ServerEventPanel.computeString((int) timestamp2) : "Обновляется";
    String text3 =
        holyWorldMine.serverRuName().isBlank() ? "Анархия-" + append : holyWorldMine.serverRuName();
    String text4 = holyWorldMine.rarity();
    if (!holyWorldMine.nextRarity().isBlank()
        && !holyWorldMine.nextRarity().equalsIgnoreCase(holyWorldMine.rarity())) {
      text4 = text4 + "  →  " + holyWorldMine.nextRarity();
    }
    String elementCodec = "/an" + append;
    String text5 = text3;
    String text6 = text4;
    int intValue = countArray[0];
    int intValue2 = countArray[1];
    int intValue3 = countArray[2];
    intValue = getRGB(intValue, intValue2, intValue3, (200.0F * floatValue));
    text = text2;
    text5 = text3;
    text6 = text4;
    draw(themePaletteState, elementCodec, text2, text3, text4, intValue, y, floatValue);
  }

  static LegacyCategory isBlankWithString(String text) {
    WorldGuiRenderer.ensureInitialized();
    if (text != null && !text.isBlank()) {
      try {
        return LegacyCategory.valueOf(text.toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException failure) {
        return null;
      }
    } else {
      return null;
    }
  }

  public static float[] computeHashCode(SharedGuiInput sharedGuiInput) {
    WorldGuiRenderer.ensureInitialized();
    SharedGuiRenderer.PopupLayout popupLayout = getAmount(sharedGuiInput);
    if (popupLayout == null) {
      return null;
    }
    float floatValue = popupLayout.px();
    float floatValue2 = popupLayout.py();
    float floatValue3 = floatValue + popupLayout.width();
    float floatValue4 = floatValue2 + popupLayout.height();
    var list = popupLayout.rows();
    if (!list.isEmpty()) {
      float floatValue5 = popupLayout.px() + 5.0F;
      float floatValue6 = popupLayout.width() - 10.0F;
      float floatValue7 = Math.max(0.0F, popupLayout.contentH() - popupLayout.bodyViewH());
      float amountAndPopupScroll = sharedGuiInput.getAmountAndPopupScroll();
      float floatValue8 = max(amountAndPopupScroll, 0.0F, floatValue7);
      float floatValue9 = popupLayout.py() + 7.0F - floatValue8;
      for (SharedSettingState sharedSettingState :
          (java.lang.Iterable<SharedSettingState>) (java.lang.Iterable<?>) list) {
        if (sharedSettingState.open()) {
          if (computeHashCode(sharedSettingState)) {
            float floatValue10 = floatValue9;
            float[] floatValues;
            if ((floatValues =
                    computeHashCode(sharedSettingState, floatValue5, floatValue10, floatValue6))
                != null) {
              floatValue = Math.min(floatValue, floatValues[0]);
              floatValue2 = Math.min(floatValue2, floatValues[1]);
              floatValue3 = Math.max(floatValue3, floatValues[0] + floatValues[2]);
              floatValue4 = Math.max(floatValue4, floatValues[1] + floatValues[3]);
            }
          }
        }
        floatValue9 += computeHashCodeWithSharedSettingState(sharedSettingState) + 4.0F;
      }
    }
    float floatValue11 = Math.max(6.0F, sharedGuiInput.getThemePaletteState().glowRadius()) + 8.0F;
    return new float[] {
      floatValue - floatValue11,
      floatValue2 - floatValue11,
      floatValue3 - floatValue + floatValue11 * 2.0F,
      floatValue4 - floatValue2 + floatValue11 * 2.0F
    };
  }

  private static float selectAnim(String text, String text2, boolean flag) {
    WorldGuiRenderer.ensureInitialized();
    if (SMOOTH_STEP_ANIMATIONS_BY_STRINGMap.size() > 512) {
      SMOOTH_STEP_ANIMATIONS_BY_STRINGMap.clear();
    }
    SmoothStepAnimation ifAbsent =
        SMOOTH_STEP_ANIMATIONS_BY_STRINGMap.computeIfAbsent(
            text + "|" + text2, text3 -> getAnimation());
    ifAbsent.applyAnimation(flag ? AnimationDirection.FORWARDS : AnimationDirection.BACKWARDS);
    return ifAbsent.matchesStateAndTimestamp().floatValue();
  }

  private static float enableAnim(String text, String text2, boolean flag) {
    WorldGuiRenderer.ensureInitialized();
    if (SMOOTH_STEP_ANIMATIONS_BY_STRING.size() > 512) {
      SMOOTH_STEP_ANIMATIONS_BY_STRING.clear();
    }
    SmoothStepAnimation ifAbsent =
        SMOOTH_STEP_ANIMATIONS_BY_STRING.computeIfAbsent(
            text + "|" + text2, text3 -> getAnimation());
    ifAbsent.applyAnimation(flag ? AnimationDirection.FORWARDS : AnimationDirection.BACKWARDS);
    return ifAbsent.matchesStateAndTimestamp().floatValue();
  }

  private static int computeCount(int intValue, float floatValue) {
    WorldGuiRenderer.ensureInitialized();
    int intValue2 = max(floatValue);
    return intValue2 <= 0 ? 0 : intValue2 << 24 | intValue & 16777215;
  }

  static {
    LegacyCategory[] legacyCategoryArray;
    LegacyCategory[] LEGACY_CATEGORY_ARRAY2 = legacyCategoryArray = new LegacyCategory[5];
    legacyCategoryArray[0] = LegacyCategory.COMBAT;
    LEGACY_CATEGORY_ARRAY2[1] = LegacyCategory.VISUALS;
    LEGACY_CATEGORY_ARRAY2[2] = LegacyCategory.DISPLAY;
    LEGACY_CATEGORY_ARRAY2[3] = LegacyCategory.UTILS;
    LEGACY_CATEGORY_ARRAY2[4] = LegacyCategory.DONUT;
    LEGACY_CATEGORY_ARRAY = LEGACY_CATEGORY_ARRAY2;
  }

  private record PopupLayout(
      List<SharedSettingState> rows,
      List<SettingWidget> widgets,
      float px,
      float py,
      float width,
      float height,
      float bodyViewH,
      float contentH,
      float t) {
    public List<SharedSettingState> rows() {
      return this.rows;
    }

    public List<SettingWidget> widgets() {
      return this.widgets;
    }

    public float px() {
      return this.px;
    }

    public float py() {
      return this.py;
    }

    public float width() {
      return this.width;
    }

    public float height() {
      return this.height;
    }

    public float bodyViewH() {
      return this.bodyViewH;
    }

    public float contentH() {
      return this.contentH;
    }

    public float t() {
      return this.t;
    }
  }
}
