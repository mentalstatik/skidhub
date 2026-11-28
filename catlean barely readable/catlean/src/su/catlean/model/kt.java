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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/kt.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class kt implements GeneratedSerializer {
   @NotNull
   public static final kt a;
   @NotNull
   private static final SerialDescriptor G;
   private static final long b = xf.a(7554182777902266013L, -1264332832258227871L, MethodHandles.lookup().lookupClass()).a(222462378292864L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private kt() {
   }

   public final void o(@NotNull Encoder var1, long var2, @NotNull uj var4) {
      var2 = b ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"w">(31945, 8990523055600785459L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"w">(31682, 3492191154870083390L ^ var2));
      SerialDescriptor serialdescriptor = G;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      uj.t(var4, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final uj z(long param1, @NotNull Decoder param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kt.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return G;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = b ^ 118674045639028L;
      long j = i ^ 85274590533795L;
      this.o(var1, j, (uj)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = b ^ 65154653036029L;
      long j = i ^ 69033982395938L;
      return this.z(j, var1);
   }

   static {
      long l = b ^ 93071218075489L;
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
      String s = "2v\u00c88\u00ea\u009d\u008d\u00a8e\u00c5\u00bc\u0081\u00edI2C \u00ab\u00e8?\u00d4>\u00d3\u00d0\u00ed\n\u00cdk.\u00eb\u00f6\u0004\u001b>\u009fJ\u00dcE\u00b6[\u009fv\u00c8u4\u009f\u00eekA\u0010\u0093\u008fK\u0004\u0092\u00f2\u00ffA\u00c4\u00e9\u0006\u00e1G\u00c3\u00ee\u00b2\u0010\u00b2>1\u008c\u00d0\u00bf,<\u00c2\u00a4\u0017\u0093\u00fc@\u009c\u009b";
      int k = "2v\u00c88\u00ea\u009d\u008d\u00a8e\u00c5\u00bc\u0081\u00edI2C \u00ab\u00e8?\u00d4>\u00d3\u00d0\u00ed\n\u00cdk.\u00eb\u00f6\u0004\u001b>\u009fJ\u00dcE\u00b6[\u009fv\u00c8u4\u009f\u00eekA\u0010\u0093\u008fK\u0004\u0092\u00f2\u00ffA\u00c4\u00e9\u0006\u00e1G\u00c3\u00ee\u00b2\u0010\u00b2>1\u008c\u00d0\u00bf,<\u00c2\u00a4\u0017\u0093\u00fc@\u009c\u009b"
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
                     c = astring;
                     d = new String[6];
                     a = new kt();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"w">(20832, 6657387064733957251L ^ l), a, 2
                     );
                     plugingeneratedserialdescriptor.addElement(a<"w">(10022, 6223831162802965191L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"w">(14772, 8576064952583001174L ^ l), false);
                     G = plugingeneratedserialdescriptor;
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

                  s = "\u00ab%\u0000Y\u001e<v\u00b4\u00e3Tu\u00fb\u0083\u00cf\u00eaM\u0010\u00a3A\u008dT\u00dd\u00c4\u008c\f3p\n5\u0098\u00f1\u00af\u008e";
                  k = "\u00ab%\u0000Y\u001e<v\u00b4\u00e3Tu\u00fb\u0083\u00cf\u00eaM\u0010\u00a3A\u008dT\u00dd\u00c4\u008c\f3p\n5\u0098\u00f1\u00af\u008e"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 25897;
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
            throw new RuntimeException("su/catlean/kt", exception);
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
         throw new RuntimeException("su/catlean/kt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
