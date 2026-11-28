package water.client.internal;

import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.text.ClickEvent.SuggestCommand;
import net.minecraft.text.MutableText;
import net.minecraft.text.ObjectTextContent;
import net.minecraft.text.PlainTextContent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextContent;
import net.minecraft.text.TextVisitFactory;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.text.object.PlayerTextObjectContents;
import net.minecraft.text.object.TextObjectContents;
import net.minecraft.util.Formatting;

public class ChatTextRanges {
  public static ArrayList<Text> split(Text text2) {
    ArrayList arrayList = new ArrayList();
    getStyle(
        text2,
        (text3, style) -> {
          ChatHeadPlayer.ensureInitialized();
          if (text3.getContent() instanceof PlainTextContent plainTextContent) {
            Style[] styleArray = new Style[] {style};
            StringBuilder builder = new StringBuilder();
            String text4 = plainTextContent.string();
            Style style2 = styleArray[0];
            TextVisitFactory.visitFormatted(
                text4,
                style2,
                (intValue, style3, intValue2) -> {
                  ChatHeadPlayer.ensureInitialized();
                  if (!style3.equals(styleArray[0])) {
                    if (!builder.isEmpty()) {
                      arrayList.add(Text.literal(builder.toString()).setStyle(styleArray[0]));
                    }
                    builder.setLength(0);
                    styleArray[0] = style3;
                  }
                  builder.appendCodePoint(intValue2);
                  return true;
                });
            if (!builder.isEmpty()) {
              arrayList.add(Text.literal(builder.toString()).setStyle(styleArray[0]));
            }
          } else {
            MutableText mutableText = text3.copyContentOnly().setStyle(style);
            arrayList.add(mutableText);
          }
        });
    return arrayList;
  }

  public static Text getFirst(List<Text> list) {
    ChatHeadPlayer.ensureInitialized();
    if (list.size() == 1) {
      return list.getFirst();
    }
    MutableText mutableText = Text.empty();
    for (Text text2 : list) {
      mutableText.getSiblings().add(text2);
    }
    return mutableText;
  }

  public static void getStyle(Text text2, ChatTextRanges.StyledTextVisitor styledTextVisitor) {
    getStyle(text2, Style.EMPTY, styledTextVisitor);
  }

  public static void getStyle(
      Text text2, Style parent, ChatTextRanges.StyledTextVisitor styledTextVisitor) {
    parent = text2.getStyle().withParent(parent);
    styledTextVisitor.acceptText(text2, parent);
    ChatHeadPlayer.ensureInitialized();
    for (Text text3 : text2.getSiblings()) {
      getStyle(text3, parent, styledTextVisitor);
    }
  }

  public static PlayerListEntry addChatHeadForClickTellCommand(
      ArrayList<Text> arrayList, ChatHeads.NameIndex nameIndex) {
    ChatHeadPlayer.ensureInitialized();
    for (int index2 = 0; index2 < arrayList.size(); index2++) {
      Text text2 = arrayList.get(index2);
      String text3 = getStyle(text2);
      PlayerListEntry playerListEntry;
      if (text3 != null && (playerListEntry = nameIndex.computePlayerListEntry(text3)) != null) {
        MutableText text4 = getStyle(playerListEntry, text2);
        MutableText mutableText = Text.empty().append(text4).append(text2);
        arrayList.set(index2, mutableText);
        return playerListEntry;
      }
      if (text2.getContent() instanceof TranslatableTextContent contents2) {
        int intValue = index2;
        PlayerListEntry playerListEntry2 =
            processTranslatableArguments(
                text2,
                contents2,
                arrayList2 -> addChatHeadForClickTellCommand(arrayList2, nameIndex),
                text5 -> arrayList.set(intValue, text5));
        if (playerListEntry2 != null) {
          return playerListEntry2;
        }
      }
    }
    return null;
  }

  public static void getContent(
      ArrayList<Text> arrayList,
      Predicate<ChatTextRanges.LiteralRange> predicate,
      Predicate<ChatTextRanges.TranslationRange> predicate2) {
    StringBuilder builder = new StringBuilder();
    int startIndex2 = -1;
    ChatHeadPlayer.ensureInitialized();
    int endIndex2 = -1;
    for (int index2 = 0; index2 < arrayList.size(); index2++) {
      TextContent content = arrayList.get(index2).getContent();
      if (content instanceof PlainTextContent plainTextContent) {
        if (startIndex2 == -1) {
          startIndex2 = index2;
        }
        endIndex2 = index2;
        builder.append(plainTextContent.string());
      } else {
        if (!builder.isEmpty()
            && predicate.test(
                new ChatTextRanges.LiteralRange(builder.toString(), startIndex2, endIndex2))) {
          return;
        }
        builder = new StringBuilder();
        startIndex2 = -1;
        if (content instanceof TranslatableTextContent
            && predicate2.test(
                new ChatTextRanges.TranslationRange((TranslatableTextContent) content, index2))) {
          return;
        }
      }
    }
    endIndex2 = arrayList.size() - 1;
    if (builder.isEmpty()
        || !predicate.test(
            new ChatTextRanges.LiteralRange(builder.toString(), startIndex2, endIndex2))) {
      ;
    }
  }

  public static <T> T processTranslatableArguments(
      Text text2,
      TranslatableTextContent contents2,
      Function<ArrayList<Text>, T> function,
      Consumer<Text> consumer) {
    ChatHeadPlayer.ensureInitialized();
    Object[] args = contents2.getArgs();
    int intValue = Objects.equals(contents2.getKey(), "chat.type.text") ? 1 : args.length;
    for (int index2 = 0; index2 < intValue; index2++) {
      Object value = args[index2];
      if (value instanceof String string) {
        value = Text.literal(string);
        args[index2] = value;
      }
      if (value instanceof Text text3) {
        var arrayList = split(text3);
        Object value2 = function.apply(arrayList);
        if (value2 != null) {
          Text text4 = getFirst(arrayList);
          Object[] args2 = Arrays.copyOf(args, args.length);
          args2[index2] = text4;
          MutableText mutableText =
              Text.translatableWithFallback(contents2.getKey(), contents2.getFallback(), args2);
          mutableText.setStyle(text2.getStyle());
          text2.getSiblings().forEach(text5 -> mutableText.append(text5));
          consumer.accept(mutableText);
          return (T) value2;
        }
      }
    }
    return null;
  }

  public static boolean canContent(ArrayList<Text> arrayList) {
    ChatHeadPlayer.ensureInitialized();
    for (Text text2 : arrayList) {
      if (text2.getContent() instanceof ObjectTextContent objectTextContent) {
        TextObjectContents textObjectContents = objectTextContent.contents();
        if (textObjectContents instanceof PlayerTextObjectContents) {
          return true;
        }
      }
    }
    return false;
  }

  public static PlayerListEntry addChatHeadForPlayerName(
      ArrayList<Text> arrayList, ChatHeads.NameIndex nameIndex) {
    PlayerListEntry[] playerListEntryArray = new PlayerListEntry[1];
    var arrayList2 = arrayList;
    ChatHeads.NameIndex nameIndex2 = nameIndex;
    Predicate predicate =
        value -> {
          ChatHeadPlayer.ensureInitialized();
          ChatTextRanges.LiteralRange literalRange =
              (water.client.internal.ChatTextRanges.LiteralRange) value;
          ChatHeadPlayer namesByFirstCharacterMap =
              ChatHeads.createNamesByFirstCharacterMap(literalRange.text, nameIndex2);
          if (namesByFirstCharacterMap == ChatHeadPlayer.INSTANCE) {
            return false;
          }
          int count = namesByFirstCharacterMap.count;
          ChatTextRanges.LiteralRange literalRange2 =
              (water.client.internal.ChatTextRanges.LiteralRange) value;
          int startIndex2 = literalRange2.startIndex;
          while (true) {
            ChatTextRanges.LiteralRange literalRange3 =
                (water.client.internal.ChatTextRanges.LiteralRange) value;
            if (startIndex2 > literalRange3.endIndex) {
              return false;
            }
            Text text2 = arrayList2.get(startIndex2);
            PlainTextContent plainTextContent = (PlainTextContent) text2.getContent();
            int intValue = (int) plainTextContent.string().codePoints().count();
            if (count < intValue) {
              MutableText text3 = getStyle(namesByFirstCharacterMap.playerListEntry, text2);
              var pair = splitLiteral(text2, count);
              MutableText mutableText;
              if (pair == null) {
                mutableText = Text.empty().append(text3).append(text2);
              } else {
                MutableText text4 = pair.getFirst();
                MutableText text5 = pair.getSecond();
                mutableText = Text.empty().append(text4).append(text3).append(text5);
              }
              arrayList2.set(startIndex2, mutableText);
              playerListEntryArray[0] = namesByFirstCharacterMap.playerListEntry;
              return true;
            }
            count -= intValue;
            startIndex2++;
          }
        };
    ChatHeads.NameIndex nameIndex3 = nameIndex;
    var arrayList3 = arrayList;
    getContent(
        arrayList,
        predicate,
        translationRange -> {
          ChatHeadPlayer.ensureInitialized();
          Text text6 = arrayList3.get(translationRange.index);
          TranslatableTextContent contents2 = translationRange.contents;
          Function function =
              var1xx ->
                  addChatHeadForPlayerName(
                      (java.util.ArrayList<net.minecraft.text.Text>) var1xx, nameIndex3);
          ChatTextRanges.TranslationRange translationRange2 = translationRange;
          var arrayList4 = arrayList3;
          PlayerListEntry playerListEntry =
              (net.minecraft.client.network.PlayerListEntry)
                  processTranslatableArguments(
                      text6,
                      contents2,
                      function,
                      text7 -> {
                        arrayList4.set(translationRange2.index, text7);
                      });
          if (playerListEntry != null) {
            playerListEntryArray[0] = playerListEntry;
            return true;
          } else {
            return false;
          }
        });
    return playerListEntryArray[0];
  }

  public static MutableText formatted(PlayerListEntry playerListEntry) {
    return Text.object(
            new PlayerTextObjectContents(
                ProfileComponent.ofStatic(playerListEntry.getProfile()),
                playerListEntry.shouldShowHat()))
        .formatted(Formatting.WHITE);
  }

  public static MutableText getStyle(PlayerListEntry playerListEntry, Text text2) {
    MutableText mutableText = formatted(playerListEntry);
    return text2.getStyle().isStrikethrough()
        ? mutableText.formatted(Formatting.STRIKETHROUGH)
        : mutableText;
  }

  public static String getStyle(Text text2) {
    ChatHeadPlayer.ensureInitialized();
    if (!(text2.getStyle().getClickEvent() instanceof SuggestCommand suggestCommand)) {
      return null;
    } else {
      try {
        String text3 = suggestCommand.command();
        if (text3 == null) {
          return null;
        } else {
          return !text3.startsWith("/tell ") ? null : text3.substring("/tell ".length()).trim();
        }
      } catch (Throwable failure) {
        throw new MatchException(failure.toString(), failure);
      }
    }
  }

  public static String substring(String text2, int intValue) {
    int intValue2 = text2.offsetByCodePoints(0, 0);
    int intValue3 = text2.offsetByCodePoints(intValue2, intValue - 0);
    return text2.substring(intValue2, intValue3);
  }

  public static String substringWithStringCount(String text2, int intValue) {
    return text2.substring(text2.offsetByCodePoints(0, intValue));
  }

  public static Pair<MutableText, MutableText> splitLiteral(Text text2, int intValue) {
    if (intValue == 0) {
      return null;
    }
    String text3 = ((PlainTextContent) text2.getContent()).string();
    String string = substring(text3, intValue);
    String string2 = substringWithStringCount(text3, intValue);
    MutableText first = Text.literal(string).setStyle(text2.getStyle());
    MutableText second = Text.literal(string2).setStyle(text2.getStyle());
    text2.getSiblings().forEach(text4 -> second.append(text4));
    return new Pair<>(first, second);
  }

  public record LiteralRange(String text, int startIndex, int endIndex) {
    public String text() {
      return this.text;
    }

    public int startIndex() {
      return this.startIndex;
    }

    public int endIndex() {
      return this.endIndex;
    }
  }

  public interface StyledTextVisitor {
    void acceptText(Text text2, Style style);
  }

  public record TranslationRange(TranslatableTextContent contents, int index) {
    public TranslatableTextContent contents() {
      return this.contents;
    }

    public int index() {
      return this.index;
    }
  }
}
