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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/po.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class po implements GeneratedSerializer {
   @NotNull
   public static final po B;
   @NotNull
   private static final SerialDescriptor Y;
   private static final long a = xf.a(2743062720435388272L, -5651665798921926567L, MethodHandles.lookup().lookupClass()).a(134872166983235L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private po() {
   }

   public final void G(long var1, @NotNull Encoder var3, @NotNull k0 var4) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"j">(12667, 2713352774785179712L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"j">(2733, 7911830136826207121L ^ var1));
      SerialDescriptor serialdescriptor = Y;
      CompositeEncoder compositeencoder = var3.beginStructure(serialdescriptor);
      k0.I(var4, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final k0 D(short param1, int param2, @NotNull Decoder param3, short param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/po.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return Y;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      return new KSerializer[]{
         BuiltinSerializersKt.getNullable(sr.c),
         BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)
      };
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 19023735457936L;
      long j = i ^ 139669525852260L;
      this.G(j, var1, (k0)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 8606403800403L;
      long i1 = i ^ 94939265266458L;
      int j = (int)((i ^ 94939265266458L) >>> 48);
      int k = (int)((i ^ 94939265266458L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);
      return this.D((short)j, k, var1, (short)l);
   }

   static {
      long l = a ^ 127642859219735L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j = 0;
      String s = "h\u00f1\u00c1\u00c9\u0085\u00bf\u00f9\u0010C\u001aM\u0081\rY\u00e4\n\u0010?\u00d3\u00c6\u00f08\u0095\u00c9\u00d8UD\u0003\u00c4\u009b\u008a/R \u00b2_93\u00b5\u00b4C%\u0083\u0096\u00d2\u00874\u008d\u00ed\u00bb\u00b2\u00d8\u00f3J\u00fe6\u00f4\u0000y`\u0085w\\f\u0084g\u0010\u00f0kH.\u001aZv7\u0016m;\u00c0\u00d6W\u00e3X\u0010~\u0013\u008b\u00d4\u00b0Qr\u00ff\u009d>\u0006\t`\u00b5\u0090n";
      int k = "h\u00f1\u00c1\u00c9\u0085\u00bf\u00f9\u0010C\u001aM\u0081\rY\u00e4\n\u0010?\u00d3\u00c6\u00f08\u0095\u00c9\u00d8UD\u0003\u00c4\u009b\u008a/R \u00b2_93\u00b5\u00b4C%\u0083\u0096\u00d2\u00874\u008d\u00ed\u00bb\u00b2\u00d8\u00f3J\u00fe6\u00f4\u0000y`\u0085w\\f\u0084g\u0010\u00f0kH.\u001aZv7\u0016m;\u00c0\u00d6W\u00e3X\u0010~\u0013\u008b\u00d4\u00b0Qr\u00ff\u009d>\u0006\t`\u00b5\u0090n"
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
                     c = new String[7];
                     B = new po();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"j">(16087, 8936243526518091566L ^ l), B, 3
                     );
                     plugingeneratedserialdescriptor.addElement(a<"j">(4387, 7763460735318098137L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"j">(30529, 1335359315526969018L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"j">(16014, 144881342774161264L ^ l), false);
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

                  s = "l^bq7\u00a5\bs_\u009f\u00ebPA\u0084Q\u0093\u0010\tdC\u0081\u00cc$A\u008e\u008f<\u00e2\u00af\u00bd\u0083\u008b\u008d";
                  k = "l^bq7\u00a5\bs_\u009f\u00ebPA\u0084Q\u0093\u0010\tdC\u0081\u00cc$A\u008e\u008f<\u00e2\u00af\u00bd\u0083\u008b\u008d".length();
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27083;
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
            throw new RuntimeException("su/catlean/po", exception);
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
         throw new RuntimeException("su/catlean/po" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
