package su.catlean.render;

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
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.ch;
import su.catlean.model.t;

public final class o5 {
   @NotNull
   public static final o5 k;
   @NotNull
   private static t f;
   @NotNull
   private static t h;
   private static boolean u;
   private static boolean s;
   @NotNull
   private static final List U;
   @NotNull
   private static final ch B;
   @NotNull
   private static String F;
   @Nullable
   private static Function0 m;
   @NotNull
   private static final String x;
   @NotNull
   private static final String y;
   private static String o;
   private static final long a = xf.a(1241932143853523358L, -1794360521368269139L, MethodHandles.lookup().lookupClass()).a(187757792377202L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] g;
   private static final Map i;

   private o5() {
   }

   public final boolean o() {
      return s;
   }

   public final void C(boolean var1) {
      s = var1;
   }

   public final void N(@NotNull GuiGraphicsExtractor param1, int param2, int param3, byte param4, int param5, int param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/o5.txt]
   }

   private final void S(GuiGraphicsExtractor param1, int param2, int param3, float param4, float param5, float param6, float param7, long param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/o5.txt]
   }

   private final Map i(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/o5.txt]
   }

   public final boolean B(double param1, long param3, double param5, int param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/o5.txt]
   }

   public final void U(double var1, double var3, int var5, long var6) {
      var6 = a ^ var6;
      long ix = var6 ^ 30961953288516L;

      try {
         if (u) {
            c8.x.t(var1, var3, var5, ix);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7237108891710656355L, var6);
      }
   }

   public final void J(int param1, int param2, short param3, int param4, char param5, int param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/o5.txt]
   }

   public final void V(byte param1, int param2, char param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/o5.txt]
   }

   public final boolean G(long param1, double param3, byte param5, double param6, double param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/o5.txt]
   }

   private static final Unit j() {
      long ix = a ^ 73608333908474L;
      long j = ix ^ 133613880004538L;
      lz.B(j).gui.setScreen(ClickGuiScreen.C);
      return Unit.INSTANCE;
   }

   private static final Unit v() {
      long ix = a ^ 14520142463716L;
      long j = ix ^ 59663985775780L;
      lz.B(j).gui.setScreen(ConfigScreen.t);
      return Unit.INSTANCE;
   }

   private static final Unit x() {
      long ix = a ^ 56268405764510L;
      long j = ix ^ 9183228651486L;
      lz.B(j).gui.setScreen(HudEditorScreen.m);
      return Unit.INSTANCE;
   }

   private static final Unit u() {
      long ix = a ^ 138470986910556L;
      String sx = xm.a<"m">(623797541390236687L, ix);

      boolean flag;
      label22: {
         label21: {
            try {
               flag = u;
               if (sx == null) {
                  break label22;
               }

               if (!u) {
                  break label21;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 581931439731073823L, ix);
            }

            flag = false;
            break label22;
         }

         flag = true;
      }

      u = flag;
      return Unit.INSTANCE;
   }

   private static final Unit w() {
      long ix = a ^ 43980306554862L;
      String sx = xm.a<"m">(2025061277489146045L, ix);

      boolean flag;
      label22: {
         label21: {
            try {
               flag = s;
               if (sx == null) {
                  break label22;
               }

               if (!s) {
                  break label21;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 2062988928515667885L, ix);
            }

            flag = false;
            break label22;
         }

         flag = true;
      }

      s = flag;
      F = "";
      return Unit.INSTANCE;
   }

   private static final Unit J(Module var0) {
      long ix = a ^ 47042301204430L;
      long j = ix ^ 117704593284986L;
      ClickGuiScreen.C.r(var0, j);
      return Unit.INSTANCE;
   }

   private static final Unit n(Module var0) {
      long ix = a ^ 65066120381929L;
      long j = ix ^ 46965059661208L;
      ClickGuiScreen.C.J(var0, j);
      return Unit.INSTANCE;
   }

   static {
      long k2 = a ^ 85687458636170L;
      long l2 = k2 ^ 119319871617611L;
      long i3 = k2 ^ 26093253414718L;
      xm.a<"m">("oeQIqc", 2518649131356805787L, k2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k2 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[22];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/o5/1.txt>";
      int j2 = 3481 /* encrypted table #0, raw/blobs/o5/0.txt */;
      char c0 = 16;
      int j3 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         int j4 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (j4) {
               case 0:
                  astring[i2++] = s3;
                  if ((j3 += c0) >= j2) {
                     b = astring;
                     c = new String[22];
                     y = a<"l">(12185, 7986236541208732444L ^ k2);
                     x = a<"l">(22143, 2627581476956035814L ^ k2);
                     i = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int l = 1; l < 8; l++) {
                        abyte4[l] = (byte)(k2 << l * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[10];
                     int i1 = 0;
                     String sx = "\u0002\u0097&O\u00c5\u00ef\u00aa8\u00a0(\u00b6tt\u0003\u0010\u0091)\u0016\u00cd\u00bb3\u008e\u00fdb\u0010\u00fa\u00b6\u00d8\u008aBB9\u00bf\u00eds\u0012\u00d0\u0016eZ\u00ce\u000e\u00b5\u009a\u00c6\u001e5\u009cqN&\u0097\u00bc\r\u00cfv\u00d9Kc*\u00f6\u0088\u00b5\u001d";
                     int j1 = "\u0002\u0097&O\u00c5\u00ef\u00aa8\u00a0(\u00b6tt\u0003\u0010\u0091)\u0016\u00cd\u00bb3\u008e\u00fdb\u0010\u00fa\u00b6\u00d8\u008aBB9\u00bf\u00eds\u0012\u00d0\u0016eZ\u00ce\u000e\u00b5\u009a\u00c6\u001e5\u009cqN&\u0097\u00bc\r\u00cfv\u00d9Kc*\u00f6\u0088\u00b5\u001d"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        j4 = b0;
                        b0 += 8;
                        byte[] abyte1 = sx.substring(j4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j4 = i1++;
                        long k3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long k1 = k3;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(k1 >>> 56),
                                 (byte)(k1 >>> 48),
                                 (byte)(k1 >>> 40),
                                 (byte)(k1 >>> 32),
                                 (byte)(k1 >>> 24),
                                 (byte)(k1 >>> 16),
                                 (byte)(k1 >>> 8),
                                 (byte)k1
                              }
                           );
                           long i4 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[j4] = i4;
                                 if (b0 >= j1) {
                                    e = along;
                                    g = new Integer[10];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int j = 1; j < 8; j++) {
                                       abyte4[j] = (byte)(k2 << j * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long kx = -5720687557693531842L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(kx >>> 56),
                                          (byte)(kx >>> 48),
                                          (byte)(kx >>> 40),
                                          (byte)(kx >>> 32),
                                          (byte)(kx >>> 24),
                                          (byte)(kx >>> 16),
                                          (byte)(kx >>> 8),
                                          (byte)kx
                                       }
                                    );
                                    long l3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    long ix = l3;
                                    k = new o5();
                                    B = new ch(i3, yr.OUT_EXPO, ix);
                                    F = "";
                                    t[] at = new t[]{
                                       new t(0.0F, a<"l">(31308, 8107779558775551698L ^ k2), null, o5::j, 4, null, l2),
                                       new t(44.0F, a<"l">(5225, 4380850167439661308L ^ k2), null, o5::v, 4, null, l2),
                                       new t(88.0F, a<"l">(5742, 2412904289177508590L ^ k2), null, o5::x, 4, null, l2),
                                       new t(132.0F, a<"l">(11226, 6552926551688128348L ^ k2), null, o5::u, 4, null, l2),
                                       new t(176.0F, a<"l">(20259, 8775621056898286526L ^ k2), null, o5::w, 4, null, l2)
                                    };
                                    U = CollectionsKt.mutableListOf(at);
                                    f = (t)U.get(0);
                                    h = f;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = i4;
                                 if (b0 < j1) {
                                    continue label46;
                                 }

                                 sx = "\u00ee\u0015\"!\u0088\u00f4u\b\u00aah\u00da~\u00fc!\u00d9\u00e6";
                                 j1 = "\u00ee\u0015\"!\u0088\u00f4u\b\u00aah\u00da~\u00fc!\u00d9\u00e6".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j4 = i1++;
                           k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((j3 += c0) < j2) {
                     c0 = s1.charAt(j3);
                     continue label64;
                  }

                  s1 = "\u00c2\u00a2q\r\u0005\u00cf&o\u0093H\u00ac\u00be\u00db]\u00b54\u00104\\F\u00b4\u00be\u0090\u000e\u00d0\u00c1\f\u00c2.\u00dd\u0011\u00a7\u00fc";
                  j2 = "\u00c2\u00a2q\r\u0005\u00cf&o\u0093H\u00ac\u00be\u00db]\u00b54\u00104\\F\u00b4\u00be\u0090\u000e\u00d0\u00c1\f\u00c2.\u00dd\u0011\u00a7\u00fc"
                     .length();
                  c0 = 16;
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            j4 = 0;
         }
      }
   }

   public static void j(String var0) {
      o = var0;
   }

   public static String U() {
      return o;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < j - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12147;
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
            throw new RuntimeException("su/catlean/o5", exception);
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
      String sx = a(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/o5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27693;
      if (g[ix] == null) {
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
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/o5", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = kx;
      }

      return g[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = b(ix, j);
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
         throw new RuntimeException("su/catlean/o5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
