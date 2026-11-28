package water.client.internal;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.HoverEvent.ShowText;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class HelpCommand extends Command {
  public HelpCommand() {
    super("help", "Shows available commands");
  }

  @Override
  public void execute(String text, String[] textArray) {
    CommandManager instanceForCommandManager = CommandManager.getINSTANCEForCommandManager();
    if (textArray.length != 0) {
      String text2 = textArray[0];
      if (!this.matchesString(text2)) {
        Command command = instanceForCommandManager.getCommand(textArray[0]);
        if (command == null) {
          this.applyChatUtils("Command '" + textArray[0] + "' not found.", Formatting.RED);
          return;
        }
        String text3 = command.getString().toUpperCase();
        var longDesc = command.getLongDesc();
        ChatSeparator.computeCount(longDesc);
        this.getINSTANCE(ChatSeparator.formatted(text3));
        String prefix = instanceForCommandManager.getPrefix();
        for (int index = 0; index < longDesc.size(); index++) {
          String string = longDesc.get(index);
          if (!string.isEmpty()) {
            if (index == 0) {
              this.getINSTANCE(Text.literal("Desc: " + string).formatted(Formatting.GRAY));
            } else if (string.startsWith("> ")) {
              this.getINSTANCE(
                  Text.literal(prefix + string.substring(2)).formatted(Formatting.WHITE));
            } else {
              this.getINSTANCE(Text.literal(string).formatted(Formatting.WHITE));
            }
          }
        }
        this.getINSTANCE(ChatSeparator.formatted());
        return;
      }
    }
    int intValue;
    label39:
    {
      if (textArray.length > 0) {
        String text4 = textArray[0];
        if (this.matchesString(text4)) {
          intValue = Integer.parseInt(textArray[0]);
          break label39;
        }
      }
      intValue = 1;
    }
    int intValue2 = intValue;
    var list =
        instanceForCommandManager.getList().stream()
            .filter(
                command2 -> {
                  command2.matchesState();
                  return true;
                })
            .collect(Collectors.toList());
    var stream = list.stream();
    List list2 =
        (java.util.List)
            stream
                .<String>map(
                    command3 ->
                        instanceForCommandManager.getPrefix()
                            + command3.getString()
                            + " - "
                            + command3.getPrimaryStringForPrimaryString())
                .collect(Collectors.toList());
    ChatSeparator.computeCount(list2);
    PaginatedChatList paginatedChatList = new PaginatedChatList(list);
    paginatedChatList.updateCount(intValue2);
    Runnable runnable =
        () -> {
          String text5 = "COMMANDS";
          this.getINSTANCE(ChatSeparator.formatted(text5));
        };
    String text6 = text;
    Function function =
        value -> {
          String string2 =
              instanceForCommandManager.getPrefix()
                  + ((water.client.internal.Command) value).getString();
          MutableText value2 =
              Text.literal(string2)
                  .formatted(Formatting.WHITE)
                  .append(
                      Text.literal(
                              "\n"
                                  + ((water.client.internal.Command) value)
                                      .getPrimaryStringForPrimaryString())
                          .formatted(Formatting.GRAY));
          return Text.literal(string2)
              .formatted(Formatting.WHITE)
              .append(
                  Text.literal(
                          " - "
                              + ((water.client.internal.Command) value)
                                  .getPrimaryStringForPrimaryString())
                      .formatted(Formatting.GRAY))
              .styled(
                  style ->
                      style
                          .withHoverEvent(new ShowText(value2))
                          .withClickEvent(
                              new RunCommand(
                                  instanceForCommandManager.getPrefix()
                                      + text6
                                      + " "
                                      + ((water.client.internal.Command) value).getString())));
        };
    var unusedResult1 = instanceForCommandManager.getPrefix() + text;
    paginatedChatList.append(runnable, function);
    this.getINSTANCE(ChatSeparator.formatted());
  }

  private boolean matchesString(String text) {
    try {
      Integer.parseInt(text);
      return true;
    } catch (NumberFormatException failure) {
      return false;
    }
  }

  @Override
  public List<String> getLongDesc() {
    return Arrays.asList("Shows command help.", "Usage:", "> help", "> help <command>");
  }

  @Override
  public Stream<String> tabComplete(String text, String[] textArray) {
    return textArray.length == 1
        ? new CompletionBuilder()
            .filterPrefix(textArray[0])
            .getList(CommandManager.getINSTANCEForCommandManager())
            .getStream()
        : Stream.empty();
  }
}
