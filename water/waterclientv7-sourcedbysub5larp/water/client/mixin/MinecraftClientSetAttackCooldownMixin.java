package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.gen.Accessor;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public interface MinecraftClientSetAttackCooldownMixin {
  @Accessor("attackCooldown")
  void setAttackCooldown(int attackCooldown);

  @Accessor("attackCooldown")
  int getAttackCooldown();

  @Accessor("itemUseCooldown")
  void setItemUseCooldown(int itemUseCooldown);

  @Accessor("itemUseCooldown")
  int getItemUseCooldown();
}
