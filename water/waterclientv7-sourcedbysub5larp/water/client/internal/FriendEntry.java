package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class FriendEntry {
  private String string;

  public FriendEntry(String string2) {
    this.string = string2;
  }

  public String getString() {
    return this.string;
  }

  public void setString(String string2) {
    this.string = string2;
  }
}
