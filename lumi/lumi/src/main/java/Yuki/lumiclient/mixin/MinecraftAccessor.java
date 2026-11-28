package Yuki.lumiclient.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({MinecraftClient.class})
public interface MinecraftAccessor {
   @Accessor("itemUseCooldown")
   void lumiclient$setRightClickDelay(int var1);

   @Invoker("doAttack")
   boolean lumiclient$startAttack();

   @Invoker("doItemUse")
   void lumiclient$startUseItem();
}
