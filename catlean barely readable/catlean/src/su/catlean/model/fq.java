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
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/fq.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class fq implements GeneratedSerializer {
   @NotNull
   public static final fq z;
   @NotNull
   private static final SerialDescriptor w;
   private static final long a = xf.a(129014979279355451L, -2740118882455890809L, MethodHandles.lookup().lookupClass()).a(165725043132887L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private fq() {
   }

   public final void k(@NotNull Encoder var1, int var2, long var3, @NotNull te var5) {
      long i = ((long)var2 << 32 | var3 << 32 >>> 32) ^ a;
      long i1 = i ^ 67898593767219L;
      int j = (int)((i ^ 67898593767219L) >>> 32);
      int k = (int)((i ^ 67898593767219L) << 32 >>> 56);
      int l = (int)(i1 << 40 >>> 40);
      Intrinsics.checkNotNullParameter(var1, a<"z">(17937, 3904396769790775915L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"z">(28118, 567218469682870698L ^ i));
      SerialDescriptor serialdescriptor = w;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      te.N(var5, compositeencoder, j, serialdescriptor, (byte)k, l);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final te S(int param1, char param2, @NotNull Decoder param3, short param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fq.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return w;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      Lazy[] alazy = te.E();
      return new KSerializer[]{(KSerializer)alazy[0].getValue(), (KSerializer)alazy[1].getValue(), (KSerializer)alazy[2].getValue()};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 38214681297787L;
      int j = (int)((i ^ 24739940272105L) >>> 32);
      long k = (i ^ 24739940272105L) << 32 >>> 32;
      this.k(var1, j, k, (te)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 6272526885706L;
      long i1 = i ^ 85416689395773L;
      int j = (int)((i ^ 85416689395773L) >>> 32);
      int k = (int)((i ^ 85416689395773L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return this.S(j, (char)k, var1, (short)l);
   }

   static {
      long l = a ^ 122082563920444L;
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
      String s = "\u001a\u00d9B\u00f7\u00c3\u00fd\u00d6\u0002=W\u0011\t\u00cce\u009b( \u00f9\u0014\u00a3\u00e9\u009c\u008c}\u0082\u00a2\u00ae\u00d0\u00ce\u00d1\u000f\u0007\u001f\u00f5q\u00a7\u00fe\u0093\f\u0094\u0014\u00993\u0019#\u00eb\u00d3\u00e38\u0010\u00db\u00f0\u00eaP\u0006\u0094\u00cdpr\u008c^\u00f4\u00ab[Y\u00b3 i\u00b3\u00c7\u00a0\u000e\u00dcpRj\u00f1\u00ae\u001b\u00ab\u00c4\u0006\u0096L\u0080\u00ff0\u00a2r\u001e\t\u009c\u000e\u0088\u0086\u00b5\u00ad\u0011\u00f0\u0010\u00813yxI\u0090\u00f0\u00f6\u00bf?u\u00e6\u00c3X\u00af\u0096";
      int k = "\u001a\u00d9B\u00f7\u00c3\u00fd\u00d6\u0002=W\u0011\t\u00cce\u009b( \u00f9\u0014\u00a3\u00e9\u009c\u008c}\u0082\u00a2\u00ae\u00d0\u00ce\u00d1\u000f\u0007\u001f\u00f5q\u00a7\u00fe\u0093\f\u0094\u0014\u00993\u0019#\u00eb\u00d3\u00e38\u0010\u00db\u00f0\u00eaP\u0006\u0094\u00cdpr\u008c^\u00f4\u00ab[Y\u00b3 i\u00b3\u00c7\u00a0\u000e\u00dcpRj\u00f1\u00ae\u001b\u00ab\u00c4\u0006\u0096L\u0080\u00ff0\u00a2r\u001e\t\u009c\u000e\u0088\u0086\u00b5\u00ad\u0011\u00f0\u0010\u00813yxI\u0090\u00f0\u00f6\u00bf?u\u00e6\u00c3X\u00af\u0096"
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
                     z = new fq();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"z">(495, 110900095290651803L ^ l), z, 3
                     );
                     plugingeneratedserialdescriptor.addElement(a<"z">(992, 8513114504442164880L ^ l), true);
                     plugingeneratedserialdescriptor.addElement(a<"z">(27785, 7356089216156785146L ^ l), true);
                     plugingeneratedserialdescriptor.addElement(a<"z">(30683, 1832772006857523885L ^ l), true);
                     w = plugingeneratedserialdescriptor;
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

                  s = "Se\u009b)\u00d2\u00bba\u00der\u00f7G\u00c6\t \u00e3\u00eb\u0088\u00b8)\u00fdh\u00b0\u00a05\u00e5\u00f3\u001f\u009a\u0018\u00c1\u008a\u00d9\u0018\u00f8\u00e3W+\u0005iR\u00ca\u00b5\u00e3sY\u0017@Xq\u00a4X\u009d\u001d\u00d8,\u00c4s";
                  k = "Se\u009b)\u00d2\u00bba\u00der\u00f7G\u00c6\t \u00e3\u00eb\u0088\u00b8)\u00fdh\u00b0\u00a05\u00e5\u00f3\u001f\u009a\u0018\u00c1\u008a\u00d9\u0018\u00f8\u00e3W+\u0005iR\u00ca\u00b5\u00e3sY\u0017@Xq\u00a4X\u009d\u001d\u00d8,\u00c4s"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 4330;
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
            throw new RuntimeException("su/catlean/fq", exception);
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
         throw new RuntimeException("su/catlean/fq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
