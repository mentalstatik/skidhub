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

public final class FakeRoleText {
  private FakeRoleText() {}

  public static String isBlank(String text2) {
    StorageRenderer.ensureInitialized();
    if (text2 != null && canMethod()) {
      String text3 = getSession();
      if (text3 == null || text3.isBlank()) {
        return text2;
      }
      if (!text2.contains(text3)) {
        return text2;
      }
      String text4 = getMethod("getPrefixedNameString");
      return text4 != null && !text4.equals(text3) ? text2.replace(text3, text4) : text2;
    } else {
      return text2;
    }
  }

  public static OrderedText canMethod(OrderedText orderedText) {
    StorageRenderer.ensureInitialized();
    if (orderedText != null && canMethod()) {
      var list = collectOrdered(orderedText);
      List list2 = getSession(list);
      if (list2 == null) {
        return orderedText;
      }
      if (list2.isEmpty()) {
        return OrderedText.empty();
      }
      ArrayList texts = new ArrayList(list2.size());
      for (FakeRoleText.StyledSegment styledSegment :
          (java.lang.Iterable<FakeRoleText.StyledSegment>) (java.lang.Iterable<?>) list2) {
        texts.add(
            OrderedText.styledForwardsVisitedString(styledSegment.text(), styledSegment.style()));
      }
      return OrderedText.concat(texts);
    } else {
      return orderedText;
    }
  }

  public static StringVisitable canMethod(StringVisitable stringVisitable) {
    StorageRenderer.ensureInitialized();
    if (stringVisitable != null && canMethod()) {
      List list = collectVisitable(stringVisitable);
      List list2 = getSession(list);
      if (list2 == null) {
        return stringVisitable;
      }
      if (list2.isEmpty()) {
        return StringVisitable.EMPTY;
      }
      ArrayList visitables = new ArrayList(list2.size());
      for (FakeRoleText.StyledSegment styledSegment :
          (java.lang.Iterable<FakeRoleText.StyledSegment>) (java.lang.Iterable<?>) list2) {
        visitables.add(StringVisitable.styled(styledSegment.text(), styledSegment.style()));
      }
      return StringVisitable.concat(visitables);
    } else {
      return stringVisitable;
    }
  }

  private static String getSession() {
    StorageRenderer.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null && instance.getSession() != null
        ? instance.getSession().getUsername()
        : null;
  }

  private static List<FakeRoleText.StyledSegment> collectOrdered(OrderedText orderedText) {
    ArrayList arrayList = new ArrayList();
    orderedText.accept(
        (intValue, style2, intValue2) -> {
          arrayList.add(
              new FakeRoleText.StyledSegment(new String(Character.toChars(intValue2)), style2));
          return true;
        });
    return arrayList;
  }

  private static List collectVisitable(StringVisitable stringVisitable) {
    ArrayList arrayList = new ArrayList();
    stringVisitable.visit(
        (style2, text2) -> {
          StorageRenderer.ensureInitialized();
          int intValue = 0;
          while (intValue < text2.length()) {
            int intValue2 = text2.codePointAt(intValue);
            arrayList.add(
                new FakeRoleText.StyledSegment(new String(Character.toChars(intValue2)), style2));
            intValue += Character.charCount(intValue2);
          }
          return Optional.empty();
        },
        Style.EMPTY);
    return arrayList;
  }

  private static List getSession(List list) {
    StorageRenderer.ensureInitialized();
    String text2 = getSession();
    if (text2 != null && !text2.isBlank()) {
      String text3 = getMethod("getRolePrefixString");
      if (text3 == null) {
        return null;
      }
      StringBuilder builder = new StringBuilder();
      ArrayList<Integer> arrayList = new ArrayList<>(list.size());
      for (FakeRoleText.StyledSegment styledSegment :
          (java.lang.Iterable<FakeRoleText.StyledSegment>) (java.lang.Iterable<?>) list) {
        arrayList.add(builder.length());
        builder.append(styledSegment.text());
      }
      String text4 = builder.toString();
      if (!text4.contains(text2)) {
        return null;
      }
      Style style2 = getMethodForRoleNameStyle("getRoleNameStyle");
      ArrayList arrayList2 = new ArrayList();
      int index = 0;
      int intValue = 0;
      int intValue2;
      while ((intValue2 = text4.indexOf(text2, intValue)) >= 0) {
        while (index < list.size() && arrayList.get(index) < intValue2) {
          arrayList2.add((FakeRoleText.StyledSegment) list.get(index++));
        }
        int intValue3 = 0;
        while (intValue3 < text3.length()) {
          int intValue4 = text3.codePointAt(intValue3);
          String text5 = new String(Character.toChars(intValue4));
          arrayList2.add(new FakeRoleText.StyledSegment(text5, getMethod(intValue4)));
          intValue3 += Character.charCount(intValue4);
        }
        intValue3 = 0;
        while (intValue3 < text2.length()) {
          int intValue5 = text2.codePointAt(intValue3);
          arrayList2.add(
              new FakeRoleText.StyledSegment(new String(Character.toChars(intValue5)), style2));
          intValue3 += Character.charCount(intValue5);
        }
        intValue3 = intValue2 + text2.length();
        while (index < list.size() && arrayList.get(index) < intValue3) {
          index++;
        }
        intValue = intValue3;
      }
      while (index < list.size()) {
        arrayList2.add((FakeRoleText.StyledSegment) list.get(index++));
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
    FakeRoleText.StyledSegment styledSegment = (FakeRoleText.StyledSegment) list.getFirst();
    for (int index = 1; index < list.size(); index++) {
      FakeRoleText.StyledSegment styledSegment2 = (FakeRoleText.StyledSegment) list.get(index);
      if (Objects.equals(styledSegment.style(), styledSegment2.style())) {
        styledSegment =
            new FakeRoleText.StyledSegment(
                styledSegment.text() + styledSegment2.text(), styledSegment.style());
      } else {
        arrayList.add(styledSegment);
        styledSegment = styledSegment2;
      }
    }
    arrayList.add(styledSegment);
    return arrayList;
  }

  private static boolean canMethod() {
    try {
      Object value = OfflineReflection.invoke(forName().getMethod("isActive"), null, new Object[0]);
      return Boolean.TRUE.equals(value);
    } catch (ReflectiveOperationException | LinkageError failure) {
      return false;
    }
  }

  private static String getMethod(String text2) {
    StorageRenderer.ensureInitialized();
    try {
      return OfflineReflection.invoke(forName().getMethod(text2), null, new Object[0])
              instanceof String text3
          ? text3
          : null;
    } catch (ReflectiveOperationException | LinkageError failure) {
      return null;
    }
  }

  private static Style getMethodForRoleNameStyle(String text2) {
    StorageRenderer.ensureInitialized();
    try {
      return OfflineReflection.invoke(forName().getMethod(text2), null, new Object[0])
              instanceof Style style2
          ? style2
          : Style.EMPTY;
    } catch (ReflectiveOperationException | LinkageError failure) {
      return Style.EMPTY;
    }
  }

  private static Style getMethod(int intValue) {
    StorageRenderer.ensureInitialized();
    try {
      return OfflineReflection.invoke(
                  forName().getMethod("getRolePrefixStyleForChar", int.class),
                  null,
                  new Object[] {intValue})
              instanceof Style style2
          ? style2
          : Style.EMPTY;
    } catch (ReflectiveOperationException | LinkageError failure) {
      return Style.EMPTY;
    }
  }

  private static Class forName() throws ClassNotFoundException {
    return OfflineReflection.forName(
        "water.client.module.features.FakeRolesModule", false, FakeRoleText.class.getClassLoader());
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
