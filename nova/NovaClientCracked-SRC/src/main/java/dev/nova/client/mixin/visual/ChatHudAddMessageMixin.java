package dev.nova.client.mixin.visual;

import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatHud.class)
public abstract class ChatHudAddMessageMixin {
   @Inject(method = "addMessage", at = @At("HEAD"), cancellable = true)
   private void onAddMessage(Text var1, CallbackInfo var2) {
   }
}
