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
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class z6 {
   @NotNull
   public static final tk f;
   @Nullable
   private final String W;
   @Nullable
   private final String B;
   @Nullable
   private final String Y;
   @Nullable
   private final String O;
   private static final long a = xf.a(-7237893326708293733L, 3606292176299982934L, MethodHandles.lookup().lookupClass()).a(253792734826153L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] g;
   private static final Map h;

   public z6(@Nullable String var1, @Nullable String var2, @Nullable String var3, @Nullable String var4) {
      this.W = var1;
      this.B = var2;
      this.Y = var3;
      this.O = var4;
   }

   @Nullable
   public final String a() {
      return this.W;
   }

   @Nullable
   public final String q() {
      return this.B;
   }

   @Nullable
   public final String u() {
      return this.Y;
   }

   @Nullable
   public final String J() {
      return this.O;
   }

   @Nullable
   public final String A() {
      return this.W;
   }

   @Nullable
   public final String U() {
      return this.B;
   }

   @Nullable
   public final String N() {
      return this.Y;
   }

   @Nullable
   public final String x() {
      return this.O;
   }

   @NotNull
   public final z6 a(@Nullable String var1, @Nullable String var2, @Nullable String var3, @Nullable String var4) {
      return new z6(var1, var2, var3, var4);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/z6.txt]
   public static z6 p(z6 var0, String var1, String var2, String var3, String var4, int var5, Object var6, long var7) {
      var7 = a ^ var7;
      int i = xm.a<"m">(4437789649830658032L, var7);

      int j;
      label65: {
         label64: {
            try {
               j = var5 & 1;
               if (i != 0) {
                  break label65;
               }

               if (j == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, 4399224134859094002L, var7);
            }

            var1 = var0.W;
         }

         j = var5 & 2;
      }

      int k;
      label56: {
         label55: {
            label54: {
               try {
                  k = i;
                  if (var7 <= 0L) {
                     break label56;
                  }

                  if (i != 0) {
                     break label55;
                  }

                  if (j == 0) {
                     break label54;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, 4399224134859094002L, var7);
               }

               var2 = var0.B;
            }

            j = var5 & 4;
         }

         try {
            k = i;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 4399224134859094002L, var7);
         }
      }

      label43: {
         label42: {
            try {
               if (k != 0) {
                  break label43;
               }

               if (j == 0) {
                  break label42;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 4399224134859094002L, var7);
            }

            var3 = var0.Y;
         }

         j = var5 & b<"w">(30662, 607555281086979541L ^ var7);
      }

      if (j != 0) {
         var4 = var0.O;
      }

      return var0.a(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 125740844296009L;
      String s = this.O;
      String s1 = this.Y;
      String s2 = this.B;
      String s3 = this.W;
      return a<"i">(28023, 6001917450115211055L ^ i)
         + s3
         + a<"i">(9019, 2426231070012248416L ^ i)
         + s2
         + a<"i">(32396, 6732004824752704725L ^ i)
         + s1
         + a<"i">(29117, 5648712243115181031L ^ i)
         + s
         + ")";
   }

   @Override
   public int hashCode() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/z6.txt]
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/z6.txt]
   }

   @JvmStatic
   public static final void B(z6 var0, CompositeEncoder var1, SerialDescriptor var2) {
      var1.encodeNullableSerializableElement(var2, 0, StringSerializer.INSTANCE, var0.W);
      var1.encodeNullableSerializableElement(var2, 1, StringSerializer.INSTANCE, var0.B);
      var1.encodeNullableSerializableElement(var2, 2, StringSerializer.INSTANCE, var0.Y);
      var1.encodeNullableSerializableElement(var2, 3, StringSerializer.INSTANCE, var0.O);
   }

   public z6(int var1, String var2, String var3, long var4, String var6, String var7, SerializationConstructorMarker var8) {
      var4 = a ^ var4;
      if (b<"w">(10822, 3532536932101011452L ^ var4) != (b<"w">(4398, 1646564501333052565L ^ var4) & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, b<"w">(4398, 1646564501333052565L ^ var4), _6.U.getDescriptor());
      }

      super();
      this.W = var2;
      this.B = var3;
      this.Y = var6;
      this.O = var7;
   }

   static {
      long i1 = a ^ 62505383880243L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int k1 = 0;
      String s1 = "\u00c1\u00b2\u00a7\u0007_\u0003\u009a\u00dbi\u009aPXR \u0013\u00ba\u00ea\u0096z\u00a9)\u00cd\u009e\u00fd0\u00e2b\u00b2\u00b5\u00929rD\u000b\u00c02\u0001\u00c56\u00bat\u00e5\u00a0\u0007\u008c\u00fa\u00b6\u00b2b\u0092\u00c8\u00f7`\u00be\u0097\bgn\u0014{4\u00b0.\u00f3\u00ed\u00e5p,.j&o\u00d0";
      int l1 = "\u00c1\u00b2\u00a7\u0007_\u0003\u009a\u00dbi\u009aPXR \u0013\u00ba\u00ea\u0096z\u00a9)\u00cd\u009e\u00fd0\u00e2b\u00b2\u00b5\u00929rD\u000b\u00c02\u0001\u00c56\u00bat\u00e5\u00a0\u0007\u008c\u00fa\u00b6\u00b2b\u0092\u00c8\u00f7`\u00be\u0097\bgn\u0014{4\u00b0.\u00f3\u00ed\u00e5p,.j&o\u00d0"
         .length();
      char c0 = 24;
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
                     c = new String[4];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int j = 0;
                     String s = "\u00b5\u0018\u00a34\u00f1\u00b2\u008f\u00f0\u00e1\u00dd5\u0001\u00ba\u00f3\u00ac\u00c6\u00cf\u00d8\u001d\u0095\u00c1\u00bd\u00e6\u0019";
                     int k = "\u00b5\u0018\u00a34\u00f1\u00b2\u008f\u00f0\u00e1\u00dd5\u0001\u00ba\u00f3\u00ac\u00c6\u00cf\u00d8\u001d\u0095\u00c1\u00bd\u00e6\u0019"
                        .length();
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
                                    g = new Integer[5];
                                    f = new tk(null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\\S4\u008c\u00ed\u00ec\u008cN\u0005\u00caf\u00f5Z_\u00852";
                                 k = "\\S4\u008c\u00ed\u00ec\u008cN\u0005\u00caf\u00f5Z_\u00852".length();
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

                  s1 = "\u00c4>d\u0005\u00cf\u00ba\u0091Y#q]\u00ce\u0093G9\u0095\u00d5\u0012\u0006\u0090\u00f2En\u00c1\u00e4\u00d6\u00e4zD\u00b4\u00c4z\u0018?7\r\u00e6R\u00c6ew0\u009e\u00f1\u00dc\u0091\u009c\u00e7M\u0005\u00acg\u00db\u00b0\u00bc\u0089\u00d9";
                  l1 = "\u00c4>d\u0005\u00cf\u00ba\u0091Y#q]\u00ce\u0093G9\u0095\u00d5\u0012\u0006\u0090\u00f2En\u00c1\u00e4\u00d6\u00e4zD\u00b4\u00c4z\u0018?7\r\u00e6R\u00c6ew0\u009e\u00f1\u00dc\u0091\u009c\u00e7M\u0005\u00acg\u00db\u00b0\u00bc\u0089\u00d9"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 17696;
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
            throw new RuntimeException("su/catlean/z6", exception);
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
         throw new RuntimeException("su/catlean/z6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 22125;
      if (g[i] == null) {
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
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/z6", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/z6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
