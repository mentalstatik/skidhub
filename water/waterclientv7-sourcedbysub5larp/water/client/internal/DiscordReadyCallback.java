package water.client.internal;

import com.sun.jna.Callback;

public interface DiscordReadyCallback extends Callback {
  void apply(DiscordUser discordUser);
}
