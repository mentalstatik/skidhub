package su.catlean.config;

import java.io.File;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

public abstract class wb implements tb {
   @NotNull
   private final Json y;
   private static String f;
   private static final long b = xf.a(-8558301157975699765L, -8427673002529019096L, MethodHandles.lookup().lookupClass()).a(37246149523958L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;

   public wb(long var1, @NotNull Json var3) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"o">(12248, 2252744114195365265L ^ var1));
      super();
      this.y = var3;
   }

   @NotNull
   protected final Json D() {
      return this.y;
   }

   @NotNull
   public abstract File y();

   public static void w(String var0) {
      f = var0;
   }

   public static String e() {
      return f;
   }

   static {
      long i2 = b ^ 10382764177738L;
      xm.a<"m">("tMOtUc", 3780121388407656615L, i2);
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
      String s1 = "\u00da\u00ef\u00feZx,<z/\u00cd`\u00e1\u00b3\u00ee\u0003\u00d8\u00d5H\u00d08E\u00d5\u00d2It/]m\u00eb\b\u00928\u00ee\u00d2\u00d2\u00f2\u00fdl\u00b3\u00e9v0P\u000e\u00d0\u0019\u00c2\u008ca^\u00d8\u00e05\u00f9\u00c3\t9\u0082C=KRw\u00e9\u00cf\u00dc\u00c5v\u00a0\u00d5[N\u0010o\u0019\u008cX\u0002\u0082\u00da\u000eS\u00d4\u0081S\u00e8\u00164\u00c3\u0010u\u00fe\u0097U\f\u000bzJ,\u00bb\\\u00eb-\u00af\r\u00c1";
      int l1 = "\u00da\u00ef\u00feZx,<z/\u00cd`\u00e1\u00b3\u00ee\u0003\u00d8\u00d5H\u00d08E\u00d5\u00d2It/]m\u00eb\b\u00928\u00ee\u00d2\u00d2\u00f2\u00fdl\u00b3\u00e9v0P\u000e\u00d0\u0019\u00c2\u008ca^\u00d8\u00e05\u00f9\u00c3\t9\u0082C=KRw\u00e9\u00cf\u00dc\u00c5v\u00a0\u00d5[N\u0010o\u0019\u008cX\u0002\u0082\u00da\u000eS\u00d4\u0081S\u00e8\u00164\u00c3\u0010u\u00fe\u0097U\f\u000bzJ,\u00bb\\\u00eb-\u00af\r\u00c1"
         .length();
      char c0 = 'H';
      int j1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++j1, j1 + c0).getBytes("ISO-8859-1"));
         String s2 = a(abyte2).intern();
         int j2 = -1;
         astring[k1++] = s2;
         if ((j1 += c0) >= l1) {
            h = astring;
            i = new String[3];
            n = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int ix = 1; ix < 8; ix++) {
               abyte3[ix] = (byte)(i2 << ix * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[2];
            int jx = 0;
            String s = "\"`\u00d5\u00ef\u00ab\"\u00c8\u0003\u00afM\u0001|S\u009b\u00f64";
            int k = "\"`\u00d5\u00ef\u00ab\"\u00c8\u0003\u00afM\u0001|S\u009b\u00f64".length();
            byte b0 = 0;

            do {
               j2 = b0;
               b0 += 8;
               byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
               j2 = jx++;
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

            l = along;
            m = new Integer[2];
            return;
         }

         c0 = s1.charAt(j1);
      }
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31446;
      if (i[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])j.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wb", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = h[ix].getBytes("ISO-8859-1");
         i[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return i[ix];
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
         throw new RuntimeException("su/catlean/wb" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7556;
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
         long jx = l[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wb", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         m[ix] = k;
      }

      return m[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/wb" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
