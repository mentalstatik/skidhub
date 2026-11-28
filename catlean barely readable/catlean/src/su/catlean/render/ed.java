package su.catlean.render;

import java.awt.Color;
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
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.lwjgl.glfw.GLFW;
import su.catlean.event.events.client.InputEvent;
import su.catlean.game.z;
import su.catlean.model._u;
import su.catlean.model.types.fh;
import su.catlean.model.zm;
import su.catlean.net.su;
import su.catlean.setting.i4;

public abstract class ed implements fh, cj {
   static final KProperty[] N;
   @NotNull
   private final String V;
   @NotNull
   private final List s;
   @NotNull
   private final List x;
   @NotNull
   private final z T;
   @NotNull
   private final BoolSetting v;
   @NotNull
   private final Vector2Setting B;
   @NotNull
   private z Q;
   private boolean c;
   private float K;
   private float Y;
   private float D;
   private float C;
   private boolean a;
   private float e;
   private float n;
   @NotNull
   private final String P;
   private static boolean u;
   private static final long I = xf.a(-7458098709708051586L, 5368695583134435884L, MethodHandles.lookup().lookupClass()).a(273110752950828L);
   private static final String[] J;
   private static final String[] ab;
   private static final Map bb = new HashMap(13);
   private static final long[] cb;
   private static final Integer[] db;
   private static final Map eb;

   public ed(long var1, @NotNull String var3) {
      var1 = I ^ var1;
      long i = var1 ^ 97299405235299L;
      long j = var1 ^ 106745714157865L;
      long k = var1 ^ 70108039326279L;
      Intrinsics.checkNotNullParameter(var3, a<"z">(19626, 8131363452446206718L ^ var1));
      super();
      this.V = var3;
      this.s = new ArrayList();
      this.x = new ArrayList();
      this.T = new z(a<"z">(31900, 4221215522342329055L ^ var1), i, c<"o">(21625, 4254172115605995781L ^ var1), c<"o">(17025, 4117954331739838456L ^ var1));
      this.v = SettingFactory.r(this, a<"z">(6983, 5367589728170851597L ^ var1), false, null, null, c<"o">(17025, 4117954331739838456L ^ var1), k, null);
      this.B = SettingFactory.i(this, a<"z">(29108, 764390293024593904L ^ var1), new i4(0.5F, 0.5F), j, null, null, c<"o">(17025, 4117954331739838456L ^ var1), null);
      this.Q = new z(this.V, i, c<"o">(23610, 7170612505132714312L ^ var1), c<"o">(13367, 4123921269656559939L ^ var1));
      StringBuilder stringbuilder = new StringBuilder();
      StringBuilder stringbuilder1 = stringbuilder;
      boolean flag = false;
      CharSequence charsequence1 = this.V;
      String[] astring = new String[]{"-"};
      Iterable iterable = StringsKt.split$default(charsequence1, astring, false, 0, c<"o">(94, 5889376654295700774L ^ var1), null);
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            String sx = (String)object;
            boolean flag2 = false;
            if (var1 < 0L) {
               break;
            }

            StringBuilder stringbuilder3 = stringbuilder1;
            String s1 = sx;

            int l;
            label35: {
               try {
                  l = s1.length();
                  if (var1 < 0L) {
                     break label35;
                  }

                  if (l > 0) {
                     l = 1;
                     break label35;
                  }
               } catch (UnsupportedOperationException unsupportedoperationexception) {
                  throw xm.a<"m">(unsupportedoperationexception, 4987418475676760256L, var1);
               }

               l = 0;
            }

            String s4;
            if (l != 0) {
               StringBuilder stringbuilder4 = new StringBuilder();
               char c0 = sx.charAt(0);
               StringBuilder stringbuilder2 = stringbuilder4;
               byte b0 = 0;
               String s2 = String.valueOf(c0);
               Intrinsics.checkNotNull(s2, a<"z">(2746, 3281687907059674336L ^ var1));
               String s3 = s2.toUpperCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(s3, a<"z">(16856, 8652618269068715911L ^ var1));
               CharSequence charsequence = s3;
               stringbuilder3 = stringbuilder1;
               StringBuilder stringbuilder5 = stringbuilder2.append((Object)charsequence);
               b0 = 1;
               String s5 = sx.substring(b0);
               Intrinsics.checkNotNullExpressionValue(s5, a<"z">(8763, 6552574109397582947L ^ var1));
               s4 = stringbuilder5.append(s5).toString();
            } else {
               s4 = sx;
            }

            stringbuilder3.append(s4);
            stringbuilder1.append((char)c<"o">(8014, 5461057435043826224L ^ var1));
            StringsKt.trim(stringbuilder1);
            if (var1 > 0L) {
               continue;
            }
         }

         this.P = stringbuilder.toString();
         break;
      }
   }

   @NotNull
   public final String U() {
      return this.V;
   }

   @NotNull
   @Override
   public List o() {
      return this.s;
   }

   @NotNull
   @Override
   public List e() {
      return this.x;
   }

   public final boolean t(int var1, short var2, char var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ I;
      long j = i ^ 60198148794260L;
      return (Boolean)this.v.p(this, j, N[0]);
   }

   public final void h(boolean var1, long var2) {
      var2 = I ^ var2;
      long i = var2 ^ 114041411762480L;
      this.v.E(this, i, N[0], var1);
   }

   @NotNull
   public final i4 r(long var1) {
      var1 = I ^ var1;
      long i = var1 ^ 1534922651004L;
      return (i4)this.B.p(this, i, N[1]);
   }

   public final void D(long var1, @NotNull i4 var3) {
      var1 = I ^ var1;
      long i = var1 ^ 54414961067091L;
      Intrinsics.checkNotNullParameter(var3, a<"z">(1292, 5582620268043138908L ^ var1));
      this.B.E(this, i, N[1], var3);
   }

   @NotNull
   public final z y() {
      return this.Q;
   }

   public final float b() {
      return this.e;
   }

   public final void k(float var1) {
      this.e = var1;
   }

   public final float d() {
      return this.n;
   }

   public final void p(float var1) {
      this.n = var1;
   }

   @NotNull
   public final String i() {
      return this.P;
   }

   @Override
   public void W(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ed.txt]
   }

   @Override
   public void z(long var1) {
      long i = var1 ^ 138554625285911L;
      this.h(true, i);
   }

   @Override
   public void p(long var1) {
      long i = var1 ^ 42497969904533L;
      this.h(false, i);
   }

   public abstract void x(@NotNull GuiGraphicsExtractor var1, long var2);

   public void k(@NotNull GuiGraphicsExtractor var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, a<"z">(1062, 8359069803309218809L ^ var2));
   }

   public void D(long var1) {
   }

   public final void Z(long param1, @NotNull GuiGraphicsExtractor param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ed.txt]
   }

   public final void U(@NotNull GuiGraphicsExtractor param1, long param2, @NotNull String param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ed.txt]
   }

   public final void W(@NotNull GuiGraphicsExtractor var1, @NotNull String var2, float var3, long var4, boolean var6) {
      var4 = I ^ var4;
      long i = var4 ^ 11319590763342L;
      long j = var4 ^ 126616437613414L;
      long k = var4 ^ 94250365054437L;
      long i3 = var4 ^ 70920242019733L;
      int l = (int)((var4 ^ 70920242019733L) >>> 48);
      int i1 = (int)((var4 ^ 70920242019733L) << 16 >>> 48);
      int j1 = (int)(i3 << 32 >>> 32);
      long k1 = var4 ^ 122593631125276L;
      long l1 = var4 ^ 28846809357276L;
      long i2 = var4 ^ 102377627386102L;
      long j2 = var4 ^ 125331834622544L;
      Intrinsics.checkNotNullParameter(var1, a<"z">(1062, 8359057176232769660L ^ var4));
      Intrinsics.checkNotNullParameter(var2, a<"z">(4825, 72702098343407238L ^ var4));
      float f = s6.i(l1).z(var2, k);
      int l2 = xm.a<"m">(6884652035134805055L, var4);
      float f1 = f + 24.0F;
      byte b0 = (byte)l2;

      label27: {
         try {
            f3 = this.a(j2);
            if (var6) {
               f4 = this.n - f1;
               break label27;
            }
         } catch (UnsupportedOperationException unsupportedoperationexception) {
            throw xm.a<"m">(unsupportedoperationexception, 6859744032518234820L, var4);
         }

         f4 = 0.0F;
      }

      float f2 = f3 + f4;
      var1.pose().pushMatrix();
      var1.pose().translate(f2 + f1 / 2.0F, this.T(i2) + 8.0F);
      var1.pose().scale(RangesKt.coerceIn(var3, RangesKt.rangeTo(0.0F, 2.0F)).floatValue(), RangesKt.coerceIn(var3, RangesKt.rangeTo(0.0F, 2.0F)).floatValue());
      var1.pose().translate(-(f2 + f1 / 2.0F), -(this.T(i2) + 8.0F));
      Matrix3x2fStack matrix3x2fstack = var1.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack, a<"z">(9532, 4949583301229287793L ^ var4));
      Q(this, matrix3x2fstack, f2, this.T(i2), f1, 16.0F, j, 0.0F, false, c<"o">(4600, 2794952490692550295L ^ var4), null);
      z z = this.Q;
      Matrix3x2fStack matrix3x2fstack2 = var1.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack2, a<"z">(9532, 4949583301229287793L ^ var4));
      U(this, z, matrix3x2fstack2, (short)l, (short)i1, f2 + 2.0F, this.T(i2) + 1.5F, 10.0F, 10.0F, 0.0F, c<"o">(18312, 3656846896161048822L ^ var4), j1, null);
      Matrix3x2fStack matrix3x2fstack1 = var1.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack1, a<"z">(9532, 4949583301229287793L ^ var4));
      x(this, matrix3x2fstack1, k1, f2 + c<"o">(30660, 3146019527039973545L ^ var4), this.T(i2) + 4.0F, 0.0F, c<"o">(17980, 4840409417722186064L ^ var4), null);
      this.v(var1, var2, i, f2 + 18.0F, this.T(i2) + 2.0F, zo.p.k());
      var1.pose().popMatrix();
      l2 = b0;
      if (var4 > 0L) {
         if (b0 == 0) {
            return;
         }

         l2 = xm.a<"m">(6911731690288835056L, var4);
      }

      int k2 = l2;
      xm.a<"m">(++k2, 6854251367585535499L, var4);
   }

   public void t(int param1, @NotNull InputEvent.Action param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ed.txt]
   }

   protected final void V(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ed.txt]
   }

   public final float a(long var1) {
      var1 = I ^ var1;
      long i = var1 ^ 24400744147176L;
      long j = var1 ^ 113529210646456L;
      return this.r(i).x() * this.O(j);
   }

   public final float T(long var1) {
      var1 = I ^ var1;
      long i = var1 ^ 64667389639246L;
      long j = var1 ^ 67285629733245L;
      return this.r(i).y() * this.Q(j);
   }

   protected final float G() {
      return yu.s.x();
   }

   protected final float E() {
      return yu.s.z();
   }

   protected final boolean H(int param1, int param2, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ed.txt]
   }

   protected final void j(long var1) {
      var1 = I ^ var1;
      long i = var1 ^ 69047293307332L;

      int k;
      label17: {
         try {
            if (yu.s.b() != null) {
               k = c<"o">(3423, 1116051990743261689L ^ var1);
               break label17;
            }
         } catch (UnsupportedOperationException unsupportedoperationexception) {
            throw xm.a<"m">(unsupportedoperationexception, -217662306697199348L, var1);
         }

         k = c<"o">(964, 7708812978948779895L ^ var1);
      }

      int j = k;
      GLFW.glfwSetCursor(lz.B(i).getWindow().handle(), GLFW.glfwCreateStandardCursor(j));
   }

   protected final void B(float var1, float var2) {
      this.n = var1;
      this.e = var2;
   }

   protected final int Q(long var1) {
      var1 = I ^ var1;
      long i = var1 ^ 104941913457543L;
      return lz.B(i).getWindow().getGuiScaledHeight();
   }

   protected final int O(long var1) {
      var1 = I ^ var1;
      long i = var1 ^ 46055946565604L;
      return lz.B(i).getWindow().getGuiScaledWidth();
   }

   protected final boolean r(float var1, float var2, long var3) {
      var3 = I ^ var3;
      boolean flag = xm.a<"m">(-537795276725095619L, var3);

      try {
         float f;
         int i = (f = Math.abs(var1 - var2) - 2.0F) == 0.0F ? 0 : (f < 0.0F ? -1 : 1);
         if (flag) {
            return (boolean)i;
         }

         if (i < 0) {
            return (boolean)1;
         }
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw xm.a<"m">(unsupportedoperationexception, -562712057987643962L, var3);
      }

      return (boolean)0;
   }

   protected final void l(
      short param1, @NotNull Matrix3x2fStack param2, float param3, float param4, float param5, long param6, float param8, float param9, boolean param10
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ed.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ed.txt]
   public static void Q(
      ed var0, Matrix3x2fStack var1, float var2, float var3, float var4, float var5, long var6, float var8, boolean var9, int var10, Object var11
   ) {
      var6 = I ^ var6;
      int i = (int)((var6 ^ 73676729901196L) >>> 48);
      long j = (var6 ^ 73676729901196L) << 16 >>> 16;
      boolean flag = xm.a<"m">(5234365618380882704L, var6);

      try {
         if (var11 != null) {
            throw new UnsupportedOperationException(a<"z">(815, 1844223207195519043L ^ var6));
         }
      } catch (UnsupportedOperationException unsupportedoperationexception1) {
         throw xm.a<"m">(unsupportedoperationexception1, 5196509221375964651L, var6);
      }

      int k;
      boolean flag1;
      label52: {
         label51: {
            label50: {
               try {
                  k = var10 & c<"o">(17047, 4508975934058060481L ^ var6);
                  flag1 = flag;
                  if (var6 <= 0L) {
                     break label52;
                  }

                  if (flag) {
                     break label51;
                  }

                  if (k == 0) {
                     break label50;
                  }
               } catch (UnsupportedOperationException unsupportedoperationexception3) {
                  throw xm.a<"m">(unsupportedoperationexception3, 5196509221375964651L, var6);
               }

               var8 = 1.0F;
            }

            k = var10 & c<"o">(955, 4310133598633434080L ^ var6);
         }

         try {
            flag1 = flag;
         } catch (UnsupportedOperationException unsupportedoperationexception) {
            throw xm.a<"m">(unsupportedoperationexception, 5196509221375964651L, var6);
         }
      }

      label39: {
         label38: {
            try {
               if (flag1) {
                  break label38;
               }

               if (k == 0) {
                  break label39;
               }
            } catch (UnsupportedOperationException unsupportedoperationexception2) {
               throw xm.a<"m">(unsupportedoperationexception2, 5196509221375964651L, var6);
            }

            k = 1;
         }

         var9 = k;
      }

      var0.l((short)i, var1, var2, var3, var4, j, var5, var8, (boolean)var9);
   }

   protected final void A(@NotNull Matrix3x2fStack var1, float var2, float var3, float var4) {
      Intrinsics.checkNotNullParameter(var1, "m");
      Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)var1);
      yu.s.e().add(new _u(matrix3x2f, var2, var3, 0.5F, 8.5F, var4));
   }

   public static void x(ed var0, Matrix3x2fStack var1, long var2, float var4, float var5, float var6, int var7, Object var8) {
      var2 = I ^ var2;

      try {
         if (var8 != null) {
            throw new UnsupportedOperationException(a<"z">(4787, 4219250246537602468L ^ var2));
         }
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw xm.a<"m">(unsupportedoperationexception, -7753041533846476399L, var2);
      }

      if ((var7 & c<"o">(31719, 9176501311333482439L ^ var2)) != 0) {
         var6 = 1.0F;
      }

      var0.A(var1, var4, var5, var6);
   }

   protected final void s(@NotNull z var1, @NotNull Matrix3x2fStack var2, float var3, float var4, float var5, float var6, long var7, float var9) {
      var7 = I ^ var7;
      long i = var7 ^ 26393876289066L;
      Intrinsics.checkNotNullParameter(var1, a<"z">(15181, 4209089067936597611L ^ var7));
      Intrinsics.checkNotNullParameter(var2, "m");
      Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)var2);
      yu.s.C().add(new zm(var1, matrix3x2f, var3, var4, i, var5, var6, var9));
   }

   public static void U(
      ed var0,
      z var1,
      Matrix3x2fStack var2,
      short var3,
      short var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      Object var12
   ) {
      long i = ((long)var3 << 48 | (long)var4 << 48 >>> 16 | (long)var11 << 32 >>> 32) ^ I;
      long j = i ^ 81315451108576L;

      try {
         if (var12 != null) {
            throw new UnsupportedOperationException(a<"z">(3029, 4759905876918763077L ^ i));
         }
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw xm.a<"m">(unsupportedoperationexception, 1652405664950758168L, i);
      }

      if ((var10 & c<"o">(18312, 3656790992466084138L ^ i)) != 0) {
         var9 = 1.0F;
      }

      var0.s(var1, var2, var5, var6, var7, var8, j, var9);
   }

   protected final void v(@NotNull GuiGraphicsExtractor var1, @NotNull String var2, long var3, float var5, float var6, @NotNull Color var7) {
      var3 = I ^ var3;
      long i = var3 ^ 107887033111771L;
      long j = (var3 ^ 139659592728999L) >>> 16;
      int k = (int)((var3 ^ 139659592728999L) << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"z">(29294, 6953563613167452456L ^ var3));
      Intrinsics.checkNotNullParameter(var2, "s");
      Intrinsics.checkNotNullParameter(var7, a<"z">(24699, 4898857969240281913L ^ var3));
      k4 k4 = s6.i(i);
      Matrix3x2fStack matrix3x2fstack = var1.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack, a<"z">(2700, 4977795726559148483L ^ var3));
      k4.g(k4, matrix3x2fstack, var2, var5, var6, var7, false, 0, j, (short)k, c<"o">(12381, 2148169072764153901L ^ var3), null);
   }

   static {
      long l1 = I ^ 127521902208393L;
      xm.a<"m">(true, -3398632739595147296L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[28];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ed/2.txt>";
      int k1 = 4373 /* encrypted table #0, raw/blobs/ed/0.txt */;
      char c0 = ' ';
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     J = astring;
                     ab = new String[28];
                     eb = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[20];
                     int j = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/ed/3.txt>";
                     int k = 646 /* encrypted table #1, raw/blobs/ed/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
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
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    cb = along;
                                    db = new Integer[20];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          ed.class, a<"z">(6983, 5367666828114143465L ^ l1), a<"z">(21423, 8138460356180566039L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          ed.class, a<"z">(20439, 7827866025896967283L ^ l1), a<"z">(2538, 7839075742577605211L ^ l1), 0
                                       )
                                    };
                                    N = akproperty;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = ";)\u0080\u00b9\u00fa\u008f\u00e4\u00b0\u00d3\u009b\u00f9\u00c8W\u00bbY\u00b6";
                                 k = ";)\u0080\u00b9\u00fa\u008f\u00e4\u00b0\u00d3\u009b\u00f9\u00c8W\u00bbY\u00b6".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
                           j2 = (abyte[0] & 255L) << 56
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

                  s1 = "`\u0019\u000b\u0083\u0001\u00dfqe\u00b7\u0018-\u00e2\u00a9\u0099M\u00e1\u0010\u009f\u00a9\u00be\u00e8+=x\u00d9B\u0000.!\u0098\u00b8\u00fe\u00f0";
                  k1 = "`\u0019\u000b\u0083\u0001\u00dfqe\u00b7\u0018-\u00e2\u00a9\u0099M\u00e1\u0010\u009f\u00a9\u00be\u00e8+=x\u00d9B\u0000.!\u0098\u00b8\u00fe\u00f0"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void J(boolean var0) {
      u = var0;
   }

   public static boolean w() {
      return u;
   }

   public static boolean x() {
      boolean flag = w();

      try {
         return !flag;
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         throw a(unsupportedoperationexception);
      }
   }

   private static UnsupportedOperationException a(UnsupportedOperationException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 25192;
      if (ab[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])bb.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               bb.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ed", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = J[i].getBytes("ISO-8859-1");
         ab[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return ab[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String sx = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/ed" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 20830;
      if (db[i] == null) {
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
         long j = cb[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])eb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               eb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ed", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         db[i] = k;
      }

      return db[i];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = c(i, j);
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
         throw new RuntimeException("su/catlean/ed" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
