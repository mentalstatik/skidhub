package dev.nova.client.platform;

import com.sun.jna.Native;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;
import java.awt.Window;
import java.util.Locale;

public final class WindowCaptureProtection {
   private static final int B = 1;
   private static final int A = 17;

   private WindowCaptureProtection() {
   }

   public static void A(Window var0) {
      Locale var5 = Locale.ROOT;
      if (System.getProperty("os.name", "").toLowerCase(var5).contains("win")) {
         try {
            if (!var0.isDisplayable()) {
               var0.addNotify();
            }
         } catch (Throwable var9) {
            WindowsTaskbarOverlay.C(var0);
            var0.setVisible(false);
            IllegalStateException var4 = new IllegalStateException("Capture protection could not be enabled; refusing to show the login window.", var9);
            throw var4;
         }

         boolean var2;
         try {
            HWND var1 = new HWND(Native.getWindowPointer(var0));
            var2 = WindowCaptureProtection.State.A.SetWindowDisplayAffinity(var1, 17);
            if (!var2) {
               var2 = WindowCaptureProtection.State.A.SetWindowDisplayAffinity(var1, 1);
            }
         } catch (Throwable var8) {
            WindowsTaskbarOverlay.C(var0);
            var0.setVisible(false);
            IllegalStateException var10 = new IllegalStateException("Capture protection could not be enabled; refusing to show the login window.", var8);
            throw var10;
         }

         try {
            if (!var2) {
               IllegalStateException var3 = new IllegalStateException("SetWindowDisplayAffinity returned false");
               throw var3;
            }
         } catch (Throwable var7) {
            WindowsTaskbarOverlay.C(var0);
            var0.setVisible(false);
            IllegalStateException var11 = new IllegalStateException("Capture protection could not be enabled; refusing to show the login window.", var7);
            throw var11;
         }
      }
   }

   private interface State extends StdCallLibrary {
      WindowCaptureProtection.State A = Native.load("user32", WindowCaptureProtection.State.class, W32APIOptions.DEFAULT_OPTIONS);

      boolean SetWindowDisplayAffinity(HWND var1, int var2);
   }
}
