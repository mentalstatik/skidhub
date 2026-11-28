package su.catlean.render;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;
import su.catlean.model.t;

public final class cx {
   @NotNull
   private v0 c;
   @NotNull
   private Vec3 H;
   private float y;
   private float f;
   private int S;
   @NotNull
   private Vec3 a;
   @NotNull
   private Color Z;
   private float R;
   private float Q;
   private boolean x;
   private final int G;
   @NotNull
   private Vec3 b;
   private float i;
   private float d;
   private int O;
   private static int[] h;
   private static final long e = xf.a(-409681717535800809L, 268891902077506535L, MethodHandles.lookup().lookupClass()).a(117449780376835L);
   private static final String[] g;
   private static final String[] j;
   private static final Map k = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   public cx(
      @NotNull v0 var1,
      @NotNull Vec3 var2,
      float var3,
      float var4,
      int var5,
      @NotNull Vec3 var6,
      @NotNull Color var7,
      float var8,
      long var9,
      float var11,
      boolean var12
   ) {
      var9 = e ^ var9;
      long lx = var9 ^ 63689783847821L;
      int ix = (int)((var9 ^ 63689783847821L) >>> 48);
      int jx = (int)((var9 ^ 63689783847821L) << 16 >>> 32);
      int kx = (int)(lx << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"q">(21346, 5517214364342145068L ^ var9));
      Intrinsics.checkNotNullParameter(var2, a<"q">(21678, 3985045298335537149L ^ var9));
      Intrinsics.checkNotNullParameter(var6, a<"q">(11900, 7429975174460583225L ^ var9));
      Intrinsics.checkNotNullParameter(var7, a<"q">(4264, 8729992798679634917L ^ var9));
      super();
      this.c = var1;
      this.H = var2;
      this.y = var3;
      this.f = var4;
      this.S = var5;
      this.a = var6;
      this.Z = var7;
      this.R = var8;
      this.Q = var11;
      this.x = var12;
      this.G = this.S;
      this.b = this.H;
      this.O = sp.p(new IntRange(0, 3), false, (char)ix, jx, (short)kx, 2, null);
   }

   public cx(
      v0 var1,
      Vec3 var2,
      float var3,
      float var4,
      int var5,
      Vec3 var6,
      Color var7,
      float var8,
      float var9,
      boolean var10,
      long var11,
      int var13,
      DefaultConstructorMarker var14
   ) {
      var11 = e ^ var11;
      long ix = var11 ^ 4986201324718L;
      if ((var13 & b<"r">(18093, 1351439479269283597L ^ var11)) != 0) {
         Color color = Color.BLACK;
         Intrinsics.checkNotNullExpressionValue(Color.BLACK, a<"q">(9339, 7757198771802199154L ^ var11));
         var7 = color;
      }

      if ((var13 & b<"r">(1511, 2732377693309113413L ^ var11)) != 0) {
         var8 = 0.03F;
      }

      if ((var13 & b<"r">(11835, 7185336214791700376L ^ var11)) != 0) {
         var9 = 0.99F;
      }

      if ((var13 & b<"r">(29947, 3661593848355775834L ^ var11)) != 0) {
         var10 = true;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, ix, var9, var10);
   }

   @NotNull
   public final v0 K() {
      return this.c;
   }

   public final void M(char var1, @NotNull v0 var2, int var3, short var4) {
      long ix = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ e;
      Intrinsics.checkNotNullParameter(var2, a<"q">(22286, 847570623618819263L ^ ix));
      this.c = var2;
   }

   @NotNull
   public final Vec3 v() {
      return this.H;
   }

   public final void g(@NotNull Vec3 var1, long var2) {
      var2 = e ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"q">(22286, 847590687839963479L ^ var2));
      this.H = var1;
   }

   public final float x() {
      return this.f;
   }

   public final void k(float var1) {
      this.f = var1;
   }

   @NotNull
   public final Vec3 G() {
      return this.a;
   }

   public final void O(int var1, char var2, int var3, @NotNull Vec3 var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ e;
      Intrinsics.checkNotNullParameter(var4, a<"q">(291, 9151666889010661840L ^ ix));
      this.a = var4;
   }

   @NotNull
   public final Color O() {
      return this.Z;
   }

   public final void f(long var1, @NotNull Color var3) {
      var1 = e ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"q">(22286, 847568849452543528L ^ var1));
      this.Z = var3;
   }

   public final boolean w(byte param1, int param2, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cx.txt]
   }

   public final void w(long param1, @NotNull PoseStack param3, @NotNull Quaternionfc param4, @NotNull wg param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cx.txt]
   }

   public static void I(int[] var0) {
      h = var0;
   }

   public static int[] h() {
      return h;
   }

   static {
      long l1 = e ^ 108742333999290L;
      xm.a<"m">(null, -1828745212690150445L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[17];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/cx/1.txt>";
      int k1 = 1431 /* encrypted table #0, raw/blobs/cx/0.txt */;
      char c0 = 16;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     g = astring;
                     j = new String[17];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int jx = 0;
                     String s = "\u009d\u00c0\u00df*<\u00df\u00e5\u0090\u00d1\u00f7\u00d4\u00fe\u0011ZN.";
                     int kx = "\u009d\u00c0\u00df*<\u00df\u00e5\u0090\u00d1\u00f7\u00d4\u00fe\u0011ZN.".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = jx++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long lx = j2;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(lx >>> 56),
                                 (byte)(lx >>> 48),
                                 (byte)(lx >>> 40),
                                 (byte)(lx >>> 32),
                                 (byte)(lx >>> 24),
                                 (byte)(lx >>> 16),
                                 (byte)(lx >>> 8),
                                 (byte)lx
                              }
                           );
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= kx) {
                                    l = along;
                                    m = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "'8\u00f1\u00c0\u000b\u00f4\u009b\u00ec\u009c\u00ff7\u00bb~\u00cc\u0096{";
                                 kx = "'8\u00f1\u00c0\u000b\u00f4\u009b\u00ec\u009c\u00ff7\u00bb~\u00cc\u0096{".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = jx++;
                           j2 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "W\u00b1\u00d8~\u00cd\u0093\u00cfR\f\u00b8(\u00d2\u00faO\u00b0\u0017\u00a0\u0088\u00e6\u0095\u0098@t~\u0094\u00d7\u00bb'G}\u00e0\u00de\u0010E\u00f5\u008aM\u001a\u00c7<\u00b1<\u00c7b\u00a7\u00ad\u00a6\u00d8R";
                  k1 = "W\u00b1\u00d8~\u00cd\u0093\u00cfR\f\u00b8(\u00d2\u00faO\u00b0\u0017\u00a0\u0088\u00e6\u0095\u0098@t~\u0094\u00d7\u00bb'G}\u00e0\u00de\u0010E\u00f5\u008aM\u001a\u00c7<\u00b1<\u00c7b\u00a7\u00ad\u00a6\u00d8R"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int lx;
         if ((lx = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 21478;
      if (j[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])k.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/cx", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = g[ix].getBytes("ISO-8859-1");
         j[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return j[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(ix, jx);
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
         throw new RuntimeException("su/catlean/cx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12874;
      if (m[ix] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long jx = l[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/cx", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         m[ix] = kx;
      }

      return m[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/cx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
