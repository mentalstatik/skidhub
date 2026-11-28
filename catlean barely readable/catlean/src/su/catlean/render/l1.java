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
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.config.r;
import su.catlean.gui.widget.SettingRowWidget;
import su.catlean.model.ch;
import su.catlean.model.lr;
import su.catlean.model.qe;
import su.catlean.net.su;

public final class l1 extends SettingRowWidget {
   @NotNull
   private final Setting w;
   private boolean c;
   @NotNull
   private final ch d;
   @NotNull
   private List B;
   private float U;
   private boolean l;
   private static final long b = xf.a(7041067003340421000L, -6419970326348765714L, MethodHandles.lookup().lookupClass()).a(274656470588520L);
   private static final String[] f;
   private static final String[] g;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final Integer[] k;
   private static final Map m;
   private static final long o;

   public l1(long var1, @NotNull Setting var3) {
      var1 = b ^ var1;
      long ix = var1 ^ 13482677877252L;
      long jx = var1 ^ 1845983205528L;
      long kx = var1 ^ 121063807327002L;
      long lx = var1 ^ 133780633126218L;
      long i1 = var1 ^ 11443555764101L;
      Intrinsics.checkNotNullParameter(var3, a<"f">(6364, 5837757518852617931L ^ var1));
      super(var3, ix);
      this.w = var3;
      this.d = new ch(i1, yr.OUT_QUINT, o);
      this.B = new ArrayList();
      if (this.l) {
         Object[] aobject3 = this.K().v().getClass().getEnumConstants();
         Intrinsics.checkNotNullExpressionValue(aobject3, a<"f">(4636, 5841789129568353293L ^ var1));
         Object[] aobject = aobject3;
         boolean flag = false;
         int j1 = 0;
         int k1 = aobject.length;

         while (j1 < k1) {
            Object object = aobject[j1];
            Enum oenum = (Enum)object;
            boolean flag1 = false;
            List list = this.B;
            float f4 = this.U;
            float f5 = this.E() - 11.0F;
            Intrinsics.checkNotNull(oenum);
            list.add(new qe(1.0F, f4, f5, lx, oenum, null, b<"t">(7758, 4433309856251500610L ^ var1), null));
            this.U += 15.0F;
            j1++;
            if (var1 <= 0L || var1 < 0L) {
               break;
            }
         }

         if (var1 > 0L) {
            return;
         }
      }

      float f1 = 0.0F;
      f1 = 2.0F;
      Object[] aobject2 = this.K().v().getClass().getEnumConstants();
      Intrinsics.checkNotNullExpressionValue(aobject2, a<"f">(19972, 7952723207565025298L ^ var1));
      Object[] aobject1 = aobject2;
      boolean flag2 = false;
      Iterable iterable = ArraysKt.sortedWith(aobject1, new lr());
      flag2 = false;

      for (Object object1 : iterable) {
         Enum oenum1 = (Enum)object1;
         boolean flag3 = false;
         String s = oenum1.name();
         float fx = s6.w(kx).z(s, jx) + 4.0F;
         if (var1 <= 0L) {
            break;
         }

         float f3;
         int l1 = (f3 = f1 + fx - (this.E() - 10.0F)) == 0.0F ? 0 : (f3 < 0.0F ? -1 : 1);
         if (var1 >= 0L) {
            if (l1 > 0) {
               this.U += 12.0F;
               f1 = 2.0F;
            }

            List list1 = this.B;
            float f2 = this.U;
            Intrinsics.checkNotNull(oenum1);
            list1.add(new qe(f1, f2, fx, lx, oenum1, null, b<"t">(27012, 6925354224189779851L ^ var1), null));
         }

         f1 += fx + 2.0F;
         if (var1 <= 0L) {
            break;
         }
      }
   }

   @NotNull
   @Override
   public Setting K() {
      return this.w;
   }

   @NotNull
   public final List i() {
      return this.B;
   }

   public final void s(@NotNull List var1, int var2, char var3, int var4) {
      long ix = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var1, a<"f">(26396, 6530721149922119318L ^ ix));
      this.B = var1;
   }

   @Override
   public void S(@NotNull GuiGraphicsExtractor param1, long param2, int param4, int param5, float param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/l1.txt]
   }

   @Override
   public void v(double param1, long param3, double param5, int param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/l1.txt]
   }

   @Override
   public void O(double var1, double var3, int var5) {
   }

   @Override
   public void z(int var1, long var2) {
   }

   @Override
   public void D(char var1, long var2) {
   }

   @Override
   public boolean S(double var1, long var3, double var5, double var7) {
      return false;
   }

   @Override
   public void o() {
   }

   private static final CharSequence P(String var0) {
      long ix = b ^ 54433577120344L;
      int[] aint1 = xm.a<"m">(4451529086652400754L, ix);
      Intrinsics.checkNotNullParameter(var0, "s");
      int[] aint = aint1;
      String s = var0;

      label27: {
         label26: {
            try {
               jx = s.length();
               if (aint == null) {
                  break label27;
               }

               if (jx > 0) {
                  break label26;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 4412757982996149727L, ix);
            }

            jx = 0;
            break label27;
         }

         jx = 1;
      }

      String s3;
      if (jx != 0) {
         StringBuilder stringbuilder1 = new StringBuilder();
         char c0 = var0.charAt(0);
         StringBuilder stringbuilder = stringbuilder1;
         byte b0 = 0;
         String s1 = String.valueOf(c0);
         Intrinsics.checkNotNull(s1, a<"f">(541, 5558046844800809980L ^ ix));
         String s2 = s1.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(s2, a<"f">(3011, 6725630013668635169L ^ ix));
         StringBuilder stringbuilder2 = stringbuilder.append(s2);
         b0 = 1;
         String s4 = var0.substring(b0);
         Intrinsics.checkNotNullExpressionValue(s4, a<"f">(25946, 6926202227795549375L ^ ix));
         s3 = stringbuilder2.append(s4).toString();
      } else {
         s3 = var0;
      }

      return s3;
   }

   private static final CharSequence m(String var0) {
      long ix = b ^ 100237320583166L;
      int[] aint1 = xm.a<"m">(-549042549158215212L, ix);
      Intrinsics.checkNotNullParameter(var0, "s");
      int[] aint = aint1;
      String s = var0;

      label27: {
         label26: {
            try {
               jx = s.length();
               if (aint == null) {
                  break label27;
               }

               if (jx > 0) {
                  break label26;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -532780819347607431L, ix);
            }

            jx = 0;
            break label27;
         }

         jx = 1;
      }

      String s3;
      if (jx != 0) {
         StringBuilder stringbuilder1 = new StringBuilder();
         char c0 = var0.charAt(0);
         StringBuilder stringbuilder = stringbuilder1;
         byte b0 = 0;
         String s1 = String.valueOf(c0);
         Intrinsics.checkNotNull(s1, a<"f">(2306, 5914708731995190604L ^ ix));
         String s2 = s1.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(s2, a<"f">(28332, 910423574438384366L ^ ix));
         StringBuilder stringbuilder2 = stringbuilder.append(s2);
         b0 = 1;
         String s4 = var0.substring(b0);
         Intrinsics.checkNotNullExpressionValue(s4, a<"f">(7734, 8334320854109807231L ^ ix));
         s3 = stringbuilder2.append(s4).toString();
      } else {
         s3 = var0;
      }

      return s3;
   }

   private static final CharSequence d(String var0) {
      long ix = b ^ 62483017904452L;
      int[] aint1 = xm.a<"m">(4529226272457181038L, ix);
      Intrinsics.checkNotNullParameter(var0, "s");
      int[] aint = aint1;
      String s = var0;

      label27: {
         label26: {
            try {
               jx = s.length();
               if (aint == null) {
                  break label27;
               }

               if (jx > 0) {
                  break label26;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 4476944524539606723L, ix);
            }

            jx = 0;
            break label27;
         }

         jx = 1;
      }

      String s3;
      if (jx != 0) {
         StringBuilder stringbuilder1 = new StringBuilder();
         char c0 = var0.charAt(0);
         StringBuilder stringbuilder = stringbuilder1;
         byte b0 = 0;
         String s1 = String.valueOf(c0);
         Intrinsics.checkNotNull(s1, a<"f">(541, 5558057092994316512L ^ ix));
         String s2 = s1.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(s2, a<"f">(3011, 6725621982751994173L ^ ix));
         StringBuilder stringbuilder2 = stringbuilder.append(s2);
         b0 = 1;
         String s4 = var0.substring(b0);
         Intrinsics.checkNotNullExpressionValue(s4, a<"f">(25946, 6926212321909202851L ^ ix));
         s3 = stringbuilder2.append(s4).toString();
      } else {
         s3 = var0;
      }

      return s3;
   }

   static {
      long k1 = b ^ 135255858493844L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k1 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/l1/1.txt>";
      int j2 = 2198 /* encrypted table #0, raw/blobs/l1/0.txt */;
      char c0 = 'X';
      int k2 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (k3) {
               case 0:
                  astring[i2++] = s3;
                  if ((k2 += c0) >= j2) {
                     f = astring;
                     g = new String[15];
                     m = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int kx = 1; kx < 8; kx++) {
                        abyte4[kx] = (byte)(k1 << kx * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[13];
                     int lx = 0;
                     String s = "\u00b1\u00b1\u00e1\b\u00d5\u0016\u00a4\u00c1\u00f8Y\u00e5\u00f0&\u00ef}H\u00fbJ\rV\u0000\u00bd\u001bHN\u008c\u00f1h\u00d1\u00b9\u001c\u0000\u009a%W\u00b2\t\u0096\u0018r\u0080a\u000e\u00ea\u00e4TR\u0012\u00f5'\u00fdL\u00b7\u0010t\u001b\r\u0012\u00a5\u00b5x\tqG\u001f\u00e1:\u00cf\u00b6'ZJN\u00e7G%\u00b7O\u0096J\u00eb\u00a6\r\u00f9\u00a8\u0085p\u0007";
                     int i1 = "\u00b1\u00b1\u00e1\b\u00d5\u0016\u00a4\u00c1\u00f8Y\u00e5\u00f0&\u00ef}H\u00fbJ\rV\u0000\u00bd\u001bHN\u008c\u00f1h\u00d1\u00b9\u001c\u0000\u009a%W\u00b2\t\u0096\u0018r\u0080a\u000e\u00ea\u00e4TR\u0012\u00f5'\u00fdL\u00b7\u0010t\u001b\r\u0012\u00a5\u00b5x\tqG\u001f\u00e1:\u00cf\u00b6'ZJN\u00e7G%\u00b7O\u0096J\u00eb\u00a6\r\u00f9\u00a8\u0085p\u0007"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = lx++;
                        long l2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long j1 = l2;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(j1 >>> 56),
                                 (byte)(j1 >>> 48),
                                 (byte)(j1 >>> 40),
                                 (byte)(j1 >>> 32),
                                 (byte)(j1 >>> 24),
                                 (byte)(j1 >>> 16),
                                 (byte)(j1 >>> 8),
                                 (byte)j1
                              }
                           );
                           long j3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= i1) {
                                    j = along;
                                    k = new Integer[13];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(k1 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long jx = 4175274183559496791L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(jx >>> 56),
                                          (byte)(jx >>> 48),
                                          (byte)(jx >>> 40),
                                          (byte)(jx >>> 32),
                                          (byte)(jx >>> 24),
                                          (byte)(jx >>> 16),
                                          (byte)(jx >>> 8),
                                          (byte)jx
                                       }
                                    );
                                    long i3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    o = i3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "\u00bf\u0082\u00b5\u00f5g\u00ed\u00b6\u00dc\u00a3 =\u0093\u0084\u00edY\u00e1";
                                 i1 = "\u00bf\u0082\u00b5\u00f5g\u00ed\u00b6\u00dc\u00a3 =\u0093\u0084\u00edY\u00e1".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = lx++;
                           l2 = (abyte1[0] & 255L) << 56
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

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k2 += c0) < j2) {
                     c0 = s1.charAt(k2);
                     continue label64;
                  }

                  s1 = "\u00f9\u00bb\u00ed\u00a9\u00837\u0005\u00bats\u00b6I1\u0097vK\u00f7\u0004\u00d8m\u00a5\u008e\u00d0\n \u00c7e\u00eb\u00d3\u00a9\u0081TNu^T\u00ad\u00e4\u008d\u00afq/\u0018\u0002\u00fd\u00e21L<\u0085\u0080\u0013\u00a8\u00ff\"\u0097\b";
                  j2 = "\u00f9\u00bb\u00ed\u00a9\u00837\u0005\u00bats\u00b6I1\u0097vK\u00f7\u0004\u00d8m\u00a5\u008e\u00d0\n \u00c7e\u00eb\u00d3\u00a9\u0081TNu^T\u00ad\u00e4\u008d\u00afq/\u0018\u0002\u00fd\u00e21L<\u0085\u0080\u0013\u00a8\u00ff\"\u0097\b"
                     .length();
                  c0 = 24;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            k3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1357;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])i.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/l1", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = f[ix].getBytes("ISO-8859-1");
         g[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/l1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 11606;
      if (k[ix] == null) {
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
         long jx = j[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])m.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/l1", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         k[ix] = kx;
      }

      return k[ix];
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
         throw new RuntimeException("su/catlean/l1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
