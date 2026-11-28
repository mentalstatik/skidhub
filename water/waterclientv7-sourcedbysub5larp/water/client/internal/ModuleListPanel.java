package water.client.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class ModuleListPanel extends GuiPanel {
  private final GuiCategory SETTINGS;
  private final List<ClickGuiPanels> clickGuiPanelss = new ArrayList<>();
  private boolean enabled;
  private String string = "";
  private static final String c = "Byte Chunk Beta";
  private static final long d = 374758196562L;

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public ModuleListPanel(
      GuiCategory SETTINGS2,
      GuiLayoutState guiLayoutState,
      GuiThemeState guiThemeState,
      ClickGuiLayout selected) {
    super(guiThemeState, selected.panel(SETTINGS2.name()));
    this.SETTINGS = SETTINGS2;
    var arrayList = new ArrayList<>(guiLayoutState.inCategory(SETTINGS2));
    var list =
        arrayList.stream()
            .filter(settingViewFactory -> c.equals(settingViewFactory.text()))
            .toList();
    arrayList.removeAll(list);
    arrayList.sort(Comparator.comparing(SettingViewFactory::text));
    Collections.shuffle(arrayList, new Random(d + SETTINGS2.ordinal()));
    arrayList.addAll(list);
    for (SettingViewFactory settingViewFactory2 :
        (java.lang.Iterable<SettingViewFactory>) (java.lang.Iterable<?>) arrayList) {
      this.clickGuiPanelss.add(new ClickGuiPanels(settingViewFactory2, guiThemeState, selected));
    }
  }

  @Override
  public void render(
      GuiRenderer guiRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    super.render(guiRenderer, floatValue, floatValue2, floatValue3, floatValue4);
  }

  public void updateX(float x, float y) {
    this.column.x = x;
    this.column.y = y;
  }

  public void updateString(String text) {
    this.string = text == null ? "" : text.toLowerCase(Locale.ROOT).trim();
  }

  private List visibleEntries() {
    var stream = this.clickGuiPanelss.stream();
    return stream
        .filter(
            clickGuiPanels ->
                (!this.enabled || clickGuiPanels.getSettingViewFactory().isEnabled())
                    && (this.string.isEmpty()
                        || clickGuiPanels
                            .getSettingViewFactory()
                            .text()
                            .toLowerCase(Locale.ROOT)
                            .contains(this.string)))
        .toList();
  }

  public boolean matchesState() {
    return !this.visibleEntries().isEmpty();
  }

  @Override
  protected String title() {
    return this.SETTINGS.getDisplayName();
  }

  @Override
  protected String iconGlyph() {
    return this.SETTINGS.getIconGlyph();
  }

  @Override
  protected int icon() {
    return CategoryIcons.computeCount(this.SETTINGS);
  }

  @Override
  protected float contentHeight(GuiRenderer guiRenderer) {
    float floatValue = 6.0F;
    for (ClickGuiPanels clickGuiPanels :
        (java.lang.Iterable<ClickGuiPanels>) (java.lang.Iterable<?>) this.visibleEntries()) {
      clickGuiPanels.updateAmount(this.minForGuiPanel() - 8.0F);
      floatValue += clickGuiPanels.getAmount(guiRenderer);
    }
    return floatValue;
  }

  @Override
  protected void renderContent(
      GuiRenderer guiRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    float floatValue6 = floatValue + 3.0F;
    float floatValue7 = this.minForGuiPanel() - 8.0F;
    for (ClickGuiPanels clickGuiPanels :
        (java.lang.Iterable<ClickGuiPanels>) (java.lang.Iterable<?>) this.visibleEntries()) {
      clickGuiPanels.updateAmount(this.column.x + 4.0F, floatValue6, floatValue7);
      float amount = clickGuiPanels.getAmount(guiRenderer);
      if (floatValue6 + amount > floatValue4 && floatValue6 < floatValue5 - 3.0F) {
        this.primaryGetAmount();
        clickGuiPanels.getAmount(guiRenderer, floatValue2, floatValue3);
      }
      floatValue6 += amount;
    }
  }

  @Override
  public boolean mouseClicked(float floatValue, float floatValue2, int intValue) {
    List list = this.visibleEntries();
    for (int index = 0; index < list.size(); index++) {
      ClickGuiPanels clickGuiPanels = (ClickGuiPanels) list.get(index);
      if (clickGuiPanels.canAmount(floatValue, floatValue2, intValue)) {
        if (intValue == 1 && clickGuiPanels.isEnabled() && index >= Math.max(0, list.size() - 2)) {
          this.resetEnabled();
        }
        return true;
      }
    }
    return false;
  }

  @Override
  public void mouseDragged(float floatValue, float floatValue2) {
    for (ClickGuiPanels clickGuiPanels :
        (java.lang.Iterable<ClickGuiPanels>) (java.lang.Iterable<?>) this.visibleEntries()) {
      clickGuiPanels.applyClickGuiPanels(floatValue, floatValue2);
    }
  }

  @Override
  public void mouseReleased() {
    for (ClickGuiPanels clickGuiPanels :
        (java.lang.Iterable<ClickGuiPanels>) (java.lang.Iterable<?>) this.visibleEntries()) {
      clickGuiPanels.applyClickGuiPanels();
    }
  }

  @Override
  public boolean keyPressed(int intValue) {
    for (ClickGuiPanels clickGuiPanels :
        (java.lang.Iterable<ClickGuiPanels>) (java.lang.Iterable<?>) this.visibleEntries()) {
      if (clickGuiPanels.matchesCount(intValue)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public boolean charTyped(int intValue) {
    for (ClickGuiPanels clickGuiPanels :
        (java.lang.Iterable<ClickGuiPanels>) (java.lang.Iterable<?>) this.visibleEntries()) {
      if (clickGuiPanels.matchesCountForSettingsPanel(intValue)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public boolean isListening() {
    for (ClickGuiPanels clickGuiPanels :
        (java.lang.Iterable<ClickGuiPanels>) (java.lang.Iterable<?>) this.visibleEntries()) {
      if (clickGuiPanels.isListening()) {
        return true;
      }
    }
    return false;
  }
}
