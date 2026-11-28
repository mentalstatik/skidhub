package water.client.internal;

import java.util.List;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

@Environment(EnvType.CLIENT)
public final class FriendCommand implements AlternateCommand {
  private static final FriendCommand INSTANCE = new FriendCommand();
  private static final List<String> aliases = List.of(".friend", ".f");

  private FriendCommand() {}

  public static FriendCommand getINSTANCE() {
    return INSTANCE;
  }

  @Override
  public String name() {
    return "friend";
  }

  @Override
  public List<String> aliases() {
    return aliases;
  }

  @Override
  public String usage() {
    return ".friend <player|add|remove|list|clear>";
  }

  @Override
  public String description() {
    return "Manage the friends list";
  }

  @Override
  public void execute(AlternateCommandOutput alternateCommandOutput, String text)
      throws CommandException {
    CommandException.ensureInitialized();
    FriendManager friendManager = this.getFriendManager();
    if (text != null && !text.isBlank()) {
      String[] textArray = text.trim().split("\\s+", 2);
      String text2 = textArray[0].toLowerCase(Locale.ROOT);
      String text3 = textArray.length > 1 ? textArray[1].trim() : "";
      switch (text2) {
        case "add":
          AlternateCommandOutput alternateCommandOutput2 = alternateCommandOutput;
          this.getMinecraftClient(alternateCommandOutput2, friendManager, text3);
          break;
        case "remove":
        case "delete":
        case "del":
          AlternateCommandOutput alternateCommandOutput3 = alternateCommandOutput;
          this.removeFriend(alternateCommandOutput3, friendManager, text3);
          break;
        case "list":
          FriendCommand friendCommand = this;
          friendCommand.applyFriendCommand(text3);
          AlternateCommandOutput alternateCommandOutput4 = alternateCommandOutput;
          friendCommand = this;
          friendCommand.applyAlternateCommandOutput(alternateCommandOutput4);
          break;
        case "clear":
          FriendCommand friendCommand2 = this;
          friendCommand2.applyFriendCommand(text3);
          AlternateCommandOutput alternateCommandOutput5 = alternateCommandOutput;
          friendCommand2 = this;
          friendCommand2.applyAlternateCommandOutput(alternateCommandOutput5, friendManager);
          break;
        default:
          if (textArray.length > 1) {
            throw new CommandException("Usage: " + this.usage());
          }
          String text4 = textArray[0];
          AlternateCommandOutput alternateCommandOutput6 = alternateCommandOutput;
          this.getMinecraftClient(alternateCommandOutput6, friendManager, text4);
      }
    } else {
      alternateCommandOutput.appendAndLiteral("Usage: " + this.usage());
    }
  }

  private FriendManager getFriendManager() throws CommandException {
    CommandException.ensureInitialized();
    if (ClientBootstrap.INSTANCE != null && ClientBootstrap.INSTANCE.friendManager != null) {
      return ClientBootstrap.INSTANCE.friendManager;
    } else {
      throw new CommandException("Friends list is not ready yet");
    }
  }

  private void getMinecraftClient(
      AlternateCommandOutput alternateCommandOutput, FriendManager friendManager, String text)
      throws CommandException {
    FriendCommand friendCommand = this;
    String text2 = this.matches(text);
    CommandException.ensureInitialized();
    friendCommand = this;
    String text3 = this.resolveOnlineName(alternateCommandOutput, text2);
    if (alternateCommandOutput.getMinecraftClient().player != null
        && alternateCommandOutput
            .getMinecraftClient()
            .player
            .getName()
            .getString()
            .equalsIgnoreCase(text3)) {
      throw new CommandException("You cannot add yourself to the friends list");
    }
    if (friendManager.isFriend(text3)) {
      throw new CommandException("Player " + text3 + " is already in the friends list");
    }
    friendManager.isFriendForFRIEND_ENTRYS(text3);
    alternateCommandOutput.append("Player " + text3 + " added to the friends list");
  }

  private void removeFriend(
      AlternateCommandOutput alternateCommandOutput, FriendManager friendManager, String text)
      throws CommandException {
    CommandException.ensureInitialized();
    String text2 = this.matches(text);
    FriendEntry friendEntry =
        FriendManager.getFRIEND_ENTRYS().stream()
            .filter(friendEntry2 -> friendEntry2.getString().equalsIgnoreCase(text2))
            .findFirst()
            .orElse(null);
    if (friendEntry == null) {
      throw new CommandException("Player " + text2 + " is not in the friends list");
    }
    friendManager.remove(friendEntry.getString());
    alternateCommandOutput.append(
        "Player " + friendEntry.getString() + " removed from the friends list");
  }

  private void applyAlternateCommandOutput(AlternateCommandOutput alternateCommandOutput) {
    CommandException.ensureInitialized();
    var list = List.copyOf(FriendManager.getFRIEND_ENTRYS());
    if (list.isEmpty()) {
      alternateCommandOutput.appendAndLiteral("The friends list is empty");
    } else {
      MutableText mutableText = Text.literal("Friends (" + list.size() + "): ");
      for (int index = 0; index < list.size(); index++) {
        MutableText text =
            Text.literal(list.get(index).getString())
                .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(-5487034)));
        mutableText = mutableText.append(text);
        if (index < list.size() - 1) {
          mutableText = mutableText.append(Text.literal(" | "));
        }
      }
      alternateCommandOutput.append(mutableText);
    }
  }

  private void applyAlternateCommandOutput(
      AlternateCommandOutput alternateCommandOutput, FriendManager friendManager)
      throws CommandException {
    if (FriendManager.getFRIEND_ENTRYS().isEmpty()) {
      throw new CommandException("The friends list is already empty");
    }
    friendManager.clear();
    alternateCommandOutput.append("Friends list cleared");
  }

  private String matches(String text) throws CommandException {
    CommandException.ensureInitialized();
    String text2 = text == null ? "" : text.trim();
    if (text2.isEmpty()) {
      throw new CommandException("Specify a player name");
    } else if (text2.length() <= 16 && text2.matches("[A-Za-z0-9_]+")) {
      return text2;
    } else {
      throw new CommandException("Invalid player name: " + text2);
    }
  }

  private void applyFriendCommand(String text) throws CommandException {
    if (!text.isEmpty()) {
      throw new CommandException("Usage: " + this.usage());
    }
  }

  private String resolveOnlineName(AlternateCommandOutput alternateCommandOutput, String text) {
    CommandException.ensureInitialized();
    return alternateCommandOutput.getMinecraftClient().world == null
        ? text
        : alternateCommandOutput.getMinecraftClient().world.getPlayers().stream()
            .map(PlayerEntity::getName)
            .map(Text::getString)
            .filter(text2 -> text2.equalsIgnoreCase(text))
            .findFirst()
            .orElse(text);
  }
}
