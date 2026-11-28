package water.client.internal;

import com.mojang.brigadier.suggestion.Suggestion;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;

@Environment(EnvType.CLIENT)
final class PlayerNameCompleter {
  private final Map<Integer, PlayerNameCompleter.PendingCompletion> pendingCompletionsByInteger =
      new ConcurrentHashMap<>();
  private int completionId;
  private PlayerNameCompleter.RequestStyle requestStyle;

  PlayerNameCompleter() {
    this.completionId = 10000;
    this.requestStyle = PlayerNameCompleter.RequestStyle.BOTH;
  }

  PlayerNameCompleter.RequestStyle getRequestStyle() {
    return this.requestStyle;
  }

  void setRequestStyle(PlayerNameCompleter.RequestStyle requestStyle2) {
    this.requestStyle = requestStyle2;
  }

  int getSendPacket(String partialCommand) {
    return this.getSendPacket(partialCommand, this.requestStyle);
  }

  int getSendPacket(String partialCommand, PlayerNameCompleter.RequestStyle requestStyle2) {
    TpaHereBotModule.ensureInitialized();
    ClientPlayNetworkHandler networkHandler = MinecraftClient.getInstance().getNetworkHandler();
    if (networkHandler == null) {
      return -1;
    }
    int completionId2 = this.completionId;
    this.completionId = (this.completionId + 1);
    if (this.completionId > 29999) {
      this.completionId = 10000;
    }
    this.pendingCompletionsByInteger.put(
        completionId2, new PlayerNameCompleter.PendingCompletion(System.currentTimeMillis()));
    try {
      if (requestStyle2 != PlayerNameCompleter.RequestStyle.BARE) {
        networkHandler.sendPacket(
            new RequestCommandCompletionsC2SPacket(completionId2, "/" + partialCommand));
      }
      if (requestStyle2 != PlayerNameCompleter.RequestStyle.SLASH) {
        networkHandler.sendPacket(
            new RequestCommandCompletionsC2SPacket(completionId2, partialCommand));
      }
      return completionId2;
    } catch (RuntimeException failure) {
      this.pendingCompletionsByInteger.remove(completionId2);
      return -1;
    }
  }

  List<String> computeList(int intValue) {
    TpaHereBotModule.ensureInitialized();
    PlayerNameCompleter.PendingCompletion pendingCompletion =
        this.pendingCompletionsByInteger.get(intValue);
    return pendingCompletion != null && !pendingCompletion.enabled
        ? pendingCompletion.strings
        : null;
  }

  void updateEnabled(int intValue) {
    TpaHereBotModule.ensureInitialized();
    PlayerNameCompleter.PendingCompletion pendingCompletion =
        this.pendingCompletionsByInteger.get(intValue);
    if (pendingCompletion != null) {
      pendingCompletion.enabled = true;
    }
  }

  void prune(long longValue) {
    var collection = this.pendingCompletionsByInteger.values();
    long longValue2 = longValue;
    collection.removeIf(
        pendingCompletion -> {
          TpaHereBotModule.ensureInitialized();
          return longValue2 - pendingCompletion.timestamp > 15000L;
        });
  }

  void clear() {
    this.pendingCompletionsByInteger.clear();
    this.requestStyle = PlayerNameCompleter.RequestStyle.BOTH;
  }

  boolean canSuggestions(Packet<?> packet) {
    TpaHereBotModule.ensureInitialized();
    if (packet instanceof CommandSuggestionsS2CPacket commandSuggestionsS2CPacket) {
      PlayerNameCompleter.PendingCompletion pendingCompletion =
          this.pendingCompletionsByInteger.get(commandSuggestionsS2CPacket.id());
      if (pendingCompletion == null) {
        return false;
      }
      if (pendingCompletion.strings == null) {
        ArrayList arrayList = new ArrayList();
        for (Suggestion suggestion : commandSuggestionsS2CPacket.getSuggestions().getList()) {
          String text = suggestion.getText();
          if (text != null && !text.isBlank()) {
            arrayList.add(text.trim());
          }
        }
        pendingCompletion.strings = List.copyOf(arrayList);
      }
      return true;
    } else {
      return false;
    }
  }

  @Environment(EnvType.CLIENT)
  private static final class PendingCompletion {
    final long timestamp;
    volatile List<String> strings;
    volatile boolean enabled;

    PendingCompletion(long timestamp2) {
      this.timestamp = timestamp2;
    }
  }

  @Environment(EnvType.CLIENT)
  enum RequestStyle {
    BOTH,
    SLASH,
    BARE;
  }
}
