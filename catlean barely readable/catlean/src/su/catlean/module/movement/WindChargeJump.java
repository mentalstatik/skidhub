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
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.p8;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class WindChargeJump extends Module {
   @NotNull
   public static final WindChargeJump R;
   static final KProperty[] w;
   @NotNull
   private static final EnumSetting I;
   private static final long a = xf.a(-3880601590471415664L, -3421560295780971722L, MethodHandles.lookup().lookupClass()).a(173399609881656L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private WindChargeJump(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 86668242467336L;
      super(b<"a">(18705, 906443962826219969L ^ var1), SubCategories.T(), null, ix, 4, null);
   }

   private final uv O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 20289474051562L;
      return (uv)I.p(this, ix, w[0]);
   }

   private final void M(uv var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 74289533783630L;
      I.E(this, ix, w[0], var1);
   }

   @Override
   public void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/WindChargeJump.txt]
   }

   @Flow(
      priority = -10
   )
   private final void h(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/WindChargeJump.txt]
   }

   private final void P(v1 var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 42586940345609L;
      long j = var2 ^ 84438631139946L;
      long k = var2 ^ 149438444135L;
      long k1 = var2 ^ 127031964660827L;
      int l = (int)((var2 ^ 127031964660827L) >>> 32);
      int i1 = (int)((var2 ^ 127031964660827L) << 32 >>> 48);
      int j1 = (int)(k1 << 48 >>> 48);
      ga ga = p2.N.i(WindChargeJump::Q, k, this.O(ix));

      try {
         if (ga.b()) {
            n8.D.p(j, new p8(l, (char)i1, var1, c<"u">(14587, 5492280849672793680L ^ var2), WindChargeJump::f, j1));
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2408315265457196112L, var2);
      }
   }

   private static final boolean Q(ItemStack var0) {
      long ix = a ^ 107491276494222L;
      Intrinsics.checkNotNullParameter(var0, b<"a">(5380, 6795844147054825258L ^ ix));
      return Intrinsics.areEqual(var0.getItem(), Items.WIND_CHARGE);
   }

   private static final Unit M() {
      long ix = a ^ 111643729045654L;
      long j = ix ^ 47226383483776L;
      long j1 = ix ^ 98542604607440L;
      int k = (int)((ix ^ 98542604607440L) >>> 32);
      int l = (int)((ix ^ 98542604607440L) << 32 >>> 48);
      int i1 = (int)(j1 << 48 >>> 48);
      y6.I(InteractionHand.MAIN_HAND, 0.0F, 0.0F, c<"u">(24445, 4984224142989033542L ^ ix), null, j);
      Packet packet = (Packet)(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
      lh.r(k, packet, l, i1);
      return Unit.INSTANCE;
   }

   private static final Unit f(ga var0) {
      long ix = a ^ 51703729387922L;
      long j = ix ^ 135096279160220L;
      long k = ix ^ 119478651586606L;
      p2.N.i(var0.S(), R.O(j), k, WindChargeJump::M);
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 48159321097556L;
      long i2 = l1 ^ 50297536096676L;
      long j2 = l1 ^ 58604280093916L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/WindChargeJump/1.txt>";
      int k1 = 1307 /* encrypted table #0, raw/blobs/WindChargeJump/0.txt */;
      char c0 = '8';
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
                     c = astring;
                     d = new String[9];
                     i = new HashMap(13);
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
                     String s = "|r\u0006b\u00e2Rx\u0090\u0014\u00e5HO:\u00ddA\u0000";
                     int k = "|r\u0006b\u00e2Rx\u0090\u0014\u00e5HO:\u00ddA\u0000".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j3 = j++;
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
                                    g = along;
                                    h = new Integer[4];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          WindChargeJump.class, b<"a">(7263, 5454367444211717794L ^ l1), b<"a">(26327, 5996578611502951467L ^ l1), 0
                                       )
                                    };
                                    w = akproperty;
                                    R = new WindChargeJump(j2);
                                    I = SettingFactory.P(
                                       R,
                                       b<"a">(24473, 7858430414622594407L ^ l1),
                                       uv.SILENT_FULL,
                                       i2,
                                       null,
                                       null,
                                       c<"u">(430, 2948707800024183636L ^ l1),
                                       null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j3] = i3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00e59\u009c\u00ca\u00e5ne0\u007f$<\u00a9\u00c6\u0005\u00f1t";
                                 k = "\u00e59\u009c\u00ca\u00e5ne0\u007f$<\u00a9\u00c6\u0005\u00f1t".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j3 = j++;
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

                  s1 = "F\u009e\u00beD\bp:\u009ei`\u008e\u00b9#\u0088CL\u00a4\u00a6\u00caU\u00fd\u0081#\u0081\u0010%\u00fc\u00d0\u00027\u00d8/U\u00a4\u00ecl\u00bb\u000b\u00d9\u00da\u00f3";
                  k1 = "F\u009e\u00beD\bp:\u009ei`\u008e\u00b9#\u0088CL\u00a4\u00a6\u00caU\u00fd\u0081#\u0081\u0010%\u00fc\u00d0\u00027\u00d8/U\u00a4\u00ecl\u00bb\u000b\u00d9\u00da\u00f3"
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12638;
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
            throw new RuntimeException("su/catlean/b9", exception);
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
         throw new RuntimeException("su/catlean/b9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 2394;
      if (h[ix] == null) {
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
         long j = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/b9", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = c(ix, j);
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
         throw new RuntimeException("su/catlean/b9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
