package su.catlean.module.misc;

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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Camera;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.render.wg;

public final class BlockSoundFix extends Module {
   @NotNull
   public static final BlockSoundFix r;
   private static float G;
   private static float V;
   private static float B;
   private static float v;
   private static float d;
   private static float j;
   private static float q;
   private static float L;
   private static float h;
   private static int R;
   private static final long a = xf.a(3359501258732820825L, -2194828554511712454L, MethodHandles.lookup().lookupClass()).a(79401312251038L);
   private static final String[] c;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] i;
   private static final Integer[] n;
   private static final Map o;

   private BlockSoundFix(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 33464323605760L;
      super(b<"s">(16692, 3040983528052163344L ^ var1), SubCategories.M(), null, ix, 4, null);
   }

   @Override
   public void D(int var1, int var2) {
      long ix = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      long jx = ix ^ 56552005614913L;
      long k = ix ^ 21248187841041L;
      long l = ix ^ 55376193214489L;
      int[] aint = xm.a<"m">(3428607610112035408L, ix);

      LocalPlayer localplayer;
      label22: {
         try {
            localplayer = lz.B(k).player;
            if (aint != null) {
               break label22;
            }

            if (localplayer == null) {
               return;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 3415532090990788465L, ix);
         }

         R = 0;
         lz.M(jx).playLocalSound(G, V + 0.5, B, SoundEvents.TNT_PRIMED, SoundSource.BLOCKS, 0.2F, 1.0F, false);
         G = (float)lz.l(l).getEyePosition().x;
         V = (float)lz.l(l).getEyePosition().y;
         B = (float)lz.l(l).getEyePosition().z;
         q = (float)lz.l(l).getLookAngle().x;
         L = (float)lz.l(l).getLookAngle().y + 0.42F + (float)lz.l(l).getDeltaMovement().y;
         localplayer = lz.l(l);
      }

      h = (float)localplayer.getLookAngle().z;
   }

   @Flow
   private final void V(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/BlockSoundFix.txt]
   }

   @Flow
   private final void Y(Render3DEvent var1) {
      long ix = a ^ 78977254545131L;
      long jx = ix ^ 31032739648642L;
      long k = ix ^ 128386558493614L;
      long l = ix ^ 35131197636770L;
      Camera camera1 = lz.B(jx).gameRenderer.mainCamera();
      Intrinsics.checkNotNullExpressionValue(camera1, b<"s">(32419, 4043751630069717676L ^ ix));
      Camera camera = camera1;
      float f = sf.q.E(v, G, sf.q.a(k));
      float f1 = sf.q.E(d, V, sf.q.a(k));
      float f2 = sf.q.E(j, B, sf.q.a(k));
      var1.getStack().pushPose();
      var1.getStack().translate(f - camera.position().x, f1 - camera.position().y, f2 - camera.position().z);
      this.h(l, var1.getStack(), 0.0F, 0.0F, 0.0F);
      var1.getStack().popPose();
   }

   public final void h(long var1, @NotNull PoseStack var3, float var4, float var5, float var6) {
      var1 = a ^ var1;
      long ix = var1 ^ 118702808185068L;
      int jx = (int)((var1 ^ 92236931677003L) >>> 32);
      long k = (var1 ^ 92236931677003L) << 32 >>> 32;
      long l = var1 ^ 130143279852870L;
      long i1 = var1 ^ 82942514546370L;
      int[] aint1 = xm.a<"m">(-7502845957245406684L, var1);
      Intrinsics.checkNotNullParameter(var3, b<"s">(14513, 838333837345573471L ^ var1));
      Matrix4f matrix4f1 = var3.last().pose();
      Intrinsics.checkNotNullExpressionValue(matrix4f1, b<"s">(23127, 1694489666225645756L ^ var1));
      Matrix4f matrix4f = matrix4f1;
      int[] aint = aint1;
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, b<"s">(3983, 6869159911997242725L ^ var1));
      wg wgxxxxx = new wg(vertexformat, c<"v">(8221, 8674632760800808663L ^ var1), false, 4, ix, null);
      float f = 0.12F;
      float f1 = 0.5F;
      float f2 = 0.2F;
      int k1 = c<"v">(3194, 3081483135324791473L ^ var1);
      int l1 = 0;

      label39:
      while (true) {
         if (l1 < k1) {
            float f3 = (float)((Math.PI * 2) * l1 / k1);
            float f4 = (float)((Math.PI * 2) * (l1 + 1) / k1);
            float f5 = var4 + (float)Math.cos(f3) * f;
            float f6 = var6 + (float)Math.sin(f3) * f;
            float f7 = var4 + (float)Math.cos(f4) * f;

            int j1;
            do {
               f18 = var6 + (float)Math.sin(f4) * f;
               if (aint != null) {
                  break label39;
               }

               float f8 = f18;
               Color color = Color.DARK_GRAY;
               wg wgx = wgxxxxx.U(matrix4f, f5, jx, var5, f6, k);
               Intrinsics.checkNotNull(color);
               wgx.q(color, i1);
               wgxxxxx.U(matrix4f, f5, jx, var5 + f1, f6, k).q(color, i1);
               wgxxxxx.U(matrix4f, f7, jx, var5 + f1, f8, k).q(color, i1);
               wgxxxxx.U(matrix4f, f7, jx, var5, f8, k).q(color, i1);
               l1++;
               if (aint == null) {
                  continue label39;
               }

               j1 = xm.a<"m">(-7529422126120033895L, var1);
               j1++;
            } while (var1 <= 0L);

            xm.a<"m">(j1, -7532753682720088478L, var1);
         }

         f18 = var5 + f1 / 2 - f2 / 2;
         break;
      }

      float f9 = f18;
      int i2 = 0;

      while (true) {
         if (i2 < k1) {
            float f11 = (float)((Math.PI * 2) * i2 / k1);
            float f13 = (float)((Math.PI * 2) * (i2 + 1) / k1);
            float f14 = var4 + (float)Math.cos(f11) * (f + 0.01F);
            float f15 = var6 + (float)Math.sin(f11) * (f + 0.01F);
            float f16 = var4 + (float)Math.cos(f13) * (f + 0.01F);
            f19 = var6 + (float)Math.sin(f13) * (f + 0.01F);
            if (aint != null) {
               break;
            }

            float f17 = f19;
            wg wgx = wgxxxxx.U(matrix4f, f14, jx, f9, f15, k);
            Color color1 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"s">(5424, 5565332576141338591L ^ var1));
            wgx.q(color1, i1);
            wg wgxx = wgxxxxx.U(matrix4f, f14, jx, f9 + f2, f15, k);
            Color color2 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"s">(24173, 7354357051079404673L ^ var1));
            wgxx.q(color2, i1);
            wg wgxxx = wgxxxxx.U(matrix4f, f16, jx, f9 + f2, f17, k);
            Color color3 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"s">(24173, 7354357051079404673L ^ var1));
            wgxxx.q(color3, i1);
            wg wgxxxx = wgxxxxx.U(matrix4f, f16, jx, f9, f17, k);
            Color color4 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"s">(24173, 7354357051079404673L ^ var1));
            wgxxxx.q(color4, i1);
            i2++;
            if (aint == null) {
               continue;
            }
         }

         f19 = 0.06F;
         break;
      }

      float f10 = f19;
      float f12 = 0.03F;
      wg wgx = wgxxxxx.U(matrix4f, var4 - f12, jx, var5 + f1 + f10, var6 - f12, k);
      Color color5 = Color.BLACK;
      Intrinsics.checkNotNullExpressionValue(Color.BLACK, b<"s">(26483, 4494883454370190737L ^ var1));
      wgx.q(color5, i1);
      wg wgxx = wgxxxxx.U(matrix4f, var4 - f12, jx, var5 + f1, var6 - f12, k);
      Color color6 = Color.BLACK;
      Intrinsics.checkNotNullExpressionValue(Color.BLACK, b<"s">(19889, 7228511129772605272L ^ var1));
      wgxx.q(color6, i1);
      wg wgxxx = wgxxxxx.U(matrix4f, var4 + f12, jx, var5 + f1, var6 + f12, k);
      Color color7 = Color.BLACK;
      Intrinsics.checkNotNullExpressionValue(Color.BLACK, b<"s">(19889, 7228511129772605272L ^ var1));
      wgxxx.q(color7, i1);
      wg wgxxxx = wgxxxxx.U(matrix4f, var4 + f12, jx, var5 + f1 + f10, var6 + f12, k);
      Color color8 = Color.BLACK;
      Intrinsics.checkNotNullExpressionValue(Color.BLACK, b<"s">(19889, 7228511129772605272L ^ var1));
      wgxxxx.q(color8, i1);
      wg.P(wgxxxxx, l0.f.k(), null, null, var3.last().pose(), null, null, null, c<"v">(14780, 4357525933129996158L ^ var1), null, l);
   }

   static {
      long l1 = a ^ 76074512974791L;
      long i2 = l1 ^ 12149706827079L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int j1 = 0;
      String s1 = "\u00c8_\u00ab\u000e9\u0018\u00c6\u00cf\u00ca\u00f8\u00c1\u001ei\u00ebr\u00b6eUf\u00ff\u0016c\u00fa!\u0018\u00cd\u00fc@\u00c02\u00e6\u00fe\u00df9O!\u008c\u008a\u0084\u00acS\u00e6\u00a3OW#\u00a5@~\u0018\u00d9\u00f4\u008bJ\u00aa\u001e\u00af\u00a6\u009b\u00be]@H\u00d4-\u0007\u00ca\u0093d\u0082)\u009b/$\u0010\u0086\u008a'\u0099\u00a7r\u00c2\u00d4\u00e4\u008c\t\u001e \r\u00ac\u00e8\u0018\u0015WpX\u0081)\u00b1\u00cd\u00e5\u00bd&G\u008a^\u00e4S\u00d7\u00a2a\u009d\u009ci(\u00fc\u0010\u00a6\u00d7Z7\u00de;\u00f2\u00f0\\\u00d2lS%\u00a1.|\u0010Z\\\u00f3h\u00a1\u00a4^Lg\b\u00e1\u00a8],%}";
      int k1 = "\u00c8_\u00ab\u000e9\u0018\u00c6\u00cf\u00ca\u00f8\u00c1\u001ei\u00ebr\u00b6eUf\u00ff\u0016c\u00fa!\u0018\u00cd\u00fc@\u00c02\u00e6\u00fe\u00df9O!\u008c\u008a\u0084\u00acS\u00e6\u00a3OW#\u00a5@~\u0018\u00d9\u00f4\u008bJ\u00aa\u001e\u00af\u00a6\u009b\u00be]@H\u00d4-\u0007\u00ca\u0093d\u0082)\u009b/$\u0010\u0086\u008a'\u0099\u00a7r\u00c2\u00d4\u00e4\u008c\t\u001e \r\u00ac\u00e8\u0018\u0015WpX\u0081)\u00b1\u00cd\u00e5\u00bd&G\u008a^\u00e4S\u00d7\u00a2a\u009d\u009ci(\u00fc\u0010\u00a6\u00d7Z7\u00de;\u00f2\u00f0\\\u00d2lS%\u00a1.|\u0010Z\\\u00f3h\u00a1\u00a4^Lg\b\u00e1\u00a8],%}"
         .length();
      char c0 = 24;
      int j2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     c = astring;
                     e = new String[9];
                     o = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[12];
                     int jx = 0;
                     String s = "\u00c7\u00f6\u00a0\u0086\u00be!m\u0000\u00f2K\u0098\u00fc-0\u0080\u00adj!\u0092\u00bf`\u0087\u0019\u00c2\u0011\u00bb\u00fcv\n\u008ev\t\u00e7\u00e2|*\u0012xO\f-\u0093/L\u00faE$<B\u00c7_\u00ffLl\u00cf\u0084\u0004\u00fc\u00864\u00ae\u00de\u00d1\u00d5\u00d3\u0094\u00ea\u00887\u00ef\u00a3R7\n\u009bu\u00af\u00a1U6";
                     int k = "\u00c7\u00f6\u00a0\u0086\u00be!m\u0000\u00f2K\u0098\u00fc-0\u0080\u00adj!\u0092\u00bf`\u0087\u0019\u00c2\u0011\u00bb\u00fcv\n\u008ev\t\u00e7\u00e2|*\u0012xO\f-\u0093/L\u00faE$<B\u00c7_\u00ffLl\u00cf\u0084\u0004\u00fc\u00864\u00ae\u00de\u00d1\u00d5\u00d3\u0094\u00ea\u00887\u00ef\u00a3R7\n\u009bu\u00af\u00a1U6"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i3 = jx++;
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
                                    i = along;
                                    n = new Integer[12];
                                    r = new BlockSoundFix(i2);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "Q\u008a\u00c5\u00f2\u00e0\u00a8\u0095\u000by\u0002\u00b8R$\u00c3\u00b7\u0016";
                                 k = "Q\u008a\u00c5\u00f2\u00e0\u00a8\u0095\u000by\u0002\u00b8R$\u00c3\u00b7\u0016".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = jx++;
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

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label54;
                  }

                  s1 = "\u00b0$\u00f7\u00b4+\u00b1\n\u00fc\u00d7\u0097\u00a8\u00e86h\u00a6=\u00d8\u00eaYz\u00b7\u00ea\u00c2A\u0019JN\u00e1y\u00c8\u00e0\u00e7\u0010\u00d3\u008c\u00b9\u001apu\u00f2\u00a3)7\u00b1\u0018S\u008e;\u00d8";
                  k1 = "\u00b0$\u00f7\u00b4+\u00b1\n\u00fc\u00d7\u0097\u00a8\u00e86h\u00a6=\u00d8\u00eaYz\u00b7\u00ea\u00c2A\u0019JN\u00e1y\u00c8\u00e0\u00e7\u0010\u00d3\u008c\u00b9\u001apu\u00f2\u00a3)7\u00b1\u0018S\u008e;\u00d8"
                     .length();
                  c0 = ' ';
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            i3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25763;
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
            throw new RuntimeException("su/catlean/rh", exception);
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
         throw new RuntimeException("su/catlean/rh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14464;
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
         long jx = i[ix];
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
            throw new RuntimeException("su/catlean/rh", exception);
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
         throw new RuntimeException("su/catlean/rh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
