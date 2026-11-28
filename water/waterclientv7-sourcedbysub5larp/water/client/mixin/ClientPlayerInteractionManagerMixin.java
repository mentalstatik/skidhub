package water.client.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@org.spongepowered.asm.mixin.Mixin(ClientPlayerInteractionManager.class)
public interface ClientPlayerInteractionManagerMixin {
  @Invoker("syncSelectedSlot")
  void waterclient_ensureHasSentCarriedItem();

  @Accessor("breakingBlock")
  boolean waterclient_isDestroying();

  @Accessor("currentBreakingPos")
  BlockPos waterclient_getDestroyBlockPos();

  @Accessor("currentBreakingProgress")
  float waterclient_getDestroyProgress();

  @Accessor("breakingBlock")
  void waterclient_setDestroying(boolean flag);

  @Accessor("blockBreakingCooldown")
  void waterclient_setDestroyDelay(int intValue);

  @Accessor("currentBreakingProgress")
  void waterclient_setDestroyProgress(float floatValue);
}
