package su.catlean.module.movement;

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
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class AutoHorseJump extends Module {
   @NotNull
   public static final AutoHorseJump Q;
   static final KProperty[] n;
   @NotNull
   private static final EnumSetting B;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final BoolSetting J;
   @NotNull
   private static final BoolSetting r;
   private static final long a = xf.a(-1200764391373778908L, -2734650144980639443L, MethodHandles.lookup().lookupClass()).a(68543346025111L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private AutoHorseJump(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 1914957939743L;
      super(b<"b">(30856, 4691890363778543651L ^ var1), SubCategories.H(), null, ix, 4, null);
   }

   private final tv c(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 25250936701177L;
      return (tv)B.p(this, ix, n[0]);
   }

   private final boolean s(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 23307444947506L;
      return (Boolean)e.p(this, jx, n[1]);
   }

   private final boolean H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 101805865657840L;
      return (Boolean)J.p(this, ix, n[2]);
   }

   private final boolean T(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      long jx = ix ^ 62746687934009L;
      return (Boolean)r.p(this, jx, n[3]);
   }

   @Flow
   private final void j(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoHorseJump.txt]
   }

   private final float T(ItemStack var1, byte var2, long var3) {
      long ix = ((long)var2 << 56 | var3 << 8 >>> 8) ^ a;
      long jx = ix ^ 57140926760670L;
      return EnchantmentHelper.getItemEnchantmentLevel(
         (Holder)((Registry)lz.M(jx).registryAccess().lookup(Enchantments.QUICK_CHARGE.registryKey()).get()).get(Enchantments.QUICK_CHARGE.identifier()).get(),
         (ItemInstance)var1
      );
   }

   static {
      long l1 = a ^ 93068132961629L;
      long i2 = l1 ^ 33189448414443L;
      long j2 = l1 ^ 117157305305230L;
      long k2 = l1 ^ 5823654406850L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/AutoHorseJump/2.txt>";
      int k1 = 1328 /* encrypted table #0, raw/blobs/AutoHorseJump/0.txt */;
      char c0 = 24;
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
                     c = astring;
                     d = new String[15];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int jx = 0;
                     String s = "\u009e\u0087?\u00c9\"\u0005\u00fa\u00fe\u00ab\u00bf\u0098\u0087O\u001ft\u00b7\u00d7u\u00a2\u0095<\u0089\u008bV\u008b\u001b\u00e7\f\u00aa\u00fb\u0017\u00c6";
                     int k = "\u009e\u0087?\u00c9\"\u0005\u00fa\u00fe\u00ab\u00bf\u0098\u0087O\u001ft\u00b7\u00d7u\u00a2\u0095<\u0089\u008bV\u008b\u001b\u00e7\f\u00aa\u00fb\u0017\u00c6"
                        .length();
                     byte b0 = 0;

                     label36:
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
                                    h = along;
                                    i = new Integer[6];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          AutoHorseJump.class, b<"b">(18425, 7371775567637204513L ^ l1), b<"b">(31133, 779398983667347535L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          AutoHorseJump.class, b<"b">(11660, 3856024028925076575L ^ l1), b<"b">(28387, 4692007748365182775L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(AutoHorseJump.class, b<"b">(21645, 1419954004836703568L ^ l1), b<"b">(18057, 66578248806027093L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          AutoHorseJump.class, b<"b">(27750, 1122885589142365628L ^ l1), b<"b">(23302, 6361028371173167831L ^ l1), 0
                                       )
                                    };
                                    n = akproperty;
                                    Q = new AutoHorseJump(k2);
                                    B = SettingFactory.P(
                                       Q, b<"b">(28250, 6180415429984511873L ^ l1), tv.Legit, i2, null, null, c<"g">(25279, 1161324278257512018L ^ l1), null
                                    );
                                    e = SettingFactory.r(Q, b<"b">(7681, 6602572229026060254L ^ l1), true, null, null, c<"g">(26004, 3316377704086399352L ^ l1), j2, null);
                                    J = SettingFactory.r(Q, b<"b">(25810, 8865370306466704647L ^ l1), true, null, null, c<"g">(26004, 3316377704086399352L ^ l1), j2, null);
                                    r = SettingFactory.r(Q, b<"b">(21037, 6035916074158676989L ^ l1), true, null, null, c<"g">(26004, 3316377704086399352L ^ l1), j2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0013\u009a\u001d\u00c3\u00bc\u009c\u007fl\u0083\u008b0G\u0018\u0082\u00ae\u00da";
                                 k = "\u0013\u009a\u001d\u00c3\u00bc\u009c\u007fl\u0083\u008b0G\u0018\u0082\u00ae\u00da".length();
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
                     continue label54;
                  }

                  s1 = "<encrypted string table #3 — raw/blobs/AutoHorseJump/3.txt>";
                  k1 = 682 /* encrypted table #1, raw/blobs/AutoHorseJump/1.txt */;
                  c0 = ' ';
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12084;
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
            throw new RuntimeException("su/catlean/r8", exception);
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
         throw new RuntimeException("su/catlean/r8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10754;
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
            throw new RuntimeException("su/catlean/r8", exception);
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
         throw new RuntimeException("su/catlean/r8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
