package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public interface MinecraftClientMixin {
  @Invoker("setWorld")
  void waterclient_updateLevelInEngines(ClientWorld clientWorld);

  @Invoker("doAttack")
  boolean waterclient_startAttack();

  @Invoker("doItemUse")
  void waterclient_startUseItem();

  @Invoker("handleBlockBreaking")
  void waterclient_breakBlock(boolean flag);

  @Invoker("doItemPick")
  void waterclient_pickItem();

  @Accessor("attackCooldown")
  void waterclient_setAttackCooldown(int intValue);

  @Accessor("itemUseCooldown")
  int waterclient_getRightClickDelay();

  @Accessor("itemUseCooldown")
  void waterclient_setRightClickDelay(int intValue);
}
