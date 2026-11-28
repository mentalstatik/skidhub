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
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/no.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class no implements GeneratedSerializer {
   @NotNull
   public static final no K;
   @NotNull
   private static final SerialDescriptor k;
   private static final long a = xf.a(5785146017745696356L, 7834629017129421497L, MethodHandles.lookup().lookupClass()).a(132341292813221L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private no() {
   }

   public final void z(@NotNull Encoder var1, @NotNull lm var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 84192783121581L;
      Intrinsics.checkNotNullParameter(var1, a<"v">(25485, 4608036812585435828L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"v">(32380, 8241710593171038019L ^ var3));
      SerialDescriptor serialdescriptor = k;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      lm.d(var2, compositeencoder, i, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final lm r(@NotNull Decoder param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/no.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return k;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      Lazy[] alazy = lm.i();
      return new KSerializer[]{StringSerializer.INSTANCE, (KSerializer)alazy[1].getValue()};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 14403418019941L;
      long j = i ^ 128202804129485L;
      this.z(var1, (lm)var2, j);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 20605183307954L;
      long j = i ^ 61165401335546L;
      return this.r(var1, j);
   }

   static {
      long l = a ^ 12995952035451L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int j = 0;
      String s = "@+L\u00a1\u001b\u001a8\u00f4\u0083~p\u0018\u0088\u00b0]o\u0018\u00d3\u009d7\u0086\u00e0(\u00f0\u00a0\t\u00b1g/<\u00d3\nH\u00813\u00b6k\u0080\u00b5\u00aa\u008b\u0010\u00b81\u00cc\n\u009a\u00f4\u00bb\u008fN\u00d8\u0003\u00eblQ\u00ef\u00f5\u0010\u0018c\u00ee\u0096\u00b0\u00a9\u00be<\u009b\u00fa`\u00b7)\u00a40\u007f";
      int kx = "@+L\u00a1\u001b\u001a8\u00f4\u0083~p\u0018\u0088\u00b0]o\u0018\u00d3\u009d7\u0086\u00e0(\u00f0\u00a0\t\u00b1g/<\u00d3\nH\u00813\u00b6k\u0080\u00b5\u00aa\u008b\u0010\u00b81\u00cc\n\u009a\u00f4\u00bb\u008fN\u00d8\u0003\u00eblQ\u00ef\u00f5\u0010\u0018c\u00ee\u0096\u00b0\u00a9\u00be<\u009b\u00fa`\u00b7)\u00a40\u007f"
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
                  astring[j++] = s2;
                  if ((i1 += c0) >= kx) {
                     b = astring;
                     c = new String[6];
                     K = new no();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"v">(20661, 1153363786528363224L ^ l), K, 2
                     );
                     plugingeneratedserialdescriptor.addElement(a<"v">(26143, 2600046208515974257L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"v">(28174, 2926261939137719394L ^ l), true);
                     k = plugingeneratedserialdescriptor;
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < kx) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u008d\u00c1d\u00efx\u00f7lo\u00c1\\\u00de\\\u008a\u00b1@E\u0010\u009d8Gjy4\u0014\u00ddK\u00d0\u000b\u00a0n\u0087&K";
                  kx = "\u008d\u00c1d\u00efx\u00f7lo\u00c1\\\u00de\\\u008a\u00b1@E\u0010\u009d8Gjy4\u0014\u00ddK\u00d0\u000b\u00a0n\u0087&K".length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   private static UnknownFieldException a(UnknownFieldException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 22420;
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
            throw new RuntimeException("su/catlean/no", exception);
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
         throw new RuntimeException("su/catlean/no" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
