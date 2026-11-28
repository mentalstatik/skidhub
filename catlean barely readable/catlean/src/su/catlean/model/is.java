package su.catlean.model;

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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class is {
   @NotNull
   public static final y0 o;
   @NotNull
   private final List U;
   @JvmField
   @NotNull
   private static final Lazy[] O;
   private static final long a = xf.a(-6418237573209053540L, 4075538516768272864L, MethodHandles.lookup().lookupClass()).a(202101992739144L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public is(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"f">(14596, 3645854850897907798L ^ var1));
      super();
      this.U = var3;
   }

   @NotNull
   public final List Z() {
      return this.U;
   }

   @NotNull
   public final List q() {
      return this.U;
   }

   @NotNull
   public final is E(@NotNull List var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 71760848804478L;
      Intrinsics.checkNotNullParameter(var1, a<"f">(14908, 7792312386728722290L ^ var2));
      return new is(i, var1);
   }

   public static is f(is var0, List var1, int var2, Object var3, long var4) {
      var4 = a ^ var4;
      long i = var4 ^ 93069664334933L;
      if ((var2 & 1) != 0) {
         var1 = var0.U;
      }

      return var0.E(var1, i);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 99111613333819L;
      List list = this.U;
      return a<"f">(13017, 280252186771908765L ^ i) + list + ")";
   }

   @Override
   public int hashCode() {
      return this.U.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/is.txt]
   }

   @JvmStatic
   public static final void e(is var0, CompositeEncoder var1, SerialDescriptor var2) {
      Lazy[] alazy = O;
      var1.encodeSerializableElement(var2, 0, (SerializationStrategy<? super List>)alazy[0].getValue(), var0.U);
   }

   public is(int var1, List var2, SerializationConstructorMarker var3, long var4) {
      var4 = a ^ var4;
      if (1 != (1 & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, 1, su.catlean.model.c.v.getDescriptor());
      }

      super();
      this.U = var2;
   }

   private static final KSerializer D() {
      return new ArrayListSerializer<>(StringSerializer.INSTANCE);
   }

   public static final Lazy[] g() {
      return O;
   }

   static {
      long i = a ^ 19580593662867L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int l = 0;
      String s = "Q\u00b9G\u0087\u00db\u001f\u00a9\u0094z]\u00c1\u0083!\b\u00cb*8\u00b6h\u008bby\u00c6u\u00fe\u009a\u00bd\u0083;T\u009fB\u00eb\u001d\u0097\u00e3\u008dO\u00fd\u008c\u00dfG\u00bcR\u00e0\u009a&\u001d\u00d8<9\u00e0\u0092;j\u00bd\u009c\n-E\u00d8\u0080\u00c2g\u001a\u00d7N?\u00ed\u00a6\u00a7\u0086\u00b6\u0010\u00ec],=pK\u001b\u00b6\u0000g\u00bd\u009dH\u009a\u0017\u0005";
      int i1 = "Q\u00b9G\u0087\u00db\u001f\u00a9\u0094z]\u00c1\u0083!\b\u00cb*8\u00b6h\u008bby\u00c6u\u00fe\u009a\u00bd\u0083;T\u009fB\u00eb\u001d\u0097\u00e3\u008dO\u00fd\u008c\u00dfG\u00bcR\u00e0\u009a&\u001d\u00d8<9\u00e0\u0092;j\u00bd\u009c\n-E\u00d8\u0080\u00c2g\u001a\u00d7N?\u00ed\u00a6\u00a7\u0086\u00b6\u0010\u00ec],=pK\u001b\u00b6\u0000g\u00bd\u009dH\u009a\u0017\u0005"
         .length();
      char c0 = 16;
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            b = astring;
            c = new String[3];
            o = new y0(null);
            Lazy[] alazy = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, is::D)};
            O = alazy;
            return;
         }

         c0 = s.charAt(k);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27934;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/is", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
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
         throw new RuntimeException("su/catlean/is" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
