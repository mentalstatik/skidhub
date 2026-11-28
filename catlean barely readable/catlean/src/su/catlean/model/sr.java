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
// [body not decompilable by Vineflower — bytecode: raw/bytecode/sr.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class sr implements GeneratedSerializer {
   @NotNull
   public static final sr c;
   @NotNull
   private static final SerialDescriptor s;
   private static final long a = xf.a(6888034174727667217L, -1728675819289854673L, MethodHandles.lookup().lookupClass()).a(38154587599305L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private sr() {
   }

   public final void j(long var1, @NotNull Encoder var3, @NotNull hk var4) {
      var1 = a ^ var1;
      long i = var1 ^ 115810340082822L;
      Intrinsics.checkNotNullParameter(var3, a<"l">(28311, 980901209307385875L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"l">(963, 8819102407767162182L ^ var1));
      SerialDescriptor serialdescriptor = s;
      CompositeEncoder compositeencoder = var3.beginStructure(serialdescriptor);
      hk.g(var4, compositeencoder, serialdescriptor, i);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final hk R(@NotNull Decoder param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/sr.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return s;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 100093847568979L;
      long j = i ^ 76905905979465L;
      this.j(j, var1, (hk)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 5226085145873L;
      long j = i ^ 76724239459597L;
      return this.R(var1, j);
   }

   static {
      long l = a ^ 124391540739517L;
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
      String sx = ":\u00e1\u00ee\u0017u\u0080\u00e4,\u00d8w'j\u0003\u00f6\u0089m\u0010\u00f2!\u00e9\u00c0\u00c9\u00d7e\u008b\u0012\u0018\u00aeEw\u00cco\u0086\u0010\u00ce\u00a9\u000eo\u008c;\u0095\u0002\u000ep7\u0017\u0011\u000eR\u0096\u0010\u00a9\u0097e&-;\u00e8\u00c1j.\u001e\u00a3\u00b8\u00e2Ym\u0018\u0099P\u001ay\u00da2w\u0014J`\u00fc\u0016E\u00d4\u0094B\u00b08J\u00d5\u0017\u001f\u0094\u00c5";
      int k = ":\u00e1\u00ee\u0017u\u0080\u00e4,\u00d8w'j\u0003\u00f6\u0089m\u0010\u00f2!\u00e9\u00c0\u00c9\u00d7e\u008b\u0012\u0018\u00aeEw\u00cco\u0086\u0010\u00ce\u00a9\u000eo\u008c;\u0095\u0002\u000ep7\u0017\u0011\u000eR\u0096\u0010\u00a9\u0097e&-;\u00e8\u00c1j.\u001e\u00a3\u00b8\u00e2Ym\u0018\u0099P\u001ay\u00da2w\u0014J`\u00fc\u0016E\u00d4\u0094B\u00b08J\u00d5\u0017\u001f\u0094\u00c5"
         .length();
      char c0 = 16;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = sx.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     b = astring;
                     d = new String[7];
                     c = new sr();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"l">(14328, 989184927066929171L ^ l), c, 3
                     );
                     plugingeneratedserialdescriptor.addElement(a<"l">(23118, 2214288994873660833L ^ l), true);
                     plugingeneratedserialdescriptor.addElement(a<"l">(2037, 4275265633675347999L ^ l), true);
                     plugingeneratedserialdescriptor.addElement(a<"l">(17321, 1884083669478820928L ^ l), true);
                     s = plugingeneratedserialdescriptor;
                     return;
                  }

                  c0 = sx.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = sx.charAt(i1);
                     continue label27;
                  }

                  sx = "\u00ec\u00b38\u00fa0B\u00bf\u009d&'*\u00b6\u0080\u001c\u00db\u00a9o(|\u00d6\u0014;|\u0097\u0010,%\f\u00be\u00aa\u00fc\u00dc\u00b2\u00e9\u00e3Mx\u0097\u00cfd#";
                  k = "\u00ec\u00b38\u00fa0B\u00bf\u009d&'*\u00b6\u0080\u001c\u00db\u00a9o(|\u00d6\u0014;|\u0097\u0010,%\f\u00be\u00aa\u00fc\u00dc\u00b2\u00e9\u00e3Mx\u0097\u00cfd#"
                     .length();
                  c0 = 24;
                  i1 = -1;
            }

            s1 = sx.substring(++i1, i1 + c0);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 31900;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/sr", exception);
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
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String sx = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/sr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
