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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Vector2Setting extends Setting {
   private static final long b = xf.a(-1371278832044342919L, -1064710794561908087L, MethodHandles.lookup().lookupClass()).a(125342675748323L);
   private static final String[] f;
   private static final String[] g;
   private static final Map k = new HashMap(13);
   private static final long m;

   public Vector2Setting(@NotNull String var1, @NotNull i4 var2, long var3, @Nullable Condition var5, @NotNull Function0 var6) {
      var3 = b ^ var3;
      long i = var3 ^ 137022691305611L;
      Intrinsics.checkNotNullParameter(var1, b<"z">(26147, 8983813177230417698L ^ var3));
      Intrinsics.checkNotNullParameter(var2, b<"z">(20833, 2424463513466595425L ^ var3));
      Intrinsics.checkNotNullParameter(var6, b<"z">(8944, 8484119617691294706L ^ var3));
      super(var1, var2, null, var5, var6, i, 4, null);
   }

   public Vector2Setting(String var1, i4 var2, nl var3, long var4, Function0 var6, int var7, DefaultConstructorMarker var8) {
      var4 = b ^ var4;
      long i = var4 ^ 94831230888475L;
      if ((var7 & 4) != 0) {
         var3 = null;
      }

      if ((var7 & (int)m) != 0) {
         var6 = Vector2Setting::Q;
      }

      this(var1, var2, i, var3, var6);
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, b<"z">(16384, 7093835414925177197L ^ var2));
      Json json = Setting.J.W();
      boolean flag = false;
      json.getSerializersModule();
      this.f(json.decodeFromString(i4.T.h(), var1));
   }

   @NotNull
   @Override
   public String toString() {
      Json json = Setting.J.W();
      Object object = this.v();
      boolean flag = false;
      json.getSerializersModule();
      return json.encodeToString(i4.T.h(), object);
   }

   private static final boolean Q() {
      return true;
   }

   static {
      long kx = b ^ 16109373586763L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(kx >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(kx << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int i1 = 0;
      String s = "\u0004\u000b\u0091\u00bfs\u00d8#Lb\u0004\u00a0O\u00a8w\u0017\u00fc\u00ba3#Y:\u009e\u00f0<\u00eb\u00c0DlW\u00a3\u0019*\u0010\u00d5\u008d\u000e\u008b(\u00db\u0013\u00c3\u00a9U\u0096a\b\u00e2Mu";
      int j1 = "\u0004\u000b\u0091\u00bfs\u00d8#Lb\u0004\u00a0O\u00a8w\u0017\u00fc\u00ba3#Y:\u009e\u00f0<\u00eb\u00c0DlW\u00a3\u0019*\u0010\u00d5\u008d\u000e\u008b(\u00db\u0013\u00c3\u00a9U\u0096a\b\u00e2Mu"
         .length();
      char c0 = ' ';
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
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     f = astring;
                     g = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(kx >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(kx << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -4878843147198019459L;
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
                  astring[i1++] = s2;
                  if ((k1 += c0) < j1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\\\u00c6M\u00db\u00910\u00b2\u00b7\u001f\u00f3&\u00ee7\u00dejm\u0010\u00a5\u0090\u00c5|\u0093\u00a2\u00f8\u00fd)\u0002\u0000\u00e8\u0090g\u008a5";
                  j1 = "\\\u00c6M\u00db\u00910\u00b2\u00b7\u001f\u00f3&\u00ee7\u00dejm\u0010\u00a5\u0090\u00c5|\u0093\u00a2\u00f8\u00fd)\u0002\u0000\u00e8\u0090g\u008a5"
                     .length();
                  c0 = 16;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27703;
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
            throw new RuntimeException("su/catlean/ho", exception);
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
         throw new RuntimeException("su/catlean/ho" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
