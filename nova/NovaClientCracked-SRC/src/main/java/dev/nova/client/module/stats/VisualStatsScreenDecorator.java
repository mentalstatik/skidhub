package dev.nova.client.module.stats;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.mixin.visual.DialogScreenHooksMixinVariant2;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.DialogButtonData;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.dialog.type.MultiActionDialog;
import net.minecraft.item.ItemStack;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;

public final class VisualStatsScreenDecorator {
   private static final Pattern D = Pattern.compile("(?i)^money:\\s*(?:\\$\\s*)?.*$");
   private static final Pattern C = Pattern.compile("(?i)^kills:\\s*.*$");
   private static final Pattern G = Pattern.compile("(?i)^deaths:\\s*.*$");
   private static final Pattern A = Pattern.compile("(?i)^playtime:\\s*.*$");
   private static int B = Integer.MIN_VALUE;
   private static String E = "";
   private static int F = Integer.MIN_VALUE;

   private VisualStatsScreenDecorator() {
   }

   public static void C(Screen var0) {
      if (var0 != null && NovaSettings.Ã()) {
         D(var0);
         if (E(var0)) {
            A(var0);
         }
      }
   }

   public static Text A(Text var0) {
      if (var0 != null && NovaSettings.Ã()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && E(var1.currentScreen)) {
            A(var1.currentScreen);
            String var2 = var0.getString();
            if (var2 == null) {
               return var0;
            }

            Text var3 = C(var2.trim());
            if (var3 != null) {
               if (A(var2.trim())) {
                  B(var2.trim(), var3.getString());
               }

               return var3;
            } else {
               return var0;
            }
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   public static String E(String var0) {
      if (var0 != null && NovaSettings.Ã()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && E(var1.currentScreen)) {
            A(var1.currentScreen);
            Text var2 = C(var0.trim());
            if (var2 != null) {
               if (A(var0.trim())) {
                  B(var0, var2.getString());
               }

               return var2.getString();
            } else {
               return var0;
            }
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   public static OrderedText A(OrderedText var0) {
      if (var0 != null && NovaSettings.Ã()) {
         StringBuilder var1 = new StringBuilder();
         boolean var5 = var0.accept((var1x, var2x, var3x) -> {
            StringBuilder var4x = var1.appendCodePoint(var3x);
            return true;
         });
         String var2 = var1.toString();
         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var3 != null && E(var3.currentScreen)) {
            A(var3.currentScreen);
            Text var4 = C(var2.trim());
            if (var4 == null) {
               return var0;
            }

            if (A(var2.trim())) {
               B(var2, var4.getString());
            }

            return var4.asOrderedText();
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   public static ItemStack A(ItemStack var0) {
      return MoneyLeaderboard.B(var0);
   }

   public static boolean E(Screen var0) {
      if (var0 == null) {
         return false;
      }

      String var11;
      if (var0.getTitle() == null) {
         var11 = "";
      } else {
         var11 = var0.getTitle().getString().trim().toLowerCase(Locale.ROOT);
      }

      if (var11.contains("are you sure you want to buy") || var11.contains("are you sure you want to sell") || var11.contains("teleport")) {
         return false;
      }

      if (var11.contains("stats") || var11.contains("profile")) {
         return true;
      }

      if (B(var0)) {
         return true;
      }

      if ("net.minecraft.client.gui.screen.dialog.MultiActionDialogScreen".equals(var0.getClass().getName()) && D(var11)) {
         return true;
      }

      boolean var1 = false;
      boolean var2 = false;
      List var3 = var0.children();
      if (var3 == null) {
         return false;
      }

      Iterator var4 = var3.iterator();

      while (true) {
         boolean var6 = var4.hasNext();
         if (!var6) {
            boolean var12;
            if (var1 && var2) {
               var12 = true;
            } else {
               var12 = false;
            }

            return var12;
         }

         Object var7 = var4.next();
         if ((Element)var7 instanceof ClickableWidget) {
            Text var8 = ((ClickableWidget)((Element)var7)).getMessage();
            String var5 = var8.getString();
            boolean var9 = "View Full Profile".equalsIgnoreCase(var5);
            if (var9) {
               var1 = true;
            } else {
               boolean var10 = "Back".equalsIgnoreCase(var5);
               if (var10) {
                  var2 = true;
               }
            }
         }
      }
   }

   private static boolean B(Screen var0) {
      if (!(var0 instanceof DialogScreenHooksMixinVariant2)) {
         return false;
      }

      Dialog var1 = ((DialogScreenHooksMixinVariant2)var0).larpTabs$getDialog();
      if (!(var1 instanceof MultiActionDialog)) {
         return false;
      }

      boolean var2 = false;
      boolean var3 = false;
      Iterator var4 = ((MultiActionDialog)var1).actions().iterator();

      while (true) {
         boolean var6 = var4.hasNext();
         if (!var6) {
            boolean var16;
            if (var2 && var3) {
               var16 = true;
            } else {
               var16 = false;
            }

            return var16;
         }

         Object var7 = var4.next();
         if ((DialogActionButtonData)var7 != null) {
            DialogButtonData var8 = ((DialogActionButtonData)var7).data();
            if (var8 != null) {
               DialogButtonData var9 = ((DialogActionButtonData)var7).data();
               Text var10 = var9.label();
               if (var10 != null) {
                  DialogButtonData var11 = ((DialogActionButtonData)var7).data();
                  Text var12 = var11.label();
                  String var13 = var12.getString();
                  String var5 = var13.trim();
                  boolean var14 = "View Full Profile".equalsIgnoreCase(var5);
                  if (var14) {
                     var2 = true;
                  } else {
                     boolean var15 = "Back".equalsIgnoreCase(var5);
                     if (var15) {
                        var3 = true;
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean D(String var0) {
      if (var0 == null || var0.isBlank()) {
         return false;
      }

      if (!C(var0, NovaSettings.getFakeMediaCustomName()) && !C(var0, NovaSettings.getFakeStatsName())) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         boolean var2;
         if (var1 != null && var1.getSession() != null && C(var0, var1.getSession().getSessionId())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      } else {
         return true;
      }
   }

   private static boolean C(String var0, String var1) {
      if (var1 != null && !var1.isBlank()) {
         Locale var2 = Locale.ROOT;
         if (var0.equals(var1.trim().toLowerCase(var2))) {
            return true;
         }
      }

      return false;
   }

   private static Text A() {
      String var0 = G(NovaSettings.ģ());
      MutableText var1 = Text.empty();
      MutableText var2 = var1.append(Text.literal("Money: ").withColor(11184810));
      MutableText var3 = var1.append(Text.literal("$ ").withColor(5046092));
      MutableText var4 = var1.append(Text.literal(var0).withColor(16777215));
      return var1;
   }

   private static Text A(String var0, String var1) {
      MutableText var2 = Text.empty();
      MutableText var3 = var2.append(Text.literal(var0 + ": ").withColor(11184810));
      MutableText var4 = var2.append(Text.literal(B(var1)).withColor(16777215));
      return var2;
   }

   private static String G(String var0) {
      String var1 = B(var0);
      return var1.startsWith("$") ? var1.substring(1).trim() : var1;
   }

   private static String B(String var0) {
      String var1;
      if (var0 != null && !var0.isBlank()) {
         var1 = var0.trim();
      } else {
         var1 = "0";
      }

      return var1;
   }

   private static boolean A(String var0) {
      boolean var1;
      if (var0 != null && D.matcher(var0).matches()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static Text C(String var0) {
      if (var0 != null && !var0.isBlank()) {
         Text var1 = F(var0);
         if (var1 != null) {
            return var1;
         } else if (A(var0)) {
            return NovaSettings.ê() && NovaSettings.Ê() ? A() : null;
         } else if (!NovaSettings.ê()) {
            return null;
         } else if (C.matcher(var0).matches() && NovaSettings.I()) {
            return A("Kills", NovaSettings.getFakeStatsKills());
         } else if (G.matcher(var0).matches() && NovaSettings.ó()) {
            return A("Deaths", NovaSettings.getFakeStatsDeaths());
         } else {
            return A.matcher(var0).matches() && NovaSettings.Ć() ? A("Playtime", NovaSettings.getFakeStatsPlaytime()) : null;
         }
      } else {
         return null;
      }
   }

   private static Text F(String var0) {
      if (NovaSettings.ê() && NovaSettings.ø() && NovaSettings.isFakeMediaMasterEnabled() && NovaSettings.isFakeMediaUseCustomName()) {
         String var1 = NovaSettings.getFakeMediaCustomName();
         if (var1 != null && !var1.isBlank()) {
            MinecraftClient var2 = MinecraftClient.getInstance();
            if (var2 != null
               && var2.currentScreen != null
               && E(var2.currentScreen)
               && var2.currentScreen.getTitle() != null
               && var0.trim().equalsIgnoreCase(var2.currentScreen.getTitle().getString().trim())) {
               return Text.literal(var1.trim()).withColor(16777215);
            }

            String var3 = "";
            if (var2 != null && var2.getSession() != null && var2.getSession().getSessionId() != null) {
               var3 = var2.getSession().getSessionId().trim();
            }

            String var4 = NovaSettings.getFakeStatsName();
            String var6 = A(A(var0, var3, var1.trim()), var4, var1.trim());
            MutableText var5;
            if (var6.equals(var0)) {
               var5 = null;
            } else {
               var5 = Text.literal(var6).withColor(16777215);
            }

            return var5;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static String A(String var0, String var1, String var2) {
      return var0 != null && var1 != null && !var1.isBlank() && var2 != null && !var2.isBlank()
         ? Pattern.compile(Pattern.quote(var1.trim()), 2).matcher(var0).replaceAll(Matcher.quoteReplacement(var2))
         : var0;
   }

   private static void A(Screen var0) {
      int var1 = System.identityHashCode(var0);
      if (var1 != B) {
         B = var1;
         E = "";
         System.out.println("[DonutVisualStats] Detected Donut /stats screen: " + var0.getClass().getName());
      }
   }

   private static void B(String var0, String var1) {
      String var2 = var0 + " -> " + var1;
      if (!var2.equals(E)) {
         E = var2;
         System.out.println("[DonutVisualStats] Money line found: " + var0);
         System.out.println("[DonutVisualStats] Replacement text: " + var1);
      }
   }

   private static void D(Screen var0) {
      int var1 = System.identityHashCode(var0);
      if (var1 != F) {
         F = var1;
         StringBuilder var2 = new StringBuilder();
         List var3 = var0.children();
         if (var3 != null) {
            Iterator var4 = var3.iterator();

            while (true) {
               boolean var6 = var4.hasNext();
               if (!var6) {
                  break;
               }

               Object var7 = var4.next();
               if ((Element)var7 instanceof ClickableWidget) {
                  Text var8 = ((ClickableWidget)((Element)var7)).getMessage();
                  String var5 = var8.getString();
                  int var9 = var2.length();
                  if (var9 > 0) {
                     StringBuilder var10 = var2.append(" | ");
                  }

                  StringBuilder var11 = var2.append(var5);
               }
            }
         }

         System.out.println("[DonutVisualStats] Observed screen: " + var0.getClass().getName() + " title=" + var0.getTitle().getString());
         if (var2.length() > 0) {
            System.out.println("[DonutVisualStats] Screen buttons: " + var2);
         }
      }
   }
}
