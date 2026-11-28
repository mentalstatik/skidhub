package dev.nova.client.screen.render;

import java.io.PrintStream;
import net.minecraft.client.MinecraftClient;

public final class GuiColorMath {
   private static boolean A;

   private GuiColorMath() {
   }

   public static void A(MinecraftClient var0) {
      if (!A && var0 != null && var0.textRenderer != null) {
         A = true;
         int var1 = var0.textRenderer.getWidth("\ud83d\udcf9");
         int var2 = var0.textRenderer.getWidth("+");
         PrintStream var3 = System.out;
         boolean var6;
         if (var1 > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         var3.println("FAKE_MEDIA_TV_RESOURCE path=minecraft:font/default#U+1F4F9 exists=" + var6 + " width=" + var1 + " source=styled_text_glyph");
         PrintStream var4 = System.out;
         boolean var5;
         if (var2 > 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         var4.println("FAKE_MEDIA_PLUS_RESOURCE path=minecraft:font/default#U+002B exists=" + var5 + " width=" + var2 + " source=styled_text_glyph");
      }
   }
}
