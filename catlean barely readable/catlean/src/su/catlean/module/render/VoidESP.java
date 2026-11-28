package su.catlean.module.render;

import java.awt.Color;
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
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.module.Module;

public final class VoidESP extends Module {
   @NotNull
   public static final VoidESP s;
   static final KProperty[] g;
   @NotNull
   private static final FloatSetting t;
   @NotNull
   private static final ColorSetting U;
   @NotNull
   private static final ColorSetting Y;
   private static final long a = xf.a(-6853814989648690748L, 6533617408141989523L, MethodHandles.lookup().lookupClass()).a(136884120023338L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private VoidESP(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 4235162590715L;
      super(b<"n">(1206, 6951186223192382833L ^ var1), SubCategories.V(), null, i, 4, null);
   }

   private final float c(int var1, int var2, byte var3) {
      long i = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      long j = i ^ 3830904172559L;
      return ((Number)t.p(this, j, g[0])).floatValue();
   }

   private final Color v(int var1, long var2) {
      long i = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      long j = i ^ 22826745570528L;
      return (Color)U.p(this, j, g[1]);
   }

   private final Color N(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 36614087770457L;
      return (Color)Y.p(this, i, g[2]);
   }

   @Flow
   private final void t(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VoidESP.txt]
   }

   private final Map n(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VoidESP.txt]
   }

   static {
      long l1 = a ^ 116391642278139L;
      long i2 = l1 ^ 127707429424978L;
      long j2 = l1 ^ 6399121671612L;
      long k2 = l1 ^ 64126891759232L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/VoidESP/1.txt>";
      int k1 = 1141 /* encrypted table #0, raw/blobs/VoidESP/0.txt */;
      char c0 = 16;
      int l2 = -1;

      label55:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k3) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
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
                     long[] along = new long[9];
                     int j = 0;
                     String sx = "\u00e3M\u00d7\u00ad\u0099W\u00cb\u00ad\u00cc\u00bf:\u00c1S\u00b4#.\u00d3\u00df\t\u00d8\u00d9\u008f\u00f0B\u0006g\u00ceI\u00d2\u00b0\u00c9\u00ceO\u00cc#hy\u0084Wz'\u0086x\u00d8\u009b\u00f3\u0089vB\u0080\u00d9\u00bb\u00da\u00d3\u009c)";
                     int k = "\u00e3M\u00d7\u00ad\u0099W\u00cb\u00ad\u00cc\u00bf:\u00c1S\u00b4#.\u00d3\u00df\t\u00d8\u00d9\u008f\u00f0B\u0006g\u00ceI\u00d2\u00b0\u00c9\u00ceO\u00cc#hy\u0084Wz'\u0086x\u00d8\u009b\u00f3\u0089vB\u0080\u00d9\u00bb\u00da\u00d3\u009c)"
                        .length();
                     byte b0 = 0;

                     label37:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = j++;
                        long i3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = i3;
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
                           long j3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= k) {
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(VoidESP.class, b<"n">(1338, 194612174120602059L ^ l1), b<"n">(18772, 8473212601685345698L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          VoidESP.class, b<"n">(21710, 6225992957730396221L ^ l1), b<"n">(21123, 3207165146533371505L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          VoidESP.class, b<"n">(5418, 4061939792536656339L ^ l1), b<"n">(29253, 2156838249313156784L ^ l1), 0
                                       )
                                    };
                                    g = akproperty;
                                    s = new VoidESP(k2);
                                    t = SettingFactory.H(
                                       s, b<"n">(28231, 3593285010189427376L ^ l1), 1.0F, RangesKt.rangeTo(0.01F, 3.0F), null, null, (int)along[1], null, i2
                                    );
                                    U = SettingFactory.T(
                                       s,
                                       b<"n">(5554, 2877299175874582857L ^ l1),
                                       new Color((int)along[2], (int)along[3], (int)along[3], (int)along[6]),
                                       j2,
                                       null,
                                       null,
                                       (int)along[7],
                                       null
                                    );
                                    Y = SettingFactory.T(
                                       s,
                                       b<"n">(311, 4549372506226249165L ^ l1),
                                       new Color((int)along[3], (int)along[5], (int)along[8], (int)along[0]),
                                       j2,
                                       null,
                                       null,
                                       (int)along[4],
                                       null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label37;
                                 }

                                 sx = "I\u0005\u0085\u008c?\u00b3\n\u00d0\u00ff\u00f2\u0001\u00b70\u00d4\u00f2]";
                                 k = "I\u0005\u0085\u008c?\u00b3\n\u00d0\u00ff\u00f2\u0001\u00b70\u00d4\u00f2]".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = j++;
                           i3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label55;
                  }

                  s1 = "\u00dd1M\u00a0!8\u00da\u00be\f\u00cd\u008fs\u00a8^\u0082!\u0018{\u00e3\u00d3J\u00f6\u0095\u0092Ee\u00b9\u0011\u0097E\u00e4 'BwyU\u00f5(\u00c3r";
                  k1 = "\u00dd1M\u00a0!8\u00da\u00be\f\u00cd\u008fs\u00a8^\u0082!\u0018{\u00e3\u00d3J\u00f6\u0095\u0092Ee\u00b9\u0011\u0097E\u00e4 'BwyU\u00f5(\u00c3r"
                     .length();
                  c0 = 16;
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            k3 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 10171;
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
            throw new RuntimeException("su/catlean/e1", exception);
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
      String sx = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/e1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
