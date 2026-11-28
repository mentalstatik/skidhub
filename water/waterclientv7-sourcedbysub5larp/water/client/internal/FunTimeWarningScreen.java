package water.client.internal;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.CookieStorage;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.text.Text;

public class FunTimeWarningScreen extends Screen {
  private final Screen screen;
  private final ServerAddress serverAddress;
  private final ServerInfo serverInfo;
  private final boolean enabled;
  private final CookieStorage cookieStorage;
  private static final String elementCodec = "FunTime Warning";

  public FunTimeWarningScreen(
      Screen screen2,
      ServerAddress serverAddress2,
      ServerInfo serverInfo2,
      boolean enabled2,
      CookieStorage cookieStorage2) {
    super(Text.literal(elementCodec));
    this.screen = screen2;
    this.serverAddress = serverAddress2;
    this.serverInfo = serverInfo2;
    this.enabled = enabled2;
    this.cookieStorage = cookieStorage2;
  }
}
