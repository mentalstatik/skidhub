package water.client.internal;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import water.client.module.FeatureModule;
import water.client.module.features.WaterModule;

public class ConfigPanel {
  private static final String[] STRING_ARRAY =
      new String[] {"●", "◆", "★", "✦", "■", "▲", "♥", "☁"};
  private final GuiAnimation guiAnimation = new GuiAnimation(160.0F, 0.0F);
  private boolean enabled;
  private String string = "";
  private String message = "Import a code into the first empty slot.";
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private boolean tertiaryEnabled;
  private float y;
  private boolean quaternaryEnabled;
  private boolean quinaryEnabled;
  private boolean more;
  private int count;
  private int primaryCount;
  private String primaryString = "";
  private String msdfFont = "";
  private List<ConfigSharing.SharedConfig> sharedConfigs = List.of();
  private float x;
  private float yAmount;
  private float amount;
  private final List<ConfigPanel.ButtonBounds> buttonBoundss = new ArrayList<>();
  private float primaryAmount;
  private float waterclient_chatAnimDisplacement;
  private float secondaryAmount;
  private int secondaryCount = -1;
  private final StringBuilder stringBuilder = new StringBuilder();
  private ConfigPanel.Confirmation confirmation;
  private float xAmount;
  private float primaryY;
  private float tertiaryAmount;
  private float quaternaryAmount;
  private float primaryX;
  private float secondaryY;
  private float quinaryAmount;
  private float senaryAmount;
  private float secondaryX;
  private float tertiaryY;
  private float septenaryAmount;
  private float octonaryAmount;

  public boolean isEnabled() {
    return this.enabled;
  }

  public void clamp() {
    this.enabled = true;
    this.guiAnimation.clamp(1.0F);
  }

  public void clampForGuiAnimation() {
    this.enabled = false;
    this.guiAnimation.clamp(0.0F);
    this.resetSecondaryCount();
    this.primaryEnabled = false;
    this.confirmation = null;
  }

  public boolean matchesState() {
    return this.enabled && (this.secondaryCount >= 0 || this.primaryEnabled);
  }

  private ConfigSlots getCONFIG_SLOTS() {
    return GuiStateStore.getCONFIG_SLOTS();
  }

  public void getAsJsonObject(
      GuiRenderer guiRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    float floatValue5 = this.guiAnimation.clamp();
    if (!(floatValue5 <= 0.002F) || this.enabled) {
      GuiTheme guiTheme = GuiStateStore.getGUI_THEME_STATE().getGuiTheme();
      guiRenderer.applyGuiRenderer(
          0.0F,
          0.0F,
          floatValue3,
          floatValue4,
          0.0F,
          GuiColorMath.clamp(-16316918, 0.55F * floatValue5));
      guiRenderer.getMatrices();
      guiRenderer.updateSmoothness(floatValue5);
      guiRenderer.getMatrices(floatValue3 / 2.0F, floatValue4 / 2.0F);
      guiRenderer.getMatrices((0.97F + 0.03F * floatValue5));
      guiRenderer.getMatrices(-floatValue3 / 2.0F, -floatValue4 / 2.0F);
      ConfigSlots confiG_SLOTS = this.getCONFIG_SLOTS();
      this.amount = 486.0F;
      this.x = (floatValue3 - 600.0F) / 2.0F;
      this.yAmount = (floatValue4 - this.amount) / 2.0F;
      guiRenderer.applyGuiRenderer(
          this.x,
          this.yAmount,
          600.0F,
          this.amount,
          18.0F,
          22.0F,
          GuiColorMath.clamp(-16777216, 0.45F));
      guiRenderer.panelGlass(
          this.x,
          this.yAmount,
          600.0F,
          this.amount,
          18.0F,
          WaterModule.clampForGlassIntensitySetting(),
          WaterModule.matchesState(),
          WaterModule.getRGBForPanelOpacitySetting());
      guiRenderer.rectVaryingGradient(
          this.x,
          this.yAmount,
          600.0F,
          this.amount,
          18.0F,
          18.0F,
          18.0F,
          18.0F,
          GuiColorMath.clamp(guiTheme.getRGB(), 0.2F),
          GuiColorMath.clamp(guiTheme.getCountAndRGB(), 0.08F));
      guiRenderer.rectOutline(
          this.x,
          this.yAmount,
          600.0F,
          this.amount,
          18.0F,
          1.2F,
          GuiColorMath.clamp(guiTheme.getAlpha(), 0.3F));
      this.getCount(guiRenderer, guiTheme, floatValue, floatValue2);
      this.buttonBoundss.clear();
      float floatValue6 = this.yAmount + 64.0F;
      if (this.quaternaryEnabled) {
        this.applyConfigPanelForSharedConfigs(guiRenderer, guiTheme);
      } else {
        for (int index = 0; index < 5; index++) {
          ConfigSlots.Slot asJsonObject = confiG_SLOTS.getAsJsonObject(index);
          float x2 = this.x + 18.0F;
          boolean flag = confiG_SLOTS.getAsJsonObjectForActive() == index;
          this.savedAt(
              guiRenderer, guiTheme, asJsonObject, x2, floatValue6, floatValue, floatValue2, flag);
          floatValue6 += 68.0F;
        }
      }
      this.applyConfigPanel(guiRenderer, guiTheme);
      if (this.confirmation != null) {
        this.applyConfigPanel(
            guiRenderer, guiTheme, floatValue, floatValue2, floatValue3, floatValue4);
      }
      guiRenderer.getMatricesForBooleanValues();
    }
  }

  private void getCount(
      GuiRenderer guiRenderer, GuiTheme guiTheme, float floatValue, float floatValue2) {
    float x2 = this.x + 18.0F;
    float y2 = this.yAmount + 22.0F;
    guiRenderer.applyGuiRenderer(
        x2 + 4.0F, y2 + 3.0F, 15.0F, 12.0F, 3.0F, GuiColorMath.clamp(guiTheme.getAlpha(), 0.45F));
    guiRenderer.applyGuiRenderer(x2, y2, 15.0F, 12.0F, 3.0F, guiTheme.computeCount());
    guiRenderer.text(
        this.quaternaryEnabled ? "Browse configs" : "Configs",
        x2 + 28.0F,
        this.yAmount + 26.0F,
        19.0F,
        guiTheme.getRGBForGuiTheme());
    guiRenderer.text(
        this.quaternaryEnabled
            ? "Public configs - search, copy or import"
            : "Save, activate & share your full client setup",
        x2 + 28.0F,
        this.yAmount + 44.0F,
        12.0F,
        guiTheme.clampAndRGB());
    this.secondaryAmount = 16.0F;
    this.primaryAmount = this.x + 600.0F - 18.0F - this.secondaryAmount;
    this.waterclient_chatAnimDisplacement = this.yAmount + 20.0F;
    boolean flag =
        floatValue >= this.primaryAmount - 4.0F
            && floatValue <= this.primaryAmount + this.secondaryAmount + 4.0F
            && floatValue2 >= this.waterclient_chatAnimDisplacement - 4.0F
            && floatValue2 <= this.waterclient_chatAnimDisplacement + this.secondaryAmount + 4.0F;
    if (flag) {
      guiRenderer.applyGuiRenderer(
          this.primaryAmount - 5.0F,
          this.waterclient_chatAnimDisplacement - 5.0F,
          this.secondaryAmount + 10.0F,
          this.secondaryAmount + 10.0F,
          6.0F,
          GuiColorMath.clamp(guiTheme.getAlpha(), 0.18F));
    }
    if (this.quaternaryEnabled) {
      float floatValue3 = this.x + 420.0F;
      float floatValue4 = this.yAmount + 16.0F;
      this.getCount(
          guiRenderer,
          guiTheme,
          floatValue3,
          floatValue4,
          52.0F,
          26.0F,
          "Prev",
          11.0F,
          false,
          false,
          false);
      floatValue3 = this.x + 480.0F;
      floatValue4 = this.yAmount + 16.0F;
      this.getCount(
          guiRenderer,
          guiTheme,
          floatValue3,
          floatValue4,
          52.0F,
          26.0F,
          "Next",
          11.0F,
          false,
          false,
          false);
    }
    float primaryAmount2 = this.primaryAmount;
    float waterclient_chatAnimDisplacement2 = this.waterclient_chatAnimDisplacement;
    float secondaryAmount2 = this.secondaryAmount;
    int intValue = flag ? guiTheme.computeCount() : guiTheme.clampAndRGB();
    guiRenderer.applyGuiRendererWithAmountAmountAmount(
        primaryAmount2, waterclient_chatAnimDisplacement2, secondaryAmount2, intValue);
    guiRenderer.applyGuiRenderer(
        this.x + 18.0F,
        this.yAmount + 64.0F - 2.0F,
        564.0F,
        1.0F,
        0.5F,
        GuiColorMath.clamp(guiTheme.getAlpha(), 0.2F));
  }

  private void savedAt(
      GuiRenderer guiRenderer,
      GuiTheme guiTheme,
      ConfigSlots.Slot slot2,
      float x2,
      float y2,
      float floatValue,
      float floatValue2,
      boolean flag) {
    int intValue =
        flag
            ? GuiColorMath.clamp(guiTheme.getAlpha(), 0.1F)
            : GuiColorMath.clamp(
                -16777216,
                (floatValue >= x2
                        && floatValue <= x2 + 564.0F
                        && floatValue2 >= y2
                        && floatValue2 <= y2 + 60.0F)
                    ? 0.32F
                    : 0.22F);
    guiRenderer.applyGuiRenderer(x2, y2, 564.0F, 60.0F, 8.0F, intValue);
    if (flag) {
      guiRenderer.applyGuiRenderer(x2, y2 + 10.0F, 3.0F, 40.0F, 1.5F, guiTheme.computeCount());
      guiRenderer.rectOutline(
          x2, y2, 564.0F, 60.0F, 8.0F, 1.1F, GuiColorMath.clamp(guiTheme.getAlpha(), 0.5F));
    }
    float floatValue3 = x2 + 23.0F;
    float floatValue4 = y2 + 30.0F;
    boolean flag2 =
        this.matchesAmount(
            floatValue, floatValue2, (floatValue3 - 15.0F), (floatValue4 - 15.0F), 30.0F, 30.0F);
    guiRenderer.applyGuiRenderer(
        floatValue3 - 15.0F,
        floatValue4 - 15.0F,
        30.0F,
        30.0F,
        9.0F,
        flag
            ? GuiColorMath.clamp(guiTheme.getAlpha(), 0.24F)
            : GuiColorMath.clamp(-1, flag2 ? 0.13F : 0.07F));
    guiRenderer.rectOutline(
        floatValue3 - 15.0F,
        floatValue4 - 15.0F,
        30.0F,
        30.0F,
        9.0F,
        1.0F,
        GuiColorMath.clamp(flag ? guiTheme.computeCount() : -1, flag ? 0.55F : 0.12F));
    String c = STRING_ARRAY[Math.floorMod(slot2.icon(), STRING_ARRAY.length)];
    guiRenderer.text(
        c,
        floatValue3 - guiRenderer.matchesState(c, 14.0F) / 2.0F,
        floatValue4,
        14.0F,
        flag ? guiTheme.computeCount() : guiTheme.getRGBForGuiTheme());
    this.buttonBoundss.add(
        new ConfigPanel.ButtonBounds(
            ConfigPanel.Action.ICON,
            slot2.index(),
            floatValue3 - 15.0F,
            floatValue4 - 15.0F,
            30.0F,
            30.0F,
            false));
    float x3 = x2 + 48.0F;
    if (this.secondaryCount == slot2.index()) {
      this.getCountForStringBuilder(guiRenderer, guiTheme, x3, (y2 + 12.0F));
    } else {
      guiRenderer.matchesState(
          slot2.name(), x3, y2 + 22.0F, 15.0F, guiTheme.getRGBForGuiTheme(), 105.0F);
      if (flag) {
        float floatValue5 = guiRenderer.matchesState(slot2.name(), 15.0F);
        this.getCount(
            guiRenderer, guiTheme, x3 + Math.min(floatValue5, 105.0F) + 8.0F, y2 + 22.0F, "ACTIVE");
      }
    }
    String text;
    if (this.secondaryCount == slot2.index()) {
      text = "Enter to confirm · Esc to cancel";
    } else if (slot2.filled()) {
      if (slot2.cloudCode().isEmpty()) {
        long longValue = slot2.savedAt();
        text = "Saved · " + computeString(longValue);
      } else {
        text = slot2.cloudCode();
      }
    } else {
      text = "Empty slot";
    }
    guiRenderer.text(text, x3, y2 + 40.0F, 11.5F, guiTheme.clampAndRGB());
    this.matchesState(
        guiRenderer, guiTheme, slot2, (x2 + 564.0F - 16.0F), y2, floatValue, floatValue2);
  }

  private void getCountForStringBuilder(
      GuiRenderer guiRenderer, GuiTheme guiTheme, float x2, float y2) {
    guiRenderer.applyGuiRenderer(x2, y2, 145.0F, 20.0F, 7.0F, GuiColorMath.clamp(-16777216, 0.5F));
    guiRenderer.rectOutline(
        x2, y2, 145.0F, 20.0F, 10.0F, 1.2F, GuiColorMath.clamp(guiTheme.computeCount(), 0.9F));
    float floatValue =
        guiRenderer.text(
            this.stringBuilder.toString(),
            (x2 + 8.0F),
            (y2 + 10.0F),
            12.5F,
            guiTheme.getRGBForGuiTheme());
    if (System.nanoTime() / 400000000L % 2L == 0L) {
      guiRenderer.applyGuiRenderer(
          (x2 + 8.0F) + floatValue + 1.5F,
          (y2 + 10.0F) - 6.0F,
          1.4F,
          12.0F,
          0.7F,
          guiTheme.computeCount());
    }
  }

  private void getCount(
      GuiRenderer guiRenderer, GuiTheme guiTheme, float x2, float floatValue, String c) {
    float floatValue2 = guiRenderer.matchesState(c, 9.5F);
    guiRenderer.applyGuiRenderer(
        x2,
        floatValue - 7.0F,
        floatValue2 + 12.0F,
        14.0F,
        7.0F,
        GuiColorMath.clamp(guiTheme.getAlpha(), 0.22F));
    guiRenderer.text(c, x2 + 6.0F, floatValue, 9.5F, guiTheme.computeCount());
  }

  private void matchesState(
      GuiRenderer guiRenderer,
      GuiTheme guiTheme,
      ConfigSlots.Slot slot2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    ArrayList arrayList = new ArrayList();
    if (slot2.filled()) {
      arrayList.add(new ActionButton(ConfigPanel.Action.ACTIVATE, "Load", true, false));
      arrayList.add(new ActionButton(ConfigPanel.Action.SAVE, "Save", false, false));
      arrayList.add(new ActionButton(ConfigPanel.Action.RENAME, "Rename", false, false));
      arrayList.add(new ActionButton(ConfigPanel.Action.COPY, "Share", false, false));
      arrayList.add(new ActionButton(ConfigPanel.Action.DELETE, "Delete", false, true));
    } else {
      arrayList.add(new ActionButton(ConfigPanel.Action.SAVE, "Save", true, false));
    }
    float floatValue5 = 0.0F;
    float[] floatValues = new float[arrayList.size()];
    for (int index = 0; index < arrayList.size(); index++) {
      floatValues[index] =
          guiRenderer.matchesState(((ActionButton) arrayList.get(index)).label(), 11.0F) + 16.0F;
      floatValue5 += floatValues[index] + (index > 0 ? 6.0F : 0.0F);
    }
    float floatValue6 = floatValue - floatValue5;
    float y2 = floatValue2 + 17.0F;
    for (int index2 = 0; index2 < arrayList.size(); index2++) {
      ActionButton actionButton = (ActionButton) arrayList.get(index2);
      float floatValue7 = floatValues[index2];
      boolean flag =
          floatValue3 >= floatValue6
              && floatValue3 <= floatValue6 + floatValue7
              && floatValue4 >= y2
              && floatValue4 <= y2 + 26.0F;
      String c = actionButton.label();
      boolean flag2 = actionButton.primary();
      boolean flag3 = actionButton.danger();
      this.getCount(
          guiRenderer, guiTheme, floatValue6, y2, floatValue7, 26.0F, c, 11.0F, flag2, flag, flag3);
      this.buttonBoundss.add(
          new ConfigPanel.ButtonBounds(
              actionButton.action(),
              slot2.index(),
              floatValue6,
              y2,
              floatValue7,
              26.0F,
              actionButton.primary()));
      floatValue6 += floatValue7 + 6.0F;
    }
  }

  private void getCount(
      GuiRenderer guiRenderer,
      GuiTheme guiTheme,
      float x2,
      float y2,
      float floatValue,
      float floatValue2,
      String c,
      float floatValue3,
      boolean flag,
      boolean flag2,
      boolean flag3) {
    int intValue = flag3 ? -45730 : guiTheme.getAlpha();
    int intValue2 = flag3 ? -37252 : guiTheme.computeCount();
    if (flag) {
      int intValue3 = flag2 ? GuiColorMath.computeCount(intValue2, 0.1F) : intValue2;
      guiRenderer.rectGradient(x2, y2, floatValue, floatValue2, 7.0F, intValue3, intValue, true);
      if (flag2) {
        guiRenderer.applyGuiRenderer(
            x2,
            y2,
            floatValue,
            floatValue2,
            floatValue2 / 2.0F,
            5.0F,
            GuiColorMath.clamp(intValue, 0.35F));
      }
      guiRenderer.text(
          c,
          x2 + (floatValue - guiRenderer.matchesState(c, floatValue3)) / 2.0F,
          y2 + floatValue2 / 2.0F,
          floatValue3,
          -15593706);
    } else {
      guiRenderer.applyGuiRenderer(
          x2, y2, floatValue, floatValue2, 7.0F, GuiColorMath.clamp(-1, flag2 ? 0.12F : 0.06F));
      guiRenderer.rectOutline(
          x2,
          y2,
          floatValue,
          floatValue2,
          7.0F,
          1.0F,
          GuiColorMath.clamp(flag2 ? intValue2 : intValue, flag2 ? 0.7F : 0.28F));
      int intValue4 = flag3 ? GuiColorMath.clamp(intValue, 0.85F) : guiTheme.clampAndRGB();
      guiRenderer.text(
          c,
          x2 + (floatValue - guiRenderer.matchesState(c, floatValue3)) / 2.0F,
          y2 + floatValue2 / 2.0F,
          floatValue3,
          flag2 ? (flag3 ? intValue2 : guiTheme.getRGBForGuiTheme()) : intValue4);
    }
  }

  private void applyConfigPanel(GuiRenderer guiRenderer, GuiTheme guiTheme) {
    this.y = this.yAmount + 412.0F;
    guiRenderer.applyGuiRenderer(
        this.x + 18.0F, this.y, 264.0F, 30.0F, 7.0F, GuiColorMath.clamp(-16777216, 0.45F));
    guiRenderer.rectOutline(
        this.x + 18.0F,
        this.y,
        264.0F,
        30.0F,
        7.0F,
        1.0F,
        GuiColorMath.clamp(guiTheme.getAlpha(), this.primaryEnabled ? 0.9F : 0.3F));
    if (this.secondaryEnabled) {
      guiRenderer.applyGuiRenderer(
          this.x + 25.0F,
          this.y + 5.0F,
          245.0F,
          20.0F,
          3.0F,
          GuiColorMath.clamp(guiTheme.getAlpha(), 0.25F));
    }
    String text = this.quaternaryEnabled ? this.primaryString : this.string;
    if (text.length() > 96) {
      text = text.substring(0, 96) + "...";
    }
    guiRenderer.matchesState(
        text.isEmpty()
            ? (this.quaternaryEnabled ? "Search name or code..." : "WC-XXXXXXXXXXXX")
            : text + (this.primaryEnabled ? "|" : ""),
        this.x + 28.0F,
        this.y + 15.0F,
        12.0F,
        text.isEmpty() ? guiTheme.clampAndRGB() : guiTheme.getRGBForGuiTheme(),
        244.0F);
    float x2 = this.x + 292.0F;
    float y2 = this.y;
    this.getCount(guiRenderer, guiTheme, x2, y2, 58.0F, 30.0F, "Paste", 11.0F, false, false, false);
    float floatValue = this.x + 358.0F;
    String text2 =
        this.quaternaryEnabled
            ? (this.quinaryEnabled ? "Searching..." : "Search")
            : (this.tertiaryEnabled ? "Importing..." : "Import");
    float y3 = this.y;
    float floatValue2 = floatValue;
    GuiTheme guiTheme2 = guiTheme;
    this.getCount(
        guiRenderer, guiTheme, floatValue, y3, 88.0F, 30.0F, text2, 11.0F, true, false, false);
    float floatValue3 = this.x + 454.0F;
    text2 = this.quaternaryEnabled ? "Local configs" : "Browse";
    y3 = this.y;
    floatValue2 = floatValue3;
    guiTheme2 = guiTheme;
    this.getCount(
        guiRenderer, guiTheme, floatValue3, y3, 128.0F, 30.0F, text2, 11.0F, false, false, false);
    guiRenderer.matchesState(
        this.message, this.x + 18.0F, this.y + 51.0F, 11.0F, guiTheme.clampAndRGB(), 562.0F);
  }

  private String getString() {
    return this.quaternaryEnabled ? this.primaryString : this.string;
  }

  private void updatePrimaryString(String primaryString2) {
    if (this.quaternaryEnabled) {
      this.primaryString = primaryString2;
    } else {
      this.string = primaryString2;
    }
  }

  private void setClipboard(String clipboard) {
    MinecraftClient.getInstance().keyboard.setClipboard(clipboard);
    this.message = "Code copied: " + clipboard;
  }

  private void loadBrowse() {
    if (this.secondaryCount >= 0) {
      this.getCONFIG_SLOTSForStringBuilder();
    }
    this.quaternaryEnabled = !this.quaternaryEnabled;
    this.primaryEnabled = false;
    this.secondaryEnabled = false;
    if (this.quaternaryEnabled) {
      this.loadBrowse(0);
    } else {
      this.primaryCount++;
      this.message = "Import a code into the first empty slot.";
    }
  }

  private void loadBrowse(int intValue) {
    int intValue2 = ++this.primaryCount;
    String msdfFont2 = this.primaryString.strip();
    this.msdfFont = msdfFont2;
    this.quinaryEnabled = true;
    this.sharedConfigs = List.of();
    this.more = false;
    this.message = "Searching public configs...";
    int count2 = intValue;
    Thread thread =
        new Thread(
            () -> {
              try {
                ConfigSharing.BrowsePage asJsonObject =
                    ConfigSharing.getAsJsonObject(msdfFont2, count2);
                MinecraftClient instance = MinecraftClient.getInstance();
                instance.execute(
                    () -> {
                      if (intValue2 == this.primaryCount) {
                        this.sharedConfigs = asJsonObject.entries();
                        this.more = asJsonObject.hasMore();
                        this.count = count2;
                        this.quinaryEnabled = false;
                        this.message =
                            this.sharedConfigs.isEmpty()
                                ? "No configs found."
                                : "Page "
                                    + (count2 + 1)
                                    + " - Copy a code or import into a free slot.";
                      }
                    });
              } catch (Exception failure) {
                MinecraftClient instance2 = MinecraftClient.getInstance();
                instance2.execute(
                    () -> {
                      if (intValue2 == this.primaryCount) {
                        this.quinaryEnabled = false;
                        this.message =
                            failure.getMessage() == null
                                ? "Search failed. Try again."
                                : failure.getMessage();
                      }
                    });
              }
            },
            "Water-Cloud-Browse");
    thread.setDaemon(true);
    thread.start();
  }

  private void applyConfigPanelForSharedConfigs(GuiRenderer guiRenderer, GuiTheme guiTheme) {
    if (this.sharedConfigs.isEmpty()) {
      guiRenderer.text(
          this.quinaryEnabled ? "Loading configs..." : "No configs found",
          this.x + 28.0F,
          this.yAmount + 100.0F,
          14.0F,
          guiTheme.clampAndRGB());
    } else {
      for (int index = 0; index < this.sharedConfigs.size(); index++) {
        ConfigSharing.SharedConfig sharedConfig = this.sharedConfigs.get(index);
        float y2 = this.yAmount + 64.0F + index * 68;
        guiRenderer.applyGuiRenderer(
            this.x + 18.0F, y2, 564.0F, 60.0F, 12.0F, GuiColorMath.clamp(-16777216, 0.28F));
        guiRenderer.matchesState(
            sharedConfig.name(),
            this.x + 34.0F,
            y2 + 21.0F,
            15.0F,
            guiTheme.getRGBForGuiTheme(),
            340.0F);
        guiRenderer.text(
            sharedConfig.code(), this.x + 34.0F, y2 + 41.0F, 11.5F, guiTheme.clampAndRGB());
        float floatValue = this.x + 422.0F;
        float floatValue2 = y2 + 17.0F;
        this.getCount(
            guiRenderer,
            guiTheme,
            floatValue,
            floatValue2,
            64.0F,
            26.0F,
            "Copy",
            11.0F,
            false,
            false,
            false);
        floatValue = this.x + 494.0F;
        floatValue2 = y2 + 17.0F;
        this.getCount(
            guiRenderer,
            guiTheme,
            floatValue,
            floatValue2,
            72.0F,
            26.0F,
            "Import",
            11.0F,
            true,
            false,
            false);
        this.buttonBoundss.add(
            new ConfigPanel.ButtonBounds(
                ConfigPanel.Action.BROWSE_COPY,
                index,
                this.x + 422.0F,
                y2 + 17.0F,
                64.0F,
                26.0F,
                false));
        this.buttonBoundss.add(
            new ConfigPanel.ButtonBounds(
                ConfigPanel.Action.BROWSE_IMPORT,
                index,
                this.x + 494.0F,
                y2 + 17.0F,
                72.0F,
                26.0F,
                true));
      }
    }
  }

  private void getClipboard() {
    String text = MinecraftClient.getInstance().keyboard.getClipboard().strip();
    if (text.length() > (this.quaternaryEnabled ? 64 : 360000)) {
      this.message = "Share code is too long.";
    } else {
      this.updatePrimaryString(text);
      this.secondaryEnabled = false;
      this.primaryEnabled = true;
    }
  }

  private void importCode() {
    if (!this.tertiaryEnabled) {
      try {
        if (!ConfigSharing.startsWith(this.string)) {
          ConfigSharing.toUpperCase(this.string);
        }
      } catch (Exception failure) {
        this.message = "Paste a WC- cloud code or a WCS1- share code.";
        return;
      }
      boolean flag = false;
      for (int index = 0; index < 5; index++) {
        if (!this.getCONFIG_SLOTS().getAsJsonObject(index).filled()) {
          flag = true;
        }
      }
      if (!flag) {
        this.message = "All slots are full. Delete a slot before importing.";
      } else {
        this.tertiaryEnabled = true;
        this.message = "Importing config...";
        String string2 = this.string;
        Thread thread =
            new Thread(
                () -> {
                  try {
                    JsonObject startsWith = ConfigSharing.getStartsWith(string2);
                    MinecraftClient instance = MinecraftClient.getInstance();
                    instance.execute(
                        () -> {
                          try {
                            int parent = this.getCONFIG_SLOTS().getParent(startsWith, string2);
                            this.quaternaryEnabled = false;
                            this.primaryEnabled = false;
                            this.message =
                                "Imported into slot " + (parent + 1) + ". Click Load to activate.";
                            this.string = "";
                          } catch (Exception failure2) {
                            this.message = failure2.getMessage();
                          } finally {
                            this.tertiaryEnabled = false;
                          }
                        });
                  } catch (Exception failure3) {
                    MinecraftClient instance2 = MinecraftClient.getInstance();
                    instance2.execute(
                        () -> {
                          this.message =
                              failure3.getMessage() == null
                                  ? "Import failed. Try again."
                                  : failure3.getMessage();
                          this.tertiaryEnabled = false;
                        });
                  }
                },
                "Water-Cloud-Import");
        thread.setDaemon(true);
        thread.start();
      }
    }
  }

  private void getMessage(int intValue) {
    try {
      String bytes = ConfigSharing.getBytes(this.getCONFIG_SLOTS().getAddProperty(intValue));
      this.quaternaryEnabled = false;
      this.string = bytes;
      this.primaryEnabled = true;
      this.secondaryEnabled = true;
      this.message =
          this.canClipboard(bytes)
              ? "Share code copied. Paste it to share this config."
              : "Copy failed. Press Ctrl+C to copy the selected code.";
    } catch (Exception failure) {
      this.message =
          failure.getMessage() == null ? "Could not share config." : failure.getMessage();
    }
  }

  private void applyConfigPanel(
      GuiRenderer guiRenderer,
      GuiTheme guiTheme,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    guiRenderer.applyGuiRenderer(
        this.x, this.yAmount, 600.0F, this.amount, 18.0F, GuiColorMath.clamp(-16316918, 0.55F));
    this.septenaryAmount = 380.0F;
    this.octonaryAmount = 148.0F;
    this.secondaryX = (floatValue3 - this.septenaryAmount) / 2.0F;
    this.tertiaryY = (floatValue4 - this.octonaryAmount) / 2.0F;
    boolean flag = this.confirmation.action() == ConfigPanel.Action.DELETE;
    guiRenderer.applyGuiRenderer(
        this.secondaryX,
        this.tertiaryY,
        this.septenaryAmount,
        this.octonaryAmount,
        16.0F,
        20.0F,
        GuiColorMath.clamp(-16777216, 0.5F));
    guiRenderer.rectVaryingGradient(
        this.secondaryX,
        this.tertiaryY,
        this.septenaryAmount,
        this.octonaryAmount,
        16.0F,
        16.0F,
        16.0F,
        16.0F,
        guiTheme.getCountAndHeaderStyle(),
        guiTheme.getRGB());
    guiRenderer.rectOutline(
        this.secondaryX,
        this.tertiaryY,
        this.septenaryAmount,
        this.octonaryAmount,
        16.0F,
        1.2F,
        GuiColorMath.clamp(flag ? -45730 : guiTheme.getAlpha(), 0.45F));
    guiRenderer.text(
        this.confirmation.title(),
        this.secondaryX + 22.0F,
        this.tertiaryY + 34.0F,
        16.0F,
        guiTheme.getRGBForGuiTheme());
    guiRenderer.text(
        this.confirmation.body(),
        this.secondaryX + 22.0F,
        this.tertiaryY + 58.0F,
        12.0F,
        guiTheme.clampAndRGB());
    float primaryY2 = this.tertiaryY + this.octonaryAmount - 30.0F - 20.0F;
    this.tertiaryAmount = 118.0F;
    this.quinaryAmount = 92.0F;
    this.quaternaryAmount = 30.0F;
    this.senaryAmount = 30.0F;
    this.xAmount = this.secondaryX + this.septenaryAmount - 22.0F - this.tertiaryAmount;
    this.primaryY = primaryY2;
    this.primaryX = this.xAmount - 10.0F - this.quinaryAmount;
    this.secondaryY = primaryY2;
    boolean flag2 =
        floatValue >= this.xAmount
            && floatValue <= this.xAmount + this.tertiaryAmount
            && floatValue2 >= primaryY2
            && floatValue2 <= primaryY2 + 30.0F;
    boolean flag3 =
        floatValue >= this.primaryX
            && floatValue <= this.primaryX + this.quinaryAmount
            && floatValue2 >= primaryY2
            && floatValue2 <= primaryY2 + 30.0F;
    float senaryAmount2 = this.senaryAmount;
    float quinaryAmount2 = this.quinaryAmount;
    float secondaryY2 = this.secondaryY;
    float primaryX2 = this.primaryX;
    this.getCount(
        guiRenderer,
        guiTheme,
        primaryX2,
        secondaryY2,
        quinaryAmount2,
        senaryAmount2,
        "Cancel",
        12.5F,
        false,
        flag3,
        false);
    float xAmount2 = this.xAmount;
    float primaryY3 = this.primaryY;
    float tertiaryAmount2 = this.tertiaryAmount;
    float quaternaryAmount2 = this.quaternaryAmount;
    String stringForConfirmation = this.getStringForConfirmation();
    this.getCount(
        guiRenderer,
        guiTheme,
        xAmount2,
        primaryY3,
        tertiaryAmount2,
        quaternaryAmount2,
        stringForConfirmation,
        12.5F,
        true,
        flag2,
        flag);
  }

  private String getStringForConfirmation() {
    String text;
    switch (this.confirmation.action()) {
      case DELETE:
        text = "Delete";
        break;
      default:
        text = "Overwrite";
    }
    return text;
  }

  public boolean canLoadBrowse(float floatValue, float floatValue2) {
    if (!this.enabled) {
      return false;
    }
    if (this.confirmation == null) {
      float floatValue3 = this.x + 18.0F;
      float y2 = this.y;
      this.primaryEnabled =
          this.matchesAmount(floatValue, floatValue2, floatValue3, y2, 264.0F, 30.0F);
      this.secondaryEnabled = false;
      if (this.primaryEnabled) {
        if (this.secondaryCount >= 0) {
          this.getCONFIG_SLOTSForStringBuilder();
        }
        return true;
      }
      float floatValue4 = this.x + 292.0F;
      float y3 = this.y;
      float floatValue5 = floatValue4;
      if (this.matchesAmount(floatValue, floatValue2, floatValue5, y3, 58.0F, 30.0F)) {
        this.getClipboard();
        return true;
      }
      floatValue4 = this.x + 358.0F;
      float y4 = this.y;
      float floatValue6 = floatValue4;
      if (this.matchesAmount(floatValue, floatValue2, floatValue6, y4, 88.0F, 30.0F)) {
        if (this.quaternaryEnabled) {
          this.loadBrowse(0);
        } else {
          this.importCode();
        }
        return true;
      }
      floatValue4 = this.x + 454.0F;
      float y5 = this.y;
      float floatValue7 = floatValue4;
      if (this.matchesAmount(floatValue, floatValue2, floatValue7, y5, 128.0F, 30.0F)) {
        this.loadBrowse();
        return true;
      }
      if (this.quaternaryEnabled && !this.quinaryEnabled) {
        floatValue4 = this.x + 420.0F;
        float floatValue8 = this.yAmount + 16.0F;
        float floatValue9 = floatValue4;
        if (this.matchesAmount(floatValue, floatValue2, floatValue9, floatValue8, 52.0F, 26.0F)) {
          if (this.count > 0) {
            int intValue = this.primaryString.strip().equals(this.msdfFont) ? this.count - 1 : 0;
            this.loadBrowse(intValue);
          }
          return true;
        }
        floatValue4 = this.x + 480.0F;
        float floatValue10 = this.yAmount + 16.0F;
        float floatValue11 = floatValue4;
        if (this.matchesAmount(floatValue, floatValue2, floatValue11, floatValue10, 52.0F, 26.0F)) {
          if (this.more && this.count < 500) {
            int intValue2 = this.primaryString.strip().equals(this.msdfFont) ? this.count + 1 : 0;
            this.loadBrowse(intValue2);
          }
          return true;
        }
      }
    }
    if (this.secondaryCount >= 0) {
      this.getCONFIG_SLOTSForStringBuilder();
    }
    if (this.confirmation != null) {
      float quaternaryAmount2 = this.quaternaryAmount;
      float tertiaryAmount2 = this.tertiaryAmount;
      float primaryY2 = this.primaryY;
      float xAmount2 = this.xAmount;
      if (this.matchesAmount(
          floatValue, floatValue2, xAmount2, primaryY2, tertiaryAmount2, quaternaryAmount2)) {
        this.getCONFIG_SLOTSForConfirmation();
      } else {
        float senaryAmount2 = this.senaryAmount;
        float quinaryAmount2 = this.quinaryAmount;
        float secondaryY2 = this.secondaryY;
        float primaryX2 = this.primaryX;
        if (!this.matchesAmount(
            floatValue, floatValue2, primaryX2, secondaryY2, quinaryAmount2, senaryAmount2)) {
          float octonaryAmount2 = this.octonaryAmount;
          float septenaryAmount2 = this.septenaryAmount;
          float tertiaryY2 = this.tertiaryY;
          float secondaryX2 = this.secondaryX;
          if (this.matchesAmount(
              floatValue,
              floatValue2,
              secondaryX2,
              tertiaryY2,
              septenaryAmount2,
              octonaryAmount2)) {
            return true;
          }
        }
        this.confirmation = null;
      }
      return true;
    } else {
      if (floatValue >= this.primaryAmount - 5.0F
          && floatValue <= this.primaryAmount + this.secondaryAmount + 5.0F
          && floatValue2 >= this.waterclient_chatAnimDisplacement - 5.0F
          && floatValue2 <= this.waterclient_chatAnimDisplacement + this.secondaryAmount + 5.0F) {
        this.clampForGuiAnimation();
        GuiTransitions.isUiSoundsAndSoundManager();
        return true;
      }
      for (ConfigPanel.ButtonBounds buttonBounds : this.buttonBoundss) {
        if (buttonBounds.matchesAmount(floatValue, floatValue2)) {
          int count2 = buttonBounds.count;
          ConfigPanel.Action action2 = buttonBounds.action;
          this.getAsJsonObject(action2, count2);
          return true;
        }
      }
      if (floatValue < this.x
          || floatValue > this.x + 600.0F
          || floatValue2 < this.yAmount
          || floatValue2 > this.yAmount + this.amount) {
        this.clampForGuiAnimation();
        GuiTransitions.isUiSoundsAndSoundManager();
      }
      return true;
    }
  }

  public boolean canString(int intValue) {
    if (this.enabled && this.primaryEnabled && this.confirmation == null) {
      long handle = MinecraftClient.getInstance().getWindow().getHandle();
      boolean flag = GLFW.glfwGetKey(handle, 341) == 1 || GLFW.glfwGetKey(handle, 345) == 1;
      if (flag && intValue == 86) {
        this.getClipboard();
      } else if (flag && intValue == 65) {
        this.secondaryEnabled = true;
      } else if (!flag || intValue != 67 && intValue != 88) {
        if (intValue != 259 && intValue != 261) {
          if (intValue != 257 && intValue != 335) {
            if (intValue == 256) {
              this.primaryEnabled = false;
              this.secondaryEnabled = false;
            }
          } else if (this.quaternaryEnabled) {
            this.loadBrowse(0);
          } else {
            this.importCode();
          }
        } else {
          if (this.secondaryEnabled) {
            this.updatePrimaryString("");
          } else if (!this.getString().isEmpty()) {
            String text = this.getString().substring(0, this.getString().length() - 1);
            this.updatePrimaryString(text);
          }
          this.secondaryEnabled = false;
        }
      } else {
        MinecraftClient.getInstance().keyboard.setClipboard(this.getString());
        if (intValue == 88) {
          this.updatePrimaryString("");
        }
      }
      return true;
    } else {
      if (!this.enabled) {
        return false;
      }
      if (this.secondaryCount >= 0) {
        switch (intValue) {
          case 256:
            this.resetSecondaryCount();
            break;
          case 257:
          case 335:
            this.getCONFIG_SLOTSForStringBuilder();
            break;
          case 259:
            if (this.stringBuilder.length() > 0) {
              this.stringBuilder.deleteCharAt(this.stringBuilder.length() - 1);
            }
        }
        return true;
      } else if (this.confirmation != null) {
        switch (intValue) {
          case 256:
            this.confirmation = null;
            break;
          case 257:
          case 335:
            this.getCONFIG_SLOTSForConfirmation();
        }
        return true;
      } else if (intValue == 256) {
        this.clampForGuiAnimation();
        GuiTransitions.isUiSoundsAndSoundManager();
        return true;
      } else {
        return true;
      }
    }
  }

  public boolean canUpdatePrimaryString(int intValue) {
    if (this.enabled && this.primaryEnabled && this.confirmation == null) {
      if (this.quaternaryEnabled && intValue >= 32 && intValue < 127
          || intValue == 45
          || intValue >= 97 && intValue <= 122
          || intValue >= 65 && intValue <= 90
          || intValue >= 48 && intValue <= 57) {
        if (this.secondaryEnabled) {
          this.updatePrimaryString("");
        }
        this.secondaryEnabled = false;
        if (this.getString().length() < (this.quaternaryEnabled ? 64 : 32)) {
          String text =
              this.getString()
                  + (this.quaternaryEnabled
                      ? Character.toString(intValue)
                      : Character.toString(intValue).toUpperCase(Locale.ROOT));
          this.updatePrimaryString(text);
        }
      }
      return true;
    } else if (this.enabled && (this.secondaryCount >= 0 || this.primaryEnabled)) {
      if (this.stringBuilder.length() >= 24) {
        return true;
      }
      char character = (char) intValue;
      if (character >= ' ' && character < 127) {
        this.stringBuilder.append(character);
      }
      return true;
    } else {
      return false;
    }
  }

  private void getAsJsonObject(ConfigPanel.Action action2, int slot2) {
    ConfigSlots confiG_SLOTS = this.getCONFIG_SLOTS();
    switch (action2) {
      case ACTIVATE:
        int active = slot2;
        this.getCONFIG_SLOTSAndActivate(active);
        break;
      case SAVE:
        if (confiG_SLOTS.getAsJsonObject(slot2).filled()) {
          this.confirmation =
              new ConfigPanel.Confirmation(
                  ConfigPanel.Action.SAVE,
                  slot2,
                  "Overwrite \"" + confiG_SLOTS.getAsJsonObject(slot2).name() + "\"?",
                  "This replaces the config saved in slot " + (slot2 + 1) + ".",
                  (String) null);
        } else {
          this.getCONFIG_SLOTSWithCount(slot2);
        }
        break;
      case RENAME:
        this.setLength(slot2);
        break;
      case DELETE:
        this.confirmation =
            new ConfigPanel.Confirmation(
                ConfigPanel.Action.DELETE,
                slot2,
                "Delete \"" + confiG_SLOTS.getAsJsonObject(slot2).name() + "\"?",
                "This permanently removes slot " + (slot2 + 1) + ".",
                (String) null);
        break;
      case EXPORT:
        this.message = "Publishing is disabled. Only jivido is available online.";
        break;
      case COPY:
        int intValue = slot2;
        this.getMessage(intValue);
        break;
      case BROWSE_COPY:
        if (slot2 < this.sharedConfigs.size()) {
          String clipboard = this.sharedConfigs.get(slot2).code();
          this.setClipboard(clipboard);
        }
        break;
      case BROWSE_IMPORT:
        if (slot2 < this.sharedConfigs.size()) {
          this.string = this.sharedConfigs.get(slot2).code();
          this.importCode();
        }
        break;
      case ICON:
        confiG_SLOTS.getAsJsonObjectWithCount(slot2);
    }
  }

  private void getCONFIG_SLOTSForConfirmation() {
    ConfigPanel.Confirmation confirmation2 = this.confirmation;
    this.confirmation = null;
    if (confirmation2 != null) {
      if (confirmation2.action() == ConfigPanel.Action.SAVE) {
        int active = confirmation2.slot();
        this.getCONFIG_SLOTSWithCount(active);
      } else if (confirmation2.action() == ConfigPanel.Action.DELETE) {
        int intValue = confirmation2.slot();
        this.getCONFIG_SLOTS(intValue);
      }
    }
  }

  private void getCONFIG_SLOTS(int intValue) {
    String text = this.getCONFIG_SLOTS().getAsJsonObject(intValue).name();
    if (this.getCONFIG_SLOTS().canAsJsonObject(intValue)) {
      String text2 = "Deleted \"" + text + "\"";
      this.getJsonType(text2);
    } else {
      this.getJsonType("Couldn't delete the config");
    }
  }

  private void getCONFIG_SLOTSWithCount(int active) {
    if (this.getCONFIG_SLOTS().canReadAllBytes(active)) {
      String text = this.getCONFIG_SLOTS().getAsJsonObject(active).name();
      String text2 = "Saved to \"" + text + "\"";
      this.getJsonType(text2);
    } else {
      this.getJsonType("Couldn't save the config");
    }
  }

  private void getCONFIG_SLOTSAndActivate(int active) {
    if (this.getCONFIG_SLOTS().activate(active)) {
      String text = this.getCONFIG_SLOTS().getAsJsonObject(active).name();
      String text2 = "Activated \"" + text + "\"";
      this.getJsonType(text2);
    } else {
      this.getJsonType("That slot is empty");
    }
  }

  private void setLength(int secondaryCount2) {
    this.secondaryCount = secondaryCount2;
    this.stringBuilder.setLength(0);
    this.stringBuilder.append(this.getCONFIG_SLOTS().getAsJsonObject(secondaryCount2).name());
  }

  private void getCONFIG_SLOTSForStringBuilder() {
    if (this.secondaryCount >= 0) {
      this.getCONFIG_SLOTS().getAsJsonObject(this.secondaryCount, this.stringBuilder.toString());
      this.secondaryCount = -1;
    }
  }

  private void resetSecondaryCount() {
    this.secondaryCount = -1;
  }

  private boolean matchesAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    return floatValue >= floatValue3
        && floatValue <= floatValue3 + floatValue5
        && floatValue2 >= floatValue4
        && floatValue2 <= floatValue4 + floatValue6;
  }

  private void getJsonType(String text) {
    GuiStateStore.getJsonType();
    GuiStateStore.getJsonType().sendMessage(text);
  }

  private boolean canClipboard(String clipboard) {
    try {
      Keyboard keyboard = MinecraftClient.getInstance().keyboard;
      keyboard.setClipboard(clipboard);
      return clipboard.equals(keyboard.getClipboard());
    } catch (Exception failure) {
      return false;
    }
  }

  private static String computeString(long longValue) {
    if (longValue <= 0L) {
      return "just now";
    }
    long longValue2 = System.currentTimeMillis() - longValue;
    if (longValue2 < 60000L) {
      return "just now";
    }
    long longValue3 = longValue2 / 60000L;
    if (longValue3 < 60L) {
      return longValue3 + "m ago";
    }
    long longValue4 = longValue3 / 60L;
    return longValue4 < 24L ? longValue4 + "h ago" : longValue4 / 24L + "d ago";
  }

  public void resetEnabled(int intValue) {
    this.clamp();
    this.setLength(intValue);
  }

  public void resetEnabledWithCount(int slot2) {
    this.clamp();
    this.confirmation =
        new ConfigPanel.Confirmation(
            ConfigPanel.Action.SAVE,
            slot2,
            "Overwrite \"" + this.getCONFIG_SLOTS().getAsJsonObject(slot2).name() + "\"?",
            "This replaces the config saved in slot " + (slot2 + 1) + ".",
            (String) null);
  }

  public void resetEnabledAndClamp(int slot2) {
    this.clamp();
    this.confirmation =
        new ConfigPanel.Confirmation(
            ConfigPanel.Action.DELETE,
            slot2,
            "Delete \"" + this.getCONFIG_SLOTS().getAsJsonObject(slot2).name() + "\"?",
            "This permanently removes slot " + (slot2 + 1) + ".",
            (String) null);
  }

  public static void ensureInitialized() {}

  private enum Action {
    ACTIVATE,
    SAVE,
    RENAME,
    DELETE,
    EXPORT,
    COPY,
    BROWSE_COPY,
    BROWSE_IMPORT,
    ICON;
  }

  private static final class ButtonBounds {
    final ConfigPanel.Action action;
    final int count;
    final float amount;
    final float primaryAmount;
    final float secondaryAmount;
    final float tertiaryAmount;
    final boolean enabled;

    ButtonBounds(
        ConfigPanel.Action action2,
        int count2,
        float amount2,
        float primaryAmount2,
        float secondaryAmount2,
        float tertiaryAmount2,
        boolean enabled2) {
      this.action = action2;
      this.count = count2;
      this.amount = amount2;
      this.primaryAmount = primaryAmount2;
      ConfigPanel.ensureInitialized();
      this.secondaryAmount = secondaryAmount2;
      this.tertiaryAmount = tertiaryAmount2;
      this.enabled = enabled2;
      FeatureModule.ensureInitialized();
    }

    boolean matchesAmount(float floatValue, float floatValue2) {
      ConfigPanel.ensureInitialized();
      return floatValue >= this.amount
          && floatValue <= this.amount + this.secondaryAmount
          && floatValue2 >= this.primaryAmount
          && floatValue2 <= this.primaryAmount + this.tertiaryAmount;
    }
  }

  private record Confirmation(
      ConfigPanel.Action action, int slot, String title, String body, String payload) {}

  private record ActionButton(Action action, String label, boolean primary, boolean danger) {}
}
