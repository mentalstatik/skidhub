package water.client.internal;

import java.util.Collections;
import java.util.List;

public final class AccountServerList {
  private AccountServerList() {}

  public static List<AccountServerList.Server> emptyList() {
    return Collections.emptyList();
  }

  public record Server(String name, String address, String icon) {
    public String name() {
      return this.name;
    }

    public String address() {
      return this.address;
    }

    public String icon() {
      return this.icon;
    }
  }
}
