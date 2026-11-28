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
// [body not decompilable by Vineflower — bytecode: raw/bytecode/uc.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class uc implements GeneratedSerializer {
   @NotNull
   public static final uc Y;
   @NotNull
   private static final SerialDescriptor a;
   private static final long b = xf.a(8427813436433294767L, -1049047754361380513L, MethodHandles.lookup().lookupClass()).a(155274069573814L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private uc() {
   }

   public final void s(char var1, @NotNull Encoder var2, @NotNull oe var3, long var4) {
      long i = ((long)var1 << 48 | var4 << 16 >>> 16) ^ b;
      Intrinsics.checkNotNullParameter(var2, a<"n">(11450, 1977745552560707547L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"n">(32336, 3728225832514389296L ^ i));
      SerialDescriptor serialdescriptor = a;
      CompositeEncoder compositeencoder = var2.beginStructure(serialdescriptor);
      oe.F(var3, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final oe m(long param1, @NotNull Decoder param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/uc.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return a;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      Lazy[] alazy = oe.P();
      return new KSerializer[]{StringSerializer.INSTANCE, (KSerializer)alazy[1].getValue()};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = b ^ 51710946730173L;
      int j = (int)((i ^ 458881445875L) >>> 48);
      long k = (i ^ 458881445875L) << 16 >>> 16;
      this.s((char)j, var1, (oe)var2, k);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = b ^ 128034548567157L;
      long j = i ^ 888297430520L;
      return this.m(j, var1);
   }

   static {
      long l = b ^ 80158755856157L;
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
      String s = "Z\u00f0\u00b3.U\u00db\u00c6\t\b\u00d5/\u00e2bCbTK\u0094\u00c6\u001e\u000f\u00d4\u00af\u0004\u00b5\u0086\u001c3\u00cb\u0090i'\u0010'L\u00d6\u00e2\u0005zz\u00fd\u0095\u00c2U3\u0082\u0004\u001d\u00b8\u0010\u00ddIP\u00a8\u00ee\u00b5\u009f,\u00b8\u001as\u00d7\u0016\u00bb\u0098\u00a8\u0010K\u00ed\u009b\u00c6\u0000.\fp\u000e\u0014\u008bg\u00da\u009b\u001ba";
      int k = "Z\u00f0\u00b3.U\u00db\u00c6\t\b\u00d5/\u00e2bCbTK\u0094\u00c6\u001e\u000f\u00d4\u00af\u0004\u00b5\u0086\u001c3\u00cb\u0090i'\u0010'L\u00d6\u00e2\u0005zz\u00fd\u0095\u00c2U3\u0082\u0004\u001d\u00b8\u0010\u00ddIP\u00a8\u00ee\u00b5\u009f,\u00b8\u001as\u00d7\u0016\u00bb\u0098\u00a8\u0010K\u00ed\u009b\u00c6\u0000.\fp\u000e\u0014\u008bg\u00da\u009b\u001ba"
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
                     c = astring;
                     d = new String[6];
                     Y = new uc();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"n">(8658, 7437776719165227025L ^ l), Y, 2
                     );
                     plugingeneratedserialdescriptor.addElement(a<"n">(7502, 3823016458448092296L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"n">(22178, 450597880250660709L ^ l), false);
                     a = plugingeneratedserialdescriptor;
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

                  s = "f\u008e\u00fdM7\u00dcWy\u00e4\u00c2\u0001\u00e6\u0016\u00b5A!tcl\u00d1\u00ec\u00e6\u00caX\u00bc\u00fe&\u0082\u0093=\u008d\u00a4\u0010\u00194\u00a3\u00c4\u00e5-\u0090i\u00e0A\u0001\u00e0\u00a8\u00c5\u00f9y";
                  k = "f\u008e\u00fdM7\u00dcWy\u00e4\u00c2\u0001\u00e6\u0016\u00b5A!tcl\u00d1\u00ec\u00e6\u00caX\u00bc\u00fe&\u0082\u0093=\u008d\u00a4\u0010\u00194\u00a3\u00c4\u00e5-\u0090i\u00e0A\u0001\u00e0\u00a8\u00c5\u00f9y"
                     .length();
                  c0 = ' ';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 13356;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/uc", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/uc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
