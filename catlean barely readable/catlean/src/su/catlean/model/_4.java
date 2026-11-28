package su.catlean.model;

import java.awt.Color;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

final class _4 implements KSerializer {
   @NotNull
   private final SerialDescriptor V;
   private static final long a = xf.a(-3716077959596372170L, 1563341213445648462L, MethodHandles.lookup().lookupClass()).a(157292361697006L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public _4(int var1, short var2, char var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super();
      this.V = SerialDescriptorsKt.PrimitiveSerialDescriptor(a<"k">(31180, 1953978915552871293L ^ i), PrimitiveKind.INT.INSTANCE);
   }

   @NotNull
   @Override
   public SerialDescriptor getDescriptor() {
      return this.V;
   }

   public void R(@NotNull Encoder var1, long var2, @NotNull Color var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"k">(11362, 2249179103382725434L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"k">(18023, 4170026368086935870L ^ var2));
      var1.encodeInt(var4.getRGB());
   }

   @NotNull
   public Color D(int var1, byte var2, int var3, @NotNull Decoder var4) {
      long i = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ a;
      Intrinsics.checkNotNullParameter(var4, a<"k">(11959, 974756508190089014L ^ i));
      return new Color(var4.decodeInt(), true);
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 85047633512582L;
      long j = i ^ 64404292124833L;
      this.R(var1, j, (Color)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 58344146140850L;
      long i1 = i ^ 137123248097359L;
      int j = (int)((i ^ 137123248097359L) >>> 32);
      int k = (int)((i ^ 137123248097359L) << 32 >>> 56);
      int l = (int)(i1 << 40 >>> 40);
      return this.D(j, (byte)k, l, var1);
   }

   static {
      long i = a ^ 64467715202911L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int k = 0;
      String s = "K}\u00b2v\u00fc\u00c0\r\u00e1\u0094\u00f8\u0099\u00c5&]\u0091\u00e6\u0010\u00c1\u0095k\u00d3@\u00c2\u00a0\u00a3\"\u00b6\u00f7\u00b1\"Jv\u00a2";
      int l = "K}\u00b2v\u00fc\u00c0\r\u00e1\u0094\u00f8\u0099\u00c5&]\u0091\u00e6\u0010\u00c1\u0095k\u00d3@\u00c2\u00a0\u00a3\"\u00b6\u00f7\u00b1\"Jv\u00a2"
         .length();
      char c0 = 16;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[k++] = s2;
                  if ((i1 += c0) >= l) {
                     b = astring;
                     c = new String[4];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[k++] = s2;
                  if ((i1 += c0) < l) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "Y\u000f\u0092W\u0012\u0096\u008f\u00e7\u00e1x|A\u00d8\u00e28\u00ed\u0010\u00ca\u00e8\n\u00d3\u00a8\u008c\u0010\u00b0\u00ec\u00db\u0017\u00021\u0090\u00f2\u00b7";
                  l = "Y\u000f\u0092W\u0012\u0096\u008f\u00e7\u00e1x|A\u00d8\u00e28\u00ed\u0010\u00ca\u00e8\n\u00d3\u00a8\u008c\u0010\u00b0\u00ec\u00db\u0017\u00021\u0090\u00f2\u00b7"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 1917;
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
            throw new RuntimeException("su/catlean/_4", exception);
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
         throw new RuntimeException("su/catlean/_4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
