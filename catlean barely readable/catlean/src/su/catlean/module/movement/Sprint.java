package su.catlean.module.movement;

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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.SendPacket;
import su.catlean.module.Module;

public final class Sprint extends Module {
   @NotNull
   public static final Sprint d;
   static final KProperty[] n;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final IntSetting Z;
   private static final long a = xf.a(3374577345992165567L, 3287826716389819973L, MethodHandles.lookup().lookupClass()).a(26359013616396L);
   private static final String[] c;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map o;

   private Sprint(char var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 127227293892739L;
      super(b<"q">(29698, 3109582182422074166L ^ ix), SubCategories.s(), null, jx, 4, null);
   }

   private final boolean G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 121101138207808L;
      return (Boolean)j.p(this, ix, n[0]);
   }

   private final void T(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 91179326866589L;
      j.E(this, ix, n[0], var3);
   }

   private final int a(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 117848528486238L;
      return ((Number)Z.p(this, ix, n[1])).intValue();
   }

   private final void t(long var1, int var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 127892779932558L;
      Z.E(this, ix, n[1], var3);
   }

   @Flow
   private final void t(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Sprint.txt]
   }

   private final boolean h(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Sprint.txt]
   }

   static {
      long l1 = a ^ 107141126311678L;
      long j4 = l1 ^ 73207597428221L;
      int i2 = (int)((l1 ^ 73207597428221L) >>> 48);
      int j2 = (int)((l1 ^ 73207597428221L) << 16 >>> 32);
      int k2 = (int)(j4 << 48 >>> 48);
      long l2 = l1 ^ 110256919232093L;
      long i3 = l1 ^ 108983022375557L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j1 = 0;
      String s1 = "\u00c8\u00b6\u00b6\t\u00b1\u00c2\u0012Zg9\u00c2^\u0080<\u0087\u00f0\u00a3L\u00c1\u00fcz\u0083\u00db>}\u008e\u009eX\u0084#\u0087}|\u008e\u00e8p\u009f\u00f3\u001d\u00b9\u00102\u0099g\u00f7\u0085\u0001\u00b9\u00abf\u00c8\u00f1\r5C\u00f8O\u0018C\u0093\u00f7\u00b5\u0082\u0003a\u0080\u001f)\u0011` \u001c\u00aa\u00be\u001bb\u00d4\u001e\u00e3\u009b\u00b8\u00f3\u0010\u001f\u00b2\u001f[\u0099\u0007V8\u00ee(\u00a5\u00be\"\u0097\u0092\u0097\u0010\u009b\u00b2\u0013d\u00a9\u00f7\u00bd&\u00d5\u00ac\u00f6z+\u0093V\u00b6";
      int k1 = "\u00c8\u00b6\u00b6\t\u00b1\u00c2\u0012Zg9\u00c2^\u0080<\u0087\u00f0\u00a3L\u00c1\u00fcz\u0083\u00db>}\u008e\u009eX\u0084#\u0087}|\u008e\u00e8p\u009f\u00f3\u001d\u00b9\u00102\u0099g\u00f7\u0085\u0001\u00b9\u00abf\u00c8\u00f1\r5C\u00f8O\u0018C\u0093\u00f7\u00b5\u0082\u0003a\u0080\u001f)\u0011` \u001c\u00aa\u00be\u001bb\u00d4\u001e\u00e3\u009b\u00b8\u00f3\u0010\u001f\u00b2\u001f[\u0099\u0007V8\u00ee(\u00a5\u00be\"\u0097\u0092\u0097\u0010\u009b\u00b2\u0013d\u00a9\u00f7\u00bd&\u00d5\u00ac\u00f6z+\u0093V\u00b6"
         .length();
      char c0 = '(';
      int j3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     c = astring;
                     e = new String[7];
                     o = new HashMap(13);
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
                     String s = "\u00bd\u00f9\u00d6>\u00e6\u00cdyI\u0002\u009f\r!\u00a9O\u0080\u0084";
                     int k = "\u00bd\u00f9\u00d6>\u00e6\u00cdyI\u0002\u009f\r!\u00a9O\u0080\u0084".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int k3 = jx++;
                        long l3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = l3;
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
                           long i4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[k3] = i4;
                                 if (b0 >= k) {
                                    h = along;
                                    i = new Integer[4];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          Sprint.class, b<"q">(17878, 7286956471398432000L ^ l1), b<"q">(12350, 3014528286182410476L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          Sprint.class, b<"q">(10218, 2025478865586528057L ^ l1), b<"q">(12894, 7908576711644646027L ^ l1), 0
                                       )
                                    };
                                    n = akproperty;
                                    d = new Sprint((char)i2, j2, (short)k2);
                                    j = SettingFactory.r(d, b<"q">(31411, 2043095143366935140L ^ l1), true, null, null, c<"m">(22634, 308372010013342794L ^ l1), i3, null);
                                    Z = SettingFactory.i(
                                       d,
                                       l2,
                                       b<"q">(17798, 1211766670879522130L ^ l1),
                                       c<"m">(20969, 5082896406368892363L ^ l1),
                                       new IntRange(0, c<"m">(20969, 5082896406368892363L ^ l1)),
                                       null,
                                       null,
                                       c<"m">(19680, 8246134537668176065L ^ l1),
                                       null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = i4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\t\u00c1&\u0091\u00dd\u00c1\u0018\u00ef-\u00020\u0082\u00ecv\u009c)";
                                 k = "\t\u00c1&\u0091\u00dd\u00c1\u0018\u00ef-\u00020\u0082\u00ecv\u009c)".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = jx++;
                           l3 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label54;
                  }

                  s1 = "\u0006}k\u00fe\u00f6u\u00f5c\u00cf\\\\Y\u00cd\u0088K\u00b2\u0090\u0082\u00cd\u00e7}\u000e\u0015\u00df\u0018\u00d3\u00c6\u00bf26B\u0095\u00b9l\u00ba%\u00d8JW\u001a\u0018\u008a\u00b7\u00efe\u0080\u00f9\u00026";
                  k1 = "\u0006}k\u00fe\u00f6u\u00f5c\u00cf\\\\Y\u00cd\u0088K\u00b2\u0090\u0082\u00cd\u00e7}\u000e\u0015\u00df\u0018\u00d3\u00c6\u00bf26B\u0095\u00b9l\u00ba%\u00d8JW\u001a\u0018\u008a\u00b7\u00efe\u0080\u00f9\u00026"
                     .length();
                  c0 = 24;
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            b1 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1073;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ju", exception);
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
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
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
         throw new RuntimeException("su/catlean/ju" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22727;
      if (i[ix] == null) {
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
         Object[] aobject = (Object[])o.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ju", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/ju" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
