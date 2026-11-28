package water.client.legacy.module;

import java.awt.Color;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import water.client.internal.BooleanSetting;
import water.client.internal.ColorSetting;
import water.client.internal.GlStateSnapshot;
import water.client.internal.HolyWorldItemCategory;
import water.client.internal.HolyWorldPotion;
import water.client.internal.NumberSetting;
import water.client.internal.Render2D;
import water.client.internal.SeparatorSetting;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public class ItemHighlightModule extends LegacyModule {
  private static ItemHighlightModule INSTANCE;
  private final Map<HolyWorldPotion, ColorSetting> colorSettingsByHolyWorldPotion =
      new EnumMap<>(HolyWorldPotion.class);
  private final Map<Item, ItemHighlightModule.HighlightSetting> highlightSettingsByItem =
      new LinkedHashMap<>();
  private final NumberSetting opacitySetting =
      this.getRunnable(
          new NumberSetting("Прозрачность", "Непрозрачность фона.")
              .computeAmount(0, 100)
              .computeAmount(1)
              .setValue(80.0F));

  public ItemHighlightModule() {
    super("ItemHighlight", "Подсвечивает фон ячеек для нужных предметов.", LegacyCategory.VISUALS);
    INSTANCE = this;
    for (HolyWorldPotion holyWorldPotion : HolyWorldPotion.values()) {
      ColorSetting runnable =
          this.getRunnable(
              new ColorSetting(
                  holyWorldPotion.getDisplayName(),
                  "Цвет фона для «" + holyWorldPotion.getDisplayName() + "».",
                  new Color(holyWorldPotion.getDefaultColor() | 0xFF000000, true)));
      this.colorSettingsByHolyWorldPotion.put(holyWorldPotion, runnable);
    }
    this.getRunnable(new SeparatorSetting("Предметы"));
    Item ENDER_PEARL = Items.ENDER_PEARL;
    Color color2 = new Color(0, 150, 0);
    ItemHighlightModule itemHighlightModule = this;
    String text = "Эндер пёрл";
    this.addItem(ENDER_PEARL, text, color2);
    ENDER_PEARL = Items.SNOWBALL;
    Color color3 = new Color(100, 200, 255);
    itemHighlightModule = this;
    text = "Снежок";
    this.addItem(ENDER_PEARL, text, color3);
    ENDER_PEARL = Items.NETHERITE_SCRAP;
    Color color4 = new Color(200, 180, 150);
    itemHighlightModule = this;
    text = "Трапка";
    this.addItem(ENDER_PEARL, text, color4);
    ENDER_PEARL = Items.LANTERN;
    Color color5 = new Color(255, 150, 0);
    itemHighlightModule = this;
    text = "Светильник";
    this.addItem(ENDER_PEARL, text, color5);
    ENDER_PEARL = Items.FIRE_CHARGE;
    Color color6 = new Color(255, 0, 0);
    itemHighlightModule = this;
    text = "Взрывная т";
    this.addItem(ENDER_PEARL, text, color6);
    ENDER_PEARL = Items.TOTEM_OF_UNDYING;
    Color color7 = new Color(255, 200, 0);
    itemHighlightModule = this;
    text = "Тотем";
    this.addItem(ENDER_PEARL, text, color7);
    ENDER_PEARL = Items.CROSSBOW;
    Color color8 = new Color(150, 100, 50);
    itemHighlightModule = this;
    text = "Арбалет";
    this.addItem(ENDER_PEARL, text, color8);
    ENDER_PEARL = Items.NETHERITE_SWORD;
    Color color9 = new Color(50, 50, 50);
    itemHighlightModule = this;
    text = "Незеритовый меч";
    this.addItem(ENDER_PEARL, text, color9);
    ENDER_PEARL = Items.CHORUS_FRUIT;
    Color color10 = new Color(200, 100, 200);
    itemHighlightModule = this;
    text = "Хорус";
    this.addItem(ENDER_PEARL, text, color10);
    ENDER_PEARL = Items.SUGAR;
    Color color11 = new Color(255, 255, 255);
    itemHighlightModule = this;
    text = "Сахар";
    this.addItem(ENDER_PEARL, text, color11);
    ENDER_PEARL = Items.PHANTOM_MEMBRANE;
    Color color12 = new Color(200, 180, 150);
    itemHighlightModule = this;
    text = "Мембрана";
    this.addItem(ENDER_PEARL, text, color12);
    ENDER_PEARL = Items.ENDER_EYE;
    Color color13 = new Color(100, 0, 200);
    itemHighlightModule = this;
    text = "Око эндера";
    this.addItem(ENDER_PEARL, text, color13);
    ENDER_PEARL = Items.DRIED_KELP;
    Color color14 = new Color(100, 150, 50);
    itemHighlightModule = this;
    text = "Ламинария";
    this.addItem(ENDER_PEARL, text, color14);
    ENDER_PEARL = Items.EXPERIENCE_BOTTLE;
    Color color15 = new Color(0, 200, 100);
    itemHighlightModule = this;
    text = "Пузырек опыта";
    this.addItem(ENDER_PEARL, text, color15);
    ENDER_PEARL = Items.GOLDEN_APPLE;
    Color color16 = new Color(255, 200, 0);
    itemHighlightModule = this;
    text = "Золотое яблоко";
    this.addItem(ENDER_PEARL, text, color16);
    ENDER_PEARL = Items.ENCHANTED_GOLDEN_APPLE;
    Color color17 = new Color(255, 150, 0);
    itemHighlightModule = this;
    text = "Чар. яблоко";
    this.addItem(ENDER_PEARL, text, color17);
  }

  public static ItemHighlightModule getINSTANCEForINSTANCE() {
    ItemHighlightModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(ItemHighlightModule.class);
    return instance != null ? instance : INSTANCE;
  }

  public int isEnabled(ItemStack itemStack) {
    if (this.isEnabled() && itemStack != null && !itemStack.isEmpty()) {
      ItemHighlightModule itemHighlightModule = this;
      int holyWorldItemCategory = this.computeHolyWorldItemCategory(itemStack);
      if (holyWorldItemCategory != 0) {
        return holyWorldItemCategory;
      } else {
        ItemHighlightModule.HighlightSetting highlightSetting =
            this.highlightSettingsByItem.get(itemStack.getItem());
        if (highlightSetting != null && highlightSetting.enabled().getValue()) {
          int intValue = highlightSetting.color().getCount() & 16777215;
          float tertiaryAmount = highlightSetting.color().getTertiaryAmount();
          itemHighlightModule = this;
          return this.getFloat(intValue, tertiaryAmount);
        } else {
          return 0;
        }
      }
    } else {
      return 0;
    }
  }

  public void applyItemHighlightModule(DrawContext drawContext, int x1, int y1, int color2) {
    if (drawContext != null && color2 != 0) {
      drawContext.fill(x1, y1, x1 + 16, y1 + 16, color2);
    }
  }

  private void addItem(Item val$block, String name, Color color2) {
    BooleanSetting runnable =
        this.getRunnable(new BooleanSetting(name, "Подсветка «" + name + "».", true));
    ColorSetting runnable2 =
        this.getRunnable(
            new ColorSetting(
                    name + " цвет",
                    "Цвет фона для «" + name + "».",
                    new Color(color2.getRGB() | 0xFF000000, true))
                .computeColorSetting(() -> runnable.getValue()));
    this.highlightSettingsByItem.put(
        val$block, new ItemHighlightModule.HighlightSetting(runnable, runnable2));
  }

  private int computeHolyWorldItemCategory(ItemStack itemStack) {
    HolyWorldItemCategory item = HolyWorldItemCategory.getItem(itemStack);
    if (item == null) {
      return 0;
    }
    HolyWorldPotion item2 = HolyWorldPotion.getItem(itemStack, item.getItemGroup());
    if (item2 == null) {
      return 0;
    }
    ColorSetting colorSetting = this.colorSettingsByHolyWorldPotion.get(item2);
    float floatValue;
    int intValue;
    if (colorSetting != null) {
      intValue = colorSetting.getCount() & 16777215;
      floatValue = colorSetting.getTertiaryAmount();
    } else {
      intValue = item.getDefaultColor() & 16777215;
      floatValue = 1.0F;
    }
    return this.getFloat(intValue, floatValue);
  }

  private int getFloat(int intValue, float floatValue) {
    float floatValue2 = Math.max(0.0F, Math.min(1.0F, this.opacitySetting.getFloat() / 100.0F));
    int intValue2 = Math.round(255.0F * floatValue * floatValue2);
    return intValue2 <= 0 ? 0 : intValue2 << 24 | intValue;
  }

  public void getINSTANCE(float x, float y, int color2) {
    if (color2 != 0 && true && true) {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      float floatValue =
          instanceForINSTANCE == null
              ? 2.0F
              : instanceForINSTANCE.rectCornerRadiusSetting.getFloat();
      floatValue = Math.min(floatValue, 8.0F);
      this.computeCount(x, y, color2, floatValue, floatValue, floatValue, floatValue);
    }
  }

  public void computeCount(
      float x,
      float y,
      int color2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    if (color2 != 0 && true && true) {
      Render2D.applyRender2DWithAmountAmountAmount(
          x,
          y,
          16.0F,
          16.0F,
          Math.min(floatValue, 8.0F),
          Math.min(floatValue2, 8.0F),
          Math.min(floatValue3, 8.0F),
          Math.min(floatValue4, 8.0F),
          GlStateSnapshot.computeCount(color2, 1.0F));
    }
  }

  public record HighlightSetting(BooleanSetting enabled, ColorSetting color) {
    public BooleanSetting enabled() {
      return this.enabled;
    }

    public ColorSetting color() {
      return this.color;
    }
  }
}
