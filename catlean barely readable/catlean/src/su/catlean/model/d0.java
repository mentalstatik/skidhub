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
public final class d0 {
   @NotNull
   public static final ug m;
   private final int B;
   @NotNull
   private final String Y;
   private static final long a = xf.a(8566995260316025063L, 3171620216469615817L, MethodHandles.lookup().lookupClass()).a(162595362833282L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public d0(int var1, int var2, short var3, @NotNull String var4, int var5) {
      long i = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var4, a<"m">(3389, 5706785939269866770L ^ i));
      super();
      this.B = var1;
      this.Y = var4;
   }

   public final int w() {
      return this.B;
   }

   @NotNull
   public final String I() {
      return this.Y;
   }

   public final int X() {
      return this.B;
   }

   @NotNull
   public final String n() {
      return this.Y;
   }

   @NotNull
   public final d0 g(int var1, long var2, @NotNull String var4) {
      var2 = a ^ var2;
      long l = var2 ^ 15872891030005L;
      int i = (int)((var2 ^ 15872891030005L) >>> 32);
      int j = (int)((var2 ^ 15872891030005L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var4, a<"m">(27710, 1214551417403971543L ^ var2));
      return new d0(var1, i, (short)j, var4, k);
   }

   public static d0 a(d0 var0, int var1, int var2, String var3, char var4, short var5, int var6, Object var7) {
      long i = ((long)var2 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      long j = i ^ 59035666891555L;
      Module[] a_7 = xm.a<"m">(-4913802502530764206L, i);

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
               throw xm.a<"m">(numberformatexception, -4944444858924463763L, i);
            }

            var1 = var0.B;
         }

         k = var6 & 2;
      }

      if (k != 0) {
         var3 = var0.Y;
      }

      return var0.g(var1, j, var3);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 129812802090842L;
      int j = this.B;
      String s = this.Y;
      return a<"m">(1682, 9154805020679287798L ^ i) + j + a<"m">(8147, 6619017083709729462L ^ i) + s + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 82575373409394L;
      int j = Integer.hashCode(this.B);
      return j * (int)e + this.Y.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/d0.txt]
   }

   @JvmStatic
   public static final void s(d0 var0, CompositeEncoder var1, SerialDescriptor var2) {
      var1.encodeIntElement(var2, 0, var0.B);
      var1.encodeStringElement(var2, 1, var0.Y);
   }

   public d0(int var1, char var2, int var3, int var4, String var5, char var6, SerializationConstructorMarker var7) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      if (3 != (3 & var3)) {
         PluginExceptionsKt.throwMissingFieldException(var3, 3, z7.i.getDescriptor());
      }

      super();
      this.B = var4;
      this.Y = var5;
   }

   static {
      long k = a ^ 75496314449411L;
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
      String s = "q\u00ca`\u00c9\u00f4(!\u00cbe\u00d8\u00c5\u00f2o\u009fF\u00ba82\u0003\u0010\u0082\u00a8\u00f7I\u00b0\u00ef\u00dd\u00e0\u00c1\u0094o\u00ae \u00e1\u00cdq\u009d\u00ad\u00a5\u0089\u0015\f\u001e\u0094\u0085\u00f2A4\u00e4]\u00edz\u001e\u0013\u0004J\"\u00b8\u00b9~\u00e5(:\u001fo";
      int j1 = "q\u00ca`\u00c9\u00f4(!\u00cbe\u00d8\u00c5\u00f2o\u009fF\u00ba82\u0003\u0010\u0082\u00a8\u00f7I\u00b0\u00ef\u00dd\u00e0\u00c1\u0094o\u00ae \u00e1\u00cdq\u009d\u00ad\u00a5\u0089\u0015\f\u001e\u0094\u0085\u00f2A4\u00e4]\u00edz\u001e\u0013\u0004J\"\u00b8\u00b9~\u00e5(:\u001fo"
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
                     long j = 7032822827434294424L;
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
                     m = new ug(null);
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

                  s = "\f\u00f8BO\u00d4\u0093\u0097X\u00b1\u00fe;\r\u00a5\u00bf\u00f7o\u0018.\u00d9\u00cfE\u0000\u0089\n\u0019e@\u009f\u00bcP\u00de\u00b7\u0018\u00f3z\u00fa\u001b\u0091\u0099\u0016\u00fd\u00c8\u000e{\u0090\u00a9\u00a1\u001d\u00c9\u0095T\u00ac\u00fe\u0088\u00a1E\u00ae";
                  j1 = "\f\u00f8BO\u00d4\u0093\u0097X\u00b1\u00fe;\r\u00a5\u00bf\u00f7o\u0018.\u00d9\u00cfE\u0000\u0089\n\u0019e@\u009f\u00bcP\u00de\u00b7\u0018\u00f3z\u00fa\u001b\u0091\u0099\u0016\u00fd\u00c8\u000e{\u0090\u00a9\u00a1\u001d\u00c9\u0095T\u00ac\u00fe\u0088\u00a1E\u00ae"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 10252;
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
            throw new RuntimeException("su/catlean/d0", exception);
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
         throw new RuntimeException("su/catlean/d0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
