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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class oh {
   @NotNull
   public static final sl S;
   private final long B;
   @Nullable
   private final Long z;
   private static final long a = xf.a(-2666336987995405184L, -3204635127961073209L, MethodHandles.lookup().lookupClass()).a(163084399064806L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public oh(long var1, @Nullable Long var3) {
      this.B = var1;
      this.z = var3;
   }

   public oh(long var1, Long var3, int var4, DefaultConstructorMarker var5, long var6) {
      var6 = a ^ var6;
      if ((var4 & 2) != 0) {
         var3 = null;
      }

      this(var1, var3);
   }

   public final long S() {
      return this.B;
   }

   @Nullable
   public final Long E() {
      return this.z;
   }

   public final long F() {
      return this.B;
   }

   @Nullable
   public final Long y() {
      return this.z;
   }

   @NotNull
   public final oh h(long var1, @Nullable Long var3) {
      return new oh(var1, var3);
   }

   public static oh b(long var0, oh var2, long var3, Long var5, int var6, int var7, Object var8) {
      long i = (var0 << 32 | (long)var7 << 32 >>> 32) ^ a;
      int j = xm.a<"m">(-348991935247451826L, i);

      int k;
      label25: {
         label24: {
            try {
               k = var6 & 1;
               if (j != 0) {
                  break label25;
               }

               if (k == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -418296231384645820L, i);
            }

            var3 = var2.B;
         }

         k = var6 & 2;
      }

      if (k != 0) {
         var5 = var2.z;
      }

      return var2.h(var3, var5);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 136061981958526L;
      Long olong = this.z;
      long j = this.B;
      return a<"c">(26923, 7759345675242212827L ^ i) + j + a<"c">(20124, 3869792031560542829L ^ i) + olong + ")";
   }

   @Override
   public int hashCode() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/oh.txt]
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/oh.txt]
   }

   @JvmStatic
   public static final void E(int var0, oh var1, CompositeEncoder var2, SerialDescriptor var3, short var4, char var5) {
      long i = ((long)var0 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      int k = xm.a<"m">(-2219605023900736684L, i);
      var2.encodeLongElement(var3, 0, var1.B);
      int j = k;

      label40: {
         label44: {
            try {
               flag = var2.shouldEncodeElementDefault(var3, 1);
               if (j != 0) {
                  break label40;
               }

               if (flag) {
                  break label44;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, -2293554207920298658L, i);
            }

            try {
               if (var1.z != null) {
                  flag = true;
                  break label40;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -2293554207920298658L, i);
            }

            flag = false;
            break label40;
         }

         flag = true;
      }

      try {
         if (flag) {
            var2.encodeNullableSerializableElement(var3, 1, LongSerializer.INSTANCE, var1.z);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2293554207920298658L, i);
      }
   }

   public oh(int param1, long param2, long param4, Long param6, SerializationConstructorMarker param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/oh.txt]
   }

   static {
      long k = a ^ 7157043800944L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int j1 = 0;
      String s = "q$\u00d2\u00cd\u00d2\u0012B\u00a8\u00d5\u00f4(v\u001f\u00df]\u0019B\u00d9\u0083&\u00b90\u00e0r5\u00b6gla[\u00e7\u00b3#\u00d6\u0094\u001f\u0084\u0086M\u000f1!\u00fe\u00a3\u00f7\u00da\u00a7JU\u0086\u00fa\u00d9\u008d{\u00a4L\u0010c\u0092R2N]\u00e9\u00b9q\u00bb\u00e0\u008f\u0095\u00ad\u00ab4";
      int k1 = "q$\u00d2\u00cd\u00d2\u0012B\u00a8\u00d5\u00f4(v\u001f\u00df]\u0019B\u00d9\u0083&\u00b90\u00e0r5\u00b6gla[\u00e7\u00b3#\u00d6\u0094\u001f\u0084\u0086M\u000f1!\u00fe\u00a3\u00f7\u00da\u00a7JU\u0086\u00fa\u00d9\u008d{\u00a4L\u0010c\u0092R2N]\u00e9\u00b9q\u00bb\u00e0\u008f\u0095\u00ad\u00ab4"
         .length();
      char c0 = '8';
      int i1 = -1;

      while (true) {
         byte[] abyte1 = cipher1.doFinal(s.substring(++i1, i1 + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte1).intern();
         byte b0 = -1;
         astring[j1++] = s1;
         if ((i1 += c0) >= k1) {
            b = astring;
            c = new String[2];
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte2[i] = (byte)(k << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
            long j = 6015225779393711583L;
            byte[] abyte = cipher.doFinal(
               new byte[]{(byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j}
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
            S = new sl(null);
            return;
         }

         c0 = s.charAt(i1);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 10163;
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
            throw new RuntimeException("su/catlean/oh", exception);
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
         throw new RuntimeException("su/catlean/oh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
