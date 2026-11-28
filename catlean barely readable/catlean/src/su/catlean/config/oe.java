package su.catlean.config;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.i1;
import su.catlean.net.su;

@Serializable
public final class oe {
   @NotNull
   public static final i1 q;
   @NotNull
   private final String u;
   @NotNull
   private final List g;
   @JvmField
   @NotNull
   private static final Lazy[] X;
   private static boolean i;
   private static final long a = xf.a(-3910571508514382836L, 6677377513280684459L, MethodHandles.lookup().lookupClass()).a(81682038528827L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public oe(@NotNull String var1, short var2, @NotNull List var3, char var4, int var5) {
      long ix = ((long)var2 << 48 | (long)var4 << 48 >>> 16 | (long)var5 << 32 >>> 32) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"v">(16080, 2638467660916138006L ^ ix));
      Intrinsics.checkNotNullParameter(var3, a<"v">(8087, 2428470085932908884L ^ ix));
      super();
      this.u = var1;
      this.g = var3;
   }

   @NotNull
   public final String l() {
      return this.u;
   }

   @NotNull
   public final List J() {
      return this.g;
   }

   @NotNull
   public final String L() {
      return this.u;
   }

   @NotNull
   public final List p() {
      return this.g;
   }

   @NotNull
   public final oe c(long var1, @NotNull String var3, @NotNull List var4) {
      var1 = a ^ var1;
      long l = var1 ^ 135724737987833L;
      int ix = (int)((var1 ^ 135724737987833L) >>> 48);
      int j = (int)((var1 ^ 135724737987833L) << 16 >>> 48);
      int k = (int)(l << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var3, a<"v">(24806, 3841774623689009794L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"v">(11293, 8634395893615306360L ^ var1));
      return new oe(var3, (short)ix, var4, (char)j, k);
   }

   public static oe M(byte var0, oe var1, String var2, int var3, List var4, int var5, Object var6, int var7) {
      long ix = ((long)var0 << 56 | (long)var3 << 32 >>> 8 | (long)var7 << 40 >>> 40) ^ a;
      long j = ix ^ 16056470464534L;
      int k = xm.a<"m">(5652938902595572892L, ix);

      int l;
      label25: {
         label24: {
            try {
               l = var5 & 1;
               if (k == 0) {
                  break label25;
               }

               if (l == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 5660177641475432248L, ix);
            }

            var2 = var1.u;
         }

         l = var5 & 2;
      }

      if (l != 0) {
         var4 = var1.g;
      }

      return var1.c(j, var2, var4);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 105162496315253L;
      String s = this.u;
      List list = this.g;
      return a<"v">(28139, 4994531140652158926L ^ ix) + s + a<"v">(30036, 2530551259727976308L ^ ix) + list + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 28468146700058L;
      int j = this.u.hashCode();
      return j * (int)e + this.g.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/oe.txt]
   }

   @JvmStatic
   public static final void F(oe var0, CompositeEncoder var1, SerialDescriptor var2) {
      Lazy[] alazy = X;
      var1.encodeStringElement(var2, 0, var0.u);
      var1.encodeSerializableElement(var2, 1, (SerializationStrategy<? super List>)alazy[1].getValue(), var0.g);
   }

   public oe(int var1, String var2, byte var3, int var4, int var5, List var6, SerializationConstructorMarker var7) {
      long ix = ((long)var3 << 56 | (long)var4 << 32 >>> 8 | (long)var5 << 40 >>> 40) ^ a;
      if (3 != (3 & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, 3, uc.Y.getDescriptor());
      }

      super();
      this.u = var2;
      this.g = var6;
   }

   private static final KSerializer G() {
      return new ArrayListSerializer(g_.K);
   }

   public static final Lazy[] P() {
      return X;
   }

   static {
      long j1 = a ^ 107537416157323L;
      xm.a<"m">(false, 7595941686857880947L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int l = 0;
      String s = "|ju\u00b3\u0085\u00f6\u00bd\u0093\u001b \u0088\u00ab\u00efv\u00ec\u00fc\u00ef\u008e\u00ff\u008a\u0083\u000f9\u00f3}!|tg\u0083I% (wr\u00a5D(\u00a55\u00e8U=\u0084\u001a`\u000182\u00e2\u0013L!'\u001d\u00f8\u008a\u00d6\u00a2z`_\u0085\u0013 \u001e\u00ddv\u00ae\u0081\u0086e/?\u00a0\u0098E\u00a3+\u0018\u00b4\u00e9^v1]`\u008f20}Wx \u001bOx\u0010\u00bb\u00c2\u001b\u00e7\\J\u00abgui\u00d1#\u001f\u00e3\u0019u";
      int i1 = "|ju\u00b3\u0085\u00f6\u00bd\u0093\u001b \u0088\u00ab\u00efv\u00ec\u00fc\u00ef\u008e\u00ff\u008a\u0083\u000f9\u00f3}!|tg\u0083I% (wr\u00a5D(\u00a55\u00e8U=\u0084\u001a`\u000182\u00e2\u0013L!'\u001d\u00f8\u008a\u00d6\u00a2z`_\u0085\u0013 \u001e\u00ddv\u00ae\u0081\u0086e/?\u00a0\u0098E\u00a3+\u0018\u00b4\u00e9^v1]`\u008f20}Wx \u001bOx\u0010\u00bb\u00c2\u001b\u00e7\\J\u00abgui\u00d1#\u001f\u00e3\u0019u"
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
                     c = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte2[ix] = (byte)(j1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 2154007729619572023L;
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
                     q = new i1(null);
                     Lazy[] alazy = new Lazy[]{null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, oe::G)};
                     X = alazy;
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

                  s = "\u00ff\u00cfC\u00a8Y\u00f2\u0012]\u00f6H\u008co\u00ef\u000fo\u0012V)e\u0012|MC\u0091\u0010-\u00f2Mq\u0096\u0000Q#\u00d8\u009a\u009c\u009b\u0084\u00ca\u00bb\u00f9";
                  i1 = "\u00ff\u00cfC\u00a8Y\u00f2\u0012]\u00f6H\u008co\u00ef\u000fo\u0012V)e\u0012|MC\u0091\u0010-\u00f2Mq\u0096\u0000Q#\u00d8\u009a\u009c\u009b\u0084\u00ca\u00bb\u00f9"
                     .length();
                  c0 = 24;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   public static void y(boolean var0) {
      i = var0;
   }

   public static boolean U() {
      return i;
   }

   public static boolean k() {
      boolean flag = U();

      try {
         return !flag;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15628;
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
            throw new RuntimeException("su/catlean/oe", exception);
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
         throw new RuntimeException("su/catlean/oe" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
