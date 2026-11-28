package water.client.internal;

import water.client.module.FeatureModule;

public final class MovementKeysEvent extends CancellableEvent {
  private boolean enabled;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private boolean tertiaryEnabled;
  private boolean quaternaryEnabled;
  private boolean quinaryEnabled;
  private boolean senaryEnabled;

  public MovementKeysEvent(
      boolean enabled2,
      boolean primaryEnabled2,
      boolean secondaryEnabled2,
      boolean tertiaryEnabled2,
      boolean quaternaryEnabled2,
      boolean quinaryEnabled2,
      boolean senaryEnabled2) {
    this.enabled = enabled2;
    this.primaryEnabled = primaryEnabled2;
    this.secondaryEnabled = secondaryEnabled2;
    this.tertiaryEnabled = tertiaryEnabled2;
    EntityRenderEvent.ensureInitialized();
    this.quaternaryEnabled = quaternaryEnabled2;
    this.quinaryEnabled = quinaryEnabled2;
    this.senaryEnabled = senaryEnabled2;
    FeatureModule.ensureInitialized();
  }

  public boolean isEnabledForEnabled() {
    return this.enabled;
  }

  public boolean isPrimaryEnabled() {
    return this.primaryEnabled;
  }

  public boolean isSecondaryEnabled() {
    return this.secondaryEnabled;
  }

  public boolean isTertiaryEnabled() {
    return this.tertiaryEnabled;
  }

  public boolean isQuaternaryEnabled() {
    return this.quaternaryEnabled;
  }

  public boolean isSenaryEnabled() {
    return this.senaryEnabled;
  }

  public boolean isQuinaryEnabled() {
    return this.quinaryEnabled;
  }

  public void setPrimaryEnabled(boolean primaryEnabled2) {
    this.primaryEnabled = primaryEnabled2;
  }

  public void setSecondaryEnabled(boolean secondaryEnabled2) {
    this.secondaryEnabled = secondaryEnabled2;
  }

  public void setQuinaryEnabled(boolean quinaryEnabled2) {
    this.quinaryEnabled = quinaryEnabled2;
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public void setTertiaryEnabled(boolean tertiaryEnabled2) {
    this.tertiaryEnabled = tertiaryEnabled2;
  }

  public void setSenaryEnabled(boolean senaryEnabled2) {
    this.senaryEnabled = senaryEnabled2;
  }

  public void setQuaternaryEnabled(boolean quaternaryEnabled2) {
    this.quaternaryEnabled = quaternaryEnabled2;
  }
}
