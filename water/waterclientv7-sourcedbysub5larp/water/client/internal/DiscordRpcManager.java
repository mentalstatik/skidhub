package water.client.internal;

public final class DiscordRpcManager {
  private static volatile String primaryString = "";

  private static volatile String string = "";

  private static long timestamp = 0L;

  private static DiscordRichPresence discordRichPresence = null;

  private static DiscordEventHandlers discordEventHandlers = null;

  private static Thread primaryThread = null;

  private static Thread thread = null;

  private static String[] stringArray = new String[0];

  private DiscordRpcManager() {}

  public static synchronized void initialize() {}

  public static synchronized void initializeForDiscordRpcManager() {}

  public static void acceptStringArray(String[] textArray) {}

  public static String[] getStringArray() {
    return new String[0];
  }
}
