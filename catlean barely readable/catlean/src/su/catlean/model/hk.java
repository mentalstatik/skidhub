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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.module.Module;
import su.catlean.net.su;

@Serializable
public final class hk {
   @NotNull
   public static final pn z;
   @NotNull
   private String J;
   @NotNull
   private String o;
   @NotNull
   private String S;
   private static Module[] O;
   private static final long a = xf.a(2266160099043767666L, 8124401879569718661L, MethodHandles.lookup().lookupClass()).a(123491285232552L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public hk(@NotNull String var1, @NotNull String var2, long var3, @NotNull String var5) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"b">(13630, 4934368327894816415L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"b">(6334, 3469826662560889627L ^ var3));
      Intrinsics.checkNotNullParameter(var5, a<"b">(19308, 646267960784890049L ^ var3));
      super();
      this.J = var1;
      this.o = var2;
      this.S = var5;
   }

   public hk(String var1, String var2, long var3, String var5, int var6, DefaultConstructorMarker var7) {
      var3 = a ^ var3;
      long i = var3 ^ 95784926317087L;
      if ((var6 & 1) != 0) {
         var1 = a<"b">(12039, 8498589698971053836L ^ var3);
      }

      if ((var6 & 2) != 0) {
         var2 = a<"b">(12039, 8498589698971053836L ^ var3);
      }

      if ((var6 & 4) != 0) {
         var5 = a<"b">(12039, 8498589698971053836L ^ var3);
      }

      this(var1, var2, i, var5);
   }

   @NotNull
   public final String d() {
      return this.J;
   }

   public final void a(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"b">(27443, 7988676742121160443L ^ var1));
      this.J = var3;
   }

   @NotNull
   public final String W() {
      return this.o;
   }

   public final void f(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"b">(28665, 8439098163958811233L ^ var2));
      this.o = var1;
   }

   @NotNull
   public final String L() {
      return this.S;
   }

   public final void K(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"b">(28665, 8439127861949082531L ^ var2));
      this.S = var1;
   }

   @NotNull
   public final String P(long param1, int param3, boolean param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/hk.txt]
   }

   public static String O(hk var0, int var1, boolean var2, int var3, Object var4, long var5) {
      var5 = a ^ var5;
      long i = var5 ^ 88420687363401L;
      Module[] a_7 = xm.a<"m">(2484210793212472293L, var5);

      int j;
      label37: {
         label36: {
            try {
               j = var3 & 1;
               if (a_7 == null) {
                  break label37;
               }

               if (j == 0) {
                  break label36;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 2570049004508056489L, var5);
            }

            var1 = b<"f">(20915, 597277298405759338L ^ var5);
         }

         j = var3 & 2;
      }

      label27: {
         try {
            if (a_7 == null) {
               break label27;
            }

            if (j == 0) {
               return var0.P(i, var1, (boolean)var2);
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 2570049004508056489L, var5);
         }

         j = 0;
      }

      var2 = j;
      return var0.P(i, var1, (boolean)var2);
   }

   @NotNull
   public final String H() {
      return this.J;
   }

   @NotNull
   public final String y() {
      return this.o;
   }

   @NotNull
   public final String q() {
      return this.S;
   }

   @NotNull
   public final hk J(int var1, @NotNull String var2, @NotNull String var3, short var4, @NotNull String var5, short var6) {
      long i = ((long)var1 << 32 | (long)var4 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      long j = i ^ 137659603425826L;
      Intrinsics.checkNotNullParameter(var2, a<"b">(3307, 3741646689809833183L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"b">(15234, 2631700814285745065L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"b">(16799, 6481001373955477935L ^ i));
      return new hk(var2, var3, j, var5);
   }

   public static hk Q(hk var0, String var1, String var2, String var3, int var4, Object var5, long var6) {
      var6 = a ^ var6;
      long i1 = var6 ^ 125949135100028L;
      int i = (int)((var6 ^ 125949135100028L) >>> 32);
      int j = (int)((var6 ^ 125949135100028L) << 32 >>> 48);
      int k = (int)(i1 << 48 >>> 48);
      Module[] a_7 = xm.a<"m">(5519404111056766212L, var6);

      int l;
      label41: {
         label40: {
            try {
               l = var4 & 1;
               if (a_7 == null) {
                  break label41;
               }

               if (l == 0) {
                  break label40;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 5569767146735330632L, var6);
            }

            var1 = var0.J;
         }

         l = var4 & 2;
      }

      label32: {
         label31: {
            try {
               if (a_7 == null) {
                  break label32;
               }

               if (l == 0) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 5569767146735330632L, var6);
            }

            var2 = var0.o;
         }

         l = var4 & 4;
      }

      if (l != 0) {
         var3 = var0.S;
      }

      return var0.J(i, var1, var2, (short)j, var3, (short)k);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 18754490907406L;
      String s = this.S;
      String s1 = this.o;
      String s2 = this.J;
      return a<"b">(30191, 8256480261593369349L ^ i) + s2 + a<"b">(17163, 7763738447196012005L ^ i) + s1 + a<"b">(1291, 6283618873370442738L ^ i) + s + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 80622286280161L;
      int j = this.J.hashCode();
      j = j * b<"f">(8166, 3883258243036956713L ^ i) + this.o.hashCode();
      return j * b<"f">(15376, 6499336957329075165L ^ i) + this.S.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/hk.txt]
   }

   @JvmStatic
   public static final void g(hk param0, CompositeEncoder param1, SerialDescriptor param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/hk.txt]
   }

   public hk(int param1, long param2, String param4, String param5, String param6, SerializationConstructorMarker param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/hk.txt]
   }

   public hk(char var1, char var2, int var3) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long j = i ^ 76221795366867L;
      this(null, null, j, null, b<"f">(28071, 5604877116355867663L ^ i), null);
   }

   static {
      long l1 = a ^ 136957058892879L;
      Module[] a_7 = new Module[5];
      xm.a<"m">(a_7, 3202844726193305826L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[18];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/hk/1.txt>";
      int k1 = 1751 /* encrypted table #0, raw/blobs/hk/0.txt */;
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
                     c = new String[18];
                     g = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "\u0089Y\u0082\u00e0\u0010\u0085\u00c6\u008b\t\u0090\u00bf\u00beQ\u0091A\r";
                     int k = "\u0089Y\u0082\u00e0\u0010\u0085\u00c6\u008b\t\u0090\u00bf\u00beQ\u0091A\r".length();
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
                                    z = new pn(null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0083]\u0080'\u00b3\u0084?\u00a6\u00cb\u0017\u009f\u00c4\u0083Kdb";
                                 k = "\u0083]\u0080'\u00b3\u0084?\u00a6\u00cb\u0017\u009f\u00c4\u0083Kdb".length();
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

                  s1 = "h\u00ce\u0092\u00d7\u000e@3\u0083\u00f3\u0012\u009c>\u00c7=\u00d1\u00e9\u00cf\u00ba:\u0007\u00a1Q\u00eb7m;\u00db\u001f\u00ed\u00af\u00e3\u00e4\u0018\u00d2'#\u0004\u00a5\u0085{\u00e1\u0013\u009d%\u009b;\u00f3K\u001d\u00e6\u00d0\u00b6KR\u00f5\u00cf\u00fd";
                  k1 = "h\u00ce\u0092\u00d7\u000e@3\u0083\u00f3\u0012\u009c>\u00c7=\u00d1\u00e9\u00cf\u00ba:\u0007\u00a1Q\u00eb7m;\u00db\u001f\u00ed\u00af\u00e3\u00e4\u0018\u00d2'#\u0004\u00a5\u0085{\u00e1\u0013\u009d%\u009b;\u00f3K\u001d\u00e6\u00d0\u00b6KR\u00f5\u00cf\u00fd"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void C(Module[] var0) {
      O = var0;
   }

   public static Module[] N() {
      return O;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 11347;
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
            throw new RuntimeException("su/catlean/hk", exception);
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
         throw new RuntimeException("su/catlean/hk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 11160;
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
            throw new RuntimeException("su/catlean/hk", exception);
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
         throw new RuntimeException("su/catlean/hk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
