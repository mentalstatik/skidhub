package water.client.internal;

import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;

public class OfflineSession {
  private static Consumer<Session> sessions;
  private static final String elementCodec = "OfflinePlayer:";

  public static void setSessions(Consumer<Session> sessions2) {
    sessions = sessions2;
  }

  public static void getBytes(String username) {
    if (sessions != null && username != null && !username.isEmpty()) {
      UUID uuid = UUID.nameUUIDFromBytes((elementCodec + username).getBytes());
      applyOfflineSession(username, uuid, "");
    }
  }

  public static void online(AccountSession accountSession) {
    if (accountSession != null) {
      String username = accountSession.name();
      UUID uuid = accountSession.uuid();
      String accessToken = accountSession.token();
      accountSession.online();
      applyOfflineSession(username, uuid, accessToken);
    }
  }

  public static void applyOfflineSession(String username, UUID uuid, String accessToken) {
    if (sessions != null && username != null && !username.isEmpty() && uuid != null) {
      Session session =
          new Session(
              username,
              uuid,
              accessToken == null ? "" : accessToken,
              Optional.empty(),
              Optional.empty());
      sessions.accept(session);
    }
  }

  public static String getSession() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null && instance.getSession() != null
        ? instance.getSession().getUsername()
        : "";
  }
}
