package su.catlean.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;

public final class KeybindSetting extends Setting {
   @NotNull
   private final Json L;
   private static String q;
   private static final long b = xf.a(-1091177015547726403L, 6578870576020774382L, MethodHandles.lookup().lookupClass()).a(244895040412766L);
   private static final String[] f;
   private static final String[] g;
   private static final Map k = new HashMap(13);
   private static final long m;

   public KeybindSetting(@NotNull String var1, @NotNull Keybind var2, @NotNull Function0 var3, long var4) {
      var4 = b ^ var4;
      long i = var4 ^ 13028209392781L;
      Intrinsics.checkNotNullParameter(var1, b<"f">(23028, 6694835711736621811L ^ var4));
      Intrinsics.checkNotNullParameter(var2, b<"f">(14567, 2288243143729466338L ^ var4));
      Intrinsics.checkNotNullParameter(var3, b<"f">(7941, 2993083924052339719L ^ var4));
      super(var1, var2, null, null, var3, i, (int)m, null);
      this.L = JsonKt.Json$default(null, KeybindSetting::B, 1, null);
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, b<"f">(30254, 5905695190657276224L ^ var2));
      Json json = this.L;
      boolean flag = false;
      json.getSerializersModule();
      this.f(json.decodeFromString(Keybind.C.o(), var1));
   }

   @NotNull
   @Override
   public String toString() {
      Json json = this.L;
      Object object = this.v();
      boolean flag = false;
      json.getSerializersModule();
      return json.encodeToString(Keybind.C.o(), object);
   }

   private static final boolean g() {
      return true;
   }

   private static final Unit B(JsonBuilder var0) {
      long i = b ^ 106902233152753L;
      Intrinsics.checkNotNullParameter(var0, b<"f">(5664, 8241017659740180386L ^ i));
      var0.setIgnoreUnknownKeys(true);
      var0.setEncodeDefaults(true);
      return Unit.INSTANCE;
   }

   public static void n(String var0) {
      q = var0;
   }

   public static String N() {
      return q;
   }

   static {
      long j1 = b ^ 128614714068525L;
      xm.a<"m">("xsklx", 6391479721573871863L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int kx = 1; kx < 8; kx++) {
         abyte2[kx] = (byte)(j1 << kx * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int l = 0;
      String s = "\u00df\u00fd\u00b8\u00d8[\u009a>\u008c\u009e\u009dM\u00b5n\u0094n\u007f\u0010\u00e3\u00e4\u0013\u008c@\u00f7\u0088\u000b\u0099\u00f6\u0090\u00c9z\u00e1\u0083\u00ab\u0018)\u0086}\u00eb\u0012\u00d5)\u0082\u009f\u00841\u008e#\u0011ZS\u0014{R\u00d1\u00d7\u00e0g\u00f4";
      int i1 = "\u00df\u00fd\u00b8\u00d8[\u009a>\u008c\u009e\u009dM\u00b5n\u0094n\u007f\u0010\u00e3\u00e4\u0013\u008c@\u00f7\u0088\u000b\u0099\u00f6\u0090\u00c9z\u00e1\u0083\u00ab\u0018)\u0086}\u00eb\u0012\u00d5)\u0082\u009f\u00841\u008e#\u0011ZS\u0014{R\u00d1\u00d7\u00e0g\u00f4"
         .length();
      char c0 = 16;
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     f = astring;
                     g = new String[5];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -693518401316354175L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     m = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((k1 += c0) < i1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u00b5\u00c6/8qn\u00e5\u007f\u001d>Z\u0007\u00c9|$\bs\u00aas\u00a5\u00deY\u009c\u0006d%\u00b8\u00e7FJ\u007f\u00c7\u0010n\u00f4M|\u00c9U\u00f3\u0095fF\u00b1'\u000bQ\u00ee\u00da";
                  i1 = "\u00b5\u00c6/8qn\u00e5\u007f\u001d>Z\u0007\u00c9|$\bs\u00aas\u00a5\u00deY\u009c\u0006d%\u00b8\u00e7FJ\u007f\u00c7\u0010n\u00f4M|\u00c9U\u00f3\u0095fF\u00b1'\u000bQ\u00ee\u00da"
                     .length();
                  c0 = ' ';
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   private static String b(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 12855;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])k.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/hj", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = f[i].getBytes("ISO-8859-1");
         g[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/hj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
