package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.enums.u;
import su.catlean.model.gc;

public final class mm {
   @NotNull
   private nd m;
   private float j;
   private float h;
   @NotNull
   private String g;
   @NotNull
   private u e;
   @NotNull
   private final List v;
   private float s;
   private static final long a = xf.a(1752322831530478986L, -2620361101514780792L, MethodHandles.lookup().lookupClass()).a(211862829787282L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final Integer[] i;
   private static final Map k;

   public mm(@NotNull nd var1, float var2, float var3, @NotNull String var4, long var5, @NotNull u var7) {
      var5 = a ^ var5;
      long ix = var5 ^ 94560435478762L;
      long jx = var5 ^ 103772273042220L;
      Intrinsics.checkNotNullParameter(var1, a<"z">(17057, 6858589481453974085L ^ var5));
      Intrinsics.checkNotNullParameter(var4, a<"z">(10347, 7819904716251830410L ^ var5));
      String s1 = xm.a<"m">(-2536360981261196916L, var5);
      Intrinsics.checkNotNullParameter(var7, a<"z">(32352, 490502919884066440L ^ var5));
      super();
      this.m = var1;
      this.j = var2;
      this.h = var3;
      this.g = var4;
      String sx = s1;

      label31: {
         label22: {
            try {
               this.e = var7;
               this.v = new ArrayList();
               this.s = 62.0F;
               mm = this;
               if (sx != null) {
                  break label22;
               }

               if (this.m == nd.Config) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -2537979905360332378L, var5);
            }

            mm = this;
         }

         mm.v.add(new gc(t9.a.u(a<"z">(21536, 2402551266101224646L ^ var5), jx, new Object[0]), mm::E, ix));
         return;
      }

      List list = this.v;
      gc[] agc = new gc[]{
         new gc(t9.a.u(a<"z">(29881, 585706458070402130L ^ var5), jx, new Object[0]), mm::i, ix),
         new gc(t9.a.u(a<"z">(1205, 117730013131125846L ^ var5), jx, new Object[0]), mm::U, ix),
         new gc(t9.a.u(a<"z">(13089, 5476042885991334851L ^ var5), jx, new Object[0]), mm::j, ix)
      };
      list.addAll(CollectionsKt.listOf(agc));
   }

   public mm(nd var1, long var2, float var4, float var5, String var6, u var7, int var8, DefaultConstructorMarker var9) {
      var2 = a ^ var2;
      long ix = var2 ^ 53361434407069L;
      if ((var8 & 2) != 0) {
         var4 = 0.0F;
      }

      if ((var8 & 4) != 0) {
         var5 = 0.0F;
      }

      if ((var8 & b<"k">(7992, 8779380479253160838L ^ var2)) != 0) {
         var6 = "";
      }

      if ((var8 & b<"k">(2892, 9196625060244010995L ^ var2)) != 0) {
         var7 = u.MODULES;
      }

      this(var1, var4, var5, var6, ix, var7);
   }

   @NotNull
   public final nd A() {
      return this.m;
   }

   public final void m(@NotNull nd var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"z">(4294, 4387162617329239724L ^ var2));
      this.m = var1;
   }

   public final float k() {
      return this.j;
   }

   public final void X(float var1) {
      this.j = var1;
   }

   public final float I() {
      return this.h;
   }

   public final void M(float var1) {
      this.h = var1;
   }

   @NotNull
   public final u h() {
      return this.e;
   }

   public final void R(long var1, @NotNull u var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"z">(4338, 4739021528061140881L ^ var1));
      this.e = var3;
   }

   public final float P() {
      return this.s;
   }

   public final void u(float var1) {
      this.s = var1;
   }

   public final void G(int param1, int param2, @NotNull GuiGraphicsExtractor param3, int param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mm.txt]
   }

   public final void M(long param1, float param3, float param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mm.txt]
   }

   private static final Unit i(mm var0, String var1) {
      long ix = a ^ 9652175960171L;
      long jx = ix ^ 92574337848399L;
      long kx = ix ^ 6948279987966L;
      String s1 = xm.a<"m">(7206351289490299203L, ix);
      Intrinsics.checkNotNullParameter(var1, a<"z">(28539, 7263349785645868881L ^ ix));
      String sx = s1;

      label32: {
         label31: {
            try {
               flag = StringsKt.isBlank(var0.g);
               if (sx != null) {
                  break label32;
               }

               if (!flag) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 7208112118637674857L, ix);
            }

            flag = false;
            break label32;
         }

         flag = true;
      }

      try {
         if (flag) {
            yf.E(var0.g, var0.e, kx);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7208112118637674857L, ix);
      }

      m7.M.e().a(jx);
      return Unit.INSTANCE;
   }

   private static final Unit U(mm param0, String param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mm.txt]
   }

   private static final Unit j(mm var0, String var1) {
      long ix = a ^ 11964996241760L;
      long jx = ix ^ 68389162778587L;
      long kx = ix ^ 103501613592558L;
      String s1 = xm.a<"m">(6127455670135580744L, ix);
      Intrinsics.checkNotNullParameter(var1, a<"z">(5670, 3950065916342251279L ^ ix));
      String sx = s1;

      label32: {
         label31: {
            try {
               flag = StringsKt.isBlank(var0.g);
               if (sx != null) {
                  break label32;
               }

               if (!flag) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 6125838799563616354L, ix);
            }

            flag = false;
            break label32;
         }

         flag = true;
      }

      try {
         if (flag) {
            yf.q(jx, var1, var0.e);
            ny.T.K(null);
            ny.T.l(kx);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 6125838799563616354L, ix);
      }

      return Unit.INSTANCE;
   }

   private static final Unit E(mm var0, String var1) {
      long ix = a ^ 55331646574686L;
      long i1 = ix ^ 111490664048882L;
      int jx = (int)((ix ^ 111490664048882L) >>> 32);
      int kx = (int)((ix ^ 111490664048882L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"z">(5670, 3950022696784328241L ^ ix));
      ny.T.Q(null);
      ny.T.K(new uk(jx, kx, (char)l, var0.e));
      return Unit.INSTANCE;
   }

   static {
      long i1 = a ^ 33153030204016L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[16];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/mm/1.txt>";
      int l1 = 1584 /* encrypted table #0, raw/blobs/mm/0.txt */;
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
                     c = new String[16];
                     k = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[8];
                     int jx = 0;
                     String sx = "\u0006\u00c2TGA\u001e5\u00e4\u007fL-\u00a5[QI\u00e5\u00b4T\u008c\u0084\u008d\u0097\u0018\u00c12o\u0085\u008fi\u0080\u0082\u0093q\u00b2\u00d1\u00c8\u00f8\u0099\u00d0X\u00ef\u00b0f\u00d9\u00cb\u0005.\u00af";
                     int kx = "\u0006\u00c2TGA\u001e5\u00e4\u007fL-\u00a5[QI\u00e5\u00b4T\u008c\u0084\u008d\u0097\u0018\u00c12o\u0085\u008fi\u0080\u0082\u0093q\u00b2\u00d1\u00c8\u00f8\u0099\u00d0X\u00ef\u00b0f\u00d9\u00cb\u0005.\u00af"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l2, b0).getBytes("ISO-8859-1");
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
                                    f = along;
                                    i = new Integer[8];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 sx = "\u00df\u00f8\u0097\u00e9\u0019\u00e0\u001cI\u007f\u0094\u0084\u00f3\u00c3v\u00ceQ";
                                 kx = "\u00df\u00f8\u0097\u00e9\u0019\u00e0\u001cI\u007f\u0094\u0084\u00f3\u00c3v\u00ceQ".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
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
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00b7\u00ff\u009d]\u0005\u0093m\u00cd\u00f0!x(U\u00cadz\u000bdl+.\u00be\u00ac\u00ce\u00fc\u00d11\u00af\u008a\u008a\u001a\u009e\u00d1\u000b\u00a5\u0090\u00feI\u00b7o \u00db\u00b9\u00f2\u00e1\u00a25\u000e\u00c8p)\u00c8\u00e6\u00eb\u008e\u0014%\u0014U^\u00b6\u00aa\u00baB\u009e\u0014S\u00d9\u00bd\u008b\u00f8k2";
                  l1 = "\u00b7\u00ff\u009d]\u0005\u0093m\u00cd\u00f0!x(U\u00cadz\u000bdl+.\u00be\u00ac\u00ce\u00fc\u00d11\u00af\u008a\u008a\u001a\u009e\u00d1\u000b\u00a5\u0090\u00feI\u00b7o \u00db\u00b9\u00f2\u00e1\u00a25\u000e\u00c8p)\u00c8\u00e6\u00eb\u008e\u0014%\u0014U^\u00b6\u00aa\u00baB\u009e\u0014S\u00d9\u00bd\u008b\u00f8k2"
                     .length();
                  c0 = '(';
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28076;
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
            throw new RuntimeException("su/catlean/mm", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
      long jx = (Long)var3[1];
      String sx = a(ix, jx);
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
         throw new RuntimeException("su/catlean/mm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19589;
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
         long jx = f[ix];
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
            throw new RuntimeException("su/catlean/mm", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = kx;
      }

      return i[ix];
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
         throw new RuntimeException("su/catlean/mm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
