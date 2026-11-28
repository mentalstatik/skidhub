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

public class mr {
   private float d;
   private float B;
   private float s;
   private float V;
   private int A;
   private float c;
   private float F;
   private boolean v;
   private static final long a = xf.a(-7114987870615419941L, -7040591485460612539L, MethodHandles.lookup().lookupClass()).a(150244426683891L);
   private static final long[] b;
   private static final Integer[] e;
   private static final Map f = new HashMap(13);

   public mr(float var1, float var2, float var3, float var4, int var5, float var6, float var7, boolean var8) {
      this.d = var1;
      this.B = var2;
      this.s = var3;
      this.V = var4;
      this.A = var5;
      this.c = var6;
      this.F = var7;
      this.v = var8;
   }

   public final float M() {
      return this.d;
   }

   public final void V(float var1) {
      this.d = var1;
   }

   public final float S() {
      return this.B;
   }

   public final void T(float var1) {
      this.B = var1;
   }

   public final float P() {
      return this.s;
   }

   public final void h(float var1) {
      this.s = var1;
   }

   public final float n() {
      return this.V;
   }

   public final void E(float var1) {
      this.V = var1;
   }

   public final int b() {
      return this.A;
   }

   public final void J(int var1) {
      this.A = var1;
   }

   public final float k() {
      return this.c;
   }

   public final void y(float var1) {
      this.c = var1;
   }

   public final float e() {
      return this.F;
   }

   public final void u(float var1) {
      this.F = var1;
   }

   public final boolean E() {
      return this.v;
   }

   public final void c(boolean var1) {
      this.v = var1;
   }

   static {
      long i = a ^ 105219872377551L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte2[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long[] along = new long[3];
      int k = 0;
      String sx = "\u00ac\u0099\u001f\u001b-\u00f6\u00c4\u00bf\u00ben\u00e6\"\u008f\u001e\u00e0\u00d0\u0080E\u0007\u00d3]\u0083\u00bf\u00f7";
      int l = "\u00ac\u0099\u001f\u001b-\u00f6\u00c4\u00bf\u00ben\u00e6\"\u008f\u001e\u00e0\u00d0\u0080E\u0007\u00d3]\u0083\u00bf\u00f7".length();
      byte b0 = 0;

      do {
         int j1 = b0;
         b0 += 8;
         byte[] abyte = sx.substring(j1, b0).getBytes("ISO-8859-1");
         j1 = k++;
         long i1 = (abyte[0] & 255L) << 56
            | (abyte[1] & 255L) << 48
            | (abyte[2] & 255L) << 40
            | (abyte[3] & 255L) << 32
            | (abyte[4] & 255L) << 24
            | (abyte[5] & 255L) << 16
            | (abyte[6] & 255L) << 8
            | abyte[7] & 255L;
         byte[] abyte1 = cipher.doFinal(
            new byte[]{
               (byte)(i1 >>> 56), (byte)(i1 >>> 48), (byte)(i1 >>> 40), (byte)(i1 >>> 32), (byte)(i1 >>> 24), (byte)(i1 >>> 16), (byte)(i1 >>> 8), (byte)i1
            }
         );
         long k1 = (abyte1[0] & 255L) << 56
            | (abyte1[1] & 255L) << 48
            | (abyte1[2] & 255L) << 40
            | (abyte1[3] & 255L) << 32
            | (abyte1[4] & 255L) << 24
            | (abyte1[5] & 255L) << 16
            | (abyte1[6] & 255L) << 8
            | abyte1[7] & 255L;
         byte b1 = -1;
         along[j1] = k1;
      } while (b0 < l);

      b = along;
      e = new Integer[3];
   }

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 27374;
      if (e[i] == null) {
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
         long j = b[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])f.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/mr", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         e[i] = k;
      }

      return e[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/mr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
