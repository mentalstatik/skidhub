package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class dh {
   @NotNull
   public static final e L;
   @Nullable
   private final String A;
   @Nullable
   private final String T;
   @NotNull
   private final oh M;
   @Nullable
   private final z6 W;
   @Nullable
   private final List U;
   @JvmField
   @NotNull
   private static final Lazy[] K;
   private static final long a = xf.a(2293376671039548859L, 2296644436384147723L, MethodHandles.lookup().lookupClass()).a(106480883094024L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public dh(long var1, @Nullable String var3, @Nullable String var4, @NotNull oh var5, @Nullable z6 var6, @Nullable List var7) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var5, a<"p">(215, 51266305632286885L ^ var1));
      super();
      this.A = var3;
      this.T = var4;
      this.M = var5;
      this.W = var6;
      this.U = var7;
   }

   @Nullable
   public final String z() {
      return this.A;
   }

   @Nullable
   public final String v() {
      return this.T;
   }

   @NotNull
   public final oh h() {
      return this.M;
   }

   @Nullable
   public final z6 b() {
      return this.W;
   }

   @Nullable
   public final List g() {
      return this.U;
   }

   @Nullable
   public final String W() {
      return this.A;
   }

   @Nullable
   public final String B() {
      return this.T;
   }

   @NotNull
   public final oh y() {
      return this.M;
   }

   @Nullable
   public final z6 n() {
      return this.W;
   }

   @Nullable
   public final List u() {
      return this.U;
   }

   @NotNull
   public final dh O(@Nullable String var1, @Nullable String var2, @NotNull oh var3, long var4, @Nullable z6 var6, @Nullable List var7) {
      var4 = a ^ var4;
      long i = var4 ^ 75560610101137L;
      Intrinsics.checkNotNullParameter(var3, a<"p">(7996, 6702312017592766740L ^ var4));
      return new dh(i, var1, var2, var3, var6, var7);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/dh.txt]
   public static dh o(dh var0, String var1, String var2, oh var3, z6 var4, List var5, int var6, Object var7, long var8) {
      var8 = a ^ var8;
      long i = var8 ^ 95561453093293L;
      int j = xm.a<"m">(8518295375119031709L, var8);

      int k;
      label89: {
         label88: {
            try {
               k = var6 & 1;
               if (j == 0) {
                  break label89;
               }

               if (k == 0) {
                  break label88;
               }
            } catch (NumberFormatException numberformatexception5) {
               throw xm.a<"m">(numberformatexception5, 8580418088040963134L, var8);
            }

            var1 = var0.A;
         }

         k = var6 & 2;
      }

      int l;
      label80: {
         label79: {
            label78: {
               try {
                  l = j;
                  if (var8 <= 0L) {
                     break label80;
                  }

                  if (j == 0) {
                     break label79;
                  }

                  if (k == 0) {
                     break label78;
                  }
               } catch (NumberFormatException numberformatexception4) {
                  throw xm.a<"m">(numberformatexception4, 8580418088040963134L, var8);
               }

               var2 = var0.T;
            }

            k = var6 & 4;
         }

         try {
            l = j;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 8580418088040963134L, var8);
         }
      }

      label67: {
         label66: {
            label65: {
               try {
                  if (var8 <= 0L) {
                     break label67;
                  }

                  if (l == 0) {
                     break label66;
                  }

                  if (k == 0) {
                     break label65;
                  }
               } catch (NumberFormatException numberformatexception3) {
                  throw xm.a<"m">(numberformatexception3, 8580418088040963134L, var8);
               }

               var3 = var0.M;
            }

            k = var6 & b<"s">(27768, 5619513218683490042L ^ var8);
         }

         try {
            l = j;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 8580418088040963134L, var8);
         }
      }

      label54: {
         label53: {
            try {
               if (l == 0) {
                  break label54;
               }

               if (k == 0) {
                  break label53;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, 8580418088040963134L, var8);
            }

            var4 = var0.W;
         }

         k = var6 & b<"s">(7475, 2914657792569098163L ^ var8);
      }

      if (k != 0) {
         var5 = var0.U;
      }

      return var0.O(var1, var2, var3, i, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 96826813817474L;
      List list = this.U;
      z6 z6 = this.W;
      oh oh = this.M;
      String s = this.T;
      String s1 = this.A;
      return a<"p">(23352, 9026097231417901505L ^ i)
         + s1
         + a<"p">(10225, 691839555806887181L ^ i)
         + s
         + a<"p">(19816, 2138965659350636438L ^ i)
         + oh
         + a<"p">(1198, 5715314885011856977L ^ i)
         + z6
         + a<"p">(21044, 6521122185675737292L ^ i)
         + list
         + ")";
   }

   @Override
   public int hashCode() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dh.txt]
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dh.txt]
   }

   @JvmStatic
   public static final void G(dh var0, CompositeEncoder var1, SerialDescriptor var2) {
      Lazy[] alazy = K;
      var1.encodeNullableSerializableElement(var2, 0, StringSerializer.INSTANCE, var0.A);
      var1.encodeNullableSerializableElement(var2, 1, StringSerializer.INSTANCE, var0.T);
      var1.encodeSerializableElement(var2, 2, kd.o, var0.M);
      var1.encodeNullableSerializableElement(var2, 3, _6.U, var0.W);
      var1.encodeNullableSerializableElement(var2, 4, (SerializationStrategy<? super List>)alazy[4].getValue(), var0.U);
   }

   public dh(int var1, String var2, String var3, oh var4, z6 var5, List var6, SerializationConstructorMarker var7, long var8) {
      var8 = a ^ var8;
      if (b<"s">(28441, 752489123935878218L ^ var8) != (b<"s">(14620, 1105720533992155725L ^ var8) & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, b<"s">(14620, 1105720533992155725L ^ var8), ft.U.getDescriptor());
      }

      super();
      this.A = var2;
      this.T = var3;
      this.M = var4;
      this.W = var5;
      this.U = var6;
   }

   private static final KSerializer q() {
      return new ArrayListSerializer(kt.a);
   }

   public static final Lazy[] N() {
      return K;
   }

   static {
      long i1 = a ^ 47488929351926L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/dh/1.txt>";
      int l1 = 669 /* encrypted table #0, raw/blobs/dh/0.txt */;
      char c0 = ' ';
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
                     c = new String[7];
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
                     String s = "\u009b@\u0080\u008ew\u00a54\u00ab\u009cw\"`\u00b3\u00dc\u00f6I";
                     int k = "\u009b@\u0080\u008ew\u00a54\u00ab\u009cw\"`\u00b3\u00dc\u00f6I".length();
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
                                    L = new e(null);
                                    Lazy[] alazy = new Lazy[]{null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, dh::q)};
                                    K = alazy;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "Y\u00ea\u00d4W\u00eb\u00a9\u009e\u00a1_\u0085\u008b*\u00cb\u00b7\u0098.";
                                 k = "Y\u00ea\u00d4W\u00eb\u00a9\u009e\u00a1_\u0085\u008b*\u00cb\u00b7\u0098.".length();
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

                  s1 = "\u00aa\u00cc\u00b9\u00b1:\u00fcD\u009f\u00d6$Y\u001f\u00c7x\u0018:\u00be\u0099\u0083\u0098\u00ea\u00e5\u00e8]\u00a2\u00b5s\u0001\u00f1\u00c5[^\u0018\r\u00d5/o2\u008a\u00de\u0082\u009d\u007f\u00da;\u009eC\u00a8\u00e7U\u00e7dm\u009e\u00ec\u00ad|";
                  l1 = "\u00aa\u00cc\u00b9\u00b1:\u00fcD\u009f\u00d6$Y\u001f\u00c7x\u0018:\u00be\u0099\u0083\u0098\u00ea\u00e5\u00e8]\u00a2\u00b5s\u0001\u00f1\u00c5[^\u0018\r\u00d5/o2\u008a\u00de\u0082\u009d\u007f\u00da;\u009eC\u00a8\u00e7U\u00e7dm\u009e\u00ec\u00ad|"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 31154;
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
            throw new RuntimeException("su/catlean/dh", exception);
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
         throw new RuntimeException("su/catlean/dh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 21885;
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
            throw new RuntimeException("su/catlean/dh", exception);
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
         throw new RuntimeException("su/catlean/dh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
