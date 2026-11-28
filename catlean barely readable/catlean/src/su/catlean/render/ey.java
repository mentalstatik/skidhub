package su.catlean.render;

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
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import su.catlean.net.su;

public final class ey extends ed {
   @NotNull
   public static final ey k;
   @Nullable
   private static BlockPos F;
   private static boolean U;
   private static final long b = xf.a(-4727298701587128969L, -7240397171844247048L, MethodHandles.lookup().lookupClass()).a(116937736357263L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);

   private ey(long var1) {
      var1 = b ^ var1;
      long i = var1 ^ 46186695531759L;
      super(i, b<"l">(26309, 4970112925458872027L ^ var1));
   }

   @Nullable
   public final BlockPos N() {
      return F;
   }

   public final void g(@Nullable BlockPos var1) {
      F = var1;
   }

   public final boolean A() {
      return U;
   }

   public final void w(boolean var1) {
      U = var1;
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor var1, long var2) {
      long i = var2 ^ 140039258183302L;
      long j = var2 ^ 60121464218530L;
      long kx = var2 ^ 126405573323484L;
      long l = var2 ^ 129622030256976L;
      long i1 = var2 ^ 97866374175222L;
      Intrinsics.checkNotNullParameter(var1, b<"l">(18960, 2103413362446164750L ^ var2));
      float fx = 50.0F;

      try {
         if (F == null) {
            return;
         }
      } catch (NumberFormatException numberformatexception1) {
         throw xm.a<"m">(numberformatexception1, -3125957564918710369L, var2);
      }

      double d0 = sf.q.Y(lz.l(j).xo, lz.l(j).getX(), sf.q.a(i));
      double d1 = sf.q.Y(lz.l(j).zo, lz.l(j).getZ(), sf.q.a(i));
      BlockPos blockpos = F;
      Intrinsics.checkNotNull(F);
      float f1 = blockpos.getX() + 0.5F;
      blockpos = F;
      Intrinsics.checkNotNull(F);
      float f2 = blockpos.getZ() + 0.5F;
      float f3 = ((float)d0 - f1 + 0.2F) * fx;
      float f4 = ((float)d1 - f2 + 0.2F) * fx;
      var1.pose().pushMatrix();
      var1.pose().rotateAbout((float)Math.toRadians(-lz.l(j).getYRot() + 180.0), this.a(i1) + fx * 0.5F, this.T(l) + fx * 0.5F);
      float f5 = this.a(i1) + f3;
      float f6 = this.T(l) + f4;

      label22: {
         try {
            if (!U) {
               color1 = zo.p.k();
               break label22;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -3125957564918710369L, var2);
         }

         color1 = Color.RED;
      }

      Color color = color1;
      sf.q.e(var1.pose(), this.a(i1), this.T(l), kx, fx, fx, zo.p.k());
      sf sf = sf.q;
      Matrix3x2fStack matrix3x2fstack = var1.pose();
      float f7 = fx * 0.6F;
      float f8 = fx * 0.6F;
      Intrinsics.checkNotNull(color);
      sf.e(matrix3x2fstack, f5, f6, kx, f7, f8, color);
      var1.pose().popMatrix();
      this.B(fx, fx);
   }

   @Override
   public void D(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ey.txt]
   }

   static {
      long l = b ^ 10276426444193L;
      long i1 = l ^ 28878341521699L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "\u008bf\u00b92\u00c9\u001a\u00e2\u00e7\u0005\u00f3\u008c:\u00f2B\u00e8\u00c3 \u00ed-!V\\\u00adu$M/\u00e5\u00b5\u00d8\u00ecW\u0082\u00b9\u00d4&u)t\u0015\u00bb\u0018\u0000\u009f\u00b8M\u0001+r(\u00ba\u00e6(\u0087\u0006e\u00f9\"1\u00a6/\u00de\u00df;\u00aa1\u0080d\u0094\r\u00dc*\u00af\u00aa\u0099\u0010o\u00b5ND\u00f8\u001e!o\u00db\u0081\u0098.\u00ac\u0089";
      int kx = "\u008bf\u00b92\u00c9\u001a\u00e2\u00e7\u0005\u00f3\u008c:\u00f2B\u00e8\u00c3 \u00ed-!V\\\u00adu$M/\u00e5\u00b5\u00d8\u00ecW\u0082\u00b9\u00d4&u)t\u0015\u00bb\u0018\u0000\u009f\u00b8M\u0001+r(\u00ba\u00e6(\u0087\u0006e\u00f9\"1\u00a6/\u00de\u00df;\u00aa1\u0080d\u0094\r\u00dc*\u00af\u00aa\u0099\u0010o\u00b5ND\u00f8\u001e!o\u00db\u0081\u0098.\u00ac\u0089"
         .length();
      char c0 = 16;
      int j1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++j1, j1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((j1 += c0) >= kx) {
                     d = astring;
                     f = new String[5];
                     k = new ey(i1);
                     return;
                  }

                  c0 = s.charAt(j1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((j1 += c0) < kx) {
                     c0 = s.charAt(j1);
                     continue label27;
                  }

                  s = "Ve9\u009b\"~\bc\"\u00ffx\u000f&r;h\u00d7\u0004?\u007fDh\u00ee\u008f+\u0086\u0086\u00d5q\u00b3\u001eR\u0018x\u00bfo\u00f1\u00cd\u00d6\u001b\u00dc\u008f\u00f3Q\u00ca\u00eei\u00a7\u00c1\u00ed\u008dmK\u0007\u00fd[0";
                  kx = "Ve9\u009b\"~\bc\"\u00ffx\u000f&r;h\u00d7\u0004?\u007fDh\u00ee\u008f+\u0086\u0086\u00d5q\u00b3\u001eR\u0018x\u00bfo\u00f1\u00cd\u00d6\u001b\u00dc\u008f\u00f3Q\u00ca\u00eei\u00a7\u00c1\u00ed\u008dmK\u0007\u00fd[0"
                     .length();
                  c0 = ' ';
                  j1 = -1;
            }

            s1 = s.substring(++j1, j1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 31896;
      if (f[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ey", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[i].getBytes("ISO-8859-1");
         f[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(i, j);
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
         throw new RuntimeException("su/catlean/ey" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
