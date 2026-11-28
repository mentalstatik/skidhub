package water.client.internal;

import java.util.UUID;

public record AccountSession(String name, UUID uuid, String token, boolean online) {
  public String name() {
    return this.name;
  }

  public UUID uuid() {
    return this.uuid;
  }

  public String token() {
    return this.token;
  }

  public boolean online() {
    return this.online;
  }
}
