package water.client.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.gen.Invoker;

@org.spongepowered.asm.mixin.Mixin(ClientPlayerInteractionManager.class)
public interface ClientPlayerInteractionManagerSyncSlotMixin {
  @Invoker("syncSelectedSlot")
  void syncSlot();
}
