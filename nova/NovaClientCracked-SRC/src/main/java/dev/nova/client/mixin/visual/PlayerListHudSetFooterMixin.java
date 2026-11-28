package dev.nova.client.mixin.visual;

import dev.nova.client.auth.AuthenticationState;
import dev.nova.client.config.NovaSettings;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(PlayerListHud.class)
public abstract class PlayerListHudSetFooterMixin {
   private static final Pattern A = Pattern.compile("(?i)(\\$\\s*)?\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]?");
   @Shadow
   private Text footer;

   @Inject(method = "setFooter", at = @At("TAIL"))
   private void onSetFooter(Text var1, CallbackInfo var2) {
      if (AuthenticationState.isAuthenticated() && NovaSettings.£() && var1 != null) {
         Text var3 = A(var1);
         if (var3 != null) {
            this.footer = var3;
         }
      }
   }

   private static Text A(Text var0) {
      String var1 = var0.getString();
      Matcher var2 = A.matcher(var1);
      if (!var2.find()) {
         return null;
      }

      String var3 = B(NovaSettings.ģ());
      return var3.isEmpty() ? null : A(var0, var2.start(), var2.end(), A(var3));
   }

   private static MutableText A(String var0) {
      return Text.empty().append(Text.literal("$ ").withColor(5046092)).append(Text.literal(var0).withColor(16777215));
   }

   private static MutableText A(Text var0, int var1, int var2, Text var3) {
      MutableText var4 = Text.empty().fillStyle(var0.getStyle());
      int[] var5 = new int[]{0};
      boolean[] var6 = new boolean[]{false};
      var0.visit((var6x, var7) -> {
         int var8 = var5[0];
         int var9 = var8 + var7.length();
         if (var9 > var1 && var8 < var2) {
            int var11 = Math.max(0, var1 - var8);
            if (var11 > 0) {
               var4.append(Text.literal(var7.substring(0, var11)).fillStyle(var6x));
            }

            if (!var6[0]) {
               var4.append(var3);
               var6[0] = true;
            }

            int var10;
            if ((var10 = Math.max(0, var2 - var8)) < var7.length()) {
               var4.append(Text.literal(var7.substring(var10)).fillStyle(var6x));
            }
         } else {
            var4.append(Text.literal(var7).fillStyle(var6x));
         }

         var5[0] = var9;
         return Optional.empty();
      }, Style.EMPTY);
      return var4;
   }

   private static String B(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.trim();
      if (var1.startsWith("$")) {
         var1 = var1.substring(1).trim();
      }

      return var1;
   }
}
