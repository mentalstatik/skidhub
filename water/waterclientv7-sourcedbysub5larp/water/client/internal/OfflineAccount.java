package water.client.internal;

import java.io.DataOutput;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

public final class OfflineAccount implements Account {
  private final String name;
  private final UUID uuid;

  public OfflineAccount(String name2) {
    this.name = name2;
    this.uuid = uuid(name2);
  }

  public static UUID uuid(String text) {
    return text == null
        ? UUID.randomUUID()
        : UUID.nameUUIDFromBytes(("OfflinePlayer:" + text).getBytes(StandardCharsets.UTF_8));
  }

  @Override
  public String name() {
    return this.name;
  }

  @Override
  public String type() {
    return "offline";
  }

  @Override
  public void write(DataOutput dataOutput) throws IOException {
    dataOutput.writeUTF(this.name);
  }

  @Override
  public UUID uuid() {
    return this.uuid;
  }

  @Override
  public UUID skin() {
    return this.uuid;
  }

  @Override
  public boolean canLogin() {
    return true;
  }

  @Override
  public void login(AccountLoginListener accountLoginListener) {
    if (accountLoginListener != null) {
      accountLoginListener.success(
          new AccountSession(this.name, this.uuid, "ias:offline", false), false);
    }
  }

  @Override
  public boolean insecure() {
    return false;
  }

  @Override
  public String typeTipKey() {
    return "ias.type.offline";
  }
}
