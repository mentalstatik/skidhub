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
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.enums.k;
import su.catlean.net.su;

@Serializable
public final class ve {
   @NotNull
   public static final uf v;
   @NotNull
   private String D;
   @NotNull
   private String A;
   private int V;
   @NotNull
   private String j;
   @NotNull
   private String f;
   private boolean k;
   private int J;
   private static int q;
   private static final long a = xf.a(6018004730133914442L, 7069785750092071863L, MethodHandles.lookup().lookupClass()).a(215518695150055L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] g;
   private static final Map h;

   public ve(@NotNull String var1, @NotNull String var2, int var3, @NotNull String var4, long var5, @NotNull String var7, boolean var8, int var9) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var1, a<"j">(26730, 936630265945533345L ^ var5));
      Intrinsics.checkNotNullParameter(var2, a<"j">(31110, 3593208364161055306L ^ var5));
      Intrinsics.checkNotNullParameter(var4, a<"j">(13017, 2322292299119980823L ^ var5));
      Intrinsics.checkNotNullParameter(var7, a<"j">(16435, 35903367532545020L ^ var5));
      super();
      this.D = var1;
      this.A = var2;
      this.V = var3;
      this.j = var4;
      this.f = var7;
      this.k = var8;
      this.J = var9;
   }

   public ve(
      String var1,
      String var2,
      int var3,
      String var4,
      String var5,
      int var6,
      boolean var7,
      int var8,
      int var9,
      short var10,
      int var11,
      DefaultConstructorMarker var12
   ) {
      long i = ((long)var6 << 32 | (long)var10 << 48 >>> 32 | (long)var11 << 48 >>> 48) ^ a;
      long jx = i ^ 31575392151389L;
      if ((var9 & b<"l">(4862, 2790761265329795309L ^ i)) != 0) {
         var8 = -1;
      }

      this(var1, var2, var3, var4, jx, var5, var7, var8);
   }

   @NotNull
   public final String Y() {
      return this.D;
   }

   public final void Q(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"j">(11825, 5462813843430884504L ^ var1));
      this.D = var3;
   }

   @NotNull
   public final String D() {
      return this.A;
   }

   public final void u(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"j">(11825, 5462739837293204917L ^ var2));
      this.A = var1;
   }

   public final int c() {
      return this.V;
   }

   public final void I(int var1) {
      this.V = var1;
   }

   @NotNull
   public final String L() {
      return this.j;
   }

   public final void a(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"j">(26325, 3863465733721260184L ^ var1));
      this.j = var3;
   }

   @NotNull
   public final String k() {
      return this.f;
   }

   public final void I(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"j">(11825, 5462810537753437001L ^ var1));
      this.f = var3;
   }

   public final boolean E() {
      return this.k;
   }

   public final void m(boolean var1) {
      this.k = var1;
   }

   public final int I() {
      return this.J;
   }

   public final void X(int var1) {
      this.J = var1;
   }

   /** @deprecated */
   @Transient
   public static void W() {
   }

   @NotNull
   public final String Z() {
      return this.D;
   }

   @NotNull
   public final String U() {
      return this.A;
   }

   public final int o() {
      return this.V;
   }

   @NotNull
   public final String M() {
      return this.j;
   }

   @NotNull
   public final String x() {
      return this.f;
   }

   public final boolean q() {
      return this.k;
   }

   public final int S() {
      return this.J;
   }

   @NotNull
   public final ve t(@NotNull String var1, @NotNull String var2, int var3, @NotNull String var4, @NotNull String var5, boolean var6, int var7, long var8) {
      var8 = a ^ var8;
      long i = var8 ^ 82693001670791L;
      Intrinsics.checkNotNullParameter(var1, a<"j">(32005, 3416079610136649220L ^ var8));
      Intrinsics.checkNotNullParameter(var2, a<"j">(23161, 233685456532240764L ^ var8));
      Intrinsics.checkNotNullParameter(var4, a<"j">(32541, 2921620089048816669L ^ var8));
      Intrinsics.checkNotNullParameter(var5, a<"j">(16544, 2806316989666452387L ^ var8));
      return new ve(var1, var2, var3, var4, i, var5, var6, var7);
   }

   public static ve s(
      ve param0, String param1, String param2, int param3, String param4, long param5, String param7, boolean param8, int param9, int param10, Object param11
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ve.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 134746671439160L;
      int jx = this.J;
      boolean flag = this.k;
      String s = this.f;
      String s1 = this.j;
      int kx = this.V;
      String s2 = this.A;
      String s3 = this.D;
      return a<"j">(28876, 2826503678915947271L ^ i)
         + s3
         + a<"j">(75, 4104749347495173010L ^ i)
         + s2
         + a<"j">(721, 5428705891194460423L ^ i)
         + kx
         + a<"j">(31965, 8484262968360544009L ^ i)
         + s1
         + a<"j">(25737, 2290052560887627604L ^ i)
         + s
         + a<"j">(6257, 8828729979988165540L ^ i)
         + flag
         + a<"j">(25163, 8389527762207816091L ^ i)
         + jx
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 54691620332823L;
      int kx = this.D.hashCode();
      kx = kx * b<"l">(29852, 4575971444674331055L ^ i) + this.A.hashCode();
      int l = xm.a<"m">(-5438952234267824463L, i);
      kx = kx * b<"l">(6357, 2966093424603327975L ^ i) + Integer.hashCode(this.V);
      kx = kx * b<"l">(6357, 2966093424603327975L ^ i) + this.j.hashCode();
      kx = kx * b<"l">(6357, 2966093424603327975L ^ i) + this.f.hashCode();
      kx = kx * b<"l">(6357, 2966093424603327975L ^ i) + Boolean.hashCode(this.k);
      int jx = l;
      kx = kx * b<"l">(6357, 2966093424603327975L ^ i) + Integer.hashCode(this.J);

      try {
         if (xm.a<"m">(-5448597167438378200L, i) != 0) {
            xm.a<"m">(++jx, -5434048537892587263L, i);
         }

         return kx;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -5418881848986014738L, i);
      }
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ve.txt]
   }

   @JvmStatic
   public static final void v(ve var0, CompositeEncoder var1, SerialDescriptor var2) {
      var1.encodeStringElement(var2, 0, var0.D);
      var1.encodeStringElement(var2, 1, var0.A);
      var1.encodeIntElement(var2, 2, var0.V);
      var1.encodeStringElement(var2, 3, var0.j);
      var1.encodeStringElement(var2, 4, var0.f);
      var1.encodeBooleanElement(var2, 5, var0.k);
   }

   public ve(int var1, String var2, String var3, int var4, String var5, String var6, boolean var7, long var8, SerializationConstructorMarker var10) {
      var8 = a ^ var8;
      if (b<"l">(21333, 4568864104783057063L ^ var8) != (b<"l">(21531, 3026057914278844395L ^ var8) & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, b<"l">(21531, 3026057914278844395L ^ var8), lc.w.getDescriptor());
      }

      super();
      this.D = var2;
      this.A = var3;
      this.V = var4;
      this.j = var5;
      this.f = var6;
      this.k = var7;
      this.J = -1;
   }

   static {
      long l1 = a ^ 22690763437164L;
      xm.a<"m">(99, 7344602140462065786L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[17];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ve/1.txt>";
      int k1 = 1273 /* encrypted table #0, raw/blobs/ve/0.txt */;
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
                     c = new String[17];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[9];
                     int jx = 0;
                     String s = "\u00eb \u00c0\u00c0\u0090\u001fmr_\u001d\r\u00de'\u001b\u00ba\u0005\u001eM\u00b9\u0012\u00ae?oh\u00f3\u00c0X\u009b\u009a\u00d85\u0005I\u00f1%\u00a9<\u00dcb\u0003\u00ffS[Z\u00dd.\u00e7^\u008cwIKz\u0088e ";
                     int kx = "\u00eb \u00c0\u00c0\u0090\u001fmr_\u001d\r\u00de'\u001b\u00ba\u0005\u001eM\u00b9\u0012\u00ae?oh\u00f3\u00c0X\u009b\u009a\u00d85\u0005I\u00f1%\u00a9<\u00dcb\u0003\u00ffS[Z\u00dd.\u00e7^\u008cwIKz\u0088e "
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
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
                                    e = along;
                                    g = new Integer[9];
                                    v = new uf(null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "\u00ad\u00a6\u00e1X\u0093\u00bb\u00f3\u0001\u009c\u00ad\u001a^\u00e2\u001b*\u00ac";
                                 kx = "\u00ad\u00a6\u00e1X\u0093\u00bb\u00f3\u0001\u009c\u00ad\u001a^\u00e2\u001b*\u00ac".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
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
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "a)12\u00f9\u00e0|\u0083J\u008ej\u008eb\u00fb\u00b53 z\u0013\u00c4\u00eb\u0005\u0089\u008d\u00cb[\u0011\u00db\u008f{\u009cI\u00d9\u00dd\u00882d\u00ab \u00c6\u008b\u00f8C\u008d\u00bd\u00e2m\u00f6\u0099";
                  k1 = "a)12\u00f9\u00e0|\u0083J\u008ej\u008eb\u00fb\u00b53 z\u0013\u00c4\u00eb\u0005\u0089\u008d\u00cb[\u0011\u00db\u008f{\u009cI\u00d9\u00dd\u00882d\u00ab \u00c6\u008b\u00f8C\u008d\u00bd\u00e2m\u00f6\u0099"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void l(int var0) {
      q = var0;
   }

   public static int H() {
      return q;
   }

   public static int T() {
      int i = H();

      try {
         return i == 0 ? 122 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 5798;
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
            throw new RuntimeException("su/catlean/ve", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
      long jx = (Long)var3[1];
      String s = a(i, jx);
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
         throw new RuntimeException("su/catlean/ve" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 16486;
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
         long jx = e[i];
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
            throw new RuntimeException("su/catlean/ve", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = kx;
      }

      return g[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = b(i, jx);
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
         throw new RuntimeException("su/catlean/ve" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
