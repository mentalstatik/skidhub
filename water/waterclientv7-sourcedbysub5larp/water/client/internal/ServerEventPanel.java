package water.client.internal;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public final class ServerEventPanel {
  private final List<ServerEventPanel.EventHitbox> eventHitboxs = new ArrayList<>();
  private final Map<String, Long> longValuesByString = new HashMap<>();
  private final Map<String, ServerEventPanel.EventRow> eventRowsByString = new LinkedHashMap<>();
  private final UiDrawing uiDrawing = new UiDrawing();
  private float amount;
  private float primaryAmount;
  private float secondaryAmount;
  private long updatedAtMillis;
  private boolean enabled;
  private float tertiaryAmount;
  private long updatedAtMillisTimestamp;
  private ServerEventPanel.Tab tab;
  private final float[] amountArray;
  private final float[] primaryAmountArray;
  private final List<ServerEventPanel.MineHitbox> mineHitboxs;
  private final Map<String, ServerEventPanel.MineRow> mineRowsByString;
  private ServerEventPanel.Tab primaryTab;
  private float quaternaryAmount;
  private float quinaryAmount;
  private float senaryAmount;

  public ServerEventPanel() {
    this.updatedAtMillis = System.currentTimeMillis();
    this.enabled = false;
    this.tertiaryAmount = 0.0F;
    this.updatedAtMillisTimestamp = System.currentTimeMillis();
    this.tab = ServerEventPanel.Tab.EVENTS;
    this.amountArray = new float[4];
    this.primaryAmountArray = new float[4];
    this.mineHitboxs = new ArrayList<>();
    this.mineRowsByString = new LinkedHashMap<>();
    Object value = null;
    this.primaryTab = (ServerEventPanel.Tab) value;
    this.quaternaryAmount = 1.0F;
    this.quinaryAmount = 1.0F;
    this.senaryAmount = 0.0F;
  }

  private static float max(float floatValue, float floatValue2) {
    return Math.max(0.0F, Math.min(floatValue2, floatValue));
  }

  private static String computeString(HolyWorldEvent holyWorldEvent2) {
    return holyWorldEvent2.anarchy() + "|" + holyWorldEvent2.name();
  }

  public void clear() {
    this.amount = 0.0F;
    this.primaryAmount = 0.0F;
    long updatedAtMillis2;
    long updatedAtMillisTimestamp2 = updatedAtMillis2 = System.currentTimeMillis();
    this.updatedAtMillis = updatedAtMillis2;
    this.updatedAtMillisTimestamp = updatedAtMillisTimestamp2;
    this.eventRowsByString.clear();
    this.mineRowsByString.clear();
  }

  private static String computeString(String text) {
    return text == null ? "" : text.toLowerCase(Locale.ROOT);
  }

  private void computeAmount(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    LegacyClickGuiScreen.ensureInitialized();
    ServerEventPanel serverEventPanel = this;
    this.updateQuaternaryAmount(floatValue5);
    long longValue = System.currentTimeMillis();
    float floatValue6 = floatValue4 * this.computeAmount(longValue);
    float quaternaryAmount2 = this.quaternaryAmount;
    float floatValue7 = floatValue6 * computeAmount(quaternaryAmount2);
    if (this.tab == ServerEventPanel.Tab.MINES) {
      serverEventPanel = this;
      this.clear(
          drawContext,
          (floatValue + 117.0F),
          (floatValue2 + 5.0F),
          (floatValue3 - 122.0F),
          floatValue7,
          floatValue5);
    } else {
      serverEventPanel = this;
      this.clearForINSTANCE(
          drawContext,
          (floatValue + 117.0F),
          (floatValue2 + 5.0F),
          (floatValue3 - 122.0F),
          floatValue7,
          floatValue5);
    }
  }

  public void applyServerEventPanel(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    float floatValue6 = 1.0F - (float) Math.exp(-floatValue5 * 14.0F);
    this.amount = (this.amount + (this.primaryAmount - this.amount) * floatValue6);
    if (Math.abs(this.primaryAmount - this.amount) < 0.05F) {
      this.amount = this.primaryAmount;
    }
    if (this.enabled) {
      if (this.tertiaryAmount > 0.0F) {
        this.tertiaryAmount = (this.tertiaryAmount - floatValue5);
        float floatValue7 = floatValue4 * Math.max(0.0F, this.tertiaryAmount / 0.15F);
        this.computeAmount(
            drawContext, floatValue, floatValue2, floatValue3, floatValue7, floatValue5);
      }
    } else {
      this.computeAmount(
          drawContext, floatValue, floatValue2, floatValue3, floatValue4, floatValue5);
    }
  }

  private static int getRGB(int intValue, int intValue2, int intValue3, float floatValue) {
    int intValue4 = Math.max(0, Math.min(255, Math.round(floatValue)));
    return intValue4 == 0 ? 0 : new Color(intValue, intValue2, intValue3, intValue4).getRGB();
  }

  public static ServerEventPanel.EventAppearance computeHashCode(HolyWorldEvent holyWorldEvent2) {
    switch (holyWorldEvent2.status() == null
        ? ""
        : holyWorldEvent2.status().toUpperCase(Locale.ROOT)) {
      case "MINE":
        return new ServerEventPanel.EventAppearance("i", 140, 120, 80, 100, 85, 55);
      case "SNOWQUARRY":
        return new ServerEventPanel.EventAppearance("c", 60, 160, 90, 40, 120, 60);
      case "SHIP":
        return new ServerEventPanel.EventAppearance("j", 70, 130, 200, 40, 90, 150);
      case "JAYCOB":
        return new ServerEventPanel.EventAppearance("b", 150, 110, 60, 110, 80, 40);
      case "AIRDROP":
        return new ServerEventPanel.EventAppearance("a", 80, 140, 100, 50, 100, 70);
      case "METEOR":
      case "METEOR_RAIN":
        return new ServerEventPanel.EventAppearance("g", 100, 100, 110, 50, 50, 60);
      case "BEACON":
        return new ServerEventPanel.EventAppearance("f", 100, 40, 160, 170, 90, 230);
      case "VOLCANO":
        return new ServerEventPanel.EventAppearance("h", 200, 50, 30, 240, 140, 40);
      default:
        String text = holyWorldEvent2.name();
        String text2 = computeString(text);
        if (text2.contains("вулкан")) {
          return new ServerEventPanel.EventAppearance("h", 200, 50, 30, 240, 140, 40);
        } else if (text2.contains("маяк")) {
          return new ServerEventPanel.EventAppearance("f", 100, 40, 160, 170, 90, 230);
        } else if (text2.contains("метеор")) {
          return new ServerEventPanel.EventAppearance("g", 100, 100, 110, 50, 50, 60);
        } else if (text2.contains("адск") || text2.contains("резн")) {
          return new ServerEventPanel.EventAppearance("e", 160, 30, 30, 100, 15, 20);
        } else if (text2.contains("гейзер")) {
          return new ServerEventPanel.EventAppearance("c", 40, 90, 200, 80, 180, 240);
        } else if (text2.contains("сундук")) {
          return new ServerEventPanel.EventAppearance("b", 130, 130, 140, 180, 180, 190);
        } else if (text2.contains("шахт") || text2.contains("mine")) {
          return new ServerEventPanel.EventAppearance("i", 140, 120, 80, 100, 85, 55);
        } else if (text2.contains("аир") || text2.contains("air") || text2.contains("дроп")) {
          return new ServerEventPanel.EventAppearance("a", 80, 140, 100, 50, 100, 70);
        } else if (text2.contains("клевер") || text2.contains("удач")) {
          return new ServerEventPanel.EventAppearance("c", 60, 160, 80, 40, 120, 55);
        } else if (text2.contains("клад") || text2.contains("казн")) {
          return new ServerEventPanel.EventAppearance("j", 180, 160, 60, 140, 120, 40);
        } else {
          return text2.contains("алтар")
              ? new ServerEventPanel.EventAppearance("b", 130, 130, 140, 180, 180, 190)
              : new ServerEventPanel.EventAppearance("d", 140, 140, 150, 180, 180, 190);
        }
    }
  }

  public boolean matchesAmountArray(float floatValue, float floatValue2) {
    float[] amountArray2 = this.amountArray;
    float[] floatValues = amountArray2;
    float[] floatValues2 = amountArray2;
    if (matchesAmountArray(floatValues2, floatValue, floatValue2)) {
      ServerEventPanel.Tab EVENTS2 = ServerEventPanel.Tab.EVENTS;
      this.setPrimaryTab(EVENTS2);
      return true;
    }
    floatValues = this.primaryAmountArray;
    float[] floatValues3 = floatValues;
    if (matchesAmountArray(floatValues3, floatValue, floatValue2)) {
      ServerEventPanel.Tab MINES2 = ServerEventPanel.Tab.MINES;
      this.setPrimaryTab(MINES2);
      return true;
    }
    if (this.tab == ServerEventPanel.Tab.MINES) {
      for (ServerEventPanel.MineHitbox mineHitbox : this.mineHitboxs) {
        if (mineHitbox.contains(floatValue, floatValue2)) {
          int intValue = mineHitbox.anarchy();
          sendChatCommand(intValue);
          return true;
        }
      }
      return false;
    } else {
      for (ServerEventPanel.EventHitbox eventHitbox : this.eventHitboxs) {
        if (eventHitbox.contains(floatValue, floatValue2)) {
          int intValue2 = eventHitbox.anarchy();
          sendChatCommand(intValue2);
          return true;
        }
      }
      return false;
    }
  }

  public void setPrimaryTab() {
    ServerEventPanel.Tab MINES2 = ServerEventPanel.Tab.MINES;
    this.setPrimaryTab(MINES2);
  }

  public void setPrimaryTabForServerEventPanel() {
    ServerEventPanel.Tab EVENTS2 = ServerEventPanel.Tab.EVENTS;
    this.setPrimaryTab(EVENTS2);
  }

  public void updatePrimaryAmount(double doubleValue, float floatValue) {
    float floatValue2 = Math.max(0.0F, this.secondaryAmount - floatValue + 18.0F);
    float floatValue3 = this.primaryAmount - (float) doubleValue * 16.0F;
    this.primaryAmount = max(floatValue3, floatValue2);
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  private static int getCount(ServerEventPanel.EventRow eventRow) {
    return !eventRow.enabled && eventRow.updatedAtMillis == 0L
        ? HolyWorldEventPoller.INSTANCE.getCount()
        : eventRow.max();
  }

  private float computeAmount(long longValue) {
    float floatValue = (float) (longValue - this.updatedAtMillisTimestamp) / 240.0F;
    float floatValue2 = max(floatValue, 1.0F);
    return floatValue2 * floatValue2 * (3.0F - 2.0F * floatValue2);
  }

  private void clear(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    HolyWorldMineSnapshot holyWorldMineSnapshot =
        HolyWorldEventPoller.INSTANCE.getHolyWorldMineSnapshot();
    this.mineHitboxs.clear();
    ServerEventPanel serverEventPanel = this;
    this.matchesTimestamp(holyWorldMineSnapshot);
    Render2D.getMatrices(drawContext, floatValue, floatValue2, floatValue3, 338.0F);
    GuiRenderTransform.capture(drawContext, floatValue, floatValue2, floatValue3, 338.0F, 12.0F);
    float y2 = (floatValue2 + 5.0F) - this.amount;
    serverEventPanel = this;
    float floatValue6 =
        this.renderMinesList(drawContext, floatValue, y2, floatValue3, floatValue4, floatValue5);
    if (holyWorldMineSnapshot.mines().isEmpty()) {
      if (this.mineRowsByString.isEmpty()) {
        String text;
        if (holyWorldMineSnapshot.online()) {
          text = "Редких шахт сейчас нет";
        } else {
          String text2 = holyWorldMineSnapshot.error();
          text = isBlank(text2);
        }
        float floatValue7 = FontFamily.MONTSERRAT_MEDIUM.width(text, 6.5F);
        FontFamily.MONTSERRAT_MEDIUM.draw(
            text,
            (floatValue + (floatValue3 - floatValue7) * 0.5F),
            (floatValue2 + 169.0F),
            6.5F,
            getRGB(255, 255, 255, (115.0F * floatValue4)));
      }
    }
    this.secondaryAmount = Math.max(0.0F, floatValue6 - y2);
    float floatValue8 = Math.max(0.0F, this.secondaryAmount - 338.0F + 18.0F);
    float primaryAmount2 = this.primaryAmount;
    this.primaryAmount = max(primaryAmount2, floatValue8);
    float amount2 = this.amount;
    this.amount = max(amount2, floatValue8);
    GuiRenderTransform.reset();
    Render2D.disableScissor(drawContext);
    serverEventPanel = this;
    this.getRGB(floatValue, floatValue2, floatValue3, floatValue4);
  }

  private void computeString(HolyWorldEventSnapshot holyWorldEventSnapshot) {
    HashSet hashSet = new HashSet();
    long updatedAtMillis2 = System.currentTimeMillis();
    ServerEventPanel serverEventPanel = this;
    boolean flag = this.matchesTimestamp(updatedAtMillis2);
    int index = 0;
    for (HolyWorldEvent holyWorldEvent2 : holyWorldEventSnapshot.current()) {
      String text = computeString(holyWorldEvent2);
      hashSet.add(text);
      ServerEventPanel.EventRow eventRow = this.eventRowsByString.get(text);
      if (eventRow == null) {
        eventRow = new ServerEventPanel.EventRow(holyWorldEvent2, "current");
        int intValue = index++;
        serverEventPanel = this;
        this.setUpdatedAtMillis(eventRow, updatedAtMillis2, flag, intValue);
        this.eventRowsByString.put(text, eventRow);
      } else {
        eventRow.getCount(holyWorldEvent2, "current");
      }
    }
    for (HolyWorldEvent holyWorldEvent3 : holyWorldEventSnapshot.nearest()) {
      String text2 = computeString(holyWorldEvent3);
      hashSet.add(text2);
      ServerEventPanel.EventRow eventRow3 = this.eventRowsByString.get(text2);
      if (eventRow3 == null) {
        eventRow3 = new ServerEventPanel.EventRow(holyWorldEvent3, "nearest");
        int intValue2 = index++;
        serverEventPanel = this;
        this.setUpdatedAtMillis(eventRow3, updatedAtMillis2, flag, intValue2);
        this.eventRowsByString.put(text2, eventRow3);
      } else {
        eventRow3.getCount(holyWorldEvent3, "nearest");
      }
    }
    for (Entry entry : this.eventRowsByString.entrySet()) {
      if (!hashSet.contains(entry.getKey())) {
        ServerEventPanel.EventRow eventRow5 = (ServerEventPanel.EventRow) entry.getValue();
        if (!eventRow5.enabled) {
          if (eventRow5.updatedAtMillis == 0L) {
            eventRow5.updatedAtMillis = updatedAtMillis2;
          } else if (updatedAtMillis2 - eventRow5.updatedAtMillis >= 10000L) {
            eventRow5.resetEnabled();
          }
        }
      }
    }
    this.eventRowsByString.values().removeIf(ServerEventPanel.EventRow::matchesState);
  }

  private static String isBlank(String text) {
    return text != null && !text.isBlank() ? "Ошибка: " + text : "Нет связи с ВДС";
  }

  private boolean matchesTimestamp(long longValue) {
    return longValue - this.updatedAtMillisTimestamp < 250L;
  }

  private void updateQuaternaryAmount(float floatValue) {
    float floatValue2 = this.primaryTab != null ? 0.0F : 1.0F;
    this.quaternaryAmount =
        (this.quaternaryAmount
            + (floatValue2 - this.quaternaryAmount)
                * (1.0F - (float) Math.exp(-floatValue * 16.0F)));
    if (this.primaryTab != null) {
      if (this.quaternaryAmount <= 0.04F) {
        this.tab = this.primaryTab;
        Object value = null;
        this.primaryTab = (ServerEventPanel.Tab) value;
        this.amount = 0.0F;
        this.primaryAmount = 0.0F;
        for (ServerEventPanel.EventRow eventRow : this.eventRowsByString.values()) {
          eventRow.primaryEnabled = false;
        }
        for (ServerEventPanel.MineRow mineRow : this.mineRowsByString.values()) {
          mineRow.primaryEnabled = false;
        }
        this.quaternaryAmount = 0.0F;
      }
    }
    ServerEventPanel.Tab tab2;
    if (this.primaryTab != null) {
      tab2 = this.primaryTab;
    } else {
      tab2 = this.tab;
    }
    float floatValue3 = 1.0F - (float) Math.exp(-floatValue * 14.0F);
    float floatValue4 = tab2 == ServerEventPanel.Tab.EVENTS ? 1.0F : 0.0F;
    this.quinaryAmount = (this.quinaryAmount + (floatValue4 - this.quinaryAmount) * floatValue3);
    floatValue4 = tab2 == ServerEventPanel.Tab.MINES ? 1.0F : 0.0F;
    this.senaryAmount = (this.senaryAmount + (floatValue4 - this.senaryAmount) * floatValue3);
  }

  private float renderSection(
      DrawContext drawContext,
      String elementCodec2,
      String text,
      float floatValue,
      float y2,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    if (!elementCodec2.isBlank()) {
      FontFamily.MONTSERRAT_SEMIBOLD.draw(
          elementCodec2,
          (floatValue + 6.0F),
          y2,
          6.5F,
          getRGB(255, 255, 255, (155.0F * floatValue3)));
      y2 += 11.0F;
    }
    ArrayList arrayList = new ArrayList();
    for (ServerEventPanel.EventRow eventRow : this.eventRowsByString.values()) {
      if (text.equals(eventRow.msdfFont) && !(eventRow.getAmount() <= 0.001F)) {
        arrayList.add(eventRow);
      }
    }
    arrayList.sort(
        Comparator.comparingInt(ServerEventPanel::getCount)
            .thenComparingInt(eventRow2 -> eventRow2.holyWorldEvent.anarchy())
            .thenComparing(eventRow3 -> eventRow3.holyWorldEvent.name()));
    float floatValue5 = 1.0F - (float) Math.exp(-floatValue4 * 14.0F);
    float y3 = y2;
    for (ServerEventPanel.EventRow eventRow4 :
        (java.lang.Iterable<ServerEventPanel.EventRow>) (java.lang.Iterable<?>) arrayList) {
      float amount2 = eventRow4.getAmount();
      if (!eventRow4.primaryEnabled) {
        eventRow4.y = y3;
        eventRow4.primaryEnabled = true;
      } else {
        eventRow4.y = eventRow4.y + (y3 - eventRow4.y) * floatValue5;
        if (Math.abs(y3 - eventRow4.y) < 0.05F) {
          eventRow4.y = y3;
        }
      }
      if ((amount2 < 0.999F)) {
        Render2D.getMatrices(drawContext, floatValue, eventRow4.y, floatValue2, (31.0F * amount2));
      }
      float y4 = eventRow4.y;
      HolyWorldEvent holyWorldEvent2 = eventRow4.holyWorldEvent;
      this.getRGB(
          holyWorldEvent2,
          eventRow4,
          (floatValue + 4.0F),
          y4,
          (floatValue2 - 8.0F),
          (floatValue3 * amount2));
      if ((amount2 < 0.999F)) {
        Render2D.disableScissor(drawContext);
      }
      y3 += (31.0F * amount2) + (3.0F * amount2);
    }
    if (arrayList.isEmpty()) {
      float floatValue6 = y2 + 3.0F;
      FontFamily.MONTSERRAT_MEDIUM.draw(
          "No data",
          (floatValue + 8.0F),
          floatValue6,
          5.5F,
          getRGB(255, 255, 255, (70.0F * floatValue3)));
      return y2 + 14.0F;
    } else {
      return y3;
    }
  }

  private void matchesTimestamp(HolyWorldMineSnapshot holyWorldMineSnapshot) {
    HashSet hashSet = new HashSet();
    long updatedAtMillis2 = System.currentTimeMillis();
    ServerEventPanel serverEventPanel = this;
    boolean flag = this.matchesTimestamp(updatedAtMillis2);
    int index = 0;
    for (HolyWorldMine holyWorldMine2 : holyWorldMineSnapshot.mines()) {
      String text = computeString(holyWorldMine2);
      hashSet.add(text);
      ServerEventPanel.MineRow mineRow = this.mineRowsByString.get(text);
      if (mineRow == null) {
        mineRow = new ServerEventPanel.MineRow(holyWorldMine2);
        int intValue = index++;
        serverEventPanel = this;
        this.setUpdatedAtMillis(mineRow, updatedAtMillis2, flag, intValue);
        this.mineRowsByString.put(text, mineRow);
      } else {
        mineRow.computeTimestamp(holyWorldMine2);
      }
    }
    for (Entry entry : this.mineRowsByString.entrySet()) {
      if (!hashSet.contains(entry.getKey())) {
        ServerEventPanel.MineRow mineRow3 = (ServerEventPanel.MineRow) entry.getValue();
        if (!mineRow3.enabled) {
          if (mineRow3.updatedAtMillis == 0L) {
            mineRow3.updatedAtMillis = updatedAtMillis2;
          } else if (updatedAtMillis2 - mineRow3.updatedAtMillis >= 10000L) {
            mineRow3.resetEnabled();
          }
        }
      }
    }
    this.mineRowsByString.values().removeIf(ServerEventPanel.MineRow::matchesState);
  }

  private void getRGB(
      HolyWorldMine holyWorldMine2,
      ServerEventPanel.MineRow mineRow,
      float x2,
      float y2,
      float w2,
      float floatValue) {
    int[] intValues = computeCountArray(holyWorldMine2.rarity());
    float floatValue2 = 48.0F * floatValue;
    int intValue = 30171;
    Render2D.applyRender2DWithAmountAmountAmount(
        x2, y2, w2, 31.0F, 5.0F, getRGB(0, 0, 0, floatValue2));
    float x3 = x2 + 4.0F;
    int[] intValues2 = computeCountArray(intValues);
    int intValue2 = intValues[0];
    int intValue3 = intValues[1];
    int intValue4 = intValues[2];
    float floatValue4 = 175.0F * floatValue;
    int colorTopLeft = getRGB(intValue2, intValue3, intValue4, floatValue4);
    intValue2 = intValues2[0];
    intValue3 = intValues2[1];
    intValue4 = intValues2[2];
    floatValue4 = 175.0F * floatValue;
    int colorBottomRight = getRGB(intValue2, intValue3, intValue4, floatValue4);
    int colorTopRight = computeCount(colorTopLeft, colorBottomRight);
    Render2D.applyRender2D(
        x3,
        (y2 + 5.0F),
        31.0F,
        21.0F,
        4.0F,
        colorTopLeft,
        colorTopRight,
        colorBottomRight,
        colorTopRight);
    float[] floatValues = Render2D.glyphBounds("event-icons", "i", 14.5F);
    float floatValue7 = x3 + 15.5F - (floatValues[0] + floatValues[2]) * 0.5F;
    float floatValue8 = (y2 + 5.0F) + 10.5F - (floatValues[1] + floatValues[3]) * 0.5F;
    floatValue2 = 235.0F * floatValue;
    intValue = (short) 30171;
    Render2D.applyRender2D(
        "event-icons", "i", floatValue7, floatValue8, 14.5F, getRGB(255, 255, 255, floatValue2));
    int anarchy2 = getAppend(holyWorldMine2);
    String elementCodec2 = "/an" + anarchy2;
    float floatValue10 = FontFamily.MONTSERRAT_SEMIBOLD.width(elementCodec2, 5.0F);
    FontFamily.MONTSERRAT_SEMIBOLD.draw(
        elementCodec2,
        x2 + w2 - floatValue10 - 6.0F,
        y2 + 6.0F,
        5.0F,
        ThemeSettings.secondaryComputeCount(200.0F * floatValue));
    boolean flag = mineRow != null && (mineRow.enabled || mineRow.updatedAtMillis != 0L);
    long longValue =
        flag ? mineRow.max() : HolyWorldEventPoller.INSTANCE.computeTimestamp(holyWorldMine2);
    String elementCodec3 = longValue > 0L ? computeString((int) longValue) : "Обновляется";
    float floatValue11 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec3, 5.0F);
    floatValue2 = 120.0F * floatValue;
    intValue = (short) 30171;
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec3,
        (x2 + w2 - floatValue11 - 6.0F),
        (y2 + 17.0F),
        5.0F,
        getRGB(255, 255, 255, floatValue2));
    String text = holyWorldMine2.rarity();
    if (!holyWorldMine2.nextRarity().isBlank()
        && !holyWorldMine2.nextRarity().equalsIgnoreCase(holyWorldMine2.rarity())) {
      text = text + "  →  " + holyWorldMine2.nextRarity();
    }
    String elementCodec4 =
        holyWorldMine2.serverRuName().isBlank()
            ? "Анархия-" + anarchy2
            : holyWorldMine2.serverRuName();
    String text2 = computeString(holyWorldMine2);
    long longValue2 = System.currentTimeMillis();
    long longValue3 = this.matchesTimestamp(longValue2) ? longValue2 - 400L - 1L : longValue2;
    this.longValuesByString.putIfAbsent(text2, longValue3);
    float floatValue13 = (float) (longValue2 - this.longValuesByString.get(text2)) / 400.0F;
    float floatValue14 = max(floatValue13, 1.0F);
    floatValue2 = 225.0F * floatValue;
    intValue = (short) 30171;
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec4,
        (x3 + 31.0F + 7.0F),
        ((y2 + 15.5F - 3.5F)
            + ((y2 + 5.0F) - (y2 + 15.5F - 3.5F))
                * (floatValue14 * floatValue14 * (3.0F - 2.0F * floatValue14))),
        6.5F,
        getRGB(255, 255, 255, floatValue2));
    intValue = intValues[0];
    int intValue11 = intValues[1];
    int intValue12 = intValues[2];
    FontFamily.MONTSERRAT_MEDIUM.draw(
        text,
        (x3 + 31.0F + 7.0F),
        (y2 + 17.0F),
        5.0F,
        getRGB(
            intValue,
            intValue11,
            intValue12,
            (200.0F * floatValue * (floatValue14 * floatValue14 * (3.0F - 2.0F * floatValue14)))));
    if (mineRow == null || !mineRow.enabled) {
      this.mineHitboxs.add(new ServerEventPanel.MineHitbox(x2, y2, w2, 31.0F, anarchy2));
    }
  }

  public static int[] computeCountArray(String text) {
    String text2 = text == null ? "" : text.toLowerCase(Locale.ROOT);
    if (text2.contains("мифическ")) {
      return new int[] {170, 90, 230};
    } else if (text2.contains("легендарн")) {
      return new int[] {235, 190, 70};
    } else if (text2.contains("эпическ")) {
      return new int[] {150, 90, 220};
    } else {
      return text2.contains("редк") ? new int[] {70, 130, 235} : new int[] {150, 150, 165};
    }
  }

  public static String computeHashCode(String text) {
    if (text == null) {
      return "";
    }
    String text2;
    switch (text.toUpperCase(Locale.ROOT)) {
      case "MYTHICAL":
        text2 = "Мифический";
        break;
      case "LEGENDARY":
        text2 = "Легендарный";
        break;
      case "EPIC":
        text2 = "Эпический";
        break;
      case "RARE":
        text2 = "Редкий";
        break;
      case "NORMAL":
        text2 = "Обычный";
        break;
      default:
        text2 = "";
    }
    return text2;
  }

  private float renderMinesList(
      DrawContext drawContext,
      float floatValue,
      float y2,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    ArrayList arrayList = new ArrayList();
    for (ServerEventPanel.MineRow mineRow : this.mineRowsByString.values()) {
      if (!(mineRow.getAmount() <= 0.001F)) {
        arrayList.add(mineRow);
      }
    }
    arrayList.sort(
        Comparator.<ServerEventPanel.MineRow>comparingInt(
                mineRow2 -> getAppend(mineRow2.holyWorldMine))
            .thenComparing(mineRow3 -> mineRow3.holyWorldMine.mineName()));
    float floatValue5 = 1.0F - (float) Math.exp(-floatValue4 * 14.0F);
    float y3 = y2;
    for (ServerEventPanel.MineRow mineRow4 :
        (java.lang.Iterable<ServerEventPanel.MineRow>) (java.lang.Iterable<?>) arrayList) {
      float amount2 = mineRow4.getAmount();
      if (!mineRow4.primaryEnabled) {
        mineRow4.y = y3;
        mineRow4.primaryEnabled = true;
      } else {
        mineRow4.y = mineRow4.y + (y3 - mineRow4.y) * floatValue5;
        if (Math.abs(y3 - mineRow4.y) < 0.05F) {
          mineRow4.y = y3;
        }
      }
      if ((amount2 < 0.999F)) {
        Render2D.getMatrices(drawContext, floatValue, mineRow4.y, floatValue2, (31.0F * amount2));
      }
      float y4 = mineRow4.y;
      HolyWorldMine holyWorldMine2 = mineRow4.holyWorldMine;
      this.getRGB(
          holyWorldMine2,
          mineRow4,
          (floatValue + 4.0F),
          y4,
          (floatValue2 - 8.0F),
          (floatValue3 * amount2));
      if ((amount2 < 0.999F)) {
        Render2D.disableScissor(drawContext);
      }
      y3 += (31.0F * amount2) + (3.0F * amount2);
    }
    return y3;
  }

  private void clearForINSTANCE(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    HolyWorldEventSnapshot holyWorldEventSnapshot =
        HolyWorldEventPoller.INSTANCE.getHolyWorldEventSnapshot();
    this.eventHitboxs.clear();
    ServerEventPanel serverEventPanel = this;
    this.computeString(holyWorldEventSnapshot);
    Render2D.getMatrices(drawContext, floatValue, floatValue2, floatValue3, 338.0F);
    GuiRenderTransform.capture(drawContext, floatValue, floatValue2, floatValue3, 338.0F, 12.0F);
    float floatValue6 = (floatValue2 + 5.0F) - this.amount;
    serverEventPanel = this;
    floatValue6 =
        this.renderSection(
            drawContext,
            "",
            "current",
            floatValue,
            floatValue6,
            floatValue3,
            floatValue4,
            floatValue5);
    if (holyWorldEventSnapshot.current().isEmpty()) {
      if (this.eventRowsByString.isEmpty()) {
        String text;
        if (holyWorldEventSnapshot.online()) {
          text = "Событий пока нет";
        } else {
          String text2 = holyWorldEventSnapshot.error();
          text = isBlank(text2);
        }
        float floatValue7 = FontFamily.MONTSERRAT_MEDIUM.width(text, 6.5F);
        FontFamily.MONTSERRAT_MEDIUM.draw(
            text,
            (floatValue + (floatValue3 - floatValue7) * 0.5F),
            (floatValue2 + 169.0F),
            6.5F,
            getRGB(255, 255, 255, (115.0F * floatValue4)));
      }
    }
    this.secondaryAmount = Math.max(0.0F, floatValue6 - ((floatValue2 + 5.0F) - this.amount));
    float floatValue8 = Math.max(0.0F, this.secondaryAmount - 338.0F + 18.0F);
    float primaryAmount2 = this.primaryAmount;
    this.primaryAmount = max(primaryAmount2, floatValue8);
    float amount2 = this.amount;
    this.amount = max(amount2, floatValue8);
    GuiRenderTransform.reset();
    Render2D.disableScissor(drawContext);
    serverEventPanel = this;
    this.getRGB(floatValue, floatValue2, floatValue3, floatValue4);
  }

  private static void sendChatCommand(int intValue) {
    if (intValue > 0) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance.player != null && instance.player.networkHandler != null) {
        instance.player.networkHandler.sendChatCommand("an" + intValue);
      }
    }
  }

  private void getRGB(
      HolyWorldEvent holyWorldEvent2,
      ServerEventPanel.EventRow eventRow,
      float x2,
      float y2,
      float w2,
      float floatValue) {
    ServerEventPanel.EventAppearance eventAppearance = computeHashCode(holyWorldEvent2);
    float floatValue2 = 48.0F * floatValue;
    Render2D.applyRender2DWithAmountAmountAmount(
        x2, y2, w2, 31.0F, 5.0F, getRGB(0, 0, 0, floatValue2));
    float x3 = x2 + 4.0F;
    float floatValue4 = 175.0F * floatValue;
    int b12 = eventAppearance.b1;
    int g12 = eventAppearance.g1;
    int r12 = eventAppearance.r1;
    int colorTopLeft = getRGB(r12, g12, b12, floatValue4);
    floatValue4 = 175.0F * floatValue;
    int b22 = eventAppearance.b2;
    int g22 = eventAppearance.g2;
    int r22 = eventAppearance.r2;
    int colorBottomRight = getRGB(r22, g22, b22, floatValue4);
    int colorTopRight = computeCount(colorTopLeft, colorBottomRight);
    Render2D.applyRender2D(
        x3,
        (y2 + 5.0F),
        31.0F,
        21.0F,
        4.0F,
        colorTopLeft,
        colorTopRight,
        colorBottomRight,
        colorTopRight);
    float[] floatValues = Render2D.glyphBounds("event-icons", eventAppearance.icon, 14.5F);
    float floatValue7 = x3 + 15.5F - (floatValues[0] + floatValues[2]) * 0.5F;
    float floatValue8 = (y2 + 5.0F) + 10.5F - (floatValues[1] + floatValues[3]) * 0.5F;
    floatValue2 = 235.0F * floatValue;
    Render2D.applyRender2D(
        "event-icons",
        eventAppearance.icon,
        floatValue7,
        floatValue8,
        14.5F,
        getRGB(255, 255, 255, floatValue2));
    float floatValue10 = x3 + 31.0F + 7.0F;
    String elementCodec2 = "/an" + holyWorldEvent2.anarchy();
    float floatValue11 = FontFamily.MONTSERRAT_SEMIBOLD.width(elementCodec2, 5.0F);
    FontFamily.MONTSERRAT_SEMIBOLD.draw(
        elementCodec2,
        x2 + w2 - floatValue11 - 6.0F,
        y2 + 6.0F,
        5.0F,
        ThemeSettings.secondaryComputeCount(200.0F * floatValue));
    float floatValue12 = FontFamily.MONTSERRAT_MEDIUM.width("Идёт", 5.0F);
    floatValue7 = x2 + w2 - floatValue12 - 6.0F;
    floatValue2 = 120.0F * floatValue;
    FontFamily.MONTSERRAT_MEDIUM.draw(
        "Идёт", floatValue7, (y2 + 17.0F), 5.0F, getRGB(255, 255, 255, floatValue2));
    String elementCodec3 = computeHashCode(holyWorldEvent2.rarity());
    boolean flag = !elementCodec3.isBlank();
    float floatValue14 = y2 + 15.5F - 3.5F;
    if (flag) {
      String text = computeString(holyWorldEvent2);
      long longValue = System.currentTimeMillis();
      long longValue2 = this.matchesTimestamp(longValue) ? longValue - 400L - 1L : longValue;
      this.longValuesByString.putIfAbsent(text, longValue2);
      float floatValue15 = (float) (longValue - this.longValuesByString.get(text)) / 400.0F;
      float floatValue16 = max(floatValue15, 1.0F);
      float floatValue17 = floatValue16 * floatValue16 * (3.0F - 2.0F * floatValue16);
      FontFamily MONTSERRAT_MEDIUM = FontFamily.MONTSERRAT_MEDIUM;
      String elementCodec4 = holyWorldEvent2.name();
      floatValue2 = 225.0F * floatValue;
      MONTSERRAT_MEDIUM.draw(
          elementCodec4,
          floatValue10,
          (floatValue14 + ((y2 + 5.0F) - floatValue14) * floatValue17),
          6.5F,
          getRGB(255, 255, 255, floatValue2));
      FontFamily.MONTSERRAT_MEDIUM.draw(
          elementCodec3,
          floatValue10,
          (y2 + 17.0F),
          5.0F,
          getRGB(255, 255, 255, (120.0F * floatValue * floatValue17)));
      float floatValue19 = (float) ((longValue - this.updatedAtMillis) % 4400L) / 4400.0F;
      FontFamily MONTSERRAT_MEDIUM2 = FontFamily.MONTSERRAT_MEDIUM;
      floatValue2 = Math.round(200.0F * floatValue * floatValue17);
      MONTSERRAT_MEDIUM2.shimmer(
          elementCodec3,
          floatValue10,
          (y2 + 17.0F),
          5.0F,
          getRGB(255, 255, 255, floatValue2),
          (-0.5F + floatValue19 * 2.0F),
          0.52F,
          0.9F,
          floatValue * floatValue17);
    } else {
      this.longValuesByString.remove(computeString(holyWorldEvent2));
      FontFamily MONTSERRAT_MEDIUM3 = FontFamily.MONTSERRAT_MEDIUM;
      String elementCodec5 = holyWorldEvent2.name();
      floatValue2 = 225.0F * floatValue;
      MONTSERRAT_MEDIUM3.draw(
          elementCodec5, floatValue10, floatValue14, 6.5F, getRGB(255, 255, 255, floatValue2));
    }
    if (eventRow == null || !eventRow.enabled) {
      this.eventHitboxs.add(
          new ServerEventPanel.EventHitbox(x2, y2, w2, 31.0F, holyWorldEvent2.anarchy()));
    }
  }

  private static boolean matchesAmountArray(
      float[] floatValues, float floatValue, float floatValue2) {
    return floatValue >= floatValues[0]
        && floatValue <= floatValues[0] + floatValues[2]
        && floatValue2 >= floatValues[1]
        && floatValue2 <= floatValues[1] + floatValues[3];
  }

  public void resetEnabled() {
    this.uiDrawing.resetEnabled();
  }

  public float getAmount() {
    return this.amount;
  }

  public void resetEnabledForServerEventPanel() {
    this.enabled = false;
    this.tertiaryAmount = 0.0F;
  }

  public boolean matchesAmount(float floatValue, float floatValue2) {
    return this.uiDrawing.matchesAmount(floatValue, floatValue2);
  }

  private void getRGB(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    LegacyClickGuiScreen.ensureInitialized();
    float floatValue5 = LegacyModulePanel.min(floatValue3, 338.0F);
    float floatValue6 = Math.max(0.0F, LegacyModulePanel.computeAmount(floatValue5) + 1.5F - 3.0F);
    float floatValue7 = this.secondaryAmount + 18.0F;
    float amount2 = this.amount;
    float rgb =
        this.uiDrawing.getRGB(
            (floatValue + floatValue3 - 2.5F),
            (floatValue2 + 3.0F + floatValue6),
            (332.0F - floatValue6 * 2.0F),
            floatValue7,
            amount2,
            floatValue4);
    if (this.uiDrawing.isEnabled()) {
      this.amount = rgb;
      this.primaryAmount = rgb;
    }
  }

  public boolean matchesState() {
    if (this.enabled) {
      if (this.tertiaryAmount <= 0.0F) {
        return true;
      }
    }
    return false;
  }

  public boolean isEnabledForUiDrawing() {
    return this.uiDrawing.isEnabled();
  }

  public void resetTertiaryAmount() {
    this.tertiaryAmount = 0.15F;
    this.enabled = true;
  }

  public static int getAppend(HolyWorldMine holyWorldMine2) {
    String text = holyWorldMine2.serverId() == null ? "" : holyWorldMine2.serverId();
    StringBuilder builder = new StringBuilder();
    for (int index = 0; index < text.length(); index++) {
      char character = text.charAt(index);
      if (character >= '0' && character <= '9') {
        builder.append(character);
      }
    }
    try {
      return builder.isEmpty() ? 0 : Integer.parseInt(builder.toString());
    } catch (NumberFormatException failure) {
      return 0;
    }
  }

  public static int[] computeCountArray(int[] intValues) {
    return new int[] {
      Math.round(intValues[0] * 0.42F),
      Math.round(intValues[1] * 0.42F),
      Math.round(intValues[2] * 0.42F)
    };
  }

  private void setUpdatedAtMillis(
      ServerEventPanel.EventRow eventRow, long longValue, boolean flag, int intValue) {
    if (flag) {
      eventRow.smoothStepAnimation.animationTimer.setUpdatedAtMillis(longValue - 280L - 1L);
    } else {
      eventRow.smoothStepAnimation.animationTimer.setUpdatedAtMillis(longValue + intValue * 50L);
    }
  }

  private void setUpdatedAtMillis(
      ServerEventPanel.MineRow mineRow, long longValue, boolean flag, int intValue) {
    if (flag) {
      mineRow.smoothStepAnimation.animationTimer.setUpdatedAtMillis(longValue - 280L - 1L);
    } else {
      long longValue2 = Math.min(intValue, 12) * 50L;
      mineRow.smoothStepAnimation.animationTimer.setUpdatedAtMillis(longValue + longValue2);
    }
  }

  public boolean matchesStateForServerEventPanel() {
    ServerEventPanel.Tab tab2;
    if (this.primaryTab != null) {
      tab2 = this.primaryTab;
    } else {
      tab2 = this.tab;
    }
    return tab2 == ServerEventPanel.Tab.MINES;
  }

  private static int computeCount(int intValue, int intValue2) {
    return (int)
                ((intValue >> 24 & 0xFF)
                    + ((intValue2 >> 24 & 0xFF) - (intValue >> 24 & 0xFF)) * 0.5F)
            << 24
        | (int)
                ((intValue >> 16 & 0xFF)
                    + ((intValue2 >> 16 & 0xFF) - (intValue >> 16 & 0xFF)) * 0.5F)
            << 16
        | (int) ((intValue >> 8 & 0xFF) + ((intValue2 >> 8 & 0xFF) - (intValue >> 8 & 0xFF)) * 0.5F)
            << 8
        | (int) ((intValue & 0xFF) + ((intValue2 & 0xFF) - (intValue & 0xFF)) * 0.5F);
  }

  private void setPrimaryTab(ServerEventPanel.Tab primaryTab2) {
    ServerEventPanel.Tab tab2;
    if (this.primaryTab != null) {
      tab2 = this.primaryTab;
    } else {
      tab2 = this.tab;
    }
    ServerEventPanel.Tab tab3 = tab2;
    if (primaryTab2 != tab3) {
      this.primaryTab = primaryTab2;
    }
  }

  private static float computeAmount(float floatValue) {
    floatValue = max(floatValue, 1.0F);
    return floatValue * floatValue * (3.0F - 2.0F * floatValue);
  }

  private static String computeString(HolyWorldMine holyWorldMine2) {
    return holyWorldMine2.serverId() + "|" + holyWorldMine2.mineName();
  }

  public static String computeString(int intValue) {
    if (intValue <= 0) {
      return "Идёт";
    }
    int intValue2 = intValue / 60;
    int intValue3 = intValue % 60;
    return intValue2 + "мин. " + intValue3 + "сек.";
  }

  public record EventAppearance(String icon, int r1, int g1, int b1, int r2, int g2, int b2) {
    public String icon() {
      return this.icon;
    }

    public int r1() {
      return this.r1;
    }

    public int g1() {
      return this.g1;
    }

    public int b1() {
      return this.b1;
    }

    public int r2() {
      return this.r2;
    }

    public int g2() {
      return this.g2;
    }

    public int b2() {
      return this.b2;
    }
  }

  public record EventHitbox(float x, float y, float w, float h, int anarchy) {
    public boolean contains(float floatValue, float floatValue2) {
      if (floatValue >= this.x) {
        if (floatValue <= this.x + this.w) {
          if (floatValue2 >= this.y) {
            if (floatValue2 <= this.y + this.h) {
              return true;
            }
          }
        }
      }
      return false;
    }

    public float x() {
      return this.x;
    }

    public float y() {
      return this.y;
    }

    public float w() {
      return this.w;
    }

    public float h() {
      return this.h;
    }

    public int anarchy() {
      return this.anarchy;
    }
  }

  public static final class EventRow {
    HolyWorldEvent holyWorldEvent;
    String msdfFont;
    final SmoothStepAnimation smoothStepAnimation;
    boolean enabled;
    long updatedAtMillis;
    int count;
    long updatedAtMillisTimestamp;
    float y;
    boolean primaryEnabled;

    EventRow(HolyWorldEvent holyWorldEvent2, String msdfFont2) {
      this.holyWorldEvent = holyWorldEvent2;
      this.msdfFont = msdfFont2;
      this.smoothStepAnimation =
          (SmoothStepAnimation) new SmoothStepAnimation().setCount(31595).getAnimation();
      this.smoothStepAnimation.applyAnimation(AnimationDirection.FORWARDS);
      this.count = HolyWorldEventPoller.INSTANCE.getCount();
      this.updatedAtMillisTimestamp = System.currentTimeMillis();
    }

    int max() {
      long longValue = (System.currentTimeMillis() - this.updatedAtMillisTimestamp) / 1000L;
      int intValue = (int) longValue;
      int count2 = this.count;
      int intValue2 = count2 + (count2 * count2 << -67);
      count2 = intValue2 - (intValue2 * intValue2 << -67);
      intValue2 = intValue + (intValue * intValue << -67);
      intValue = intValue2 - (intValue2 * intValue2 << -67);
      return Math.max(0, count2 + -intValue);
    }

    void getCount(HolyWorldEvent holyWorldEvent2, String msdfFont2) {
      this.holyWorldEvent = holyWorldEvent2;
      this.msdfFont = msdfFont2;
      HolyWorldEventPoller INSTANCE = HolyWorldEventPoller.INSTANCE;
      this.count = INSTANCE.getCount();
      this.updatedAtMillisTimestamp = System.currentTimeMillis();
      this.updatedAtMillis = 0L;
      if (this.enabled) {
        this.enabled = false;
        AnimationDirection FORWARDS = AnimationDirection.FORWARDS;
        SmoothStepAnimation smoothStepAnimation2 = this.smoothStepAnimation;
        smoothStepAnimation2.applyAnimation(FORWARDS);
      }
    }

    void resetEnabled() {
      if (!this.enabled) {
        this.enabled = true;
        AnimationDirection BACKWARDS = AnimationDirection.BACKWARDS;
        SmoothStepAnimation smoothStepAnimation2 = this.smoothStepAnimation;
        smoothStepAnimation2.applyAnimation(BACKWARDS);
      }
    }

    float getAmount() {
      return (float)
          Math.max(0.0, Math.min(1.0, this.smoothStepAnimation.matchesStateAndTimestamp()));
    }

    boolean matchesState() {
      return this.enabled && this.smoothStepAnimation.matchesState(AnimationDirection.BACKWARDS);
    }
  }

  public record MineHitbox(float x, float y, float w, float h, int anarchy) {
    boolean contains(float floatValue, float floatValue2) {
      if (floatValue >= this.x) {
        if (floatValue <= this.x + this.w) {
          if (floatValue2 >= this.y) {
            if (floatValue2 <= this.y + this.h) {
              return true;
            }
          }
        }
      }
      return false;
    }

    public float x() {
      return this.x;
    }

    public float y() {
      return this.y;
    }

    public float w() {
      return this.w;
    }

    public float h() {
      return this.h;
    }

    public int anarchy() {
      return this.anarchy;
    }
  }

  public static final class MineRow {
    HolyWorldMine holyWorldMine;
    final SmoothStepAnimation smoothStepAnimation;
    boolean enabled;
    long updatedAtMillis;
    long timestamp;
    long updatedAtMillisTimestamp;
    float y;
    boolean primaryEnabled;

    MineRow(HolyWorldMine holyWorldMine2) {
      this.holyWorldMine = holyWorldMine2;
      this.smoothStepAnimation =
          (SmoothStepAnimation) new SmoothStepAnimation().setCount(31595).getAnimation();
      this.smoothStepAnimation.applyAnimation(AnimationDirection.FORWARDS);
      this.timestamp = HolyWorldEventPoller.INSTANCE.computeTimestamp(holyWorldMine2);
      this.updatedAtMillisTimestamp = System.currentTimeMillis();
    }

    long max() {
      long longValue = (System.currentTimeMillis() - this.updatedAtMillisTimestamp) / 1000L;
      return Math.max(0L, this.timestamp - longValue);
    }

    void computeTimestamp(HolyWorldMine holyWorldMine2) {
      this.holyWorldMine = holyWorldMine2;
      HolyWorldEventPoller INSTANCE = HolyWorldEventPoller.INSTANCE;
      this.timestamp = INSTANCE.computeTimestamp(holyWorldMine2);
      this.updatedAtMillisTimestamp = System.currentTimeMillis();
      this.updatedAtMillis = 0L;
      if (this.enabled) {
        this.enabled = false;
        AnimationDirection FORWARDS = AnimationDirection.FORWARDS;
        SmoothStepAnimation smoothStepAnimation2 = this.smoothStepAnimation;
        smoothStepAnimation2.applyAnimation(FORWARDS);
      }
      FeatureModule.ensureInitialized();
    }

    void resetEnabled() {
      if (!this.enabled) {
        this.enabled = true;
        AnimationDirection BACKWARDS = AnimationDirection.BACKWARDS;
        SmoothStepAnimation smoothStepAnimation2 = this.smoothStepAnimation;
        smoothStepAnimation2.applyAnimation(BACKWARDS);
      }
    }

    float getAmount() {
      return (float)
          Math.max(0.0, Math.min(1.0, this.smoothStepAnimation.matchesStateAndTimestamp()));
    }

    boolean matchesState() {
      return this.enabled && this.smoothStepAnimation.matchesState(AnimationDirection.BACKWARDS);
    }
  }

  public enum Tab {
    EVENTS,
    MINES;
  }
}
