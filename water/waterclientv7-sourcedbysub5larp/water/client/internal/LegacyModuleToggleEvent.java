package water.client.internal;

import water.client.legacy.LegacyModule;

public final class LegacyModuleToggleEvent extends Event {
  private final LegacyModule legacyModule;
  private final boolean enabled;

  public LegacyModuleToggleEvent(LegacyModule legacyModule2, boolean enabled2) {
    this.legacyModule = legacyModule2;
    this.enabled = enabled2;
  }

  public LegacyModule getLegacyModule() {
    return this.legacyModule;
  }

  public boolean isEnabled() {
    return this.enabled;
  }
}
