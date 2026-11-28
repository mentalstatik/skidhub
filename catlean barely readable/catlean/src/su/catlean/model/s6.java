package su.catlean.model;

import java.awt.Font;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.render.k4;

public final class s6 {
   public static k4 A;
   public static k4 O;
   public static k4 y;
   public static k4 e;
   public static k4 M;
   public static k4 X;
   public static k4 C;
   public static k4 a;
   public static k4 L;
   public static k4 W;
   @NotNull
   private static final List R;
   private static int[] m;
   private static final long b = xf.a(-3920917363988410471L, 112122194129157967L, MethodHandles.lookup().lookupClass()).a(193978859052915L);
   private static final String[] c;
   private static final String[] d;
   private static final Map f = new HashMap(13);

   @NotNull
   public static final k4 i(long var0) {
      var0 = b ^ var0;

      try {
         if (A != null) {
            return A;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2526850611227054756L, var0);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"e">(6404, 176598649981164592L ^ var0));
      return null;
   }

   public static final void H(@NotNull k4 var0, long var1) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var0, a<"e">(10182, 8477198484246028035L ^ var1));
      A = var0;
   }

   @NotNull
   public static final k4 v(long var0) {
      var0 = b ^ var0;

      try {
         if (O != null) {
            return O;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1219567201846092126L, var0);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"e">(26223, 6190519948731445078L ^ var0));
      return null;
   }

   public static final void P(@NotNull k4 var0, int var1, int var2, int var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var0, a<"e">(10182, 8477307483972211702L ^ i));
      O = var0;
   }

   @NotNull
   public static final k4 x(long var0) {
      var0 = b ^ var0;

      try {
         if (y != null) {
            return y;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3047305054491630585L, var0);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"e">(16220, 2988512833093989179L ^ var0));
      return null;
   }

   public static final void V(long var0, @NotNull k4 var2) {
      var0 = b ^ var0;
      Intrinsics.checkNotNullParameter(var2, a<"e">(10182, 8477208362915151187L ^ var0));
      y = var2;
   }

   @NotNull
   public static final k4 w(long var0) {
      var0 = b ^ var0;

      try {
         if (e != null) {
            return e;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1633132162732123929L, var0);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"e">(15638, 7801645852737686933L ^ var0));
      return null;
   }

   public static final void I(long var0, @NotNull k4 var2) {
      var0 = b ^ var0;
      Intrinsics.checkNotNullParameter(var2, a<"e">(10182, 8477292135153520636L ^ var0));
      e = var2;
   }

   @NotNull
   public static final k4 j(long var0) {
      var0 = b ^ var0;

      try {
         if (M != null) {
            return M;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3431750294316899859L, var0);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"e">(19068, 3115237761077675004L ^ var0));
      return null;
   }

   public static final void f(long var0, @NotNull k4 var2) {
      var0 = b ^ var0;
      Intrinsics.checkNotNullParameter(var2, a<"e">(10182, 8477289605045947723L ^ var0));
      M = var2;
   }

   @NotNull
   public static final k4 n(int var0, short var1, short var2) {
      long i = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ b;

      try {
         if (X != null) {
            return X;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8616033785627903521L, i);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"e">(21249, 8464074325609595553L ^ i));
      return null;
   }

   public static final void M(@NotNull k4 var0, char var1, int var2, char var3) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var0, a<"e">(10182, 8477243020087916297L ^ i));
      X = var0;
   }

   @NotNull
   public static final k4 u(long var0) {
      var0 = b ^ var0;

      try {
         if (C != null) {
            return C;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4743138962719551586L, var0);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"e">(14670, 1262859009714396846L ^ var0));
      return null;
   }

   public static final void B(@NotNull k4 var0, long var1) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var0, a<"e">(10182, 8477301257104267984L ^ var1));
      C = var0;
   }

   @NotNull
   public static final k4 T(long var0) {
      var0 = b ^ var0;

      try {
         if (a != null) {
            return a;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 6713459268274465944L, var0);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"e">(2314, 7959591870951247352L ^ var0));
      return null;
   }

   public static final void u(short var0, int var1, @NotNull k4 var2, short var3) {
      long i = ((long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var2, a<"e">(10182, 8477306312930655269L ^ i));
      a = var2;
   }

   @NotNull
   public static final k4 m(long var0) {
      var0 = b ^ var0;

      try {
         if (L != null) {
            return L;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8706599566591101287L, var0);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"e">(27512, 6393452350206965120L ^ var0));
      return null;
   }

   public static final void Y(int var0, char var1, @NotNull k4 var2, char var3) {
      long i = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var2, a<"e">(24130, 2761382216152099416L ^ i));
      L = var2;
   }

   @NotNull
   public static final k4 F(long var0) {
      var0 = b ^ var0;

      try {
         if (W != null) {
            return W;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1554000297564759074L, var0);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"e">(16854, 5866558650120850842L ^ var0));
      return null;
   }

   public static final void y(int var0, @NotNull k4 var1, int var2, byte var3) {
      long i = ((long)var0 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ b;
      Intrinsics.checkNotNullParameter(var1, a<"e">(10182, 8477185376358658114L ^ i));
      W = var1;
   }

   @NotNull
   public static final List E() {
      return R;
   }

   @NotNull
   public static final Font X(float var0, int var1, char var2, short var3, @NotNull String var4) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var4, a<"e">(16010, 5096381440844243421L ^ i));
      Font font = Font.createFont(
            0,
            Objects.requireNonNull(
               CatLean.class.getClassLoader().getResourceAsStream(a<"e">(25827, 7080494130769296312L ^ i) + var4 + a<"e">(16107, 3698010667682210232L ^ i))
            )
         )
         .deriveFont(0, var0);
      Intrinsics.checkNotNullExpressionValue(font, a<"e">(29800, 7691952388354960178L ^ i));
      return font;
   }

   @NotNull
   public static final k4 H(float var0, @NotNull String var1, int var2, int var3, byte var4) {
      long i = ((long)var2 << 32 | (long)var3 << 40 >>> 32 | (long)var4 << 56 >>> 56) ^ b;
      long j1 = i ^ 112616710117691L;
      int j = (int)((i ^ 112616710117691L) >>> 32);
      int k = (int)((i ^ 112616710117691L) << 32 >>> 48);
      int l = (int)(j1 << 48 >>> 48);
      long i1 = i ^ 101343574562833L;
      Intrinsics.checkNotNullParameter(var1, a<"e">(4767, 696329951512988860L ^ i));
      k4 k4 = new k4(X(var0, j, (char)k, (short)l, var1), i1, X(var0, j, (char)k, (short)l, a<"e">(9399, 3064534145714600606L ^ i)), var0);
      R.add(k4);
      return k4;
   }

   static {
      long l = b ^ 75838698458723L;
      xm.a<"m">(null, 1721933033623692256L, l);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[18];
      int j = 0;
      String s = "<encrypted string table #1 — raw/blobs/s6/1.txt>";
      int k = 1226 /* encrypted table #0, raw/blobs/s6/0.txt */;
      char c0 = 16;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     c = astring;
                     d = new String[18];
                     R = new ArrayList();
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u00c9d\u009c\u0000\u0086\u00ac\u00d8dKl\f\u00a9\u00e1!}\u0086\u0010r[\u00ad\u00a0t\u00c3\u00a6\u00044?'\u00f5\u0007\u0087W5";
                  k = "\u00c9d\u009c\u0000\u0086\u00ac\u00d8dKl\f\u00a9\u00e1!}\u0086\u0010r[\u00ad\u00a0t\u00c3\u00a6\u00044?'\u00f5\u0007\u0087W5".length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void r(int[] var0) {
      m = var0;
   }

   public static int[] k() {
      return m;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 6274;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/s6", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/s6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
