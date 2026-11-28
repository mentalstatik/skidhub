package water.client.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(ClientPlayerInteractionManager.class)
public interface ClientPlayerInteractionManagerLastSelectedSlotMixin {
  @Accessor("lastSelectedSlot")
  int water$lastSelectedSlot();
}
