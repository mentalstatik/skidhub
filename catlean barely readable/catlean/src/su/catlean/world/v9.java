package su.catlean.world;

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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.Pose;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.AfterElytraEvent;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PreElytraEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.event.events.player.SetPoseEvent;
import su.catlean.event.events.world.FireWorkVelocityEvent;
import su.catlean.game.oy;
import su.catlean.model.enums.n;
import su.catlean.model.types.qf;
import su.catlean.net.su;

public final class v9 implements qf {
   @NotNull
   public static final v9 Z;
   private static float C;
   private static float s;
   @NotNull
   private static final oy M;
   @NotNull
   private static final oy H;
   @NotNull
   private static HashMap w;
   private static final long a = xf.a(2158187979805022265L, 4646083796508767862L, MethodHandles.lookup().lookupClass()).a(42591925434874L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private v9() {
   }

   @Override
   public void M(@NotNull PreSyncEvent var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   @Override
   public void M(int param1, short param2, @NotNull PreElytraEvent param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/v9.txt]
   }

   @Override
   public void l(byte var1, long var2, @NotNull AfterElytraEvent var4) {
      long i = (long)var1 << 56 | var2 << 8 >>> 8;
      long j = i ^ 127938372235269L;
      Intrinsics.checkNotNullParameter(var4, "e");
      lz.l(j).setYRot(C);
      lz.l(j).setXRot(s);
   }

   @Override
   public void L(@NotNull MoveEvent var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   @Override
   public void b(long var1, @NotNull AfterSendPacket var3) {
      Intrinsics.checkNotNullParameter(var3, a<"q">(3278, 4873259243697138082L ^ var1));
   }

   @Override
   public void N(@NotNull ReceivePacket var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   @Override
   public void I(@NotNull PlayerUpdateEvent param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/v9.txt]
   }

   @Override
   public void m(long var1) {
   }

   @Override
   public void l(int var1, short var2, short var3) {
   }

   private final boolean C(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/v9.txt]
   }

   private final float n(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 67639800488812L;
      return kk.Q.A(i);
   }

   private final float r(int param1, char param2, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/v9.txt]
   }

   @Override
   public void o(int param1, int param2, @NotNull FireWorkVelocityEvent param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/v9.txt]
   }

   @Override
   public void b(@NotNull SetPoseEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "e");
      var1.cancel();
      var1.setPose(Pose.STANDING);
   }

   @Override
   public void W(@NotNull ReceivePacket param1, long param2, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/v9.txt]
   }

   private final void E(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 138556901034694L;
      long j = var1 ^ 95771372655827L;
      long i6 = var1 ^ 96808577943863L;
      int k = (int)((var1 ^ 96808577943863L) >>> 48);
      int l = (int)((var1 ^ 96808577943863L) << 16 >>> 32);
      int i1 = (int)(i6 << 48 >>> 48);
      long j1 = var1 ^ 112083340170000L;
      long k1 = var1 ^ 24837777630492L;
      long l1 = (var1 ^ 132027152760268L) >>> 32;
      int i2 = (int)((var1 ^ 132027152760268L) << 32 >>> 32);
      long j2 = var1 ^ 54210265953459L;
      long k2 = var1 ^ 43102922182778L;
      long l2 = var1 ^ 127405582775552L;
      long i3 = var1 ^ 91458717555413L;
      long j3 = var1 ^ 30252369507248L;
      long k3 = var1 ^ 31221303398048L;
      i6 = var1 ^ 21734169283326L;
      int l3 = (int)((var1 ^ 21734169283326L) >>> 48);
      int i4 = (int)((var1 ^ 21734169283326L) << 16 >>> 32);
      int j4 = (int)(i6 << 48 >>> 48);
      long k4 = var1 ^ 106410984249306L;
      long l4 = var1 ^ 29789447817711L;
      long i5 = var1 ^ 23369687847854L;
      long j5 = var1 ^ 95532701360210L;
      long k5 = var1 ^ 11334296659099L;
      long l5 = var1 ^ 77698056779410L;
      Pair[] apair = new Pair[b<"i">(1422, 6810230324832347780L ^ var1)];
      apair[0] = TuplesKt.to(0.0F, ElytraAutoSwap.P4.j2(k3));
      apair[1] = TuplesKt.to(5.0F, ElytraAutoSwap.P4.GZ(k4));
      apair[2] = TuplesKt.to(10.0F, ElytraAutoSwap.P4.G1(l1, i2));
      apair[3] = TuplesKt.to(15.0F, ElytraAutoSwap.P4.Q(k2));
      apair[4] = TuplesKt.to(20.0F, ElytraAutoSwap.P4.GN(j));
      apair[5] = TuplesKt.to(25.0F, ElytraAutoSwap.P4.n(l5));
      apair[b<"i">(28632, 4114186977152781509L ^ var1)] = TuplesKt.to(30.0F, ElytraAutoSwap.P4.jB(j3));
      apair[b<"i">(15853, 7676507581690224370L ^ var1)] = TuplesKt.to(35.0F, ElytraAutoSwap.P4.Gp(i3));
      apair[b<"i">(3281, 3187963734826037184L ^ var1)] = TuplesKt.to(40.0F, ElytraAutoSwap.P4.Gm((char)k, l, (char)i1));
      apair[b<"i">(26222, 1437616717950928231L ^ var1)] = TuplesKt.to(45.0F, ElytraAutoSwap.P4.jm(i5));
      apair[b<"i">(10978, 5864876174681573860L ^ var1)] = TuplesKt.to(50.0F, ElytraAutoSwap.P4.c(i));
      apair[b<"i">(6801, 7082955941959154068L ^ var1)] = TuplesKt.to(55.0F, ElytraAutoSwap.P4.v(l4));
      apair[b<"i">(13772, 702920216148121311L ^ var1)] = TuplesKt.to(60.0F, ElytraAutoSwap.P4.GI(j5));
      apair[b<"i">(4591, 2356259853399208692L ^ var1)] = TuplesKt.to(65.0F, ElytraAutoSwap.P4.jz(j2));
      apair[b<"i">(25228, 3344356450087453077L ^ var1)] = TuplesKt.to(70.0F, ElytraAutoSwap.P4.jG(j1));
      apair[b<"i">(7145, 6738816827221522670L ^ var1)] = TuplesKt.to(75.0F, ElytraAutoSwap.P4.w(k5));
      apair[b<"i">(3379, 5836410952658955825L ^ var1)] = TuplesKt.to(80.0F, ElytraAutoSwap.P4.ju((short)l3, i4, (char)j4));
      apair[b<"i">(29843, 8193352227105101723L ^ var1)] = TuplesKt.to(85.0F, ElytraAutoSwap.P4.jO(l2));
      apair[b<"i">(22153, 2620396807449015690L ^ var1)] = TuplesKt.to(90.0F, ElytraAutoSwap.P4.jM(k1));
      w = MapsKt.hashMapOf(apair);
   }

   private static final void f() {
      long i = a ^ 112012411221639L;
      long j = i ^ 77448339452526L;
      long k = i ^ 102849342604209L;

      try {
         if (!qo.a(k, b<"i">(20952, 5081510413655915918L ^ i))) {
            lz.B(j).options.keyJump.setDown(false);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1791839639233045609L, i);
      }
   }

   static {
      long l1 = a ^ 101970608031820L;
      long l3 = l1 ^ 32089366734533L;
      int i2 = (int)((l1 ^ 32089366734533L) >>> 48);
      int j2 = (int)((l1 ^ 32089366734533L) << 16 >>> 32);
      int k2 = (int)(l3 << 48 >>> 48);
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
      String s1 = "\u00de\u0006F\u0002+jy\u00f6\u00b0y\u00e7(\u009d\u00e2m\u00d8(-\u00deI\u0001\u00a9vJ\u0016(\u00a0N\u008f1\u0084\u008f\u00d5b\u00d6:\u001b\u00e9&\u00e5zOV_\u008f\r\u00bc~\u00ea\u00f7\u00fb@n\u0096\u00ca\u00bd\u00cb T\u0007\u0084S0\u00a6\u00dd\u00fc\u00e6\u00eb\f3a|\u008e^\u0018\u009a\u008a@\u00a8z\u0099\u00de\u007f\u00ee\u00e4\u007f\u00ce4\u0014\u0014";
      int k1 = "\u00de\u0006F\u0002+jy\u00f6\u00b0y\u00e7(\u009d\u00e2m\u00d8(-\u00deI\u0001\u00a9vJ\u0016(\u00a0N\u008f1\u0084\u008f\u00d5b\u00d6:\u001b\u00e9&\u00e5zOV_\u008f\r\u00bc~\u00ea\u00f7\u00fb@n\u0096\u00ca\u00bd\u00cb T\u0007\u0084S0\u00a6\u00dd\u00fc\u00e6\u00eb\f3a|\u008e^\u0018\u009a\u008a@\u00a8z\u0099\u00de\u007f\u00ee\u00e4\u007f\u00ce4\u0014\u0014"
         .length();
      char c0 = 16;
      int l2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     b = astring;
                     c = new String[5];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[31];
                     int j = 0;
                     String sx = "<encrypted string table #1 — raw/blobs/v9/1.txt>";
                     int k = 983 /* encrypted table #0, raw/blobs/v9/0.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i3 = j++;
                        long j3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j3;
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
                           long k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i3] = k3;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[31];
                                    Z = new v9();
                                    M = new oy((short)i2, j2, (char)k2);
                                    l3 = 7358084698255079936L ^ l1;
                                    H = new oy((short)i2, j2, (char)k2);
                                    Pair[] apair = new Pair[b<"i">(26758, l3)];
                                    apair[0] = TuplesKt.to(0.0F, 0.155F);
                                    apair[1] = TuplesKt.to(5.0F, 0.16F);
                                    apair[2] = TuplesKt.to(10.0F, 0.19F);
                                    apair[3] = TuplesKt.to(15.0F, 0.22F);
                                    apair[4] = TuplesKt.to(20.0F, 0.22F);
                                    apair[5] = TuplesKt.to(25.0F, 0.27F);
                                    apair[b<"i">(18100, 6848185916189479975L ^ l1)] = TuplesKt.to(30.0F, 0.28F);
                                    apair[b<"i">(21224, 6716566225486708854L ^ l1)] = TuplesKt.to(35.0F, 0.34F);
                                    apair[b<"i">(12390, 8746848454698754794L ^ l1)] = TuplesKt.to(40.0F, 0.37F);
                                    apair[b<"i">(1445, 8945314696099190562L ^ l1)] = TuplesKt.to(45.0F, 0.37F);
                                    apair[b<"i">(2835, 5644171487587293597L ^ l1)] = TuplesKt.to(50.0F, 0.34F);
                                    apair[b<"i">(8399, 6159749528421397066L ^ l1)] = TuplesKt.to(55.0F, 0.34F);
                                    apair[b<"i">(5570, 1613301194051929926L ^ l1)] = TuplesKt.to(60.0F, 0.2F);
                                    apair[b<"i">(26868, 6744100901222300286L ^ l1)] = TuplesKt.to(65.0F, 0.18F);
                                    apair[b<"i">(29587, 7914993009275707653L ^ l1)] = TuplesKt.to(70.0F, 0.16F);
                                    apair[b<"i">(15415, 8005480522043616951L ^ l1)] = TuplesKt.to(75.0F, 0.16F);
                                    apair[b<"i">(12840, 4985858067019948192L ^ l1)] = TuplesKt.to(80.0F, 0.13F);
                                    apair[b<"i">(30888, 7919508719207459377L ^ l1)] = TuplesKt.to(85.0F, 0.13F);
                                    apair[b<"i">(29230, 7498077667227181234L ^ l1)] = TuplesKt.to(90.0F, 0.13F);
                                    w = MapsKt.hashMapOf(apair);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "2\u0011\u0015\u00d8\u0080\u00b5\u00fbc\u00ea\u0089\u00b6\u00ea@\u001f\u00df\u009a";
                                 k = "2\u0011\u0015\u00d8\u0080\u00b5\u00fbc\u00ea\u0089\u00b6\u00ea@\u001f\u00df\u009a".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = j++;
                           j3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label54;
                  }

                  s1 = "E\u00e0c\u0088\u00e9\u00cb\u0092\u0013\u00cd+\u0000\u00eb\u0097t\u00a3\u00ae\u0004\u0012\u0083\u00fbq\u00e1\u0014b\u0016\u00f19\u00ee\u00e4:2\u00ff(D\u00ec\u00cb0\r\u00eb.\u0003\u001a\u0093\u00a6\u00ca\u0094]\u00ea\u00a7\u0089\u00c2\u0096\u0097\u00e3\u00f8\u00b1h\u0090\u0095y\u009e\u00e7\u00b3\u00ee\u00f3\u001e\u00bf\u00e9\u0085\u00d0\u00bc*\u00e5";
                  k1 = "E\u00e0c\u0088\u00e9\u00cb\u0092\u0013\u00cd+\u0000\u00eb\u0097t\u00a3\u00ae\u0004\u0012\u0083\u00fbq\u00e1\u0014b\u0016\u00f19\u00ee\u00e4:2\u00ff(D\u00ec\u00cb0\r\u00eb.\u0003\u001a\u0093\u00a6\u00ca\u0094]\u00ea\u00a7\u0089\u00c2\u0096\u0097\u00e3\u00f8\u00b1h\u0090\u0095y\u009e\u00e7\u00b3\u00ee\u00f3\u001e\u00bf\u00e9\u0085\u00d0\u00bc*\u00e5"
                     .length();
                  c0 = ' ';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            b1 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 21856;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/v9", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String sx = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/v9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 2564;
      if (f[i] == null) {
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
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/v9", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/v9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
