package water.client.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class LyricTextLayout {
  private static final String elementCodec = "\\s+";

  private static final long d = 4000L;

  private LyricTextLayout() {}

  public static List<LyricLine> getAppend(List<LyricLine> list) {
    if (list != null && !list.isEmpty()) {
      ArrayList arrayList = new ArrayList();
      for (int index = 0; index < list.size(); index++) {
        LyricLine lyricLine = list.get(index);
        long longValue =
            index + 1 < list.size()
                ? list.get(index + 1).timestampMs()
                : lyricLine.timestampMs() + d;
        long longValue2 = Math.max(1L, longValue - lyricLine.timestampMs());
        String text = lyricLine.text().trim();
        String[] textArray = text.split(elementCodec);
        if (textArray.length <= 4) {
          arrayList.add(lyricLine);
        } else {
          int intValue = textArray.length > 7 ? 3 : 2;
          ArrayList arrayList2 = new ArrayList();
          StringBuilder builder = new StringBuilder();
          int index2 = 0;
          for (String text2 : textArray) {
            if (builder.length() > 0) {
              builder.append(" ");
            }
            builder.append(text2);
            if (++index2 >= intValue) {
              arrayList2.add(builder.toString());
              builder.setLength(0);
              index2 = 0;
            }
          }
          if (builder.length() > 0) {
            if (!arrayList2.isEmpty() && index2 <= 1) {
              arrayList2.set(
                  arrayList2.size() - 1,
                  (String) arrayList2.get(arrayList2.size() - 1) + " " + builder.toString());
            } else {
              arrayList2.add(builder.toString());
            }
          }
          int size = arrayList2.size();
          long longValue3 = longValue2 / size;
          for (int index3 = 0; index3 < size; index3++) {
            long timestampMs = lyricLine.timestampMs() + index3 * longValue3;
            arrayList.add(new LyricLine(timestampMs, (String) arrayList2.get(index3)));
          }
        }
      }
      Collections.sort(arrayList);
      return arrayList;
    } else {
      return Collections.emptyList();
    }
  }
}
