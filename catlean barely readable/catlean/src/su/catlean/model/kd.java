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
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/kd.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class kd implements GeneratedSerializer {
   @NotNull
   public static final kd o;
   @NotNull
   private static final SerialDescriptor N;
   private static final long a = xf.a(109605293199336052L, -1620620823661499089L, MethodHandles.lookup().lookupClass()).a(216952070657279L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private kd() {
   }

   public final void Q(@NotNull Encoder var1, @NotNull oh var2, int var3, int var4, byte var5) {
      long i = ((long)var3 << 32 | (long)var4 << 40 >>> 32 | (long)var5 << 56 >>> 56) ^ a;
      long i1 = i ^ 36450165669293L;
      int j = (int)((i ^ 36450165669293L) >>> 32);
      int k = (int)((i ^ 36450165669293L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"k">(9346, 7044983734972361336L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"k">(28034, 3889090696693867391L ^ i));
      SerialDescriptor serialdescriptor = N;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      oh.E(j, var2, compositeencoder, serialdescriptor, (short)k, (char)l);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final oh r(@NotNull Decoder param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kd.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return N;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      return new KSerializer[]{LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE)};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 116997897455576L;
      long i1 = i ^ 130716275914898L;
      int j = (int)((i ^ 130716275914898L) >>> 32);
      int k = (int)((i ^ 130716275914898L) << 32 >>> 40);
      int l = (int)(i1 << 56 >>> 56);
      this.Q(var1, (oh)var2, j, k, (byte)l);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 64548957028903L;
      long j = i ^ 16271334359980L;
      return this.r(var1, j);
   }

   static {
      long l = a ^ 20575311731480L;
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
      String s = "\u00e8\u0011\u0007\u00a8\u00efe\u00f4\u0002T\u00e1\u009am\u00f4gZ!\u0010\u0083K/D\u00e4CBI\u00bc\u00a7\u0095h\u0015\u00f7\u00ad\u0017\u0010\u00da\u00e9\u00c0\u00d1i\"\u0010\u00129\u0097'\u001fp\u00ed\u00b4\u0097\u0010\u00d5\u0017\u00c9\u0010\u00c1p\u0083K\u00e9z\u00db\u00b3jS\u0000\u009a";
      int k = "\u00e8\u0011\u0007\u00a8\u00efe\u00f4\u0002T\u00e1\u009am\u00f4gZ!\u0010\u0083K/D\u00e4CBI\u00bc\u00a7\u0095h\u0015\u00f7\u00ad\u0017\u0010\u00da\u00e9\u00c0\u00d1i\"\u0010\u00129\u0097'\u001fp\u00ed\u00b4\u0097\u0010\u00d5\u0017\u00c9\u0010\u00c1p\u0083K\u00e9z\u00db\u00b3jS\u0000\u009a"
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
                     o = new kd();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"k">(20809, 7932014503573347336L ^ l), o, 2
                     );
                     plugingeneratedserialdescriptor.addElement(a<"k">(21988, 5379008801190697122L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"k">(17399, 7396674554238226099L ^ l), true);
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

                  s = "\u000e45=\u00d4\u009f+\u00bb\u00bb\u00fe\u00adl\u008b\u00c1\u0017e\u0018K\u00e7\u00fb\u00ca`\u00a4H\u007f\u007f\u00c5\u0006Re\u00d8\u00c9U\u00fc\u0000\u0017\u00ed\u009aW\u00ec\u00da";
                  k = "\u000e45=\u00d4\u009f+\u00bb\u00bb\u00fe\u00adl\u008b\u00c1\u0017e\u0018K\u00e7\u00fb\u00ca`\u00a4H\u007f\u007f\u00c5\u0006Re\u00d8\u00c9U\u00fc\u0000\u0017\u00ed\u009aW\u00ec\u00da"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12724;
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
            throw new RuntimeException("su/catlean/kd", exception);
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
         throw new RuntimeException("su/catlean/kd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
