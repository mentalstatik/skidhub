package water.client.internal;

import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import water.client.module.features.WaterModule;

public class ClickGuiLayout {
  private final Map<String, ClickGuiLayout.Column> columnsByString = new LinkedHashMap<>();
  private SettingViewFactory settingViewFactory;
  private boolean enabled;
  private boolean custom;
  private float amount = -1.0F;
  private float primaryAmount = -1.0F;

  public void resetCustom() {
    this.custom = true;
  }

  public void resetCustomForClickGuiLayout() {
    this.custom = false;
    this.enabled = false;
  }

  public boolean isCustom() {
    return this.custom;
  }

  public ClickGuiLayout() {
    float x2 = 16.0F;
    for (GuiCategory guiCategory : GuiCategory.values()) {
      this.columnsByString.put(guiCategory.name(), new ClickGuiLayout.Column(x2, 52.0F));
      x2 += 222.0F;
    }
    this.columnsByString.put("__themes__", new ClickGuiLayout.Column(x2, 340.0F));
    this.columnsByString.put("__search__", new ClickGuiLayout.Column(x2, 52.0F));
  }

  public void updateX(float amount2, float primaryAmount2) {
    ClickGuiScreen.ensureInitialized();
    if (!this.custom) {
      float floatValue = GuiPanel.min();
      WaterModule.ensureInitialized();
      float floatValue2 =
          Math.min(30.0F, Math.max(0.0F, (amount2 - 5.0F * floatValue - 32.0F) / 2.0F));
      int index = 0;
      for (GuiCategory guiCategory : GuiCategory.values()) {
        if (guiCategory != GuiCategory.SETTINGS) {
          ClickGuiLayout.Column column = this.panel(guiCategory.name());
          column.x = floatValue2 + index++ * (floatValue + 8.0F);
          column.y = 30.0F;
        }
      }
      this.enabled = true;
      this.amount = amount2;
      this.primaryAmount = primaryAmount2;
    }
  }

  public ClickGuiLayout.Column panel(String text) {
    return this.columnsByString.computeIfAbsent(
        text, text2 -> new ClickGuiLayout.Column(16.0F, 16.0F));
  }

  public SettingViewFactory getSettingViewFactory() {
    return this.settingViewFactory;
  }

  public void setSettingViewFactory(SettingViewFactory settingViewFactory2) {
    this.settingViewFactory = settingViewFactory2;
  }

  public JsonObject getAddProperty() {
    JsonObject jsonObject = new JsonObject();
    ClickGuiScreen.ensureInitialized();
    jsonObject.addProperty("v", 16);
    jsonObject.addProperty("custom", this.custom);
    jsonObject.addProperty("panelWidth", GuiPanel.min());
    WaterModule.ensureInitialized();
    jsonObject.addProperty("panelGap", 8);
    for (Entry entry : this.columnsByString.entrySet()) {
      JsonObject value = new JsonObject();
      value.addProperty("x", ((ClickGuiLayout.Column) entry.getValue()).x);
      value.addProperty("y", ((ClickGuiLayout.Column) entry.getValue()).y);
      value.addProperty("collapsed", ((ClickGuiLayout.Column) entry.getValue()).collapsed);
      jsonObject.add((String) entry.getKey(), value);
    }
    return jsonObject;
  }

  public void has(JsonObject jsonObject) {
    boolean flag;
    label63:
    {
      ClickGuiScreen.ensureInitialized();
      if (jsonObject.has("panelWidth")
          && jsonObject.has("panelGap")
          && !(Math.abs(jsonObject.get("panelWidth").getAsFloat() - GuiPanel.min()) > 0.5F)) {
        float asFloat = jsonObject.get("panelGap").getAsFloat();
        WaterModule.ensureInitialized();
        if (!(Math.abs(asFloat - 8.0F) > 0.5F)) {
          flag = false;
          break label63;
        }
      }
      flag = true;
    }
    boolean flag2 = flag;
    if (jsonObject.has("v") && jsonObject.get("v").getAsInt() >= 16 && !flag2) {
      if (jsonObject.has("v")
          && jsonObject.get("v").getAsInt() >= 16
          && jsonObject.has("custom")
          && jsonObject.get("custom").getAsBoolean()) {
        this.enabled = true;
        this.custom = true;
        for (Entry entry : this.columnsByString.entrySet()) {
          JsonObject asJsonObject = jsonObject.getAsJsonObject((String) entry.getKey());
          if (asJsonObject != null) {
            if (asJsonObject.has("x")) {
              ((ClickGuiLayout.Column) entry.getValue()).x = asJsonObject.get("x").getAsFloat();
            }
            if (asJsonObject.has("y")) {
              ((ClickGuiLayout.Column) entry.getValue()).y = asJsonObject.get("y").getAsFloat();
            }
            if (asJsonObject.has("collapsed")) {
              ((ClickGuiLayout.Column) entry.getValue()).collapsed =
                  asJsonObject.get("collapsed").getAsBoolean();
            }
          }
        }
      }
    } else {
      this.resetCustomForClickGuiLayout();
      for (ClickGuiLayout.Column column : this.columnsByString.values()) {
        column.collapsed = false;
      }
    }
  }

  public static class Column {
    public float x;
    public float y;
    public boolean collapsed;

    Column(float x2, float y2) {
      this.x = x2;
      this.y = y2;
    }
  }
}
