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
// [body not decompilable by Vineflower — bytecode: raw/bytecode/pj.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class pj implements GeneratedSerializer {
   @NotNull
   public static final pj C;
   @NotNull
   private static final SerialDescriptor D;
   private static final long a = xf.a(-6963477386454159247L, -665540478464835056L, MethodHandles.lookup().lookupClass()).a(243295747180015L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private pj() {
   }

   public final void H(@NotNull Encoder var1, char var2, char var3, int var4, @NotNull dg var5) {
      long i = ((long)var2 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"f">(26813, 2307521057316426828L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"f">(12320, 3486524258707311826L ^ i));
      SerialDescriptor serialdescriptor = D;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      dg.q(var5, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final dg R(byte param1, int param2, int param3, @NotNull Decoder param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/pj.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return D;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      Lazy[] alazy = dg.k();
      return new KSerializer[]{(KSerializer)alazy[0].getValue(), ca.B};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 74566139337798L;
      long i1 = i ^ 50101225674389L;
      int j = (int)((i ^ 50101225674389L) >>> 48);
      int k = (int)((i ^ 50101225674389L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);
      this.H(var1, (char)j, (char)k, l, (dg)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 60246000705183L;
      long i1 = i ^ 109250187440346L;
      int j = (int)((i ^ 109250187440346L) >>> 56);
      int k = (int)((i ^ 109250187440346L) << 8 >>> 32);
      int l = (int)(i1 << 40 >>> 40);
      return this.R((byte)j, k, l, var1);
   }

   static {
      long l = a ^ 39010772356390L;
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
      String s = "\u0006#\u00d7\u00e5T\u00bf\u0000\u00d7\u00b8\u00a6\u00d5\u00a5\u0089\u0018$`o\u0095\u00e0xn\u00004\u00df\u00f0\u00d41\u00f4\u0099\u00ca\u0098;\u0010\u00a0\u0000\u00a6>AI\u00bcM\b\u00c0\u009b\u009e\u00a52$g\u0010\u00ca/\u001dRWa\u00a4:\u00f0\u00a5\u00a6]Z\u00fe\u008cU\u0010\u00db\u00d5\u00f9j\f\u0089\u00ecIM\u00bb\u00ec\u00a73\u0088\u0003e";
      int k = "\u0006#\u00d7\u00e5T\u00bf\u0000\u00d7\u00b8\u00a6\u00d5\u00a5\u0089\u0018$`o\u0095\u00e0xn\u00004\u00df\u00f0\u00d41\u00f4\u0099\u00ca\u0098;\u0010\u00a0\u0000\u00a6>AI\u00bcM\b\u00c0\u009b\u009e\u00a52$g\u0010\u00ca/\u001dRWa\u00a4:\u00f0\u00a5\u00a6]Z\u00fe\u008cU\u0010\u00db\u00d5\u00f9j\f\u0089\u00ecIM\u00bb\u00ec\u00a73\u0088\u0003e"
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
                     C = new pj();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"f">(28740, 401655060098577317L ^ l), C, 2
                     );
                     plugingeneratedserialdescriptor.addElement(a<"f">(10190, 636468075564606508L ^ l), false);
                     plugingeneratedserialdescriptor.addElement(a<"f">(14671, 8858288515687430827L ^ l), false);
                     D = plugingeneratedserialdescriptor;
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

                  s = "\f\u00040\u00b6\u0096\u00e7\u00efA\u00faL \u008e\u0093\u00a0\u0089\u00c1\u0010x\u00acD\u00f3^&\u00d0E\u0086:\u0082\u00f1R\u00ea\u00b1\u0087";
                  k = "\f\u00040\u00b6\u0096\u00e7\u00efA\u00faL \u008e\u0093\u00a0\u0089\u00c1\u0010x\u00acD\u00f3^&\u00d0E\u0086:\u0082\u00f1R\u00ea\u00b1\u0087"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 13856;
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
            throw new RuntimeException("su/catlean/pj", exception);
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
         throw new RuntimeException("su/catlean/pj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
