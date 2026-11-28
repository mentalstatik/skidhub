package su.catlean.game;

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
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;

public final class z {
   @NotNull
   private String i;
   private int w;
   private int R;
   private int F;
   @Nullable
   private Identifier Y;
   private static String V;
   private static final long a = xf.a(3871767180448898809L, 2782195240727856508L, MethodHandles.lookup().lookupClass()).a(257526589021845L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public z(@NotNull String var1, long var2, int var4, int var5) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"b">(24436, 252807235901789718L ^ var2));
      super();
      this.i = var1;
      this.w = var4;
      this.R = var5;
      this.F = -1;
   }

   public z(long var1, String var3, int var4, int var5, int var6, DefaultConstructorMarker var7) {
      var1 = a ^ var1;
      long ix = var1 ^ 25957548963559L;
      if ((var6 & 2) != 0) {
         var4 = 0;
      }

      if ((var6 & 4) != 0) {
         var5 = 0;
      }

      this(var3, ix, var4, var5);
   }

   public final int J() {
      return this.w;
   }

   public final void x(int var1) {
      this.w = var1;
   }

   public final int P() {
      return this.R;
   }

   public final void f(int var1) {
      this.R = var1;
   }

   private final void c(byte param1, float param2, float param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/z.txt]
   }

   public final void N(
      @NotNull Matrix3x2f param1,
      double param2,
      double param4,
      float param6,
      float param7,
      @NotNull Color param8,
      @NotNull Color param9,
      long param10,
      float param12
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/z.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/z.txt]
   public static void K(
      z var0,
      Matrix3x2f var1,
      double var2,
      double var4,
      short var6,
      long var7,
      float var9,
      float var10,
      Color var11,
      Color var12,
      float var13,
      int var14,
      Object var15
   ) {
      long ix = ((long)var6 << 48 | var7 << 16 >>> 16) ^ a;
      long j = ix ^ 18853290188229L;
      String s = xm.a<"m">(5737288228465153655L, ix);

      int k;
      label99: {
         label98: {
            try {
               k = var14 & b<"d">(7955, 4837672916217829153L ^ ix);
               if (s != null) {
                  break label99;
               }

               if (k == 0) {
                  break label98;
               }
            } catch (NumberFormatException numberformatexception6) {
               throw xm.a<"m">(numberformatexception6, 5757965559239342399L, ix);
            }

            var9 = var0.w;
         }

         k = var14 & b<"d">(30514, 4352488747618533124L ^ ix);
      }

      String s1;
      label90: {
         label89: {
            label88: {
               try {
                  s1 = s;
                  if (var7 < 0L) {
                     break label90;
                  }

                  if (s != null) {
                     break label89;
                  }

                  if (k == 0) {
                     break label88;
                  }
               } catch (NumberFormatException numberformatexception5) {
                  throw xm.a<"m">(numberformatexception5, 5757965559239342399L, ix);
               }

               var10 = var0.R;
            }

            k = var14 & b<"d">(30866, 653433611058147494L ^ ix);
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, 5757965559239342399L, ix);
         }
      }

      label77: {
         label76: {
            label75: {
               try {
                  if (var7 < 0L) {
                     break label77;
                  }

                  if (s1 != null) {
                     break label76;
                  }

                  if (k == 0) {
                     break label75;
                  }
               } catch (NumberFormatException numberformatexception4) {
                  throw xm.a<"m">(numberformatexception4, 5757965559239342399L, ix);
               }

               Color color = Color.WHITE;
               Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"b">(22304, 4910754221071928775L ^ ix));
               var11 = color;
            }

            k = var14 & b<"d">(15566, 1215177281338029309L ^ ix);
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 5757965559239342399L, ix);
         }
      }

      label64: {
         label63: {
            try {
               if (s1 != null) {
                  break label64;
               }

               if (k == 0) {
                  break label63;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, 5757965559239342399L, ix);
            }

            var12 = var11;
         }

         k = var14 & b<"d">(30972, 8370291190395083L ^ ix);
      }

      if (k != 0) {
         var13 = 1.0F;
      }

      try {
         var0.N(var1, var2, var4, var9, var10, var11, var12, j, var13);
         if (var6 >= 0 && xm.a<"m">(5722128278363175282L, ix) == 0) {
            xm.a<"m">("u3D65", 5756681905155724124L, ix);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 5757965559239342399L, ix);
      }
   }

   private final void A(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/z.txt]
   }

   public static void N(String var0) {
      V = var0;
   }

   public static String I() {
      return V;
   }

   static {
      long l1 = a ^ 56973165640590L;
      xm.a<"m">(null, 5165255107830602513L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/z/1.txt>";
      int k1 = 765 /* encrypted table #0, raw/blobs/z/0.txt */;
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
                     b = astring;
                     c = new String[10];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int j = 0;
                     String s = "\u00ac\u0005\u00e4?\u0091r\u00bc\u00fc\u00e7:\u00c6\u0017z\rfa0&\u00e9;__s\u00d5\u00e3\u0010ir\u00b3\b\u00f6W";
                     int k = "\u00ac\u0005\u00e4?\u0091r\u00bc\u00fc\u00e7:\u00c6\u0017z\rfa0&\u00e9;__s\u00d5\u00e3\u0010ir\u00b3\b\u00f6W".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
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
                           long l = j2;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(l >>> 56),
                                 (byte)(l >>> 48),
                                 (byte)(l >>> 40),
                                 (byte)(l >>> 32),
                                 (byte)(l >>> 24),
                                 (byte)(l >>> 16),
                                 (byte)(l >>> 8),
                                 (byte)l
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
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[6];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "*\u00b5\u00e6\u00e5d\u00f5\u009d\u00b5X\u0089\u00e2\u00d0\u001b\u00a65H";
                                 k = "*\u00b5\u00e6\u00e5d\u00f5\u009d\u00b5X\u0089\u00e2\u00d0\u001b\u00a65H".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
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

                  s1 = "\u000e?}a\u00c5\u00afA\u000f\u00f5x\u00a2W\u00e9\u00d0nM\u00a4\u0085\u00be\u0012\u0001>\u0001\u0007\u00d7\u008b\u00f7\u00cbs5\u00cd(w\u001a\u00db]\u009b~Tl\u0018z\u00a1\u00b9\r\u00d5\"\u00e6\u00a7\u00aa\u00ce9\u00fd\u00b5\u00c4\u008f\u00cc\u00cc\u00cd:\u00abd\u00ad\u00c5\u0089";
                  k1 = "\u000e?}a\u00c5\u00afA\u000f\u00f5x\u00a2W\u00e9\u00d0nM\u00a4\u0085\u00be\u0012\u0001>\u0001\u0007\u00d7\u008b\u00f7\u00cbs5\u00cd(w\u001a\u00db]\u009b~Tl\u0018z\u00a1\u00b9\r\u00d5\"\u00e6\u00a7\u00aa\u00ce9\u00fd\u00b5\u00c4\u008f\u00cc\u00cc\u00cd:\u00abd\u00ad\u00c5\u0089"
                     .length();
                  c0 = '(';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5188;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/z", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/z" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18069;
      if (f[ix] == null) {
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
         long j = e[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/z", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[ix] = k;
      }

      return f[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/z" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
