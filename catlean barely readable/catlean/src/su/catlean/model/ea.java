package su.catlean.model;

import java.lang.annotation.Annotation;
import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import org.jetbrains.annotations.NotNull;

public final class ea {
   static final ea N;
   private static final long a = xf.a(6622228450456028673L, 5056437098254303129L, MethodHandles.lookup().lookupClass()).a(174534016386157L);
   private static final String b;

   private ea() {
   }

   @NotNull
   public final KSerializer R(int var1, char var2, short var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      String s = b;
      KClass kclass = Reflection.getOrCreateKotlinClass(ze.class);
      KClass[] akclass = new KClass[]{
         Reflection.getOrCreateKotlinClass(v4.class), Reflection.getOrCreateKotlinClass(vx.class), Reflection.getOrCreateKotlinClass(tw.class)
      };
      KSerializer[] akserializer = new KSerializer[]{zu.y, la.a, n4.L};
      return new SealedClassSerializer(s, kclass, akclass, akserializer, new Annotation[0]);
   }

   static {
      long i = a ^ 111001674671978L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\n5)L\u009c\u008c\u00d3'5\u00fb\u00ce\u00d3\u00f0l*\u00ea".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
      N = new ea();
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
}
