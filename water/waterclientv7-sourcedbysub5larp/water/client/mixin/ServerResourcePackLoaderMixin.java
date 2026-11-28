package water.client.mixin;

import java.util.List;
import net.minecraft.client.resource.server.ReloadScheduler.PackInfo;
import net.minecraft.client.resource.server.ServerResourcePackLoader;
import net.minecraft.resource.ResourcePack;
import net.minecraft.resource.ResourcePackProfile;
import net.minecraft.resource.ResourceType;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(ServerResourcePackLoader.class)
public abstract class ServerResourcePackLoaderMixin {
  @Inject(method = "loadServerPack", at = @At("RETURN"), require = 0)
  public void chatheads_checkForDisableResource(
      List<PackInfo> list,
      CallbackInfoReturnable<List<ResourcePackProfile>> callbackInfoReturnable) {
    List list2 = (List) callbackInfoReturnable.getReturnValue();
    if (list2 != null) {
      for (ResourcePackProfile resourcePackProfile :
          (java.lang.Iterable<ResourcePackProfile>) (java.lang.Iterable<?>) list2) {
        ResourcePack resourcePack = resourcePackProfile.createResourcePack();
        try {
          if (resourcePack.open(ResourceType.CLIENT_RESOURCES, ChatHeads.disableIdentifier)
              != null) {
            ChatHeads.secondaryEnabled = true;
            ChatHeads.logger.info("Chat Heads disabled by server request");
          }
        } finally {
          if (resourcePack != null) {
            resourcePack.close();
          }
        }
      }
    }
  }
}
