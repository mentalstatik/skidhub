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
import su.catlean.net.su;

@Serializable
public final class zq {
   @NotNull
   public static final s2 x;
   private final int z;
   @NotNull
   private final dh Y;
   private static final long a = xf.a(-4262452331604724046L, 5371184389602156181L, MethodHandles.lookup().lookupClass()).a(157197136540259L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public zq(int var1, @NotNull dh var2, long var3) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var2, a<"q">(7376, 3034915484877524447L ^ var3));
      super();
      this.z = var1;
      this.Y = var2;
   }

   public final int I() {
      return this.z;
   }

   @NotNull
   public final dh l() {
      return this.Y;
   }

   public final int J() {
      return this.z;
   }

   @NotNull
   public final dh O() {
      return this.Y;
   }

   @NotNull
   public final zq M(int var1, @NotNull dh var2, short var3, int var4, char var5) {
      long i = ((long)var3 << 48 | (long)var4 << 32 >>> 16 | (long)var5 << 48 >>> 48) ^ a;
      long j = i ^ 133689051822156L;
      Intrinsics.checkNotNullParameter(var2, a<"q">(3047, 7804261154897903234L ^ i));
      return new zq(var1, var2, j);
   }

   public static zq W(zq var0, int var1, long var2, dh var4, int var5, Object var6) {
      var2 = a ^ var2;
      long i1 = var2 ^ 12207238552286L;
      int i = (int)((var2 ^ 12207238552286L) >>> 48);
      int j = (int)((var2 ^ 12207238552286L) << 16 >>> 32);
      int k = (int)(i1 << 48 >>> 48);
      Module[] a_7 = xm.a<"m">(-2470039525655112668L, var2);

      int l;
      label25: {
         label24: {
            try {
               l = var5 & 1;
               if (a_7 == null) {
                  break label25;
               }

               if (l == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -2498554102859106590L, var2);
            }

            var1 = var0.z;
         }

         l = var5 & 2;
      }

      if (l != 0) {
         var4 = var0.Y;
      }

      return var0.M(var1, var4, (short)i, j, (char)k);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 72197744608864L;
      int j = this.z;
      dh dh = this.Y;
      return a<"q">(5746, 6262777088076784426L ^ i) + j + a<"q">(20874, 7201863717136131281L ^ i) + dh + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 53152719152134L;
      int j = Integer.hashCode(this.z);
      return j * (int)e + this.Y.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zq.txt]
   }

   @JvmStatic
   public static final void C(zq var0, CompositeEncoder var1, SerialDescriptor var2) {
      var1.encodeIntElement(var2, 0, var0.z);
      var1.encodeSerializableElement(var2, 1, ft.U, var0.Y);
   }

   public zq(long var1, int var3, int var4, dh var5, SerializationConstructorMarker var6) {
      var1 = a ^ var1;
      if (3 != (3 & var3)) {
         PluginExceptionsKt.throwMissingFieldException(var3, 3, ca.B.getDescriptor());
      }

      super();
      this.z = var4;
      this.Y = var5;
   }

   static {
      long k = a ^ 110203003544384L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int i1 = 0;
      String s = "7\u008b\u00ae\u0094|>C>+\u0003^\u0093\u00e9\u00f8g`\u00f4\u0081Dh\u0013\u0015\u00e39 I\u00da\u001dq\u00c3ZL\u00f0\u009da\u0088\u0001N\u00f8c\u00af\u00b3\u00e4p\u00ac\u00c7t\u00ecE\u0016\\\u0099\u00d9i6\u0003\u008d";
      int j1 = "7\u008b\u00ae\u0094|>C>+\u0003^\u0093\u00e9\u00f8g`\u00f4\u0081Dh\u0013\u0015\u00e39 I\u00da\u001dq\u00c3ZL\u00f0\u009da\u0088\u0001N\u00f8c\u00af\u00b3\u00e4p\u00ac\u00c7t\u00ecE\u0016\\\u0099\u00d9i6\u0003\u008d"
         .length();
      char c0 = 24;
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
                     c = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -6260806305870073465L;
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
                     x = new s2(null);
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

                  s = "\u00fd\u001a\u00c5_\u009d:\u00f9^N\u0018\u009a\u00a4m\u00ca:D\u00a3-\u0091\u00ae\u00c6\u008f\u00028\u0006\u0080[\u009e\u00b35D<\u0018\u00164Am0C\u00e4\u008d\u00eah\u00e9\u0095\u00a5Y\u00f0\u00a0\u00da\u0006\u0095aGO\u0003F";
                  j1 = "\u00fd\u001a\u00c5_\u009d:\u00f9^N\u0018\u009a\u00a4m\u00ca:D\u00a3-\u0091\u00ae\u00c6\u008f\u00028\u0006\u0080[\u009e\u00b35D<\u0018\u00164Am0C\u00e4\u008d\u00eah\u00e9\u0095\u00a5Y\u00f0\u00a0\u00da\u0006\u0095aGO\u0003F"
                     .length();
                  c0 = ' ';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 28444;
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
            throw new RuntimeException("su/catlean/zq", exception);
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
         throw new RuntimeException("su/catlean/zq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
