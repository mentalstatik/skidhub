package su.catlean.module.player;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputEvent;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.FinishUsingItemEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.module.Module;
import su.catlean.setting.Keybind;

public final class ChorusControl extends Module {
   @NotNull
   public static final ChorusControl e;
   static final KProperty[] t;
   @NotNull
   private static final KeybindSetting n;
   @NotNull
   private static final ColorSetting C;
   private static boolean X;
   @NotNull
   private static final LinkedList Y;
   private static final long a = xf.a(2697271944843621280L, -6037919800573350681L, MethodHandles.lookup().lookupClass()).a(162911104693030L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);

   private ChorusControl(long var1, byte var3) {
      long i = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long j = i ^ 110201570565697L;
      super(b<"x">(13730, 2083874843408262857L ^ i), SubCategories.H(), null, j, 4, null);
   }

   private final Keybind S(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 35414097251109L;
      return (dd)n.p(this, i, t[0]);
   }

   private final Color m(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 19819150593551L;
      return (Color)C.p(this, i, t[1]);
   }

   @Override
   public void D(int var1, int var2) {
      Y.clear();
      X = false;
   }

   @Override
   public void P(long var1) {
      long i = var1 ^ 30475608446742L;

      try {
         if (X) {
            this.L(i);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1362992822945278699L, var1);
      }
   }

   @Flow
   public final void c(@NotNull Render3DEvent var1) {
      long i = a ^ 31492357943367L;
      long j = i ^ 80325997932460L;
      long k = i ^ 38595693009535L;
      String s1 = xm.a<"m">(-542585696951846809L, i);
      Intrinsics.checkNotNullParameter(var1, "e");
      String s = s1;

      label36: {
         label35: {
            try {
               flag = Y.isEmpty();
               if (s == null) {
                  break label36;
               }

               if (!flag) {
                  break label35;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -480152534567255721L, i);
            }

            flag = false;
            break label36;
         }

         flag = true;
      }

      try {
         if (flag) {
            h3 h3 = h3.M;
            Vec3 vec3 = CollectionsKt.first(Y).change().position();
            Intrinsics.checkNotNull(vec3);
            vec3 = vec3.add(-0.27, 0.0, -0.27);
            Vec3 vec31 = CollectionsKt.first(Y).change().position();
            Intrinsics.checkNotNull(vec31);
            h3.w(k, h3, new AABB(vec3, vec31.add(0.27, 1.8, 0.27)), this.m(j), null, 4, null);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -480152534567255721L, i);
      }

      if (s == null) {
         int l = xm.a<"m">(-477651792387748028L, i);
         xm.a<"m">(++l, -456169584002305857L, i);
      }
   }

   @Flow
   public final void s(@NotNull InputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChorusControl.txt]
   }

   @Flow
   public final void A(@NotNull ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChorusControl.txt]
   }

   @Flow
   private final void M(FinishUsingItemEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChorusControl.txt]
   }

   private final void L(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChorusControl.txt]
   }

   static {
      long l1 = a ^ 106863353593873L;
      long l4 = l1 ^ 127246426644094L;
      int i2 = (int)((l1 ^ 127246426644094L) >>> 32);
      int j2 = (int)((l1 ^ 127246426644094L) << 32 >>> 48);
      int k2 = (int)(l4 << 48 >>> 48);
      long l2 = l1 ^ 24440223742210L;
      long i3 = (l1 ^ 93838340570576L) >>> 8;
      int j3 = (int)((l1 ^ 93838340570576L) << 56 >>> 56);
      long k3 = l1 ^ 59012172031542L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ChorusControl/2.txt>";
      int k1 = 686 /* encrypted table #0, raw/blobs/ChorusControl/0.txt */;
      char c0 = ' ';
      int l3 = -1;

      label55:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l3 += c0) >= k1) {
                     c = astring;
                     d = new String[8];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int j = 0;
                     String s = "\u00d3\u00af\u00be'\u00ab\u00be\u00e2\u00b5\u00d7>\u00a3\u0090\u0082\u00e3l\u008e\u009b'@\u00f1d\u00d0\u0096\u007f";
                     int k = "\u00d3\u00af\u00be'\u00ab\u00be\u00e2\u00b5\u00d7>\u00a3\u0090\u0082\u00e3l\u008e\u009b'@\u00f1d\u00d0\u0096\u007f".length();
                     byte b0 = 0;

                     label37:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i4 = j++;
                        long j4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j4;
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
                           long k4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i4] = k4;
                                 if (b0 >= k) {
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(ChorusControl.class, b<"x">(3854, 7803086316858141029L ^ l1), b<"x">(4399, 5525931641471203141L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          ChorusControl.class, b<"x">(5993, 7971447246976938244L ^ l1), b<"x">(18211, 3442031054007214410L ^ l1), 0
                                       )
                                    };
                                    t = akproperty;
                                    e = new ChorusControl(i3, (byte)j3);
                                    n = SettingFactory.B(
                                       i2,
                                       e,
                                       b<"x">(22241, 3771535431339094158L ^ l1),
                                       new Keybind((int)along[3], l2, false, false, (int)along[2], null),
                                       (char)j2,
                                       null,
                                       null,
                                       (int)along[1],
                                       (short)k2,
                                       null
                                    );
                                    C = SettingFactory.T(e, b<"x">(23655, 2325432856376818187L ^ l1), new Color((int)along[0]), k3, null, null, (int)along[4], null);
                                    Y = new LinkedList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = k4;
                                 if (b0 < k) {
                                    continue label37;
                                 }

                                 s = "\u00c7\u00c9-+r\u00e0V\u008be\u00a8p[\u00c4\u00ba\u00e4 ";
                                 k = "\u00c7\u00c9-+r\u00e0V\u008be\u00a8p[\u00c4\u00ba\u00e4 ".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = j++;
                           j4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label55;
                  }

                  s1 = "<encrypted string table #3 — raw/blobs/ChorusControl/3.txt>";
                  k1 = 729 /* encrypted table #1, raw/blobs/ChorusControl/1.txt */;
                  c0 = 168;
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            b1 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 28330;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/aq", exception);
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
      String s = b(i, j);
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
         throw new RuntimeException("su/catlean/aq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
