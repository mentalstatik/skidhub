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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/z7.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class z7 implements GeneratedSerializer {
   @NotNull
   public static final z7 i;
   @NotNull
   private static final SerialDescriptor J;
   private static final long a = xf.a(2064385231658735162L, 3247619175595429718L, MethodHandles.lookup().lookupClass()).a(112257710018588L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private z7() {
   }

   public final void G(@NotNull Encoder var1, @NotNull d0 var2, long var3) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"p">(24880, 4656204954926348763L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"p">(31235, 3127917959334748905L ^ var3));
      SerialDescriptor serialdescriptor = J;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      d0.s(var2, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final d0 I(long param1, @NotNull Decoder param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/z7.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return J;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      return new KSerializer[]{IntSerializer.INSTANCE, StringSerializer.INSTANCE};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long ix = a ^ 54497089377040L;
      long j = ix ^ 38049184565939L;
      this.G(var1, (d0)var2, j);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long ix = a ^ 58050614514277L;
      long j = ix ^ 28005698220718L;
      return this.I(j, var1);
   }

   static {
      long l = a ^ 13201377705158L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int ix = 1; ix < 8; ix++) {
         abyte1[ix] = (byte)(l << ix * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "\u0019\u008e\u0096\u00d4&nR\u00f0\u0087\u00a9\u00b8\u00cc\u00f1\u00d0\u00d8\u00f6\u00a8\u0090\u008b\u00c2+\u00fc\u00c1\u00cc\u008b\u0000\u00e7\u0098\u009bm\u0087\u0099\u0018\u00cd\u00cf$\u00c0b%\u00dfy<%\u000f\u00b3c\u00a3p\u00d3Lg8\u00c8x\u00a5\u00dd\u00e2\u0010\u00e45\u00ea\u0016\u0010B\u00f4R\u00df\u000ec\u0015\u008f\u00f6\u0084\u00e2";
      int k = "\u0019\u008e\u0096\u00d4&nR\u00f0\u0087\u00a9\u00b8\u00cc\u00f1\u00d0\u00d8\u00f6\u00a8\u0090\u008b\u00c2+\u00fc\u00c1\u00cc\u008b\u0000\u00e7\u0098\u009bm\u0087\u0099\u0018\u00cd\u00cf$\u00c0b%\u00dfy<%\u000f\u00b3c\u00a3p\u00d3Lg8\u00c8x\u00a5\u00dd\u00e2\u0010\u00e45\u00ea\u0016\u0010B\u00f4R\u00df\u000ec\u0015\u008f\u00f6\u0084\u00e2"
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
                     c = new String[5];
                     i = new z7();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"p">(11102, 8020740462789328116L ^ l), i, 2
                     );
                     plugingeneratedserialdescriptor.addElement("v", false);
                     plugingeneratedserialdescriptor.addElement(a<"p">(31070, 5198974739781332725L ^ l), false);
                     J = plugingeneratedserialdescriptor;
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

                  s = "\u00de.\t\u00ce\u00c4zf\u00f5X\u00c18Q\u00a1~e\u00cf\u0010}\u00f7/\u00b4M\u00aaP+R\u00c4w\u008e\u000ej\u0011\u00b8";
                  k = "\u00de.\t\u00ce\u00c4zf\u00f5X\u00c18Q\u00a1~e\u00cf\u0010}\u00f7/\u00b4M\u00aaP+R\u00c4w\u008e\u000ej\u0011\u00b8".length();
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
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 331;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/z7", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/z7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
