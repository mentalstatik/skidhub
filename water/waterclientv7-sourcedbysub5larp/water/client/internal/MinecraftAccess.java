package water.client.internal;

import net.minecraft.client.MinecraftClient;

public interface MinecraftAccess {
  MinecraftClient instance = MinecraftClient.getInstance();
}
