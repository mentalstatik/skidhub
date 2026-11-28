package su.catlean.model;

import java.awt.Color;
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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class zo {
   @NotNull
   public static final zo p;
   @NotNull
   private static ng M;
   @NotNull
   private static final ch b;
   @NotNull
   private static Color Z;
   @NotNull
   private static Color K;
   @NotNull
   private static Color f;
   @NotNull
   private static Color E;
   @NotNull
   private static Color q;
   @NotNull
   private static Color Q;
   @NotNull
   private static Color h;
   @NotNull
   private static Color I;
   @NotNull
   private static Color L;
   @NotNull
   private static Color j;
   @NotNull
   private static Color w;
   @NotNull
   private static Color T;
   @NotNull
   private static Color B;
   private static int[] k;
   private static final long a = xf.a(201584238546620348L, -7373035594927474294L, MethodHandles.lookup().lookupClass()).a(79412195070826L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map l;

   private zo() {
   }

   @NotNull
   public final Color L() {
      return Z;
   }

   public final void f(@NotNull Color var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"w">(7943, 139709284026474114L ^ var2));
      Z = var1;
   }

   @NotNull
   public final Color U() {
      return K;
   }

   public final void o(short var1, int var2, short var3, @NotNull Color var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var4, a<"w">(18202, 8654952223278311551L ^ ix));
      K = var4;
   }

   @NotNull
   public final Color P() {
      return f;
   }

   public final void O(@NotNull Color var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"w">(7943, 139720785940159010L ^ var2));
      f = var1;
   }

   @NotNull
   public final Color h() {
      return E;
   }

   public final void S(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"w">(7943, 139732164358727542L ^ var1));
      E = var3;
   }

   @NotNull
   public final Color T() {
      return q;
   }

   public final void j(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"w">(7943, 139616253336269311L ^ var1));
      q = var3;
   }

   @NotNull
   public final Color b() {
      return Q;
   }

   public final void P(@NotNull Color var1, long var2, int var4) {
      long ix = (var2 << 32 | (long)var4 << 32 >>> 32) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"w">(7943, 139717998186563909L ^ ix));
      Q = var1;
   }

   @NotNull
   public final Color k() {
      return h;
   }

   public final void R(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"w">(7943, 139626381972123856L ^ var1));
      h = var3;
   }

   @NotNull
   public final Color Y() {
      return I;
   }

   public final void E(@NotNull Color var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"w">(7943, 139714528982414584L ^ var2));
      I = var1;
   }

   @NotNull
   public final Color r() {
      return L;
   }

   public final void q(@NotNull Color var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"w">(7943, 139720459166024402L ^ var2));
      L = var1;
   }

   @NotNull
   public final Color G() {
      return j;
   }

   public final void l(@NotNull Color var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"w">(7943, 139654554875760951L ^ var2));
      j = var1;
   }

   @NotNull
   public final Color e() {
      return w;
   }

   public final void V(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"w">(7943, 139741834346971613L ^ var1));
      w = var3;
   }

   @NotNull
   public final Color l() {
      return T;
   }

   public final void D(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"w">(7943, 139692858370812275L ^ var1));
      T = var3;
   }

   @NotNull
   public final Color I() {
      return B;
   }

   public final void L(@NotNull Color var1, long var2, int var4) {
      long ix = (var2 << 32 | (long)var4 << 32 >>> 32) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"w">(7943, 139690812738858665L ^ ix));
      B = var1;
   }

   public final void Y(long var1, @NotNull ng var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 47184601930854L;
      long jx = var1 ^ 111945908120029L;
      long kx = var1 ^ 40340095868480L;
      long lx = (var1 ^ 127032669023907L) >>> 16;
      int i1 = (int)((var1 ^ 127032669023907L) << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var3, a<"w">(18064, 1750844125351569553L ^ var1));
      M = un.W.h().u(ix);
      un.W.h().v(var3, jx);
      un.W.Z().i(lx, (char)i1).c(var3.X(), kx);
      b.p(0.0F);
   }

   public final void a(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zo.txt]
   }

   @NotNull
   public final Color P(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zo.txt]
   }

   @NotNull
   public final Map v(long var1, @NotNull ng var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"w">(7172, 8132633049760274230L ^ var1));
      boolean flag1 = false;
      Pair[] apair = new Pair[b<"m">(20347, 5085867951268751084L ^ var1)];
      apair[0] = TuplesKt.to(a<"w">(6233, 8695803769030251385L ^ var1), var3.y());
      apair[1] = TuplesKt.to(a<"w">(19501, 1110047009169622814L ^ var1), var3.h());
      apair[2] = TuplesKt.to(a<"w">(24905, 1208120028946295410L ^ var1), var3.J());
      boolean flag2 = xm.a<"m">(8966590446289900787L, var1);
      apair[3] = TuplesKt.to(a<"w">(20464, 6806515234618066126L ^ var1), var3.z());
      boolean flag = flag2;
      apair[4] = TuplesKt.to(a<"w">(23892, 8832522663831590510L ^ var1), var3.m());
      apair[5] = TuplesKt.to(a<"w">(9666, 5897905988910690039L ^ var1), var3.T());
      apair[b<"m">(21814, 8646324045415152805L ^ var1)] = TuplesKt.to(a<"w">(21416, 7331379954646603920L ^ var1), var3.P());
      apair[b<"m">(10885, 898671712060801809L ^ var1)] = TuplesKt.to(a<"w">(16751, 5648579043026127455L ^ var1), var3.c());
      apair[b<"m">(3479, 3087271899747755009L ^ var1)] = TuplesKt.to(a<"w">(10166, 5785847878299004032L ^ var1), var3.D());
      apair[b<"m">(13383, 6611144595609853398L ^ var1)] = TuplesKt.to(a<"w">(25247, 1881502734601349539L ^ var1), var3.G());
      apair[b<"m">(26416, 3560216768942689967L ^ var1)] = TuplesKt.to(a<"w">(18045, 2931516583325224258L ^ var1), var3.l());
      apair[b<"m">(26549, 7811267438568853035L ^ var1)] = TuplesKt.to(a<"w">(7249, 5602857323638232933L ^ var1), var3.N());
      Map map = MapsKt.mapOf(apair);
      if (flag) {
         int ix = xm.a<"m">(9030571016870873928L, var1);
         xm.a<"m">(++ix, 9054309385007068339L, var1);
      }

      return map;
   }

   static {
      long k2 = a ^ 92288646188727L;
      long l2 = k2 ^ 136586952142659L;
      long i3 = k2 ^ 128958134355545L;
      int[] aint = new int[4];
      xm.a<"m">(aint, -1441168267189705718L, k2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k2 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[17];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/zo/1.txt>";
      int j2 = 1418 /* encrypted table #0, raw/blobs/zo/0.txt */;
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
                     c = astring;
                     d = new String[17];
                     l = new HashMap(13);
                     Cipher cipher1;
                     Cipher cipher4 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int lx = 1; lx < 8; lx++) {
                        abyte4[lx] = (byte)(k2 << lx * 8 >>> 56);
                     }

                     cipher4.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[10];
                     int i1 = 0;
                     String s = "\u0081W\u009e\u0095\u00e4+1\u00ee\u0094\u0014\u00cc\u00c4/+\u00f7A@e\u00fe\u0084\u0005\u00b3\u00ec\u00deuA\u00e4\u00c1\u00ab[\u00fd\u00cc8H\u009f\u0017\u00aeK\u00ee\u00e1\u00a2Q\u00ec\u009a'v\u008bMS\u00eb\u00b4\u0018~\"\u001b\u0092\u00ec%=\u00e6\u0000U\u0016\u008e";
                     int j1 = "\u0081W\u009e\u0095\u00e4+1\u00ee\u0094\u0014\u00cc\u00c4/+\u00f7A@e\u00fe\u0084\u0005\u00b3\u00ec\u00deuA\u00e4\u00c1\u00ab[\u00fd\u00cc8H\u009f\u0017\u00aeK\u00ee\u00e1\u00a2Q\u00ec\u009a'v\u008bMS\u00eb\u00b4\u0018~\"\u001b\u0092\u00ec%=\u00e6\u0000U\u0016\u008e"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        j4 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(j4, b0).getBytes("ISO-8859-1");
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
                                    g = along;
                                    i = new Integer[10];
                                    Cipher cipher;
                                    Cipher cipher5 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int jx = 1; jx < 8; jx++) {
                                       abyte4[jx] = (byte)(k2 << jx * 8 >>> 56);
                                    }

                                    cipher5.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long kx = 7264670203750435178L;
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
                                    p = new zo();
                                    M = m1.Y();
                                    b = new ch(i3, yr.OUT_EXPO, ix);
                                    Color color = Color.WHITE;
                                    Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"w">(8355, 5317475962516454795L ^ k2));
                                    Z = color;
                                    K = un.W.h().u(l2).y();
                                    f = un.W.h().u(l2).h();
                                    E = un.W.h().u(l2).J();
                                    q = un.W.h().u(l2).z();
                                    Q = un.W.h().u(l2).m();
                                    h = un.W.h().u(l2).T();
                                    I = un.W.h().u(l2).P();
                                    L = un.W.h().u(l2).c();
                                    j = un.W.h().u(l2).D();
                                    w = un.W.h().u(l2).G();
                                    T = un.W.h().u(l2).l();
                                    B = un.W.h().u(l2).N();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = i4;
                                 if (b0 < j1) {
                                    continue label46;
                                 }

                                 s = "\u00e3\u00bc?A\u00e58$\u00aa\u00de\u00ee\\\u0018:\u00bd\u0087\u00e8";
                                 j1 = "\u00e3\u00bc?A\u00e58$\u00aa\u00de\u00ee\\\u0018:\u00bd\u0087\u00e8".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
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

                  s1 = "\u00dd\f\u0013\u0018\u00d22\u0004\u008a\u00b9\u0010\u0006e\u0004\u00a6\u00ec\u0003\u00ab\u00f9&\u00ca\u0098\u00af\u00d3\u00ac\u00fb\u009b\u00ddP\u00c0\u00d5\u001c\u00e9\u0010#\u00f4{*\u00d3\u0003]R\u007f7\u00da&\u00f2s\u00b8\u00f6";
                  j2 = "\u00dd\f\u0013\u0018\u00d22\u0004\u008a\u00b9\u0010\u0006e\u0004\u00a6\u00ec\u0003\u00ab\u00f9&\u00ca\u0098\u00af\u00d3\u00ac\u00fb\u009b\u00ddP\u00c0\u00d5\u001c\u00e9\u0010#\u00f4{*\u00d3\u0003]R\u007f7\u00da&\u00f2s\u00b8\u00f6"
                     .length();
                  c0 = ' ';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            j4 = 0;
         }
      }
   }

   public static void g(int[] var0) {
      k = var0;
   }

   public static int[] d() {
      return k;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30632;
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
            throw new RuntimeException("su/catlean/zo", exception);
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
         throw new RuntimeException("su/catlean/zo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 21774;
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
         long jx = g[ix];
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
            throw new RuntimeException("su/catlean/zo", exception);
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
         throw new RuntimeException("su/catlean/zo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
