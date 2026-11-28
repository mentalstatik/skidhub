package su.catlean.model;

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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.module.Module;
import su.catlean.net.su;

@Serializable
public final class tw implements ze {
   @NotNull
   public static final y4 P;
   @NotNull
   private String I;
   @NotNull
   private Keybind a;
   private boolean t;
   @NotNull
   private String y;
   @NotNull
   private String B;
   @NotNull
   private String v;
   @NotNull
   private String m;
   private boolean L;
   private static Module[] q;
   private static final long b = xf.a(-7315916987601901055L, -9203106422231127536L, MethodHandles.lookup().lookupClass()).a(164147164005649L);
   private static final String[] c;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   public tw(
      @NotNull String var1,
      long var2,
      @NotNull Keybind var4,
      char var5,
      boolean var6,
      @NotNull String var7,
      @NotNull String var8,
      @NotNull String var9,
      @NotNull String var10,
      boolean var11
   ) {
      long ix = (var2 << 16 | (long)var5 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var1, a<"m">(21940, 8141762398352300274L ^ ix));
      Intrinsics.checkNotNullParameter(var4, a<"m">(16667, 585246100241337422L ^ ix));
      Intrinsics.checkNotNullParameter(var7, a<"m">(13599, 2095428673687205961L ^ ix));
      Intrinsics.checkNotNullParameter(var8, a<"m">(1163, 3861070679464151489L ^ ix));
      Intrinsics.checkNotNullParameter(var9, a<"m">(12540, 7326646737561435582L ^ ix));
      Intrinsics.checkNotNullParameter(var10, a<"m">(10847, 4445905199527077655L ^ ix));
      xm.a<"m">(149308967804512400L, ix);
      super();
      this.I = var1;

      try {
         this.a = var4;
         this.t = var6;
         this.y = var7;
         this.B = var8;
         this.v = var9;
         this.m = var10;
         this.L = var11;
         if (xm.a<"m">(167474548668988696L, ix) != 0) {
            xm.a<"m">(new String[2], 162267766723509280L, ix);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 166857721554483989L, ix);
      }
   }

   @NotNull
   @Override
   public String s() {
      return this.I;
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, a<"m">(23578, 4351563611859578135L ^ var2));
      this.I = var1;
   }

   @NotNull
   @Override
   public Keybind T() {
      return this.a;
   }

   @Override
   public void s(long var1, @NotNull Keybind var3) {
      Intrinsics.checkNotNullParameter(var3, a<"m">(23578, 4351573778924454284L ^ var1));
      this.a = var3;
   }

   @Override
   public boolean B() {
      return this.t;
   }

   @Override
   public void v(boolean var1) {
      this.t = var1;
   }

   @NotNull
   public final String u() {
      return this.y;
   }

   public final void f(long var1, @NotNull String var3) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"m">(23578, 4351462847719724572L ^ var1));
      this.y = var3;
   }

   @NotNull
   public final String I() {
      return this.B;
   }

   public final void T(long var1, @NotNull String var3) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"m">(667, 4996639413686751141L ^ var1));
      this.B = var3;
   }

   @NotNull
   public final String g() {
      return this.v;
   }

   public final void B(@NotNull String var1, long var2) {
      var2 = b ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"m">(23578, 4351552688937259141L ^ var2));
      this.v = var1;
   }

   @NotNull
   public final String Y() {
      return this.m;
   }

   public final void g(@NotNull String var1, long var2) {
      var2 = b ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"m">(23578, 4351475635935248607L ^ var2));
      this.m = var1;
   }

   public final boolean R() {
      return this.L;
   }

   public final void Q(boolean var1) {
      this.L = var1;
   }

   @NotNull
   public final String j() {
      return this.I;
   }

   @NotNull
   public final Keybind O() {
      return this.a;
   }

   public final boolean m() {
      return this.t;
   }

   @NotNull
   public final String n() {
      return this.y;
   }

   @NotNull
   public final String Z() {
      return this.B;
   }

   @NotNull
   public final String o() {
      return this.v;
   }

   @NotNull
   public final String V() {
      return this.m;
   }

   public final boolean A() {
      return this.L;
   }

   @NotNull
   public final tw Q(
      @NotNull String var1,
      @NotNull Keybind var2,
      boolean var3,
      @NotNull String var4,
      @NotNull String var5,
      @NotNull String var6,
      char var7,
      @NotNull String var8,
      boolean var9,
      int var10,
      int var11
   ) {
      long ix = ((long)var7 << 48 | (long)var10 << 32 >>> 16 | (long)var11 << 48 >>> 48) ^ b;
      long j = (ix ^ 39317850089373L) >>> 16;
      int k = (int)((ix ^ 39317850089373L) << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"m">(25424, 1063205885225576073L ^ ix));
      Intrinsics.checkNotNullParameter(var2, a<"m">(25329, 4144094242887608099L ^ ix));
      Intrinsics.checkNotNullParameter(var4, a<"m">(16199, 4944838660468538002L ^ ix));
      Intrinsics.checkNotNullParameter(var5, a<"m">(840, 6997933456446867073L ^ ix));
      Intrinsics.checkNotNullParameter(var6, a<"m">(18446, 7314509194551659999L ^ ix));
      Intrinsics.checkNotNullParameter(var8, a<"m">(24345, 2119467125668321991L ^ ix));
      return new tw(var1, j, var2, (char)k, var3, var4, var5, var6, var8, var9);
   }

   public static tw A(
      tw param0,
      String param1,
      dd param2,
      boolean param3,
      String param4,
      long param5,
      String param7,
      String param8,
      String param9,
      boolean param10,
      int param11,
      Object param12
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tw.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long ix = b ^ 99782051364565L;
      boolean flag = this.L;
      String s = this.m;
      String s1 = this.v;
      String s2 = this.B;
      String s3 = this.y;
      boolean flag1 = this.t;
      Keybind dd = this.a;
      String s4 = this.I;
      return a<"m">(3222, 4908140457728430947L ^ ix)
         + s4
         + a<"m">(19372, 8630711575768241243L ^ ix)
         + dd
         + a<"m">(18897, 8992963421492024876L ^ ix)
         + flag1
         + a<"m">(12021, 8740571981052637455L ^ ix)
         + s3
         + a<"m">(12351, 5912922607059103695L ^ ix)
         + s2
         + a<"m">(5678, 3052451313957292488L ^ ix)
         + s1
         + a<"m">(101, 7663137238931595156L ^ ix)
         + s
         + a<"m">(11525, 7678720417435742946L ^ ix)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = b ^ 78308013840788L;
      int k = this.I.hashCode();
      k = k * b<"g">(10928, 2850860751429733239L ^ ix) + this.a.hashCode();
      k = k * b<"g">(1467, 2920945867984249982L ^ ix) + Boolean.hashCode(this.t);
      String[] astring1 = xm.a<"m">(4028241299127836005L, ix);
      k = k * b<"g">(1467, 2920945867984249982L ^ ix) + this.y.hashCode();
      String[] astring = astring1;
      k = k * b<"g">(1467, 2920945867984249982L ^ ix) + this.B.hashCode();
      k = k * b<"g">(1467, 2920945867984249982L ^ ix) + this.v.hashCode();
      k = k * b<"g">(1467, 2920945867984249982L ^ ix) + this.m.hashCode();
      k = k * b<"g">(1467, 2920945867984249982L ^ ix) + Boolean.hashCode(this.L);
      if (astring == null) {
         int j = xm.a<"m">(3989182465669497159L, ix);
         xm.a<"m">(++j, 4010519543618256572L, ix);
      }

      return k;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tw.txt]
   }

   @JvmStatic
   public static final void s(tw var0, long var1, CompositeEncoder var3, SerialDescriptor var4) {
      var1 = b ^ var1;
      var3.encodeStringElement(var4, 0, var0.s());
      var3.encodeSerializableElement(var4, 1, kf.f, var0.T());
      var3.encodeBooleanElement(var4, 2, var0.B());
      var3.encodeStringElement(var4, 3, var0.y);
      var3.encodeStringElement(var4, 4, var0.B);
      var3.encodeStringElement(var4, 5, var0.v);
      var3.encodeStringElement(var4, b<"g">(12837, 3599532335112983388L ^ var1), var0.m);
      var3.encodeBooleanElement(var4, b<"g">(11587, 2731117602256456757L ^ var1), var0.L);
   }

   public tw(
      int var1,
      String var2,
      char var3,
      dd var4,
      boolean var5,
      String var6,
      String var7,
      String var8,
      String var9,
      boolean var10,
      long var11,
      SerializationConstructorMarker var13
   ) {
      long ix = ((long)var3 << 48 | var11 << 16 >>> 16) ^ b;
      if (b<"g">(6288, 7473013109033556575L ^ ix) != (b<"g">(9379, 1386760475402626662L ^ ix) & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, b<"g">(9379, 1386760475402626662L ^ ix), n4.L.getDescriptor());
      }

      super();
      this.I = var2;
      this.a = var4;
      this.t = var5;
      this.y = var6;
      this.B = var7;
      this.v = var8;
      this.m = var9;
      this.L = var10;
   }

   static {
      long l1 = b ^ 58850485764116L;
      Module[] a_7 = new Module[2];
      xm.a<"m">(a_7, -5880310662745814702L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[22];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/tw/1.txt>";
      int k1 = 1906 /* encrypted table #0, raw/blobs/tw/0.txt */;
      char c0 = 16;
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
                     c = astring;
                     e = new String[22];
                     i = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[11];
                     int j = 0;
                     String s = "6=\u00d8\u0097\u001e\u001d\u0014\\\u00e8\u00af\u0003[\u00d3\u00b6\u008a\u00f8\u00a279\u00a9\u0085:g\u0014*'\u0084\u00b7\u0085\u009f\u00da6O\u00a4I*\u009eS\u0012\u008c6\u00ec\u00ef\u00ac\u0086\u00cf\u00d6\u00c0\u00c6T\u00b3\u00d7\u0084\u000f\u008c\u00af\u00cd8b<.\u00a2\\5x\u0018\u0081\u00af\u0093\u00a2\u00bb2";
                     int k = "6=\u00d8\u0097\u001e\u001d\u0014\\\u00e8\u00af\u0003[\u00d3\u00b6\u008a\u00f8\u00a279\u00a9\u0085:g\u0014*'\u0084\u00b7\u0085\u009f\u00da6O\u00a4I*\u009eS\u0012\u008c6\u00ec\u00ef\u00ac\u0086\u00cf\u00d6\u00c0\u00c6T\u00b3\u00d7\u0084\u000f\u008c\u00af\u00cd8b<.\u00a2\\5x\u0018\u0081\u00af\u0093\u00a2\u00bb2"
                        .length();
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
                                    g = along;
                                    h = new Integer[11];
                                    P = new y4(null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00e4\u00dbC\u0001\u00b0\u00af\\\u0081\u009d\u0083\u00d3V\u00f2\u001aU\u00aa";
                                 k = "\u00e4\u00dbC\u0001\u00b0\u00af\\\u0081\u009d\u0083\u00d3V\u00f2\u001aU\u00aa".length();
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

                  s1 = "\u00ded\u000b\u001e\u008e\u00f3L\u0011\u00cf\u00cb3\u0019\u00bf+\u00fe\u00ac x\u00b0sc&\u00d7z\u0005\u009af/e\u00ca\u0098\u0016\u00ba\u00f9\u00a8`\u0080E\u00c2\u0084\u0090?>\u00001\u00a2\u001f\u0095\u001c";
                  k1 = "\u00ded\u000b\u001e\u008e\u00f3L\u0011\u00cf\u00cb3\u0019\u00bf+\u00fe\u00ac x\u00b0sc&\u00d7z\u0005\u009af/e\u00ca\u0098\u0016\u00ba\u00f9\u00a8`\u0080E\u00c2\u0084\u0090?>\u00001\u00a2\u001f\u0095\u001c"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void r(Module[] var0) {
      q = var0;
   }

   public static Module[] P() {
      return q;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3621;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/tw", exception);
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
         e[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/tw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5971;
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
            throw new RuntimeException("su/catlean/tw", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/tw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
