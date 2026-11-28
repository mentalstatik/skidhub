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
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/c.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class c implements GeneratedSerializer {
   @NotNull
   public static final c v;
   @NotNull
   private static final SerialDescriptor N;
   private static final long a = xf.a(-6329045424529749115L, -2586578289297616830L, MethodHandles.lookup().lookupClass()).a(197395929955651L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private c() {
   }

   public final void I(@NotNull Encoder var1, long var2, @NotNull is var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"v">(21923, 6032577953298036632L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"v">(2956, 638212742872230320L ^ var2));
      SerialDescriptor serialdescriptor = N;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      is.e(var4, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final is a(short param1, @NotNull Decoder param2, int param3, short param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/c.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return N;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      Lazy[] alazy = is.g();
      return new KSerializer[]{(KSerializer)alazy[0].getValue()};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 91363433780607L;
      long j = i ^ 119908575156793L;
      this.I(var1, j, (is)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 57364339715088L;
      long i1 = i ^ 13224419342621L;
      int j = (int)((i ^ 13224419342621L) >>> 48);
      int k = (int)((i ^ 13224419342621L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);
      return this.a((short)j, var1, k, (short)l);
   }

   static {
      long l = a ^ 107687733345881L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "P\u00a9\u00b1p\u000e@\u000e\u0010\u00de\u0093\u0018C\u009cG\u00b6\u00d9 \u001d\u00c1HG<\u00d9\u00b4\u00e8\u00b0`\u0012T^\u0080\u00c8h\u00a6\u0016g\u0099V\fdU6\u0002\u00c6FU\u00ea\u0087>\u0010\u00ces\u0097\u00a9S\u00b3\u00be\u00be}?\u001eF\u0017\u00edy}";
      int k = "P\u00a9\u00b1p\u000e@\u000e\u0010\u00de\u0093\u0018C\u009cG\u00b6\u00d9 \u001d\u00c1HG<\u00d9\u00b4\u00e8\u00b0`\u0012T^\u0080\u00c8h\u00a6\u0016g\u0099V\fdU6\u0002\u00c6FU\u00ea\u0087>\u0010\u00ces\u0097\u00a9S\u00b3\u00be\u00be}?\u001eF\u0017\u00edy}"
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
                  if ((i1 += c0) >= k) {
                     b = astring;
                     c = new String[5];
                     v = new c();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"v">(12423, 1913237364812140667L ^ l), v, 1
                     );
                     plugingeneratedserialdescriptor.addElement(a<"v">(18866, 6176223311750277455L ^ l), false);
                     N = plugingeneratedserialdescriptor;
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u00a0\u00cbK\u00f0*z\u0093 \u00b3(\u00112\u00dd\u00c7\u00b7\u00e2\u0010\u00d9\u00bf\u000e\u00ea\u00e9\u009f\u00fdo\u009c}}zd\u008e\u0096\u0013";
                  k = "\u00a0\u00cbK\u00f0*z\u0093 \u00b3(\u00112\u00dd\u00c7\u00b7\u00e2\u0010\u00d9\u00bf\u000e\u00ea\u00e9\u009f\u00fdo\u009c}}zd\u008e\u0096\u0013"
                     .length();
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 28025;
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
            throw new RuntimeException("su/catlean/c", exception);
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
         throw new RuntimeException("su/catlean/c" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
