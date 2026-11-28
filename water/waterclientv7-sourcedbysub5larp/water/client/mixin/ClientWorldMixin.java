package water.client.mixin;

import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(ClientWorld.class)
public interface ClientWorldMixin {
  @Accessor("pendingUpdateManager")
  PendingUpdateManager waterclient_getPendingUpdateManager();
}
