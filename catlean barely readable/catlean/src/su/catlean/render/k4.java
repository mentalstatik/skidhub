package su.catlean.render;

import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.awt.Color;
import java.awt.Font;
import java.io.Closeable;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;

public final class k4 implements Closeable {
   @NotNull
   private Font i;
   @NotNull
   private Font N;
   private final float n;
   @NotNull
   private final Object2ObjectOpenHashMap z;
   @NotNull
   private final Object2ObjectOpenHashMap O;
   @NotNull
   private final ObjectArrayList Q;
   @NotNull
   private final Char2ObjectArrayMap E;
   private int o;
   private float u;
   private static int[] t;
   private static final long a = xf.a(-8812647999072597529L, -864139590279302952L, MethodHandles.lookup().lookupClass()).a(52315534085432L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public k4(@NotNull Font var1, long var2, @NotNull Font var4, float var5) {
      var2 = a ^ var2;
      long ix = var2 ^ 34450758662333L;
      Intrinsics.checkNotNullParameter(var1, a<"d">(26736, 2426697667368462213L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"d">(17535, 5700427510798617487L ^ var2));
      super();
      this.i = var1;
      this.N = var4;
      this.n = var5;
      this.z = new Object2ObjectOpenHashMap();
      this.O = new Object2ObjectOpenHashMap();
      this.Q = new ObjectArrayList();
      this.E = new Char2ObjectArrayMap();
      this.m(ix);
   }

   public final float M() {
      return this.u;
   }

   public final void V(float var1) {
      this.u = var1;
   }

   public final void m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 18196894020131L;
      this.o = lz.B(ix).getWindow().getGuiScale();
      Font font = this.i.deriveFont(this.n * this.o);
      Intrinsics.checkNotNullExpressionValue(font, a<"d">(18477, 8701560069508847888L ^ var1));
      this.i = font;
      font = this.N.deriveFont(this.n * this.o);
      Intrinsics.checkNotNullExpressionValue(font, a<"d">(24284, 5733020427326640099L ^ var1));
      this.N = font;
   }

   public final void E(@NotNull GuiGraphicsExtractor var1, long var2, @NotNull String var4, float var5, float var6, @NotNull Color var7) {
      var2 = a ^ var2;
      long i1 = var2 ^ 41815702289118L;
      int ix = (int)((var2 ^ 41815702289118L) >>> 32);
      int j = (int)((var2 ^ 41815702289118L) << 32 >>> 48);
      int k = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"d">(25122, 5308396230889632544L ^ var2));
      Intrinsics.checkNotNullParameter(var4, "s");
      Intrinsics.checkNotNullParameter(var7, a<"d">(23555, 1462233306117360911L ^ var2));
      Matrix3x2fStack matrix3x2fstack1 = var1.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack1, a<"d">(8437, 3333407724591722997L ^ var2));
      int j1 = b<"p">(19048, 242869907847972235L ^ var2);
      Object object = null;
      int l = j1;
      byte b0 = 0;
      boolean flag = false;
      Matrix3x2fStack matrix3x2fstack = matrix3x2fstack1;
      u(this, ix, matrix3x2fstack, var4, j, var5, var6, var7, flag, b0, l, k, object);
   }

   public final void S(long var1, @NotNull Matrix3x2fStack var3, @NotNull String var4, float var5, float var6, @NotNull Color var7, boolean var8, int var9) {
      var1 = a ^ var1;
      long ix = var1 ^ 135175370692453L;
      Intrinsics.checkNotNullParameter(var3, "m");
      Intrinsics.checkNotNullParameter(var4, "s");
      Intrinsics.checkNotNullParameter(var7, a<"d">(23555, 1462163510926176405L ^ var1));
      float f2 = this.o;
      float fx = this.u;
      Font font1 = this.N;
      Font font = this.i;
      ObjectArrayList objectarraylist = this.Q;
      Char2ObjectArrayMap char2objectarraymap = this.E;
      float f1 = f2;
      f3 f3 = f3.r;
      boolean flag = false;
      this.u += 0.1F;
      Unit unit = Unit.INSTANCE;
      f3.Y(var3, var4, var5, var6, var7, var8, var9, f1, char2objectarraymap, objectarraylist, font, ix, font1, fx, this.O);
   }

   public final void w(@NotNull Matrix3x2fStack var1, @NotNull String var2, float var3, float var4, @NotNull Color var5, long var6, boolean var8, int var9) {
      var6 = a ^ var6;
      long ix = var6 ^ 116703540037755L;
      Intrinsics.checkNotNullParameter(var1, "m");
      Intrinsics.checkNotNullParameter(var2, "s");
      Intrinsics.checkNotNullParameter(var5, a<"d">(22789, 6843966625184041479L ^ var6));
      f3.r.G(var1, var2, ix, var3, var4, var5, var8, var9, this.o, this.E, this.Q, this.i, this.N, this.z);
   }

   public final void g(@NotNull Matrix3x2fStack var1, @NotNull String var2, long var3, float var5, float var6, @NotNull Color var7) {
      var3 = a ^ var3;
      long ix = var3 ^ 75269556581847L;
      long l1 = var3 ^ 84527152585465L;
      int j = (int)((var3 ^ 84527152585465L) >>> 32);
      int k = (int)((var3 ^ 84527152585465L) << 32 >>> 48);
      int l = (int)(l1 << 48 >>> 48);
      l1 = var3 ^ 22804816412397L;
      int i1 = (int)((var3 ^ 22804816412397L) >>> 48);
      int j1 = (int)((var3 ^ 22804816412397L) << 16 >>> 32);
      int k1 = (int)(l1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, "m");
      Intrinsics.checkNotNullParameter(var2, "s");
      Intrinsics.checkNotNullParameter(var7, a<"d">(23555, 1462138906348432680L ^ var3));
      u(
         this,
         j,
         var1,
         var2,
         k,
         var5 - this.z(var2, ix) / 2.0F,
         var6 - f3.r.l(var2, this.E, this.Q, this.i, this.N, (short)i1, j1, (short)k1, this.o) / 2.0F,
         var7,
         false,
         0,
         b<"p">(2548, 245312329857607220L ^ var3),
         l,
         null
      );
   }

   public final void B(@NotNull GuiGraphicsExtractor var1, @NotNull String var2, float var3, long var4, float var6, @NotNull Color var7) {
      var4 = a ^ var4;
      long ix = var4 ^ 39602937167669L;
      long i2 = var4 ^ 49002536603675L;
      int j = (int)((var4 ^ 49002536603675L) >>> 32);
      int k = (int)((var4 ^ 49002536603675L) << 32 >>> 48);
      int l = (int)(i2 << 48 >>> 48);
      i2 = var4 ^ 128421146784783L;
      int i1 = (int)((var4 ^ 128421146784783L) >>> 48);
      int j1 = (int)((var4 ^ 128421146784783L) << 16 >>> 32);
      int k1 = (int)(i2 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"d">(3111, 5542127423533332461L ^ var4));
      Intrinsics.checkNotNullParameter(var2, "s");
      Intrinsics.checkNotNullParameter(var7, a<"d">(23555, 1462244806146385866L ^ var4));
      Matrix3x2fStack matrix3x2fstack1 = var1.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack1, a<"d">(12633, 4352614961760766610L ^ var4));
      float f2 = var3 - this.z(var2, ix) / 2.0F;
      float f3 = var6 - f3.r.l(var2, this.E, this.Q, this.i, this.N, (short)i1, j1, (short)k1, this.o) / 2.0F;
      int j2 = b<"p">(2548, 245417808748440790L ^ var4);
      Object object = null;
      int l1 = j2;
      byte b0 = 0;
      boolean flag = false;
      float fx = f3;
      float f1 = f2;
      Matrix3x2fStack matrix3x2fstack = matrix3x2fstack1;
      u(this, j, matrix3x2fstack, var2, k, f1, fx, var7, flag, b0, l1, l, object);
   }

   public final void o(long var1) {
      var1 = a ^ var1;
      long l = var1 ^ 77284945174473L;
      int ix = (int)((var1 ^ 77284945174473L) >>> 56);
      int j = (int)((var1 ^ 77284945174473L) << 8 >>> 32);
      int k = (int)(l << 40 >>> 40);
      f3.r.J((byte)ix, j, this.O, k);
      this.u = 0.0F;
   }

   public final float z(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 7824726900543L;
      Intrinsics.checkNotNullParameter(var1, "s");
      return f3.r.v(ix, var1, this.E, this.Q, this.i, this.N, this.o);
   }

   @Override
   public void close() {
      k4 k4x = this;

      try {
         k4 k4x = k4x;
         boolean flag = false;
         k4x.Q.removeIf(k4::B);
         k4x.E.clear();
         k4x = (k4)Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
         Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
      }
   }

   public final void Z(@NotNull GuiGraphicsExtractor var1, @NotNull String var2, long var3, float var5, float var6, int var7) {
      var3 = a ^ var3;
      long ix = var3 ^ 8066714536633L;
      Intrinsics.checkNotNullParameter(var1, a<"d">(3111, 5542224006104069091L ^ var3));
      Intrinsics.checkNotNullParameter(var2, "s");
      Matrix3x2fStack matrix3x2fstack = var1.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack, a<"d">(12633, 4352694846429007516L ^ var3));
      Color color = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"d">(23513, 4367219410930492438L ^ var3));
      this.w(matrix3x2fstack, var2, var5, var6, color, ix, true, var7);
   }

   public final void C(@NotNull GuiGraphicsExtractor var1, @NotNull String var2, long var3, float var5, float var6, int var7) {
      var3 = a ^ var3;
      long ix = var3 ^ 105846855500245L;
      long j = var3 ^ 110802890644639L;
      Intrinsics.checkNotNullParameter(var1, a<"d">(3111, 5542193670668601613L ^ var3));
      Intrinsics.checkNotNullParameter(var2, "s");
      this.Z(var1, var2, j, var5 - this.z(var2, ix) / 2.0F, var6, var7);
   }

   private static final boolean Q(y_ var0) {
      long ix = a ^ 129394935895807L;
      long j = ix ^ 47893077819483L;
      var0.e(j);
      return true;
   }

   private static final boolean B(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   public static void o(int[] var0) {
      t = var0;
   }

   public static int[] k() {
      return t;
   }

   static {
      long l1 = a ^ 95162279495415L;
      xm.a<"m">(null, 2414120853642619489L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/k4/1.txt>";
      int k1 = 907 /* encrypted table #0, raw/blobs/k4/0.txt */;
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
                     b = astring;
                     c = new String[11];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int j = 0;
                     String s = "<\u00d5\u00adaBo\u0005\u00ab\u0001\u001cQ\u00fa\u0000;\u00b6\u00d9vs\u00e3=\u00ca'\u00b6~y\u00916\f(o\u00b5\u009f";
                     int k = "<\u00d5\u00adaBo\u0005\u00ab\u0001\u001cQ\u00fa\u0000;\u00b6\u00d9vs\u00e3=\u00ca'\u00b6~y\u00916\f(o\u00b5\u009f".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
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
                                    e = along;
                                    f = new Integer[6];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00f4\u0099\u008a\u00cc\u0015Ki\fuF\u00b0,\u00c3!\u00deq";
                                 k = "\u00f4\u0099\u008a\u00cc\u0015Ki\fuF\u00b0,\u00c3!\u00deq".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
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

                  s1 = "\u00fbB\u0019\u0096\u00ad\u0015\u00a0\u00c2\u00c4\u0012\u009f\u0080\u00d7\u0010\u0018\u00e9\u0010\u00ee\u00dcj{2\u00aa]\u00f4\u00e4\u0093\u00eb\u00bc\u00f2k4p";
                  k1 = "\u00fbB\u0019\u0096\u00ad\u0015\u00a0\u00c2\u00c4\u0012\u009f\u0080\u00d7\u0010\u0018\u00e9\u0010\u00ee\u00dcj{2\u00aa]\u00f4\u00e4\u0093\u00eb\u00bc\u00f2k4p"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30515;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/k4", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/k4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10706;
      if (f[ix] == null) {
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
         long j = e[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/k4", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[ix] = k;
      }

      return f[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(ix, j);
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
         throw new RuntimeException("su/catlean/k4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
