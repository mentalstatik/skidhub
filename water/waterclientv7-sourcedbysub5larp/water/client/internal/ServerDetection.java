package water.client.internal;

import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;

public final class ServerDetection {
  public static boolean enabled = false;

  private ServerDetection() {}

  public static boolean canAddress(ServerAddress serverAddress, ServerInfo serverInfo) {
    PlayerHealth.ensureInitialized();
    return serverAddress != null && serverAddress.getAddress().toLowerCase().contains("funtime")
        ? true
        : serverInfo != null && serverInfo.address.toLowerCase().contains("funtime");
  }
}
