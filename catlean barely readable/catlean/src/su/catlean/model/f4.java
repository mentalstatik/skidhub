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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/f4.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class f4 implements GeneratedSerializer {
   @NotNull
   public static final f4 A;
   @NotNull
   private static final SerialDescriptor r;
   private static final long a = xf.a(5535850805536359390L, -2164709556357685412L, MethodHandles.lookup().lookupClass()).a(248789939029851L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private f4() {
   }

   public final void a(@NotNull Encoder var1, @NotNull i4 var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 122934480504024L;
      Intrinsics.checkNotNullParameter(var1, a<"h">(27958, 5228599395486881212L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"h">(26533, 2048303049597345581L ^ var3));
      SerialDescriptor serialdescriptor = r;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      i4.d(var2, compositeencoder, i, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final i4 I(char param1, int param2, char param3, @NotNull Decoder param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f4.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return r;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      return new KSerializer[]{FloatSerializer.INSTANCE, FloatSerializer.INSTANCE};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 102764645059873L;
      long j = i ^ 94687956464013L;
      this.a(var1, (i4)var2, j);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 40211657038950L;
      long i1 = i ^ 42271159468120L;
      int j = (int)((i ^ 42271159468120L) >>> 48);
      int k = (int)((i ^ 42271159468120L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);
      return this.I((char)j, k, (char)l, var1);
   }

   static {
      long l = a ^ 44397213551977L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j = 0;
      String s = "\u00e9\u008e\u00b4\u00f4g\u008a\u001f\u00cc\u00b94\u00fe\\U!x\u00c8\u0018\u00cb\u009e\u00ae\u00f4\u00a4Z\u0010(\u0098y&\u0084\u00d4FiA\u0007\u0082\u00bc\u00be\u0095\u0012\u009d\u00a1";
      int k = "\u00e9\u008e\u00b4\u00f4g\u008a\u001f\u00cc\u00b94\u00fe\\U!x\u00c8\u0018\u00cb\u009e\u00ae\u00f4\u00a4Z\u0010(\u0098y&\u0084\u00d4FiA\u0007\u0082\u00bc\u00be\u0095\u0012\u009d\u00a1"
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
                     c = new String[4];
                     A = new f4();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"h">(28134, 1088059719764312658L ^ l), A, 2
                     );
                     plugingeneratedserialdescriptor.addElement("x", true);
                     plugingeneratedserialdescriptor.addElement("y", true);
                     r = plugingeneratedserialdescriptor;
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

                  s = "-^\u00d1n\u0016\u009e\u00b8pa\u00bc\u0093\u0097\u009b@H\u00cf\u0010&+*\u00c5:\u00b0\u000ed:\u00916\u00a7\u00faR\u00ac\u0093";
                  k = "-^\u00d1n\u0016\u009e\u00b8pa\u00bc\u0093\u0097\u009b@H\u00cf\u0010&+*\u00c5:\u00b0\u000ed:\u00916\u00a7\u00faR\u00ac\u0093".length();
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 17446;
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
            throw new RuntimeException("su/catlean/f4", exception);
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
         throw new RuntimeException("su/catlean/f4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
