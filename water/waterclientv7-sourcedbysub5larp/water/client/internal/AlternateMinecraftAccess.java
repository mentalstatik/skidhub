package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;

@Environment(EnvType.CLIENT)
public interface AlternateMinecraftAccess {
  MinecraftClient instance = MinecraftClient.getInstance();
  Window window = instance.getWindow();
}
