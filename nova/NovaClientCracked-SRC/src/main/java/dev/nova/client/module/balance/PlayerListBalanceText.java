package dev.nova.client.module.balance;

import dev.nova.client.auth.AuthenticationState;
import dev.nova.client.config.NovaSettings;
import dev.nova.client.network.NetworkGuard;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PlayerListBalanceText {
   private static final Pattern BALANCE_PATTERN = Pattern.compile("(?i)(\\$\\s*)?\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]?");
   private static final String I = "net.minecraft.client.MinecraftClient";
   private static final String B = "net.minecraft.text.Text";
   private static final String E = "inGameHud";
   private static final String C = "getPlayerListHud";
   private static final String A = "footer";
   private static final String D = "getInstance";
   private static final String K = "literal";
   private static final String J = "getStyle";
   private static final String H = "fillStyle";
   private static String lastRenderedFooter;

   private PlayerListBalanceText() {
   }

   public static void updateFooter() {
      if (AuthenticationState.isAuthenticated() && NovaSettings.£()) {
         Object var0;
         try {
            var0 = A();
            if (var0 == null) {
               return;
            }
         } catch (ReflectiveOperationException var16) {
            return;
         }

         Object var1;
         try {
            var1 = B(var0, "inGameHud");
            if (var1 == null) {
               return;
            }
         } catch (ReflectiveOperationException var20) {
            return;
         }

         Object var2;
         try {
            var2 = C(var1, "getPlayerListHud");
            if (var2 == null) {
               return;
            }
         } catch (ReflectiveOperationException var15) {
            return;
         }

         Field var3;
          {
            var3 = A(var2.getClass(), "footer");
            if (var3 == null) {
               return;
            }
         }

         Object var4;
         try {
            var3.setAccessible(true);
            var4 = var3.get(var2);
            if (var4 == null) {
               return;
            }
         } catch (ReflectiveOperationException var14) {
            return;
         }

         String var5;
         try {
            var5 = A(var4, "getString");
            if (var5 == null || var5.isBlank()) {
               return;
            }
         } catch (ReflectiveOperationException var18) {
            return;
         }

         String var6;
          {
            var6 = replaceBalance(var5);
            if (var6 == null || var6.equals(var5) || var6.equals(lastRenderedFooter)) {
               return;
            }
         }

         Object var7;
         try {
            var7 = A(var6);
            if (var7 == null) {
               return;
            }
         } catch (ReflectiveOperationException exception) {
            return;
         }

         try {
            Object var8 = C(var4, "getStyle");
            if (var8 != null) {
               Object var9 = A(var7, "fillStyle", var8);
            }
         } catch (ReflectiveOperationException var12) {
            return;
         }

         try {
            var3.set(var2, var7);
            lastRenderedFooter = var6;
         } catch (ReflectiveOperationException var11) {
         }
      }
   }

   private static String replaceBalance(String var0) {
      Matcher var1 = BALANCE_PATTERN.matcher(var0);
      if (!var1.find()) {
         return var0;
      }

      String var2 = formatConfiguredBalance();
      return var0.substring(0, var1.start()) + var2 + var0.substring(var1.end());
   }

   private static String formatConfiguredBalance() {
      String var0 = NovaSettings.ģ();
      if (var0 == null || var0.isBlank()) {
         var0 = NovaSettings.l();
      }

      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();
         if (var1.startsWith("$")) {
            var1 = var1.substring(1).trim();
         }

         return "$ " + var1;
      } else {
         return "$ 0";
      }
   }

   private static Object A() throws ReflectiveOperationException {
      return A("net.minecraft.client.MinecraftClient", "getInstance");
   }

   private static Object A(String var0) throws ReflectiveOperationException {
      Class var1 = dev.nova.client.loader.MappedReflection.forName("net.minecraft.text.Text");
      Class[] var3 = new Class[]{String.class};
      Method var2 = dev.nova.client.loader.MappedReflection.getDeclaredMethod(var1, "literal", var3);
      var2.setAccessible(true);
      Object[] var4 = new Object[]{var0};
      return NetworkGuard.invoke(var2, null, var4);
   }

   private static String A(Object var0, String var1) throws ReflectiveOperationException {
      Object var2 = C(var0, var1);
      String var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.toString();
      }

      return var3;
   }

   private static Object C(Object var0, String var1) throws ReflectiveOperationException {
      Method var2 = A(var0.getClass(), var1, new Class<?>[0]);
      if (var2 == null) {
         return null;
      }

      var2.setAccessible(true);
      return NetworkGuard.invoke(var2, var0, new Object[0]);
   }

   private static Object A(String var0, String var1) throws ReflectiveOperationException {
      Method var2 = A(dev.nova.client.loader.MappedReflection.forName(var0), var1, new Class<?>[0]);
      if (var2 == null) {
         return null;
      }

      var2.setAccessible(true);
      return NetworkGuard.invoke(var2, null, new Object[0]);
   }

   private static Object A(Object var0, String var1, Object var2) throws ReflectiveOperationException {
      Class var4 = var0.getClass();
      Class[] var5 = new Class[]{var2.getClass()};
      Method var3 = A(var4, var1, var5);
      if (var3 == null) {
         return null;
      }

      var3.setAccessible(true);
      Object[] var6 = new Object[]{var2};
      return NetworkGuard.invoke(var3, var0, var6);
   }

   private static Object B(Object var0, String var1) throws ReflectiveOperationException {
      Field var2 = A(var0.getClass(), var1);
      if (var2 == null) {
         return null;
      }

      var2.setAccessible(true);
      return var2.get(var0);
   }

   private static Method A(Class<?> var0, String var1, Class<?>... var2) {
      while (var0 != null) {
         try {
            return dev.nova.client.loader.MappedReflection.getDeclaredMethod(var0, var1, var2);
         } catch (NoSuchMethodException var6) {
            Class var5 = var0.getSuperclass();
            var0 = var5;
         }
      }

      return null;
   }

   private static Field A(Class<?> var0, String var1) {
      while (var0 != null) {
         try {
            return dev.nova.client.loader.MappedReflection.getDeclaredField(var0, var1);
         } catch (NoSuchFieldException var5) {
            Class var4 = var0.getSuperclass();
            var0 = var4;
         }
      }

      return null;
   }
}
