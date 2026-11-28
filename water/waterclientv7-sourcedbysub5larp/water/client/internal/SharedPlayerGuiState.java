package water.client.internal;

import java.util.List;
import net.minecraft.util.math.Vec3d;

public record SharedPlayerGuiState(
    String identityKey,
    String profileUsername,
    String minecraftUsername,
    String world,
    double x,
    double y,
    double z,
    boolean open,
    Vec3d anchor,
    float yaw,
    float pitch,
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
    GuiShatterState closeState,
    SharedThemeState theme,
    String selectedTheme,
    float themesScroll) {
  public String identityKey() {
    return this.identityKey;
  }

  public String profileUsername() {
    return this.profileUsername;
  }

  public String minecraftUsername() {
    return this.minecraftUsername;
  }

  public String world() {
    return this.world;
  }

  public double x() {
    return this.x;
  }

  public double y() {
    return this.y;
  }

  public double z() {
    return this.z;
  }

  public boolean open() {
    return this.open;
  }

  public Vec3d anchor() {
    return this.anchor;
  }

  public float yaw() {
    return this.yaw;
  }

  public float pitch() {
    return this.pitch;
  }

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

  public GuiShatterState closeState() {
    return this.closeState;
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
