package water.client.internal;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.HoverEvent.ShowText;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import water.client.legacy.module.IRCModule;

public final class IrcCommand extends Command {
  public IrcCommand() {
    super("irc", "IRC chat: send messages and pick your prefix");
  }

  @Override
  public void execute(String text, String[] textArray) {
    if (textArray.length == 0) {
      this.append();
    } else {
      String text2 = textArray[0].toLowerCase();
      if (text2.equals("prefix")) {
        this.append(textArray);
      } else if (text2.equals("block")) {
        this.getSession(textArray);
      } else if (text2.equals("unblock")) {
        this.isBlank(textArray);
      } else if (text2.equals("blocklist")) {
        this.handleBlocklist();
      } else {
        IRCModule instance = IRCModule.isInstance();
        if (instance == null || !instance.isEnabled()) {
          this.applyChatUtils("Enable the IRC module first.", Formatting.RED);
        } else if (text2.equals("online")) {
          String text3 = IrcManager.INSTANCE.isEnabled() ? "" : " (bridge offline)";
          int count = IrcManager.INSTANCE.getCount();
          this.applyChatUtils("Online: " + count + text3);
        } else if (text2.equals("pm")) {
          this.copyOfRange(textArray);
        } else {
          String text4 = String.join(" ", textArray).trim();
          if (text4.isEmpty()) {
            this.applyChatUtils("Nothing to send.", Formatting.RED);
          } else {
            IrcManager.INSTANCE.send(text4);
          }
        }
      }
    }
  }

  @Override
  public List<String> getLongDesc() {
    return Arrays.asList(
        "IRC chat over the local bridge.",
        "Usage:",
        "> irc <message>",
        "> irc pm <name> <message>",
        "> irc block <name>",
        "> irc unblock <name>",
        "> irc blocklist",
        "> irc prefix",
        "> irc prefix list",
        "> irc prefix <id>",
        "> irc online");
  }

  @Override
  public Stream<String> tabComplete(String text, String[] textArray) {
    if (textArray.length == 1) {
      return Stream.of("pm", "block", "unblock", "blocklist", "prefix", "online")
          .filter(text2 -> text2.startsWith(textArray[0].toLowerCase()));
    } else if (textArray.length == 2 && textArray[0].equalsIgnoreCase("prefix")) {
      var stream = Stream.concat(Stream.of("list"), Arrays.stream(IrcPrefixStyle.getStringArray()));
      return stream.filter(text3 -> text3.startsWith(textArray[1].toLowerCase()));
    } else {
      return textArray.length == 2 && textArray[0].equalsIgnoreCase("unblock")
          ? IrcManager.INSTANCE.hasAndForStrings().stream()
              .filter(text4 -> text4.startsWith(textArray[1].toLowerCase()))
          : Stream.empty();
    }
  }

  private void append(String[] textArray) {
    if (textArray.length == 1) {
      IrcPrefixStyle ircPrefixStyle = IrcManager.INSTANCE.has();
      MutableText message =
          IrcManager.applyPredefinedGradient()
              .append(Text.literal("Your prefix: ").formatted(Formatting.GRAY));
      message.append(
          ircPrefixStyle.isNone()
              ? Text.literal("none").formatted(Formatting.DARK_GRAY)
              : ircPrefixStyle.component());
      this.getINSTANCE(message);
      this.applyChatUtils("Use \"irc prefix list\" to see all, \"irc prefix <id>\" to set one.");
    } else if (textArray[1].equalsIgnoreCase("list")) {
      this.renderPrefixList();
    } else {
      IrcPrefixStyle blank = IrcPrefixStyle.isBlank(textArray[1]);
      if (blank.isNone() && !textArray[1].equalsIgnoreCase("none")) {
        this.applyChatUtils(
            "Unknown prefix '" + textArray[1] + "'. Use irc prefix list.", Formatting.RED);
      } else {
        IrcManager.INSTANCE.addProperty(blank);
        MutableText message2 =
            IrcManager.applyPredefinedGradient()
                .append(Text.literal("Успешно установлен префикс ").formatted(Formatting.WHITE));
        message2.append(
            blank.isNone()
                ? Text.literal("none").formatted(Formatting.DARK_GRAY)
                : blank.component());
        this.getINSTANCE(message2);
      }
    }
  }

  private void getSession(String[] textArray) {
    if (textArray.length < 2) {
      this.applyChatUtils("Usage: irc block <name>", Formatting.RED);
    } else {
      String text = textArray[1].trim();
      if (text.isEmpty()) {
        this.applyChatUtils("Specify who to block.", Formatting.RED);
      } else if (text.equalsIgnoreCase(IrcManager.INSTANCE.getSession())) {
        this.applyChatUtils("You can't block yourself.", Formatting.RED);
      } else {
        if (IrcManager.INSTANCE.isBlankForStrings(text)) {
          this.applyChatUtils("Blocked " + text + ". You won't see their messages.");
        } else {
          this.applyChatUtils(text + " is already blocked.", Formatting.YELLOW);
        }
      }
    }
  }

  private void handleBlocklist() {
    var list = IrcManager.INSTANCE.hasAndForStrings();
    if (list.isEmpty()) {
      this.applyChatUtils("Your blocklist is empty.");
    } else {
      ChatSeparator.computeCount(list);
      this.getINSTANCE(ChatSeparator.formatted("IRC BLOCKLIST"));
      String prefix = CommandManager.getINSTANCE().getPrefix();
      for (String string : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
        MutableText mutableText = Text.literal(string);
        MutableText message =
            mutableText.styled(
                style ->
                    style
                        .withColor(Formatting.WHITE)
                        .withHoverEvent(
                            new ShowText(
                                Text.literal("Нажми, чтобы разблокировать " + string)
                                    .formatted(Formatting.GRAY)))
                        .withClickEvent(new RunCommand(prefix + "irc unblock " + string)));
        this.getINSTANCE(message);
      }
      this.getINSTANCE(ChatSeparator.formatted());
      MutableText message2 =
          Text.literal("Нажми на ник, чтобы разблокировать")
              .styled(style2 -> style2.withColor(Formatting.GRAY).withItalic(true));
      this.getINSTANCE(message2);
    }
  }

  private void isBlank(String[] textArray) {
    if (textArray.length < 2) {
      this.applyChatUtils("Usage: irc unblock <name>", Formatting.RED);
    } else {
      String text = textArray[1].trim();
      if (text.isEmpty()) {
        this.applyChatUtils("Specify who to unblock.", Formatting.RED);
      } else {
        if (IrcManager.INSTANCE.isBlank(text)) {
          this.applyChatUtils("Unblocked " + text + ".");
        } else {
          this.applyChatUtils(text + " isn't blocked.", Formatting.YELLOW);
        }
      }
    }
  }

  private void renderPrefixList() {
    String prefix = CommandManager.getINSTANCE().getPrefix();
    var list =
        Arrays.stream(IrcPrefixStyle.values())
            .filter(ircPrefixStyle -> !ircPrefixStyle.isNone())
            .map(IrcPrefixStyle::display)
            .toList();
    ChatSeparator.computeCount(list);
    this.getINSTANCE(ChatSeparator.formatted("IRC PREFIXES"));
    for (IrcPrefixStyle ircPrefixStyle2 : IrcPrefixStyle.values()) {
      if (!ircPrefixStyle2.isNone()) {
        String text = ircPrefixStyle2.display().trim();
        MutableText mutableText = Text.empty();
        MutableText message =
            mutableText.styled(
                style ->
                    style
                        .withHoverEvent(
                            new ShowText(
                                Text.literal("Нажми, чтобы выбрать: " + text)
                                    .formatted(Formatting.GRAY)))
                        .withClickEvent(
                            new RunCommand(prefix + "irc prefix " + ircPrefixStyle2.id())));
        message.append(ircPrefixStyle2.component());
        this.getINSTANCE(message);
      }
    }
    this.getINSTANCE(ChatSeparator.formatted());
    MutableText message2 =
        Text.literal("Нажми на префикс, чтобы выбрать его")
            .styled(style2 -> style2.withColor(Formatting.GRAY).withItalic(true));
    this.getINSTANCE(message2);
  }

  private void copyOfRange(String[] textArray) {
    if (textArray.length < 3) {
      this.applyChatUtils("Usage: irc pm <name> <message>", Formatting.RED);
    } else {
      String text = textArray[1].trim();
      if (text.isEmpty()) {
        this.applyChatUtils("Specify who to message.", Formatting.RED);
      } else if (text.equalsIgnoreCase(IrcManager.INSTANCE.getSession())) {
        this.applyChatUtils("You can't private-message yourself.", Formatting.RED);
      } else {
        String text2 = String.join(" ", Arrays.copyOfRange(textArray, 2, textArray.length)).trim();
        if (text2.isEmpty()) {
          this.applyChatUtils("Nothing to send.", Formatting.RED);
        } else {
          IrcManager.INSTANCE.send(text2, text);
        }
      }
    }
  }
}
