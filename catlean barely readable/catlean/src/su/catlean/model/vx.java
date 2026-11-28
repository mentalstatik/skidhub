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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class vx implements ze {
   @NotNull
   public static final im L;
   @NotNull
   private String e;
   @NotNull
   private Keybind K;
   private boolean l;
   @NotNull
   private String R;
   private boolean P;
   private static String[] b;
   private static final long a = xf.a(739939432712720043L, 5805518212137815812L, MethodHandles.lookup().lookupClass()).a(111421465002543L);
   private static final String[] c;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   public vx(@NotNull String var1, @NotNull Keybind var2, boolean var3, @NotNull String var4, long var5, boolean var7) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var1, a<"l">(22258, 3160705827491623697L ^ var5));
      Intrinsics.checkNotNullParameter(var2, a<"l">(8767, 313866465387005909L ^ var5));
      Intrinsics.checkNotNullParameter(var4, a<"l">(22065, 8738444734320653265L ^ var5));
      super();
      this.e = var1;
      this.K = var2;
      this.l = var3;
      this.R = var4;
      this.P = var7;
   }

   @NotNull
   @Override
   public String s() {
      return this.e;
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, a<"l">(9837, 1031514557947403139L ^ var2));
      this.e = var1;
   }

   @NotNull
   @Override
   public Keybind T() {
      return this.K;
   }

   @Override
   public void s(long var1, @NotNull Keybind var3) {
      Intrinsics.checkNotNullParameter(var3, a<"l">(9837, 1031487321759610648L ^ var1));
      this.K = var3;
   }

   @Override
   public boolean B() {
      return this.l;
   }

   @Override
   public void v(boolean var1) {
      this.l = var1;
   }

   @NotNull
   public final String v() {
      return this.R;
   }

   public final void D(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"l">(7571, 4975531605483734214L ^ var2));
      this.R = var1;
   }

   public final boolean G() {
      return this.P;
   }

   public final void D(boolean var1) {
      this.P = var1;
   }

   @NotNull
   public final String u() {
      return this.e;
   }

   @NotNull
   public final Keybind R() {
      return this.K;
   }

   public final boolean h() {
      return this.l;
   }

   @NotNull
   public final String q() {
      return this.R;
   }

   public final boolean n() {
      return this.P;
   }

   @NotNull
   public final vx J(@NotNull String var1, long var2, @NotNull Keybind var4, boolean var5, @NotNull String var6, boolean var7) {
      var2 = a ^ var2;
      long ix = var2 ^ 44599808961581L;
      Intrinsics.checkNotNullParameter(var1, a<"l">(11741, 6395123962866008394L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"l">(15827, 3398527064102703432L ^ var2));
      Intrinsics.checkNotNullParameter(var6, a<"l">(4927, 8822396831145181103L ^ var2));
      return new vx(var1, var4, var5, var6, ix, var7);
   }

   public static vx f(vx param0, String param1, dd param2, boolean param3, String param4, boolean param5, int param6, Object param7, long param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vx.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 81945369306855L;
      boolean flag = this.P;
      String s = this.R;
      boolean flag1 = this.l;
      Keybind dd = this.K;
      String s1 = this.e;
      return a<"l">(26421, 8112238245567768159L ^ ix)
         + s1
         + a<"l">(24323, 6174897828018691695L ^ ix)
         + dd
         + a<"l">(30458, 2957664295409301401L ^ ix)
         + flag1
         + a<"l">(17669, 311946059323245677L ^ ix)
         + s
         + a<"l">(5199, 7035335111846057252L ^ ix)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 73268321842717L;
      int jx = this.e.hashCode();
      jx = jx * b<"a">(6440, 8718229892104130581L ^ ix) + this.K.hashCode();
      jx = jx * b<"a">(4890, 8087841383752210982L ^ ix) + Boolean.hashCode(this.l);
      jx = jx * b<"a">(4890, 8087841383752210982L ^ ix) + this.R.hashCode();
      return jx * b<"a">(4890, 8087841383752210982L ^ ix) + Boolean.hashCode(this.P);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vx.txt]
   }

   @JvmStatic
   public static final void t(vx var0, CompositeEncoder var1, SerialDescriptor var2) {
      var1.encodeStringElement(var2, 0, var0.s());
      var1.encodeSerializableElement(var2, 1, kf.f, var0.T());
      var1.encodeBooleanElement(var2, 2, var0.B());
      var1.encodeStringElement(var2, 3, var0.R);
      var1.encodeBooleanElement(var2, 4, var0.P);
   }

   public vx(int var1, String var2, dd var3, boolean var4, String var5, boolean var6, long var7, SerializationConstructorMarker var9) {
      var7 = a ^ var7;
      if (b<"a">(4890, 8087777035714653555L ^ var7) != (b<"a">(4890, 8087777035714653555L ^ var7) & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, b<"a">(4890, 8087777035714653555L ^ var7), la.a.getDescriptor());
      }

      super();
      this.e = var2;
      this.K = var3;
      this.l = var4;
      this.R = var5;
      this.P = var6;
   }

   static {
      long l1 = a ^ 57062607700256L;
      String[] astring1 = new String[3];
      xm.a<"m">(astring1, -6532941646373496010L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/vx/1.txt>";
      int k1 = 855 /* encrypted table #0, raw/blobs/vx/0.txt */;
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
                     f = new String[13];
                     j = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int jx = 0;
                     String s = "sX\u0000\f\u00b5\u0005\u0019o\u00f5\u0096$\\ZP\u009f%";
                     int k = "sX\u0000\f\u00b5\u0005\u0019o\u00f5\u0096$\\ZP\u009f%".length();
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
                                 if (b0 >= k) {
                                    h = along;
                                    i = new Integer[4];
                                    L = new im(null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00af-\u00c5\u00b8a\u00bd\u0091\u00b3\u00e6\u00d4\u001a#zD*\u00e7";
                                 k = "\u00af-\u00c5\u00b8a\u00bd\u0091\u00b3\u00e6\u00d4\u001a#zD*\u00e7".length();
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

                  s1 = "r[k\u0001\\\u00e7$5\u001c\u008a\u000b)\u00b05\u000b\n \u0098^\u0013;\u00cc\u00f5j\u00a2\u0086\u008d^\u00d8h\u00d2\u0090$\u00c3\u00bc\u00f0\u008cJ_\u009e\u00d0\u009ae]zD\u008a\u0081b";
                  k1 = "r[k\u0001\\\u00e7$5\u001c\u008a\u000b)\u00b05\u000b\n \u0098^\u0013;\u00cc\u00f5j\u00a2\u0086\u008d^\u00d8h\u00d2\u0090$\u00c3\u00bc\u00f0\u008cJ_\u009e\u00d0\u009ae]zD\u008a\u0081b"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void N(String[] var0) {
      b = var0;
   }

   public static String[] X() {
      return b;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 17116;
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
            throw new RuntimeException("su/catlean/vx", exception);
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
         f[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[ix];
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
         throw new RuntimeException("su/catlean/vx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6774;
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
         long jx = h[ix];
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
            throw new RuntimeException("su/catlean/vx", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(ix, jx);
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
         throw new RuntimeException("su/catlean/vx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
