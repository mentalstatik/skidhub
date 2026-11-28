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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.a;
import su.catlean.net.su;

@Serializable
public final class lm {
   @NotNull
   public static final a a;
   @NotNull
   private final String t;
   @NotNull
   private List K;
   @JvmField
   @NotNull
   private static final Lazy[] S;
   private static boolean p;
   private static final long b = xf.a(-5156057994972744331L, -3368926962345057012L, MethodHandles.lookup().lookupClass()).a(98191886336853L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long f;

   public lm(@NotNull String var1, char var2, @NotNull List var3, char var4, int var5) {
      long i = ((long)var2 << 48 | (long)var4 << 48 >>> 16 | (long)var5 << 32 >>> 32) ^ b;
      Intrinsics.checkNotNullParameter(var1, a<"e">(31720, 2016811849092367659L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"e">(28736, 8552820382330850950L ^ i));
      super();
      this.t = var1;
      this.K = var3;
   }

   public lm(long var1, String var3, List var4, int var5, DefaultConstructorMarker var6) {
      var1 = b ^ var1;
      long l = var1 ^ 57646971467835L;
      int i = (int)((var1 ^ 57646971467835L) >>> 48);
      int j = (int)((var1 ^ 57646971467835L) << 16 >>> 48);
      int k = (int)(l << 32 >>> 32);
      if ((var5 & 2) != 0) {
         var4 = CollectionsKt.emptyList();
      }

      this(var3, (char)i, var4, (char)j, k);
   }

   @NotNull
   public final String D() {
      return this.t;
   }

   @NotNull
   public final List y() {
      return this.K;
   }

   public final void a(long var1, @NotNull List var3) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"e">(8740, 215714162985231231L ^ var1));
      this.K = var3;
   }

   @NotNull
   public final String v() {
      return this.t;
   }

   @NotNull
   public final List d() {
      return this.K;
   }

   @NotNull
   public final lm m(@NotNull String var1, long var2, @NotNull List var4) {
      var2 = b ^ var2;
      long l = var2 ^ 47045271637301L;
      int i = (int)((var2 ^ 47045271637301L) >>> 48);
      int j = (int)((var2 ^ 47045271637301L) << 16 >>> 48);
      int k = (int)(l << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var1, a<"e">(20560, 4797705411295113056L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"e">(15057, 3448868709265606116L ^ var2));
      return new lm(var1, (char)i, var4, (char)j, k);
   }

   public static lm W(long var0, short var2, lm var3, String var4, List var5, int var6, Object var7) {
      long i = (var0 << 16 | (long)var2 << 48 >>> 48) ^ b;
      long j = i ^ 126697077338663L;
      int k = xm.a<"m">(-9034726051826513608L, i);

      int l;
      label25: {
         label24: {
            try {
               l = var6 & 1;
               if (k != 0) {
                  break label25;
               }

               if (l == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -8968838117832402619L, i);
            }

            var4 = var3.t;
         }

         l = var6 & 2;
      }

      if (l != 0) {
         var5 = var3.K;
      }

      return var3.m(var4, j, var5);
   }

   @NotNull
   @Override
   public String toString() {
      long i = b ^ 216105032212L;
      String s = this.t;
      List list = this.K;
      return a<"e">(16956, 742890076532217680L ^ i) + s + a<"e">(23855, 2397076470991128644L ^ i) + list + ")";
   }

   @Override
   public int hashCode() {
      long i = b ^ 57038724159767L;
      int j = this.t.hashCode();
      return j * (int)f + this.K.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lm.txt]
   }

   @JvmStatic
   public static final void d(lm param0, CompositeEncoder param1, long param2, SerialDescriptor param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lm.txt]
   }

   public lm(int param1, String param2, List param3, long param4, SerializationConstructorMarker param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lm.txt]
   }

   private static final KSerializer G() {
      return new ArrayListSerializer(uc.Y);
   }

   public static final Lazy[] i() {
      return S;
   }

   static {
      long j1 = b ^ 21340455378065L;
      xm.a<"m">(true, 1203109551208002477L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int l = 0;
      String s = "\t\nL\u0002\t\u00bc\u00fc\u000f\u00a9A\u009eL6-\u00d7Q\u0010\u00ca+\u0094\u009b$1idv\u009fq[\u00d3S~s \u0001\u00a6\u00f5\u00de\u00c4\u00c1|\u00f4c\u00eb\u0019Cx<Dcs\u00e7\u00cd\u00ff\u00f4\u00b4\u0090\u008e\u00c3d\u000e1\u00d4A\u00a7\u008d\u0010\u00cb\u00feu\u009a\u00e6\u00f8t\u000b\u00d1\u00e4\u00ec`\u0014\u00b5\u00fe\u000f\u0010\u00f5\u00c1\u008f\u00ae\u00e8\u00ee\u001e\u0081A\u00bc\u00dc\u00cb\u00f9\u00f9>\u000b";
      int i1 = "\t\nL\u0002\t\u00bc\u00fc\u000f\u00a9A\u009eL6-\u00d7Q\u0010\u00ca+\u0094\u009b$1idv\u009fq[\u00d3S~s \u0001\u00a6\u00f5\u00de\u00c4\u00c1|\u00f4c\u00eb\u0019Cx<Dcs\u00e7\u00cd\u00ff\u00f4\u00b4\u0090\u008e\u00c3d\u000e1\u00d4A\u00a7\u008d\u0010\u00cb\u00feu\u009a\u00e6\u00f8t\u000b\u00d1\u00e4\u00ec`\u0014\u00b5\u00fe\u000f\u0010\u00f5\u00c1\u008f\u00ae\u00e8\u00ee\u001e\u0081A\u00bc\u00dc\u00cb\u00f9\u00f9>\u000b"
         .length();
      char c0 = 16;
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
                     c = astring;
                     d = new String[7];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 873905911195375502L;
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
                     f = l1;
                     a = new a(null);
                     Lazy[] alazy = new Lazy[]{null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, lm::G)};
                     S = alazy;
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

                  s = "w\u00efo\u0001\u008b\u00ba\u00ec\u00ae\u0012O1x\u00a1e\u00a80^\u009f\u00f3\u00e0\u00afD\u00eax\u00df\u008a\u0080o+y\u0019\u00a3%\u008c~k\u001d2\u008a\u00f5\u0010\u00d7\u0004\u00bf\u00b3,\t\u00bb&\u0001\u00cb\u008d\u00ca_bLI";
                  i1 = "w\u00efo\u0001\u008b\u00ba\u00ec\u00ae\u0012O1x\u00a1e\u00a80^\u009f\u00f3\u00e0\u00afD\u00eax\u00df\u008a\u0080o+y\u0019\u00a3%\u008c~k\u001d2\u008a\u00f5\u0010\u00d7\u0004\u00bf\u00b3,\t\u00bb&\u0001\u00cb\u008d\u00ca_bLI"
                     .length();
                  c0 = '(';
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   public static void y(boolean var0) {
      p = var0;
   }

   public static boolean O() {
      return p;
   }

   public static boolean g() {
      boolean flag = O();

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
      int i = var0 ^ (int)(var1 & 32767L) ^ 17337;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/lm", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/lm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
