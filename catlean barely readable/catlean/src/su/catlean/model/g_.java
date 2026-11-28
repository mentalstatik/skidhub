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
// [body not decompilable by Vineflower — bytecode: raw/bytecode/g_.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class g_ implements GeneratedSerializer {
   @NotNull
   public static final g_ K;
   @NotNull
   private static final SerialDescriptor N;
   private static final long a = xf.a(-2847748899926481144L, 4456873527107433446L, MethodHandles.lookup().lookupClass()).a(84235901551572L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private g_() {
   }

   public final void E(long var1, @NotNull Encoder var3, @NotNull s7 var4) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"p">(32440, 9139349031753411684L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"p">(28594, 946643675134131565L ^ var1));
      SerialDescriptor serialdescriptor = N;
      CompositeEncoder compositeencoder = var3.beginStructure(serialdescriptor);
      s7.E(var4, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final s7 e(@NotNull Decoder param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/g_.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return N;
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
      long i = a ^ 20321710284942L;
      long j = i ^ 30003150559439L;
      this.E(j, var1, (s7)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 111492508969506L;
      long j = i ^ 72277635959853L;
      return this.e(var1, j);
   }

   static {
      long l = a ^ 108496864626968L;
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
      String s = "\u00d8\u0017\u00c6a$\u00cd\u00c0\u00c4p\u00bad\u000b\u007ftk\u00de\u0010\u00cbPl\u00d92\u009d\u00fd\u00a7\u0089E\u0089\u00a1\u00951\u009fF\u0010\u000e\u00ee\u0080\u0016\u0001\u00d6\u00a2\u00f4?\u00c2\u0094U\u00f6\u00b1\u00c8\u00d5\u0010\u00a0\u00df9=@\u00c2\u00bc7\u00a7\u00ac\u009a}\u00ec\t9\u00d7";
      int k = "\u00d8\u0017\u00c6a$\u00cd\u00c0\u00c4p\u00bad\u000b\u007ftk\u00de\u0010\u00cbPl\u00d92\u009d\u00fd\u00a7\u0089E\u0089\u00a1\u00951\u009fF\u0010\u000e\u00ee\u0080\u0016\u0001\u00d6\u00a2\u00f4?\u00c2\u0094U\u00f6\u00b1\u00c8\u00d5\u0010\u00a0\u00df9=@\u00c2\u00bc7\u00a7\u00ac\u009a}\u00ec\t9\u00d7"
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
                     K = new g_();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"p">(23879, 5756944401656696159L ^ l), K, 2
                     );
                     plugingeneratedserialdescriptor.addElement(a<"p">(11802, 3370878239291194887L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"p">(26448, 5524714543602202441L ^ l), false);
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

                  s = "\u0094\u0090\u00c2\u00e5)\u00c5\u0091\u00a8\u0010\u00b5\u00a8\u001b\u00be\u00c1\u00e7\n\u0087\u008b\u00b5aa\u0082\u0092\u00c5\u0010\u0081\u00b3\u00c3(\u00ca\u0019\u00eeH!\u00e7\u00c9\u00a3o\u0088\u007f\\";
                  k = "\u0094\u0090\u00c2\u00e5)\u00c5\u0091\u00a8\u0010\u00b5\u00a8\u001b\u00be\u00c1\u00e7\n\u0087\u008b\u00b5aa\u0082\u0092\u00c5\u0010\u0081\u00b3\u00c3(\u00ca\u0019\u00eeH!\u00e7\u00c9\u00a3o\u0088\u007f\\"
                     .length();
                  c0 = 24;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 10910;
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
            throw new RuntimeException("su/catlean/g_", exception);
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
         throw new RuntimeException("su/catlean/g_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
