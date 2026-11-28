package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.config.ng;
import su.catlean.game.z;
import su.catlean.model.ch;
import su.catlean.net.su;

public final class c8 {
   @NotNull
   public static final c8 x;
   private static float H;
   private static float B;
   private static float w;
   private static float b;
   @Nullable
   private static ng z;
   @Nullable
   private static ng p;
   @NotNull
   private static List O;
   private static float r;
   @NotNull
   private static String i;
   private static boolean o;
   private static boolean A;
   @NotNull
   private static final ch Q;
   @NotNull
   private static final ch W;
   @NotNull
   private static final ch D;
   @NotNull
   private static final z M;
   @NotNull
   private static final z h;
   private static String[] f;
   private static final long a = xf.a(-6535685526282228638L, -5359155246624717125L, MethodHandles.lookup().lookupClass()).a(128618811774182L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] j;
   private static final Map k;
   private static final long[] l;
   private static final Long[] m;
   private static final Map n;

   private c8() {
   }

   public final float U() {
      return H;
   }

   public final void W(float var1) {
      H = var1;
   }

   public final float n() {
      return B;
   }

   public final void t(float var1) {
      B = var1;
   }

   @NotNull
   public final z h() {
      return h;
   }

   public final void Y(@NotNull GuiGraphicsExtractor param1, int param2, long param3, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/c8.txt]
   }

   public final void h(double param1, double param3, int param5, long param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/c8.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/c8.txt]
   public final void t(double var1, double var3, int var5, long var6) {
      var6 = a ^ var6;
      String[] astring1 = xm.a<"m">(-3387498263142589451L, var6);
      Iterable iterable = O;
      boolean flag = false;
      Iterator iterator = iterable.iterator();
      String[] astring = astring1;

      label38:
      while (iterator.hasNext()) {
         Object object = iterator.next();
         f5 f5 = (f5)object;
         boolean flag1 = false;

         try {
            f5.C();
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -3388086696372283924L, var6);
         }

         do {
            try {
               astring1 = astring;
               if (var6 > 0L) {
                  if (astring == null) {
                     return;
                  }

                  astring1 = astring;
               }

               if (astring1 != null) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -3388086696372283924L, var6);
            }
         } while (var6 <= 0L);

         return;
      }
   }

   public final void Q(int param1, int param2, short param3, int param4, short param5, int param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/c8.txt]
   }

   private final void T(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 68975506762716L;
      long jx = var1 ^ 64303697783095L;
      String[] astring = xm.a<"m">(-2809898090878856695L, var1);

      boolean flag1;
      label22: {
         label21: {
            try {
               flag1 = StringsKt.isBlank(i);
               if (astring == null) {
                  break label22;
               }

               if (!flag1) {
                  break label21;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -2808251875235931120L, var1);
            }

            flag1 = false;
            break label22;
         }

         zo zo = zo.p;
         boolean flag = false;
         long kx = 7458003552568257362L ^ var1;
         un.W.h().F(ix).add(new ng(i, zo.U(), zo.P(), zo.h(), zo.T(), zo.b(), zo.k(), zo.Y(), zo.r(), zo.G(), zo.e(), zo.l(), jx, zo.I()));
         o = false;
         i = a<"o">(3409, kx);
         return;
      }

      o = flag1;
      i = a<"o">(18854, 921851361522151342L ^ var1);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/c8.txt]
   public final void V(int var1, char var2, int var3, char var4) {
      long ix = ((long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 98553705252989L;
      Iterable iterable = O;
      String[] astring1 = xm.a<"m">(2444171815016917731L, ix);
      boolean flag = false;
      String[] astring = astring1;

      label45:
      for (Object object : iterable) {
         f5 f5 = (f5)object;
         boolean flag1 = false;

         try {
            f5.B(var2, jx);
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 2444706991406851322L, ix);
         }

         while (true) {
            try {
               if (var4 < 0 || astring == null) {
                  break label45;
               }

               if (astring != null) {
                  break;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, 2444706991406851322L, ix);
            }

            if (var3 > 0) {
               break label45;
            }
         }
      }

      try {
         if (var1 > 0 && o) {
            i = i + var2;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2444706991406851322L, ix);
      }
   }

   public final boolean Q(short param1, double param2, double param4, int param6, double param7, short param9) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/c8.txt]
   }

   static {
      long l2 = a ^ 30818128544471L;
      long i3 = l2 ^ 14298918441936L;
      long j3 = l2 ^ 377795078075L;
      long k3 = l2 ^ 118901826890532L;
      String[] astring1 = new String[5];
      xm.a<"m">(astring1, 5061201000180624151L, l2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[12];
      int j2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/c8/1.txt>";
      int k2 = 1061 /* encrypted table #0, raw/blobs/c8/0.txt */;
      char c0 = 16;
      int l3 = -1;

      label72:
      while (true) {
         String s3 = s2.substring(++l3, l3 + c0);
         int l4 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = a(abyte4).intern();
            switch (l4) {
               case 0:
                  astring[j2++] = s4;
                  if ((l3 += c0) >= k2) {
                     c = astring;
                     d = new String[12];
                     k = new HashMap(13);
                     Cipher cipher1;
                     Cipher cipher4 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher4.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[16];
                     int j1 = 0;
                     String s1 = "\u00e8\u00fe@\u009a4\u00d0\u0000I=/m!\u00ac_{\u00b4\u0016Q\u008a\u00c2\u00a8\u00ac/\u0090tz\u0002\u0007Q\u0014\u009c\u00bf\u00c6\u0088q\u000b<C+/)\u00cd\u00eaL\u009b\u00bb\u00e7p\u00bd\u00c1\u00c9\u0098\u00a4\u009a\u0018&T\u00c1\t\"\u00bd\u00a6\u00ef\u009e\u00b6,\u008b\u009a\u00de\u00c0\u00e5\u00de\u000f\u00ee\u00cc(\u0083\u00fa\u00be\u00c0Wcp)\u008e\u00e61\u00cf\u00bd\u008c\u00f2\u00e4\u009f\u00da\u00e6]\ts\u001f\u008f?>\"\u009b7\u00fb\u0000\u00dd\u00bc\u00f3\u0016+";
                     int k1 = "\u00e8\u00fe@\u009a4\u00d0\u0000I=/m!\u00ac_{\u00b4\u0016Q\u008a\u00c2\u00a8\u00ac/\u0090tz\u0002\u0007Q\u0014\u009c\u00bf\u00c6\u0088q\u000b<C+/)\u00cd\u00eaL\u009b\u00bb\u00e7p\u00bd\u00c1\u00c9\u0098\u00a4\u009a\u0018&T\u00c1\t\"\u00bd\u00a6\u00ef\u009e\u00b6,\u008b\u009a\u00de\u00c0\u00e5\u00de\u000f\u00ee\u00cc(\u0083\u00fa\u00be\u00c0Wcp)\u008e\u00e61\u00cf\u00bd\u008c\u00f2\u00e4\u009f\u00da\u00e6]\ts\u001f\u008f?>\"\u009b7\u00fb\u0000\u00dd\u00bc\u00f3\u0016+"
                        .length();
                     byte b1 = 0;

                     label54:
                     while (true) {
                        l4 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(l4, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        l4 = j1++;
                        long j4 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = j4;
                           byte[] abyte3 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(l1 >>> 56),
                                 (byte)(l1 >>> 48),
                                 (byte)(l1 >>> 40),
                                 (byte)(l1 >>> 32),
                                 (byte)(l1 >>> 24),
                                 (byte)(l1 >>> 16),
                                 (byte)(l1 >>> 8),
                                 (byte)l1
                              }
                           );
                           long k4 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[l4] = k4;
                                 if (b1 >= k1) {
                                    g = along1;
                                    j = new Integer[16];
                                    n = new HashMap(13);
                                    Cipher cipher;
                                    Cipher cipher5 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(l2 << ix * 8 >>> 56);
                                    }

                                    cipher5.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[3];
                                    int jx = 0;
                                    String s = "N\u00b0\u00dc\u00ab\u00fd\u00c7\u00dc\u00c5\u00b8\nf\r\u0000c\u00b0\u0011\u00a5\u009a\u00bcB Y8:";
                                    int kx = "N\u00b0\u00dc\u00ab\u00fd\u00c7\u00dc\u00c5\u00b8\nf\r\u0000c\u00b0\u0011\u00a5\u009a\u00bcB Y8:".length();
                                    byte b0 = 0;

                                    do {
                                       int i4 = b0;
                                       b0 += 8;
                                       byte[] abyte = s.substring(i4, b0).getBytes("ISO-8859-1");
                                       i4 = jx++;
                                       long lx = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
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
                                       k4 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[i4] = k4;
                                    } while (b0 < kx);

                                    l = along;
                                    m = new Long[3];
                                    x = new c8();
                                    H = 120.0F;
                                    B = 270.0F;
                                    w = lz.B(i3).getWindow().getGuiScaledWidth() - H - 5.0F;
                                    b = lz.B(i3).getWindow().getGuiScaledHeight() / 2.0F - B / 2.0F;
                                    O = new ArrayList();
                                    i = a<"o">(3409, 7458098622110119025L ^ l2);
                                    Q = new ch(k3, yr.OUT_QUINT, c<"m">(7278, 3336800390432905196L ^ l2));
                                    W = new ch(k3, yr.OUT_QUINT, c<"m">(9931, 3043586147213503818L ^ l2));
                                    D = new ch(k3, yr.OUT_QUINT, c<"m">(9931, 3043586147213503818L ^ l2));
                                    M = new z(
                                       a<"o">(29471, 2214407482182191669L ^ l2),
                                       j3,
                                       b<"o">(883, 8303598407229618764L ^ l2),
                                       b<"o">(883, 8303598407229618764L ^ l2)
                                    );
                                    h = new z(
                                       a<"o">(8614, 8953277244212615298L ^ l2),
                                       j3,
                                       b<"o">(883, 8303598407229618764L ^ l2),
                                       b<"o">(883, 8303598407229618764L ^ l2)
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along2[l4] = k4;
                                 if (b1 < k1) {
                                    continue label54;
                                 }

                                 s1 = "Bl\u00fb1rq1\u00d8`\u00f6J\r@$\u00caN";
                                 k1 = "Bl\u00fb1rq1\u00d8`\u00f6J\r@$\u00caN".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           l4 = j1++;
                           j4 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(l3);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((l3 += c0) < k2) {
                     c0 = s2.charAt(l3);
                     continue label72;
                  }

                  s2 = "dLg\u008c\u0098\u00070\u00c7\u00e74\u0002\u00cc\b\u00f39\u00c1\u00f6mzj\u00ce\u00cc\nj1\u00dcC\u00cap\u000e\u00af\u008b \u0095\u00cb/2\u00e9\u0095\u001b\u00d2T\u00ea\u00d7\u00e5\u00fa\u0004\u001f\u00a7c\u008ax\u00fc\u001a*\u00fd\u00f0\u00b0\u00bb\u0091]\u00fd\u00b5}\u00bc";
                  k2 = "dLg\u008c\u0098\u00070\u00c7\u00e74\u0002\u00cc\b\u00f39\u00c1\u00f6mzj\u00ce\u00cc\nj1\u00dcC\u00cap\u000e\u00af\u008b \u0095\u00cb/2\u00e9\u0095\u001b\u00d2T\u00ea\u00d7\u00e5\u00fa\u0004\u001f\u00a7c\u008ax\u00fc\u001a*\u00fd\u00f0\u00b0\u00bb\u0091]\u00fd\u00b5}\u00bc"
                     .length();
                  c0 = ' ';
                  l3 = -1;
            }

            s3 = s2.substring(++l3, l3 + c0);
            l4 = 0;
         }
      }
   }

   public static void O(String[] var0) {
      f = var0;
   }

   public static String[] t() {
      return f;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 32478;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/c8", exception);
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
         d[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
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
         throw new RuntimeException("su/catlean/c8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 32454;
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
         long jx = g[ix];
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
            throw new RuntimeException("su/catlean/c8", exception);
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
         throw new RuntimeException("su/catlean/c8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3196;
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
            throw new RuntimeException("su/catlean/c8", exception);
         }

         long kx = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         m[ix] = kx;
      }

      return m[ix];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      long kx = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(long.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/c8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
