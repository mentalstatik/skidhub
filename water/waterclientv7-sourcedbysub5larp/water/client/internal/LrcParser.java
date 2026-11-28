package water.client.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class LrcParser {
  private static final Pattern PATTERN =
      Pattern.compile("\\[(\\d{1,3}):(\\d{2})(?:[.:](\\d{1,3}))?\\]");
  private static final Pattern primaryPATTERN = Pattern.compile("\\[offset:([+-]?\\d+)\\]", 2);

  private LrcParser() {}

  public static List<LyricLine> isBlank(String text) {
    if (text != null && !text.isBlank()) {
      long longValue = 0L;
      Matcher matcher = primaryPATTERN.matcher(text);
      while (matcher.find()) {
        try {
          longValue = Long.parseLong(matcher.group(1));
        } catch (NumberFormatException failure) {
        }
      }
      ArrayList arrayList = new ArrayList();
      for (String text2 : text.split("\\R")) {
        Matcher matcher2 = PATTERN.matcher(text2);
        ArrayList arrayList2 = new ArrayList();
        int intValue;
        for (intValue = 0;
            matcher2.find()
                && (matcher2.start() == intValue
                    || text2.substring(intValue, matcher2.start()).isBlank());
            intValue = matcher2.end()) {
          String text3 = matcher2.group(3);
          long longValue2 = text3 == null ? 0L : Long.parseLong((text3 + "000").substring(0, 3));
          long longValue3 = Long.parseLong(matcher2.group(2));
          if (longValue3 < 60L) {
            arrayList2.add(
                Math.max(
                    0L,
                    Long.parseLong(matcher2.group(1)) * 60000L
                        + longValue3 * 1000L
                        + longValue2
                        + longValue));
          }
        }
        String text4 =
            text2.substring(intValue).strip().replaceAll("<\\d{1,3}:\\d{2}(?:[.:]\\d{1,3})?>", "");
        for (long timestampMs : (java.lang.Iterable<Long>) (java.lang.Iterable<?>) arrayList2) {
          arrayList.add(new LyricLine(timestampMs, text4));
        }
      }
      Collections.sort(arrayList);
      return List.copyOf(arrayList);
    } else {
      return List.of();
    }
  }
}
