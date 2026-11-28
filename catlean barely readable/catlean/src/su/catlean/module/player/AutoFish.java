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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.random.Random;
import kotlin.reflect.KProperty;
import net.minecraft.world.InteractionHand;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.ii;
import su.catlean.model.sb;
import su.catlean.model.uo;
import su.catlean.module.Module;

public final class AutoFish extends Module {
   @NotNull
   public static final AutoFish a;
   static final KProperty[] L;
   @NotNull
   private static final EnumSetting e;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static final BoolSetting s;
   @NotNull
   private static final BoolSetting W;
   private static boolean V;
   @NotNull
   private static final ii J;
   @NotNull
   private static final ii U;
   private static final long c = xf.a(-7924327107322396259L, 4377777100657456081L, MethodHandles.lookup().lookupClass()).a(218952544972676L);
   private static final String[] d;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map n;

   private AutoFish(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 116073453099970L;
      super(b<"d">(3113, 7626360355673054230L ^ var1), SubCategories.H(), null, ix, 4, null);
   }

   private final f0 H(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 71125013000948L;
      return (f0)e.p(this, ix, L[0]);
   }

   private final boolean s(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 115161851161182L;
      return (Boolean)o.p(this, ix, L[1]);
   }

   private final boolean Y(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 116807857549711L;
      return (Boolean)s.p(this, ix, L[2]);
   }

   private final boolean k(char var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 28588011607407L;
      return (Boolean)W.p(this, jx, L[3]);
   }

   @Override
   public void P(long var1) {
      V = false;
   }

   @Flow
   private final void x(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFish.txt]
   }

   @Flow(
      priority = -10
   )
   private final void V(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFish.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFish.txt]
   private final void n(short var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ c;
      long jx = ix ^ 91027725390709L;
      long k = ix ^ 40159636648113L;
      long i2 = ix ^ 102485746194446L;
      int l = (int)((ix ^ 102485746194446L) >>> 48);
      int i1 = (int)((ix ^ 102485746194446L) << 16 >>> 32);
      int j1 = (int)(i2 << 48 >>> 48);
      Module[] a_7 = xm.a<"m">(-1974898802814532197L, ix);

      label35: {
         label40: {
            try {
               if (a_7 != null) {
                  break label35;
               }

               if (!this.k((char)l, i1, (short)j1)) {
                  break label40;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, -1999114603022973132L, ix);
            }

            int k1 = (int)(Random.Default.nextDouble() * 150.0 + 200.0);
            tf tf = tf.a;
            boolean flag = false;
            tf.r().execute(new sb(k1));
            tf = tf.a;
            int l1 = k1 * 2;
            flag = false;

            try {
               tf.r().execute(new uo(l1));
               if (var3 <= 0) {
                  break label35;
               }

               if (a_7 == null) {
                  return;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -1999114603022973132L, ix);
            }
         }

         try {
            y6.I(InteractionHand.MAIN_HAND, 0.0F, 0.0F, c<"z">(8339, 931785333808046410L ^ ix), null, k);
            lz.l(jx).swing(InteractionHand.MAIN_HAND);
            y6.I(InteractionHand.MAIN_HAND, 0.0F, 0.0F, c<"z">(8339, 931785333808046410L ^ ix), null, k);
            lz.l(jx).swing(InteractionHand.MAIN_HAND);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -1999114603022973132L, ix);
         }
      }

      J.l();
   }

   private final int S(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoFish.txt]
   }

   public static final ii U() {
      return J;
   }

   static {
      long l1 = c ^ 34263541470139L;
      long i2 = l1 ^ 125607075887209L;
      long j2 = l1 ^ 42794039077881L;
      long k2 = l1 ^ 7281714070540L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[16];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoFish/1.txt>";
      int k1 = 1623 /* encrypted table #0, raw/blobs/AutoFish/0.txt */;
      char c0 = 16;
      int l2 = -1;

      label54:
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
                     d = astring;
                     g = new String[16];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[9];
                     int jx = 0;
                     String sx = "\u00acW5\u0015\u00f5tW\u00f7\u00ee\u00e2\u0011v\u00e8\u00ac*\u0012\u0094\u00c6`k\u0097\u0004P\u00e7NW\u00bc\u00af\u001c\u00eb\u00e8\u00ef\u0011\u00aa\u0091\u0084\u00db\u00abx\u00e5\u00f8\u0015\u00f0\tC\u00ba\u00bdd\u0004O>\u0086!\u0080$\u00d2";
                     int k = "\u00acW5\u0015\u00f5tW\u00f7\u00ee\u00e2\u0011v\u00e8\u00ac*\u0012\u0094\u00c6`k\u0097\u0004P\u00e7NW\u00bc\u00af\u001c\u00eb\u00e8\u00ef\u0011\u00aa\u0091\u0084\u00db\u00abx\u00e5\u00f8\u0015\u00f0\tC\u00ba\u00bdd\u0004O>\u0086!\u0080$\u00d2"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(k3, b0).getBytes("ISO-8859-1");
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
                                    i = along;
                                    j = new Integer[9];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          AutoFish.class, b<"d">(15876, 3669186178304080913L ^ l1), b<"d">(14958, 2208396126955567217L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          AutoFish.class, b<"d">(14754, 1356965072715348914L ^ l1), b<"d">(26179, 3921290543044306015L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          AutoFish.class, b<"d">(2342, 7795417547943037759L ^ l1), b<"d">(31059, 4207121099771132744L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          AutoFish.class, b<"d">(8513, 3134795422495466326L ^ l1), b<"d">(11589, 5560250360923713364L ^ l1), 0
                                       )
                                    };
                                    L = akproperty;
                                    a = new AutoFish(j2);
                                    e = SettingFactory.P(
                                       a, b<"d">(6167, 5244500809210681859L ^ l1), f0.V1_17, i2, null, null, c<"z">(22828, 7651118512148043717L ^ l1), null
                                    );
                                    o = SettingFactory.r(a, b<"d">(22037, 7924158123788866575L ^ l1), true, null, null, c<"z">(6429, 6269400765656209401L ^ l1), k2, null);
                                    s = SettingFactory.r(a, b<"d">(1762, 2219996060278375679L ^ l1), false, null, null, c<"z">(6429, 6269400765656209401L ^ l1), k2, null);
                                    W = SettingFactory.r(a, b<"d">(19281, 2407026152647821641L ^ l1), true, null, null, c<"z">(6429, 6269400765656209401L ^ l1), k2, null);
                                    J = new ii();
                                    U = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "u)\u00aa\u0096\u00fd\u009c)=\u008c\u00b08DXuI\u0018";
                                 k = "u)\u00aa\u0096\u00fd\u009c)=\u008c\u00b08DXuI\u0018".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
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
                     continue label54;
                  }

                  s1 = "\u009a\u009cx\u0003=\u00a3V\u0005)})\u0080I\u00aem=\u0010xp\u00ab\u00cah$A\u00b0\u000b8\u00ee\u00f0\u000b0\u00b7\u00d5";
                  k1 = "\u009a\u009cx\u0003=\u00a3V\u0005)})\u0080I\u00aem=\u0010xp\u00ab\u00cah$A\u00b0\u000b8\u00ee\u00f0\u000b0\u00b7\u00d5".length();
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10359;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/a7", exception);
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
         g[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = b(ix, jx);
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
         throw new RuntimeException("su/catlean/a7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25742;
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
            throw new RuntimeException("su/catlean/a7", exception);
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
         throw new RuntimeException("su/catlean/a7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
