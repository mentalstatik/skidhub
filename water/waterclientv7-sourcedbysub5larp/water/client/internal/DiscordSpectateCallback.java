package water.client.internal;

import com.sun.jna.Callback;

public interface DiscordSpectateCallback extends Callback {
  void apply(String text);
}
