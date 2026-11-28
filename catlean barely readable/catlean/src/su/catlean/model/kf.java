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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/kf.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class kf implements GeneratedSerializer {
   @NotNull
   public static final kf f;
   @NotNull
   private static final SerialDescriptor O;
   private static int[] W;
   private static final long a = xf.a(1673110327824550309L, 1540421659687503006L, MethodHandles.lookup().lookupClass()).a(222261081492540L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private kf() {
   }

   public final void K(@NotNull Encoder var1, @NotNull Keybind var2, long var3) {
      var3 = a ^ var3;
      int i = (int)((var3 ^ 103139561072589L) >>> 48);
      long j = (var3 ^ 103139561072589L) << 16 >>> 16;
      Intrinsics.checkNotNullParameter(var1, a<"e">(12561, 121264775389106413L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"e">(4137, 7204221808307139031L ^ var3));
      SerialDescriptor serialdescriptor = O;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      Keybind.N(var2, compositeencoder, serialdescriptor, (char)i, j);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final Keybind C(@NotNull Decoder param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kf.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return O;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      return new KSerializer[]{IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 134155346147869L;
      long j = i ^ 100374920195358L;
      this.K(var1, (Keybind)var2, j);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 51784843193527L;
      long j = i ^ 127214824648304L;
      return this.C(var1, j);
   }

   static {
      long l = a ^ 11575998415232L;
      xm.a<"m">(null, 4600836457199459080L, l);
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
      String s = "zx\u00b7\u0011\fN\u0094\u00c8\u00fbE~_\u00ea\u00bc\u00c4\u00b5\u0018B\u0001\u00c6\u00e8\u00db\u000e\u001b\u00cb:\u000e^\u0097\u000f12\u00bf\u00de\u00abF\u00af\u0080x\u00d7\u0003\u0010\u00f9\u000b\f_jf\u00fd=\u00d4|6\u00be%\u00ab5s\u0010\t1Q\u00cc\u00ae%\u00b1Wu8\u0018\u00c8\u0004\u00a7\u00a2\u00d2\u0010 \u000bc\u00d9t\u00ff\u00db\n\u00e2<\u0004s<mx\u008b";
      int k = "zx\u00b7\u0011\fN\u0094\u00c8\u00fbE~_\u00ea\u00bc\u00c4\u00b5\u0018B\u0001\u00c6\u00e8\u00db\u000e\u001b\u00cb:\u000e^\u0097\u000f12\u00bf\u00de\u00abF\u00af\u0080x\u00d7\u0003\u0010\u00f9\u000b\f_jf\u00fd=\u00d4|6\u00be%\u00ab5s\u0010\t1Q\u00cc\u00ae%\u00b1Wu8\u0018\u00c8\u0004\u00a7\u00a2\u00d2\u0010 \u000bc\u00d9t\u00ff\u00db\n\u00e2<\u0004s<mx\u008b"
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
                     f = new kf();
                     PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                        a<"e">(21779, 56299171405765899L ^ l), f, 3
                     );
                     plugingeneratedserialdescriptor.addElement(a<"e">(11231, 8092900909331735492L ^ l), true);
                     plugingeneratedserialdescriptor.addElement(a<"e">(4728, 539168989658372708L ^ l), true);
                     plugingeneratedserialdescriptor.addElement(a<"e">(28473, 5891619247688001315L ^ l), true);
                     O = plugingeneratedserialdescriptor;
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

                  s = "\u00ff\u008a\u00b3IM\u0000\u008b\u0001\u0096\u0014\u0000\u00fb$h-\b\u0010>\u00c0\u00ef\u0004\u0088;\u0082\td\u000e~5\u00fa\u00d4\u00ed\u009b";
                  k = "\u00ff\u008a\u00b3IM\u0000\u008b\u0001\u0096\u0014\u0000\u00fb$h-\b\u0010>\u00c0\u00ef\u0004\u0088;\u0082\td\u000e~5\u00fa\u00d4\u00ed\u009b"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void q(int[] var0) {
      W = var0;
   }

   public static int[] t() {
      return W;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 30459;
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
            throw new RuntimeException("su/catlean/kf", exception);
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
         throw new RuntimeException("su/catlean/kf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
