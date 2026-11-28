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
// [body not decompilable by Vineflower — bytecode: raw/bytecode/ui.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class ui implements GeneratedSerializer {
   @NotNull
   public static final ui o;
   @NotNull
   private static final SerialDescriptor Y;
   private static final long a = xf.a(-652081355205540724L, 7541076357123062258L, MethodHandles.lookup().lookupClass()).a(24839893269561L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private ui() {
   }

   public final void w(@NotNull Encoder var1, long var2, @NotNull t4 var4) {
      var2 = a ^ var2;
      long i = var2 ^ 14259324156945L;
      Intrinsics.checkNotNullParameter(var1, a<"h">(14789, 8410764210018224648L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"h">(11048, 779218447265831137L ^ var2));
      SerialDescriptor serialdescriptor = Y;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      t4.J(var4, i, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final t4 K(@NotNull Decoder param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ui.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return Y;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      Lazy[] alazy = t4.x();
      return new KSerializer[]{StringSerializer.INSTANCE, (KSerializer)alazy[1].getValue()};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 15366976253913L;
      long j = i ^ 94497763095899L;
      this.w(var1, j, (t4)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 26518316833422L;
      long j = i ^ 39236298510505L;
      return this.K(var1, j);
   }

   static {
      long l = a ^ 96344493078333L;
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
      String s = "\f\u00b6\u00a9S\u00ac\u008dX\u008b\u00b6\u00fft\u00ad\u00e5\u001em\u00e7\u00e1LP_{\u009f\u00a2\u00ae\u00e3\u001d\u0006\u00ee\u00da\u00a1\u00e2i\u0010]\u00f0\b0=\u00b0=\u0089\u00aaQ\u00e0\u00c2<Y\u00d1\u00d2\u0010\u00ed+\u00ddqG\u00ca\u0094\u00ba57~\u00a1\u00f8:J\u00c3\u0010~\u0000\u00a8\u0011k\u00eb\u00b7G>}\u0082\u00f2\u00a1C\u0019\u00b6";
      int k = "\f\u00b6\u00a9S\u00ac\u008dX\u008b\u00b6\u00fft\u00ad\u00e5\u001em\u00e7\u00e1LP_{\u009f\u00a2\u00ae\u00e3\u001d\u0006\u00ee\u00da\u00a1\u00e2i\u0010]\u00f0\b0=\u00b0=\u0089\u00aaQ\u00e0\u00c2<Y\u00d1\u00d2\u0010\u00ed+\u00ddqG\u00ca\u0094\u00ba57~\u00a1\u00f8:J\u00c3\u0010~\u0000\u00a8\u0011k\u00eb\u00b7G>}\u0082\u00f2\u00a1C\u0019\u00b6"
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
                     o = new ui();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"h">(30586, 3120549484304786185L ^ l), o, 2
                     );
                     plugingeneratedserialdescriptor.addElement(a<"h">(20212, 9036092783022692997L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"h">(30833, 7602241274019048454L ^ l), true);
                     Y = plugingeneratedserialdescriptor;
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

                  s = "\u00aaU\u00d4F\u00bce\u0090#\u0006_#\u00b3hOE\u00db\u0010.\u00a4\u00ac\u00b3\u00f4\u0011\u00e1\u00e8*\u009f\u00a5\u0000\u00c1\u00cf\u00c4\u0083";
                  k = "\u00aaU\u00d4F\u00bce\u0090#\u0006_#\u00b3hOE\u00db\u0010.\u00a4\u00ac\u00b3\u00f4\u0011\u00e1\u00e8*\u009f\u00a5\u0000\u00c1\u00cf\u00c4\u0083"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 26958;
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
            throw new RuntimeException("su/catlean/ui", exception);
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
         throw new RuntimeException("su/catlean/ui" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
