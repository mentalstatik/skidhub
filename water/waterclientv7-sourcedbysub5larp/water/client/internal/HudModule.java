package water.client.internal;

import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public abstract class HudModule extends LegacyModule {
  protected HudModule(String text, String text2) {
    super(text, text2, LegacyCategory.DISPLAY);
  }

  @Override
  public boolean defaultEnabled() {
    return true;
  }
}
