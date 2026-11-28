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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/ft.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class ft implements GeneratedSerializer {
   @NotNull
   public static final ft U;
   @NotNull
   private static final SerialDescriptor A;
   private static final long a = xf.a(1526379067424771746L, -845782972574508425L, MethodHandles.lookup().lookupClass()).a(9282754853125L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private ft() {
   }

   public final void s(@NotNull Encoder var1, char var2, @NotNull dh var3, int var4, char var5) {
      long i = ((long)var2 << 48 | (long)var4 << 32 >>> 16 | (long)var5 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"t">(29234, 1374756649417461434L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"t">(32334, 3010766900164281025L ^ i));
      SerialDescriptor serialdescriptor = A;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      dh.G(var3, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final dh e(@NotNull Decoder param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ft.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return A;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      Lazy[] alazy = dh.N();
      return new KSerializer[]{
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE),
         kd.o,
         BuiltinSerializersKt.getNullable(_6.U),
         BuiltinSerializersKt.getNullable((KSerializer)alazy[4].getValue())
      };
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 11209776631857L;
      long i1 = i ^ 79063375325277L;
      int j = (int)((i ^ 79063375325277L) >>> 48);
      int k = (int)((i ^ 79063375325277L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);
      this.s(var1, (char)j, (dh)var2, k, (char)l);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 30101307108361L;
      long j = i ^ 49828919456616L;
      return this.e(var1, j);
   }

   static {
      long l1 = a ^ 40765708204678L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int j1 = 0;
      String s1 = "\u00e2W\u009fC\u0086\u00e8\u00ae\u00cf\u00e0d\u00f1D\u0004\u00f0,\u0096^U\u0004QhE\u00ed\u0083\u0018W/\u00ae?Q\u009c_\u00a2!\u001b\u0090\u00be\u00da7f\u008c\u0003\u001b\u0018\u0086V\u00e75r\u0010\u0083\u00f1\u00a3;i9\u0007\u00f2\u00ff\u0094\u00d2\u00d3n\u00d1\u00beY\u0010\u00e3\u00b2\u00d6A\u00b1\u000b\u0098\u0090\u00ba/\u00e0 X\u00b1\u009d\u00c1\u0018or%b\u00ca'[\u00d6\u009e\t\u0014\u001dVN\u008a\u0084\u0094[c0WI\u00f7\u0017\u00100f\u0011\u00c9 \u00aa\u00a79\u001f\u00bc\u001e\u00af7\u0087*\u0005\u0010\u00f1p\u0095]\u00e9sm\u0004\u0081%c\u00f2&5\u00c9^";
      int k1 = "\u00e2W\u009fC\u0086\u00e8\u00ae\u00cf\u00e0d\u00f1D\u0004\u00f0,\u0096^U\u0004QhE\u00ed\u0083\u0018W/\u00ae?Q\u009c_\u00a2!\u001b\u0090\u00be\u00da7f\u008c\u0003\u001b\u0018\u0086V\u00e75r\u0010\u0083\u00f1\u00a3;i9\u0007\u00f2\u00ff\u0094\u00d2\u00d3n\u00d1\u00beY\u0010\u00e3\u00b2\u00d6A\u00b1\u000b\u0098\u0090\u00ba/\u00e0 X\u00b1\u009d\u00c1\u0018or%b\u00ca'[\u00d6\u009e\t\u0014\u001dVN\u008a\u0084\u0094[c0WI\u00f7\u0017\u00100f\u0011\u00c9 \u00aa\u00a79\u001f\u00bc\u001e\u00af7\u0087*\u0005\u0010\u00f1p\u0095]\u00e9sm\u0004\u0081%c\u00f2&5\u00c9^"
         .length();
      char c0 = 24;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[9];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "\u0097\u00aa\u001e\u009b\u00ff\u00a8\u00a4\u00c1\u00ff\u00ed\u007f\u009f\u00a4\u009b\u00d4g";
                     int k = "\u0097\u00aa\u001e\u009b\u00ff\u00a8\u00a4\u00c1\u00ff\u00ed\u007f\u009f\u00a4\u009b\u00d4g".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(l >>> 56),
                                 (byte)(l >>> 48),
                                 (byte)(l >>> 40),
                                 (byte)(l >>> 32),
                                 (byte)(l >>> 24),
                                 (byte)(l >>> 16),
                                 (byte)(l >>> 8),
                                 (byte)l
                              }
                           );
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[4];
                                    U = new ft();
                                    PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                                       a<"t">(5903, 2113972745984281683L ^ l1), U, 5
                                    );
                                    plugingeneratedserialdescriptor.addElement(a<"t">(26562, 7998819428651793558L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"t">(16874, 8589689578197736116L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"t">(22253, 6894144655759265200L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"t">(28758, 5336407550019758861L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"t">(17421, 405357778654093140L ^ l1), false);
                                    A = plugingeneratedserialdescriptor;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "U\u00f3\u0096a\u00a2\u0002\u00bcs\u008e\u00f7\u0082u?%`&";
                                 k = "U\u00f3\u0096a\u00a2\u0002\u00bcs\u008e\u00f7\u0082u?%`&".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
                           j2 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u0013\u00abH\u001f\u00d0k\u00db\u00fb\b\u00ac\u00d5Q\u00d8r\u00b0H\u0010.\u0011\u009d<g\u00fd\u00e6S\u009d\u00bc+\u00ebc1\u00df!";
                  k1 = "\u0013\u00abH\u001f\u00d0k\u00db\u00fb\b\u00ac\u00d5Q\u00d8r\u00b0H\u0010.\u0011\u009d<g\u00fd\u00e6S\u009d\u00bc+\u00ebc1\u00df!"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 1248;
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
            throw new RuntimeException("su/catlean/ft", exception);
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
         throw new RuntimeException("su/catlean/ft" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 9780;
      if (f[i] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ft", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/ft" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
