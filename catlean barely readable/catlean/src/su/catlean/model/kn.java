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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class kn {
   private final float I;
   private final float c;
   private final boolean i;
   private final boolean E;
   private static int[] Q;
   private static final long a = xf.a(6896258873460921589L, -2960484440531737546L, MethodHandles.lookup().lookupClass()).a(78738163987414L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public kn(float var1, float var2, boolean var3, boolean var4) {
      this.I = var1;
      this.c = var2;
      this.i = var3;
      this.E = var4;
   }

   public final float h() {
      return this.I;
   }

   public final float Q() {
      return this.c;
   }

   public final boolean F() {
      return this.i;
   }

   public final boolean l() {
      return this.E;
   }

   public final float I() {
      return this.I;
   }

   public final float o() {
      return this.c;
   }

   public final boolean g() {
      return this.i;
   }

   public final boolean m() {
      return this.E;
   }

   @NotNull
   public final kn j(float var1, float var2, boolean var3, boolean var4) {
      return new kn(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 54943293255471L;
      boolean flag = this.E;
      boolean flag1 = this.i;
      float fx = this.c;
      float f1 = this.I;
      return a<"s">(21766, 7103837057143558920L ^ ix)
         + f1
         + a<"s">(14483, 7985781830294060702L ^ ix)
         + fx
         + a<"s">(32713, 3201117161182362053L ^ ix)
         + flag1
         + a<"s">(32497, 3027983677703780606L ^ ix)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 42508403751417L;
      int j = Float.hashCode(this.I);
      j = j * b<"d">(10799, 3320715040767985166L ^ ix) + Float.hashCode(this.c);
      j = j * b<"d">(6844, 6600007054600205983L ^ ix) + Boolean.hashCode(this.i);
      return j * b<"d">(6844, 6600007054600205983L ^ ix) + Boolean.hashCode(this.E);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kn.txt]
   }

   public static void E(int[] var0) {
      Q = var0;
   }

   public static int[] r() {
      return Q;
   }

   static {
      long l1 = a ^ 50462329812645L;
      int[] aint = new int[2];
      xm.a<"m">(aint, 6380220092983628191L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j1 = 0;
      String s1 = "\u00f2\u00d1S\u0080\u00ab5\u0090\u00c6\u0095\u00db\u00d4{<R\u00a5\u00a8\u00ea\u00fe\u00c9\u0010\u00c1bR\u00adI\u0081\u00b3\u001cE\u001e\u00bc\u00dd\u00b7m\\\u00aegA&\u00da\u0099\u00daP \u0005/\u008f\u00bd 5\u00a1\u00e1\t\u00eb\u001dXZK{\u00e6<4\u0097\u00b2\u0088\u00b7p\u0086\u00b9\u00f4\u00a9[\u0012\u00f9\u0001Vl\u00e88z'";
      int k1 = "\u00f2\u00d1S\u0080\u00ab5\u0090\u00c6\u0095\u00db\u00d4{<R\u00a5\u00a8\u00ea\u00fe\u00c9\u0010\u00c1bR\u00adI\u0081\u00b3\u001cE\u001e\u00bc\u00dd\u00b7m\\\u00aegA&\u00da\u0099\u00daP \u0005/\u008f\u00bd 5\u00a1\u00e1\t\u00eb\u001dXZK{\u00e6<4\u0097\u00b2\u0088\u00b7p\u0086\u00b9\u00f4\u00a9[\u0012\u00f9\u0001Vl\u00e88z'"
         .length();
      char c0 = '0';
      int i2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int j2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (j2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     d = new String[4];
                     h = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "f\u001d\"B\u009b\u001b\u00f2\u00ea\u008aN&\u009d\u00cf\u00c1]8V\u00be>\u0011\u0096\u00feYB";
                     int k = "f\u001d\"B\u009b\u001b\u00f2\u00ea\u008aN&\u009d\u00cf\u00c1]8V\u00be>\u0011\u0096\u00feYB".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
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
                        byte b1 = -1;
                        along[j2] = k2;
                     } while (b0 < k);

                     f = along;
                     g = new Integer[3];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "\u00b7\u008aX\u001cB\u00e9\u00c2\u00b8n\u00cb~\u00d2m=\u00a1$Ofv\u009d\u00fa\u00f86\u00a8\u0097H\u00cf\u00e3\u0018\u0010\u00ca\u00ab \u0091\u00d4~,3\u00fd/^Y\u00b1\u00c4|\u0086\u008bV\u0089\u00a2\u007fo\u00a8YB1}\u0088_\u0015\u009ddxf\u00fb";
                  k1 = "\u00b7\u008aX\u001cB\u00e9\u00c2\u00b8n\u00cb~\u00d2m=\u00a1$Ofv\u009d\u00fa\u00f86\u00a8\u0097H\u00cf\u00e3\u0018\u0010\u00ca\u00ab \u0091\u00d4~,3\u00fd/^Y\u00b1\u00c4|\u0086\u008bV\u0089\u00a2\u007fo\u00a8YB1}\u0088_\u0015\u009ddxf\u00fb"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
         }
      }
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18071;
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
            throw new RuntimeException("su/catlean/kn", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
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
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/kn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14958;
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
         long j = f[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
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
            throw new RuntimeException("su/catlean/kn", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = k;
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/kn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
