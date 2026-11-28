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
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class gj {
   @NotNull
   public static final ki m;
   @Nullable
   private final sw u;
   @Nullable
   private final md p;
   @NotNull
   private final k0 V;
   @JvmField
   @NotNull
   private static final Lazy[] B;
   private static final long a = xf.a(-246717094082584666L, 6898630106646683216L, MethodHandles.lookup().lookupClass()).a(251300850672041L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public gj(long var1, @Nullable sw var3, @Nullable md var4, @NotNull k0 var5) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var5, a<"w">(5068, 6128171015508716859L ^ var1));
      super();
      this.u = var3;
      this.p = var4;
      this.V = var5;
   }

   @Nullable
   public final sw C() {
      return this.u;
   }

   @Nullable
   public final md L() {
      return this.p;
   }

   @NotNull
   public final k0 u() {
      return this.V;
   }

   @Nullable
   public final sw O() {
      return this.u;
   }

   @Nullable
   public final md K() {
      return this.p;
   }

   @NotNull
   public final k0 o() {
      return this.V;
   }

   @NotNull
   public final gj g(long var1, @Nullable sw var3, @Nullable md var4, @NotNull k0 var5) {
      var1 = a ^ var1;
      long i = var1 ^ 124856335920613L;
      Intrinsics.checkNotNullParameter(var5, a<"w">(18870, 8801536832620983881L ^ var1));
      return new gj(i, var3, var4, var5);
   }

   public static gj b(gj var0, long var1, sw var3, md var4, k0 var5, int var6, Object var7) {
      var1 = a ^ var1;
      long i = var1 ^ 88725885850873L;
      Module[] a_7 = xm.a<"m">(8099441442896329210L, var1);

      int j;
      label41: {
         label40: {
            try {
               j = var6 & 1;
               if (a_7 == null) {
                  break label41;
               }

               if (j == 0) {
                  break label40;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 8133382109461569167L, var1);
            }

            var3 = var0.u;
         }

         j = var6 & 2;
      }

      label32: {
         label31: {
            try {
               if (a_7 == null) {
                  break label32;
               }

               if (j == 0) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 8133382109461569167L, var1);
            }

            var4 = var0.p;
         }

         j = var6 & 4;
      }

      if (j != 0) {
         var5 = var0.V;
      }

      return var0.g(i, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 106201481429280L;
      k0 k0 = this.V;
      md md = this.p;
      sw sw = this.u;
      return a<"w">(30778, 6177132497108656961L ^ i) + sw + a<"w">(7326, 6340539997499459558L ^ i) + md + a<"w">(5176, 7047011185676816194L ^ i) + k0 + ")";
   }

   @Override
   public int hashCode() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/gj.txt]
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/gj.txt]
   }

   @JvmStatic
   public static final void U(gj var0, CompositeEncoder var1, SerialDescriptor var2) {
      Lazy[] alazy = B;
      var1.encodeNullableSerializableElement(var2, 0, (SerializationStrategy<? super sw>)alazy[0].getValue(), var0.u);
      var1.encodeNullableSerializableElement(var2, 1, (SerializationStrategy<? super md>)alazy[1].getValue(), var0.p);
      var1.encodeSerializableElement(var2, 2, po.B, var0.V);
   }

   public gj(int var1, byte var2, sw var3, md var4, int var5, int var6, k0 var7, SerializationConstructorMarker var8) {
      long i = ((long)var2 << 56 | (long)var5 << 32 >>> 8 | (long)var6 << 40 >>> 40) ^ a;
      if (b<"p">(4704, 3619249527554674039L ^ i) != (b<"p">(10562, 6361981647500031575L ^ i) & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, b<"p">(10562, 6361981647500031575L ^ i), vi.S.getDescriptor());
      }

      super();
      this.u = var3;
      this.p = var4;
      this.V = var7;
   }

   private static final KSerializer m() {
      return sw.Companion.a();
   }

   private static final KSerializer c() {
      return md.Companion.L();
   }

   public static final Lazy[] l() {
      return B;
   }

   static {
      long i1 = a ^ 138268253283447L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int k1 = 0;
      String s1 = "\u00e7\u001f\u008d\u00fd\u008a\u00de\u00a9\u00d2\u0092\u00f2\u0004\u00b0o:#\u00c8\u0010 \u00a0\u00bc+Z\u00f3J\u001c\u008d\u00ec\u00b1X\u00e5\u00da\u00ae\u00a8(\u009e\u0081\u00abz!\u00b45\u00c8\u0093\u00e8\u001cd??!\u0095y\u0091\u00a1\u00b9\u009c0\u0091\u0000\u00ea\u00e1L!v(\u00d2\u0014\u008c\u008a\u0089\u00d3\u00f8g\u0018\u0094";
      int l1 = "\u00e7\u001f\u008d\u00fd\u008a\u00de\u00a9\u00d2\u0092\u00f2\u0004\u00b0o:#\u00c8\u0010 \u00a0\u00bc+Z\u00f3J\u001c\u008d\u00ec\u00b1X\u00e5\u00da\u00ae\u00a8(\u009e\u0081\u00abz!\u00b45\u00c8\u0093\u00e8\u001cd??!\u0095y\u0091\u00a1\u00b9\u009c0\u0091\u0000\u00ea\u00e1L!v(\u00d2\u0014\u008c\u008a\u0089\u00d3\u00f8g\u0018\u0094"
         .length();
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
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[5];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "\u00994\u00d1p5.D*\u0093\u008c/}\u009c:IL";
                     int k = "\u00994\u00d1p5.D*\u0093\u008c/}\u009c:IL".length();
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
                                    f = new Integer[4];
                                    m = new ki(null);
                                    Lazy[] alazy = new Lazy[]{
                                       LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, gj::m), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, gj::c), null
                                    };
                                    B = alazy;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0003%w\u00ba\u00bf\u00b1\u00e2\u00b1\u00a9\u00c3\u0087t\u00ec\u008f:c";
                                 k = "\u0003%w\u00ba\u00bf\u00b1\u00e2\u00b1\u00a9\u00c3\u0087t\u00ec\u008f:c".length();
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
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00a2\u0092\u00a7\u00bbD\u009b\u0080\u00d8X\r\u00db\u00d2\u001b,\u0080\u00eb\u0010Om\u001e\u00c5\u0081\u00ad\u00f0\u00f9\u00f9\u0011\u00f2\u00c1\u00ba\u00c0\u009e&";
                  l1 = "\u00a2\u0092\u00a7\u00bbD\u009b\u0080\u00d8X\r\u00db\u00d2\u001b,\u0080\u00eb\u0010Om\u001e\u00c5\u0081\u00ad\u00f0\u00f9\u00f9\u0011\u00f2\u00c1\u00ba\u00c0\u009e&"
                     .length();
                  c0 = 16;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 30384;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/gj", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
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
         throw new RuntimeException("su/catlean/gj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 19458;
      if (f[i] == null) {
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
         long j = e[i];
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
            throw new RuntimeException("su/catlean/gj", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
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
         throw new RuntimeException("su/catlean/gj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
