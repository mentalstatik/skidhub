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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public class p8 {
   @NotNull
   private final v1 Z;
   private final int S;
   @NotNull
   private Function0 N;
   private static String[] T;
   private static final long b = xf.a(7117751178952642784L, 8009848297288319435L, MethodHandles.lookup().lookupClass()).a(182312289308482L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long j;

   public p8(int var1, char var2, @NotNull v1 var3, int var4, @NotNull Function0 var5, int var6) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var3, a<"t">(15736, 8402700341026069512L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"t">(24432, 7951452086422732289L ^ i));
      super();
      this.Z = var3;
      this.S = var4;
      this.N = var5;
   }

   @NotNull
   public final v1 J() {
      return this.Z;
   }

   public final int v() {
      return this.S;
   }

   @NotNull
   public final Function0 P() {
      return this.N;
   }

   public final void d(long var1, @NotNull Function0 var3) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"t">(4543, 3120703254345742911L ^ var1));
      this.N = var3;
   }

   public static void l(String[] var0) {
      T = var0;
   }

   public static String[] i() {
      return T;
   }

   static {
      long k1 = b ^ 86329901968407L;
      String[] astring1 = new String[3];
      xm.a<"m">(astring1, 115664382117678023L, k1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(k1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int i1 = 0;
      String s = ")\u00bc\u00a0\u00fd\u0094\u00f9\u009ei\u00af\u0007\u0097\u0013\u00c8\u00d3\u00af\u00cb\u00a2\u00c8k7\u00df\u0007*\u0080\u009c3\u00cd\u00df\u0087V8\u00cf\u0010\u00e4\u00ad\u00e3\u00eb \u00b1\u00ce\u009f\u00c3\u00d8\u00d3\u008b\u00d4\u00e0\u0094L\u0010\u00d5\u00f8\u00ea$ATC\u00ee-\u0002F\u0001\u0081\u00af\u000b\u00ed";
      int j1 = ")\u00bc\u00a0\u00fd\u0094\u00f9\u009ei\u00af\u0007\u0097\u0013\u00c8\u00d3\u00af\u00cb\u00a2\u00c8k7\u00df\u0007*\u0080\u009c3\u00cd\u00df\u0087V8\u00cf\u0010\u00e4\u00ad\u00e3\u00eb \u00b1\u00ce\u009f\u00c3\u00d8\u00d3\u008b\u00d4\u00e0\u0094L\u0010\u00d5\u00f8\u00ea$ATC\u00ee-\u0002F\u0001\u0081\u00af\u000b\u00ed"
         .length();
      char c0 = ' ';
      int l = -1;

      while (true) {
         byte[] abyte1 = cipher1.doFinal(s.substring(++l, l + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte1).intern();
         byte b0 = -1;
         astring[i1++] = s1;
         if ((l += c0) >= j1) {
            c = astring;
            d = new String[3];
            Cipher cipher;
            Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte2[i] = (byte)(k1 << i * 8 >>> 56);
            }

            cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
            long jx = 4657437222462651073L;
            byte[] abyte = cipher.doFinal(
               new byte[]{
                  (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
               }
            );
            long l1 = (abyte[0] & 255L) << 56
               | (abyte[1] & 255L) << 48
               | (abyte[2] & 255L) << 40
               | (abyte[3] & 255L) << 32
               | (abyte[4] & 255L) << 24
               | (abyte[5] & 255L) << 16
               | (abyte[6] & 255L) << 8
               | abyte[7] & 255L;
            b0 = -1;
            j = l1;
            return;
         }

         c0 = s.charAt(l);
      }
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 26237;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/p8", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/p8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
