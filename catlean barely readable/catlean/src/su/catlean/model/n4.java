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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/n4.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class n4 implements GeneratedSerializer {
   @NotNull
   public static final n4 L;
   @NotNull
   private static final SerialDescriptor T;
   private static final long a = xf.a(-6718758546898229509L, -4038372889187170832L, MethodHandles.lookup().lookupClass()).a(21090372897218L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private n4() {
   }

   public final void w(long var1, @NotNull Encoder var3, @NotNull tw var4) {
      var1 = a ^ var1;
      long i = var1 ^ 5832918935164L;
      Intrinsics.checkNotNullParameter(var3, a<"l">(10629, 1093968278772684713L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"l">(12638, 5876532812392238960L ^ var1));
      SerialDescriptor serialdescriptor = T;
      CompositeEncoder compositeencoder = var3.beginStructure(serialdescriptor);
      tw.s(var4, i, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final tw F(long param1, @NotNull Decoder param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n4.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return T;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      long i = a ^ 132263029991065L;
      KSerializer[] akserializer = new KSerializer[b<"n">(19492, 447692387962688652L ^ i)];
      akserializer[0] = StringSerializer.INSTANCE;
      akserializer[1] = kf.f;
      akserializer[2] = BooleanSerializer.INSTANCE;
      akserializer[3] = StringSerializer.INSTANCE;
      akserializer[4] = StringSerializer.INSTANCE;
      akserializer[5] = StringSerializer.INSTANCE;
      akserializer[b<"n">(18529, 6570109487305593030L ^ i)] = StringSerializer.INSTANCE;
      akserializer[b<"n">(2537, 8162009928307331407L ^ i)] = BooleanSerializer.INSTANCE;
      return akserializer;
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 21390920915622L;
      long j = i ^ 15821768435194L;
      this.w(j, var1, (tw)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 25428059346942L;
      long j = i ^ 55294654040319L;
      return this.F(j, var1);
   }

   static {
      long l1 = a ^ 78289387504886L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[12];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/n4/1.txt>";
      int k1 = 831 /* encrypted table #0, raw/blobs/n4/0.txt */;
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
                     c = new String[12];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[14];
                     int j = 0;
                     String s = "\u00c1Q\u0000\u00dce\u009a\u000e\u008a\u0084p\u008a\u0099j\u00ac\u00d4o\u0094i\u00b2w\u001c\u0011w6$Q\u0094\u00b5\u00d4\u000bK\u0081x\u00c5\u009f\u00edk(@\u009d\n4\u001b\u00d2\u00e0+\u00cbw\u00d1\u00e98\u00c1+\u00066N\u0090\u00d9_\u00a3\u001dh\u0007\b\u00be\f\u00a1\u00c9\u0019\u00cc+Z\u00c77\u008a\u00f2\u00a9M\u00e8\n\u00c9*Gk\u0098`\u0010\u00e9}\u007f(D\u00a7Gx\u0012";
                     int k = "\u00c1Q\u0000\u00dce\u009a\u000e\u008a\u0084p\u008a\u0099j\u00ac\u00d4o\u0094i\u00b2w\u001c\u0011w6$Q\u0094\u00b5\u00d4\u000bK\u0081x\u00c5\u009f\u00edk(@\u009d\n4\u001b\u00d2\u00e0+\u00cbw\u00d1\u00e98\u00c1+\u00066N\u0090\u00d9_\u00a3\u001dh\u0007\b\u00be\f\u00a1\u00c9\u0019\u00cc+Z\u00c77\u008a\u00f2\u00a9M\u00e8\n\u00c9*Gk\u0098`\u0010\u00e9}\u007f(D\u00a7Gx\u0012"
                        .length();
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
                                    f = new Integer[14];
                                    L = new n4();
                                    PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                                       a<"l">(31357, 8334814217665714001L ^ l1), L, b<"n">(13263, 7016745772369135882L ^ l1)
                                    );
                                    plugingeneratedserialdescriptor.addElement(a<"l">(17850, 8592175969479960723L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"l">(9278, 6618464079156398353L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"l">(20413, 1228306180067009174L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"l">(22167, 3593273609650256816L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"l">(12750, 2301069988754054374L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"l">(32202, 8164795840126685408L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"l">(14576, 7325789213930051037L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"l">(8358, 723345989108714888L ^ l1), false);
                                    T = plugingeneratedserialdescriptor;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00f1\u0012\u00fc\u00acy%\u00f6\u00da\u0018\u00f8\u00c9\u0001f\u0006$\u00cb";
                                 k = "\u00f1\u0012\u00fc\u00acy%\u00f6\u00da\u0018\u00f8\u00c9\u0001f\u0006$\u00cb".length();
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

                  s1 = "\u0092v\u00b8J\u0094/\u0086i\u0082P\u00eeO7\u000f\u000fz\u0010\u00d9\u0083\u0003t\u00ce\u00fa\u0091\u00d3\u009d\u0084\u0084$\u00bf+\u00a1\u0095";
                  k1 = "\u0092v\u00b8J\u0094/\u0086i\u0082P\u00eeO7\u000f\u000fz\u0010\u00d9\u0083\u0003t\u00ce\u00fa\u0091\u00d3\u009d\u0084\u0084$\u00bf+\u00a1\u0095"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 378;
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
            throw new RuntimeException("su/catlean/n4", exception);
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
         throw new RuntimeException("su/catlean/n4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 5784;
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
            throw new RuntimeException("su/catlean/n4", exception);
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
         throw new RuntimeException("su/catlean/n4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
