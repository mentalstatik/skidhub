package water.client.internal;

import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import water.client.module.FeatureModule;

public class PaletteColors {
  public static Text applyPredefinedGradient(String string, String text, boolean bold) {
    Text text2;
    switch (text == null ? "" : text.toLowerCase()) {
      case "red_blue":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.HALF_SPLIT,
                ColorUtils.secondaryRGB,
                ColorUtils.getStartsWith("#0000FF"),
                bold);
        break;
      case "green_purple":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.HALF_SPLIT,
                ColorUtils.rGB,
                ColorUtils.getStartsWith("#800080"),
                bold);
        break;
      case "yellow_cyan":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.rGBCount,
                ColorUtils.getStartsWith("#00FFFF"),
                bold);
        break;
      case "orange_magenta":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.primaryRGB,
                ColorUtils.getStartsWith("#FF00FF"),
                bold);
        break;
      case "astolfo":
        text2 = computeText(string, PaletteColors.GradientStyle.ASTOLFO, 0, 0, bold);
        break;
      case "blue_green_fade":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.TWO_COLOR_FADE,
                ColorUtils.getStartsWith("#0000FF"),
                ColorUtils.rGB,
                bold);
        break;
      case "purple_red_fade":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.TWO_COLOR_FADE,
                ColorUtils.getStartsWith("#800080"),
                ColorUtils.secondaryRGB,
                bold);
        break;
      case "cyan_orange_fade":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.TWO_COLOR_FADE,
                ColorUtils.getStartsWith("#00FFFF"),
                ColorUtils.primaryRGB,
                bold);
        break;
      case "white_black":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.getRGB(),
                ColorUtils.secondaryGetRGB(),
                bold);
        break;
      case "custom_purple":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.getRGBForColorUtils(),
                ColorUtils.primaryGetRGB(),
                bold);
        break;
      case "black_light_purple":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.secondaryGetRGB(),
                ColorUtils.getStartsWith("#DA70D6"),
                bold);
        break;
      case "dark_red_bright_red":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.getStartsWith("#8B0000"),
                ColorUtils.secondaryRGB,
                bold);
        break;
      case "dark_red":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.HALF_SPLIT,
                ColorUtils.getStartsWith("#8B0000"),
                ColorUtils.getStartsWith("#8B0000"),
                bold);
        break;
      case "red_white":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.HALF_SPLIT,
                ColorUtils.secondaryRGB,
                ColorUtils.getRGB(),
                bold);
        break;
      case "purple_bright_pink":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.getStartsWith("#800080"),
                ColorUtils.getStartsWith("#FF69B4"),
                bold);
        break;
      case "pink_dark_pink":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.getStartsWith("#FFC1CC"),
                ColorUtils.getStartsWith("#C71585"),
                bold);
        break;
      case "bright_red":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.HALF_SPLIT,
                ColorUtils.secondaryRGB,
                ColorUtils.secondaryRGB,
                bold);
        break;
      case "dark_green_bright_green":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.getStartsWith("#006400"),
                ColorUtils.rGB,
                bold);
        break;
      case "red_orange":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.secondaryRGB,
                ColorUtils.primaryRGB,
                bold);
        break;
      case "orange_white":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.primaryRGB,
                ColorUtils.getRGB(),
                bold);
        break;
      case "gold_white":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.getStartsWith("#FFD700"),
                ColorUtils.getRGB(),
                bold);
        break;
      case "turquoise_blue":
        text2 =
            computeText(
                string,
                PaletteColors.GradientStyle.FULL_GRADIENT,
                ColorUtils.getStartsWith("#40E0D0"),
                ColorUtils.getStartsWith("#0000FF"),
                bold);
        break;
      default:
        text2 =
            Text.literal(string == null ? "" : string)
                .styled(style -> style.withColor(ColorUtils.getRGB()).withBold(bold));
    }
    return text2;
  }

  public static Text computeText(
      String text, PaletteColors.GradientStyle gradientStyle, int rGB, int rGB2, boolean flag) {
    String text2 = text == null ? "" : text;
    Text text3;
    switch (gradientStyle) {
      case HALF_SPLIT:
        boolean flag2 = flag;
        int intValue = rGB2;
        int intValue2 = rGB;
        text3 = halfSplitGradient(text2, intValue2, intValue, flag2);
        break;
      case FULL_GRADIENT:
        boolean flag3 = flag;
        int intValue3 = rGB2;
        int intValue4 = rGB;
        text3 = fullGradient(text2, intValue4, intValue3, flag3);
        break;
      case ASTOLFO:
        boolean flag4 = flag;
        text3 = astolfoGradient(text2, flag4);
        break;
      case TWO_COLOR_FADE:
        boolean flag5 = flag;
        int intValue5 = rGB2;
        int intValue6 = rGB;
        text3 = twoColorFade(text2, intValue6, intValue5, flag5);
        break;
      default:
        throw new MatchException(null, null);
    }
    FeatureModule.ensureInitialized();
    return text3;
  }

  private static Text halfSplitGradient(String text, int intValue, int intValue2, boolean bold) {
    MutableText mutableText = Text.empty();
    int intValue3 = text.length() / 2;
    for (int index = 0; index < text.length(); index++) {
      int rgbColor = index < intValue3 ? intValue : intValue2;
      mutableText.append(
          Text.literal(String.valueOf(text.charAt(index)))
              .styled(style -> style.withColor(rgbColor).withBold(bold)));
    }
    return mutableText;
  }

  private static Text fullGradient(String text, int intValue, int intValue2, boolean bold) {
    MutableText mutableText = Text.empty();
    int intValue3 = Math.max(1, text.length() - 1);
    for (int index = 0; index < text.length(); index++) {
      float floatValue = (float) index / intValue3;
      int argbWithCountCountAmount =
          ColorUtils.getArgbWithCountCountAmount(intValue, intValue2, floatValue);
      mutableText.append(
          Text.literal(String.valueOf(text.charAt(index)))
              .styled(style -> style.withColor(argbWithCountCountAmount).withBold(bold)));
    }
    return mutableText;
  }

  private static Text astolfoGradient(String text, boolean bold) {
    MutableText mutableText = Text.empty();
    for (int index = 0; index < text.length(); index++) {
      int rgbColor = ColorUtils.clamp(index);
      mutableText.append(
          Text.literal(String.valueOf(text.charAt(index)))
              .styled(style -> style.withColor(rgbColor).withBold(bold)));
    }
    return mutableText;
  }

  private static Text twoColorFade(String text, int intValue, int intValue2, boolean bold) {
    MutableText mutableText = Text.empty();
    int intValue3 = Math.max(1, text.length() - 1);
    for (int index = 0; index < text.length(); index++) {
      float floatValue = (float) index / intValue3;
      int argbAndClamp = ColorUtils.getArgbAndClamp(intValue, intValue2, floatValue);
      mutableText.append(
          Text.literal(String.valueOf(text.charAt(index)))
              .styled(style -> style.withColor(argbAndClamp).withBold(bold)));
    }
    return mutableText;
  }

  public enum GradientStyle {
    HALF_SPLIT,
    FULL_GRADIENT,
    ASTOLFO,
    TWO_COLOR_FADE;
  }
}
