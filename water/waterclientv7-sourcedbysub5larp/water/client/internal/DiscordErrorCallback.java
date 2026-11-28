package water.client.internal;

import com.sun.jna.Callback;

public interface DiscordErrorCallback extends Callback {
  void apply(int intValue, String text);
}
