package water.client.internal;

import java.io.File;
import net.fabricmc.loader.api.FabricLoader;

public final class ChatAnimationPaths {
  private ChatAnimationPaths() {}

  public static void getConfigDir() {
    File configFile =
        new File(FabricLoader.getInstance().getConfigDir().toFile(), "chatanimation.json");
    ChatAnimationConfig.getChatAnimationConfig().addSuppressed(configFile);
  }
}
