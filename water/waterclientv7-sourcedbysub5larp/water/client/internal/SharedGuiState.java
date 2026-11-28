package water.client.internal;

import java.util.List;

public record SharedGuiState(
    String category,
    int eventsSub,
    float eventsScroll,
    float listScroll,
    float mouseX,
    float mouseY,
    String popupModule,
    float popupScroll,
    float popupX,
    float popupY,
    List<SharedSettingState> popupRows,
    String search,
    List<String> enabledModules,
    String role,
    String avatarUrl,
    SharedThemeState theme,
    String selectedTheme,
    float themesScroll) {
  public String category() {
    return this.category;
  }

  public int eventsSub() {
    return this.eventsSub;
  }

  public float eventsScroll() {
    return this.eventsScroll;
  }

  public float listScroll() {
    return this.listScroll;
  }

  public float mouseX() {
    return this.mouseX;
  }

  public float mouseY() {
    return this.mouseY;
  }

  public String popupModule() {
    return this.popupModule;
  }

  public float popupScroll() {
    return this.popupScroll;
  }

  public float popupX() {
    return this.popupX;
  }

  public float popupY() {
    return this.popupY;
  }

  public List<SharedSettingState> popupRows() {
    return this.popupRows;
  }

  public String search() {
    return this.search;
  }

  public List<String> enabledModules() {
    return this.enabledModules;
  }

  public String role() {
    return this.role;
  }

  public String avatarUrl() {
    return this.avatarUrl;
  }

  public SharedThemeState theme() {
    return this.theme;
  }

  public String selectedTheme() {
    return this.selectedTheme;
  }

  public float themesScroll() {
    return this.themesScroll;
  }
}
