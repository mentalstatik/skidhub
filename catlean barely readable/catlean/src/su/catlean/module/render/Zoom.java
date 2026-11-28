package su.catlean.module.render;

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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.BasicProjectionMatrixEvent;
import su.catlean.model.ch;
import su.catlean.module.Module;
import su.catlean.setting.Keybind;

public final class Zoom extends Module {
   @NotNull
   public static final Zoom X;
   @NotNull
   private static final KeybindSetting u;
   @NotNull
   private static final FloatSetting i;
   @NotNull
   private static final KeybindSetting t;
   @NotNull
   private static final FloatSetting n;
   @NotNull
   private static final ch Q;
   private static final long a = xf.a(-812389496144737617L, 1611570868999042314L, MethodHandles.lookup().lookupClass()).a(162541810729756L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private Zoom(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 101666865269321L;
      super(b<"y">(11519, 9006400722517452117L ^ var1), SubCategories.h(), null, ix, 4, null);
   }

   private final Keybind x(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 11676119057843L;
      return (dd)u.p(this, ix, Z[0]);
   }

   private final float T(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 5708329927765L;
      return ((Number)i.p(this, j, Z[1])).floatValue();
   }

   private final Keybind k(int var1, short var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 45397732811735L;
      return (dd)t.p(this, j, Z[2]);
   }

   private final float U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 78441773676895L;
      return ((Number)n.p(this, ix, Z[3])).floatValue();
   }

   @Flow
   private final void j(BasicProjectionMatrixEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Zoom.txt]
   }

   static {
      long k2 = a ^ 125342762009156L;
      long l5 = k2 ^ 39467390998694L;
      int l2 = (int)((k2 ^ 39467390998694L) >>> 32);
      int i3 = (int)((k2 ^ 39467390998694L) << 32 >>> 48);
      int j3 = (int)(l5 << 48 >>> 48);
      long k3 = k2 ^ 77401871073242L;
      long l3 = k2 ^ 22006958959104L;
      long i4 = k2 ^ 138382337764237L;
      long j4 = k2 ^ 33899817198274L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k2 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Zoom/1.txt>";
      int j2 = 1611 /* encrypted table #0, raw/blobs/Zoom/0.txt */;
      char c0 = '8';
      int k4 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++k4, k4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (b1) {
               case 0:
                  astring[i2++] = s3;
                  if ((k4 += c0) >= j2) {
                     c = astring;
                     d = new String[13];
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int l = 1; l < 8; l++) {
                        abyte4[l] = (byte)(k2 << l * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int i1 = 0;
                     String s = "~\u00fdLq\u0005\u0017!\u00a0fC\u00b6\u00ed3\u00b8Yp\u00a8\u0011\u00a0t)\u001b\u00c8\u0016\u001a\u00b7\u00bf\u0015\u0001{M\u00ad";
                     int j1 = "~\u00fdLq\u0005\u0017!\u00a0fC\u00b6\u00ed3\u00b8Yp\u00a8\u0011\u00a0t)\u001b\u00c8\u0016\u001a\u00b7\u00bf\u0015\u0001{M\u00ad"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l4 = i1++;
                        long i5 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b5 = -1;

                        while (true) {
                           long k1 = i5;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(k1 >>> 56),
                                 (byte)(k1 >>> 48),
                                 (byte)(k1 >>> 40),
                                 (byte)(k1 >>> 32),
                                 (byte)(k1 >>> 24),
                                 (byte)(k1 >>> 16),
                                 (byte)(k1 >>> 8),
                                 (byte)k1
                              }
                           );
                           long k5 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b5) {
                              case 0:
                                 along1[l4] = k5;
                                 if (b0 >= j1) {
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int j = 1; j < 8; j++) {
                                       abyte4[j] = (byte)(k2 << j * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long k = -4055987258384216327L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(k >>> 56),
                                          (byte)(k >>> 48),
                                          (byte)(k >>> 40),
                                          (byte)(k >>> 32),
                                          (byte)(k >>> 24),
                                          (byte)(k >>> 16),
                                          (byte)(k >>> 8),
                                          (byte)k
                                       }
                                    );
                                    long j5 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b4 = -1;
                                    long ix = j5;
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(Zoom.class, b<"y">(7034, 5128375715143922959L ^ k2), b<"y">(8468, 5209652075290201963L ^ k2), 0),
                                       new PropertyReference1Impl(
                                          Zoom.class, b<"y">(7314, 1618398097673040618L ^ k2), b<"y">(31912, 6087697475457831636L ^ k2), 0
                                       ),
                                       new PropertyReference1Impl(Zoom.class, b<"y">(5568, 182762965346237366L ^ k2), b<"y">(13613, 4525849050160110419L ^ k2), 0),
                                       new PropertyReference1Impl(
                                          Zoom.class, b<"y">(18330, 3223530467364137447L ^ k2), b<"y">(25397, 998957059388853583L ^ k2), 0
                                       )
                                    };
                                    Z = akproperty;
                                    X = new Zoom(i4);
                                    u = SettingFactory.B(
                                       l2,
                                       X,
                                       b<"y">(29694, 1466941118592277893L ^ k2),
                                       new Keybind(0, k3, false, false, (int)along[0], null),
                                       (char)i3,
                                       null,
                                       null,
                                       (int)along[3],
                                       (short)j3,
                                       null
                                    );
                                    i = SettingFactory.H(
                                       X, b<"y">(29499, 102282945250221384L ^ k2), 8.0F, RangesKt.rangeTo(1.0F, 25.0F), null, null, (int)along[2], null, l3
                                    );
                                    t = SettingFactory.B(
                                       l2,
                                       X,
                                       b<"y">(18598, 1469040180983588561L ^ k2),
                                       new Keybind(0, k3, false, false, (int)along[1], null),
                                       (char)i3,
                                       null,
                                       null,
                                       (int)along[4],
                                       (short)j3,
                                       null
                                    );
                                    n = SettingFactory.H(
                                       X, b<"y">(31342, 9182031768246768666L ^ k2), 0.75F, RangesKt.rangeTo(0.1F, 1.0F), null, null, (int)along[5], null, l3
                                    );
                                    Q = new ch(j4, yr.OUT_QUINT, ix);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l4] = k5;
                                 if (b0 < j1) {
                                    continue label46;
                                 }

                                 s = "\u00cb\"\u00c2\u00eb\u00fae\u00e87\u00beQn\u00f4e.\u00ba\u0080";
                                 j1 = "\u00cb\"\u00c2\u00eb\u00fae\u00e87\u00beQn\u00f4e.\u00ba\u0080".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l4 = i1++;
                           i5 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b5 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(k4);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k4 += c0) < j2) {
                     c0 = s1.charAt(k4);
                     continue label64;
                  }

                  s1 = "e\u0019\u0017\u00cb\u00c9OY\u00e2\u0082K\u00e9)Y.\u00fd>\u00da\u00aa\u008d6E\u00e1\u007f\u000e?\u0098H\u0081\u00e2\u0017\u00d4\u0019\u0010\u00db\u00de:\u00f30\u00caa\u00ef\u00c5\u00f6@\u00b1\u007f\u00b5\u0014U";
                  j2 = "e\u0019\u0017\u00cb\u00c9OY\u00e2\u0082K\u00e9)Y.\u00fd>\u00da\u00aa\u008d6E\u00e1\u007f\u000e?\u0098H\u0081\u00e2\u0017\u00d4\u0019\u0010\u00db\u00de:\u00f30\u00caa\u00ef\u00c5\u00f6@\u00b1\u007f\u00b5\u0014U"
                     .length();
                  c0 = ' ';
                  k4 = -1;
            }

            s2 = s1.substring(++k4, k4 + c0);
            b1 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8293;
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
            throw new RuntimeException("su/catlean/rb", exception);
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
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(ix, j);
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
         throw new RuntimeException("su/catlean/rb" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
