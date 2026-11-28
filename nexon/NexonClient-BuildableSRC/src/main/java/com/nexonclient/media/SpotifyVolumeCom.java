package com.nexonclient.media;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Ole32;
import com.sun.jna.platform.win32.COM.Unknown;
import com.sun.jna.platform.win32.Guid.GUID;
import com.sun.jna.platform.win32.Guid.IID;
import com.sun.jna.platform.win32.Guid.REFIID;
import com.sun.jna.ptr.FloatByReference;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class SpotifyVolumeCom implements AutoCloseable {
   private static final GUID CLSID_ENUMERATOR = new GUID("{BCDE0395-E52F-467C-8E3D-C4579291692E}");
   private static final GUID IID_ENUMERATOR = new GUID("{A95664D2-9614-4F35-A746-DE8DB63617E6}");
   private static final GUID IID_SESSION_MANAGER2 = new GUID("{77AA99A0-1BD6-484F-8BC7-2C654C9A9B6F}");
   private static final IID IID_SESSION_CONTROL2 = new IID("{BFB7FF88-7239-4FC9-8FA2-07C950BE9C6D}");
   private static final IID IID_SIMPLE_VOLUME = new IID("{87CE5498-68D6-44E5-9215-6DA47EF883D8}");
   private final boolean comReady;
   private SpotifyVolumeCom.Com enumerator;
   private final List<SpotifyVolumeCom.Com> volumes = new ArrayList<>();

   SpotifyVolumeCom() {
      int hr = Ole32.INSTANCE.CoInitializeEx(null, 0).intValue();
      this.comReady = hr == 0 || hr == 1;
      PointerByReference pp = new PointerByReference();
      hr = Ole32.INSTANCE.CoCreateInstance(CLSID_ENUMERATOR, null, 1, IID_ENUMERATOR, pp).intValue();
      if (hr >= 0 && pp.getValue() != null) {
         this.enumerator = new SpotifyVolumeCom.Com(pp.getValue());
      } else {
         throw new IllegalStateException("no audio device enumerator (0x" + Integer.toHexString(hr) + ")");
      }
   }

   boolean found() {
      return !this.volumes.isEmpty();
   }

   void scan() {
      this.releaseVolumes();
      PointerByReference pp = new PointerByReference();
      if (this.enumerator.call(3, 0, 1, pp) >= 0 && pp.getValue() != null) {
         SpotifyVolumeCom.Com devices = new SpotifyVolumeCom.Com(pp.getValue());

         try {
            IntByReference count = new IntByReference();
            if (devices.call(3, count) < 0) {
               return;
            }

            for (int d = 0; d < count.getValue(); d++) {
               PointerByReference pd = new PointerByReference();
               if (devices.call(4, d, pd) >= 0 && pd.getValue() != null) {
                  SpotifyVolumeCom.Com device = new SpotifyVolumeCom.Com(pd.getValue());

                  try {
                     this.scanDevice(device);
                  } finally {
                     device.release();
                  }
               }
            }
         } finally {
            devices.release();
         }
      }
   }

   private void scanDevice(SpotifyVolumeCom.Com device) {
      PointerByReference pm = new PointerByReference();
      if (device.call(3, IID_SESSION_MANAGER2, 7, null, pm) >= 0 && pm.getValue() != null) {
         SpotifyVolumeCom.Com manager = new SpotifyVolumeCom.Com(pm.getValue());

         try {
            PointerByReference pe = new PointerByReference();
            if (manager.call(5, pe) < 0 || pe.getValue() == null) {
               return;
            }

            SpotifyVolumeCom.Com sessions = new SpotifyVolumeCom.Com(pe.getValue());

            try {
               IntByReference n = new IntByReference();
               if (sessions.call(3, n) >= 0) {
                  for (int i = 0; i < n.getValue(); i++) {
                     PointerByReference pc = new PointerByReference();
                     if (sessions.call(4, i, pc) >= 0 && pc.getValue() != null) {
                        SpotifyVolumeCom.Com control = new SpotifyVolumeCom.Com(pc.getValue());

                        try {
                           IntByReference state = new IntByReference();
                           if ((control.call(3, state) < 0 || state.getValue() != 2) && isSpotify(control)) {
                              PointerByReference pv = new PointerByReference();
                              if (control.QueryInterface(new REFIID(IID_SIMPLE_VOLUME), pv).intValue() >= 0 && pv.getValue() != null) {
                                 this.volumes.add(new SpotifyVolumeCom.Com(pv.getValue()));
                              }
                           }
                        } finally {
                           control.release();
                        }
                     }
                  }

                  return;
               }
            } finally {
               sessions.release();
            }
         } finally {
            manager.release();
         }
      }
   }

   private static boolean isSpotify(SpotifyVolumeCom.Com control) {
      PointerByReference p2 = new PointerByReference();
      if (control.QueryInterface(new REFIID(IID_SESSION_CONTROL2), p2).intValue() >= 0 && p2.getValue() != null) {
         SpotifyVolumeCom.Com control2 = new SpotifyVolumeCom.Com(p2.getValue());

         try {
            PointerByReference id = new PointerByReference();
            if (control2.call(12, id) >= 0 && id.getValue() != null) {
               String s = id.getValue().getWideString(0L);
               Ole32.INSTANCE.CoTaskMemFree(id.getValue());
               if (s != null && s.toLowerCase(Locale.ROOT).contains("\\spotify.exe")) {
                  return true;
               }
            }

            IntByReference pid = new IntByReference();
            return control2.call(14, pid) != 0 || pid.getValue() <= 0
               ? false
               : ProcessHandle.of(pid.getValue()).flatMap(h -> h.info().command()).map(c -> c.toLowerCase(Locale.ROOT).endsWith("\\spotify.exe")).orElse(false);
         } finally {
            control2.release();
         }
      } else {
         return false;
      }
   }

   boolean set(float v) {
      boolean ok = !this.volumes.isEmpty();

      for (SpotifyVolumeCom.Com vol : this.volumes) {
         ok &= vol.call(3, v, null) >= 0;
      }

      return ok;
   }

   float read() {
      for (SpotifyVolumeCom.Com vol : this.volumes) {
         FloatByReference f = new FloatByReference();
         if (vol.call(4, f) >= 0) {
            return f.getValue();
         }
      }

      return -1.0F;
   }

   private void releaseVolumes() {
      for (SpotifyVolumeCom.Com vol : this.volumes) {
         vol.release();
      }

      this.volumes.clear();
   }

   @Override
   public void close() {
      this.releaseVolumes();
      if (this.enumerator != null) {
         this.enumerator.release();
      }

      this.enumerator = null;
      if (this.comReady) {
         Ole32.INSTANCE.CoUninitialize();
      }
   }

   private static final class Com extends Unknown {
      Com(Pointer p) {
         super(p);
      }

      int call(int vtable, Object... args) {
         Object[] all = new Object[args.length + 1];
         all[0] = this.getPointer();
         System.arraycopy(args, 0, all, 1, args.length);
         return this._invokeNativeInt(vtable, all);
      }

      void release() {
         try {
            this.Release();
         } catch (Throwable var2) {
         }
      }
   }
}
