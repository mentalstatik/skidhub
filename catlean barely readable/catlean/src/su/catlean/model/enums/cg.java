package su.catlean.model.enums;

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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum cg {
   @NotNull
   private final ud d;
   public static final cg SNAP;
   public static final cg DEFAULT;
   public static final cg NONE;
   public static final cg VULCAN;
   public static final cg HVH;
   public static final cg POLAR_SEP_25;
   public static final cg GRIM_SILENT;
   public static final cg ADVANCED;
   public static final cg CUSTOM;
   private static final cg[] g;
   private static final EnumEntries s;
   private static final long a = xf.a(-363948138056929049L, 7362737796515811095L, MethodHandles.lookup().lookupClass()).a(59051723827289L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map e;

   private cg(ud var3) {
      this.d = var3;
   }

   @NotNull
   public final ud v() {
      return this.d;
   }

   @NotNull
   public static EnumEntries r() {
      return s;
   }

   private static final cg[] p(long var0) {
      var0 = a ^ var0;
      cg[] acg = new cg[a<"c">(27880, 8829358056760238380L ^ var0)];
      acg[0] = SNAP;
      acg[1] = DEFAULT;
      acg[2] = NONE;
      acg[3] = VULCAN;
      acg[4] = HVH;
      acg[5] = POLAR_SEP_25;
      acg[a<"c">(28211, 1312393468216468464L ^ var0)] = GRIM_SILENT;
      acg[a<"c">(7590, 1436568502131495012L ^ var0)] = ADVANCED;
      acg[a<"c">(12230, 5383104141959504387L ^ var0)] = CUSTOM;
      return acg;
   }

   static {
      long l1 = a ^ 32879133764274L;
      long i2 = l1 ^ 27568346135488L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int j1 = 0;
      String s1 = "\u00e0VlB\u0000}&\"\u0010FvO\u00acg\u008c\u00e1\u00cdZ8\u0094&k\u00ee\u00db\u00f4\b;J\u0005\u00ab\u00eb\u00da>\u00dd\bBeR}\u00fd\u00d3\u0010\u00bd\u0010Z\u00fe\u00c1Dx\u00eb\u00e8\u0096\u00e3(99|g\u00db)\bO\u00f1\u008c\u00af\u00ee8<>\u0010\u00af!\u00c2y9\u00c9S\u00f4\u0082\u00d2\u00a3\u00ccw\u001b\u00eeW";
      int k1 = "\u00e0VlB\u0000}&\"\u0010FvO\u00acg\u008c\u00e1\u00cdZ8\u0094&k\u00ee\u00db\u00f4\b;J\u0005\u00ab\u00eb\u00da>\u00dd\bBeR}\u00fd\u00d3\u0010\u00bd\u0010Z\u00fe\u00c1Dx\u00eb\u00e8\u0096\u00e3(99|g\u00db)\bO\u00f1\u008c\u00af\u00ee8<>\u0010\u00af!\u00c2y9\u00c9S\u00f4\u0082\u00d2\u00a3\u00ccw\u001b\u00eeW"
         .length();
      char c0 = '\b';
      int j2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     e = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int j = 0;
                     String sx = "\u0003\u00efn\t\u00c3\u00a7\u00de)6\u0000\u00cd\u0004\u00ec\u00bc(\u00f5\u00ae\u0019\"\u0096\u00fbP\u0085\u0012\u00e0=^\u00b7Mjk\u00151vzRn*\u0091U";
                     int k = "\u0003\u00efn\t\u00c3\u00a7\u00de)6\u0000\u00cd\u0004\u00ec\u00bc(\u00f5\u00ae\u0019\"\u0096\u00fbP\u0085\u0012\u00e0=^\u00b7Mjk\u00151vzRn*\u0091U"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(i3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i3 = j++;
                        long k2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k2;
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
                           long l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i3] = l2;
                                 if (b0 >= k) {
                                    b = along;
                                    c = new Integer[7];
                                    SNAP = new cg(ur.m);
                                    DEFAULT = new cg(ut.c);
                                    NONE = new cg(u7.T);
                                    VULCAN = new cg(uq.W);
                                    HVH = new cg(up.P);
                                    POLAR_SEP_25 = new cg(u5.N);
                                    GRIM_SILENT = new cg(u7.T);
                                    ADVANCED = new cg(um.o);
                                    CUSTOM = new cg(u3.n);
                                    g = p(i2);
                                    s = EnumEntriesKt.enumEntries(g);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u009e\u00efQs\u0096JdJ\u008eF\u0099\u00d1\u00db}\u008d\u00fb";
                                 k = "\u009e\u00efQs\u0096JdJ\u008eF\u0099\u00d1\u00db}\u008d\u00fb".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = j++;
                           k2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label54;
                  }

                  s1 = "2Y\u0002\u00c3\u00d9\u00bde\u00eb\b\u00e9V\u00c13\u009cb\u00a6}";
                  k1 = "2Y\u0002\u00c3\u00d9\u00bde\u00eb\b\u00e9V\u00c13\u009cb\u00a6}".length();
                  c0 = '\b';
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            i3 = 0;
         }
      }
   }

   private static String a(byte[] var0) {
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

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 23733;
      if (c[i] == null) {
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
         Object[] aobject = (Object[])e.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/cg", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         c[i] = k;
      }

      return c[i];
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
         throw new RuntimeException("su/catlean/cg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
