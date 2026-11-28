package su.catlean.net;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Team;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.AfterReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.f;
import su.catlean.model.ob;

public final class su {
   @NotNull
   public static final su r;
   @NotNull
   private static final CopyOnWriteArrayList b;
   @NotNull
   private static List z;
   @NotNull
   private static final String[] I;
   private static final long a = xf.a(6357179406096505224L, -3497060356410183523L, MethodHandles.lookup().lookupClass()).a(115549077956210L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   private su() {
   }

   @NotNull
   public final List H() {
      return z;
   }

   public final void q(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"n">(19985, 9143922136423229292L ^ var1));
      z = var3;
   }

   @Flow
   private final void Z(PlayerUpdateEvent var1) {
      long i = a ^ 50089441808201L;
      long i1 = i ^ 102197105422811L;
      int j = (int)((i ^ 102197105422811L) >>> 32);
      int k = (int)((i ^ 102197105422811L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      boolean flag = xm.a<"m">(8291743122407596489L, i);

      boolean flag2;
      label39: {
         try {
            flag2 = mj.l.t(j, (short)k, (char)l);
            if (flag) {
               break label39;
            }

            if (!flag2) {
               return;
            }
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 8263153572847975995L, i);
         }

         flag2 = b.isEmpty();
      }

      label29: {
         try {
            if (flag) {
               break label29;
            }

            if (flag2) {
               return;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 8263153572847975995L, i);
         }

         b.removeIf(su::a);
      }

      Iterable iterable = b;
      boolean flag1 = false;
      z = CollectionsKt.toMutableList(CollectionsKt.sortedWith(iterable, new ob()));
   }

   @Flow
   private final void F(AfterReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/su.txt]
   }

   @NotNull
   public final MutableComponent g(@NotNull PlayerInfo var1, int var2, int var3, byte var4) {
      long i = ((long)var2 << 32 | (long)var3 << 40 >>> 32 | (long)var4 << 56 >>> 56) ^ a;
      long j = i ^ 99360794395851L;

      try {
         Intrinsics.checkNotNullParameter(var1, a<"n">(22200, 4935059141848566283L ^ i));
         if (var1.getTabListDisplayName() != null) {
            Component component = var1.getTabListDisplayName();
            Intrinsics.checkNotNull(component);
            MutableComponent mutablecomponent = component.copy();
            Intrinsics.checkNotNullExpressionValue(mutablecomponent, a<"n">(11968, 9189446560730640979L ^ i));
            return this.C(var1, mutablecomponent, j);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8449170567626652119L, i);
      }

      MutableComponent mutablecomponent1 = PlayerTeam.formatNameForTeam((Team)var1.getTeam(), (Component)Component.literal(var1.getProfile().name()));
      Intrinsics.checkNotNullExpressionValue(mutablecomponent1, a<"n">(26469, 7957940738040806370L ^ i));
      return this.C(var1, mutablecomponent1, j);
   }

   private final MutableComponent C(PlayerInfo var1, MutableComponent var2, long var3) {
      var3 = a ^ var3;

      MutableComponent mutablecomponent1;
      label17: {
         try {
            if (var1.getGameMode() == GameType.SPECTATOR) {
               mutablecomponent1 = var2.withStyle(ChatFormatting.ITALIC);
               break label17;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -946129226015179191L, var3);
         }

         mutablecomponent1 = var2;
      }

      MutableComponent mutablecomponent = mutablecomponent1;
      Intrinsics.checkNotNull(mutablecomponent);
      return mutablecomponent;
   }

   private final void Q(String[] var1, long var2) {
      var2 = a ^ var2;

      try {
         if (var1.length >= 2) {
            ;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7006744189506317739L, var2);
      }
   }

   private final boolean p(long param1, String param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/su.txt]
   }

   @Nullable
   public final Player K(char var1, @NotNull String var2, short var3, int var4) {
      long i = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ a;
      long j = i ^ 64367979959776L;
      boolean flag1 = xm.a<"m">(462862600860325047L, i);
      Intrinsics.checkNotNullParameter(var2, a<"n">(7967, 259408051371364070L ^ i));
      Iterator iterator = lz.M(j).players().iterator();
      boolean flag = flag1;

      label26:
      while (iterator.hasNext()) {
         Object object = iterator.next();

         label24:
         while (true) {
            Intrinsics.checkNotNullExpressionValue(object, a<"n">(23292, 5037860644869212969L ^ i));

            do {
               AbstractClientPlayer abstractclientplayer = (AbstractClientPlayer)object;
               if (!Intrinsics.areEqual(var2, abstractclientplayer.getName().getString())) {
                  continue label26;
               }

               object = (Player & AbstractClientPlayer)abstractclientplayer;
               if (var3 <= 0) {
                  continue label24;
               }
            } while (flag);

            return (Player)object;
         }
      }

      return null;
   }

   private final int q(long param1, qc param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/su.txt]
   }

   private static final boolean L(qc param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/su.txt]
   }

   private static final boolean a(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean B(String var0, String var1) {
      Intrinsics.checkNotNull(var1);
      return StringsKt.startsWith$default(var0, var1, false, 2, null);
   }

   private static final boolean Q(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   public static final int B(long var0, su var2, qc var3) {
      var0 = a ^ var0;
      long i = var0 ^ 124665736059488L;
      return var2.q(i, var3);
   }

   public static final boolean U(su var0, String var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 53936014962359L;
      return var0.p(i, var1);
   }

   public static final CopyOnWriteArrayList q() {
      return b;
   }

   public static final void J(long var0, su var2, String[] var3) {
      var0 = a ^ var0;
      long i = var0 ^ 61547845667543L;
      var2.Q(var3, i);
   }

   static {
      long l1 = a ^ 57506056765363L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[44];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/su/1.txt>";
      int k1 = 4916 /* encrypted table #0, raw/blobs/su/0.txt */;
      char c0 = 16;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     c = astring;
                     d = new String[44];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[18];
                     int j = 0;
                     String s = "\u00f8#O\u00dc\u00eb\u00e0v\u00d1\u00e6Z\u00fe\u009e\u00c8\u00ea!\u0087+\u00f24\u00c1\u00fa\u0080E\u00d8N\u007f\u00f4\u0001?:O\u0014\u00119\u0011\u0096)\u00ca\u00d2rK\u007f\u0002p\u009a\u008b*\u00c9Op\u0097\u001e\u00ea:\u0097:?\u00ed,\u00da\u00969\u00ec\u00b3\u0014<[\u00a3KIL\u00c7N\u00b0D\u00eb\u00b4\u00b9yZ6 \u0085\u00f7|*\u009e\u00e8\u0018\u00b1\u0096\u0084\u0090!&\u0016\u00de\u00b9!\u000f\u00e0\u001ef\u00ca4\u00a5\u001d\u00a4(\u008c\u0098;\u001b*\u00d1t\u00de8\u00d8j\u0014@\n-\u00ed\u0017\u00d8@";
                     int k = "\u00f8#O\u00dc\u00eb\u00e0v\u00d1\u00e6Z\u00fe\u009e\u00c8\u00ea!\u0087+\u00f24\u00c1\u00fa\u0080E\u00d8N\u007f\u00f4\u0001?:O\u0014\u00119\u0011\u0096)\u00ca\u00d2rK\u007f\u0002p\u009a\u008b*\u00c9Op\u0097\u001e\u00ea:\u0097:?\u00ed,\u00da\u00969\u00ec\u00b3\u0014<[\u00a3KIL\u00c7N\u00b0D\u00eb\u00b4\u00b9yZ6 \u0085\u00f7|*\u009e\u00e8\u0018\u00b1\u0096\u0084\u0090!&\u0016\u00de\u00b9!\u000f\u00e0\u001ef\u00ca4\u00a5\u001d\u00a4(\u008c\u0098;\u001b*\u00d1t\u00de8\u00d8j\u0014@\n-\u00ed\u0017\u00d8@"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i3 = j++;
                        long k2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k2;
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
                           long l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i3] = l2;
                                 if (b0 >= k) {
                                    f = along;
                                    g = new Integer[18];
                                    r = new su();
                                    b = new CopyOnWriteArrayList();
                                    long j2 = 3475400768780532549L ^ l1;
                                    z = new ArrayList();
                                    String[] astring1 = new String[b<"y">(28227, j2)];
                                    astring1[0] = a<"n">(16618, 1521039921287255181L ^ l1);
                                    astring1[1] = a<"n">(30036, 565985987022676287L ^ l1);
                                    astring1[2] = a<"n">(2440, 6642955526537223640L ^ l1);
                                    astring1[3] = a<"n">(28845, 157117602011276531L ^ l1);
                                    astring1[4] = a<"n">(24867, 6555193208926467392L ^ l1);
                                    astring1[5] = a<"n">(7817, 933021170354555647L ^ l1);
                                    astring1[b<"y">(1279, 8468010664816513519L ^ l1)] = a<"n">(29169, 7982018936837465486L ^ l1);
                                    astring1[b<"y">(24840, 6456659198324667404L ^ l1)] = a<"n">(1129, 2727007728252031001L ^ l1);
                                    astring1[b<"y">(22896, 1735982434404551801L ^ l1)] = a<"n">(30962, 4243083529887968430L ^ l1);
                                    astring1[b<"y">(9174, 254752775287060181L ^ l1)] = a<"n">(31930, 335671851767490755L ^ l1);
                                    astring1[b<"y">(2703, 8050900383478882179L ^ l1)] = a<"n">(22402, 7957078904314676209L ^ l1);
                                    astring1[b<"y">(20385, 7692440488254003881L ^ l1)] = a<"n">(31633, 4195404887280414668L ^ l1);
                                    astring1[b<"y">(7315, 7672195550778952082L ^ l1)] = a<"n">(4511, 1964969748469319154L ^ l1);
                                    astring1[b<"y">(22601, 5904241010104552770L ^ l1)] = a<"n">(10532, 3777229966525447504L ^ l1);
                                    astring1[b<"y">(17173, 2112133317333341727L ^ l1)] = a<"n">(12885, 1776774767045486114L ^ l1);
                                    I = astring1;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00dc\u00c5Iib]\u0096\u00e2H\u00d0h\u00eb\u009d\u00e2\b1";
                                 k = "\u00dc\u00c5Iib]\u0096\u00e2H\u00d0h\u00eb\u009d\u00e2\b1".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = j++;
                           k2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00d0\u00ab4A\u00b9f0\u00d28\u0098\u00a3yh\u00e8 \u00b1\u00a7\u0090G\u0003\u00c7\u00fd\u0013r\u00ec\r\u00cf,ST\u00b3) aZ\f\u00a6\u00b4\u00db3~\u00c4;\u00b5N\u00a6D\u0087\f\u0094\u009c\u00bf\u00ad\u008f\u0083D\u00baB\u0015W\u00b1\u00c3\u00d3\u00f1\u001d";
                  k1 = "\u00d0\u00ab4A\u00b9f0\u00d28\u0098\u00a3yh\u00e8 \u00b1\u00a7\u0090G\u0003\u00c7\u00fd\u0013r\u00ec\r\u00cf,ST\u00b3) aZ\f\u00a6\u00b4\u00db3~\u00c4;\u00b5N\u00a6D\u0087\f\u0094\u009c\u00bf\u00ad\u008f\u0083D\u00baB\u0015W\u00b1\u00c3\u00d3\u00f1\u001d"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            i3 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 22368;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/su", exception);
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
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/su" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 22041;
      if (g[i] == null) {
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
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/su", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/su" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
