package water.client.internal;

public final class ModuleSettings {
  private boolean configuredEnabled;
  private boolean active;

  public void setEnabled(boolean enabled2) {
    this.configuredEnabled = enabled2;
    this.active = enabled2;
  }

  public void deactivate() {
    this.active = false;
  }

  public boolean isConfiguredEnabled() {
    return this.configuredEnabled;
  }

  public boolean isActive() {
    return this.active;
  }
}
