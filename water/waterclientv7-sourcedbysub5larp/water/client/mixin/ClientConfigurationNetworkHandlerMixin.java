package water.client.mixin;

import net.minecraft.client.gui.hud.ChatHud.ChatState;
import net.minecraft.client.network.ClientConfigurationNetworkHandler;
import net.minecraft.client.network.ClientRegistries;
import net.minecraft.client.resource.ClientDataPackManager;
import net.minecraft.registry.DynamicRegistryManager.Immutable;
import net.minecraft.resource.featuretoggle.FeatureSet;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(ClientConfigurationNetworkHandler.class)
public interface ClientConfigurationNetworkHandlerMixin {
  @Accessor("dataPackManager")
  ClientDataPackManager waterclient_getKnownPacks();

  @Accessor("enabledFeatures")
  FeatureSet waterclient_getEnabledFeatures();

  @Accessor("chatState")
  ChatState chatState();

  @Accessor("clientRegistries")
  ClientRegistries waterclient_getRegistryDataCollector();

  @Accessor("registryManager")
  Immutable waterclient_getReceivedRegistries();
}
