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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class ItemUseTweaks extends Module {
   @NotNull
   public static final ItemUseTweaks W;
   @NotNull
   private static final IntSetting t;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting h;
   @NotNull
   private static final BoolSetting R;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final BoolSetting u;
   private static final long a = xf.a(586108676780200604L, -2551006612201603886L, MethodHandles.lookup().lookupClass()).a(79171852180709L);
   private static final String[] c;
   private static final String[] e;
   private static final Map g = new HashMap(13);

   private ItemUseTweaks(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 127044521308089L;
      super(b<"j">(12389, 6714228395477045381L ^ var1), SubCategories.H(), null, ix, 4, null);
   }

   private final int T(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 37750239759506L;
      return ((Number)t.p(this, ix, N[0])).intValue();
   }

   private final boolean M(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 121260841357479L;
      return (Boolean)d.p(this, ix, N[1]);
   }

   private final void L(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 132249000176937L;
      d.E(this, ix, N[1], var3);
   }

   public final boolean r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 81874653104089L;
      return (Boolean)h.p(this, ix, N[2]);
   }

   public final void D(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 108688185232956L;
      h.E(this, ix, N[2], var3);
   }

   private final boolean C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 47380568821427L;
      return (Boolean)R.p(this, ix, N[3]);
   }

   private final void I(boolean var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 15278872634685L;
      R.E(this, ix, N[3], var1);
   }

   private final boolean I(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 44372181357290L;
      return (Boolean)i.p(this, ix, N[4]);
   }

   private final void m(int var1, boolean var2, char var3, int var4) {
      long ix = ((long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long j = ix ^ 134731276703693L;
      i.E(this, j, N[4], var2);
   }

   public final boolean b(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 119803122359562L;
      return (Boolean)u.p(this, ix, N[5]);
   }

   public final void J(long param1, boolean param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemUseTweaks.txt]
   }

   @Flow
   public final void C(@NotNull PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemUseTweaks.txt]
   }

   private final boolean r(Item param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemUseTweaks.txt]
   }

   static {
      long l1 = a ^ 113467874350893L;
      long i2 = l1 ^ 113682999709560L;
      long j2 = l1 ^ 75772793461524L;
      long k2 = l1 ^ 105816250409888L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[24];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ItemUseTweaks/2.txt>";
      int k1 = 3354 /* encrypted table #0, raw/blobs/ItemUseTweaks/0.txt */;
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
                     e = new String[24];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "\u0016\"%\u00c2\u00cd[\u0095\u0011N-'\f\u00ce\u0014W\u00c8";
                     int k = "\u0016\"%\u00c2\u00cd[\u0095\u0011N-'\f\u00ce\u0014W\u00c8".length();
                     byte b0 = 0;

                     label37:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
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
                                    KProperty[] akproperty = new KProperty[(int)along[3]];
                                    akproperty[0] = new PropertyReference1Impl(
                                       ItemUseTweaks.class, b<"j">(30930, 6731307406085511631L ^ l1), b<"j">(26184, 8541176697108776776L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       ItemUseTweaks.class, b<"j">(26216, 6299808074656761697L ^ l1), b<"j">(16590, 8600040346200695253L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       ItemUseTweaks.class, b<"j">(9175, 4050154540203705053L ^ l1), b<"j">(8747, 1748131403533288244L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       ItemUseTweaks.class, b<"j">(2740, 3057326640988269500L ^ l1), b<"j">(30333, 2258400454307534715L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       ItemUseTweaks.class, b<"j">(167, 5990660701620412837L ^ l1), b<"j">(29238, 9211457093470835498L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       ItemUseTweaks.class, b<"j">(30262, 4618411381392365367L ^ l1), b<"j">(7743, 8883168536607702823L ^ l1), 0
                                    );
                                    N = akproperty;
                                    W = new ItemUseTweaks(j2);
                                    t = SettingFactory.i(W, i2, b<"j">(24012, 9133901711675784399L ^ l1), 1, new IntRange(0, 4), null, null, (int)along[2], null);
                                    d = SettingFactory.r(W, b<"j">(4376, 337039711007387679L ^ l1), false, null, null, (int)along[1], k2, null);
                                    h = SettingFactory.r(W, b<"j">(15061, 3781141182893267931L ^ l1), false, null, null, (int)along[0], k2, null);
                                    R = SettingFactory.r(W, b<"j">(23893, 2420505375076351064L ^ l1), false, null, null, (int)along[0], k2, null);
                                    i = SettingFactory.r(W, b<"j">(31857, 2906130938347117935L ^ l1), false, null, null, (int)along[0], k2, null);
                                    u = SettingFactory.r(W, b<"j">(28465, 3204561427283922493L ^ l1), true, null, null, (int)along[0], k2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label37;
                                 }

                                 s = "|z'6\u00f3\u008b\u0095\u0014NA\u00f7\u00db\u00d2\u00b70K";
                                 k = "|z'6\u00f3\u008b\u0095\u0014NA\u00f7\u00db\u00d2\u00b70K".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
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

                  s1 = "<encrypted string table #3 — raw/blobs/ItemUseTweaks/3.txt>";
                  k1 = 698 /* encrypted table #1, raw/blobs/ItemUseTweaks/1.txt */;
                  c0 = 24;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 11469;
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
            throw new RuntimeException("su/catlean/ai", exception);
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
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/ai" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
