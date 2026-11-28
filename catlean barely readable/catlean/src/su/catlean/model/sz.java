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
// [body not decompilable by Vineflower — bytecode: raw/bytecode/sz.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class sz implements GeneratedSerializer {
   @NotNull
   public static final sz D;
   @NotNull
   private static final SerialDescriptor Q;
   private static final long a = xf.a(-4672232984310757234L, 3984817171433413690L, MethodHandles.lookup().lookupClass()).a(275488761988861L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private sz() {
   }

   public final void j(int var1, @NotNull Encoder var2, @NotNull gg var3, int var4, short var5) {
      long i = ((long)var1 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var2, a<"d">(5463, 5637271124152240020L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"d">(9745, 8727943469516944597L ^ i));
      SerialDescriptor serialdescriptor = Q;
      CompositeEncoder compositeencoder = var2.beginStructure(serialdescriptor);
      gg.f(var3, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final gg G(long param1, @NotNull Decoder param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/sz.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return Q;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      Lazy[] alazy = gg.c();
      return new KSerializer[]{(KSerializer)alazy[0].getValue()};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 138200932583231L;
      long i1 = i ^ 24429230294612L;
      int j = (int)((i ^ 24429230294612L) >>> 32);
      int k = (int)((i ^ 24429230294612L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      this.j(j, var1, (gg)var2, k, (short)l);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 106361645452793L;
      long j = i ^ 32343293851325L;
      return this.G(j, var1);
   }

   static {
      long l = a ^ 85238838907294L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "\u001f 2\u00f5\u0000\u00f1\u00e6\u00d2l\u009fB_\u009f$\u008a\u0082\u0016\u00cc]\u00a5\u0016\u00e8\u00aa\u001e\u0092\u00fej\u00fb\u0016\\=\u0098\u0010Uw\u00c7y3\n\u00d4k\u0007\u00b1\u00a6\u00e5\u00b2\u00eb:\u00e3 \u00a1\u0013z\u00f4\u000fw^\u00f9\u00e7j\u0091\u0004T\u00e1X\u00c2>\u00a2\u0001]\u0003;\u00b6\u00e1N\u00e2O\u00c3B\u0002\u00fd\u00a6";
      int k = "\u001f 2\u00f5\u0000\u00f1\u00e6\u00d2l\u009fB_\u009f$\u008a\u0082\u0016\u00cc]\u00a5\u0016\u00e8\u00aa\u001e\u0092\u00fej\u00fb\u0016\\=\u0098\u0010Uw\u00c7y3\n\u00d4k\u0007\u00b1\u00a6\u00e5\u00b2\u00eb:\u00e3 \u00a1\u0013z\u00f4\u000fw^\u00f9\u00e7j\u0091\u0004T\u00e1X\u00c2>\u00a2\u0001]\u0003;\u00b6\u00e1N\u00e2O\u00c3B\u0002\u00fd\u00a6"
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
                     D = new sz();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"d">(25513, 3583021354316424361L ^ l), D, 1
                     );
                     plugingeneratedserialdescriptor.addElement(a<"d">(15224, 7646849981940087930L ^ l), false);
                     Q = plugingeneratedserialdescriptor;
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

                  s = "g\u00197)\u009al \u00dd\u00e4O\\\u00a9\u00c0\u00a4Q\u00f5\u0010\u00b8\u00cb\u0084\u00ed\u000e\u001c\u00d5c\u00aa\u00fc\u00dc,\\2\u00d47";
                  k = "g\u00197)\u009al \u00dd\u00e4O\\\u00a9\u00c0\u00a4Q\u00f5\u0010\u00b8\u00cb\u0084\u00ed\u000e\u001c\u00d5c\u00aa\u00fc\u00dc,\\2\u00d47"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 21419;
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
            throw new RuntimeException("su/catlean/sz", exception);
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
         throw new RuntimeException("su/catlean/sz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
