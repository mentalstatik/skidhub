package dev.nova.client.module.auction;

import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public final class AuctionPriceText {
   private static volatile boolean A;

   private AuctionPriceText() {
   }

   public static boolean A() {
      return A(MinecraftClient.getInstance());
   }

   public static boolean A(MinecraftClient var0) {
      return var0 != null && var0.currentScreen != null && A(var0.currentScreen.getTitle());
   }

   public static boolean A(Text var0) {
      if (var0 == null) {
         return false;
      }

      Locale var1 = Locale.ROOT;
      String var2 = var0.getString().toLowerCase(var1).trim();
      return !var2.isEmpty() && (var2.contains("/ah") || var2.contains("auction") || var2.contains("bazaar") || var2.contains("market"));
   }

   public static void A(boolean var0) {
      A = var0;
   }

   public static boolean B() {
      return A;
   }
}
