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
// [body not decompilable by Vineflower — bytecode: raw/bytecode/iy.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class iy implements GeneratedSerializer {
   @NotNull
   public static final iy E;
   @NotNull
   private static final SerialDescriptor U;
   private static final long a = xf.a(-5284819248624407380L, -5893448687417108402L, MethodHandles.lookup().lookupClass()).a(140400654871860L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private iy() {
   }

   public final void R(@NotNull Encoder var1, long var2, @NotNull wx var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"f">(8343, 645942743702183764L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"f">(5751, 1714964197899151799L ^ var2));
      SerialDescriptor serialdescriptor = U;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      wx.e(var4, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final wx R(short param1, long param2, @NotNull Decoder param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/iy.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return U;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      Lazy[] alazy = wx.P();
      return new KSerializer[]{StringSerializer.INSTANCE, (KSerializer)alazy[1].getValue()};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 127824422471892L;
      long j = i ^ 113207610556521L;
      this.R(var1, j, (wx)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 8321297402026L;
      int j = (int)((i ^ 48086678098163L) >>> 48);
      long k = (i ^ 48086678098163L) << 16 >>> 16;
      return this.R((short)j, k, var1);
   }

   static {
      long l = a ^ 128877032258937L;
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
      String s = "\u00c1l\u009b\u00af#\u00ab\u0019\u0091]*\n\u00f47\u00b6\u0086\u00c5\u0018\u00d2\u008f\b\u00b0\u0017h\u00e3\u009b\u00d6H\u00ab!\u00dc\u0010?\u00f1\u0097\u0084\"A\u00f0\u00cf\u00c6\u00e2\u0010]\u00d6\u00b4&)\u00c2E\u0010\u0081\u00e8\u00af\u0082\u00b8\u0087\u00e8\u00c0\u0010vZ,\u00ca\u00fbC\u00dcU%\u00f7\u00e3\u0095`k-\u00f1";
      int k = "\u00c1l\u009b\u00af#\u00ab\u0019\u0091]*\n\u00f47\u00b6\u0086\u00c5\u0018\u00d2\u008f\b\u00b0\u0017h\u00e3\u009b\u00d6H\u00ab!\u00dc\u0010?\u00f1\u0097\u0084\"A\u00f0\u00cf\u00c6\u00e2\u0010]\u00d6\u00b4&)\u00c2E\u0010\u0081\u00e8\u00af\u0082\u00b8\u0087\u00e8\u00c0\u0010vZ,\u00ca\u00fbC\u00dcU%\u00f7\u00e3\u0095`k-\u00f1"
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
                     c = new String[6];
                     E = new iy();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"f">(11294, 2942272281961075599L ^ l), E, 2
                     );
                     plugingeneratedserialdescriptor.addElement(a<"f">(2367, 7507472198649853611L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"f">(30436, 8733190273559742833L ^ l), false);
                     U = plugingeneratedserialdescriptor;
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

                  s = "\u00d0\u0099:\u00b3\u00ab\u00f7\u00f8\u001dU?<\u00e0\u00ceps\u009f\u0010\u00bdk\u001c\u0090\u00d5\u00f6\u00ce\u0087(\u0004\u00d2;\u00ee-\u00c2M";
                  k = "\u00d0\u0099:\u00b3\u00ab\u00f7\u00f8\u001dU?<\u00e0\u00ceps\u009f\u0010\u00bdk\u001c\u0090\u00d5\u00f6\u00ce\u0087(\u0004\u00d2;\u00ee-\u00c2M"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 30590;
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
            throw new RuntimeException("su/catlean/iy", exception);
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
         throw new RuntimeException("su/catlean/iy" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
