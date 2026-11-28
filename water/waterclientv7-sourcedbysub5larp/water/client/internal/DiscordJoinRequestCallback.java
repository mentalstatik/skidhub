package water.client.internal;

import com.sun.jna.Callback;

public interface DiscordJoinRequestCallback extends Callback {
  void apply(DiscordUser discordUser);
}
