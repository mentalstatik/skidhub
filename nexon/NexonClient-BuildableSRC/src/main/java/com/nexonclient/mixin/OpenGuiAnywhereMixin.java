package com.nexonclient.mixin;

import com.nexonclient.gui.NexonClientScreen;
import com.nexonclient.keybinds.KeybindHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Screen.class})
public abstract class OpenGuiAnywhereMixin {
   @Inject(
      method = {"keyPressed"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$openFromMenu(KeyInput input, CallbackInfoReturnable<Boolean> cir) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world == null) {
         Screen self = (Screen)(Object)this;
         if (!self.getClass().getName().startsWith("com.nexonclient.gui.Nexon")) {
            if (!(self.getFocused() instanceof TextFieldWidget)) {
               if (input.key() == KeybindHandler.openGuiKeyCode()) {
                  mc.setScreen(new NexonClientScreen());
                  cir.setReturnValue(true);
               }
            }
         }
      }
   }
}
