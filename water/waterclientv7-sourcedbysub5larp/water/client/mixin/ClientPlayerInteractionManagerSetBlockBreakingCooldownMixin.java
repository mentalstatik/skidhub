package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.gen.Accessor;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(ClientPlayerInteractionManager.class)
public interface ClientPlayerInteractionManagerSetBlockBreakingCooldownMixin {
  @Accessor("blockBreakingCooldown")
  void setBlockBreakingCooldown(int blockBreakingCooldown);

  @Accessor("blockBreakingCooldown")
  int getBlockBreakingCooldown();
}
