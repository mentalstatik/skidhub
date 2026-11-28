package su.catlean.module.render;

import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.model.enums.h;
import su.catlean.model.g;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.render.dw;
import su.catlean.render.wg;

public final class PlayerRender extends Module {
   @NotNull
   public static final PlayerRender L;
   static final KProperty[] X;
   @NotNull
   private static final EnumSetting G;
   @NotNull
   private static final IntSetting s;
   @NotNull
   private static final FloatSetting P;
   @NotNull
   private static final FloatSetting p;
   @NotNull
   private static final CopyOnWriteArrayList j;
   private static final long a = xf.a(7591501179398786671L, -2091496428905510730L, MethodHandles.lookup().lookupClass()).a(130393083202424L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private PlayerRender(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 89728646652464L;
      super(b<"b">(24483, 8212695590461348868L ^ var1), SubCategories.M(), null, ix, 4, null);
   }

   private final p_ G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 31873870832307L;
      return (p_)G.p(this, ix, X[0]);
   }

   private final int I(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 53911131211798L;
      return ((Number)s.p(this, ix, X[1])).intValue();
   }

   private final float m(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 133428966179564L;
      return ((Number)P.p(this, jx, X[2])).floatValue();
   }

   private final float f(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 43072805346874L;
      return ((Number)p.p(this, ix, X[3])).floatValue();
   }

   @Flow
   private final void J(PlayerUpdateEvent var1) {
      j.removeIf(PlayerRender::a);
   }

   @Flow
   private final void R(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PlayerRender.txt]
   }

   @Flow
   public final void e(@NotNull ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PlayerRender.txt]
   }

   private final void f(PoseStack var1, nv var2, long var3) {
      var3 = a ^ var3;
      long ix = var3 ^ 140216890767730L;
      long jx = var3 ^ 35743446364396L;
      long k2 = var3 ^ 114364781032321L;
      int k = (int)((var3 ^ 114364781032321L) >>> 32);
      int l = (int)((var3 ^ 114364781032321L) << 32 >>> 40);
      int i1 = (int)(k2 << 56 >>> 56);
      long j1 = var3 ^ 121663071843956L;
      long k1 = var3 ^ 90221944538107L;
      long l1 = var3 ^ 104874942970375L;
      long i2 = var3 ^ 87577062577745L;
      long j2 = var3 ^ 44370152719894L;
      GpuTextureView gputextureview1 = lz.B(ix).getTextureManager().getTexture(var2.a()).getTextureView();
      Intrinsics.checkNotNullExpressionValue(gputextureview1, b<"b">(17916, 8753938525737101997L ^ var3));
      GpuTextureView gputextureview = gputextureview1;
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, b<"b">(29571, 4882058502503505090L ^ var3));
      wg wg = new wg(vertexformat, c<"m">(2482, 7213455144988660370L ^ var3), false, 4, k1, null);
      dw dw = new dw(wg, k, l, sf.q.x(j1, zo.p.U(), var2.h(l1)), (byte)i1);
      var1.pushPose();
      Vec3 vec3 = var2.l(j2);
      Camera camera = lz.B(ix).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera);
      Vec3 vec32 = camera.position();
      Intrinsics.checkNotNullExpressionValue(vec32, b<"b">(2645, 4620530731427947779L ^ var3));
      Vec3 vec31 = vec32;
      double d0 = vec3.x - vec31.x();
      double d1 = vec3.y - vec31.y();
      double d2 = vec3.z - vec31.z();
      var1.translate((float)d0, (float)d1, (float)d2);
      var1.scale(var2.Y().scale, var2.Y().scale, var2.Y().scale);
      TabList.p.f(jx, var2.Y(), var1, var2.Y().bodyRot);
      var1.scale(-1.0F, -1.0F, 1.0F);
      var1.scale(0.9375F, 0.9375F, 0.9375F);
      var1.translate(0.0F, -1.501F, 0.0F);
      var2.L().setupAnim(var2.Y());
      var2.L().renderToBuffer(var1, dw, c<"m">(15024, 4454013399000801687L ^ var3), 0, zo.p.U().getRGB());
      wg.P(
         wg,
         l0.f.G(),
         null,
         null,
         new PoseStack().last().pose(),
         null,
         MapsKt.mapOf(TuplesKt.to(b<"b">(30864, 6802260114172024787L ^ var3), gputextureview)),
         null,
         c<"m">(30786, 1405377652088087405L ^ var3),
         null,
         i2
      );
      var1.popPose();
   }

   private static final boolean F(nv var0) {
      long ix = a ^ 8129036135083L;
      long jx = ix ^ 114231672218997L;
      long k = (ix ^ 63300626577827L) >>> 16;
      int l = (int)((ix ^ 63300626577827L) << 48 >>> 48);
      long i1 = ix ^ 119811961592034L;
      return var0.D(i1, L.f(jx), L.m(k, (char)l));
   }

   private static final boolean a(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 10303769994760L;
      long i2 = l1 ^ 60994854957970L;
      long j2 = l1 ^ 75327630336815L;
      long k2 = l1 ^ 73414745081230L;
      long l2 = l1 ^ 9447605331896L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[24];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/PlayerRender/1.txt>";
      int k1 = 3943 /* encrypted table #0, raw/blobs/PlayerRender/0.txt */;
      char c0 = '(';
      int i3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int l3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l3) {
               case 0:
                  astring[j1++] = s3;
                  if ((i3 += c0) >= k1) {
                     c = astring;
                     d = new String[24];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[14];
                     int jx = 0;
                     String sx = "\u00d8\u00aal\u00a3\u00b9PHFP\u008c\u0085|\u00b0\"E\u00b6\u0089\u008a\u00cbz1UM\u00dc7\u001d\u00e2\u00bd\u00c0\u00ac6\u0011\u0094\u00cfU\u00f5\u0089\u00b6\u00e81\u00e1\u00cad\u0083\u008dV}u\u00b4\u00ab\u00b0\u00a8r\u00de\u00ca\u00ba]U\u008c\u00aeK\u0006\u009e\u00cd:\u00e9\u00b4\u00b6L\u00dan\u0015\u008b\u0086\u0011r\u00fd\u0093\u001d\u0004*\u00d0\u00c3\u009eC\u00bcw\u0087E\u0014g\u00d4\u0089\u009a\u0097\u00d6";
                     int k = "\u00d8\u00aal\u00a3\u00b9PHFP\u008c\u0085|\u00b0\"E\u00b6\u0089\u008a\u00cbz1UM\u00dc7\u001d\u00e2\u00bd\u00c0\u00ac6\u0011\u0094\u00cfU\u00f5\u0089\u00b6\u00e81\u00e1\u00cad\u0083\u008dV}u\u00b4\u00ab\u00b0\u00a8r\u00de\u00ca\u00ba]U\u008c\u00aeK\u0006\u009e\u00cd:\u00e9\u00b4\u00b6L\u00dan\u0015\u008b\u0086\u0011r\u00fd\u0093\u001d\u0004*\u00d0\u00c3\u009eC\u00bcw\u0087E\u0014g\u00d4\u0089\u009a\u0097\u00d6"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l3 = jx++;
                        long j3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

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
                           switch (b2) {
                              case 0:
                                 along1[l3] = k3;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[14];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(PlayerRender.class, b<"b">(1810, 9052400743855924365L ^ l1), b<"b">(14703, 651763751579097847L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          PlayerRender.class, b<"b">(8129, 1387609106015206469L ^ l1), b<"b">(26378, 7506914239412683912L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          PlayerRender.class, b<"b">(25092, 7962049934976532890L ^ l1), b<"b">(29514, 2743845938166321363L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          PlayerRender.class, b<"b">(6131, 7425460794385708156L ^ l1), b<"b">(11635, 7442016944763768569L ^ l1), 0
                                       )
                                    };
                                    X = akproperty;
                                    L = new PlayerRender(l2);
                                    G = SettingFactory.P(
                                       L, b<"b">(30813, 4952723631682477013L ^ l1), p_.DEFAULT, i2, null, null, c<"m">(2602, 21890993267842499L ^ l1), null
                                    );
                                    s = SettingFactory.i(
                                       L,
                                       j2,
                                       b<"b">(15281, 7252069074119039020L ^ l1),
                                       c<"m">(20169, 6233956161750423854L ^ l1),
                                       new IntRange(0, c<"m">(8900, 3891056481703376175L ^ l1)),
                                       null,
                                       null,
                                       c<"m">(3779, 6063900902015703343L ^ l1),
                                       null
                                    );
                                    P = SettingFactory.H(
                                       L,
                                       b<"b">(19822, 2344576750238002927L ^ l1),
                                       0.1F,
                                       RangesKt.rangeTo(-1.0F, 1.0F),
                                       null,
                                       null,
                                       c<"m">(10765, 8978508410069433838L ^ l1),
                                       null,
                                       k2
                                    );
                                    p = SettingFactory.H(
                                       L,
                                       b<"b">(7975, 1122147114377493693L ^ l1),
                                       5.0F,
                                       RangesKt.rangeTo(1.0F, 20.0F),
                                       null,
                                       null,
                                       c<"m">(10765, 8978508410069433838L ^ l1),
                                       null,
                                       k2
                                    );
                                    j = new CopyOnWriteArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00b6\u00b9\u00fc/\u0093q\u0004\u00ae\u00e7\u00a1T\u008c\u009d\u00c7\u00a7\u00eb";
                                 k = "\u00b6\u00b9\u00fc/\u0093q\u0004\u00ae\u00e7\u00a1T\u008c\u009d\u00c7\u00a7\u00eb".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = jx++;
                           j3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label54;
                  }

                  s1 = "<\u0004eIv\u0086\u00bd\u00fe,up\u00c4\u00bb\u00d4[\u001c|\u00ff7\u00e9\u00f0\u00de\u009a\u00da\u0095\u00f6\u00e1\u0019\u0086\u00fa\u00e8c\u0018\u00e8\u00f8\u0001\u00e8\u000e\u0088\u009cgH\u00c3}\u00f7mq\u00ecS\u00cf$\u00bf\u00e4\u0001\u0098\u00b4\u00aa";
                  k1 = "<\u0004eIv\u0086\u00bd\u00fe,up\u00c4\u00bb\u00d4[\u001c|\u00ff7\u00e9\u00f0\u00de\u009a\u00da\u0095\u00f6\u00e1\u0019\u0086\u00fa\u00e8c\u0018\u00e8\u00f8\u0001\u00e8\u000e\u0088\u009cgH\u00c3}\u00f7mq\u00ecS\u00cf$\u00bf\u00e4\u0001\u0098\u00b4\u00aa"
                     .length();
                  c0 = ' ';
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            l3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 16927;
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
            throw new RuntimeException("su/catlean/rl", exception);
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
         throw new RuntimeException("su/catlean/rl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30324;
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
         long jx = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/rl", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/rl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
