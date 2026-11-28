package water.client.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(ClientPlayerEntity.class)
public interface ClientPlayerEntityWasSprintingMixin {
  @Accessor("lastSprinting")
  boolean water$wasSprinting();

  @Accessor("lastPlayerInput")
  PlayerInput water$lastSentInput();
}
