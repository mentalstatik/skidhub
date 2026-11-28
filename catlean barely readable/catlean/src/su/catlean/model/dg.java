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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class dg {
   @NotNull
   public static final p9 I;
   @NotNull
   private final md S;
   @NotNull
   private final zq P;
   @JvmField
   @NotNull
   private static final Lazy[] Z;
   private static final long a = xf.a(6768734321422467930L, 7775517577508056746L, MethodHandles.lookup().lookupClass()).a(82751161337438L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public dg(@NotNull md var1, long var2, @NotNull zq var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"m">(12258, 7234171844309066834L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"m">(32258, 2514756012584793523L ^ var2));
      super();
      this.S = var1;
      this.P = var4;
   }

   @NotNull
   public final md K() {
      return this.S;
   }

   @NotNull
   public final zq B() {
      return this.P;
   }

   @NotNull
   public final md x() {
      return this.S;
   }

   @NotNull
   public final zq O() {
      return this.P;
   }

   @NotNull
   public final dg Y(@NotNull md var1, long var2, @NotNull zq var4) {
      var2 = a ^ var2;
      long i = var2 ^ 60863214894683L;
      Intrinsics.checkNotNullParameter(var1, a<"m">(8123, 8253216031942143397L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"m">(31526, 3184596527178058041L ^ var2));
      return new dg(var1, i, var4);
   }

   public static dg s(dg var0, int var1, md var2, zq var3, short var4, char var5, int var6, Object var7) {
      long i = ((long)var1 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      long j = i ^ 138347020146546L;
      Module[] a_7 = xm.a<"m">(-3809289178839514434L, i);

      int k;
      label25: {
         label24: {
            try {
               k = var6 & 1;
               if (a_7 == null) {
                  break label25;
               }

               if (k == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -3750268346420511176L, i);
            }

            var2 = var0.S;
         }

         k = var6 & 2;
      }

      if (k != 0) {
         var3 = var0.P;
      }

      return var0.Y(var2, j, var3);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 35319021574794L;
      md md = this.S;
      zq zq = this.P;
      return a<"m">(25796, 8299114130708894011L ^ i) + md + a<"m">(3062, 5331400779607178760L ^ i) + zq + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 134969949491111L;
      int j = this.S.hashCode();
      return j * (int)e + this.P.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dg.txt]
   }

   @JvmStatic
   public static final void q(dg var0, CompositeEncoder var1, SerialDescriptor var2) {
      Lazy[] alazy = Z;
      var1.encodeSerializableElement(var2, 0, (SerializationStrategy<? super md>)alazy[0].getValue(), var0.S);
      var1.encodeSerializableElement(var2, 1, ca.B, var0.P);
   }

   public dg(int var1, md var2, zq var3, SerializationConstructorMarker var4, long var5) {
      var5 = a ^ var5;
      if (3 != (3 & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, 3, pj.C.getDescriptor());
      }

      super();
      this.S = var2;
      this.P = var3;
   }

   private static final KSerializer C() {
      return md.Companion.L();
   }

   public static final Lazy[] k() {
      return Z;
   }

   static {
      long k = a ^ 16960254028496L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int i1 = 0;
      String s = "\u0097\u00b8=\u00dc\u00b1}\u00b8D\u00d5JDu\u000eE\u009e;\u0010hGk\u0082u2\u0015l\u00e9\u00cd0\u00cd{\u001d\u001aE\u0010A\u00c7\u0013\u00ae\u0010N\u009f0\u00f64u\u00df\u0086\u00ad\u00e6f(\u00891\u00a9\u0007v5\u00f6\u00c0\u0004L\u00a7\u0093\u0007\u00b7f\u009b\u000fa\u00ac\u000f~\u00b8\u00fa>rm\u00f8S8\u009e|\u00dc\u00d6\u00a1\u0000'\u00a6#\u00d2Q";
      int j1 = "\u0097\u00b8=\u00dc\u00b1}\u00b8D\u00d5JDu\u000eE\u009e;\u0010hGk\u0082u2\u0015l\u00e9\u00cd0\u00cd{\u001d\u001aE\u0010A\u00c7\u0013\u00ae\u0010N\u009f0\u00f64u\u00df\u0086\u00ad\u00e6f(\u00891\u00a9\u0007v5\u00f6\u00c0\u0004L\u00a7\u0093\u0007\u00b7f\u009b\u000fa\u00ac\u000f~\u00b8\u00fa>rm\u00f8S8\u009e|\u00dc\u00d6\u00a1\u0000'\u00a6#\u00d2Q"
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
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     b = astring;
                     c = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 1903848174650261206L;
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
                     I = new p9(null);
                     Lazy[] alazy = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, dg::C), null};
                     Z = alazy;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((k1 += c0) < j1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u00ba\u00f9U'\u00d5\u00a3\u00ca\u00d6\u0010T\u00c1\u0003\u00ae\u001c\u0013\u00ed\u0010\u00ee\u00e5\u00daQe\u008f\u00d5\u00fb\u00c7-\u00fe\u00d4\u00b0\u00f2\u00dc\u00ed";
                  j1 = "\u00ba\u00f9U'\u00d5\u00a3\u00ca\u00d6\u0010T\u00c1\u0003\u00ae\u001c\u0013\u00ed\u0010\u00ee\u00e5\u00daQe\u008f\u00d5\u00fb\u00c7-\u00fe\u00d4\u00b0\u00f2\u00dc\u00ed"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 10374;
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
            throw new RuntimeException("su/catlean/dg", exception);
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
         throw new RuntimeException("su/catlean/dg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
