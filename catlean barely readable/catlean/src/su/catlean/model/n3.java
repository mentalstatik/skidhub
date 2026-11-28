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
// [body not decompilable by Vineflower — bytecode: raw/bytecode/n3.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class n3 implements GeneratedSerializer {
   @NotNull
   public static final n3 t;
   @NotNull
   private static final SerialDescriptor b;
   private static final long a = xf.a(-5450465726027146946L, -8304955726823176536L, MethodHandles.lookup().lookupClass()).a(51441774473038L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private n3() {
   }

   public final void Q(long var1, @NotNull Encoder var3, @NotNull _g var4) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"p">(13464, 7555000912038448500L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"p">(14921, 6969147957861565348L ^ var1));
      SerialDescriptor serialdescriptor = b;
      CompositeEncoder compositeencoder = var3.beginStructure(serialdescriptor);
      _g.M(var4, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final _g t(int param1, short param2, char param3, @NotNull Decoder param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n3.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return b;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      Lazy[] alazy = _g.s();
      return new KSerializer[]{(KSerializer)alazy[0].getValue()};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 116121983521020L;
      long j = i ^ 96396401363487L;
      this.Q(j, var1, (_g)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 3267350731201L;
      long i1 = i ^ 116011611369154L;
      int j = (int)((i ^ 116011611369154L) >>> 32);
      int k = (int)((i ^ 116011611369154L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return this.t(j, (short)k, (char)l, var1);
   }

   static {
      long l = a ^ 41057297572903L;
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
      String s = "\u00e48\u009d\u00edd)\u00eaL\u00919\u00e8Iyd?\u00d1\u00102Y;\u00b6`E\u00ed\u009e\u0005\u00f9\u0017\u008c\u00b2?y\u00fb\u00188\u00c97\u00b4KNk\u00ed\u0085\u001fE\u00f6@Z\u00cd\u00c2\u00b7\u0006\u0081Y\u009a\u0099\u0006C";
      int k = "\u00e48\u009d\u00edd)\u00eaL\u00919\u00e8Iyd?\u00d1\u00102Y;\u00b6`E\u00ed\u009e\u0005\u00f9\u0017\u008c\u00b2?y\u00fb\u00188\u00c97\u00b4KNk\u00ed\u0085\u001fE\u00f6@Z\u00cd\u00c2\u00b7\u0006\u0081Y\u009a\u0099\u0006C"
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
                     c = astring;
                     d = new String[5];
                     t = new n3();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"p">(9866, 5373374096298275064L ^ l), t, 1
                     );
                     plugingeneratedserialdescriptor.addElement(a<"p">(8111, 3390373823227480539L ^ l), false);
                     b = plugingeneratedserialdescriptor;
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

                  s = "5#S=\u00e4\u00fe)\u0019((\u008a\u00f3\u00c09h\u000b\u0010\u0099\u00acW\u00b1\u00da7\u00ea\u0001\u00d8K\u00db\u00e6e\u00b6\u00ccg";
                  k = "5#S=\u00e4\u00fe)\u0019((\u008a\u00f3\u00c09h\u000b\u0010\u0099\u00acW\u00b1\u00da7\u00ea\u0001\u00d8K\u00db\u00e6e\u00b6\u00ccg"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 8974;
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
            throw new RuntimeException("su/catlean/n3", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/n3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
