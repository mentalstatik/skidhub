package water.client.internal;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import water.client.module.FeatureModule;

public final class HexTextColors {
  private static final Pattern PATTERN = Pattern.compile("&#([A-Fa-f0-9]{6})");

  private HexTextColors() {}

  public static String getAppend(int intValue) {
    String text = String.format(Locale.ROOT, "%06X", intValue & 16777215);
    StringBuilder builder = new StringBuilder("§x");
    for (int index = 0; index < text.length(); index++) {
      builder.append('§').append(text.charAt(index));
    }
    String text2 = builder.toString();
    FeatureModule.ensureInitialized();
    return text2;
  }

  public static String replace(String text) {
    Matcher matcher = PATTERN.matcher(text);
    StringBuffer builder = new StringBuffer();
    while (matcher.find()) {
      int intValue = Integer.parseInt(matcher.group(1), 16);
      matcher.appendReplacement(builder, Matcher.quoteReplacement(getAppend(intValue)));
    }
    matcher.appendTail(builder);
    return builder.toString().replace('&', '§');
  }
}
