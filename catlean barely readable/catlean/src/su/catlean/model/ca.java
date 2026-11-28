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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/ca.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class ca implements GeneratedSerializer {
   @NotNull
   public static final ca B;
   @NotNull
   private static final SerialDescriptor y;
   private static final long a = xf.a(4203960119730536291L, 7413274384461282217L, MethodHandles.lookup().lookupClass()).a(269334751892224L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private ca() {
   }

   public final void e(@NotNull Encoder var1, long var2, @NotNull zq var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"u">(14752, 2550688897452646573L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"u">(4217, 520865989368547699L ^ var2));
      SerialDescriptor serialdescriptor = y;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      zq.C(var4, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final zq p(long param1, @NotNull Decoder param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ca.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return y;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      return new KSerializer[]{IntSerializer.INSTANCE, ft.U};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 27160405032614L;
      long j = i ^ 126120070066405L;
      this.e(var1, j, (zq)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 222174106881L;
      long j = i ^ 33410953626722L;
      return this.p(j, var1);
   }

   static {
      long l = a ^ 52283718245029L;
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
      String s = "5\u009f\u00ff%\u00d5\u00cd\u0006u\u00d5\u0090\u0005\u00fa6\u00c0\u00c1\u00b6y\u008e\u00b5\u00d5\u00c5\u008e\r\u008b\u009f\u0000\u00be\bF\u00f3\u00a1\u00f1\u0010J\bP\u00ac\u009f\u009aN\u0096\n~\u008f\u00b4\u00baI\u00fc`\u0010k\u0088\u00d5~\u00b8#\u00b0\u00f9\u000b\u001a>\u00c6CP;\u0011\u0010\u008e|\u000f\u0004?/\u0097rD\u0097\u00f9\u00dc\u0083V(9";
      int k = "5\u009f\u00ff%\u00d5\u00cd\u0006u\u00d5\u0090\u0005\u00fa6\u00c0\u00c1\u00b6y\u008e\u00b5\u00d5\u00c5\u008e\r\u008b\u009f\u0000\u00be\bF\u00f3\u00a1\u00f1\u0010J\bP\u00ac\u009f\u009aN\u0096\n~\u008f\u00b4\u00baI\u00fc`\u0010k\u0088\u00d5~\u00b8#\u00b0\u00f9\u000b\u001a>\u00c6CP;\u0011\u0010\u008e|\u000f\u0004?/\u0097rD\u0097\u00f9\u00dc\u0083V(9"
         .length();
      char c0 = ' ';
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
                     c = new String[6];
                     B = new ca();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"u">(2052, 8012227545676107481L ^ l), B, 2
                     );
                     plugingeneratedserialdescriptor.addElement(a<"u">(30678, 5685188772373147919L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"u">(18437, 7156219818500951773L ^ l), false);
                     y = plugingeneratedserialdescriptor;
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

                  s = "\u00fd\u00e7[=\u00eb\u00cf5P\u00df\u00f1\u00b1\u00a4\u00d6/@\u0017\u0018\u00e7\u00c8\u00b4\u008b\u00f5\u0087w(>\u00c0_'\u0086\u00e3/\u009a\u00f1\r\u0092d.v(\u00af";
                  k = "\u00fd\u00e7[=\u00eb\u00cf5P\u00df\u00f1\u00b1\u00a4\u00d6/@\u0017\u0018\u00e7\u00c8\u00b4\u008b\u00f5\u0087w(>\u00c0_'\u0086\u00e3/\u009a\u00f1\r\u0092d.v(\u00af"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 5965;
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
            throw new RuntimeException("su/catlean/ca", exception);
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
         throw new RuntimeException("su/catlean/ca" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
