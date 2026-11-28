package water.client.internal;

import net.minecraft.text.CharacterVisitor;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.TextColor;
import water.client.module.FeatureModule;

public final class ChatHudAnimation {
  private static final long e = 1400L;

  private ChatHudAnimation() {}

  private static int computeCount(int intValue, int intValue2, float floatValue) {
    int intValue3 = ThemeColors.tertiaryComputeCount(255.0F) & 16777215;
    int intValue4 = ThemeColors.secondaryComputeCount(255.0F) & 16777215;
    float floatValue2 = intValue2 <= 1 ? 0.0F : (float) intValue / (intValue2 - 1);
    float floatValue3 = Math.abs(floatValue2 - floatValue);
    floatValue3 = Math.min(floatValue3, 1.0F - floatValue3);
    float floatValue4 = 6.0F / Math.max(1, intValue2);
    float floatValue5 = Math.max(0.0F, 1.0F - floatValue3 / Math.max(1.0E-4F, floatValue4));
    floatValue5 = floatValue5 * floatValue5 * (3.0F - 2.0F * floatValue5);
    return ColorUtils.getArgbAndClamp(intValue3, intValue4, floatValue5) & 16777215;
  }

  public static Style withColor() {
    return Style.EMPTY.withColor(TextColor.fromRgb(12648428));
  }

  public static Style withColorForRoleNameStyle() {
    return Style.EMPTY.withColor(TextColor.fromRgb(12648429));
  }

  public static Style withColorAndFromRgb() {
    return Style.EMPTY.withColor(TextColor.fromRgb(12648430));
  }

  public static OrderedText animate(OrderedText orderedText) {
    int[] intValues = new int[] {0};
    orderedText.accept(
        (intValue, style, intValue2) -> {
          if (getColor(style) == 0) {
            intValues[0]++;
          }
          return true;
        });
    int intValue3 = intValues[0];
    float floatValue = (float) (System.currentTimeMillis() % e) / 1400.0F;
    int rgb = ThemeColors.secondaryComputeCount(255.0F) & 16777215;
    int rgb2 = ThemeColors.tertiaryComputeCount(255.0F) & 16777215;
    OrderedText orderedText2 = orderedText;
    return characterVisitor -> {
      int[] intValues2 = new int[] {0};
      CharacterVisitor characterVisitor2 = characterVisitor;
      int[] intValues3 = intValues2;
      return orderedText2.accept(
          (index, style2, codePoint) -> {
            Style var16xx = style2;
            int intValue4 = getColor(style2);
            if (intValue4 == 0) {
              int intValue5 = intValues3[0];
              var16xx =
                  style2.withColor(
                      TextColor.fromRgb(computeCount(intValue5, intValue3, floatValue)));
              intValues3[0]++;
            } else if (intValue4 == 1) {
              var16xx = style2.withColor(TextColor.fromRgb(rgb));
            } else if (intValue4 == 2) {
              var16xx = style2.withColor(TextColor.fromRgb(rgb2));
            }
            return characterVisitor2.accept(index, var16xx, codePoint);
          });
    };
  }

  public static boolean hasSentinel(OrderedText orderedText) {
    boolean[] flags = new boolean[] {false};
    orderedText.accept(
        (intValue, style, intValue2) -> {
          if (getColor(style) >= 0) {
            flags[0] = true;
            return false;
          } else {
            return true;
          }
        });
    boolean flag = flags[0];
    FeatureModule.ensureInitialized();
    return flag;
  }

  private static int getColor(Style style) {
    TextColor textColor = style == null ? null : style.getColor();
    if (textColor == null) {
      return -1;
    } else {
      int intValue = textColor.getRgb() & 16777215;
      if (intValue == 12648430) {
        return 0;
      } else if (intValue == 12648429) {
        return 1;
      } else {
        return intValue == 12648428 ? 2 : -1;
      }
    }
  }
}
