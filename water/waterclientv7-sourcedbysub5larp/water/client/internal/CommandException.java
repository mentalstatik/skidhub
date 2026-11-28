package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class CommandException extends Exception {
  public CommandException(String text) {
    super(text);
  }

  public static void ensureInitialized() {}
}
