package su.catlean.module.combat;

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
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class PacketInteract extends Module {
   @NotNull
   public static final PacketInteract V;
   static final KProperty[] T;
   @NotNull
   private static final EnumSetting w;
   @NotNull
   private static final IntSetting N;
   @NotNull
   private static final IntSetting j;
   @NotNull
   private static final ii P;
   private static final long a = xf.a(4928581549347245093L, 5717426304759239081L, MethodHandles.lookup().lookupClass()).a(193386417998678L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private PacketInteract(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 92449204579889L;
      super(b<"n">(17029, 3795163527601986046L ^ var1), SubCategories.K(), null, i, 4, null);
   }

   private final z2 x(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 3349163771527L;
      return (z2)w.p(this, i, T[0]);
   }

   private final int t(int var1, short var2, int var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = i ^ 46563369680078L;
      return ((Number)N.p(this, jx, T[1])).intValue();
   }

   private final int b(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 138985219650509L;
      return ((Number)j.p(this, i, T[2])).intValue();
   }

   @Flow
   public final void T(@NotNull Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PacketInteract.txt]
   }

   static {
      long l1 = a ^ 137491425643719L;
      long i2 = l1 ^ 38648105748393L;
      long j2 = l1 ^ 88912711194388L;
      long k2 = l1 ^ 133359201304950L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/PacketInteract/1.txt>";
      int k1 = 1054 /* encrypted table #0, raw/blobs/PacketInteract/0.txt */;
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
                     d = new String[11];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int jx = 0;
                     String s = "\u0004\u009e6\u0016\u001cf\tz\u00a2\u0083\u00c1\u00e4\u00b7\u009f\u00002\u0010\u00b9\u00aa\u00fa`tk\u00c9D\u00d2J\u00d8k\u00ee\u00fb\u00a40&r\u00ea$s;\u0005";
                     int k = "\u0004\u009e6\u0016\u001cf\tz\u00a2\u0083\u00c1\u00e4\u00b7\u009f\u00002\u0010\u00b9\u00aa\u00fa`tk\u00c9D\u00d2J\u00d8k\u00ee\u00fb\u00a40&r\u00ea$s;\u0005"
                        .length();
                     byte b0 = 0;

                     label37:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = jx++;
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
                                       new PropertyReference1Impl(
                                          PacketInteract.class, b<"n">(28163, 6256886885781351781L ^ l1), b<"n">(6826, 6555051897169402314L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          PacketInteract.class, b<"n">(14046, 7347853732116428212L ^ l1), b<"n">(29031, 6880725907707638284L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          PacketInteract.class, b<"n">(7092, 8926249144564209878L ^ l1), b<"n">(18979, 6089754383749122372L ^ l1), 0
                                       )
                                    };
                                    T = akproperty;
                                    V = new PacketInteract(k2);
                                    w = SettingFactory.P(V, b<"n">(22732, 8555235638261521327L ^ l1), z2.LEFT, i2, null, null, (int)along[1], null);
                                    N = SettingFactory.i(
                                       V,
                                       j2,
                                       b<"n">(1132, 509926296291165957L ^ l1),
                                       (int)along[4],
                                       new IntRange(0, (int)along[6]),
                                       null,
                                       null,
                                       (int)along[3],
                                       null
                                    );
                                    j = SettingFactory.i(
                                       V,
                                       j2,
                                       b<"n">(5164, 8222843765837518664L ^ l1),
                                       (int)along[2],
                                       new IntRange(0, (int)along[0]),
                                       null,
                                       null,
                                       (int)along[5],
                                       null
                                    );
                                    P = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label37;
                                 }

                                 s = "\u00d81\u00b3$ \u0093\u009a\u00ef\u0011\u008a;\u0091\u001d#7\u0093";
                                 k = "\u00d81\u00b3$ \u0093\u009a\u00ef\u0011\u008a;\u0091\u001d#7\u0093".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = jx++;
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

                  s1 = "\u00adZ\u00e2\u0004Ut\u00d7Y\u0019b\u00e1\u00f4\u00ca\u0015\u00e6\u00ec\u0010!y\u00cd\u00bd\u0084G\u00f0\u00b8\u00af\u0011\u00a4\u0080gDO\u0000";
                  k1 = "\u00adZ\u00e2\u0004Ut\u00d7Y\u0019b\u00e1\u00f4\u00ca\u0015\u00e6\u00ec\u0010!y\u00cd\u00bd\u0084G\u00f0\u00b8\u00af\u0011\u00a4\u0080gDO\u0000"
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
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 22220;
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
            throw new RuntimeException("su/catlean/ax", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
      long jx = (Long)var3[1];
      String s = b(i, jx);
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
         throw new RuntimeException("su/catlean/ax" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
