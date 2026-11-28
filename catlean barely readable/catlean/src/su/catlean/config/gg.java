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
import su.catlean.model.q5;
import su.catlean.net.su;

@Serializable
public final class gg {
   @NotNull
   public static final q5 M;
   @NotNull
   private final List U;
   @JvmField
   @NotNull
   private static final Lazy[] h;
   private static final long a = xf.a(-2477298008131791945L, 3844180570679846231L, MethodHandles.lookup().lookupClass()).a(137022234930511L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public gg(@NotNull List var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"k">(715, 914866969207921892L ^ var2));
      super();
      this.U = var1;
   }

   @NotNull
   public final List J() {
      return this.U;
   }

   @NotNull
   public final List j() {
      return this.U;
   }

   @NotNull
   public final gg d(char var1, @NotNull List var2, int var3, int var4) {
      long i = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long j = i ^ 75747437476682L;
      Intrinsics.checkNotNullParameter(var2, a<"k">(7438, 9114495182995674451L ^ i));
      return new gg(var2, j);
   }

   public static gg W(gg var0, List var1, int var2, long var3, Object var5) {
      var3 = a ^ var3;
      long l = var3 ^ 19460876123898L;
      int i = (int)((var3 ^ 19460876123898L) >>> 48);
      int j = (int)((var3 ^ 19460876123898L) << 16 >>> 32);
      int k = (int)(l << 48 >>> 48);
      if ((var2 & 1) != 0) {
         var1 = var0.U;
      }

      return var0.d((char)i, var1, j, k);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 133313004533581L;
      List list = this.U;
      return a<"k">(17193, 535166323705816646L ^ i) + list + ")";
   }

   @Override
   public int hashCode() {
      return this.U.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/gg.txt]
   }

   @JvmStatic
   public static final void f(gg var0, CompositeEncoder var1, SerialDescriptor var2) {
      Lazy[] alazy = h;
      var1.encodeSerializableElement(var2, 0, (SerializationStrategy<? super List>)alazy[0].getValue(), var0.U);
   }

   public gg(int var1, List var2, long var3, SerializationConstructorMarker var5) {
      var3 = a ^ var3;
      if (1 != (1 & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, 1, sz.D.getDescriptor());
      }

      super();
      this.U = var2;
   }

   private static final KSerializer V() {
      return new ArrayListSerializer(g8.r);
   }

   public static final Lazy[] c() {
      return h;
   }

   static {
      long i = a ^ 29245813276874L;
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
      String s = "\u000b`\u00a8\u00b8Q\u008f\u009f\u00c9\u000b\u0094\u0083\u00e4\u001c\u0000\u00ae\u00fbm&Iz\u000e\u0015\u0085kEPZ\u001eh\u001cu\u00d5 \\ \u001f\u00dd\u00f6\u001b\u00e6\u00d4\u00d7\u009c\u00a1;\u00de\u008f\u00f0\u00e5\u009b\u000e\u00fb\u0010p\u0080`\u0084\u0003\u009cM\u00f4mYR\u00df87\u0011\u00fd\u00c1\u009b\u000f\u00b5\u00f4\u0006\u00069|<\u00c6_\u00fc-`Mna\u001e\u00d7\u00fd\u00a04t\u00dc\u00d3\u00cc\u0080g.v\u00ac\u00cf\u00c7\u00bb\u00ae\u00ceu(/^80\tu\u00e2\u00b3\u0089\u00c1\u00cf\u0093\u00cd.";
      int i1 = "\u000b`\u00a8\u00b8Q\u008f\u009f\u00c9\u000b\u0094\u0083\u00e4\u001c\u0000\u00ae\u00fbm&Iz\u000e\u0015\u0085kEPZ\u001eh\u001cu\u00d5 \\ \u001f\u00dd\u00f6\u001b\u00e6\u00d4\u00d7\u009c\u00a1;\u00de\u008f\u00f0\u00e5\u009b\u000e\u00fb\u0010p\u0080`\u0084\u0003\u009cM\u00f4mYR\u00df87\u0011\u00fd\u00c1\u009b\u000f\u00b5\u00f4\u0006\u00069|<\u00c6_\u00fc-`Mna\u001e\u00d7\u00fd\u00a04t\u00dc\u00d3\u00cc\u0080g.v\u00ac\u00cf\u00c7\u00bb\u00ae\u00ceu(/^80\tu\u00e2\u00b3\u0089\u00c1\u00cf\u0093\u00cd."
         .length();
      char c0 = ' ';
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            b = astring;
            c = new String[3];
            M = new q5(null);
            Lazy[] alazy = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, gg::V)};
            h = alazy;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 32537;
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
            throw new RuntimeException("su/catlean/gg", exception);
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
         throw new RuntimeException("su/catlean/gg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
