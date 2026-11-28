package dev.nova.client.mixin.paper;

import dev.nova.client.paper.PaperGameClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerClickSlotMixin {
   @ModifyVariable(method = "clickSlot", at = @At("HEAD"), argsOnly = true, ordinal = 1)
   private int onClickSlot(int var1) {
      return PaperGameClient.A(var1);
   }
}
