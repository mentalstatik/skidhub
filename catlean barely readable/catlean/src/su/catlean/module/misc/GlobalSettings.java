package su.catlean.module.misc;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.c;
import su.catlean.model.enums.i;
import su.catlean.module.Module;

public final class GlobalSettings extends Module {
   @NotNull
   public static final GlobalSettings y;
   static final KProperty[] Z;
   @NotNull
   private static final EnumSetting H;
   @NotNull
   private static final EnumSetting I;
   @NotNull
   private static final EnumSetting L;
   @NotNull
   private static final BoolSetting D;
   private static Module[] J;
   private static final long a = xf.a(8633210448823306727L, -1088338337782203857L, MethodHandles.lookup().lookupClass()).a(13726420863366L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private GlobalSettings(byte var1, long var2) {
      long i = ((long)var1 << 56 | var2 << 8 >>> 8) ^ a;
      long j = i ^ 6573062982302L;
      super(b<"m">(11157, 8310400467123466478L ^ i), SubCategories.K(), null, j, 4, null);
   }

   @NotNull
   public final j X(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 99621662661740L;
      return (j)H.p(this, i, Z[0]);
   }

   @NotNull
   public final ub h(int var1, long var2) {
      long i = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      long j = i ^ 117284406501887L;
      return (ub)I.p(this, j, Z[1]);
   }

   @NotNull
   public final io L(long var1, int var3) {
      long i = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      long j = i ^ 96777834306396L;
      Module[] a_7 = xm.a<"m">(-8399188029110224080L, i);

      try {
         io io = (io)L.p(this, j, Z[2]);
         if (xm.a<"m">(-8398269959967982232L, i) == 0) {
            xm.a<"m">(new Module[4], -8361527550374608267L, i);
         }

         return io;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8370459761113833104L, i);
      }
   }

   public final boolean x(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 92819905970477L;
      Module[] a_7 = xm.a<"m">(1225289790317027649L, var1);
      boolean flag = (Boolean)D.p(this, i, Z[3]);
      if (a_7 != null) {
         int j = xm.a<"m">(1295215173738327731L, var1);
         xm.a<"m">(++j, 1294225858684098786L, var1);
      }

      return flag;
   }

   static {
      long l1 = a ^ 79140904823968L;
      long i2 = l1 ^ 108829175164300L;
      int j2 = (int)((l1 ^ 20148382156222L) >>> 56);
      long k2 = (l1 ^ 20148382156222L) << 8 >>> 8;
      long l2 = l1 ^ 24569604411881L;
      long j4 = l1 ^ 117900976006175L;
      int i3 = (int)((l1 ^ 117900976006175L) >>> 48);
      int j3 = (int)((l1 ^ 117900976006175L) << 16 >>> 48);
      int k3 = (int)(j4 << 32 >>> 32);
      xm.a<"m">(null, -106903262667413559L, l1);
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
      String s1 = "<encrypted string table #1 — raw/blobs/GlobalSettings/1.txt>";
      int k1 = 1981 /* encrypted table #0, raw/blobs/GlobalSettings/0.txt */;
      char c0 = ' ';
      int l3 = -1;

      label58:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l3 += c0) >= k1) {
                     c = astring;
                     d = new String[13];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "\u00f5u\u00d2\u00a1n\u0004\u00c3?[\u0084m\u00e0\u00f0A\u009cb\u00d7l\u0007\u0084\u008cr|\u0012";
                     int k = "\u00f5u\u00d2\u00a1n\u0004\u00c3?[\u0084m\u00e0\u00f0A\u009cb\u00d7l\u0007\u0084\u008cr|\u0012".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        int i4 = j++;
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
                        long k4 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[i4] = k4;
                     } while (b0 < k);

                     KProperty[] akproperty = new KProperty[4];

                     try {
                        akproperty[0] = new PropertyReference1Impl(
                           GlobalSettings.class, b<"m">(29349, 7356927543078551361L ^ l1), b<"m">(3644, 5534450682784383964L ^ l1), 0
                        );
                        akproperty[1] = new PropertyReference1Impl(
                           GlobalSettings.class, b<"m">(11043, 1738244421014726344L ^ l1), b<"m">(14135, 7356169994315283157L ^ l1), 0
                        );
                        akproperty[2] = new PropertyReference1Impl(
                           GlobalSettings.class, b<"m">(25757, 8765223550549420408L ^ l1), b<"m">(25958, 5306040813675735180L ^ l1), 0
                        );
                        akproperty[3] = new PropertyReference1Impl(
                           GlobalSettings.class, b<"m">(9076, 2968362406145142419L ^ l1), b<"m">(26218, 761562217424055170L ^ l1), 0
                        );
                        Z = akproperty;
                        y = new GlobalSettings((byte)j2, k2);
                        H = SettingFactory.P(y, b<"m">(27119, 6021228696084374534L ^ l1), j.DEFAULT, i2, null, null, (int)along[2], null);
                        I = SettingFactory.P(y, b<"m">(18321, 6385382142827154032L ^ l1), ub.CENTER, i2, null, null, (int)along[1], null);
                        L = SettingFactory.P(y, b<"m">(2653, 8382670693191616443L ^ l1), io.NEW, i2, null, null, (int)along[1], null);
                        D = SettingFactory.r(y, b<"m">(1073, 6403685724562065874L ^ l1), true, null, null, (int)along[1], l2, null);
                        if (y.u((short)i3, (short)j3, k3).d() == -1) {
                           y.u((short)i3, (short)j3, k3).q((int)along[0]);
                        }

                        return;
                     } catch (NumberFormatException numberformatexception) {
                        throw xm.a<"m">(numberformatexception, -79839439981079486L, l1);
                     }
                  }

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label58;
                  }

                  s1 = "n\u00bex\u00bd\u0094\u00a3\u0015n\u00f2r^\u0088\u00a6\u0094\u00d0\u0087r`4-\u00da\u00a96\t4\u00cc\u00174\u00c0\u0010n\u00cc\u0010\u00d0Oc\u008f;mY\bu\u001f|\u0000\u000bw%W";
                  k1 = "n\u00bex\u00bd\u0094\u00a3\u0015n\u00f2r^\u0088\u00a6\u0094\u00d0\u0087r`4-\u00da\u00a96\t4\u00cc\u00174\u00c0\u0010n\u00cc\u0010\u00d0Oc\u008f;mY\bu\u001f|\u0000\u000bw%W"
                     .length();
                  c0 = ' ';
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            b1 = 0;
         }
      }
   }

   public static void A(Module[] var0) {
      J = var0;
   }

   public static Module[] T() {
      return J;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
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

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 29289;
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
            throw new RuntimeException("su/catlean/az", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/az" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
