package su.catlean.module.world;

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
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.oy;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class AutoTill extends Module {
   @NotNull
   public static final AutoTill o;
   static final KProperty[] q;
   @NotNull
   private static final EnumSetting J;
   @NotNull
   private static final IntSetting e;
   @NotNull
   private static final oy t;
   private static final long a = xf.a(-4577135137583453032L, -7132790416380939195L, MethodHandles.lookup().lookupClass()).a(173682099354129L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private AutoTill(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 38871716349415L;
      super(b<"x">(4928, 3101281764288883512L ^ var1), SubCategories.h(), null, ix, 4, null);
   }

   private final uv I(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 128476249544201L;
      return (uv)J.p(this, ix, q[0]);
   }

   private final void Y(long var1, uv var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 36940370869890L;
      J.E(this, ix, q[0], var3);
   }

   private final int L(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 25296546574262L;
      return ((Number)e.p(this, ix, q[1])).intValue();
   }

   private final void h(int var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 93796298662080L;
      e.E(this, ix, q[1], var1);
   }

   @Flow
   private final void Y(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTill.txt]
   }

   private static final boolean I(ItemStack var0) {
      long ix = a ^ 100860562278946L;
      Intrinsics.checkNotNullParameter(var0, b<"x">(9397, 2175069103857613997L ^ ix));
      return var0.getItem() instanceof HoeItem;
   }

   private static final Unit V(BlockHitResult var0) {
      long ix = a ^ 30928562376810L;
      long jx = ix ^ 121502912096872L;
      long k = ix ^ 5919827070933L;
      lz.j(k).useItemOn(lz.l(jx), InteractionHand.MAIN_HAND, var0);
      lz.l(jx).swing(InteractionHand.MAIN_HAND);
      return Unit.INSTANCE;
   }

   private static final Unit j(ga var0, BlockHitResult var1) {
      long ix = a ^ 128828798354865L;
      long jx = ix ^ 77372875735644L;
      long k = ix ^ 137518258767581L;
      p2.N.i(var0.S(), o.I(jx), k, AutoTill::V);
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 91974674397280L;
      long i2 = l1 ^ 35936774381063L;
      long j2 = l1 ^ 33268766074432L;
      long k2 = l1 ^ 120645916014333L;
      long k4 = l1 ^ 107981057477130L;
      int l2 = (int)((l1 ^ 107981057477130L) >>> 48);
      int i3 = (int)((l1 ^ 107981057477130L) << 16 >>> 32);
      int j3 = (int)(k4 << 48 >>> 48);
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
      String s1 = "<encrypted string table #1 — raw/blobs/AutoTill/1.txt>";
      int k1 = 1164 /* encrypted table #0, raw/blobs/AutoTill/0.txt */;
      char c0 = 16;
      int k3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k3, k3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((k3 += c0) >= k1) {
                     c = astring;
                     d = new String[11];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int jx = 0;
                     String s = "\u0097j\u0095\u0098\u0016\\\u00f2\u0014\u009e\u00e5YNZA\u00c0-";
                     int k = "\u0097j\u0095\u0098\u0016\\\u00f2\u0014\u009e\u00e5YNZA\u00c0-".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l3 = jx++;
                        long i4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = i4;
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
                           long j4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[l3] = j4;
                                 if (b0 >= k) {
                                    h = along;
                                    i = new Integer[4];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          AutoTill.class, b<"x">(12527, 1830689817591093951L ^ l1), b<"x">(32475, 5661206854927373454L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          AutoTill.class, b<"x">(24211, 7195567336642901192L ^ l1), b<"x">(13456, 3658552427247804097L ^ l1), 0
                                       )
                                    };
                                    q = akproperty;
                                    o = new AutoTill(i2);
                                    J = SettingFactory.P(
                                       o,
                                       b<"x">(16788, 4647224027994844103L ^ l1),
                                       uv.SILENT_FULL,
                                       j2,
                                       null,
                                       null,
                                       c<"u">(2930, 7009702426059797515L ^ l1),
                                       null
                                    );
                                    e = SettingFactory.i(
                                       o,
                                       k2,
                                       b<"x">(21686, 4626528305198759648L ^ l1),
                                       0,
                                       new IntRange(0, c<"u">(19095, 8836246249945150959L ^ l1)),
                                       null,
                                       null,
                                       c<"u">(4908, 9199917720483720278L ^ l1),
                                       null
                                    );
                                    t = new oy((short)l2, i3, (char)j3);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "H\u009e\u00de-\u0099\u00a2\u00e0}\u00c8V\u00f0\b?Y\u00c0\u00da";
                                 k = "H\u009e\u00de-\u0099\u00a2\u00e0}\u00c8V\u00f0\b?Y\u00c0\u00da".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = jx++;
                           i4 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k3 += c0) < k1) {
                     c0 = s1.charAt(k3);
                     continue label54;
                  }

                  s1 = "\u00eeR\u00e1\nzi\u00fbr;\u00f4{\u00c7\u00c4\u0019<\u0080\u0018\u000b\u00a5+ \u0093~2U\u00ff\u0097\u0092\u00c6\u00c8\u00f9U}\u00b3\u0007\u0002>D\u0083ji";
                  k1 = "\u00eeR\u00e1\nzi\u00fbr;\u00f4{\u00c7\u00c4\u0019<\u0080\u0018\u000b\u00a5+ \u0093~2U\u00ff\u0097\u0092\u00c6\u00c8\u00f9U}\u00b3\u0007\u0002>D\u0083ji"
                     .length();
                  c0 = 16;
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7701;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rx", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
         throw new RuntimeException("su/catlean/rx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19261;
      if (i[ix] == null) {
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rx", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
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
         throw new RuntimeException("su/catlean/rx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
