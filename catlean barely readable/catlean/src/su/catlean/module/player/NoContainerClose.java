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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;
import su.catlean.setting.Keybind;

public final class NoContainerClose extends Module {
   @NotNull
   public static final NoContainerClose v;
   @NotNull
   private static final KeybindSetting c;
   @Nullable
   private static Screen Q;
   @Nullable
   private static AbstractContainerMenu Z;
   private static final long a = xf.a(6685862962788437990L, -5586057647607258725L, MethodHandles.lookup().lookupClass()).a(258887362548489L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);

   private NoContainerClose(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 120739985388581L;
      super(b<"i">(19522, 3675625220882451326L ^ var1), SubCategories.J(), null, i, 4, null);
   }

   private final Keybind O(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 67072910382418L;
      return (dd)c.p(this, i, D[0]);
   }

   private final void c(Keybind var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 103032425345173L;
      c.E(this, i, D[0], var1);
   }

   @Flow
   private final void t(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoContainerClose.txt]
   }

   @Flow
   private final void w(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoContainerClose.txt]
   }

   @Override
   public void P(long var1) {
      long j1 = var1 ^ 3310168251032L;
      int i = (int)((var1 ^ 3310168251032L) >>> 32);
      int j = (int)((var1 ^ 3310168251032L) << 32 >>> 48);
      int k = (int)(j1 << 48 >>> 48);
      byte b0 = xm.a<"m">(1302422838911657770L, var1);

      label31: {
         label30: {
            try {
               if (b0 == 0) {
                  break label31;
               }

               if (Z == null) {
                  break label30;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 1321917792962158007L, var1);
            }

            AbstractContainerMenu abstractcontainermenu = Z;
            Intrinsics.checkNotNull(Z);
            Packet packet = (Packet)(new ServerboundContainerClosePacket(abstractcontainermenu.containerId));
            lh.r(i, packet, j, k);
         }

         Q = null;
         Z = null;
      }

      int i1 = b0;
      if (var1 > 0L) {
         if (b0 != 0) {
            return;
         }

         i1 = xm.a<"m">(1361071329359734008L, var1);
      }

      int l = i1;
      xm.a<"m">(++l, 1303555964286704387L, var1);
   }

   static {
      long l1 = a ^ 6747271868772L;
      long l3 = l1 ^ 57303591882604L;
      int i2 = (int)((l1 ^ 57303591882604L) >>> 32);
      int j2 = (int)((l1 ^ 57303591882604L) << 32 >>> 48);
      int k2 = (int)(l3 << 48 >>> 48);
      long l2 = l1 ^ 89742148937744L;
      long i3 = l1 ^ 65687816398529L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j1 = 0;
      String s1 = "`P\fa,-D4J\u00c0\u00ddW\u00dc\u00f89\u0017 [\u00020s\u00ec\u009fU&9<\"\u00b5g\u00cc\u00e6H\u00a5^\u00b1\r.\u00ce\u0099y\u009e\u00d5\u00c7\u0001\r\u00e9\u00e7\u00af";
      int k1 = "`P\fa,-D4J\u00c0\u00ddW\u00dc\u00f89\u0017 [\u00020s\u00ec\u009fU&9<\"\u00b5g\u00cc\u00e6H\u00a5^\u00b1\r.\u00ce\u0099y\u009e\u00d5\u00c7\u0001\r\u00e9\u00e7\u00af"
         .length();
      char c0 = 16;
      int j3 = -1;

      label47:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     d = astring;
                     e = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "\u00d2\u00f1\u00ef\u00e9\u00fa\u00a5g/\u00b2\u000e\u008d:\r8N\u00cb";
                     int k = "\u00d2\u00f1\u00ef\u00e9\u00fa\u00a5g/\u00b2\u000e\u008d:\r8N\u00cb".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        int k3 = j++;
                        long l = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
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
                        long i4 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[k3] = i4;
                     } while (b0 < k);

                     KProperty[] akproperty = new KProperty[]{
                        new MutablePropertyReference1Impl(NoContainerClose.class, b<"i">(17977, 2250946033241001842L ^ l1), b<"i">(8712, 6391514879202945858L ^ l1), 0)
                     };
                     D = akproperty;
                     v = new NoContainerClose(i3);
                     c = SettingFactory.B(
                        i2,
                        v,
                        b<"i">(8675, 1342555528723949739L ^ l1),
                        new Keybind(-1, l2, false, false, (int)along[1], null),
                        (char)j2,
                        null,
                        null,
                        (int)along[0],
                        (short)k2,
                        null
                     );
                     return;
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label47;
                  }

                  s1 = "\u00d7j\u00ad!j\n\u009d\u00d1\u0095^\u00ef.,=\u0001W^\u00b1\u00c1\u001a\u00b5/D\u0001{\u00aaI\u0016\u009fS\u000e\u00c3\u009bh\u00a6\u0001\u0095\u008b:\u00a3\f\u00a9W\u0082?\u00a5U\u00fc\u00ab~\u00c3\u0084\u0096\u00ba\u00b4\u00a7\u0018'!\u00e9\u0082n\u00fb\u00ca\n\u00cc\u0001\u00f1\u0013\u00c1P\u00ba\t\u00e9\u00ad\u0011\u00d5\u00d0\u0095\u00c3\u00c1";
                  k1 = "\u00d7j\u00ad!j\n\u009d\u00d1\u0095^\u00ef.,=\u0001W^\u00b1\u00c1\u001a\u00b5/D\u0001{\u00aaI\u0016\u009fS\u000e\u00c3\u009bh\u00a6\u0001\u0095\u008b:\u00a3\f\u00a9W\u0082?\u00a5U\u00fc\u00ab~\u00c3\u0084\u0096\u00ba\u00b4\u00a7\u0018'!\u00e9\u0082n\u00fb\u00ca\n\u00cc\u0001\u00f1\u0013\u00c1P\u00ba\t\u00e9\u00ad\u0011\u00d5\u00d0\u0095\u00c3\u00c1"
                     .length();
                  c0 = '8';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 20632;
      if (e[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/j0", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[i].getBytes("ISO-8859-1");
         e[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[i];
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
         throw new RuntimeException("su/catlean/j0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
