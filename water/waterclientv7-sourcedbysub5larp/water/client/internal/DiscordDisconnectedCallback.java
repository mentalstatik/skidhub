package water.client.internal;

import com.sun.jna.Callback;

public interface DiscordDisconnectedCallback extends Callback {
  void apply(int intValue, String text);
}
