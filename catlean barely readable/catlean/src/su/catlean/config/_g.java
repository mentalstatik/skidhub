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
import su.catlean.model.g2;
import su.catlean.net.su;

@Serializable
public final class _g {
   @NotNull
   public static final g2 l;
   @NotNull
   private final List I;
   @JvmField
   @NotNull
   private static final Lazy[] J;
   private static final long a = xf.a(2386114848895938132L, -4582473237167793170L, MethodHandles.lookup().lookupClass()).a(102673063957696L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public _g(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"v">(27268, 4703022565297686428L ^ var1));
      super();
      this.I = var3;
   }

   @NotNull
   public final List p() {
      return this.I;
   }

   @NotNull
   public final List E() {
      return this.I;
   }

   @NotNull
   public final _g h(int var1, int var2, int var3, @NotNull List var4) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 5867163994866L;
      Intrinsics.checkNotNullParameter(var4, a<"v">(2904, 5091999954116476243L ^ i));
      return new _g(j, var4);
   }

   public static _g a(_g var0, List var1, int var2, Object var3, int var4, int var5, int var6) {
      long i = ((long)var4 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      long i1 = i ^ 114782094460175L;
      int j = (int)((i ^ 114782094460175L) >>> 32);
      int k = (int)((i ^ 114782094460175L) << 32 >>> 48);
      int lx = (int)(i1 << 48 >>> 48);
      if ((var2 & 1) != 0) {
         var1 = var0.I;
      }

      return var0.h(j, k, lx, var1);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 36137473300688L;
      List list = this.I;
      return a<"v">(20495, 8111086751228173035L ^ i) + list + ")";
   }

   @Override
   public int hashCode() {
      return this.I.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_g.txt]
   }

   @JvmStatic
   public static final void M(_g var0, CompositeEncoder var1, SerialDescriptor var2) {
      Lazy[] alazy = J;
      var1.encodeSerializableElement(var2, 0, (SerializationStrategy<? super List>)alazy[0].getValue(), var0.I);
   }

   public _g(int var1, long var2, List var4, SerializationConstructorMarker var5) {
      var2 = a ^ var2;
      if (1 != (1 & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, 1, n3.t.getDescriptor());
      }

      super();
      this.I = var4;
   }

   private static final KSerializer L() {
      return new ArrayListSerializer(lc.w);
   }

   public static final Lazy[] s() {
      return J;
   }

   static {
      long i = a ^ 4717972829938L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int lx = 0;
      String s = "\u001dv~\u00df\u00f1s\u0084\u0095\u00c6\u00cc?\u00e7,\u00b4\u00dbl(\u0080\\\u0016\u00ac\u0099W\u00f7\u00c7\u00aa>[|&\u00c3CZ*V\u0094\u0080\u0015TC\u008a|i\u00ae\u00c5\u00a9{\u00e7$\u009c\u0001\u0096\u0087\u00f9\u00df9f\u0010\u00d6\u00efK\n&\u00c5a=\u00c2,8\u00fe\u00cc8VU";
      int i1 = "\u001dv~\u00df\u00f1s\u0084\u0095\u00c6\u00cc?\u00e7,\u00b4\u00dbl(\u0080\\\u0016\u00ac\u0099W\u00f7\u00c7\u00aa>[|&\u00c3CZ*V\u0094\u0080\u0015TC\u008a|i\u00ae\u00c5\u00a9{\u00e7$\u009c\u0001\u0096\u0087\u00f9\u00df9f\u0010\u00d6\u00efK\n&\u00c5a=\u00c2,8\u00fe\u00cc8VU"
         .length();
      char c0 = 16;
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[lx++] = s1;
         if ((k += c0) >= i1) {
            b = astring;
            c = new String[3];
            l = new g2(null);
            Lazy[] alazy = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, _g::L)};
            J = alazy;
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
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 17366;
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
            throw new RuntimeException("su/catlean/_g", exception);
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
         throw new RuntimeException("su/catlean/_g" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
