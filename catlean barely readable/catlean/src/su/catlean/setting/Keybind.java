package su.catlean.setting;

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
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.pu;
import su.catlean.net.su;

@Serializable
public final class Keybind {
   @NotNull
   public static final pu C;
   private int b;
   private boolean e;
   private boolean s;
   private static String o;
   private static final long a = xf.a(97318225009851694L, -514760290364192905L, MethodHandles.lookup().lookupClass()).a(159470562697761L);
   private static final String[] c;
   private static final String[] d;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   public Keybind(int var1, boolean var2, boolean var3) {
      this.b = var1;
      this.e = var2;
      this.s = var3;
   }

   public Keybind(int var1, long var2, boolean var4, boolean var5, int var6, DefaultConstructorMarker var7) {
      var2 = a ^ var2;
      if ((var6 & 1) != 0) {
         var1 = -1;
      }

      if ((var6 & 2) != 0) {
         var4 = false;
      }

      if ((var6 & 4) != 0) {
         var5 = false;
      }

      this(var1, var4, var5);
   }

   public final int d() {
      return this.b;
   }

   public final void q(int var1) {
      this.b = var1;
   }

   public final boolean y() {
      return this.e;
   }

   public final void e(boolean var1) {
      this.e = var1;
   }

   public final boolean v() {
      return this.s;
   }

   public final void s(boolean var1) {
      this.s = var1;
   }

   public final int Y() {
      return this.b;
   }

   public final boolean l() {
      return this.e;
   }

   public final boolean U() {
      return this.s;
   }

   @NotNull
   public final Keybind u(int var1, boolean var2, boolean var3) {
      return new Keybind(var1, var2, var3);
   }

   public static Keybind v(long param0, dd param2, int param3, boolean param4, boolean param5, int param6, Object param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Keybind.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 93377384875056L;
      boolean flag = this.s;
      boolean flag1 = this.e;
      int j = this.b;
      return a<"y">(15617, 628345363161490358L ^ ix)
         + j
         + a<"y">(18852, 9189829591159985937L ^ ix)
         + flag1
         + a<"y">(22534, 4791111704914839218L ^ ix)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 113078432562112L;
      int j = Integer.hashCode(this.b);
      j = j * b<"j">(13207, 5545442897348485570L ^ ix) + Boolean.hashCode(this.e);
      return j * b<"j">(6371, 2438103389979986613L ^ ix) + Boolean.hashCode(this.s);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Keybind.txt]
   }

   @JvmStatic
   public static final void N(Keybind param0, CompositeEncoder param1, SerialDescriptor param2, char param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Keybind.txt]
   }

   public Keybind(int param1, int param2, long param3, boolean param5, boolean param6, short param7, SerializationConstructorMarker param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Keybind.txt]
   }

   public Keybind(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 63710397165461L;
      this(0, ix, false, false, b<"j">(8331, 394032860204268108L ^ var1), null);
   }

   static {
      long i2 = a ^ 2548637609660L;
      xm.a<"m">(null, -9046795874720290344L, i2);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(i2 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int k1 = 0;
      String s1 = "\u00e8$\u00ee\u00f9\u0083\u00d8\t\u0019v\u0007_\u0005\u00c9zn9 \u0018*\u00d7zD\u000b\u0098s\u008f\u00c8\u00f1D\u008d\u00db\u0089\u0082\u00a0\u00c9\u00fb\u00a8\u00cd9p\u0081\u0005\u0005D\u0084\u00bc\u00ab\u0099Z\u0018\u00b2\u00b9\t\u00d4\u0086gb\u00b4j\u00ef9\u0093]QFr?ERDwM\u00f8\u00e0";
      int l1 = "\u00e8$\u00ee\u00f9\u0083\u00d8\t\u0019v\u0007_\u0005\u00c9zn9 \u0018*\u00d7zD\u000b\u0098s\u008f\u00c8\u00f1D\u008d\u00db\u0089\u0082\u00a0\u00c9\u00fb\u00a8\u00cd9p\u0081\u0005\u0005D\u0084\u00bc\u00ab\u0099Z\u0018\u00b2\u00b9\t\u00d4\u0086gb\u00b4j\u00ef9\u0093]QFr?ERDwM\u00f8\u00e0"
         .length();
      char c0 = 16;
      int j1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++j1, j1 + c0).getBytes("ISO-8859-1"));
         String s2 = a(abyte2).intern();
         int j2 = -1;
         astring[k1++] = s2;
         if ((j1 += c0) >= l1) {
            c = astring;
            d = new String[3];
            i = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int ix = 1; ix < 8; ix++) {
               abyte3[ix] = (byte)(i2 << ix * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[3];
            int j = 0;
            String sx = "`\u00b3\u00e6\u00dc\u00d7\u0006^\u0006Tx\u00d0\u000b=\u00b5\u00e3\u00cf\u0003\u00c7\u00e2\u00bb\u00a1\u000f_q";
            int k = "`\u00b3\u00e6\u00dc\u00d7\u0006^\u0006Tx\u00d0\u000b=\u00b5\u00e3\u00cf\u0003\u00c7\u00e2\u00bb\u00a1\u000f_q".length();
            byte b0 = 0;

            do {
               j2 = b0;
               b0 += 8;
               byte[] abyte = sx.substring(j2, b0).getBytes("ISO-8859-1");
               j2 = j++;
               long l = (abyte[0] & 255L) << 56
                  | (abyte[1] & 255L) << 48
                  | (abyte[2] & 255L) << 40
                  | (abyte[3] & 255L) << 32
                  | (abyte[4] & 255L) << 24
                  | (abyte[5] & 255L) << 16
                  | (abyte[6] & 255L) << 8
                  | abyte[7] & 255L;
               byte[] abyte1 = cipher.doFinal(
                  new byte[]{
                     (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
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
               byte b1 = -1;
               along[j2] = k2;
            } while (b0 < k);

            g = along;
            h = new Integer[3];
            C = new pu(null);
            return;
         }

         c0 = s1.charAt(j1);
      }
   }

   public static void H(String var0) {
      o = var0;
   }

   public static String o() {
      return o;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14211;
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
            throw new RuntimeException("su/catlean/dd", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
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
         throw new RuntimeException("su/catlean/dd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1170;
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
         long j = g[ix];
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
            throw new RuntimeException("su/catlean/dd", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(ix, j);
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
         throw new RuntimeException("su/catlean/dd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
