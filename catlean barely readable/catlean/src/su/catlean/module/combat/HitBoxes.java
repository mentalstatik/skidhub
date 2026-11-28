package su.catlean.module.combat;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.model.enums.p;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.render.wg;

public final class HitBoxes extends Module {
   @NotNull
   public static final HitBoxes B;
   static final KProperty[] C;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final EnumSetting o;
   @NotNull
   private static final FloatSetting h;
   @NotNull
   private static final IntSetting u;
   @NotNull
   private static final IntSetting e;
   @NotNull
   private static final FloatSetting L;
   @NotNull
   private static final FloatSetting N;
   @NotNull
   private static final FloatSetting n;
   @NotNull
   private static final List U;
   private static final long a = xf.a(-6519567306570432456L, -6147041964127019268L, MethodHandles.lookup().lookupClass()).a(280442648927041L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map p;

   private HitBoxes(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 139781610897559L;
      super(b<"w">(15428, 1920128825787730927L ^ var1), SubCategories.M(), null, ix, 4, null);
   }

   private final boolean s(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 135218498504719L;
      return (Boolean)S.p(this, ix, C[0]);
   }

   private final void x(boolean var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 61802062247423L;
      S.E(this, ix, C[0], var1);
   }

   private final boolean L(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 97178803831146L;
      return (Boolean)D.p(this, ix, C[1]);
   }

   private final void K(boolean var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 108058196178752L;
      D.E(this, ix, C[1], var1);
   }

   private final di Q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 76125987353981L;
      return (di)o.p(this, ix, C[2]);
   }

   private final void B(int var1, char var2, int var3, di var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 76333387286823L;
      o.E(this, jx, C[2], var4);
   }

   private final float N(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 55596858930282L;
      return ((Number)h.p(this, ix, C[3])).floatValue();
   }

   private final void C(long var1, float var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 140291139138097L;
      h.E(this, ix, C[3], var3);
   }

   private final int S(char var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 9549064790319L;
      return ((Number)u.p(this, jx, C[4])).intValue();
   }

   private final void k(int var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 7144255433472L;
      u.E(this, ix, C[4], var1);
   }

   private final int T(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 35446080099313L;
      return ((Number)e.p(this, ix, C[5])).intValue();
   }

   private final void y(long var1, int var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 39372144236390L;
      e.E(this, ix, C[5], var3);
   }

   private final float U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 121013493837406L;
      return ((Number)L.p(this, ix, C[c<"y">(4814, 7405223126896754179L ^ var1)])).floatValue();
   }

   private final void w(long var1, float var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 120670932621632L;
      L.E(this, ix, C[c<"y">(22293, 125639298234501441L ^ var1)], var3);
   }

   private final float J(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 82668937280540L;
      return ((Number)N.p(this, ix, C[c<"y">(31339, 5258157149545366755L ^ var1)])).floatValue();
   }

   private final void E(long var1, float var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 2453764154504L;
      N.E(this, ix, C[c<"y">(13022, 3467686374908678482L ^ var1)], var3);
   }

   private final float H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 138644714444741L;
      return ((Number)n.p(this, ix, C[c<"y">(14338, 4608273210282667357L ^ var1)])).floatValue();
   }

   private final void z(long var1, float var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 58253914103424L;
      n.E(this, ix, C[c<"y">(14338, 4608233287601627540L ^ var1)], var3);
   }

   @Flow
   private final void h(SendPacket var1) {
      long ix = a ^ 14322116054125L;
      long jx = ix ^ 87622542303358L;
      lz.B(jx).executeIfPossible(HitBoxes::c);
   }

   @Flow
   private final void m(Render3DEvent var1) {
      long ix = a ^ 106969665126928L;
      long jx = ix ^ 39575016025603L;
      long k = ix ^ 109423363874247L;
      long l = ix ^ 55930861347077L;
      long i1 = ix ^ 15903756784778L;
      long j1 = ix ^ 21844480885024L;
      long k1 = ix ^ 43951730218970L;
      ArrayList arraylist1 = Lists.newArrayList(U);
      Intrinsics.checkNotNullExpressionValue(arraylist1, b<"w">(5194, 292607801063373516L ^ ix));
      ArrayList arraylist = arraylist1;
      int j2 = xm.a<"m">(-4961663735081867656L, ix);
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, b<"w">(25188, 4509925891519352059L ^ ix));
      wg wg = new wg(vertexformat, arraylist.size() * 2, false, 4, i1, null);
      Iterable iterable = arraylist;
      int l1 = j2;
      boolean flag = false;

      for (Object object : iterable) {
         yw yw = (yw)object;
         boolean flag1 = false;
         int i2 = RangesKt.coerceIn((int)((float)yw.O().V() / 40.0F), 0, c<"y">(14338, 4608277537243664723L ^ ix));
         float f = (v0.SMOKE.A() - v0.SMOKE.R()) / 3.0F;
         float f1 = (v0.SMOKE.b() - v0.SMOKE.N()) / 3.0F;
         float f2 = v0.SMOKE.R() + i2 % 3 * f;
         float f3 = v0.SMOKE.N() + i2 / 3 * f1;
         float f4 = (float)yw.O().V() / 450.0F;

         try {
            h3.Z(
               h3.M,
               hh.S(),
               yw.x(),
               yw.W(),
               yw.z(),
               k,
               0.0F,
               1.0F + f4,
               sf.q.x(l, zo.p.P(c<"y">(29091, 4090640677520136442L ^ ix), k1), 1.0F),
               false,
               wg,
               f2,
               f3,
               f2 + f,
               f3 + f1,
               true,
               c<"y">(8617, 5707643749497604347L ^ ix),
               null
            );
            if (l1 != 0 && l1 != 0) {
               continue;
            }
            break;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -4962391115955647480L, ix);
         }
      }

      GpuTextureView gputextureview1 = lz.B(jx).getTextureManager().getTexture(hh.S()).getTextureView();
      Intrinsics.checkNotNullExpressionValue(gputextureview1, b<"w">(22321, 901249529356663205L ^ ix));
      GpuTextureView gputextureview = gputextureview1;
      RenderPipeline renderpipeline = l0.f.r();
      RenderTarget rendertarget = lz.B(jx).gameRenderer.mainRenderTarget();
      Intrinsics.checkNotNullExpressionValue(rendertarget, b<"w">(4937, 2528457690433355207L ^ ix));
      wg.P(
         wg,
         renderpipeline,
         rendertarget,
         null,
         var1.getStack().last().pose(),
         null,
         MapsKt.mapOf(TuplesKt.to(b<"w">(7038, 4515924824373523953L ^ ix), gputextureview)),
         null,
         c<"y">(5763, 3220132946172821471L ^ ix),
         null,
         j1
      );
      U.removeIf(HitBoxes::O);
   }

   private static final boolean d() {
      long ix = a ^ 83581863749759L;
      long jx = ix ^ 92130914302193L;
      return B.L(jx);
   }

   private static final boolean q() {
      long ix = a ^ 47901181085409L;
      long jx = ix ^ 57579703441007L;
      return B.L(jx);
   }

   private static final boolean R() {
      long ix = a ^ 2924318424243L;
      long jx = ix ^ 32325330201661L;
      return B.L(jx);
   }

   private static final boolean C() {
      long ix = a ^ 2295121429559L;
      long jx = ix ^ 32817086125241L;
      return B.L(jx);
   }

   private static final boolean n() {
      long ix = a ^ 48390685396963L;
      long jx = ix ^ 56952754937709L;
      return B.L(jx);
   }

   private static final boolean r() {
      long ix = a ^ 8532486460374L;
      long jx = ix ^ 26440136655704L;
      return B.L(jx);
   }

   private static final boolean v() {
      long ix = a ^ 108312955384885L;
      long jx = ix ^ 137765876262075L;
      return B.L(jx);
   }

   private static final void c(SendPacket param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HitBoxes.txt]
   }

   private static final boolean D(yw var0) {
      long ix = a ^ 36128844912783L;
      long jx = ix ^ 134774066201851L;
      Intrinsics.checkNotNullParameter(var0, b<"w">(26714, 6499472213963267152L ^ ix));
      return var0.O().X(jx, c<"y">(13158, 3502507778452635821L ^ ix));
   }

   private static final boolean O(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 112297193585834L;
      long i2 = l1 ^ 80609668931517L;
      long j2 = l1 ^ 64717334025875L;
      long k2 = l1 ^ 87275460386959L;
      long l2 = l1 ^ 80435102664238L;
      long i3 = l1 ^ 86304807987958L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[34];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/HitBoxes/1.txt>";
      int k1 = 3927 /* encrypted table #0, raw/blobs/HitBoxes/0.txt */;
      char c0 = ' ';
      int j3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i4) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     c = astring;
                     d = new String[34];
                     p = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[18];
                     int jx = 0;
                     String s = ">\u00e9\u00d5\u0081\u0018\u00fcA\u00d8\u00f2\u00be\u009f\u007f.\u001ftdx\u00ecz\u0095\u00bc\u0019\u00d9DVZ\u0017\u00a7\u00ed\u0088\u00e7\u008dKu\u009a\u00fc\u0001EK\n\nt\u00bf\u00e1`\u00c5\u00b8h6)o|\u00c0\u0007\u00f4VM\u00f6\u0005m\u008bd\u00cb \u008f\f\r%:\u0016i\",AP\u00fe\u00c2_\u001a\u00f1L\u00e1j\u00e8\u0086l\u00d03(\u00b0;\u0002;\u0087\u00a5\u001d\u00de\u00bam#\u0015\u001c\u00b9\u008d[\u00ef\"\u00f4;\u00d1U\u00dd\u0016jW\u00d4\u00f0\u0013g\u00b5\u00fb\u00b7S\u00fd\u0012\u00aco\u0017";
                     int k = ">\u00e9\u00d5\u0081\u0018\u00fcA\u00d8\u00f2\u00be\u009f\u007f.\u001ftdx\u00ecz\u0095\u00bc\u0019\u00d9DVZ\u0017\u00a7\u00ed\u0088\u00e7\u008dKu\u009a\u00fc\u0001EK\n\nt\u00bf\u00e1`\u00c5\u00b8h6)o|\u00c0\u0007\u00f4VM\u00f6\u0005m\u008bd\u00cb \u008f\f\r%:\u0016i\",AP\u00fe\u00c2_\u001a\u00f1L\u00e1j\u00e8\u0086l\u00d03(\u00b0;\u0002;\u0087\u00a5\u001d\u00de\u00bam#\u0015\u001c\u00b9\u008d[\u00ef\"\u00f4;\u00d1U\u00dd\u0016jW\u00d4\u00f0\u0013g\u00b5\u00fb\u00b7S\u00fd\u0012\u00aco\u0017"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i4 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i4 = jx++;
                        long k3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k3;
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
                           long l3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i4] = l3;
                                 if (b0 >= k) {
                                    i = along;
                                    j = new Integer[18];
                                    KProperty[] akproperty = new KProperty[c<"y">(5103, 291624995959161870L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       HitBoxes.class, b<"w">(31467, 5319346758058207970L ^ l1), b<"w">(15112, 4783071413002382138L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       HitBoxes.class, b<"w">(15720, 8824632793083161938L ^ l1), b<"w">(24291, 695185234894802639L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       HitBoxes.class, b<"w">(7057, 3525563779970632624L ^ l1), b<"w">(15461, 1409027581323783235L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       HitBoxes.class, b<"w">(30930, 5388406395096328437L ^ l1), b<"w">(4070, 2897565250941460447L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       HitBoxes.class, b<"w">(17352, 268409637219554291L ^ l1), b<"w">(4174, 4759833418334666864L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       HitBoxes.class, b<"w">(10938, 5780805041927568025L ^ l1), b<"w">(4020, 8213415304128274320L ^ l1), 0
                                    );
                                    akproperty[c<"y">(22293, 125640827494072572L ^ l1)] = new MutablePropertyReference1Impl(
                                       HitBoxes.class, b<"w">(4712, 5189583082315612766L ^ l1), b<"w">(1196, 1159870180964373661L ^ l1), 0
                                    );
                                    akproperty[c<"y">(13022, 3467732173912630567L ^ l1)] = new MutablePropertyReference1Impl(
                                       HitBoxes.class, b<"w">(86, 1094041625660657790L ^ l1), b<"w">(4762, 4255344233071280786L ^ l1), 0
                                    );
                                    akproperty[c<"y">(5927, 3663542090743726283L ^ l1)] = new MutablePropertyReference1Impl(
                                       HitBoxes.class, b<"w">(20360, 3097736743355309987L ^ l1), b<"w">(20432, 642493389564239856L ^ l1), 0
                                    );
                                    C = akproperty;
                                    B = new HitBoxes(i2);
                                    S = SettingFactory.r(B, b<"w">(6054, 2621603785031583637L ^ l1), true, null, null, c<"y">(27839, 6982639009798077255L ^ l1), i3, null);
                                    D = SettingFactory.r(B, b<"w">(26682, 2806162243762845709L ^ l1), true, null, null, c<"y">(8604, 1664648223236945521L ^ l1), i3, null);
                                    o = SettingFactory.P(B, b<"w">(23481, 1710049067286383515L ^ l1), di.HEART, j2, null, HitBoxes::d, 4, null);
                                    h = SettingFactory.H(
                                       B,
                                       b<"w">(27938, 2663129748446149917L ^ l1),
                                       0.2F,
                                       RangesKt.rangeTo(0.01F, 0.5F),
                                       null,
                                       HitBoxes::q,
                                       c<"y">(14338, 4608276891548479465L ^ l1),
                                       null,
                                       k2
                                    );
                                    u = SettingFactory.i(
                                       B,
                                       l2,
                                       b<"w">(1204, 6021022050251707532L ^ l1),
                                       c<"y">(20471, 3871561513969063960L ^ l1),
                                       new IntRange(5, c<"y">(27455, 1622004173835156696L ^ l1)),
                                       null,
                                       HitBoxes::R,
                                       c<"y">(14338, 4608276891548479465L ^ l1),
                                       null
                                    );
                                    e = SettingFactory.i(
                                       B,
                                       l2,
                                       b<"w">(9690, 9155398002559333863L ^ l1),
                                       c<"y">(32191, 8038011808692152923L ^ l1),
                                       new IntRange(5, c<"y">(13461, 4264453650652423039L ^ l1)),
                                       null,
                                       HitBoxes::C,
                                       c<"y">(14338, 4608276891548479465L ^ l1),
                                       null
                                    );
                                    L = SettingFactory.H(
                                       B,
                                       b<"w">(14821, 3850599053161212360L ^ l1),
                                       0.03F,
                                       RangesKt.rangeTo(-0.15F, 0.15F),
                                       null,
                                       HitBoxes::n,
                                       c<"y">(14338, 4608276891548479465L ^ l1),
                                       null,
                                       k2
                                    );
                                    N = SettingFactory.H(
                                       B,
                                       b<"w">(6828, 4003275324790377116L ^ l1),
                                       0.25F,
                                       RangesKt.rangeTo(0.01F, 2.0F),
                                       null,
                                       HitBoxes::r,
                                       c<"y">(14338, 4608276891548479465L ^ l1),
                                       null,
                                       k2
                                    );
                                    n = SettingFactory.H(
                                       B,
                                       b<"w">(24738, 1643142826108776584L ^ l1),
                                       0.5F,
                                       RangesKt.rangeTo(0.01F, 2.0F),
                                       null,
                                       HitBoxes::v,
                                       c<"y">(14338, 4608276891548479465L ^ l1),
                                       null,
                                       k2
                                    );
                                    U = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = l3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "r\u00b7\u0095V\u00ae\u00c4\u00b3\u00bf\u00b1l\u00cc\u00b4\u00d7d\u00c0\u00cb";
                                 k = "r\u00b7\u0095V\u00ae\u00c4\u00b3\u00bf\u00b1l\u00cc\u00b4\u00d7d\u00c0\u00cb".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           k3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label54;
                  }

                  s1 = "\u00d8\u00b1\u00f1$u\u007f\u00063\u0098\u000eTM\u00ec&x\u00e1\u0092*\u00a2O#\u00a2v#\u0007)\u0083a\u0004X\u00197\u0004\u00ef\u00d5\u00c4\u001a\u008f?6\u0010\u00ed\u00b7\u00ce\u00da\u00b7\u0000\u00b1\t\u00dd1\u00e9\u0017\u00c7c3\u008b";
                  k1 = "\u00d8\u00b1\u00f1$u\u007f\u00063\u0098\u000eTM\u00ec&x\u00e1\u0092*\u00a2O#\u00a2v#\u0007)\u0083a\u0004X\u00197\u0004\u00ef\u00d5\u00c4\u001a\u008f?6\u0010\u00ed\u00b7\u00ce\u00da\u00b7\u0000\u00b1\t\u00dd1\u00e9\u0017\u00c7c3\u008b"
                     .length();
                  c0 = '(';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            i4 = 0;
         }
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 21693;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r0", exception);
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
         throw new RuntimeException("su/catlean/r0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4989;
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
         Object[] aobject = (Object[])p.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r0", exception);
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
         throw new RuntimeException("su/catlean/r0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
