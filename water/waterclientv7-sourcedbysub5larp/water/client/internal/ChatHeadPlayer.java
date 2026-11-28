package water.client.internal;

import net.minecraft.client.network.PlayerListEntry;

public final class ChatHeadPlayer {
  public static final ChatHeadPlayer INSTANCE = new ChatHeadPlayer(null, -1);
  public final PlayerListEntry playerListEntry;
  public final int count;

  public ChatHeadPlayer(PlayerListEntry playerListEntry2, int count2) {
    if (playerListEntry2 == null && count2 >= 0) {
      throw new AssertionError();
    }
    this.playerListEntry = playerListEntry2;
    this.count = count2;
  }

  public static ChatHeadPlayer computeChatHeadPlayer(PlayerListEntry playerListEntry2) {
    return playerListEntry2 == null ? INSTANCE : new ChatHeadPlayer(playerListEntry2, -1);
  }

  public boolean matchesState() {
    return this.count >= 0;
  }

  public static void ensureInitialized() {}
}
