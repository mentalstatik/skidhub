package su.catlean.config;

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
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.game.v5;
import su.catlean.model.q7;
import su.catlean.net.su;

@Serializable
public final class wx {
   @NotNull
   public static final q7 r;
   @NotNull
   private String O;
   @NotNull
   private Map N;
   @JvmField
   @NotNull
   private static final Lazy[] h;
   private static int i;
   private static final long a = xf.a(-5289107560397466897L, -8118883615459393013L, MethodHandles.lookup().lookupClass()).a(234126051943044L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public wx(@NotNull String var1, long var2, @NotNull Map var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"z">(3553, 8866799666063308962L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"z">(244, 8376610756818597296L ^ var2));
      super();
      this.O = var1;
      this.N = var4;
   }

   @NotNull
   public final String K() {
      return this.O;
   }

   public final void m(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"z">(11775, 7854170053366405166L ^ var1));
      this.O = var3;
   }

   @NotNull
   public final Map t() {
      return this.N;
   }

   public final void C(@NotNull Map var1, short var2, int var3, short var4) {
      long ix = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"z">(12550, 1011064387107853858L ^ ix));
      this.N = var1;
   }

   @NotNull
   public final String y() {
      return this.O;
   }

   @NotNull
   public final Map J() {
      return this.N;
   }

   @NotNull
   public final wx o(@NotNull String var1, long var2, @NotNull Map var4) {
      var2 = a ^ var2;
      long ix = var2 ^ 104047043248486L;
      Intrinsics.checkNotNullParameter(var1, a<"z">(31459, 6277476100985917662L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"z">(16048, 4208198001981969546L ^ var2));
      return new wx(var1, ix, var4);
   }

   public static wx r(wx var0, String var1, long var2, Map var4, int var5, Object var6) {
      var2 = a ^ var2;
      long ix = var2 ^ 139660546632077L;
      int j = xm.a<"m">(-2168562613842595818L, var2);

      int k;
      label25: {
         label24: {
            try {
               k = var5 & 1;
               if (j != 0) {
                  break label25;
               }

               if (k == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -2259925361242931594L, var2);
            }

            var1 = var0.O;
         }

         k = var5 & 2;
      }

      if (k != 0) {
         var4 = var0.N;
      }

      return var0.o(var1, ix, var4);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 27355621160772L;
      String s = this.O;
      Map map = this.N;
      return a<"z">(26271, 9105089640489775664L ^ ix) + s + a<"z">(2210, 7996668826846403598L ^ ix) + map + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 90534411452518L;
      int j = this.O.hashCode();
      return j * (int)e + this.N.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wx.txt]
   }

   @JvmStatic
   public static final void e(wx var0, CompositeEncoder var1, SerialDescriptor var2) {
      Lazy[] alazy = h;
      var1.encodeStringElement(var2, 0, var0.O);
      var1.encodeSerializableElement(var2, 1, (SerializationStrategy<? super Map>)alazy[1].getValue(), var0.N);
   }

   public wx(int var1, String var2, Map var3, int var4, SerializationConstructorMarker var5, long var6) {
      long ix = ((long)var4 << 32 | var6 << 32 >>> 32) ^ a;
      if (3 != (3 & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, 3, iy.E.getDescriptor());
      }

      super();
      this.O = var2;
      this.N = var3;
   }

   private static final KSerializer R() {
      long ix = a ^ 99718834871523L;
      long i1 = ix ^ 34325246417415L;
      int j = (int)((ix ^ 34325246417415L) >>> 48);
      int k = (int)((ix ^ 34325246417415L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);
      return new LinkedHashMapSerializer<>(IntSerializer.INSTANCE, new v5((char)j, (char)k, l));
   }

   public static final Lazy[] P() {
      return h;
   }

   static {
      long j1 = a ^ 40594449570885L;
      xm.a<"m">(114, -8949416690488625155L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int l = 0;
      String s = "\u0090G\u00d2k\u00d8\u0099|\u00ccm\u00f9l\u008b\u00d9X\u009b\u00efu\u00c2\u00ecl?\u009f\u00cbL\u0012'_\u0003s\u00dfr\f\u0010h\\\u001b\u00d1\n\u00de\u00a6\u00a4\u00ed\u0097\u00a9\u00dc\u00c4\u008e\u00dc\u0003\u0010.\u000f\u00e6\u00b0\u00bc5n\u00f9\u00a5EU&p\u0081\u009d~(\u00a0\u00fd\u000bL\u00e4Z\u00bb\u00c5g\u00ec\u0006 \u00f9Qe_7\u00d4\r]p\u00db\u0082\u00f0\u0007\u00cb\u0097c\u00c8\u009c\u001fx\\d\u00cc\u00e3\u00eb\u00c0\u00c9a\u0010q%\u00bd\u00e8\u0081\u000b!\u00d3\u00fc\u00d5\u00e2\u0082\u00f1\u00fa\u0007e\u0010\u00cc\u00f0\u00b1\u00e2:\u0093\u00fa\u0086\u00c1\u009a\u0001%3\u00a9%\u00b5";
      int i1 = "\u0090G\u00d2k\u00d8\u0099|\u00ccm\u00f9l\u008b\u00d9X\u009b\u00efu\u00c2\u00ecl?\u009f\u00cbL\u0012'_\u0003s\u00dfr\f\u0010h\\\u001b\u00d1\n\u00de\u00a6\u00a4\u00ed\u0097\u00a9\u00dc\u00c4\u008e\u00dc\u0003\u0010.\u000f\u00e6\u00b0\u00bc5n\u00f9\u00a5EU&p\u0081\u009d~(\u00a0\u00fd\u000bL\u00e4Z\u00bb\u00c5g\u00ec\u0006 \u00f9Qe_7\u00d4\r]p\u00db\u0082\u00f0\u0007\u00cb\u0097c\u00c8\u009c\u001fx\\d\u00cc\u00e3\u00eb\u00c0\u00c9a\u0010q%\u00bd\u00e8\u0081\u000b!\u00d3\u00fc\u00d5\u00e2\u0082\u00f1\u00fa\u0007e\u0010\u00cc\u00f0\u00b1\u00e2:\u0093\u00fa\u0086\u00c1\u009a\u0001%3\u00a9%\u00b5"
         .length();
      char c0 = ' ';
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     b = astring;
                     c = new String[8];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte2[ix] = (byte)(j1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -3436898300222647757L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     e = l1;
                     r = new q7(null);
                     Lazy[] alazy = new Lazy[]{null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, wx::R)};
                     h = alazy;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((k1 += c0) < i1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u0013S\u00c5\u00a3\u00f5x\u00ec1\u0000\"\u00e9\u00c2\u00a0/c\n\u0010R\u00aa\u0012\u0011\u0090\u0088{\u00b83\u008f\u0088\u0011\u00ed\u000bI\u00e5";
                  i1 = "\u0013S\u00c5\u00a3\u00f5x\u00ec1\u0000\"\u00e9\u00c2\u00a0/c\n\u0010R\u00aa\u0012\u0011\u0090\u0088{\u00b83\u008f\u0088\u0011\u00ed\u000bI\u00e5"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   public static void e(int var0) {
      i = var0;
   }

   public static int l() {
      return i;
   }

   public static int f() {
      int ix = l();

      try {
         return ix == 0 ? 49 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 32243;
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
            throw new RuntimeException("su/catlean/wx", exception);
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
         throw new RuntimeException("su/catlean/wx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
