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
import kotlin.Pair;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class p1 extends p6 {
   @NotNull
   public static final p1 o;
   @NotNull
   private static final ReadWriteProperty d;
   @NotNull
   private static final ReadWriteProperty W;
   @NotNull
   private static final ReadWriteProperty k;
   @NotNull
   private static final ReadWriteProperty j;
   @NotNull
   private static final ReadWriteProperty V;
   @NotNull
   private static final ReadWriteProperty s;
   @NotNull
   private static final ReadWriteProperty Z;
   private static int J;
   private static final long e = xf.a(1177547830298137660L, 7385911421154366769L, MethodHandles.lookup().lookupClass()).a(26621455880612L);
   private static final long[] q;
   private static final Integer[] t;
   private static final Map v;

   private p1(long var1) {
      var1 = e ^ var1;
      long i = var1 ^ 13175198245380L;
      super(i);
   }

   @Nullable
   public final Long k() {
      return (Long)d.getValue(this, f[0]);
   }

   public final void c(@Nullable Long var1) {
      d.setValue(this, f[0], var1);
   }

   @Nullable
   public final String e() {
      return (String)W.getValue(this, f[1]);
   }

   public final void e(@Nullable String var1) {
      W.setValue(this, f[1], var1);
   }

   @Nullable
   public final String D() {
      return (String)k.getValue(this, f[2]);
   }

   public final void T(@Nullable String var1) {
      k.setValue(this, f[2], var1);
   }

   @Nullable
   public final Pair y() {
      return (Pair)j.getValue(this, f[3]);
   }

   public final void L(@Nullable Pair var1) {
      j.setValue(this, f[3], var1);
   }

   @Nullable
   public final Pair u() {
      return (Pair)V.getValue(this, f[4]);
   }

   public final void T(@Nullable Pair var1) {
      V.setValue(this, f[4], var1);
   }

   @Nullable
   public final Pair U() {
      return (Pair)s.getValue(this, f[5]);
   }

   public final void p(@Nullable Pair var1) {
      s.setValue(this, f[5], var1);
   }

   @Nullable
   public final Pair S(byte var1, int var2, int var3) {
      long i = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ e;
      return (Pair)Z.getValue(this, f[c<"q">(20772, 2713131095409521158L ^ i)]);
   }

   public final void y(long var1, @Nullable Pair var3) {
      var1 = e ^ var1;
      Z.setValue(this, f[c<"q">(15444, 2344149373589859609L ^ var1)], var3);
   }

   @NotNull
   public final dh q(long param1, byte param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p1.txt]
   }

   private final ReadWriteProperty C(boolean var1, Object var2) {
      Delegates delegates = Delegates.INSTANCE;
      boolean flag = false;
      return new yb(var2, var1);
   }

   public final void X() {
      o9.E.Z(0);
      o9.E.N(true);
   }

   public final void i() {
      o9.E.N(false);
   }

   static {
      long l1 = e ^ 118412297519329L;
      long i2 = l1 ^ 116865369045837L;
      long k3 = l1 ^ 56236155143151L;
      int j2 = (int)((l1 ^ 56236155143151L) >>> 48);
      int k2 = (int)((l1 ^ 56236155143151L) << 16 >>> 48);
      int l2 = (int)(k3 << 32 >>> 32);
      if (xm.a<"m">(2183758304779840797L, l1) != 0) {
         xm.a<"m">(116, 2176229244099699480L, l1);
      }

      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[14];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/p1/1.txt>";
      int k1 = 1053 /* encrypted table #0, raw/blobs/p1/0.txt */;
      char c0 = 16;
      int i3 = -1;

      label49:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((i3 += c0) >= k1) {
                     v = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int jx = 0;
                     String sx = "\u0007\u00f1\u00d8\u0005\u00dc;\u0016\u00c1\u009e\u00a5\u00d0\u00da\u00b1\u0091\u00f5N2\u00c2t\u001fg\u0080\u00e0i";
                     int kx = "\u0007\u00f1\u00d8\u0005\u00dc;\u0016\u00c1\u009e\u00a5\u00d0\u00da\u00b1\u0091\u00f5N2\u00c2t\u001fg\u0080\u00e0i".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        int j3 = jx++;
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
                        long l3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[j3] = l3;
                     } while (b0 < kx);

                     q = along;
                     t = new Integer[3];
                     KProperty[] akproperty = new KProperty[c<"q">(10043, 2105147192940487083L ^ l1)];
                     akproperty[0] = new MutablePropertyReference1Impl(p1.class, astring[12], astring[1], 0);
                     akproperty[1] = new MutablePropertyReference1Impl(p1.class, astring[9], astring[13], 0);
                     akproperty[2] = new MutablePropertyReference1Impl(p1.class, astring[4], astring[6], 0);
                     akproperty[3] = new MutablePropertyReference1Impl(p1.class, astring[2], astring[8], 0);
                     akproperty[4] = new MutablePropertyReference1Impl(p1.class, astring[0], astring[5], 0);
                     akproperty[5] = new MutablePropertyReference1Impl(p1.class, astring[11], astring[7], 0);
                     akproperty[c<"q">(20772, 2713107150096668599L ^ l1)] = new MutablePropertyReference1Impl(p1.class, astring[3], astring[10], 0);
                     f = akproperty;
                     o = new p1(i2);
                     d = B(o, (short)j2, (char)k2, true, null, 2, null, l2);
                     W = B(o, (short)j2, (char)k2, false, null, 3, null, l2);
                     k = B(o, (short)j2, (char)k2, false, null, 3, null, l2);
                     j = B(o, (short)j2, (char)k2, false, null, 3, null, l2);
                     V = B(o, (short)j2, (char)k2, false, null, 3, null, l2);
                     s = B(o, (short)j2, (char)k2, false, null, 3, null, l2);
                     Z = B(o, (short)j2, (char)k2, false, null, 3, null, l2);
                     return;
                  }

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label49;
                  }

                  s1 = "\u001a7\u00ab}\u00ce%\u00cb\u00ac \u00a16\u00cb\u00c69v\u00ab\u00bf\u00f0~U\u00c1E\u0084\u0098\\\u00c95:I+\u00b0\u001e=2\u00ecc\u0005?e\u0004\u00f7";
                  k1 = "\u001a7\u00ab}\u00ce%\u00cb\u00ac \u00a16\u00cb\u00c69v\u00ab\u00bf\u00f0~U\u00c1E\u0084\u0098\\\u00c95:I+\u00b0\u001e=2\u00ecc\u0005?e\u0004\u00f7"
                     .length();
                  c0 = '\b';
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            b1 = 0;
         }
      }
   }

   public static void M(int var0) {
      J = var0;
   }

   public static int G() {
      return J;
   }

   public static int v() {
      int i = G();

      try {
         return i == 0 ? 109 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static int c(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 22834;
      if (t[i] == null) {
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
         long jx = q[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])v.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               v.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/p1", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         t[i] = kx;
      }

      return t[i];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = c(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/p1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
