package su.catlean.world;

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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.game.z;
import su.catlean.model.b;
import su.catlean.net.su;

public final class gr {
   @NotNull
   private final List R;
   @NotNull
   private final Player Q;
   private final float K;
   private final float E;
   private final float o;
   private final float i;
   private final boolean b;
   private final float Z;
   private final float G;
   private final boolean a;
   private final float S;
   private final boolean k;
   @NotNull
   private final se e;
   private final boolean w;
   private final boolean n;
   private final int J;
   private final boolean U;
   private final float Y;
   private final boolean q;
   private final boolean A;
   private final boolean s;
   private final boolean r;
   private final boolean m;
   private final boolean B;
   private final boolean p;
   private static final long c = xf.a(6466297739839931603L, -2306792221199078733L, MethodHandles.lookup().lookupClass()).a(159002509552934L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] j;
   private static final Map l;

   public gr(
      byte var1,
      @NotNull List var2,
      @NotNull Player var3,
      float var4,
      float var5,
      float var6,
      float var7,
      boolean var8,
      float var9,
      float var10,
      boolean var11,
      int var12,
      float var13,
      int var14,
      boolean var15,
      @NotNull se var16,
      boolean var17,
      boolean var18,
      int var19,
      boolean var20,
      float var21,
      boolean var22,
      boolean var23,
      boolean var24,
      boolean var25,
      boolean var26,
      boolean var27,
      boolean var28
   ) {
      long ix = ((long)var1 << 56 | (long)var12 << 32 >>> 8 | (long)var14 << 40 >>> 40) ^ c;
      Intrinsics.checkNotNullParameter(var2, a<"m">(10975, 6757178708962070814L ^ ix));
      Intrinsics.checkNotNullParameter(var3, a<"m">(20383, 5402722099603682368L ^ ix));
      Intrinsics.checkNotNullParameter(var16, a<"m">(29009, 7819619846186764928L ^ ix));
      super();
      this.R = var2;
      this.Q = var3;
      this.K = var4;
      this.E = var5;
      this.o = var6;
      this.i = var7;
      this.b = var8;
      this.Z = var9;
      this.G = var10;
      this.a = var11;
      this.S = var13;
      this.k = var15;
      this.e = var16;
      this.w = var17;
      this.n = var18;
      this.J = var19;
      this.U = var20;
      this.Y = var21;
      this.q = var22;
      this.A = var23;
      this.s = var24;
      this.r = var25;
      this.m = var26;
      this.B = var27;
      this.p = var28;
   }

   @NotNull
   public final List b() {
      return this.R;
   }

   @NotNull
   public final Player r() {
      return this.Q;
   }

   public final float P() {
      return this.K;
   }

   public final float g() {
      return this.E;
   }

   public final float t() {
      return this.o;
   }

   public final float a() {
      return this.i;
   }

   public final boolean d() {
      return this.b;
   }

   public final float h() {
      return this.Z;
   }

   public final float H() {
      return this.G;
   }

   public final boolean m() {
      return this.a;
   }

   public final float q() {
      return this.S;
   }

   public final boolean l() {
      return this.k;
   }

   @NotNull
   public final se I() {
      return this.e;
   }

   public final boolean F() {
      return this.w;
   }

   public final boolean v() {
      return this.n;
   }

   public final int V() {
      return this.J;
   }

   public final boolean s() {
      return this.U;
   }

   public final float U() {
      return this.Y;
   }

   public final boolean K() {
      return this.q;
   }

   public final boolean O() {
      return this.A;
   }

   public final boolean X() {
      return this.s;
   }

   public final boolean p() {
      return this.r;
   }

   public final boolean S() {
      return this.m;
   }

   public final boolean L() {
      return this.B;
   }

   public final boolean w() {
      return this.p;
   }

   @NotNull
   public final List x() {
      return this.R;
   }

   @NotNull
   public final Player Z() {
      return this.Q;
   }

   public final float Y() {
      return this.K;
   }

   public final float e() {
      return this.E;
   }

   public final float n() {
      return this.o;
   }

   public final float u() {
      return this.i;
   }

   public final boolean E() {
      return this.b;
   }

   public final float T() {
      return this.Z;
   }

   public final float y() {
      return this.G;
   }

   public final boolean k() {
      return this.a;
   }

   public final float B() {
      return this.S;
   }

   public final boolean A() {
      return this.k;
   }

   @NotNull
   public final se o() {
      return this.e;
   }

   public final boolean Q() {
      return this.w;
   }

   public final boolean N() {
      return this.n;
   }

   public final int D() {
      return this.J;
   }

   public final boolean J() {
      return this.U;
   }

   public final float G() {
      return this.Y;
   }

   public final boolean R() {
      return this.q;
   }

   public final boolean i() {
      return this.A;
   }

   public final boolean c() {
      return this.s;
   }

   public final boolean C() {
      return this.r;
   }

   public final boolean f() {
      return this.m;
   }

   public final boolean z() {
      return this.B;
   }

   public final boolean M() {
      return this.p;
   }

   @NotNull
   public final gr F(
      long var1,
      @NotNull List var3,
      @NotNull Player var4,
      float var5,
      float var6,
      float var7,
      float var8,
      boolean var9,
      float var10,
      float var11,
      boolean var12,
      float var13,
      boolean var14,
      @NotNull se var15,
      boolean var16,
      boolean var17,
      int var18,
      boolean var19,
      float var20,
      boolean var21,
      boolean var22,
      boolean var23,
      boolean var24,
      boolean var25,
      boolean var26,
      boolean var27
   ) {
      var1 = c ^ var1;
      long lx = var1 ^ 127374434213943L;
      int ix = (int)((var1 ^ 127374434213943L) >>> 56);
      int jx = (int)((var1 ^ 127374434213943L) << 8 >>> 32);
      int kx = (int)(lx << 40 >>> 40);
      Intrinsics.checkNotNullParameter(var3, a<"m">(5170, 8437650366082143717L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"m">(11642, 7543429547855441057L ^ var1));
      Intrinsics.checkNotNullParameter(var15, a<"m">(22931, 9119675611942131806L ^ var1));
      return new gr(
         (byte)ix,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         jx,
         var13,
         kx,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23,
         var24,
         var25,
         var26,
         var27
      );
   }

   public static gr U(
      gr param0,
      List param1,
      Player param2,
      float param3,
      float param4,
      float param5,
      int param6,
      float param7,
      boolean param8,
      float param9,
      float param10,
      boolean param11,
      float param12,
      boolean param13,
      se param14,
      boolean param15,
      boolean param16,
      int param17,
      boolean param18,
      float param19,
      boolean param20,
      boolean param21,
      boolean param22,
      boolean param23,
      char param24,
      boolean param25,
      boolean param26,
      boolean param27,
      short param28,
      int param29,
      Object param30
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/gr.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long ix = c ^ 70188910632585L;
      boolean flag = this.p;
      boolean flag1 = this.B;
      boolean flag2 = this.m;
      boolean flag3 = this.r;
      boolean flag4 = this.s;
      boolean flag5 = this.A;
      boolean flag6 = this.q;
      float fx = this.Y;
      boolean flag7 = this.U;
      int jx = this.J;
      boolean flag8 = this.n;
      boolean flag9 = this.w;
      se se = this.e;
      boolean flag10 = this.k;
      float f1 = this.S;
      boolean flag11 = this.a;
      float f2 = this.G;
      float f3 = this.Z;
      boolean flag12 = this.b;
      float f4 = this.i;
      float f5 = this.o;
      float f6 = this.E;
      float f7 = this.K;
      Player player = this.Q;
      List list = this.R;
      return a<"m">(1714, 5403052699307430012L ^ ix)
         + list
         + a<"m">(9625, 8850102717015192415L ^ ix)
         + player
         + a<"m">(3100, 6846386163624565443L ^ ix)
         + f7
         + a<"m">(9805, 9015121284472959111L ^ ix)
         + f6
         + a<"m">(19455, 3313541479845076282L ^ ix)
         + f5
         + a<"m">(8579, 6550290234759444317L ^ ix)
         + f4
         + a<"m">(20347, 8937743144296126880L ^ ix)
         + flag12
         + a<"m">(18241, 5772803982418547089L ^ ix)
         + f3
         + a<"m">(22606, 7633993382559256214L ^ ix)
         + f2
         + a<"m">(27193, 4166283625106423024L ^ ix)
         + flag11
         + a<"m">(29201, 2307590776101315795L ^ ix)
         + f1
         + a<"m">(17093, 8305439248275969033L ^ ix)
         + flag10
         + a<"m">(23043, 9030665242164726998L ^ ix)
         + se
         + a<"m">(14721, 8550335492336381787L ^ ix)
         + flag9
         + a<"m">(22458, 8611738493899342188L ^ ix)
         + flag8
         + a<"m">(1104, 1747335656743752324L ^ ix)
         + jx
         + a<"m">(13358, 9048609678250599139L ^ ix)
         + flag7
         + a<"m">(11355, 6501894162899991178L ^ ix)
         + fx
         + a<"m">(17533, 6861047026310124210L ^ ix)
         + flag6
         + a<"m">(9248, 4153146027921273597L ^ ix)
         + flag5
         + a<"m">(3780, 7616023949898602511L ^ ix)
         + flag4
         + a<"m">(15152, 1607828833427811825L ^ ix)
         + flag3
         + a<"m">(19161, 433660945911979018L ^ ix)
         + flag2
         + a<"m">(28648, 1720246629077629224L ^ ix)
         + flag1
         + a<"m">(21206, 8209110622080566293L ^ ix)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = c ^ 9295330559874L;
      int kx = this.R.hashCode();
      kx = kx * b<"s">(26289, 6262044779763469902L ^ ix) + this.Q.hashCode();
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Float.hashCode(this.K);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Float.hashCode(this.E);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Float.hashCode(this.o);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Float.hashCode(this.i);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.b);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Float.hashCode(this.Z);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Float.hashCode(this.G);
      int[] aint1 = xm.a<"m">(6642456873120492547L, ix);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.a);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Float.hashCode(this.S);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.k);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + this.e.hashCode();
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.w);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.n);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Integer.hashCode(this.J);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.U);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Float.hashCode(this.Y);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.q);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.A);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.s);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.r);
      int[] aint = aint1;
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.m);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.B);
      kx = kx * b<"s">(15614, 3674502452359255056L ^ ix) + Boolean.hashCode(this.p);
      if (aint == null) {
         int jx = xm.a<"m">(6658397606122547836L, ix);
         xm.a<"m">(++jx, 6670736288971019655L, ix);
      }

      return kx;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/gr.txt]
   }

   static {
      long i1 = c ^ 55617153211584L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[31];
      int k1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/gr/2.txt>";
      int l1 = 3971 /* encrypted table #0, raw/blobs/gr/0.txt */;
      char c0 = '(';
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
                     d = astring;
                     f = new String[31];
                     l = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[24];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/gr/3.txt>";
                     int kx = 700 /* encrypted table #1, raw/blobs/gr/1.txt */;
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
                           long lx = j2;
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
                                    h = along;
                                    j = new Integer[24];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 sx = "\u00fc\f\u00f2\u00cb$\u00fa\u009b\u00ac\u00f9\u00d3 \u0089\u00f8c\u0083\u001a";
                                 kx = "\u00fc\f\u00f2\u00cb$\u00fa\u009b\u00ac\u00f9\u00d3 \u0089\u00f8c\u0083\u001a".length();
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

                  s1 = "\u00128\u00cd\u00bce$:\u00e7\u00f3\u00e5\u00cb\u0089\u0001\u00f1\u00f4\u000e\u000eJt\u0007\u0016\u0088\u00a3\u00d1tN\u009b/\u00d9\u0099W8(S\u00d5i\u00c7\u00f2+\u00edp\u00e0\u00d0\u00c1\u00b6Pk\u0017\u0019\u001b\u00013\u00d6\u00b2d%\u00f4\u0082\u0091\u00a3Al\u00bb^6\u0097\u00c3?\u00ea\u00f4&5\u00a3";
                  l1 = "\u00128\u00cd\u00bce$:\u00e7\u00f3\u00e5\u00cb\u0089\u0001\u00f1\u00f4\u000e\u000eJt\u0007\u0016\u0088\u00a3\u00d1tN\u009b/\u00d9\u0099W8(S\u00d5i\u00c7\u00f2+\u00edp\u00e0\u00d0\u00c1\u00b6Pk\u0017\u0019\u001b\u00013\u00d6\u00b2d%\u00f4\u0082\u0091\u00a3Al\u00bb^6\u0097\u00c3?\u00ea\u00f4&5\u00a3"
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4708;
      if (f[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/gr", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         f[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[ix];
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
         throw new RuntimeException("su/catlean/gr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13634;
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])l.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/gr", exception);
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
         throw new RuntimeException("su/catlean/gr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
