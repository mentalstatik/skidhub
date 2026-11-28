package water.client.internal;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.util.math.Vec3d;
import water.client.legacy.LegacyCategory;

public class SharedGuiInput {
  private SharedPlayerGuiState sharedPlayerGuiState;
  private ThemePaletteState themePaletteState;
  private final Set<String> strings;
  private boolean enabled;

  public SharedGuiInput(SharedPlayerGuiState sharedPlayerGuiState2) {
    WorldGuiRenderer.ensureInitialized();
    this.strings = new HashSet<>();
    this.sharedPlayerGuiState = sharedPlayerGuiState2;
    this.themePaletteState =
        ThemePaletteState.computeThemePaletteState(
            sharedPlayerGuiState2 != null ? sharedPlayerGuiState2.theme() : null);
    if (sharedPlayerGuiState2 != null && sharedPlayerGuiState2.enabledModules() != null) {
      this.strings.addAll(sharedPlayerGuiState2.enabledModules());
    }
  }

  public void enabledModules(SharedPlayerGuiState sharedPlayerGuiState2) {
    WorldGuiRenderer.ensureInitialized();
    this.sharedPlayerGuiState = sharedPlayerGuiState2;
    this.themePaletteState =
        ThemePaletteState.computeThemePaletteState(
            sharedPlayerGuiState2 != null ? sharedPlayerGuiState2.theme() : null);
    this.strings.clear();
    if (sharedPlayerGuiState2 != null && sharedPlayerGuiState2.enabledModules() != null) {
      this.strings.addAll(sharedPlayerGuiState2.enabledModules());
    }
  }

  public void resetEnabled() {
    this.enabled = true;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public SharedPlayerGuiState getSharedPlayerGuiState() {
    return this.sharedPlayerGuiState;
  }

  public ThemePaletteState getThemePaletteState() {
    return this.themePaletteState;
  }

  public Set<String> getStrings() {
    return this.strings;
  }

  public float primaryGetAmount() {
    return 1.0F;
  }

  public boolean matchesState() {
    return false;
  }

  public float secondaryGetAmount() {
    return 1.0F;
  }

  public float tertiaryGetAmount() {
    return 1.0F;
  }

  public LegacyCategory getLegacyCategoryForVISUALS() {
    WorldGuiRenderer.ensureInitialized();
    if (this.sharedPlayerGuiState != null) {
      if (this.sharedPlayerGuiState.category() != null) {
        try {
          return LegacyCategory.valueOf(this.sharedPlayerGuiState.category().toUpperCase());
        } catch (Exception failure) {
          return LegacyCategory.VISUALS;
        }
      }
    }
    return LegacyCategory.VISUALS;
  }

  public LegacyCategory getLegacyCategory() {
    return this.getLegacyCategoryForVISUALS();
  }

  public float quaternaryGetAmount() {
    return 1.0F;
  }

  public float quinaryGetAmount() {
    return 1.0F;
  }

  public float senaryGetAmount() {
    return 1.0F;
  }

  public float septenaryGetAmount() {
    return 1.0F;
  }

  public float octonaryGetAmount() {
    return 1.0F;
  }

  public float computeAmount(int intValue) {
    return 1.0F;
  }

  public float nonaryGetAmount() {
    return 1.0F;
  }

  public float denaryGetAmount() {
    return 0.0F;
  }

  public String getString() {
    WorldGuiRenderer.ensureInitialized();
    String text;
    if (this.sharedPlayerGuiState != null) {
      text = this.sharedPlayerGuiState.popupModule();
    } else {
      text = null;
    }
    return text;
  }

  public float getAmountForSharedPlayerGuiState() {
    WorldGuiRenderer.ensureInitialized();
    float floatValue;
    if (this.sharedPlayerGuiState != null) {
      floatValue = this.sharedPlayerGuiState.popupX();
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getAmountAndPopupY() {
    WorldGuiRenderer.ensureInitialized();
    float floatValue;
    if (this.sharedPlayerGuiState != null) {
      floatValue = this.sharedPlayerGuiState.popupY();
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public List<SharedSettingState> getList() {
    WorldGuiRenderer.ensureInitialized();
    List list;
    if (this.sharedPlayerGuiState != null) {
      list = this.sharedPlayerGuiState.popupRows();
    } else {
      list = List.of();
    }
    return list;
  }

  public float getAmountAndPopupModule() {
    WorldGuiRenderer.ensureInitialized();
    if (this.sharedPlayerGuiState != null) {
      if (this.sharedPlayerGuiState.popupModule() != null) {
        if (!this.sharedPlayerGuiState.popupModule().isEmpty()) {
          return 1.0F;
        }
      }
    }
    return 0.0F;
  }

  public void initialize() {}

  public void initializeForSharedGuiInput() {}

  public Vec3d getVec3D() {
    WorldGuiRenderer.ensureInitialized();
    Vec3d vec3d;
    if (this.sharedPlayerGuiState != null) {
      vec3d = this.sharedPlayerGuiState.anchor();
    } else {
      vec3d = Vec3d.ZERO;
    }
    return vec3d;
  }

  public float getAmountAndPitch() {
    WorldGuiRenderer.ensureInitialized();
    float floatValue;
    if (this.sharedPlayerGuiState != null) {
      floatValue = this.sharedPlayerGuiState.pitch();
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getAmountAndYaw() {
    WorldGuiRenderer.ensureInitialized();
    float floatValue;
    if (this.sharedPlayerGuiState != null) {
      floatValue = this.sharedPlayerGuiState.yaw();
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getAmount() {
    return this.getAmountAndPitch();
  }

  public float getAmountForSharedGuiInput() {
    return this.getAmountAndYaw();
  }

  public float getAmountAndListScroll() {
    WorldGuiRenderer.ensureInitialized();
    float floatValue;
    if (this.sharedPlayerGuiState != null) {
      floatValue = this.sharedPlayerGuiState.listScroll();
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getAmountAndEventsScroll() {
    WorldGuiRenderer.ensureInitialized();
    float floatValue;
    if (this.sharedPlayerGuiState != null) {
      floatValue = this.sharedPlayerGuiState.eventsScroll();
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getAmountAndThemesScroll() {
    WorldGuiRenderer.ensureInitialized();
    float floatValue;
    if (this.sharedPlayerGuiState != null) {
      floatValue = this.sharedPlayerGuiState.themesScroll();
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getAmountAndPopupScroll() {
    WorldGuiRenderer.ensureInitialized();
    float floatValue;
    if (this.sharedPlayerGuiState != null) {
      floatValue = this.sharedPlayerGuiState.popupScroll();
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getContentAlpha() {
    return 1.0F;
  }

  public void primaryInitialize() {}

  public void secondaryInitialize() {}

  public boolean matchesStateForSharedGuiInput() {
    return this.sharedPlayerGuiState != null;
  }

  public boolean primaryMatchesState() {
    return false;
  }

  public float getCloseProgress() {
    return 0.0F;
  }

  public float[] getAmountArray() {
    return new float[] {0.0F, 0.0F, 430.0F, 290.0F};
  }

  public GuiShatterEffect.ShatterState getShatterState() {
    return null;
  }
}
