package su.catlean.module.misc;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.TickEvent;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.game.s8;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.setting.ActionPayload;

public final class DeathMessage extends Module {
   @NotNull
   public static final DeathMessage B;
   static final KProperty[] Q;
   @NotNull
   private static final File Y;
   @NotNull
   private static final File N;
   @NotNull
   private static final ActionSetting u;
   @NotNull
   private static final ButtonSetting J;
   @NotNull
   private static final ButtonSetting a;
   @NotNull
   private static final EnumSetting i;
   @NotNull
   private static final StringSetting O;
   @NotNull
   private static final ii h;
   private static long P;
   private static long R;
   @NotNull
   private static List S;
   @NotNull
   private static List W;
   private static final long c = xf.a(-8027617063382669366L, -1052256660450934979L, MethodHandles.lookup().lookupClass()).a(139822305923877L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] j;
   private static final Integer[] n;
   private static final Map o;

   private DeathMessage(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 60395293682687L;
      super(b<"y">(21466, 2456413112968086965L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   private final ActionPayload H(int var1, short var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 76570936963852L;
      return (g6)u.p(this, jx, Q[0]);
   }

   private final void T(ActionPayload var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 81547507730616L;
      u.E(this, ix, Q[0], var1);
   }

   private final CallbackPayload N(short var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 16378057542233L;
      return (cr)J.p(this, jx, Q[1]);
   }

   private final void l(char var1, char var2, cr var3, int var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ c;
      long jx = ix ^ 92129652753605L;
      J.E(this, jx, Q[1], var3);
   }

   private final CallbackPayload v(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 92562155459834L;
      return (cr)a.p(this, ix, Q[2]);
   }

   private final void I(CallbackPayload var1, short var2, int var3, char var4) {
      long ix = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ c;
      long jx = ix ^ 121398762639434L;
      a.E(this, jx, Q[2], var1);
   }

   private final ol V(short var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ c;
      long jx = ix ^ 15562237667015L;
      return (ol)i.p(this, jx, Q[3]);
   }

   private final void l(ol var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 94142597210007L;
      i.E(this, ix, Q[3], var1);
   }

   private final String A(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 37330027890350L;
      return (String)O.p(this, ix, Q[4]);
   }

   private final void A(short var1, int var2, short var3, String var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 124674031746146L;
      O.E(this, jx, Q[4], var4);
   }

   @Override
   public void D(int var1, int var2) {
      long ix = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      long jx = ix ^ 34585544187390L;
      Module[] a_71 = xm.a<"m">(3396391895723345128L, ix);
      W = this.I(jx, Y);
      Module[] a_7 = a_71;
      S = this.I(jx, N);
      if (a_7 != null) {
         int k = xm.a<"m">(3390534974948200519L, ix);
         xm.a<"m">(++k, 3387302037630789142L, ix);
      }
   }

   @Flow
   private final void K(TickEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DeathMessage.txt]
   }

   @Flow
   private final void z(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DeathMessage.txt]
   }

   private final void f(String param1, long param2, List param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DeathMessage.txt]
   }

   private final List I(long param1, File param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DeathMessage.txt]
   }

   private static final Unit k() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DeathMessage.txt]
   }

   private static final Unit X() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DeathMessage.txt]
   }

   private static final boolean T() {
      long ix = c ^ 39708714957203L;
      long i1 = ix ^ 120493215485616L;
      int jx = (int)((ix ^ 120493215485616L) >>> 48);
      int k = (int)((ix ^ 120493215485616L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);

      try {
         if (B.V((short)jx, (char)k, l) == ol.WHISPERS) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 5897171627732864923L, ix);
      }

      return false;
   }

   static {
      long l1 = c ^ 112011267928713L;
      long i2 = l1 ^ 79174895234892L;
      long k5 = l1 ^ 76155613390142L;
      int j2 = (int)((l1 ^ 76155613390142L) >>> 32);
      int k2 = (int)((l1 ^ 76155613390142L) << 32 >>> 56);
      int l2 = (int)(k5 << 40 >>> 40);
      long i3 = l1 ^ 48041932851569L;
      long j3 = l1 ^ 3716932139766L;
      long k3 = l1 ^ 29329271570315L;
      k5 = l1 ^ 398677855465L;
      int l3 = (int)((l1 ^ 398677855465L) >>> 48);
      int i4 = (int)((l1 ^ 398677855465L) << 16 >>> 32);
      int j4 = (int)(k5 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[25];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/DeathMessage/1.txt>";
      int k1 = 3056 /* encrypted table #0, raw/blobs/DeathMessage/0.txt */;
      char c0 = 16;
      int k4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k4, k4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((k4 += c0) >= k1) {
                     d = astring;
                     e = new String[25];
                     o = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int jx = 0;
                     String s = "y\u00d4\u0093{~dr\u00f1\u00f3\u0013C\u00d4\u009ct\\\u00af'\u00fe\t-yB,\u00f0\u00ec4\u0089\u001c\u0085\u00d1=\u0013\u009f$\u00cf\u00b1(\u00c1\u009fC";
                     int k = "y\u00d4\u0093{~dr\u00f1\u00f3\u0013C\u00d4\u009ct\\\u00af'\u00fe\t-yB,\u00f0\u00ec4\u0089\u001c\u0085\u00d1=\u0013\u009f$\u00cf\u00b1(\u00c1\u009fC"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l4 = jx++;
                        long i5 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = i5;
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
                           long j5 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[l4] = j5;
                                 if (b0 >= k) {
                                    j = along;
                                    n = new Integer[7];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          DeathMessage.class, b<"y">(7591, 2810279466814904518L ^ l1), b<"y">(12545, 8018929820481041514L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          DeathMessage.class, b<"y">(11452, 508709997427993040L ^ l1), b<"y">(2039, 2795965029835244181L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          DeathMessage.class, b<"y">(22080, 7640464980263326522L ^ l1), b<"y">(2052, 2479014409054981484L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          DeathMessage.class, b<"y">(12560, 5744502168633128044L ^ l1), b<"y">(16640, 2874139805472638069L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          DeathMessage.class, b<"y">(28795, 6030283907840275741L ^ l1), b<"y">(30725, 7822137883908636011L ^ l1), 0
                                       )
                                    };
                                    Q = akproperty;
                                    B = new DeathMessage(j3);
                                    Y = new File(y7.b(), b<"y">(16398, 6836128515248080237L ^ l1));
                                    N = new File(y7.b(), b<"y">(4309, 4486972946327508415L ^ l1));
                                    u = SettingFactory.o(
                                       B,
                                       b<"y">(30270, 1547234763548586843L ^ l1),
                                       new ActionPayload(b<"y">(31490, 3536915983481863782L ^ l1), k3),
                                       j2,
                                       (byte)k2,
                                       null,
                                       null,
                                       c<"i">(17139, 3256516783293005814L ^ l1),
                                       null,
                                       l2
                                    );
                                    J = SettingFactory.D(B, b<"y">(151, 1265550186010150382L ^ l1), DeathMessage::k, null, null, c<"i">(10391, 2466796762897913233L ^ l1), i2, null);
                                    a = SettingFactory.D(B, b<"y">(30761, 7915548544576322900L ^ l1), DeathMessage::X, null, null, c<"i">(10391, 2466796762897913233L ^ l1), i2, null);
                                    i = SettingFactory.P(
                                       B, b<"y">(1073, 6628268880352805199L ^ l1), ol.GLOBAL, i3, null, null, c<"i">(10391, 2466796762897913233L ^ l1), null
                                    );
                                    O = SettingFactory.r(
                                       B,
                                       (char)l3,
                                       b<"y">(4582, 173244457340507279L ^ l1),
                                       b<"y">(12475, 2767336222973277654L ^ l1),
                                       i4,
                                       null,
                                       DeathMessage::T,
                                       4,
                                       null,
                                       (short)j4
                                    );
                                    h = new ii();
                                    S = CollectionsKt.emptyList();
                                    W = CollectionsKt.emptyList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l4] = j5;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00e0\u001b^)\u009d\u00ff\u00ea\u0087\\\u00ea\u00f8_\u00f9\u00d9\"\u00a2";
                                 k = "\u00e0\u001b^)\u009d\u00ff\u00ea\u0087\\\u00ea\u00f8_\u00f9\u00d9\"\u00a2".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l4 = jx++;
                           i5 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k4 += c0) < k1) {
                     c0 = s1.charAt(k4);
                     continue label54;
                  }

                  s1 = "\u0002\u0016\u0086\u008e'\u0085\u0092\u00e8\u00de\n\u00d6\u00f1W\u001e\u00bd\u00a28q-\u00b2<\u0096\u008b\u001f\u008e\u000f\u00ed'*\u00eb\u00ad\u00ef0|_\u00faO\u00d7&\u0084n=\u00cbwW\u00d0#J\u00c6\u00e0 \u00a4Y\u00d7\u00d0p\u00da^\u0087i\u00e6\u00d7Gf@s8\u009e\u00fa\u00d4\n\u00d7\u00d4\n\u0083\u00d5\u0091J8/\u00f9";
                  k1 = "\u0002\u0016\u0086\u008e'\u0085\u0092\u00e8\u00de\n\u00d6\u00f1W\u001e\u00bd\u00a28q-\u00b2<\u0096\u008b\u001f\u008e\u000f\u00ed'*\u00eb\u00ad\u00ef0|_\u00faO\u00d7&\u0084n=\u00cbwW\u00d0#J\u00c6\u00e0 \u00a4Y\u00d7\u00d0p\u00da^\u0087i\u00e6\u00d7Gf@s8\u009e\u00fa\u00d4\n\u00d7\u00d4\n\u0083\u00d5\u0091J8/\u00f9"
                     .length();
                  c0 = ' ';
                  k4 = -1;
            }

            s2 = s1.substring(++k4, k4 + c0);
            b1 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 24090;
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
            throw new RuntimeException("su/catlean/as", exception);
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
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/as" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26227;
      if (n[ix] == null) {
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
         long jx = j[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])o.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/as", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         n[ix] = k;
      }

      return n[ix];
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
         throw new RuntimeException("su/catlean/as" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
