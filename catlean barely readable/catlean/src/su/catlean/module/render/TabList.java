package su.catlean.module.render;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.Camera;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Entry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.game.z;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.render.dw;
import su.catlean.render.wg;

public final class TabList extends Module {
   @NotNull
   public static final TabList p;
   static final KProperty[] G;
   @NotNull
   private static final EnumSetting s;
   @NotNull
   private static final ColorSetting h;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final IntSetting g;
   @NotNull
   private static final IntSetting J;
   @NotNull
   private static final BoolSetting C;
   @NotNull
   private static final FloatSetting I;
   @NotNull
   private static final Map u;
   @NotNull
   private static final ArrayList L;
   @NotNull
   private static final z y;
   private static final long a = xf.a(-5391333814359593162L, 4894877876468339574L, MethodHandles.lookup().lookupClass()).a(186651530405784L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map n;

   private TabList(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 35051517726114L;
      super(b<"v">(20849, 6172735436236227993L ^ var1), SubCategories.V(), null, ix, 4, null);
   }

   private final o3 d(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 98648327565104L;
      return (o3)s.p(this, ix, G[0]);
   }

   private final Color r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 7847971775782L;
      return (Color)h.p(this, ix, G[1]);
   }

   private final boolean t(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 65610002617512L;
      return (Boolean)N.p(this, ix, G[2]);
   }

   private final int n(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 68133725859428L;
      return ((Number)g.p(this, ix, G[3])).intValue();
   }

   private final void g(long var1, int var3, short var4) {
      long ix = (var1 << 16 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 62012134990547L;
      g.E(this, jx, G[3], var3);
   }

   private final int X(long var1, short var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 37627669276270L;
      return ((Number)J.p(this, jx, G[4])).intValue();
   }

   private final void u(long var1, int var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 8512006661090L;
      J.E(this, ix, G[4], var3);
   }

   private final boolean G(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 70303965661985L;
      return (Boolean)C.p(this, jx, G[5]);
   }

   private final float U(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 47658461588273L;
      return ((Number)I.p(this, jx, G[c<"c">(13860, 385353597308837095L ^ ix)])).floatValue();
   }

   @Flow
   private final void F(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/TabList.txt]
   }

   @Override
   public void D(int var1, int var2) {
      u.clear();
      L.clear();
   }

   @Flow
   private final void O(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/TabList.txt]
   }

   @Flow
   private final void N(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/TabList.txt]
   }

   @Flow
   private final void t(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/TabList.txt]
   }

   private final boolean a(Player param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/TabList.txt]
   }

   private final void e(short param1, int param2, PoseStack param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/TabList.txt]
   }

   private final void e(PoseStack var1, long var2, _3 var4, float var5) {
      var2 = a ^ var2;
      long ix = var2 ^ 97019660522262L;
      long jx = var2 ^ 7944699484808L;
      long j2 = var2 ^ 87653029779941L;
      int k = (int)((var2 ^ 87653029779941L) >>> 32);
      int l = (int)((var2 ^ 87653029779941L) << 32 >>> 40);
      int i1 = (int)(j2 << 56 >>> 56);
      long j1 = var2 ^ 80389099756560L;
      long k1 = var2 ^ 129422420437407L;
      long l1 = var2 ^ 114475644845109L;
      long i2 = var2 ^ 2175103956850L;
      Player player = var4.I();
      EntityRenderer entityrenderer = lz.B(ix).getEntityRenderDispatcher().getRenderer((Entity)player);
      Intrinsics.checkNotNull(entityrenderer, b<"v">(29163, 8608205224475102241L ^ var2));
      EntityModel entitymodel = ((AvatarRenderer)entityrenderer).getModel();
      Intrinsics.checkNotNullExpressionValue(entitymodel, b<"v">(27086, 8971487046534009880L ^ var2));
      PlayerModel playermodel = (PlayerModel)entitymodel;
      EntityRenderState entityrenderstate = lz.B(ix).getEntityRenderDispatcher().getRenderer((Entity)player).createRenderState((Entity)player, 1.0F);
      Intrinsics.checkNotNull(entityrenderstate, b<"v">(8198, 3504430617290333634L ^ var2));
      AvatarRenderState avatarrenderstate = (AvatarRenderState)entityrenderstate;
      TextureManager texturemanager = lz.B(ix).getTextureManager();
      Intrinsics.checkNotNull(player, b<"v">(10842, 7661749495906129829L ^ var2));
      GpuTextureView gputextureview1 = texturemanager.getTexture(((RemotePlayer)player).getSkin().body().texturePath()).getTextureView();
      Intrinsics.checkNotNullExpressionValue(gputextureview1, b<"v">(4066, 3974148714493571600L ^ var2));
      GpuTextureView gputextureview = gputextureview1;
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, b<"v">(27153, 4475016562342205434L ^ var2));
      wg wg = new wg(vertexformat, c<"c">(2634, 5739827443591421287L ^ var2), false, 4, k1, null);
      dw dw = new dw(wg, k, l, sf.q.x(j1, zo.p.U(), var5), (byte)i1);
      var1.pushPose();
      Vec3 vec3 = this.h((Entity)player, i2);
      double d3 = vec3.x;
      Camera camera = lz.B(ix).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera);
      double d0 = d3 - camera.position().x();
      double d4 = vec3.y;
      Camera camera1 = lz.B(ix).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera1);
      double d1 = d4 - camera1.position().y();
      double d5 = vec3.z;
      Camera camera2 = lz.B(ix).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera2);
      double d2 = d5 - camera2.position().z();
      var1.translate((float)d0, (float)d1, (float)d2);
      var1.scale(avatarrenderstate.scale, avatarrenderstate.scale, avatarrenderstate.scale);
      this.f(jx, avatarrenderstate, var1, avatarrenderstate.bodyRot);
      var1.scale(-1.0F, -1.0F, 1.0F);
      var1.scale(0.9375F, 0.9375F, 0.9375F);
      var1.translate(0.0F, -1.501F, 0.0F);
      playermodel.setupAnim(avatarrenderstate);
      playermodel.renderToBuffer(var1, dw, c<"c">(1644, 8708783101214462286L ^ var2), 0, zo.p.U().getRGB());
      wg.P(
         wg,
         l0.f.G(),
         null,
         null,
         new PoseStack().last().pose(),
         null,
         MapsKt.mapOf(TuplesKt.to(b<"v">(25080, 41465288068733988L ^ var2), gputextureview)),
         null,
         c<"c">(27535, 2098595035979938983L ^ var2),
         null,
         l1
      );
      var1.popPose();
   }

   public final void f(long param1, @NotNull AvatarRenderState param3, @NotNull PoseStack param4, float param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/TabList.txt]
   }

   private static final boolean E(Entry param0, _3 param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/TabList.txt]
   }

   private static final boolean A(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 63252003840446L;
      long i2 = l1 ^ 97434758720835L;
      long j2 = l1 ^ 83023903973122L;
      long k2 = l1 ^ 62094191988671L;
      long l2 = l1 ^ 68439383812382L;
      long i3 = l1 ^ 129971041537948L;
      long j3 = l1 ^ 69410036736871L;
      long k3 = l1 ^ 87725034284016L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[49];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/TabList/1.txt>";
      int k1 = 8098 /* encrypted table #0, raw/blobs/TabList/0.txt */;
      char c0 = 24;
      int l3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         int k4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s4 = b(abyte2).intern();
            switch (k4) {
               case 0:
                  astring[j1++] = s4;
                  if ((l3 += c0) >= k1) {
                     c = astring;
                     d = new String[49];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[20];
                     int jx = 0;
                     String sx = "\u00d0\u00b1\u00fbH\u00f9\u00fe\u00f2\u00f6\u00b9\u0097\u0006\u00b3[\u0088\u00fa\u00c8\u00deB\u00f7 :\u00b5\u00f4\u00ea\u008d\u00de\b\u0010s\u00adUg3v&<k\u00f5\u00df4hWv\u00c3\u001c*e$W\u00ef\u008e\u00ab4l\u0084\u0005\u00db\u0082]\u00b7,\u00c0p\u00a428\u00b2-;\u00149,\u00c5N\u00f9b\u0080\u0018hD\u0004A>\u00f0?\u00d4\u00ba\u00db\u009b\u00f1_\u00e1\u00d6%H\u00e9\u0005\u00c2\u00e1\f\u0085\u00f8\u00d2\u00ea\u009el\u00b9\u00a2\fFj\u00f6_\u00e1a\u009b\u0091\u0014\u009bm\u0012\u00bf\u0017\u00c6\n8O\u0089\u0092\u00161\r7f\u0007\u001c\u00f7\u008ey\u009d`}#q";
                     int k = "\u00d0\u00b1\u00fbH\u00f9\u00fe\u00f2\u00f6\u00b9\u0097\u0006\u00b3[\u0088\u00fa\u00c8\u00deB\u00f7 :\u00b5\u00f4\u00ea\u008d\u00de\b\u0010s\u00adUg3v&<k\u00f5\u00df4hWv\u00c3\u001c*e$W\u00ef\u008e\u00ab4l\u0084\u0005\u00db\u0082]\u00b7,\u00c0p\u00a428\u00b2-;\u00149,\u00c5N\u00f9b\u0080\u0018hD\u0004A>\u00f0?\u00d4\u00ba\u00db\u009b\u00f1_\u00e1\u00d6%H\u00e9\u0005\u00c2\u00e1\f\u0085\u00f8\u00d2\u00ea\u009el\u00b9\u00a2\fFj\u00f6_\u00e1a\u009b\u0091\u0014\u009bm\u0012\u00bf\u0017\u00c6\n8O\u0089\u0092\u00161\r7f\u0007\u001c\u00f7\u008ey\u009d`}#q"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k4 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(k4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k4 = jx++;
                        long i4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = i4;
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
                           long j4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[k4] = j4;
                                 if (b0 >= k) {
                                    i = along;
                                    j = new Integer[20];
                                    KProperty[] akproperty = new KProperty[c<"c">(28728, 5997265460957326625L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       TabList.class, b<"v">(12535, 3927230144618923792L ^ l1), b<"v">(28901, 8338953209363646213L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       TabList.class, b<"v">(16174, 7883301438920493267L ^ l1), b<"v">(27218, 2087910906410851734L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       TabList.class, b<"v">(26699, 5677153231120785292L ^ l1), b<"v">(27689, 3770277964908911574L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       TabList.class, b<"v">(15713, 6466177906894736023L ^ l1), b<"v">(2519, 2008521877734899224L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       TabList.class, b<"v">(22246, 7535241143298285856L ^ l1), b<"v">(31868, 8388288331211393933L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       TabList.class, b<"v">(26175, 6653002038265991619L ^ l1), b<"v">(8512, 5099045802664269448L ^ l1), 0
                                    );
                                    akproperty[c<"c">(14888, 8511108667148265273L ^ l1)] = new PropertyReference1Impl(
                                       TabList.class, b<"v">(19105, 2417540903195934040L ^ l1), b<"v">(29556, 6351613393357423806L ^ l1), 0
                                    );
                                    G = akproperty;
                                    p = new TabList(i3);
                                    s = SettingFactory.P(
                                       p, b<"v">(2579, 2709353110142041596L ^ l1), o3.GHOST, j2, null, null, c<"c">(14256, 8495750906356296362L ^ l1), null
                                    );
                                    fh fh = p;
                                    String s3 = b<"v">(5128, 1220455898695377859L ^ l1);
                                    Color color = Color.WHITE;
                                    Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"v">(417, 7509155710919652930L ^ l1));
                                    h = SettingFactory.T(fh, s3, color, k3, null, null, c<"c">(25935, 3381636288060831831L ^ l1), null);
                                    N = SettingFactory.r(p, b<"v">(24224, 7486681482389580120L ^ l1), false, null, null, c<"c">(25935, 3381636288060831831L ^ l1), j3, null);
                                    g = SettingFactory.i(
                                       p,
                                       k2,
                                       b<"v">(16066, 8504709442516420904L ^ l1),
                                       c<"c">(16419, 5352731925819235636L ^ l1),
                                       new IntRange(1, c<"c">(13474, 8343162004331358642L ^ l1)),
                                       null,
                                       null,
                                       c<"c">(29936, 5747375187484322285L ^ l1),
                                       null
                                    );
                                    J = SettingFactory.i(
                                       p,
                                       k2,
                                       b<"v">(15098, 8138245939294866746L ^ l1),
                                       c<"c">(13059, 5067128452283756054L ^ l1),
                                       new IntRange(1, c<"c">(2634, 5739832571167332185L ^ l1)),
                                       null,
                                       null,
                                       c<"c">(7946, 7521954157110673934L ^ l1),
                                       null
                                    );
                                    C = SettingFactory.r(p, b<"v">(11309, 1181057408397417419L ^ l1), false, null, null, c<"c">(25935, 3381636288060831831L ^ l1), j3, null);
                                    I = SettingFactory.H(
                                       p,
                                       b<"v">(27532, 2112898684085853308L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.0F, 3600.0F),
                                       null,
                                       null,
                                       c<"c">(7946, 7521954157110673934L ^ l1),
                                       null,
                                       l2
                                    );
                                    ConcurrentMap concurrentmap = Maps.newConcurrentMap();
                                    Intrinsics.checkNotNullExpressionValue(concurrentmap, b<"v">(26651, 20666342939320288L ^ l1));
                                    u = concurrentmap;
                                    L = new ArrayList();
                                    y = new z(
                                       b<"v">(1966, 5841521718342660204L ^ l1),
                                       i2,
                                       c<"c">(4545, 705155471599029447L ^ l1),
                                       c<"c">(4545, 705155471599029447L ^ l1)
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k4] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "t\u00e2:\u00daJKYD\u00b0a\u00b3\r\u0014nH\u00be";
                                 k = "t\u00e2:\u00daJKYD\u00b0a\u00b3\r\u0014nH\u00be".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k4 = jx++;
                           i4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s4;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label54;
                  }

                  s1 = "\u00f2\u00ea\u000f\u00d9\"\r\u009d\u00a2\u0019j\u0000\u00fb>\u00ca\u00d5\u0081\u00b9\u00ba\u00f2h[\u00ae9\u00adB:\u00d06\u00ef!\u00d6\u0007(\u00c2\u00b3\u0089!V\u00aa\u008du~:\u00e9\u008c\u00d66D\u00cd.X\u00ac\u00f6\u00d9,M\u00e7\u00ef\u00ee7\u001d\r\u0007\u00e4b\u0014\u00af\u00eb\u00ae\u00ec\u00e7)n";
                  k1 = "\u00f2\u00ea\u000f\u00d9\"\r\u009d\u00a2\u0019j\u0000\u00fb>\u00ca\u00d5\u0081\u00b9\u00ba\u00f2h[\u00ae9\u00adB:\u00d06\u00ef!\u00d6\u0007(\u00c2\u00b3\u0089!V\u00aa\u008du~:\u00e9\u008c\u00d66D\u00cd.X\u00ac\u00f6\u00d9,M\u00e7\u00ef\u00ee7\u001d\r\u0007\u00e4b\u0014\u00af\u00eb\u00ae\u00ec\u00e7)n"
                     .length();
                  c0 = ' ';
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            k4 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15073;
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
            throw new RuntimeException("su/catlean/e2", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
         throw new RuntimeException("su/catlean/e2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 20497;
      if (j[ix] == null) {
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
         long jx = i[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e2", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/e2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
