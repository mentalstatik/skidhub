package su.catlean.module.movement;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.ClickSlotEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class InvMove extends Module {
   @NotNull
   public static final InvMove R;
   static final KProperty[] C;
   @NotNull
   private static final EnumSetting i;
   @NotNull
   private static List S;
   @NotNull
   private static final LinkedList F;
   @NotNull
   private static final AtomicBoolean h;
   private static boolean T;
   private static boolean L;
   private static int u;
   private static boolean a;
   private static boolean P;
   @NotNull
   private static final Map M;
   @NotNull
   private static final Map t;
   private static boolean d;
   private static int c;
   private static final long e = xf.a(5465183284796528357L, -7408391388347219549L, MethodHandles.lookup().lookupClass()).a(176244727647052L);
   private static final String[] g;
   private static final String[] j;
   private static final Map n = new HashMap(13);
   private static final long[] o;
   private static final Integer[] p;
   private static final Map q;

   private InvMove(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 101078575936099L;
      super(b<"i">(27287, 299402884892225549L ^ var1), SubCategories.T(), null, ix, 4, null);
   }

   @NotNull
   public final q2 T(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 32332545611047L;
      return (q2)i.p(this, ix, C[0]);
   }

   @NotNull
   public final Map I() {
      return M;
   }

   @NotNull
   public final Map y() {
      return t;
   }

   public final boolean O() {
      return d;
   }

   public final void f(boolean var1) {
      d = var1;
   }

   @Flow
   private final void k(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InvMove.txt]
   }

   @Flow
   private final void T(ClickSlotEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InvMove.txt]
   }

   @Flow
   private final void Q(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InvMove.txt]
   }

   @Flow
   private final void R(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InvMove.txt]
   }

   @Flow
   private final void j(AfterSendPacket var1) {
      long ix = e ^ 28011098099756L;
      long jx = ix ^ 16047606177741L;
      long k = ix ^ 74480896054511L;
      long l1 = ix ^ 12885761712217L;
      int l = (int)((ix ^ 12885761712217L) >>> 32);
      int i1 = (int)((ix ^ 12885761712217L) << 32 >>> 48);
      int j1 = (int)(l1 << 48 >>> 48);
      int k1 = xm.a<"m">(-1705903782089900140L, ix);

      boolean flag;
      label49: {
         try {
            flag = d;
            if (k1 == 0) {
               break label49;
            }

            if (d) {
               return;
            }
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, -1703464079121767501L, ix);
         }

         flag = var1.getPacket() instanceof ServerboundContainerClickPacket;
      }

      label38: {
         try {
            if (k1 == 0) {
               break label38;
            }

            if (!flag) {
               return;
            }
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -1703464079121767501L, ix);
         }

         flag = L;
      }

      try {
         if (!flag || this.T(k) != q2.STRICT_NCP) {
            return;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1703464079121767501L, ix);
      }

      Packet packet = (Packet)(new ServerboundPlayerCommandPacket((Entity)lz.l(jx), Action.START_SPRINTING));
      lh.r(l, packet, i1, j1);
      L = false;
   }

   private final void w(int var1, int var2, int var3, ContainerInput var4, long var5, Player var7) {
      var5 = e ^ var5;

      try {
         if (var1 == var7.containerMenu.containerId) {
            var7.containerMenu.clicked(var2, var3, var4, var7);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6527602364164379002L, var5);
      }
   }

   private final void m(long param1, Map param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InvMove.txt]
   }

   private final void c(long param1, Map param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InvMove.txt]
   }

   static {
      long l1 = e ^ 56565970118267L;
      long i2 = l1 ^ 30598420614584L;
      long j2 = l1 ^ 62463180208024L;
      xm.a<"m">(0, -7003146476642666954L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j1 = 0;
      String s1 = "\u0018\u00de\u00189G\u00c4\u00ee\u00e2\u00b5\u00f5lV\u001b\u00c0>\u00f1\u009f\u001e\u00fcf\u008a\u00d5\u00aa\u000e\u0007\u0087\u0014A\u00fc\u00d0\u009e\f\u007fk6'\u00d82ul\u00bci\"F\u00a3^z\u0013 \u00ce\u0003\u00c2\u009a\u00e7\u00b0\u00ff\u0081r4\u00dekQe\u00e0#\f[\u0094}\u00f9\u00e2\u00c3\u00d40\u00e1\u00dc\u00bef!\u00b9\u00e9\u0010^1_t\u00ab\u0015)\u00cc\u008b\u00d5\u00f4l\u00d7@8!";
      int k1 = "\u0018\u00de\u00189G\u00c4\u00ee\u00e2\u00b5\u00f5lV\u001b\u00c0>\u00f1\u009f\u001e\u00fcf\u008a\u00d5\u00aa\u000e\u0007\u0087\u0014A\u00fc\u00d0\u009e\f\u007fk6'\u00d82ul\u00bci\"F\u00a3^z\u0013 \u00ce\u0003\u00c2\u009a\u00e7\u00b0\u00ff\u0081r4\u00dekQe\u00e0#\f[\u0094}\u00f9\u00e2\u00c3\u00d40\u00e1\u00dc\u00bef!\u00b9\u00e9\u0010^1_t\u00ab\u0015)\u00cc\u008b\u00d5\u00f4l\u00d7@8!"
         .length();
      char c0 = '0';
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
                     g = astring;
                     j = new String[5];
                     q = new HashMap(13);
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
                     String s = "\u009a\u00da%t\u00b0\u00a7\u00e1\u00fd\u009f\u0085sS\u009d\f\u00f1e";
                     int k = "\u009a\u00da%t\u00b0\u00a7\u00e1\u00fd\u009f\u0085sS\u009d\f\u00f1e".length();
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
                                    o = along;
                                    p = new Integer[4];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(InvMove.class, b<"i">(600, 6662090777652975258L ^ l1), b<"i">(10976, 7140286664508210726L ^ l1), 0)
                                    };
                                    C = akproperty;
                                    R = new InvMove(j2);
                                    i = SettingFactory.P(R, b<"i">(20392, 9201368264683821932L ^ l1), q2.NONE, i2, null, null, c<"v">(675, 719495430872027369L ^ l1), null);
                                    S = CollectionsKt.emptyList();
                                    F = new LinkedList();
                                    h = new AtomicBoolean();
                                    M = new LinkedHashMap();
                                    t = new LinkedHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j3] = i3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00d54IS#\u0092\u009d\u00f1D{G\u008f\u00f0\u00edC<";
                                 k = "\u00d54IS#\u0092\u009d\u00f1D{G\u008f\u00f0\u00edC<".length();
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

                  s1 = "<encrypted string table #1 — raw/blobs/InvMove/1.txt>";
                  k1 = 652 /* encrypted table #0, raw/blobs/InvMove/0.txt */;
                  c0 = 136;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            j3 = 0;
         }
      }
   }

   public static void m(int var0) {
      c = var0;
   }

   public static int R() {
      return c;
   }

   public static int C() {
      int ix = R();

      try {
         return ix == 0 ? 77 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19320;
      if (j[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])n.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bn", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = g[ix].getBytes("ISO-8859-1");
         j[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/bn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19958;
      if (p[ix] == null) {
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
         long jx = o[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])q.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bn", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         p[ix] = k;
      }

      return p[ix];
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
         throw new RuntimeException("su/catlean/bn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
