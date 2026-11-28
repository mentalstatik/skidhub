package su.catlean.module.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.EquipArmEvent;
import su.catlean.event.events.render.SwingArmEvent;
import su.catlean.event.events.render.SwingDurationEvent;
import su.catlean.module.Module;

public final class SwingModifier extends Module {
   @NotNull
   public static final SwingModifier w;
   static final KProperty[] M;
   @NotNull
   private static final EnumSetting F;
   @NotNull
   private static final IntSetting t;
   private static float p;
   private static final long a = xf.a(-130558387253888880L, 29625490544771607L, MethodHandles.lookup().lookupClass()).a(243454318092138L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private SwingModifier(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 112903411822918L;
      super(b<"l">(26136, 4450899671009807762L ^ ix), SubCategories.M(), null, j, 4, null);
   }

   private final fi f(int var1, short var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 51971719530766L;
      return (fi)F.p(this, j, M[0]);
   }

   private final void N(fi var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 86358085260696L;
      F.E(this, ix, M[0], var1);
   }

   private final int w(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 15285279408854L;
      return ((Number)t.p(this, ix, M[1])).intValue();
   }

   private final void s(int var1, short var2, int var3, int var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long j = ix ^ 104187490359601L;
      t.E(this, j, M[1], var3);
   }

   @Flow
   private final void w(SwingDurationEvent var1) {
      long ix = a ^ 97934255012182L;
      long j = ix ^ 21269767481956L;
      var1.setValue(this.w(j));
      var1.cancel();
   }

   @Flow
   private final void O(EquipArmEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SwingModifier.txt]
   }

   @Flow
   private final void E(SwingArmEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SwingModifier.txt]
   }

   private final void A(PoseStack var1, long var2, HumanoidArm var4, float var5) {
      var2 = a ^ var2;

      byte b1;
      label17: {
         try {
            if (var4 == HumanoidArm.RIGHT) {
               b1 = 1;
               break label17;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -5950347912972462546L, var2);
         }

         b1 = -1;
      }

      byte b0 = b1;
      float f = (float)Math.sin(var5 * var5 * (float) Math.PI);
      var1.mulPose((Quaternionfc)Axis.YP.rotationDegrees(b0 * (45.0F + f * -20.0F)));
      float f1 = (float)Math.sin(Mth.sqrt(var5) * (float) Math.PI);
      var1.mulPose((Quaternionfc)Axis.ZP.rotationDegrees(b0 * f1 * -20.0F));
      var1.mulPose((Quaternionfc)Axis.XP.rotationDegrees(f1 * -80.0F));
      var1.mulPose((Quaternionfc)Axis.YP.rotationDegrees(b0 * -45.0F));
   }

   private final void R(char var1, char var2, PoseStack var3, HumanoidArm var4, float var5, int var6) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var6 << 32 >>> 32) ^ a;

      PoseStack posestack;
      byte b0;
      label17: {
         try {
            posestack = var3;
            if (var4 == HumanoidArm.RIGHT) {
               b0 = 1;
               break label17;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 9199012138423141611L, ix);
         }

         b0 = -1;
      }

      posestack.translate(b0 * 0.56F, -0.52F + var5 * -0.6F, -0.72F);
   }

   static {
      long l1 = a ^ 54074982573691L;
      long j4 = l1 ^ 8599100847293L;
      int i2 = (int)((l1 ^ 8599100847293L) >>> 32);
      int j2 = (int)((l1 ^ 8599100847293L) << 32 >>> 48);
      int k2 = (int)(j4 << 48 >>> 48);
      long l2 = l1 ^ 83451384272339L;
      long i3 = l1 ^ 61701065131374L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j1 = 0;
      String s1 = "\b\u0090\u00df*\u00b3u\u00d8\u009e\u00a9;\u00e7\u00e6-\u00d6\u00ae{(\u0011L\u008e\u00e3\u00bb\u009d\u0004j\u00844*\u00b1\u00c2\u00fc~\u00ea\u00b8\u009e\u00e5\u00de\u00a6=\u00bd\u00cd\u00ac\u00ba\u00df\u00bf9\u00b6\u00bd\u00e4t&[&\u00ec\u00a9\u00fd\u00be\u0010)_\u00a5\u00f7\u001c\u0081\u00a99\u00c7\u001fO\u00b1`\u0086.\u00bd\u0010\u00d9J\u0018\u00deO\u00d9)\u00d9\u0012-\u0011kr\u009b\u00e6:\u0010~\u00e2`\u00c3\u00c2\u0015\u00c3;\u0006\u0094\u00ad\u00a1\u000f;\u00e4\u0016";
      int k1 = "\b\u0090\u00df*\u00b3u\u00d8\u009e\u00a9;\u00e7\u00e6-\u00d6\u00ae{(\u0011L\u008e\u00e3\u00bb\u009d\u0004j\u00844*\u00b1\u00c2\u00fc~\u00ea\u00b8\u009e\u00e5\u00de\u00a6=\u00bd\u00cd\u00ac\u00ba\u00df\u00bf9\u00b6\u00bd\u00e4t&[&\u00ec\u00a9\u00fd\u00be\u0010)_\u00a5\u00f7\u001c\u0081\u00a99\u00c7\u001fO\u00b1`\u0086.\u00bd\u0010\u00d9J\u0018\u00deO\u00d9)\u00d9\u0012-\u0011kr\u009b\u00e6:\u0010~\u00e2`\u00c3\u00c2\u0015\u00c3;\u0006\u0094\u00ad\u00a1\u000f;\u00e4\u0016"
         .length();
      char c0 = 16;
      int j3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     c = astring;
                     d = new String[7];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int j = 0;
                     String s = "\u00015\u0081\\\u009c\u00c7\u00de\u0097b\u00ba\u00abm\u0013uR\u00fb\u008c\u00c4\u00c13i\u00c2\u000f\u00e3";
                     int k = "\u00015\u0081\\\u009c\u00c7\u00de\u0097b\u00ba\u00abm\u0013uR\u00fb\u008c\u00c4\u00c13i\u00c2\u000f\u00e3".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int k3 = j++;
                        long l3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = l3;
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
                           long i4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[k3] = i4;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[5];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          SwingModifier.class, b<"l">(8700, 8538896943226265440L ^ l1), b<"l">(1302, 6521045349703498632L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          SwingModifier.class, b<"l">(28816, 3087155537700933128L ^ l1), b<"l">(27413, 3353979813190555016L ^ l1), 0
                                       )
                                    };
                                    M = akproperty;
                                    w = new SwingModifier(i2, j2, k2);
                                    F = SettingFactory.P(
                                       w, b<"l">(25205, 9006951112431852783L ^ l1), fi.Default, l2, null, null, c<"j">(30434, 6449088824689350827L ^ l1), null
                                    );
                                    t = SettingFactory.i(
                                       w,
                                       i3,
                                       b<"l">(4083, 995415299023024488L ^ l1),
                                       c<"j">(14774, 321549939293001725L ^ l1),
                                       new IntRange(0, c<"j">(23201, 2141305210395686121L ^ l1)),
                                       null,
                                       null,
                                       c<"j">(32352, 7907802744512204845L ^ l1),
                                       null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = i4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00c6}\bL\u0096t\u0007m\u00a6\u00ab\u00c3y\u0094\u00a1\u00af\u00b4";
                                 k = "\u00c6}\bL\u0096t\u0007m\u00a6\u00ab\u00c3y\u0094\u00a1\u00af\u00b4".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = j++;
                           l3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label54;
                  }

                  s1 = "\u0090\u009at\u001c\u00efP\r&\u00f2\u00ea\r\u00bek\u000bH\u000e\u00c1\u0087\u00f54^\u0093\u00c8\u0003\u001b|\u0095\u0007\u00e7L\u00ed\u00aa8\u00c1\u00a57\u00f6\u00cb\u0088\u00a6\u00fa_\u00e1\u00ab,\u00c7\u0007\u00e6\u0083\u00d3\u00ad\u00cd\"\u00d9{s\u00ea\u008f\u0010Rv\u00ea\u00832\u00fd\u00e1\u00ce\u00e3\u008c\u0006\u0091\u00dek\u00e2\u00a0\u0005\u0098x\u0016\n\u0004-\u00c4bgk\u00a1\u000e\\";
                  k1 = "\u0090\u009at\u001c\u00efP\r&\u00f2\u00ea\r\u00bek\u000bH\u000e\u00c1\u0087\u00f54^\u0093\u00c8\u0003\u001b|\u0095\u0007\u00e7L\u00ed\u00aa8\u00c1\u00a57\u00f6\u00cb\u0088\u00a6\u00fa_\u00e1\u00ab,\u00c7\u0007\u00e6\u0083\u00d3\u00ad\u00cd\"\u00d9{s\u00ea\u008f\u0010Rv\u00ea\u00832\u00fd\u00e1\u00ce\u00e3\u008c\u0006\u0091\u00dek\u00e2\u00a0\u0005\u0098x\u0016\n\u0004-\u00c4bgk\u00a1\u000e\\"
                     .length();
                  c0 = ' ';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31053;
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
            throw new RuntimeException("su/catlean/rc", exception);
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
         throw new RuntimeException("su/catlean/rc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27036;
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
            throw new RuntimeException("su/catlean/rc", exception);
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
         throw new RuntimeException("su/catlean/rc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
