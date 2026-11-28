package water.client.internal;

import net.minecraft.client.network.PlayerListEntry;

public interface ChatLineOwnerAccess {
  void chatheads_setOwner(PlayerListEntry playerListEntry);

  PlayerListEntry chatheads_getOwner();
}
