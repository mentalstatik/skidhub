package su.catlean.model;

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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class v4 implements ze {
   @NotNull
   public static final vk U;
   @NotNull
   private String b;
   @NotNull
   private Keybind e;
   private boolean J;
   @NotNull
   private String F;
   private static String i;
   private static final long a = xf.a(4356969800031244467L, -4555562560034812481L, MethodHandles.lookup().lookupClass()).a(35278284237138L);
   private static final String[] c;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] j;
   private static final Map k;

   public v4(@NotNull String var1, @NotNull Keybind var2, long var3, boolean var5, @NotNull String var6) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"i">(3194, 7495947126511810466L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"i">(25341, 259453270286391587L ^ var3));
      Intrinsics.checkNotNullParameter(var6, a<"i">(17441, 8500482321890148338L ^ var3));
      super();
      this.b = var1;
      this.e = var2;
      this.J = var5;
      this.F = var6;
   }

   @NotNull
   @Override
   public String s() {
      return this.b;
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, a<"i">(18586, 8272629665633066939L ^ var2));
      this.b = var1;
   }

   @NotNull
   @Override
   public Keybind T() {
      return this.e;
   }

   @Override
   public void s(long var1, @NotNull Keybind var3) {
      Intrinsics.checkNotNullParameter(var3, a<"i">(161, 8487034151798192927L ^ var1));
      this.e = var3;
   }

   @Override
   public boolean B() {
      return this.J;
   }

   @Override
   public void v(boolean var1) {
      this.J = var1;
   }

   @NotNull
   public final String t() {
      return this.F;
   }

   public final void o(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"i">(161, 8487082183435391022L ^ var2));
      this.F = var1;
   }

   @NotNull
   public final String y() {
      return this.b;
   }

   @NotNull
   public final Keybind E() {
      return this.e;
   }

   public final boolean o() {
      return this.J;
   }

   @NotNull
   public final String k() {
      return this.F;
   }

   @NotNull
   public final v4 Q(long var1, @NotNull String var3, @NotNull Keybind var4, boolean var5, @NotNull String var6) {
      var1 = a ^ var1;
      long ix = var1 ^ 31965942364440L;
      Intrinsics.checkNotNullParameter(var3, a<"i">(10517, 6466895285455914470L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"i">(7194, 4497793694322340071L ^ var1));
      Intrinsics.checkNotNullParameter(var6, a<"i">(28251, 7781483536230662818L ^ var1));
      return new v4(var3, var4, ix, var5, var6);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/v4.txt]
   public static v4 Q(v4 var0, int var1, String var2, dd var3, boolean var4, String var5, int var6, Object var7, short var8, short var9) {
      long ix = ((long)var1 << 32 | (long)var8 << 48 >>> 32 | (long)var9 << 48 >>> 48) ^ a;
      long jx = ix ^ 71209502885961L;
      String[] astring = xm.a<"m">(7198462718336616804L, ix);

      int kx;
      label65: {
         label64: {
            try {
               kx = var6 & 1;
               if (astring == null) {
                  break label65;
               }

               if (kx == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, 7175947055473602328L, ix);
            }

            var2 = var0.b;
         }

         kx = var6 & 2;
      }

      String[] astring1;
      label56: {
         label55: {
            label54: {
               try {
                  astring1 = astring;
                  if (var9 >= 0) {
                     break label56;
                  }

                  if (astring == null) {
                     break label55;
                  }

                  if (kx == 0) {
                     break label54;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, 7175947055473602328L, ix);
               }

               var3 = var0.e;
            }

            kx = var6 & 4;
         }

         try {
            astring1 = astring;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 7175947055473602328L, ix);
         }
      }

      label43: {
         label42: {
            try {
               if (astring1 == null) {
                  break label43;
               }

               if (kx == 0) {
                  break label42;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 7175947055473602328L, ix);
            }

            var4 = var0.J;
         }

         kx = var6 & b<"r">(16561, 3486580958409074878L ^ ix);
      }

      if (kx != 0) {
         var5 = var0.F;
      }

      return var0.Q(jx, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 100088881170122L;
      String s = this.F;
      boolean flag = this.J;
      Keybind dd = this.e;
      String s1 = this.b;
      return a<"i">(28610, 8241860901267943215L ^ ix)
         + s1
         + a<"i">(21546, 61618278512465103L ^ ix)
         + dd
         + a<"i">(18654, 896015123444467765L ^ ix)
         + flag
         + a<"i">(27696, 6671932156505402583L ^ ix)
         + s
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 57199555326870L;
      int jx = this.b.hashCode();
      jx = jx * b<"r">(11609, 5446003660543998574L ^ ix) + this.e.hashCode();
      jx = jx * b<"r">(16018, 7051588282982967718L ^ ix) + Boolean.hashCode(this.J);
      return jx * b<"r">(16018, 7051588282982967718L ^ ix) + this.F.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/v4.txt]
   }

   @JvmStatic
   public static final void b(v4 var0, CompositeEncoder var1, SerialDescriptor var2) {
      var1.encodeStringElement(var2, 0, var0.s());
      var1.encodeSerializableElement(var2, 1, kf.f, var0.T());
      var1.encodeBooleanElement(var2, 2, var0.B());
      var1.encodeStringElement(var2, 3, var0.F);
   }

   public v4(int var1, long var2, String var4, dd var5, boolean var6, String var7, SerializationConstructorMarker var8) {
      var2 = a ^ var2;
      if (b<"r">(15733, 8869895069322782128L ^ var2) != (b<"r">(4251, 1418537460946831450L ^ var2) & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, b<"r">(4251, 1418537460946831450L ^ var2), zu.y.getDescriptor());
      }

      super();
      this.b = var4;
      this.e = var5;
      this.J = var6;
      this.F = var7;
   }

   static {
      long l1 = a ^ 75455246466773L;
      xm.a<"m">("TRMqb", -3328743937481502678L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[12];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/v4/1.txt>";
      int k1 = 910 /* encrypted table #0, raw/blobs/v4/0.txt */;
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
                     c = astring;
                     f = new String[12];
                     k = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int jx = 0;
                     String s = "{Jo\u00ed\u0019\u0013\u00d6\u000bDn\u00b5\u000f\u00baQ|Qt\u0004\u00f7] P\u00fb\u00f2";
                     int kx = "{Jo\u00ed\u0019\u0013\u00d6\u000bDn\u00b5\u000f\u00baQ|Qt\u0004\u00f7] P\u00fb\u00f2".length();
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
                                 if (b0 >= kx) {
                                    h = along;
                                    j = new Integer[5];
                                    U = new vk(null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "V\rU\u00820\u00a5\u00ea/R\u00dc\u0082\u00a2:&z\u00fe";
                                 kx = "V\rU\u00820\u00a5\u00ea/R\u00dc\u0082\u00a2:&z\u00fe".length();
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

                  s1 = "\u0093/q\u00a4\u008e\u00af\u0087U\u00e5\u0014\u00ce\u0004)\u008a\u00ac\u0001\u0010~\u00a1XT\u0015\u00f2\u00e5(y\u00e8\b4\u0001n\u00f4\u00f6";
                  k1 = "\u0093/q\u00a4\u008e\u00af\u0087U\u00e5\u0014\u00ce\u0004)\u008a\u00ac\u0001\u0010~\u00a1XT\u0015\u00f2\u00e5(y\u00e8\b4\u0001n\u00f4\u00f6"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void n(String var0) {
      i = var0;
   }

   public static String m() {
      return i;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10271;
      if (f[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/v4", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         f[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[ix];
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
         throw new RuntimeException("su/catlean/v4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 2714;
      if (j[ix] == null) {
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])k.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/v4", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = kx;
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/v4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
