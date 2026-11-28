package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public interface MinecraftClientUseItemMixin {
  @Invoker("doItemUse")
  void water$useItem();

  @Invoker("doAttack")
  boolean water$attack();

  @Accessor("attackCooldown")
  int water$getAttackCooldown();

  @Accessor("attackCooldown")
  void water$setAttackCooldown(int intValue);

  @Accessor("itemUseCooldown")
  int water$getItemUseCooldown();

  @Accessor("itemUseCooldown")
  void water$setItemUseCooldown(int intValue);
}
