package water.client.legacy.module;

import water.client.internal.KeyBind;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public final class ClickGuiModule extends LegacyModule {
  public ClickGuiModule() {
    super("ClickGui", "Открывает клик-меню клиента.", LegacyCategory.DISPLAY);
    this.resetTertiaryEnabled(KeyBind.computeKeyBind(344));
  }
}
