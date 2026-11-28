package su.catlean.module.player;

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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputEvent;
import su.catlean.event.events.player.ClickSlotEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class InventoryThrow extends Module {
   @NotNull
   public static final InventoryThrow Y;
   static final KProperty[] t;
   @NotNull
   private static final IntSetting P;
   private static boolean h;
   private static boolean a;
   @NotNull
   private static final ii W;
   private static final long c = xf.a(-3779814514963363623L, 6611757516345716206L, MethodHandles.lookup().lookupClass()).a(21796440415603L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map n;

   private InventoryThrow(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 137936137450594L;
      super(b<"r">(11592, 5283934235157865097L ^ var1), SubCategories.J(), null, ix, 4, null);
   }

   public final int U(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 19832138329979L;
      String[] astring = xm.a<"m">(9202361660779321518L, var1);

      try {
         int jx = ((Number)P.p(this, ix, t[0])).intValue();
         if (xm.a<"m">(9174980309545306447L, var1) == 0) {
            xm.a<"m">(new String[2], 9198726091482980095L, var1);
         }

         return jx;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 9218785551358938688L, var1);
      }
   }

   public final void t(char var1, int var2, int var3, char var4) {
      long ix = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ c;
      long jx = ix ^ 87513682430183L;
      String[] astring = xm.a<"m">(-7087232587537564994L, ix);
      P.E(this, jx, t[0], var2);
      if (astring != null) {
         int k = xm.a<"m">(-7114456694582006945L, ix);
         xm.a<"m">(++k, -7084152030119848796L, ix);
      }
   }

   @Flow
   private final void S(ClickSlotEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryThrow.txt]
   }

   @Flow
   private final void T(InputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryThrow.txt]
   }

   @Flow
   private final void A(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryThrow.txt]
   }

   static {
      long l1 = c ^ 7033249504731L;
      long i2 = l1 ^ 47576990075449L;
      long j2 = l1 ^ 71059755735546L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/InventoryThrow/1.txt>";
      int k1 = 1431 /* encrypted table #0, raw/blobs/InventoryThrow/0.txt */;
      char c0 = 136;
      int k2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int j3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (j3) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     d = astring;
                     e = new String[7];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[13];
                     int jx = 0;
                     String s = "=(\u00ada\rV\u00d5\u009361\u00b7!\u00a1\f\u0012\u00ae 2G\u00a6t-{R\u0097XD\u0082\u00a3h6^I\u00e2u\u00ef\u00b6w[\u008dx\u009dc\u008b*L\u00eb\u00fd\u00fc\u00dfI\u001e6t',\u00f7T\u00e5@\u00ad\\\u00b4\u00aa\u001b(&\u0019\u00d3(\u00a1\u00e4\u0081\u001de\u00f12\u0080\u00d6*B\u001d)\u00f2\u001c#3\u00a3";
                     int k = "=(\u00ada\rV\u00d5\u009361\u00b7!\u00a1\f\u0012\u00ae 2G\u00a6t-{R\u0097XD\u0082\u00a3h6^I\u00e2u\u00ef\u00b6w[\u008dx\u009dc\u008b*L\u00eb\u00fd\u00fc\u00dfI\u001e6t',\u00f7T\u00e5@\u00ad\\\u00b4\u00aa\u001b(&\u0019\u00d3(\u00a1\u00e4\u0081\u001de\u00f12\u0080\u00d6*B\u001d)\u00f2\u001c#3\u00a3"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j3 = jx++;
                        long l2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = l2;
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
                           long i3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[j3] = i3;
                                 if (b0 >= k) {
                                    i = along;
                                    j = new Integer[13];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          InventoryThrow.class, b<"r">(24364, 634732056106212426L ^ l1), b<"r">(20745, 7535902786928513640L ^ l1), 0
                                       )
                                    };
                                    t = akproperty;
                                    Y = new InventoryThrow(i2);
                                    P = SettingFactory.i(
                                       Y,
                                       j2,
                                       b<"r">(16191, 642630147214277724L ^ l1),
                                       c<"b">(15831, 7163228052438867789L ^ l1),
                                       new IntRange(0, c<"b">(26397, 4518625665648362883L ^ l1)),
                                       null,
                                       null,
                                       c<"b">(30403, 5315411816869696599L ^ l1),
                                       null
                                    );
                                    W = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j3] = i3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00a2\u00b1\u0098<KZ\\\u00bb\u00c7K\u0099\u0014\u0095P\u009a\u009f";
                                 k = "\u00a2\u00b1\u0098<KZ\\\u00bb\u00c7K\u0099\u0014\u0095P\u009a\u009f".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j3 = jx++;
                           l2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label54;
                  }

                  s1 = "\u00f9\b\u009eFY\u00ae\u00b5\u00b611\u00a3\u00f5zX\u00e5\u00cb\u0017(u\u007fG\u0001\u0083\u0019 \u00c1a\u00fc\u00ffq\u008c#\u00a1?t\u00a0\u001f\u00ad\u00ff\u00aa\u00f1\u008c\u0091{\u008b*[\u00f5}\u0010\u00d7\u00ec\u001e\u00d2-HM";
                  k1 = "\u00f9\b\u009eFY\u00ae\u00b5\u00b611\u00a3\u00f5zX\u00e5\u00cb\u0017(u\u007fG\u0001\u0083\u0019 \u00c1a\u00fc\u00ffq\u008c#\u00a1?t\u00a0\u001f\u00ad\u00ff\u00aa\u00f1\u008c\u0091{\u008b*[\u00f5}\u0010\u00d7\u00ec\u001e\u00d2-HM"
                     .length();
                  c0 = 24;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            j3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22566;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jq", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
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
         throw new RuntimeException("su/catlean/jq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31196;
      if (j[ix] == null) {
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
         long jx = i[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jq", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/jq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
