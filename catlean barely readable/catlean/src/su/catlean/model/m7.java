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
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.CloseSoundManagerEvent;
import su.catlean.event.events.client.PostTickEvent;
import su.catlean.game.cw;
import su.catlean.model.types.op;

public final class m7 implements op {
   @NotNull
   public static final m7 M;
   private static boolean A;
   @NotNull
   private static final cw b;
   @NotNull
   private static final cw O;
   @NotNull
   private static final cw Z;
   @NotNull
   private static final cw a;
   @NotNull
   private static final cw B;
   @NotNull
   private static final cw C;
   @NotNull
   private static final cw d;
   @NotNull
   private static final cw z;
   @NotNull
   private static final cw r;
   @NotNull
   private static final cw o;
   @NotNull
   private static final cw F;
   @NotNull
   private static final cw i;
   @NotNull
   private static final cw E;
   @NotNull
   private static final cw c;
   @NotNull
   private static final cw W;
   @NotNull
   private static final cw Q;
   @NotNull
   private static final cw f;
   @NotNull
   private static final cw K;
   @NotNull
   private static final cw V;
   @NotNull
   private static final cw v;
   @NotNull
   private static final cw S;
   @NotNull
   private static final cw U;
   @NotNull
   private static final cw t;
   @NotNull
   private static final ii J;
   private static int[] q;
   private static final long e = xf.a(-7636157050880145101L, 260142307410826982L, MethodHandles.lookup().lookupClass()).a(79780366246137L);
   private static final String[] g;
   private static final String[] h;
   private static final Map j = new HashMap(13);
   private static final long k;
   private static final long l;

   private m7() {
   }

   @NotNull
   public final cw Y() {
      return a;
   }

   @NotNull
   public final cw G() {
      return B;
   }

   @NotNull
   public final cw r() {
      return C;
   }

   @NotNull
   public final cw n() {
      return d;
   }

   @NotNull
   public final cw b() {
      return z;
   }

   @NotNull
   public final cw D() {
      return r;
   }

   @NotNull
   public final cw A() {
      return o;
   }

   @NotNull
   public final cw X() {
      return F;
   }

   @NotNull
   public final cw I() {
      return i;
   }

   @NotNull
   public final cw T() {
      return E;
   }

   @NotNull
   public final cw g() {
      return c;
   }

   @NotNull
   public final cw E() {
      return W;
   }

   @NotNull
   public final cw t() {
      return Q;
   }

   @NotNull
   public final cw J() {
      return f;
   }

   @NotNull
   public final cw e() {
      return K;
   }

   @NotNull
   public final cw M() {
      return V;
   }

   @NotNull
   public final cw i() {
      return U;
   }

   @NotNull
   public final cw s() {
      return t;
   }

   public final void F(long param1, boolean param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/m7.txt]
   }

   @Flow
   private final void q(PostTickEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/m7.txt]
   }

   @Flow
   private final void c(CloseSoundManagerEvent var1) {
      long ix = e ^ 49981148525286L;
      long jx = ix ^ 82179401184342L;
      O.a(jx);
      Thread.sleep(l);
   }

   static {
      long l1 = e ^ 41186966923569L;
      long i2 = l1 ^ 105871490140888L;
      xm.a<"m">(null, 6849537914310905145L, l1);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[25];
      int j1 = 0;
      String s = "<encrypted string table #1 — raw/blobs/m7/1.txt>";
      int k1 = 3343 /* encrypted table #0, raw/blobs/m7/0.txt */;
      char c0 = ' ';
      int j2 = -1;

      label49:
      while (true) {
         String s1 = s.substring(++j2, j2 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte2 = cipher2.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte2).intern();
            switch (b0) {
               case 0:
                  astring[j1++] = s2;
                  if ((j2 += c0) >= k1) {
                     g = astring;
                     h = new String[25];
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int kx = 1; kx < 8; kx++) {
                        abyte3[kx] = (byte)(l1 << kx * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long lx = -7950107633378150709L;
                     byte[] abyte1 = cipher1.doFinal(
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
                     b0 = -1;
                     k = k2;
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long jx = 4987397150870404786L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(jx >>> 56),
                           (byte)(jx >>> 48),
                           (byte)(jx >>> 40),
                           (byte)(jx >>> 32),
                           (byte)(jx >>> 24),
                           (byte)(jx >>> 16),
                           (byte)(jx >>> 8),
                           (byte)jx
                        }
                     );
                     long l2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     l = l2;
                     M = new m7();
                     b = new cw(a<"u">(9637, 6141185107044033485L ^ l1), 1.0F, i2);
                     O = new cw(a<"u">(9828, 2016641608892964881L ^ l1), 1.0F, i2);
                     Z = new cw(a<"u">(29435, 7659398981607535767L ^ l1), 1.0F, i2);
                     a = new cw(a<"u">(24912, 8037330025755387689L ^ l1), 1.0F, i2);
                     B = new cw(a<"u">(4069, 3219168466692655499L ^ l1), 1.0F, i2);
                     C = new cw(a<"u">(6255, 392084386909904397L ^ l1), 1.0F, i2);
                     d = new cw(a<"u">(4224, 1671455663841498874L ^ l1), 0.7F, i2);
                     z = new cw(a<"u">(10071, 65239223349076275L ^ l1), 0.7F, i2);
                     r = new cw(a<"u">(25344, 246381568950576481L ^ l1), 0.7F, i2);
                     o = new cw(a<"u">(17522, 8130434680492392969L ^ l1), 0.7F, i2);
                     F = new cw(a<"u">(22870, 3069595014556557104L ^ l1), 1.0F, i2);
                     i = new cw(a<"u">(19898, 4552731881456503750L ^ l1), 1.0F, i2);
                     E = new cw(a<"u">(16986, 5302275368082277437L ^ l1), 1.0F, i2);
                     c = new cw(a<"u">(23877, 4358835543303068463L ^ l1), 1.0F, i2);
                     W = new cw(a<"u">(10326, 8875789801730436667L ^ l1), 1.0F, i2);
                     Q = new cw(a<"u">(893, 4183013788250817794L ^ l1), 1.0F, i2);
                     f = new cw(a<"u">(488, 8949749689723209622L ^ l1), 1.0F, i2);
                     K = new cw(a<"u">(16973, 1974892195925165094L ^ l1), 1.0F, i2);
                     V = new cw(a<"u">(18950, 4096546716887387262L ^ l1), 1.0F, i2);
                     v = new cw(a<"u">(19796, 1638334101167213364L ^ l1), 1.0F, i2);
                     S = new cw(a<"u">(22664, 4734285489555021549L ^ l1), 1.0F, i2);
                     U = new cw(a<"u">(5372, 1826808309413040769L ^ l1), 1.0F, i2);
                     t = new cw(a<"u">(31369, 2643742725125487850L ^ l1), 1.0F, i2);
                     J = new ii();
                     return;
                  }

                  c0 = s.charAt(j2);
                  break;
               default:
                  astring[j1++] = s2;
                  if ((j2 += c0) < k1) {
                     c0 = s.charAt(j2);
                     continue label49;
                  }

                  s = "`\u009d\u00d9\u00ebm\u00aa \u00f0~[}>\u000f\u0099R\u00a7\u0094\u00a0c\u009e\u00e17\u00ae\u009d+\u009c\u001cTWo\u000b\u0006\u0018\u0087N\u0018`\u00be=\u00e3\u00a6\u0080\u00d5\u008et\u00cd;\u00e2\u00c8|\u0091,,\u0093\u00f3\u00a3%";
                  k1 = "`\u009d\u00d9\u00ebm\u00aa \u00f0~[}>\u000f\u0099R\u00a7\u0094\u00a0c\u009e\u00e17\u00ae\u009d+\u009c\u001cTWo\u000b\u0006\u0018\u0087N\u0018`\u00be=\u00e3\u00a6\u0080\u00d5\u008et\u00cd;\u00e2\u00c8|\u0091,,\u0093\u00f3\u00a3%"
                     .length();
                  c0 = ' ';
                  j2 = -1;
            }

            s1 = s.substring(++j2, j2 + c0);
            b0 = 0;
         }
      }
   }

   public static void k(int[] var0) {
      q = var0;
   }

   public static int[] j() {
      return q;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6184;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])j.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/m7", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = g[ix].getBytes("ISO-8859-1");
         h[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/m7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
