package com.nexonclient.mixin;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.gui.Ui;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ChatHud.class})
public abstract class ChatAlertMixin {
   private static final String TAG = "[Nexon]";

   @Inject(
      method = {"addMessage(Lnet/minecraft/text/Text;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void legion$toNotification(Text message, CallbackInfo ci) {
      String plain = Formatting.strip(message.getString());
      if (plain != null) {
         String s = plain.trim();
         if (s.startsWith("[Nexon]")) {
            ci.cancel();
            String body = s.substring("[Nexon]".length()).trim();
            String title = "Nexon";
            int colon = body.indexOf(58);
            if (colon > 0 && colon <= 24) {
               title = body.substring(0, colon).trim();
               body = body.substring(colon + 1).trim();
            }

            Notifications.push(title, body, Icons.Type.INFO, Ui.ACCENT | 0xFF000000, Math.min(9000L, 3500L + body.length() * 40L));
         }
      }
   }
}
