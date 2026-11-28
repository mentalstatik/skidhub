package dev.nova.client.platform;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Ole32;
import com.sun.jna.platform.win32.COM.Unknown;
import com.sun.jna.platform.win32.Guid.CLSID;
import com.sun.jna.platform.win32.Guid.IID;
import com.sun.jna.platform.win32.WinDef.HWND;
import com.sun.jna.platform.win32.WinNT.HRESULT;
import com.sun.jna.ptr.PointerByReference;
import java.awt.EventQueue;
import java.awt.Window;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import javax.swing.Timer;

public final class WindowsTaskbarOverlay {
   private static final boolean A = System.getProperty("os.name", "").toLowerCase().contains("windows");
   private static final Set<Window> B;

   private WindowsTaskbarOverlay() {
   }

   public static void C(final Window var0) {
      if (A && var0 != null) {
         synchronized (B) {
            if (!B.add(var0)) return;
         }

         WindowAdapter var3 = new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent var1) {
               WindowsTaskbarOverlay.A(var0);
            }
         };
         var0.addWindowListener(var3);
         if (var0.isDisplayable()) {
            EventQueue.invokeLater(() -> A(var0));
         }
      }
   }

   private static void A(Window var0) {
      B(var0);
      Timer var1 = new Timer(120, null);
      var1.addActionListener(var1x -> {
         B(var0);
         if (((Timer)var1x.getSource()).getDelay() < 480 && var0.isDisplayable()) {
            ((Timer)var1x.getSource()).setDelay(((Timer)var1x.getSource()).getDelay() * 2);
         } else {
            ((Timer)var1x.getSource()).stop();
         }
      });
      var1.setRepeats(true);
      var1.start();
   }

   private static void B(Window window) {
      if (!window.isDisplayable()) return;
      boolean initialized = false;
      try {
         int result = Ole32.INSTANCE.CoInitializeEx(Pointer.NULL, 2).intValue();
         if (result >= 0) initialized = true;
         else if (result != -2147417850) return;
         Pointer pointer = Native.getComponentPointer(window);
         if (pointer == null) return;
         PointerByReference reference = new PointerByReference();
         CLSID classId = new CLSID("{56FDF344-FD6D-11d0-958A-006097C9A090}");
         IID interfaceId = new IID("{56FDF342-FD6D-11d0-958A-006097C9A090}");
         if (Ole32.INSTANCE.CoCreateInstance(classId, Pointer.NULL, 1, interfaceId, reference).intValue() < 0
             || reference.getValue() == null) return;
         TaskbarList taskbar = new TaskbarList(reference.getValue());
         try {
            taskbar.A();
            taskbar.A(new HWND(pointer));
         } finally {
            taskbar.Release();
         }
      } catch (Throwable ignored) {
      } finally {
         if (initialized) {
            try { Ole32.INSTANCE.CoUninitialize(); } catch (Throwable ignored) {}
         }
      }
   }

   static {
      WeakHashMap var0 = new WeakHashMap();
      B = Collections.newSetFromMap(var0);
   }

   private static final class TaskbarList extends Unknown {
      public TaskbarList(Pointer var1) {
         super(var1);
      }

      public HRESULT A() {
         Object[] var2 = new Object[]{this.getPointer()};
         return new HRESULT(this._invokeNativeInt(3, var2));
      }

      public HRESULT A(HWND var1) {
         Object[] var3 = new Object[]{this.getPointer(), var1};
         return new HRESULT(this._invokeNativeInt(5, var3));
      }
   }
}
