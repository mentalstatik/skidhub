package water.client.internal;

import dev.wateroffline.OfflineReflection;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Style;

public final class ProtectedNameText {
  private ProtectedNameText() {}

  public static String isBlank(String text2) {
    StorageRenderer.ensureInitialized();
    if (text2 != null && isBlank()) {
      String text3 = getSession();
      String text4 = computeGetClass();
      if (text3 != null && text4 != null && !text3.isBlank() && !text3.equals(text4)) {
        return text2.contains(text3) ? text2.replace(text3, text4) : text2;
      } else {
        return text2;
      }
    } else {
      return text2;
    }
  }

  public static StringVisitable isBlank(StringVisitable stringVisitable) {
    StorageRenderer.ensureInitialized();
    if (stringVisitable != null && isBlank()) {
      List list = collect(stringVisitable);
      List list2 = getSession(list);
      if (list2 == null) {
        return stringVisitable;
      }
      if (list2.isEmpty()) {
        return StringVisitable.EMPTY;
      }
      ArrayList visitables = new ArrayList(list2.size());
      for (ProtectedNameText.StyledSegment styledSegment :
          (java.lang.Iterable<ProtectedNameText.StyledSegment>) (java.lang.Iterable<?>) list2) {
        visitables.add(StringVisitable.styled(styledSegment.text(), styledSegment.style()));
      }
      return StringVisitable.concat(visitables);
    } else {
      return stringVisitable;
    }
  }

  public static OrderedText isBlank(OrderedText orderedText) {
    StorageRenderer.ensureInitialized();
    if (orderedText != null && isBlank()) {
      var list = collect(orderedText);
      List list2 = getSession(list);
      if (list2 == null) {
        return orderedText;
      }
      if (list2.isEmpty()) {
        return OrderedText.empty();
      }
      ArrayList texts = new ArrayList(list2.size());
      for (ProtectedNameText.StyledSegment styledSegment :
          (java.lang.Iterable<ProtectedNameText.StyledSegment>) (java.lang.Iterable<?>) list2) {
        texts.add(
            OrderedText.styledForwardsVisitedString(styledSegment.text(), styledSegment.style()));
      }
      return OrderedText.concat(texts);
    } else {
      return orderedText;
    }
  }

  private static boolean isBlank() {
    StorageRenderer.ensureInitialized();
    Object value = getClassLoader();
    if (value != null && getSession() != null && !getSession().isBlank()) {
      try {
        Object value2 =
            OfflineReflection.invoke(value.getClass().getMethod("isEnabled"), value, new Object[0]);
        return Boolean.TRUE.equals(value2);
      } catch (ReflectiveOperationException failure) {
        return false;
      }
    } else {
      return false;
    }
  }

  private static String getSession() {
    StorageRenderer.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null && instance.getSession() != null
        ? instance.getSession().getUsername()
        : null;
  }

  private static String computeGetClass() {
    StorageRenderer.ensureInitialized();
    Object value = getClassLoader();
    if (value == null) {
      return null;
    }
    try {
      return OfflineReflection.invoke(
                  value.getClass().getMethod("getFakeName"), value, new Object[0])
              instanceof String text2
          ? text2
          : null;
    } catch (ReflectiveOperationException failure) {
      return null;
    }
  }

  private static Object getClassLoader() {
    try {
      Class type =
          OfflineReflection.forName(
              "water.client.module.features.NameProtectModule",
              false,
              ProtectedNameText.class.getClassLoader());
      return OfflineReflection.get(type.getField("instance"), null);
    } catch (ReflectiveOperationException | LinkageError failure) {
      return null;
    }
  }

  private static List collect(StringVisitable stringVisitable) {
    ArrayList arrayList = new ArrayList();
    stringVisitable.visit(
        (style2, text2) -> {
          List list = arrayList;
          applyProtectedNameText(list, text2, style2);
          return Optional.empty();
        },
        Style.EMPTY);
    return arrayList;
  }

  private static List<ProtectedNameText.StyledSegment> collect(OrderedText orderedText) {
    ArrayList arrayList = new ArrayList();
    orderedText.accept(
        (intValue, style2, intValue2) -> {
          arrayList.add(
              new ProtectedNameText.StyledSegment(
                  new String(Character.toChars(intValue2)), style2));
          return true;
        });
    return arrayList;
  }

  private static void applyProtectedNameText(List list, String text2, Style style2) {
    StorageRenderer.ensureInitialized();
    if (text2 != null && !text2.isEmpty()) {
      int intValue = 0;
      while (intValue < text2.length()) {
        int intValue2 = text2.codePointAt(intValue);
        list.add(
            new ProtectedNameText.StyledSegment(new String(Character.toChars(intValue2)), style2));
        intValue += Character.charCount(intValue2);
      }
    }
  }

  private static List getSession(List list) {
    String text2 = getSession();
    StorageRenderer.ensureInitialized();
    String text3 = computeGetClass();
    if (text2 != null && text3 != null && !text2.isBlank() && !text2.equals(text3)) {
      StringBuilder builder = new StringBuilder();
      ArrayList<Integer> arrayList = new ArrayList<>(list.size());
      for (ProtectedNameText.StyledSegment styledSegment :
          (java.lang.Iterable<ProtectedNameText.StyledSegment>) (java.lang.Iterable<?>) list) {
        arrayList.add(builder.length());
        builder.append(styledSegment.text());
      }
      String text4 = builder.toString();
      if (!text4.contains(text2)) {
        return null;
      }
      ArrayList arrayList2 = new ArrayList();
      int index = 0;
      int intValue = 0;
      int intValue2;
      while ((intValue2 = text4.indexOf(text2, intValue)) >= 0) {
        while (index < list.size() && arrayList.get(index) < intValue2) {
          arrayList2.add((ProtectedNameText.StyledSegment) list.get(index++));
        }
        Style style2 =
            index < list.size()
                ? ((ProtectedNameText.StyledSegment) list.get(index)).style()
                : Style.EMPTY;
        arrayList2.add(new ProtectedNameText.StyledSegment(text3, style2));
        int intValue3 = intValue2 + text2.length();
        while (index < list.size() && arrayList.get(index) < intValue3) {
          index++;
        }
        intValue = intValue3;
      }
      while (index < list.size()) {
        arrayList2.add((ProtectedNameText.StyledSegment) list.get(index++));
      }
      List list2 = arrayList2;
      return getFirst(list2);
    } else {
      return null;
    }
  }

  private static List getFirst(List list) {
    StorageRenderer.ensureInitialized();
    if (list.isEmpty()) {
      return list;
    }
    ArrayList arrayList = new ArrayList(list.size());
    ProtectedNameText.StyledSegment styledSegment =
        (ProtectedNameText.StyledSegment) list.getFirst();
    for (int index = 1; index < list.size(); index++) {
      ProtectedNameText.StyledSegment styledSegment2 =
          (ProtectedNameText.StyledSegment) list.get(index);
      if (Objects.equals(styledSegment.style(), styledSegment2.style())) {
        styledSegment =
            new ProtectedNameText.StyledSegment(
                styledSegment.text() + styledSegment2.text(), styledSegment.style());
      } else {
        arrayList.add(styledSegment);
        styledSegment = styledSegment2;
      }
    }
    arrayList.add(styledSegment);
    return arrayList;
  }

  private record StyledSegment(String text, Style style) {
    private StyledSegment(String text, Style style) {
      StorageRenderer.ensureInitialized();
      style = style == null ? Style.EMPTY : style;
      this.text = text;
      this.style = style;
    }

    public String text() {
      return this.text;
    }

    public Style style() {
      return this.style;
    }
  }
}
