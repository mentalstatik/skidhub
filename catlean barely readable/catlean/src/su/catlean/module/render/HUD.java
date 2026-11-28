package su.catlean.module.render;

import java.awt.Color;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameType;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.RenderNameTagEvent;
import su.catlean.game.z;
import su.catlean.model.ch;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.render._m;

public final class HUD extends Module {
   @NotNull
   public static final HUD i;
   static final KProperty[] O;
   @NotNull
   private static final EnumSetting y;
   @NotNull
   private static final EnumSetting s;
   @NotNull
   private static final GroupSetting q;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting X;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final BoolSetting t;
   @NotNull
   private static final BoolSetting U;
   @NotNull
   private static final BoolSetting T;
   @NotNull
   private static final BoolSetting h;
   @NotNull
   private static final GroupSetting e;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final ColorSetting H;
   @NotNull
   private static final ColorSetting V;
   @NotNull
   private static final ColorSetting B;
   @NotNull
   private static final ColorSetting w;
   @NotNull
   private static final EnumSetting j;
   @NotNull
   private static final EnumSetting W;
   @NotNull
   private static final EnumSetting C;
   @NotNull
   private static final Map Y;
   @NotNull
   private static final z S;
   @NotNull
   private static ch Z;
   @NotNull
   private static final _m M;
   @NotNull
   private static final _m F;
   @NotNull
   private static final Map v;
   @NotNull
   private static String L;
   private static String I;
   private static final long c = xf.a(-8930810797898474789L, 1946552427051639512L, MethodHandles.lookup().lookupClass()).a(62188324227024L);
   private static final String[] g;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long[] u;
   private static final Integer[] D;
   private static final Map G;

   private HUD(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 128651191095290L;
      super(b<"z">(12509, 8721881075834530899L ^ var1), SubCategories.V(), null, ix, 4, null);
   }

   @NotNull
   public final zt b(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 44039379842243L;
      return (zt)y.p(this, ix, O[0]);
   }

   private final m5 T(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ c;
      long jx = ix ^ 92514807077897L;
      return (m5)s.p(this, jx, O[1]);
   }

   private final Condition f(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 13456047304331L;
      return (nl)q.p(this, ix, O[2]);
   }

   private final boolean c(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 122140704153796L;
      return (Boolean)N.p(this, ix, O[3]);
   }

   private final boolean v(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ c;
      long jx = ix ^ 89167680393303L;
      return (Boolean)r.p(this, jx, O[4]);
   }

   private final boolean q(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 57456187806904L;
      return (Boolean)P.p(this, ix, O[5]);
   }

   private final boolean Y(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 129783090343271L;
      return (Boolean)X.p(this, ix, O[c<"c">(2803, 7113399229706252828L ^ var1)]);
   }

   private final boolean Q(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 2403787619300L;
      return (Boolean)a.p(this, ix, O[c<"c">(11445, 9000073981476520584L ^ var1)]);
   }

   private final boolean r(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 81086433849699L;
      return (Boolean)t.p(this, ix, O[c<"c">(24583, 2838419910722864269L ^ var1)]);
   }

   private final boolean d(byte var1, long var2) {
      long ix = ((long)var1 << 56 | var2 << 8 >>> 8) ^ c;
      long jx = ix ^ 139317257142798L;
      return (Boolean)U.p(this, jx, O[c<"c">(27748, 171460482190293953L ^ ix)]);
   }

   private final boolean i(short var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 54755196901469L;
      return (Boolean)T.p(this, jx, O[c<"c">(15182, 6987912186922858165L ^ ix)]);
   }

   private final boolean x(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 87401378020681L;
      return (Boolean)h.p(this, ix, O[c<"c">(29074, 8726622405246802267L ^ var1)]);
   }

   private final Condition R(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 1659082965644L;
      return (nl)e.p(this, ix, O[c<"c">(13012, 6673196705245226480L ^ var1)]);
   }

   private final boolean A(byte var1, long var2) {
      long ix = ((long)var1 << 56 | var2 << 8 >>> 8) ^ c;
      long jx = ix ^ 23693165847472L;
      return (Boolean)d.p(this, jx, O[c<"c">(31963, 9105208747495410413L ^ ix)]);
   }

   private final boolean G(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 34735425613250L;
      return (Boolean)n.p(this, ix, O[c<"c">(31305, 3088784661425373722L ^ var1)]);
   }

   private final Color n(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 41477788195632L;
      return (Color)H.p(this, ix, O[c<"c">(19833, 3915267313015768061L ^ var1)]);
   }

   private final Color V(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 60728980019292L;
      return (Color)V.p(this, jx, O[c<"c">(24085, 514526779551323102L ^ ix)]);
   }

   private final Color w(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 49426211201974L;
      return (Color)B.p(this, ix, O[c<"c">(13617, 1054718395649524596L ^ var1)]);
   }

   private final Color U(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 43278511645246L;
      return (Color)w.p(this, ix, O[c<"c">(6106, 5159228192943136770L ^ var1)]);
   }

   private final fu t(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 7706840378536L;
      return (fu)j.p(this, ix, O[c<"c">(21816, 8880257497291402245L ^ var1)]);
   }

   private final z1 s(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 38249662009184L;
      return (z1)W.p(this, ix, O[c<"c">(31230, 7757406212934132514L ^ var1)]);
   }

   @NotNull
   public final d3 H(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 3102159740833L;
      return (d3)C.p(this, ix, O[c<"c">(17589, 7895627495558319805L ^ var1)]);
   }

   @Flow
   private final void U(RenderNameTagEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   @Flow
   private final void x(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   @Flow
   private final void l(InputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final float H(long param1, Player param3, GuiGraphicsExtractor param4, double param5, double param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final String w(int param1, short param2, Player param3, char param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final void Z(byte param1, GuiGraphicsExtractor param2, int param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final void G(GuiGraphicsExtractor param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   public final int j(@NotNull Player param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final GameType B(int var1, short var2, char var3, Player var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 116636337487488L;

      try {
         if (var4 == null) {
            return null;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -6093046469803798618L, ix);
      }

      try {
         if (var1 >= 0) {
            ClientPacketListener clientpacketlistener = lz.B(jx).getConnection();
            Intrinsics.checkNotNull(clientpacketlistener);
            PlayerInfo playerinfo = clientpacketlistener.getPlayerInfo(var4.getUUID());
            if (playerinfo != null) {
               return playerinfo.getGameMode();
            }
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
         throw xm.a<"m">(nowhenbranchmatchedexception1, -6093046469803798618L, ix);
      }

      return null;
   }

   private final String m(long param1, GameType param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   public final float y(@NotNull Player param1, char param2, @NotNull d3 param3, char param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final void I(double param1, double param3, GuiGraphicsExtractor param5, long param6, Player param8, float param9, int param10, int param11) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final void D(GuiGraphicsExtractor param1, s8 param2, long param3, char param5, int param6, boolean param7, Player param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final String O(float param1, char param2, int param3, char param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final String D(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final Color W(float param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   public final float m(int param1, int param2, char param3, float param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final float Q(GuiGraphicsExtractor param1, float param2, float param3, Player param4, long param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private final void v(long param1, GuiGraphicsExtractor param3, ItemStack param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   @NotNull
   public final String g(@NotNull MobEffectInstance param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HUD.txt]
   }

   private static final boolean S() {
      long ix = c ^ 41168523086303L;
      long jx = ix ^ 47702491933016L;
      return i.r(jx);
   }

   static {
      long k2 = c ^ 37308176044302L;
      long i7 = k2 ^ 133328082911100L;
      int l2 = (int)((k2 ^ 133328082911100L) >>> 32);
      int i3 = (int)((k2 ^ 133328082911100L) << 32 >>> 48);
      int j3 = (int)(i7 << 48 >>> 48);
      long k3 = k2 ^ 18319671775526L;
      long l3 = k2 ^ 117090460495457L;
      long i4 = k2 ^ 4081022411623L;
      long j4 = k2 ^ 130929481522946L;
      long k4 = k2 ^ 114076691432038L;
      long l4 = k2 ^ 8786398437269L;
      long i5 = k2 ^ 137290424229305L;
      long j5 = k2 ^ 5208212454772L;
      long k5 = k2 ^ 58579436397114L;
      xm.a<"m">(null, 8086374369987464542L, k2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k2 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[114];
      int i2 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/HUD/2.txt>";
      int j2 = 12972 /* encrypted table #0, raw/blobs/HUD/0.txt */;
      char c0 = 16;
      int l5 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++l5, l5 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (b1) {
               case 0:
                  astring[i2++] = s3;
                  if ((l5 += c0) >= j2) {
                     g = astring;
                     o = new String[114];
                     G = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int l = 1; l < 8; l++) {
                        abyte4[l] = (byte)(k2 << l * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[106];
                     int i1 = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/HUD/3.txt>";
                     int j1 = 3298 /* encrypted table #1, raw/blobs/HUD/1.txt */;
                     byte b0 = 0;

                     label46:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte1 = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i6 = i1++;
                        long j6 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b5 = -1;

                        while (true) {
                           long k1 = j6;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(k1 >>> 56),
                                 (byte)(k1 >>> 48),
                                 (byte)(k1 >>> 40),
                                 (byte)(k1 >>> 32),
                                 (byte)(k1 >>> 24),
                                 (byte)(k1 >>> 16),
                                 (byte)(k1 >>> 8),
                                 (byte)k1
                              }
                           );
                           long l6 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b5) {
                              case 0:
                                 along1[i6] = l6;
                                 if (b0 >= j1) {
                                    u = along;
                                    D = new Integer[106];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int jx = 1; jx < 8; jx++) {
                                       abyte4[jx] = (byte)(k2 << jx * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long k = 7843485203007867811L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(k >>> 56),
                                          (byte)(k >>> 48),
                                          (byte)(k >>> 40),
                                          (byte)(k >>> 32),
                                          (byte)(k >>> 24),
                                          (byte)(k >>> 16),
                                          (byte)(k >>> 8),
                                          (byte)k
                                       }
                                    );
                                    long k6 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b4 = -1;
                                    long ix = k6;
                                    KProperty[] akproperty = new KProperty[c<"c">(32407, 949896779423763454L ^ k2)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(7675, 1927216013493492779L ^ k2), b<"z">(4907, 3963373114577244926L ^ k2), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(15518, 8914001006360722782L ^ k2), b<"z">(31101, 7772790672621680805L ^ k2), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(23507, 5008458561245715028L ^ k2), b<"z">(1195, 5281306513069917472L ^ k2), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(30216, 676931775248611306L ^ k2), b<"z">(25633, 4755245623597835649L ^ k2), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(8848, 9056208094302954292L ^ k2), b<"z">(16532, 7691058953348251955L ^ k2), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(20150, 571387942220992357L ^ k2), b<"z">(4003, 5097954853331062340L ^ k2), 0
                                    );
                                    akproperty[c<"c">(15930, 1616210794142534494L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(15091, 6638877563107834627L ^ k2), b<"z">(19404, 7091615693771049508L ^ k2), 0
                                    );
                                    akproperty[c<"c">(20296, 2663069776151738928L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(20118, 8353017612088020782L ^ k2), b<"z">(11376, 8021006794682166707L ^ k2), 0
                                    );
                                    akproperty[c<"c">(30883, 7545625943831956895L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(31894, 8616156809414196505L ^ k2), b<"z">(23867, 11486207915990157L ^ k2), 0
                                    );
                                    akproperty[c<"c">(27748, 171449987295140170L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(3402, 5779923194322832550L ^ k2), b<"z">(22958, 2221488270570854445L ^ k2), 0
                                    );
                                    akproperty[c<"c">(14291, 3895721447534428810L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(22370, 2490320469968819887L ^ k2), b<"z">(31929, 142742733472873854L ^ k2), 0
                                    );
                                    akproperty[c<"c">(25235, 5140013521783936922L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(29271, 4702836059141976992L ^ k2), b<"z">(17107, 1309466668854444883L ^ k2), 0
                                    );
                                    akproperty[c<"c">(4685, 7908205779090089782L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(11898, 5966568342810390459L ^ k2), b<"z">(20055, 2480067453932015571L ^ k2), 0
                                    );
                                    akproperty[c<"c">(26526, 4278941605441950439L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(22384, 7217053035307439783L ^ k2), b<"z">(18054, 6783980296271169352L ^ k2), 0
                                    );
                                    akproperty[c<"c">(8928, 6251518817555388306L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(16370, 489862014529535544L ^ k2), b<"z">(20605, 2617101865143964052L ^ k2), 0
                                    );
                                    akproperty[c<"c">(2652, 4670788724229652339L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(15444, 7024792239681076715L ^ k2), b<"z">(12899, 4453068493547795365L ^ k2), 0
                                    );
                                    akproperty[c<"c">(24085, 514400274614479623L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(6763, 4175834157530897284L ^ k2), b<"z">(27210, 8170562009504918424L ^ k2), 0
                                    );
                                    akproperty[c<"c">(19258, 3131360056597872163L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(25035, 3132320951609696361L ^ k2), b<"z">(28876, 7924511040115093879L ^ k2), 0
                                    );
                                    akproperty[c<"c">(6106, 5159192101077983929L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(30512, 6240620185839679117L ^ k2), b<"z">(7690, 2997110242551553923L ^ k2), 0
                                    );
                                    akproperty[c<"c">(17932, 4400263113767121681L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(19740, 2592383882129542338L ^ k2), b<"z">(17689, 1670656856201725075L ^ k2), 0
                                    );
                                    akproperty[c<"c">(27242, 8392242608221085440L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(25237, 1975469031943119721L ^ k2), b<"z">(19183, 7955339299876473617L ^ k2), 0
                                    );
                                    akproperty[c<"c">(11095, 6895303141738520165L ^ k2)] = new PropertyReference1Impl(
                                       HUD.class, b<"z">(5911, 5463504919355184853L ^ k2), b<"z">(30269, 363104693899048846L ^ k2), 0
                                    );
                                    O = akproperty;
                                    i = new HUD(j5);
                                    y = SettingFactory.P(i, b<"z">(25665, 8994314437464499627L ^ k2), zt.ON, i4, null, null, c<"c">(13012, 6673121369135286265L ^ k2), null);
                                    s = SettingFactory.P(
                                       i, b<"z">(12602, 8278837489738641540L ^ k2), m5.FULL, i4, null, null, c<"c">(13012, 6673121369135286265L ^ k2), null
                                    );
                                    q = SettingFactory.f(i, b<"z">(7189, 6766743528979946916L ^ k2), ConditionMode.BOOLS, null, 4, k5, null);
                                    N = SettingFactory.r(
                                       i, b<"z">(21238, 8176946469970645821L ^ k2), false, i.f(l3), null, c<"c">(24583, 2838422701092296043L ^ k2), j4, null
                                    );
                                    r = SettingFactory.r(
                                       i, b<"z">(6990, 2641990367083092629L ^ k2), false, i.f(l3), null, c<"c">(24583, 2838422701092296043L ^ k2), j4, null
                                    );
                                    P = SettingFactory.r(
                                       i, b<"z">(18131, 5495755006914201471L ^ k2), true, i.f(l3), null, c<"c">(24583, 2838422701092296043L ^ k2), j4, null
                                    );
                                    X = SettingFactory.r(
                                       i, b<"z">(27436, 1612753768487004874L ^ k2), true, i.f(l3), null, c<"c">(24583, 2838422701092296043L ^ k2), j4, null
                                    );
                                    a = SettingFactory.r(
                                       i, b<"z">(20472, 7994207223757114940L ^ k2), true, i.f(l3), null, c<"c">(24583, 2838422701092296043L ^ k2), j4, null
                                    );
                                    t = SettingFactory.r(
                                       i, b<"z">(14340, 3565707608955648487L ^ k2), true, i.f(l3), null, c<"c">(24583, 2838422701092296043L ^ k2), j4, null
                                    );
                                    U = SettingFactory.i(i, b<"z">(29201, 2520983450275197908L ^ k2), false, i.f(l3), l2, i3, HUD::S, (short)j3);
                                    T = SettingFactory.r(
                                       i, b<"z">(8656, 8818522087548542988L ^ k2), true, i.f(l3), null, c<"c">(24583, 2838422701092296043L ^ k2), j4, null
                                    );
                                    h = SettingFactory.r(
                                       i, b<"z">(3069, 2496016003307850363L ^ k2), true, i.f(l3), null, c<"c">(24583, 2838422701092296043L ^ k2), j4, null
                                    );
                                    e = SettingFactory.f(i, b<"z">(16163, 5182696571325120220L ^ k2), ConditionMode.BOOLS, null, 4, k5, null);
                                    d = SettingFactory.r(
                                       i, b<"z">(21683, 8639650769603859781L ^ k2), false, i.R(k4), null, c<"c">(24583, 2838422701092296043L ^ k2), j4, null
                                    );
                                    n = SettingFactory.r(
                                       i, b<"z">(27774, 9181849050419146200L ^ k2), false, i.R(k4), null, c<"c">(24583, 2838422701092296043L ^ k2), j4, null
                                    );
                                    H = SettingFactory.T(
                                       i,
                                       b<"z">(26174, 7981286056152770551L ^ k2),
                                       new Color(
                                          c<"c">(31857, 6833217384896219466L ^ k2),
                                          c<"c">(30628, 5193471633976017611L ^ k2),
                                          c<"c">(30628, 5193471633976017611L ^ k2),
                                          c<"c">(29193, 8953885005571934007L ^ k2)
                                       ),
                                       l4,
                                       null,
                                       null,
                                       c<"c">(13012, 6673121369135286265L ^ k2),
                                       null
                                    );
                                    V = SettingFactory.T(
                                       i,
                                       b<"z">(22707, 1190790351573457238L ^ k2),
                                       new Color(-1),
                                       l4,
                                       null,
                                       null,
                                       c<"c">(13012, 6673121369135286265L ^ k2),
                                       null
                                    );
                                    B = SettingFactory.T(
                                       i,
                                       b<"z">(1069, 6717962295841342851L ^ k2),
                                       new Color(
                                          c<"c">(30628, 5193471633976017611L ^ k2),
                                          c<"c">(30628, 5193471633976017611L ^ k2),
                                          c<"c">(30628, 5193471633976017611L ^ k2),
                                          c<"c">(31117, 7238872563350850714L ^ k2)
                                       ),
                                       l4,
                                       null,
                                       null,
                                       c<"c">(13012, 6673121369135286265L ^ k2),
                                       null
                                    );
                                    w = SettingFactory.T(
                                       i,
                                       b<"z">(19066, 1709981633370164150L ^ k2),
                                       new Color(0, c<"c">(31117, 7238872563350850714L ^ k2), 0, c<"c">(31117, 7238872563350850714L ^ k2)),
                                       l4,
                                       null,
                                       null,
                                       c<"c">(13012, 6673121369135286265L ^ k2),
                                       null
                                    );
                                    j = SettingFactory.P(
                                       i, b<"z">(19292, 8418524595097602796L ^ k2), fu.Full, i4, null, null, c<"c">(13012, 6673121369135286265L ^ k2), null
                                    );
                                    W = SettingFactory.P(
                                       i, b<"z">(10417, 1799601489048856889L ^ k2), z1.Number, i4, null, null, c<"c">(13012, 6673121369135286265L ^ k2), null
                                    );
                                    C = SettingFactory.P(
                                       i, b<"z">(5957, 4480287802548246225L ^ k2), d3.Entity, i4, null, null, c<"c">(13012, 6673121369135286265L ^ k2), null
                                    );
                                    Y = new HashMap();
                                    S = new z(
                                       b<"z">(30607, 422638851127260763L ^ k2),
                                       k3,
                                       c<"c">(19833, 3915232607361267784L ^ k2),
                                       c<"c">(19833, 3915232607361267784L ^ k2)
                                    );
                                    Z = new ch(i5, yr.OUT_QUINT, ix);
                                    i7 = 2692559791503362652L ^ k2;
                                    M = new _m();
                                    F = new _m();
                                    Pair[] apair = new Pair[c<"c">(32514, i7)];
                                    apair[0] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(22142, 5992941439521809279L ^ k2)),
                                       Character.valueOf((char)c<"c">(11817, 810541382239197969L ^ k2))
                                    );
                                    apair[1] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(9, 7044013407779173641L ^ k2)),
                                       Character.valueOf((char)c<"c">(2392, 3991396674783853680L ^ k2))
                                    );
                                    apair[2] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(8988, 6279550054533600801L ^ k2)),
                                       Character.valueOf((char)c<"c">(16492, 4839192419801527607L ^ k2))
                                    );
                                    apair[3] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(30901, 2367331848300678587L ^ k2)),
                                       Character.valueOf((char)c<"c">(27977, 481336008527403085L ^ k2))
                                    );
                                    apair[4] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(5770, 6724442888966448040L ^ k2)),
                                       Character.valueOf((char)c<"c">(30812, 8108961036060282173L ^ k2))
                                    );
                                    apair[5] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(229, 1983826183509063064L ^ k2)),
                                       Character.valueOf((char)c<"c">(19716, 324876748750092325L ^ k2))
                                    );
                                    apair[c<"c">(2803, 7113414624506920958L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(23804, 1911921448919984588L ^ k2)),
                                       Character.valueOf((char)c<"c">(20077, 7114908276613086049L ^ k2))
                                    );
                                    apair[c<"c">(11445, 9000137901120657897L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(19561, 7852756002535242078L ^ k2)),
                                       Character.valueOf((char)c<"c">(21528, 3538436814635131258L ^ k2))
                                    );
                                    apair[c<"c">(24583, 2838422701092296043L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(28395, 7826453331344481206L ^ k2)),
                                       Character.valueOf((char)c<"c">(9134, 4471644683154036479L ^ k2))
                                    );
                                    apair[c<"c">(27748, 171449987295140170L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(25818, 665430991835976144L ^ k2)),
                                       Character.valueOf((char)c<"c">(18284, 8867289720217629212L ^ k2))
                                    );
                                    apair[c<"c">(14291, 3895721447534428810L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(25914, 3940574856210600018L ^ k2)),
                                       Character.valueOf((char)c<"c">(12746, 194399253122679998L ^ k2))
                                    );
                                    apair[c<"c">(25235, 5140013521783936922L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(27614, 8171993389277306605L ^ k2)),
                                       Character.valueOf((char)c<"c">(8024, 8011645816726497862L ^ k2))
                                    );
                                    apair[c<"c">(13012, 6673121369135286265L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(26502, 7804657264675476211L ^ k2)),
                                       Character.valueOf((char)c<"c">(9258, 6546110156648681729L ^ k2))
                                    );
                                    apair[c<"c">(31963, 9105260955597195736L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(27597, 4188129994434109118L ^ k2)),
                                       Character.valueOf((char)c<"c">(29286, 8119334332137195385L ^ k2))
                                    );
                                    apair[c<"c">(8928, 6251518817555388306L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(32541, 1829321634518551041L ^ k2)),
                                       Character.valueOf((char)c<"c">(655, 1276713860184979335L ^ k2))
                                    );
                                    apair[c<"c">(19833, 3915232607361267784L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(6961, 1674300187366075918L ^ k2)),
                                       Character.valueOf((char)c<"c">(28366, 6185910641797880767L ^ k2))
                                    );
                                    apair[c<"c">(24085, 514400274614479623L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(9371, 7032267171631075745L ^ k2)),
                                       Character.valueOf((char)c<"c">(25054, 8355555955215783096L ^ k2))
                                    );
                                    apair[c<"c">(19258, 3131360056597872163L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(9636, 2574934936704290999L ^ k2)),
                                       Character.valueOf((char)c<"c">(31970, 4050790812730149318L ^ k2))
                                    );
                                    apair[c<"c">(6106, 5159192101077983929L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(22285, 8770588844358492694L ^ k2)),
                                       Character.valueOf((char)c<"c">(2123, 6465874152164408659L ^ k2))
                                    );
                                    apair[c<"c">(17932, 4400263113767121681L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(24591, 767767899899155824L ^ k2)),
                                       Character.valueOf((char)c<"c">(16274, 2382734261860371193L ^ k2))
                                    );
                                    apair[c<"c">(27242, 8392242608221085440L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(25438, 6800428608507565649L ^ k2)),
                                       Character.valueOf((char)c<"c">(5359, 1450530630780428794L ^ k2))
                                    );
                                    apair[c<"c">(17589, 7895550686311608729L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(31092, 8201475334234459144L ^ k2)),
                                       Character.valueOf((char)c<"c">(9218, 5061267934073295113L ^ k2))
                                    );
                                    apair[c<"c">(21164, 1589860297750439883L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(17353, 9158933454145615576L ^ k2)),
                                       Character.valueOf((char)c<"c">(32251, 1111691946168862957L ^ k2))
                                    );
                                    apair[c<"c">(8513, 6172729496386245668L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(18144, 7816617103193502694L ^ k2)),
                                       Character.valueOf((char)c<"c">(32096, 756030498649491527L ^ k2))
                                    );
                                    apair[c<"c">(18545, 3452018648931695883L ^ k2)] = TuplesKt.to(
                                       Character.valueOf((char)c<"c">(4409, 1433538515498837004L ^ k2)),
                                       Character.valueOf((char)c<"c">(26658, 7701738498048843030L ^ k2))
                                    );
                                    v = MapsKt.mapOf(apair);
                                    L = "";
                                    Y.put(Enchantments.BLAST_PROTECTION, "B");
                                    Y.put(Enchantments.PROTECTION, "P");
                                    Y.put(Enchantments.SHARPNESS, "S");
                                    Y.put(Enchantments.EFFICIENCY, "E");
                                    Y.put(Enchantments.UNBREAKING, "U");
                                    Y.put(Enchantments.POWER, b<"z">(28106, 6570194613854481436L ^ k2));
                                    Y.put(Enchantments.THORNS, "T");
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i6] = l6;
                                 if (b0 < j1) {
                                    continue label46;
                                 }

                                 sx = "o\u000f\u00997K\u001e\u00a2\u00f3\u0003\u0084\u00ab\u009d\u0011\u0011g\u00b2";
                                 j1 = "o\u000f\u00997K\u001e\u00a2\u00f3\u0003\u0084\u00ab\u009d\u0011\u0011g\u00b2".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte1 = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i6 = i1++;
                           j6 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b5 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(l5);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((l5 += c0) < j2) {
                     c0 = s1.charAt(l5);
                     continue label64;
                  }

                  s1 = "g3\u00da\u00e5.~\u00a2\u00f8\u00b5\u00e1\u00f0\u00e7{\u0013\u001f\u00cb{*\t'Mn\u00c2@ 1\u00b2\u0097\u00e1\u00b3\u001d\u0098\u00e50%_{ 2\u00c98v\u00afZ\u00c9\u00b5\u00a2\u0006\u0014\u00f6 \u00e7`\u00c7'i\u00b4";
                  j2 = "g3\u00da\u00e5.~\u00a2\u00f8\u00b5\u00e1\u00f0\u00e7{\u0013\u001f\u00cb{*\t'Mn\u00c2@ 1\u00b2\u0097\u00e1\u00b3\u001d\u0098\u00e50%_{ 2\u00c98v\u00afZ\u00c9\u00b5\u00a2\u0006\u0014\u00f6 \u00e7`\u00c7'i\u00b4"
                     .length();
                  c0 = 24;
                  l5 = -1;
            }

            s2 = s1.substring(++l5, l5 + c0);
            b1 = 0;
         }
      }
   }

   public static void A(String var0) {
      I = var0;
   }

   public static String I() {
      return I;
   }

   private static RuntimeException a(RuntimeException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12420;
      if (o[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])p.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e6", exception);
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
         o[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return o[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/e6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 17497;
      if (D[ix] == null) {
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
         long jx = u[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])G.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               G.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e6", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         D[ix] = k;
      }

      return D[ix];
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
         throw new RuntimeException("su/catlean/e6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
