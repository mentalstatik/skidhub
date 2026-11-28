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
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/vi.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class vi implements GeneratedSerializer {
   @NotNull
   public static final vi S;
   @NotNull
   private static final SerialDescriptor h;
   private static final long a = xf.a(7176410536477574786L, -1320733242774998459L, MethodHandles.lookup().lookupClass()).a(71873748486662L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private vi() {
   }

   public final void m(@NotNull Encoder var1, @NotNull gj var2, long var3) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"g">(30878, 6875009952216214186L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"g">(27447, 5580914607758997766L ^ var3));
      SerialDescriptor serialdescriptor = h;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      gj.U(var2, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final gj B(long param1, @NotNull Decoder param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vi.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return h;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      Lazy[] alazy = gj.l();
      return new KSerializer[]{
         BuiltinSerializersKt.getNullable((KSerializer)alazy[0].getValue()), BuiltinSerializersKt.getNullable((KSerializer)alazy[1].getValue()), po.B
      };
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 126474523173848L;
      long j = i ^ 29539880961771L;
      this.m(var1, (gj)var2, j);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 99972807386998L;
      long j = i ^ 61138895223018L;
      return this.B(j, var1);
   }

   static {
      long l = a ^ 51811212748264L;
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
      String s = "\u0090K\u00ee\u0002\u00d0(\u0017\u008dmt\u00c8\u00b1;]\u009aE\u0010\u00c7\u009dj\u009fy\u001e\u0091\u0003\u00de\u00ef\u0017y\u0092[#\u008b\u0010\u009c\u00fbt|\u00e7\n\u00a9\u00f1\u00ef\u0019~\u00fdz#k\u00fa\u0010a\u000b\u00b5\u00aaJ\u00ea\u00aa\u00e5\u008d\u00a9I\u00a6\u001d\u0085\u00ff\u00ec\u0010sB\u00be\u00e6\u00f1RE\u00ff\u00e9\f@\u00fa\u00954\u008e\u00ca";
      int k = "\u0090K\u00ee\u0002\u00d0(\u0017\u008dmt\u00c8\u00b1;]\u009aE\u0010\u00c7\u009dj\u009fy\u001e\u0091\u0003\u00de\u00ef\u0017y\u0092[#\u008b\u0010\u009c\u00fbt|\u00e7\n\u00a9\u00f1\u00ef\u0019~\u00fdz#k\u00fa\u0010a\u000b\u00b5\u00aaJ\u00ea\u00aa\u00e5\u008d\u00a9I\u00a6\u001d\u0085\u00ff\u00ec\u0010sB\u00be\u00e6\u00f1RE\u00ff\u00e9\f@\u00fa\u00954\u008e\u00ca"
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
                     S = new vi();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"g">(18281, 7744097554913137582L ^ l), S, 3
                     );
                     plugingeneratedserialdescriptor.addElement(a<"g">(8667, 4358115500951434521L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"g">(29871, 752899653159067756L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"g">(13203, 8942565993332434774L ^ l), false);
                     h = plugingeneratedserialdescriptor;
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

                  s = "\u00a4\u0080\u00dc\u00ea\u009b+&\u00e8\u00c0\u00f2\u000f\u001e\u00f2\u0007\u00fa\u0007\u0018\u00ecZ\u00a4\u001f\u001b\u00ee\n\u0098\u00ea\u001f\u007f\u0098\u0084N\u000b&;\u00f7b2\u00df3[\u0080";
                  k = "\u00a4\u0080\u00dc\u00ea\u009b+&\u00e8\u00c0\u00f2\u000f\u001e\u00f2\u0007\u00fa\u0007\u0018\u00ecZ\u00a4\u001f\u001b\u00ee\n\u0098\u00ea\u001f\u007f\u0098\u0084N\u000b&;\u00f7b2\u00df3[\u0080"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 30466;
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
            throw new RuntimeException("su/catlean/vi", exception);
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
         throw new RuntimeException("su/catlean/vi" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
