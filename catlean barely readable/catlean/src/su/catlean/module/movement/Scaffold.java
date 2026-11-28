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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.CollisionEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class Scaffold extends Module {
   @NotNull
   public static final Scaffold Q;
   static final KProperty[] S;
   @NotNull
   private static final EnumSetting v;
   @NotNull
   private static final BoolSetting u;
   @NotNull
   private static final BoolSetting p;
   @NotNull
   private static final BoolSetting G;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final BoolSetting R;
   @NotNull
   private static final EnumSetting Z;
   @NotNull
   private static final ii W;
   private static final long a = xf.a(9179619927793677302L, -5276882752046157505L, MethodHandles.lookup().lookupClass()).a(51955259253438L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private Scaffold(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 21873195495713L;
      super(b<"g">(3383, 3235199031125088920L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final o8 w(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 71388733879216L;
      return (o8)v.p(this, ix, S[0]);
   }

   private final boolean H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 81987474095830L;
      return (Boolean)u.p(this, ix, S[1]);
   }

   private final boolean O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 88973524368399L;
      return (Boolean)p.p(this, ix, S[2]);
   }

   private final boolean q(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long j = ix ^ 106214482902824L;
      return (Boolean)G.p(this, j, S[3]);
   }

   private final boolean J(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      long j = ix ^ 67645680691614L;
      return (Boolean)r.p(this, j, S[4]);
   }

   private final boolean a(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 235057858940L;
      return (Boolean)R.p(this, ix, S[5]);
   }

   private final uv r(char var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long j = ix ^ 23223597731957L;
      return (uv)Z.p(this, j, S[c<"l">(26085, 7290411098011760066L ^ ix)]);
   }

   private final void r(long var1, uv var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 135861393438740L;
      Z.E(this, ix, S[c<"l">(31896, 8380965392428728657L ^ var1)], var3);
   }

   @Flow
   private final void u(CollisionEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Scaffold.txt]
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Scaffold.txt]
   }

   private final void S(int param1, double[] param2, int param3, double[] param4, short param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Scaffold.txt]
   }

   private final void Q(byte var1, int var2, int var3, double[] var4, double[] var5) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      long j = ix ^ 1490826095056L;
      long k = ix ^ 452318923912L;
      long l = ix ^ 132630276655844L;
      long i2 = ix ^ 5812108751644L;
      int i1 = (int)((ix ^ 5812108751644L) >>> 32);
      int j1 = (int)((ix ^ 5812108751644L) << 32 >>> 48);
      int k1 = (int)(i2 << 48 >>> 48);
      int l1 = xm.a<"m">(8892805767555399400L, ix);

      byte b1;
      label22: {
         label21: {
            try {
               b1 = lz.M(j).isEmptyBlock(BlockPos.containing((Position)this.h((Entity)lz.l(k), l).add(var4[0], -2.0, var4[1])));
               if (l1 == 0) {
                  break label22;
               }

               if (b1 != 0) {
                  break label21;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 8920027230561029684L, ix);
            }

            b1 = 1;
            break label22;
         }

         b1 = 2;
      }

      byte b0 = b1;
      lz.l(k).setPos(lz.l(k).getX() + var5[0], lz.l(k).getY() - b0, lz.l(k).getZ() + var5[1]);
      Packet packet = (Packet)(new Pos(lz.l(k).getX(), lz.l(k).getY(), lz.l(k).getZ(), true, lz.l(k).horizontalCollision));
      lh.r(i1, packet, j1, k1);
   }

   @Flow(
      priority = -10
   )
   private final void m(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Scaffold.txt]
   }

   private final void B(long param1, BlockPos param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Scaffold.txt]
   }

   private final float A(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Scaffold.txt]
   }

   private final boolean M(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Scaffold.txt]
   }

   private static final boolean i() {
      long ix = a ^ 89089525157894L;
      long j = ix ^ 94862954050130L;

      try {
         if (Q.w(j) == o8.PEARL) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -5120589571958633202L, ix);
      }

      return false;
   }

   private static final boolean f() {
      long ix = a ^ 95148262979711L;
      long j = ix ^ 89922308921899L;

      try {
         if (Q.w(j) == o8.PEARL) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3420196507553602185L, ix);
      }

      return false;
   }

   private static final boolean Q() {
      long ix = a ^ 38144833736063L;
      long j = ix ^ 41715078426411L;

      try {
         if (Q.w(j) == o8.PEARL) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7316503716538208375L, ix);
      }

      return false;
   }

   private static final boolean G() {
      long ix = a ^ 22021240755345L;
      long j = ix ^ 21195614729925L;

      try {
         if (Q.w(j) == o8.PEARL) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4352526643536693657L, ix);
      }

      return false;
   }

   private static final boolean h() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Scaffold.txt]
   }

   private static final boolean k() {
      long ix = a ^ 9711331159476L;
      long j = ix ^ 17132043374560L;

      try {
         if (Q.w(j) == o8.PEARL) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 378965622499291324L, ix);
      }

      return false;
   }

   private static final boolean a(ItemStack var0) {
      long ix = a ^ 52211570667557L;
      Intrinsics.checkNotNullParameter(var0, b<"g">(8179, 418124749896958786L ^ ix));
      return Intrinsics.areEqual(var0.getItem(), Items.ENDER_PEARL);
   }

   private static final Unit R() {
      long ix = a ^ 16364813010691L;
      long j = ix ^ 112881714527091L;
      long j1 = ix ^ 23941510883107L;
      int k = (int)((ix ^ 23941510883107L) >>> 32);
      int l = (int)((ix ^ 23941510883107L) << 32 >>> 48);
      int i1 = (int)(j1 << 48 >>> 48);
      y6.I(InteractionHand.MAIN_HAND, 0.0F, 0.0F, c<"l">(31896, 8380962650732561342L ^ ix), null, j);
      Packet packet = (Packet)(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
      lh.r(k, packet, l, i1);
      return Unit.INSTANCE;
   }

   private static final Unit B(BlockPos param0, Ref.ObjectRef param1, ga param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Scaffold.txt]
   }

   private static final boolean J(ItemStack var0) {
      long ix = a ^ 134827447096247L;
      Intrinsics.checkNotNullParameter(var0, b<"g">(8432, 4618089086025441225L ^ ix));
      return Intrinsics.areEqual(var0.getItem(), Items.OBSIDIAN);
   }

   private static final Unit R(BlockHitResult var0) {
      long ix = a ^ 116172149696818L;
      long j = ix ^ 131582376081030L;
      long k = ix ^ 31128313549627L;
      lz.j(k).useItemOn(lz.l(j), InteractionHand.MAIN_HAND, var0);
      lz.l(j).swing(InteractionHand.MAIN_HAND);
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 9668104764603L;
      long i2 = l1 ^ 45668348446509L;
      long j2 = l1 ^ 102438048070472L;
      long k2 = l1 ^ 82999878561306L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[32];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Scaffold/1.txt>";
      int k1 = 3540 /* encrypted table #0, raw/blobs/Scaffold/0.txt */;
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
                     c = astring;
                     d = new String[32];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[12];
                     int j = 0;
                     String s = "\n\u00eb\u00a3\u00b5[\u001en\u0082\u00136\u00a1\u00f1|\u00a3\u0094\u00f4\u00808\u00eak\u007f\u001f\u0018\n0h\u00acss\u00c2=M\u0081U\u00beL\u00d7\u001b'<\u001787\u00c4\u00b3\u00a6\u00c0\u00dc\u00e4\u0010LDJ\u0007\u0091\u0010kxD\u0003\u0095%\u00bc\u00cf\u0004\u0097Yv\u008c\"y\u0007\u001d\u00b2O\u0019\r\u00a6,\u0000";
                     int k = "\n\u00eb\u00a3\u00b5[\u001en\u0082\u00136\u00a1\u00f1|\u00a3\u0094\u00f4\u00808\u00eak\u007f\u001f\u0018\n0h\u00acss\u00c2=M\u0081U\u00beL\u00d7\u001b'<\u001787\u00c4\u00b3\u00a6\u00c0\u00dc\u00e4\u0010LDJ\u0007\u0091\u0010kxD\u0003\u0095%\u00bc\u00cf\u0004\u0097Yv\u008c\"y\u0007\u001d\u00b2O\u0019\r\u00a6,\u0000"
                        .length();
                     byte b0 = 0;

                     label36:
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
                                    g = along;
                                    h = new Integer[12];
                                    KProperty[] akproperty = new KProperty[c<"l">(6348, 8893547263408807003L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       Scaffold.class, b<"g">(27682, 7167178546918128666L ^ l1), b<"g">(3778, 6643399060140924652L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       Scaffold.class, b<"g">(12165, 7019809915882258353L ^ l1), b<"g">(15516, 1439877192717905076L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       Scaffold.class, b<"g">(32712, 8953162318012444654L ^ l1), b<"g">(1235, 4050362947397162209L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       Scaffold.class, b<"g">(6528, 5592098908781742503L ^ l1), b<"g">(29576, 628620916223730616L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       Scaffold.class, b<"g">(13769, 8564338171554276832L ^ l1), b<"g">(32357, 1415277444676709971L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       Scaffold.class, b<"g">(14887, 3085486110917011980L ^ l1), b<"g">(7866, 5888301579414310529L ^ l1), 0
                                    );
                                    akproperty[c<"l">(31896, 8380969148696885254L ^ l1)] = new MutablePropertyReference1Impl(
                                       Scaffold.class, b<"g">(20223, 7265215608719564498L ^ l1), b<"g">(26265, 1667382457469138621L ^ l1), 0
                                    );
                                    S = akproperty;
                                    Q = new Scaffold(k2);
                                    v = SettingFactory.P(
                                       Q, b<"g">(23960, 6656201985783385505L ^ l1), o8.VANILLA, i2, null, null, c<"l">(17146, 1729913549842892389L ^ l1), null
                                    );
                                    u = SettingFactory.r(Q, b<"g">(5936, 1038546247792789258L ^ l1), false, null, Scaffold::i, 4, j2, null);
                                    p = SettingFactory.r(Q, b<"g">(20246, 1545028254812725044L ^ l1), false, null, Scaffold::f, 4, j2, null);
                                    G = SettingFactory.r(Q, b<"g">(32033, 1561016274774912278L ^ l1), true, null, Scaffold::Q, 4, j2, null);
                                    r = SettingFactory.r(Q, b<"g">(17126, 8808542334392095431L ^ l1), true, null, Scaffold::G, 4, j2, null);
                                    R = SettingFactory.r(Q, b<"g">(12059, 6737488067623370545L ^ l1), true, null, Scaffold::h, 4, j2, null);
                                    Z = SettingFactory.P(Q, b<"g">(24275, 1784310874201542380L ^ l1), uv.SILENT_FULL, i2, null, Scaffold::k, 4, null);
                                    W = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u001fo\u0007\u00dc\u00c0\u00aaqR\u00ccaq\u00dc\u00b2\\R\u00e9";
                                 k = "\u001fo\u0007\u00dc\u00c0\u00aaqR\u00ccaq\u00dc\u00b2\\R\u00e9".length();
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
                     continue label54;
                  }

                  s1 = "\u00cb\u0081\u00c5J\u00a9*\u00a5\u0004\u00fe8\u00a9\u00dc\u0004#\u00c0C\u00fft\u008bf\u0089}?\u008bW\b\u00f7\u0016I\u0097\u00eew \u0004\u000b\u00a8\u00cd\u00eb'\u00f0a\u00f7^\u000fr\u00e6?\u00ca\u00bf\u0084\u00c0\u0003\u00a0w\u00a05!]\u00db9\u00b2\u001c^\u0012&";
                  k1 = "\u00cb\u0081\u00c5J\u00a9*\u00a5\u0004\u00fe8\u00a9\u00dc\u0004#\u00c0C\u00fft\u008bf\u0089}?\u008bW\b\u00f7\u0016I\u0097\u00eew \u0004\u000b\u00a8\u00cd\u00eb'\u00f0a\u00f7^\u000fr\u00e6?\u00ca\u00bf\u0084\u00c0\u0003\u00a0w\u00a05!]\u00db9\u00b2\u001c^\u0012&"
                     .length();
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1299;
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
            throw new RuntimeException("su/catlean/b0", exception);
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
         throw new RuntimeException("su/catlean/b0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4534;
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
            throw new RuntimeException("su/catlean/b0", exception);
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
         throw new RuntimeException("su/catlean/b0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
