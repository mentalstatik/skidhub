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
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.StringDecomposerEvent;
import su.catlean.module.Module;

public final class NameProtect extends Module {
   @NotNull
   public static final NameProtect P;
   static final KProperty[] w;
   @NotNull
   private static final StringSetting h;
   @NotNull
   private static final EnumSetting n;
   private static final long a = xf.a(-8731838910210738419L, -1652922655040298304L, MethodHandles.lookup().lookupClass()).a(129354341619059L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private NameProtect(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 86670029434137L;
      super(b<"n">(3599, 7276527331210094717L ^ var1), SubCategories.K(), null, i, 4, null);
   }

   @NotNull
   public final String h(char var1, long var2) {
      long i = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long j = i ^ 94163545040947L;
      return (String)h.p(this, j, w[0]);
   }

   @NotNull
   public final v v(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 27821348559195L;
      return (v)n.p(this, i, w[1]);
   }

   @Flow
   private final void x(StringDecomposerEvent var1) {
      long i = a ^ 118392310984164L;
      long i1 = i ^ 84871088105127L;
      int j = (int)((i ^ 84871088105127L) >>> 32);
      int k = (int)((i ^ 84871088105127L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      var1.setString(this.r(j, (char)k, var1.getString(), (char)l));
   }

   @NotNull
   public final String r(int param1, char param2, @NotNull String param3, char param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NameProtect.txt]
   }

   static {
      long l1 = a ^ 32356491161646L;
      long i2 = l1 ^ 1891101548017L;
      long j2 = l1 ^ 4319810191031L;
      long l3 = l1 ^ 46545621047401L;
      int k2 = (int)((l1 ^ 46545621047401L) >>> 48);
      int l2 = (int)((l1 ^ 46545621047401L) << 16 >>> 32);
      int i3 = (int)(l3 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[12];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/NameProtect/1.txt>";
      int k1 = 1154 /* encrypted table #0, raw/blobs/NameProtect/0.txt */;
      char c0 = ' ';
      int j3 = -1;

      label47:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     c = astring;
                     d = new String[12];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "n,\u0001^\u00a2\u00c4J\b]\u0093`8b\u00a0\u00e0\u00ab";
                     int k = "n,\u0001^\u00a2\u00c4J\b]\u0093`8b\u00a0\u00e0\u00ab".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        int k3 = j++;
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
                        long i4 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[k3] = i4;
                     } while (b0 < k);

                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(NameProtect.class, b<"n">(7780, 8635923669731948926L ^ l1), b<"n">(3534, 4043117891806571226L ^ l1), 0),
                        new PropertyReference1Impl(NameProtect.class, b<"n">(2101, 7458752844685160237L ^ l1), b<"n">(30938, 6224518142324236236L ^ l1), 0)
                     };
                     w = akproperty;
                     P = new NameProtect(j2);
                     h = SettingFactory.r(
                        P,
                        (char)k2,
                        b<"n">(20764, 1147430161683412491L ^ l1),
                        b<"n">(15947, 7843627964559989074L ^ l1),
                        l2,
                        null,
                        null,
                        (int)along[1],
                        null,
                        (short)i3
                     );
                     n = SettingFactory.P(P, b<"n">(31597, 5068857116148849778L ^ l1), v.FRIENDS, i2, null, null, (int)along[0], null);
                     return;
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label47;
                  }

                  s1 = "\u00a3\u00da\u0089\u0091\u00dcM\u00e3\u00a6l\u00d7\u00e4\u008e\u00a5\u009e&\n\u00ca\u00bc:}\u00f2\u00a2_W\u00a3+\u008b\u0003\u00a9\"'(W\u0000\u00f7\u00ac\u00cb\u00d9\u00a7\u00bb\u0085\u00d0\u009d\u00e2\u00a2Qr\n\u0012*H\u00d0%\u0080K\u0082\u0010\u00be}\u00d65\u00a6~K\u00f2\u00d9\u00df=R=\u00aeU\u00e6";
                  k1 = "\u00a3\u00da\u0089\u0091\u00dcM\u00e3\u00a6l\u00d7\u00e4\u008e\u00a5\u009e&\n\u00ca\u00bc:}\u00f2\u00a2_W\u00a3+\u008b\u0003\u00a9\"'(W\u0000\u00f7\u00ac\u00cb\u00d9\u00a7\u00bb\u0085\u00d0\u009d\u00e2\u00a2Qr\n\u0012*H\u00d0%\u0080K\u0082\u0010\u00be}\u00d65\u00a6~K\u00f2\u00d9\u00df=R=\u00aeU\u00e6"
                     .length();
                  c0 = '8';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            b1 = 0;
         }
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 26859;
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
            throw new RuntimeException("su/catlean/ag", exception);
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
         throw new RuntimeException("su/catlean/ag" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
