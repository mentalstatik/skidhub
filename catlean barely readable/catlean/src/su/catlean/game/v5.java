package su.catlean.game;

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
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;

final class v5 implements KSerializer {
   @NotNull
   private final SerialDescriptor G;
   private static final long a = xf.a(4793539512539583985L, -5331410340457484759L, MethodHandles.lookup().lookupClass()).a(139746274139510L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public v5(char var1, char var2, int var3) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      super();
      this.G = SerialDescriptorsKt.PrimitiveSerialDescriptor(a<"t">(31092, 3182589502700629000L ^ i), PrimitiveKind.STRING.INSTANCE);
   }

   @NotNull
   @Override
   public SerialDescriptor getDescriptor() {
      return this.G;
   }

   @NotNull
   public Item R(long param1, char param3, @NotNull Decoder param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/v5.txt]
   }

   public void c(@NotNull Encoder var1, long var2, @NotNull Item var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"t">(16124, 8400465661357025456L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"t">(21352, 6933133103678358821L ^ var2));
      String s = var4.getDescriptionId();
      Intrinsics.checkNotNullExpressionValue(s, a<"t">(24744, 3778324117722314465L ^ var2));
      var1.encodeString(s);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 132438853173821L;
      long j = (i ^ 30443085923952L) >>> 16;
      int k = (int)((i ^ 30443085923952L) << 48 >>> 48);
      return this.R(j, (char)k, var1);
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 57735474909537L;
      long j = i ^ 34498262227139L;
      this.c(var1, j, (Item)var2);
   }

   static {
      long i = a ^ 124389515668728L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int k = 0;
      String s = "<lG\u00adF=\u00e9s\u00b2\u00cd\u00c7F\u0012|\u0007\u00e1(g\u00c0\u00c8\u00f9\u00ab.ti#\u00cd\u00e4\u00e8KA\u00e3\u00e9\u0015%V\\\u0092\u0089\u0011\u00a8\u00d8\u00ea\u0091\u001b\u00e9~Dy\u00af\u0086\u000f\u00ab\u00ba\u0000k4\u0010o\u00bc\u0096\u00e6\u0012\u00b8\u00f1\u0092H\u00df\u00e7\u00b6@\u00d1z?\u0010\u0014S\u008a\u0087\u00ad\u00f2\u00cb\u00b5\u00afDR\u0083\u00cf\u008b\u0013\u00dc\u0010\u00cf\u00bac\u00f2\u0093<\u00aen\u00c0\\\u00fa\u001f\u00a0\u009c\u00b3\u00b3";
      int l = "<lG\u00adF=\u00e9s\u00b2\u00cd\u00c7F\u0012|\u0007\u00e1(g\u00c0\u00c8\u00f9\u00ab.ti#\u00cd\u00e4\u00e8KA\u00e3\u00e9\u0015%V\\\u0092\u0089\u0011\u00a8\u00d8\u00ea\u0091\u001b\u00e9~Dy\u00af\u0086\u000f\u00ab\u00ba\u0000k4\u0010o\u00bc\u0096\u00e6\u0012\u00b8\u00f1\u0092H\u00df\u00e7\u00b6@\u00d1z?\u0010\u0014S\u008a\u0087\u00ad\u00f2\u00cb\u00b5\u00afDR\u0083\u00cf\u008b\u0013\u00dc\u0010\u00cf\u00bac\u00f2\u0093<\u00aen\u00c0\\\u00fa\u001f\u00a0\u009c\u00b3\u00b3"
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
                     c = new String[7];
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

                  s = "v\u0088\u00af\u009c}\u00de\u00fb\u00d8\u008b\u00b5\u0083\u0082(j\u009f\u00c8\u0010Z:Y\u00d6\u00b0\u0086$9\u00ff\u00f8g\u00acr\u0093\u0080\u001d";
                  l = "v\u0088\u00af\u009c}\u00de\u00fb\u00d8\u008b\u00b5\u0083\u0082(j\u009f\u00c8\u0010Z:Y\u00d6\u00b0\u0086$9\u00ff\u00f8g\u00acr\u0093\u0080\u001d"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 8170;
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
            throw new RuntimeException("su/catlean/v5", exception);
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
         throw new RuntimeException("su/catlean/v5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
