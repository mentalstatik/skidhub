package water.client.legacy.module;

import water.client.internal.MultiSelectValue;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public class NoRenderModule extends LegacyModule {
  private static NoRenderModule INSTANCE;
  private final MultiSelectValue elementsSetting =
      this.getRunnable(
          new MultiSelectValue(
              "Элементы",
              "Какие элементы рендера скрывать.",
              new String[] {
                "Огонь",
                "Огонь на сущностях",
                "Тряска камеры",
                "Покачивание камеры",
                "Динамика поля зрения",
                "Таблица счёта",
                "Полоса босса",
                "Свечение"
              },
              "Огонь",
              "Огонь на сущностях",
              "Тряска камеры"));

  public NoRenderModule() {
    super("No Render", "Скрывает выбранные визуальные эффекты.", LegacyCategory.VISUALS);
    INSTANCE = this;
  }

  public static NoRenderModule getINSTANCEForINSTANCE() {
    return INSTANCE;
  }

  public static boolean isElements(String text) {
    if (INSTANCE != null && INSTANCE.isEnabled()) {
      NoRenderModule noRenderModule = INSTANCE;
      noRenderModule.applyNoRenderModule();
      NoRenderModule noRenderModule2 = INSTANCE;
      return noRenderModule2.elementsSetting.isSelected(text);
    } else {
      return false;
    }
  }

  private void applyNoRenderModule() {
    if (this.elementsSetting.unmodifiableList().isEmpty()) {
      this.elementsSetting.computeMultiSelectSettingForAliasesList(
          "Огонь", "Огонь на сущностях", "Тряска камеры");
    }
  }
}
