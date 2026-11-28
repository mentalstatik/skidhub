package water.client.internal;

import com.sun.jna.Library;

public interface DiscordRpcLibrary extends Library {
  DiscordRpcLibrary INSTANCE = null;

  default void Discord_RegisterSteamGame(String text, String text2) {}

  default void Discord_UpdateConnection() {}

  default void Discord_Register(String text, String text2) {}

  default void Discord_Respond(String text, int intValue) {}

  default void Discord_UpdateHandlers(DiscordEventHandlers discordEventHandlers) {}

  default void Discord_ClearPresence() {}

  default void Discord_Initialize(
      String text, DiscordEventHandlers discordEventHandlers, boolean flag, String text2) {}

  default void Discord_UpdatePresence(DiscordRichPresence discordRichPresence) {}

  default void Discord_Shutdown() {}

  default void Discord_RunCallbacks() {}
}
