package su.catlean.gui.widget;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.ch;
import su.catlean.model.dp;
import su.catlean.model.lt;
import su.catlean.module.misc.LinkOpener;
import su.catlean.net.su;

public final class ModulePanel {
   @NotNull
   private final Category s;
   private int q;
   private int y;
   private int c;
   private int w;
   private int L;
   private float F;
   private float k;
   @NotNull
   private dp n;
   @NotNull
   private dp l;
   private int O;
   @NotNull
   private final ArrayList H;
   @NotNull
   private final ArrayList K;
   @NotNull
   private final ch X;
   @NotNull
   private final ch G;
   @NotNull
   private final ch V;
   @Nullable
   private SettingRow j;
   private boolean W;
   private static final long a = xf.a(4249727017919604366L, 2255077143500110738L, MethodHandles.lookup().lookupClass()).a(124879180085589L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;
   private static final long[] i;
   private static final Long[] m;
   private static final Map o;

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   public ModulePanel(@NotNull Category var1, char var2, long var3, int var5) {
      long ix = ((long)var2 << 48 | var3 << 16 >>> 16) ^ a;
      long jx = ix ^ 21669453926919L;
      long kx = ix ^ 81540891295102L;
      long lx = ix ^ 64968453473247L;
      long i1 = ix ^ 125995361856243L;
      Intrinsics.checkNotNullParameter(var1, a<"a">(19670, 3277864117057599493L ^ ix));
      super();
      this.s = var1;
      this.q = var5;
      this.y = (int)(lz.B(jx).getWindow().getGuiScaledWidth() / 2.0F + (this.q - 2) * 125.0F);
      this.c = b<"x">(24222, 5214970948382781595L ^ ix);
      this.w = this.y;
      this.L = this.c;
      this.F = 120.0F;
      this.k = 350.0F;
      this.O = -1;
      this.H = new ArrayList();
      this.K = new ArrayList();
      this.X = new ch(i1, yr.OUT_QUINT, c<"q">(12384, 8074772626605763977L ^ ix));
      this.G = new ch(i1, yr.OUT_EXPO, c<"q">(10411, 2074960467457897795L ^ ix));
      this.V = new ch(i1, yr.OUT_QUINT, c<"q">(319, 3321932656764902612L ^ ix));
      this.W = true;
      int j1 = 0;
      Iterable iterable = cb.Y.u();
      boolean flag = false;
      iterable = CollectionsKt.sortedWith(iterable, new lt());
      flag = false;
      Iterator iterator = iterable.iterator();

      int k1;
      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            Module _7 = (Module)object;
            boolean flag1 = false;
            if (var3 >= 0L) {
               k1 = this.s.L().contains(_7.Z());
               if (var3 <= 0L) {
                  break;
               }

               if (k1 != 0) {
                  this.K.add(new SettingRow(this, lx, _7, this.y + 3.0F, this.c + 45.0F + b<"x">(26192, 565593750377941078L ^ ix) * j1));
                  j1++;
               }
            }

            if (var2 >= 0) {
               continue;
            }
         }

         try {
            k1 = this.s.L().size();
            break;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -8735964209678757138L, ix);
         }
      }

      byte b0;
      label67: {
         try {
            b0 = 2;
            if (var3 <= 0L) {
               break label67;
            }

            if (k1 == 2) {
               this.H.add(new dp(0.0F, 54.0F, kx, (SubCategory)this.s.L().get(0), null, b<"x">(32338, 3336359269197172830L ^ ix), null));
               this.H.add(new dp(56.0F, 54.0F, kx, (SubCategory)this.s.L().get(1), null, b<"x">(28245, 7103579434435952732L ^ ix), null));
            }
         } catch (NumberFormatException numberformatexception5) {
            throw xm.a<"m">(numberformatexception5, -8735964209678757138L, ix);
         }

         try {
            k1 = this.s.L().size();
            b0 = 3;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -8735964209678757138L, ix);
         }
      }

      label83: {
         label57: {
            try {
               if (var2 < 0) {
                  break label57;
               }

               if (k1 == b0) {
                  this.H.add(new dp(0.0F, 35.5F, kx, (SubCategory)this.s.L().get(0), null, b<"x">(28245, 7103579434435952732L ^ ix), null));
                  this.H.add(new dp(37.5F, 35.5F, kx, (SubCategory)this.s.L().get(1), null, b<"x">(28245, 7103579434435952732L ^ ix), null));
                  this.H.add(new dp(74.5F, 35.5F, kx, (SubCategory)this.s.L().get(2), null, b<"x">(28245, 7103579434435952732L ^ ix), null));
               }
            } catch (NumberFormatException numberformatexception4) {
               throw xm.a<"m">(numberformatexception4, -8735964209678757138L, ix);
            }

            try {
               ff = this;
               if (var2 < 0) {
                  break label83;
               }

               k1 = this.s.L().size();
               b0 = 4;
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, -8735964209678757138L, ix);
            }
         }

         try {
            if (k1 == b0) {
               this.H.add(new dp(0.0F, 27.0F, kx, (SubCategory)this.s.L().get(0), null, b<"x">(28245, 7103579434435952732L ^ ix), null));
               this.H.add(new dp(28.0F, 27.0F, kx, (SubCategory)this.s.L().get(1), null, b<"x">(28245, 7103579434435952732L ^ ix), null));
               this.H.add(new dp(56.0F, 27.0F, kx, (SubCategory)this.s.L().get(2), null, b<"x">(28245, 7103579434435952732L ^ ix), null));
               this.H.add(new dp(83.0F, 27.0F, kx, (SubCategory)this.s.L().get(3), null, b<"x">(28245, 7103579434435952732L ^ ix), null));
            }
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, -8735964209678757138L, ix);
         }

         Object object1 = this.H.get(0);
         Intrinsics.checkNotNullExpressionValue(object1, a<"a">(26013, 4427401012332106053L ^ ix));
         this.n = (dp)object1;
         ff = this;
      }

      ModulePanel.l = this.n;
   }

   @NotNull
   public final Category u() {
      return this.s;
   }

   public final int V() {
      return this.q;
   }

   public final void G(int var1) {
      this.q = var1;
   }

   public final int X() {
      return this.y;
   }

   public final void h(int var1) {
      this.y = var1;
   }

   public final int E() {
      return this.c;
   }

   public final void u(int var1) {
      this.c = var1;
   }

   public final int v() {
      return this.w;
   }

   public final void m(int var1) {
      this.w = var1;
   }

   public final int w() {
      return this.L;
   }

   public final void W(int var1) {
      this.L = var1;
   }

   public final float T() {
      return this.F;
   }

   public final void b(float var1) {
      this.F = var1;
   }

   public final float A() {
      return this.k;
   }

   public final void z(float var1) {
      this.k = var1;
   }

   @NotNull
   public final dp k() {
      return this.n;
   }

   public final void k(@NotNull dp var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"a">(9882, 8785347465827122794L ^ var2));
      this.n = var1;
   }

   @NotNull
   public final ArrayList Q() {
      return this.H;
   }

   @NotNull
   public final ArrayList b() {
      return this.K;
   }

   @Nullable
   public final SettingRow K() {
      return this.j;
   }

   public final void t(@Nullable SettingRow var1) {
      this.j = var1;
   }

   public final boolean t() {
      return this.W;
   }

   public final void W(boolean var1) {
      this.W = var1;
   }

   public final void L(@NotNull Module param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   }

   public final void Z(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   }

   public final void o(@NotNull GuiGraphicsExtractor param1, int param2, long param3, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   }

   private final void H(long param1, int param3, int param4, GuiGraphicsExtractor param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   }

   private final void u(int param1, int param2, int param3, int param4, GuiGraphicsExtractor param5, boolean param6, char param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   }

   public final void W(@NotNull dp param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   }

   public final void r(double param1, double param3, long param5, int param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   }

   public final void L(double param1, long param3, double param5, int param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   public final void S(int var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 75061833202053L;
      Iterable iterable = this.K;
      Module[] a_71 = xm.a<"m">(2786854945224888485L, var2);
      boolean flag = false;
      Module[] a_7 = a_71;

      label38:
      for (Object object : iterable) {
         SettingRow w3 = (SettingRow)object;
         boolean flag1 = false;

         try {
            w3.T(ix, var1);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 2810737219892802348L, var2);
         }

         do {
            try {
               a_71 = a_7;
               if (var2 > 0L) {
                  if (a_7 != null) {
                     return;
                  }

                  a_71 = a_7;
               }

               if (a_71 == null) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 2810737219892802348L, var2);
            }
         } while (var2 < 0L);

         return;
      }
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   public final void z(long var1, char var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 129180622579846L;
      Module[] a_71 = xm.a<"m">(3035870006453312552L, var1);
      Iterable iterable = this.K;
      boolean flag = false;
      Module[] a_7 = a_71;

      label38:
      for (Object object : iterable) {
         SettingRow w3 = (SettingRow)object;
         boolean flag1 = false;

         try {
            w3.D(var3, ix);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 3138104029338402721L, var1);
         }

         do {
            try {
               a_71 = a_7;
               if (var1 > 0L) {
                  if (a_7 != null) {
                     return;
                  }

                  a_71 = a_7;
               }

               if (a_71 == null) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 3138104029338402721L, var1);
            }
         } while (var1 < 0L);

         return;
      }
   }

   public final boolean e(long param1, double param3, double param5, double param7, double param9) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   }

   public final void h(double var1, double var3) {
      this.L += (int)(var1 * 10.0F);
      this.w += (int)(var3 * 10.0F);
   }

   private final float d(int var1, short var2, short var3, float var4, float var5, float var6) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;

      float f1;
      label17: {
         try {
            if (zi.N.a() > 5) {
               f1 = 1.0F / zi.N.a();
               break label17;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 1164381022106862597L, ix);
         }

         f1 = 0.016F;
      }

      float fx = Math.clamp(f1 * var6, 0.0F, 1.0F);
      return (1.0F - fx) * var4 + fx * var5;
   }

   public final void l(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   }

   private final float B(byte param1, long param2, float param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModulePanel.txt]
   }

   private static final boolean y(SettingRow var0) {
      long ix = a ^ 68852403704323L;
      Intrinsics.checkNotNullParameter(var0, a<"a">(22492, 3166293026233738855L ^ ix));
      return var0.n() instanceof LinkOpener;
   }

   private static final boolean w(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long i2 = a ^ 132128897727273L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j2 = 1; j2 < 8; j2++) {
         abyte5[j2] = (byte)(i2 << j2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[12];
      int k2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/ModulePanel/1.txt>";
      int l2 = 1048 /* encrypted table #0, raw/blobs/ModulePanel/0.txt */;
      char c0 = 16;
      int i3 = -1;

      label72:
      while (true) {
         String s3 = s2.substring(++i3, i3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = a(abyte4).intern();
            switch (i4) {
               case 0:
                  astring[k2++] = s4;
                  if ((i3 += c0) >= l2) {
                     b = astring;
                     d = new String[12];
                     h = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(i2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[15];
                     int j1 = 0;
                     String s1 = "\u0089\u000eHY\u0084\u0088j\u00ad\u00af\u00cc\u00fd\u00a0\u0014F\u00ac\u0000\u00db\u009c\u00f8[`\u00c3. @>7\u00d505G\u0010\u00c3\u00f7~\u0087\u00f5\u00a5O\u00f8\u008e\u0012\u00e3i\u00cc\u0086\u00c7\"\u00eb4w\u0014\u00bc\u00a6\u00a1g\\\u00cf\u0018\u00c2\u0095\u00db4\u00c3\u00955H\u00f6\u00ceH\"\u00e71\u00fdx\u00dc~\u0014\u00a2}\u00bf\u00cfH\u00e4\u00e8\u001a\u00bf\u008a\u00ab\u00d1\u009e\u00b1<\u00e4\u00c5a\u00e75\u0096_\u0017\u00d9(\u00e6";
                     int k1 = "\u0089\u000eHY\u0084\u0088j\u00ad\u00af\u00cc\u00fd\u00a0\u0014F\u00ac\u0000\u00db\u009c\u00f8[`\u00c3. @>7\u00d505G\u0010\u00c3\u00f7~\u0087\u00f5\u00a5O\u00f8\u008e\u0012\u00e3i\u00cc\u0086\u00c7\"\u00eb4w\u0014\u00bc\u00a6\u00a1g\\\u00cf\u0018\u00c2\u0095\u00db4\u00c3\u00955H\u00f6\u00ceH\"\u00e71\u00fdx\u00dc~\u0014\u00a2}\u00bf\u00cfH\u00e4\u00e8\u001a\u00bf\u008a\u00ab\u00d1\u009e\u00b1<\u00e4\u00c5a\u00e75\u0096_\u0017\u00d9(\u00e6"
                        .length();
                     byte b1 = 0;

                     label54:
                     while (true) {
                        i4 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(i4, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        i4 = j1++;
                        long k3 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = k3;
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
                           long l3 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[i4] = l3;
                                 if (b1 >= k1) {
                                    f = along1;
                                    g = new Integer[15];
                                    o = new HashMap(13);
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(i2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[3];
                                    int jx = 0;
                                    String sx = "\u00ee\u00b5\u00ae\u001f\u0019\u001f\u00e2:\u001d\u0000\u00c9\u0098U\u00c8\u00d4&a\u00dd\u00982\u00bd\u00d7\u0099\u00dd";
                                    int kx = "\u00ee\u00b5\u00ae\u001f\u0019\u001f\u00e2:\u001d\u0000\u00c9\u0098U\u00c8\u00d4&a\u00dd\u00982\u00bd\u00d7\u0099\u00dd"
                                       .length();
                                    byte b0 = 0;

                                    do {
                                       int j3 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(j3, b0).getBytes("ISO-8859-1");
                                       j3 = jx++;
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
                                       l3 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[j3] = l3;
                                    } while (b0 < kx);

                                    i = along;
                                    m = new Long[3];
                                    return;
                                 }
                                 break;
                              default:
                                 along2[i4] = l3;
                                 if (b1 < k1) {
                                    continue label54;
                                 }

                                 s1 = "\u0010d;\"\u00bd\u0085\u001dDTh\u0094N+\u008d(J";
                                 k1 = "\u0010d;\"\u00bd\u0085\u001dDTh\u0094N+\u008d(J".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           i4 = j1++;
                           k3 = (abyte2[0] & 255L) << 56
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

                  c0 = s2.charAt(i3);
                  break;
               default:
                  astring[k2++] = s4;
                  if ((i3 += c0) < l2) {
                     c0 = s2.charAt(i3);
                     continue label72;
                  }

                  s2 = "\u00a0\u00c2\u00a7\u00f6W\u0080\u0006\u00fb\bP\u00ca\u008fd\u00c0;\u0010\u001c\t\u00f8J\u00da\u00fch\u00aa \u00d7x\u001b\u00da\u008e\u0099\u00c2/:\u00af\u0002\u001b\u008fj_\u00d1iH>\u007f}IB<w\u008d\u00a3\u0010\u001f\u00a4\u00aca";
                  l2 = "\u00a0\u00c2\u00a7\u00f6W\u0080\u0006\u00fb\bP\u00ca\u008fd\u00c0;\u0010\u001c\t\u00f8J\u00da\u00fch\u00aa \u00d7x\u001b\u00da\u008e\u0099\u00c2/:\u00af\u0002\u001b\u008fj_\u00d1iH>\u007f}IB<w\u008d\u00a3\u0010\u001f\u00a4\u00aca"
                     .length();
                  c0 = 24;
                  i3 = -1;
            }

            s3 = s2.substring(++i3, i3 + c0);
            i4 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29434;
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
            throw new RuntimeException("su/catlean/ff", exception);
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
         d[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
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
         throw new RuntimeException("su/catlean/ff" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10279;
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
         long jx = f[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/ff", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = kx;
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/ff" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23490;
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
         long jx = i[ix];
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
            throw new RuntimeException("su/catlean/ff", exception);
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
         throw new RuntimeException("su/catlean/ff" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
