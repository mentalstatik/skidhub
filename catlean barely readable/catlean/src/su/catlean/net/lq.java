package su.catlean.net;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class lq {
   @NotNull
   public static final lq z;
   private static final char a;
   private static final long b = xf.a(-1163785605977563157L, 5095955178789797369L, MethodHandles.lookup().lookupClass()).a(227548053750299L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   private lq() {
   }

   @NotNull
   public final String j(@NotNull Component var1, long var2) {
      var2 = b ^ var2;
      Intrinsics.checkNotNullParameter(var1, "t");
      StringBuilder stringbuilder = new StringBuilder();
      int[] aint = new int[]{b<"n">(18250, 5992723801835756306L ^ var2)};
      var1.visit(lq::W, Style.EMPTY);
      stringbuilder.append((char)b<"n">(19274, 1477967180532897539L ^ var2)).append((char)b<"n">(20712, 5854109756133428405L ^ var2));
      String s = stringbuilder.toString();
      Intrinsics.checkNotNullExpressionValue(s, a<"c">(32670, 1371909909505386388L ^ var2));
      return s;
   }

   private final String T(int var1, int var2, int var3, byte var4) {
      long i = ((long)var2 << 32 | (long)var3 << 40 >>> 32 | (long)var4 << 56 >>> 56) ^ b;
      long j = (i ^ 6485967625700L) >>> 8;
      int k = (int)((i ^ 6485967625700L) << 56 >>> 56);
      long k1 = i ^ 119869271755712L;
      int l = (int)((i ^ 119869271755712L) >>> 48);
      int i1 = (int)((i ^ 119869271755712L) << 16 >>> 32);
      int j1 = (int)(k1 << 48 >>> 48);
      boolean flag1 = xm.a<"m">(-171285584155273161L, i);
      Character character = this.N((char)l, var1, i1, j1);
      boolean flag = flag1;

      try {
         if (flag) {
            return "\u00a7" + character;
         }

         if (character == null) {
            return this.r(j, (byte)k, var1);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -198154201822438682L, i);
      }

      return "\u00a7" + character;
   }

   private final String r(long var1, byte var3, int var4) {
      long i = (var1 << 8 | (long)var3 << 56 >>> 56) ^ b;
      boolean flag = xm.a<"m">(-513855378717958794L, i);
      Locale locale = Locale.ROOT;
      String s1 = a<"c">(2294, 6767732119476251014L ^ i);
      Object[] aobject = new Object[]{var4 & b<"n">(11141, 7875942592539414202L ^ i)};
      String s2 = String.format(locale, s1, Arrays.copyOf(aobject, aobject.length));
      Intrinsics.checkNotNullExpressionValue(s2, a<"c">(17641, 3034437314092328348L ^ i));
      String s = s2;
      StringBuilder stringbuilder = new StringBuilder(b<"n">(13968, 1571569763236926396L ^ i));
      stringbuilder.append((char)b<"n">(19274, 1477994523065953915L ^ i)).append((char)b<"n">(10697, 1576106732823760100L ^ i));
      int j = 0;
      int k = s.length();

      label33:
      while (true) {
         if (j < k) {
            if (var1 < 0L) {
               return s;
            }

            char c0 = s.charAt(j);

            do {
               try {
                  stringbuilder1 = stringbuilder.append((char)b<"n">(19274, 1477994523065953915L ^ i)).append(c0);
                  if (flag) {
                     break label33;
                  }

                  j++;
                  if (!flag) {
                     continue label33;
                  }
               } catch (NumberFormatException numberformatexception) {
                  throw xm.a<"m">(numberformatexception, -576161513454215257L, i);
               }
            } while (var3 <= 0);
         }

         stringbuilder1 = stringbuilder;
         break;
      }

      s2 = stringbuilder1.toString();
      Intrinsics.checkNotNullExpressionValue(s2, a<"c">(4770, 4175470709145711569L ^ i));
      return s2;
   }

   @Nullable
   public final Character N(char var1, int var2, int var3, int var4) {
      long i = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ b;
      boolean flag = xm.a<"m">(-1226663952289592494L, i);

      try {
         int j = var2 & b<"n">(26284, 4433093073570698687L ^ i);
         if (flag) {
            return Character.valueOf((char)j);
         } else {
            switch (j) {
               case 0:
                  return Character.valueOf((char)b<"n">(22953, 8035438855543335594L ^ i));
               case 170:
                  return Character.valueOf((char)b<"n">(18605, 2764232833989786546L ^ i));
               case 43520:
                  return Character.valueOf((char)b<"n">(11597, 6698724036633615946L ^ i));
               case 43690:
                  return Character.valueOf((char)b<"n">(25115, 4694131923744231690L ^ i));
               case 5592405:
                  return Character.valueOf((char)b<"n">(11828, 4065084087710375200L ^ i));
               case 5592575:
                  return Character.valueOf((char)b<"n">(10448, 227179923480468430L ^ i));
               case 5635925:
                  return Character.valueOf((char)b<"n">(12609, 5763690129939481174L ^ i));
               case 5636095:
                  return Character.valueOf((char)b<"n">(26813, 7505338935142751149L ^ i));
               case 11141120:
                  return Character.valueOf((char)b<"n">(422, 8751720115890713252L ^ i));
               case 11141290:
                  return Character.valueOf((char)b<"n">(16203, 5026631332985687121L ^ i));
               case 11184810:
                  return Character.valueOf((char)b<"n">(6694, 5371064327850387775L ^ i));
               case 16733525:
                  return Character.valueOf((char)b<"n">(13917, 1203396610076165464L ^ i));
               case 16733695:
                  return Character.valueOf((char)b<"n">(3737, 3710280758934011275L ^ i));
               case 16755200:
                  return Character.valueOf((char)b<"n">(16035, 1403607016635747775L ^ i));
               case 16777045:
                  return Character.valueOf((char)b<"n">(1187, 1684496609375877027L ^ i));
               case 16777215:
                  return Character.valueOf((char)b<"n">(32181, 965755754888859299L ^ i));
               default:
                  return null;
            }
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1286489331479328381L, i);
      }
   }

   private static final Optional W(int[] param0, StringBuilder param1, Style param2, String param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lq.txt]
   }

   static {
      long i1 = b ^ 90444594129610L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int k1 = 0;
      String s1 = "f\u0012\u00de\u0012\u00dd\u00cd\u00cfW\u00d1\u0019\"5P\u000f\u00ff\u00af\u0010\u00e3\u00b8Y\u0017\u000b\u00bcuUn\u00ce(\\\u0002{*\u00fa\u0018\u00de\u001d\f\u00df\u00c0\u007f0\u00e5\u00a1)\u00ef,\u00b3\u0012\u00d7I\u00aa2\u00ee\u00fa\u00d2\u008a\u00a4\u00ab\u0018\u00f8\u00a6\u00ca\u001eeb\u00df\u0091F\u00b4O\u00c1 \u00fb\u00a7\u001c\u00f3\u00fe\u00f3\u00c2\u00b09A\u00ce";
      int l1 = "f\u0012\u00de\u0012\u00dd\u00cd\u00cfW\u00d1\u0019\"5P\u000f\u00ff\u00af\u0010\u00e3\u00b8Y\u0017\u000b\u00bcuUn\u00ce(\\\u0002{*\u00fa\u0018\u00de\u001d\f\u00df\u00c0\u007f0\u00e5\u00a1)\u00ef,\u00b3\u0012\u00d7I\u00aa2\u00ee\u00fa\u00d2\u008a\u00a4\u00ab\u0018\u00f8\u00a6\u00ca\u001eeb\u00df\u0091F\u00b4O\u00c1 \u00fb\u00a7\u001c\u00f3\u00fe\u00f3\u00c2\u00b09A\u00ce"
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
                     c = astring;
                     d = new String[6];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[26];
                     int j = 0;
                     String s = "<encrypted string table #1 — raw/blobs/lq/1.txt>";
                     int k = 778 /* encrypted table #0, raw/blobs/lq/0.txt */;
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
                                    f = along;
                                    g = new Integer[26];
                                    a = (char)b<"n">(13158, i1 ^ 1423071418042015179L);
                                    z = new lq();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0007\u00c2j0n\u00db6-OZ4\u0096\b\u00d5\u00f0\u00b8";
                                 k = "\u0007\u00c2j0n\u00db6-OZ4\u0096\b\u00d5\u00f0\u00b8".length();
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

                  s1 = "\u00a4\u00e8J\u00ea\u0015L\u00dc\u00bd\u00fcYb\u00a7a\u00fb{\u0014,\u00c6\u0016\u0010:z\u00b9\u00bc s_\u001c\u0014\u00ba\u00ee\u0097\u00b3\u009e\u00ac+\u00ed\u001d\u00cc\u00fd\u00de^H\u00bb{\u0012\u00f7R5@\u0004In\u00faZ\u00ddX";
                  l1 = "\u00a4\u00e8J\u00ea\u0015L\u00dc\u00bd\u00fcYb\u00a7a\u00fb{\u0014,\u00c6\u0016\u0010:z\u00b9\u00bc s_\u001c\u0014\u00ba\u00ee\u0097\u00b3\u009e\u00ac+\u00ed\u001d\u00cc\u00fd\u00de^H\u00bb{\u0012\u00f7R5@\u0004In\u00faZ\u00ddX"
                     .length();
                  c0 = 24;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 22673;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/lq", exception);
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
         throw new RuntimeException("su/catlean/lq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 7380;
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
         long j = f[i];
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
            throw new RuntimeException("su/catlean/lq", exception);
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
         throw new RuntimeException("su/catlean/lq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
