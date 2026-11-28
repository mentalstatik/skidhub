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
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class zs {
   @NotNull
   public static final v_ T;
   @NotNull
   private String P;
   private int D;
   private int I;
   private int k;
   @NotNull
   private String a;
   private int e;
   private boolean R;
   private static int i;
   private static final long b = xf.a(117215545355488879L, -4003933309008314213L, MethodHandles.lookup().lookupClass()).a(187317154822302L);
   private static final String[] c;
   private static final String[] d;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map j;

   public zs(@NotNull String var1, int var2, int var3, int var4, @NotNull String var5, long var6, int var8, boolean var9) {
      var6 = b ^ var6;
      Intrinsics.checkNotNullParameter(var1, a<"t">(14611, 4481777704600701525L ^ var6));
      Intrinsics.checkNotNullParameter(var5, a<"t">(977, 3886184023836209301L ^ var6));
      super();
      this.P = var1;
      this.D = var2;
      this.I = var3;
      this.k = var4;
      this.a = var5;
      this.e = var8;
      this.R = var9;
   }

   public zs(String var1, int var2, int var3, int var4, long var5, String var7, int var8, boolean var9, int var10, DefaultConstructorMarker var11) {
      var5 = b ^ var5;
      long ix = var5 ^ 104238858742337L;
      if ((var10 & b<"c">(23988, 502605384230951290L ^ var5)) != 0) {
         var7 = a<"t">(19996, 7630195573863681160L ^ var5);
      }

      if ((var10 & b<"c">(513, 8502013382626379463L ^ var5)) != 0) {
         var8 = 0;
      }

      if ((var10 & b<"c">(21929, 4413867447010283884L ^ var5)) != 0) {
         var9 = true;
      }

      this(var1, var2, var3, var4, var7, ix, var8, var9);
   }

   @NotNull
   public final String M() {
      return this.P;
   }

   public final void Z(@NotNull String var1, short var2, int var3, int var4) {
      long ix = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var1, a<"t">(28390, 6889601130485578432L ^ ix));
      this.P = var1;
   }

   public final int T() {
      return this.D;
   }

   public final void Y(int var1) {
      this.D = var1;
   }

   public final int i() {
      return this.I;
   }

   public final void M(int var1) {
      this.I = var1;
   }

   public final int s() {
      return this.k;
   }

   public final void G(int var1) {
      this.k = var1;
   }

   @NotNull
   public final String d() {
      return this.a;
   }

   public final void P(long var1, @NotNull String var3, char var4) {
      long ix = (var1 << 16 | (long)var4 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var3, a<"t">(17433, 4140793874283765980L ^ ix));
      this.a = var3;
   }

   public final int e() {
      return this.e;
   }

   public final void z(int var1) {
      this.e = var1;
   }

   public final boolean K() {
      return this.R;
   }

   public final void P(boolean var1) {
      this.R = var1;
   }

   @NotNull
   public final String Q() {
      return this.P;
   }

   public final int g() {
      return this.D;
   }

   public final int N() {
      return this.I;
   }

   public final int X() {
      return this.k;
   }

   @NotNull
   public final String f() {
      return this.a;
   }

   public final int k() {
      return this.e;
   }

   public final boolean P() {
      return this.R;
   }

   @NotNull
   public final zs x(long var1, @NotNull String var3, int var4, int var5, int var6, @NotNull String var7, int var8, boolean var9) {
      var1 = b ^ var1;
      long ix = var1 ^ 33908106398820L;
      Intrinsics.checkNotNullParameter(var3, a<"t">(19786, 8155341494564203001L ^ var1));
      Intrinsics.checkNotNullParameter(var7, a<"t">(13563, 2985847543306080331L ^ var1));
      return new zs(var3, var4, var5, var6, var7, ix, var8, var9);
   }

   public static zs K(
      long param0, zs param2, String param3, int param4, int param5, int param6, String param7, int param8, boolean param9, int param10, Object param11
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zs.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long ix = b ^ 74428127826253L;
      boolean flag = this.R;
      int jx = this.e;
      String s = this.a;
      int kx = this.k;
      int l = this.I;
      int i1 = this.D;
      String s1 = this.P;
      return a<"t">(17255, 6808958143632657145L ^ ix)
         + s1
         + a<"t">(16926, 2061801049459182470L ^ ix)
         + i1
         + a<"t">(14805, 5763257328874958914L ^ ix)
         + l
         + a<"t">(2053, 2148367705183289756L ^ ix)
         + kx
         + a<"t">(13447, 3662184238307425563L ^ ix)
         + s
         + a<"t">(28959, 3862886541894318221L ^ ix)
         + jx
         + a<"t">(14940, 4748670196963718081L ^ ix)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = b ^ 76848299344749L;
      int l = xm.a<"m">(6418914626620448242L, ix);
      int kx = this.P.hashCode();
      int jx = l;
      kx = kx * b<"c">(6318, 8312740360729560398L ^ ix) + Integer.hashCode(this.D);
      kx = kx * b<"c">(12305, 4455106077387435507L ^ ix) + Integer.hashCode(this.I);
      kx = kx * b<"c">(12305, 4455106077387435507L ^ ix) + Integer.hashCode(this.k);
      kx = kx * b<"c">(12305, 4455106077387435507L ^ ix) + this.a.hashCode();
      kx = kx * b<"c">(12305, 4455106077387435507L ^ ix) + Integer.hashCode(this.e);
      kx = kx * b<"c">(12305, 4455106077387435507L ^ ix) + Boolean.hashCode(this.R);

      try {
         if (xm.a<"m">(6469952283609671299L, ix) != 0) {
            xm.a<"m">(++jx, 6421081777347208450L, ix);
         }

         return kx;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 6474150704953804130L, ix);
      }
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zs.txt]
   }

   @JvmStatic
   public static final void k(byte param0, zs param1, long param2, CompositeEncoder param4, SerialDescriptor param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zs.txt]
   }

   public zs(
      int param1,
      String param2,
      int param3,
      int param4,
      int param5,
      String param6,
      int param7,
      boolean param8,
      long param9,
      SerializationConstructorMarker param11
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zs.txt]
   }

   static {
      long l1 = b ^ 96573631467488L;
      xm.a<"m">(0, 6165799433597987215L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/zs/1.txt>";
      int k1 = 1105 /* encrypted table #0, raw/blobs/zs/0.txt */;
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
                     c = astring;
                     d = new String[15];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[13];
                     int jx = 0;
                     String s = "a\u00f6\f{|\u008e\u00d1-\t\u008e\u00e8\u008c\u0080\b\u00adf\bt\t\u00eb,\u0006mYd}.\u00ef\u00dc61P38\u00d6\u00e1Qe\n\u00b1\u0010\u00a1.\u0019\u00a7\u00d9O\u00a5\u0081U)\u009f7\u00ab\u00b0HZ\u00c5\u00f9c\t\u0086\u00b4\u009e\u00f0\u00ae\u00f4\u00cf]\u001bc\u0097\u00f8k7\u00ef\u0085#|\u00f6\u00da\b\u0007\u001c\u00d7[:\u0010";
                     int kx = "a\u00f6\f{|\u008e\u00d1-\t\u008e\u00e8\u008c\u0080\b\u00adf\bt\t\u00eb,\u0006mYd}.\u00ef\u00dc61P38\u00d6\u00e1Qe\n\u00b1\u0010\u00a1.\u0019\u00a7\u00d9O\u00a5\u0081U)\u009f7\u00ab\u00b0HZ\u00c5\u00f9c\t\u0086\u00b4\u009e\u00f0\u00ae\u00f4\u00cf]\u001bc\u0097\u00f8k7\u00ef\u0085#|\u00f6\u00da\b\u0007\u001c\u00d7[:\u0010"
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
                                    g = along;
                                    h = new Integer[13];
                                    T = new v_(null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "\u00dc\u008e\u00f3>\u00bf\r~\u009e\u00f1\u009c\u0091\u00b6\u001c Z\u008b";
                                 kx = "\u00dc\u008e\u00f3>\u00bf\r~\u009e\u00f1\u009c\u0091\u00b6\u001c Z\u008b".length();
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

                  s1 = "z\u00c6\u009fao\u0091\u0099\t-!\u0086\u0005\u00d3e\u008b\u00de %\u00e6}u\u0095\u00e6\u000e\u00ef\u00a5\u00ab\u00e9\u00f2$\u008d'\u00f4\u00a5\u00f5\u00a9\u00b8DK\u001e2\u0089*>F{\u00ddxI";
                  k1 = "z\u00c6\u009fao\u0091\u0099\t-!\u0086\u0005\u00d3e\u008b\u00de %\u00e6}u\u0095\u00e6\u000e\u00ef\u00a5\u00ab\u00e9\u00f2$\u008d'\u00f4\u00a5\u00f5\u00a9\u00b8DK\u001e2\u0089*>F{\u00ddxI"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void I(int var0) {
      i = var0;
   }

   public static int D() {
      return i;
   }

   public static int a() {
      int ix = D();

      try {
         return ix == 0 ? 121 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 844;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/zs", exception);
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
         throw new RuntimeException("su/catlean/zs" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 17694;
      if (h[ix] == null) {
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
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/zs", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = kx;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/zs" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
