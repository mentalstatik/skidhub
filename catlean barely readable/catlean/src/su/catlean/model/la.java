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
// [body not decompilable by Vineflower — bytecode: raw/bytecode/la.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class la implements GeneratedSerializer {
   @NotNull
   public static final la a;
   @NotNull
   private static final SerialDescriptor Y;
   private static final long b = xf.a(-4629561146420523445L, 3028540219836831450L, MethodHandles.lookup().lookupClass()).a(227468863119678L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   private la() {
   }

   public final void s(@NotNull Encoder var1, int var2, @NotNull vx var3, int var4) {
      long i = ((long)var2 << 32 | (long)var4 << 32 >>> 32) ^ b;
      Intrinsics.checkNotNullParameter(var1, a<"l">(8118, 1992267455508017133L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"l">(32601, 2970597368723869443L ^ i));
      SerialDescriptor serialdescriptor = Y;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      vx.t(var3, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final vx h(@NotNull Decoder param1, char param2, char param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/la.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return Y;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      return new KSerializer[]{StringSerializer.INSTANCE, kf.f, BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE};
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = b ^ 6894557920005L;
      int j = (int)((i ^ 74095960393143L) >>> 32);
      int k = (int)((i ^ 74095960393143L) << 32 >>> 32);
      this.s(var1, j, (vx)var2, k);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = b ^ 21622382587403L;
      long i1 = i ^ 113620554856547L;
      int j = (int)((i ^ 113620554856547L) >>> 48);
      int k = (int)((i ^ 113620554856547L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);
      return this.h(var1, (char)j, (char)k, l);
   }

   static {
      long l1 = b ^ 125428852758565L;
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
      String s1 = "\u001e\u00b6\u0091\u008c\u0085\u008e`\u00da\u0004\u00c7\u00c5\u008a\u00c2\u00e1\u00c3\u00a3\u0010\u00cc\u00c9\u00f8\u00a6\u00ff\u0019>\u00da\u000e\u00e7\n\u008a\u00b8\u008d~^\u0010u\u00ac\u0015\u00e8\u00a4\u00ae\u001e\u0085K\u00be\u0006\u00ca\tJ\u00d5\u0084\u0010#\u008dni\u00d2\u00d4\u001f\u000b\u00d3\u00be\u00a8\u0086(\t\u0004\u00dd\u0010v\u0098\u0093\u0085m\u00efk\u00bc\u00d9\u001eU+\u00d3\u00b2Q\u0007\u0010\u00e0\u0082\u00e5\u0011\u009c\u00cc\u0080\u00b7\u00a2\u00ba\u00c9*eQ\rg\u0010\u00adu\u0094\u0006\u00be\u0082\u00bd\u008cN\u00eeZ\u009b\u0007\u00b3d\t";
      int k1 = "\u001e\u00b6\u0091\u008c\u0085\u008e`\u00da\u0004\u00c7\u00c5\u008a\u00c2\u00e1\u00c3\u00a3\u0010\u00cc\u00c9\u00f8\u00a6\u00ff\u0019>\u00da\u000e\u00e7\n\u008a\u00b8\u008d~^\u0010u\u00ac\u0015\u00e8\u00a4\u00ae\u001e\u0085K\u00be\u0006\u00ca\tJ\u00d5\u0084\u0010#\u008dni\u00d2\u00d4\u001f\u000b\u00d3\u00be\u00a8\u0086(\t\u0004\u00dd\u0010v\u0098\u0093\u0085m\u00efk\u00bc\u00d9\u001eU+\u00d3\u00b2Q\u0007\u0010\u00e0\u0082\u00e5\u0011\u009c\u00cc\u0080\u00b7\u00a2\u00ba\u00c9*eQ\rg\u0010\u00adu\u0094\u0006\u00be\u0082\u00bd\u008cN\u00eeZ\u009b\u0007\u00b3d\t"
         .length();
      char c0 = 16;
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
                     c = astring;
                     d = new String[9];
                     h = new HashMap(13);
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
                     String s = "4\u00be\u0082\u00b8\u00d0\u0097\r\u0010Z\u00bf8\u00db9\u000ebI";
                     int k = "4\u00be\u0082\u00b8\u00d0\u0097\r\u0010Z\u00bf8\u00db9\u000ebI".length();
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
                                    f = along;
                                    g = new Integer[4];
                                    a = new la();
                                    PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                                       a<"l">(8952, 3798665013705298230L ^ l1), a, 5
                                    );
                                    plugingeneratedserialdescriptor.addElement(a<"l">(3354, 5493572660613775065L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"l">(7334, 4172435084107837284L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"l">(14661, 2357604583025592960L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"l">(32073, 480167595512925832L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"l">(15448, 2678289733927292828L ^ l1), false);
                                    Y = plugingeneratedserialdescriptor;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "L\u0007\u00d1@\u0018\u00ee\u000b\u00e5f\u00be\u00ebq\u00e6\u00bd\u00f5\u00b9";
                                 k = "L\u0007\u00d1@\u0018\u00ee\u000b\u00e5f\u00be\u00ebq\u00e6\u00bd\u00f5\u00b9".length();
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

                  s1 = "\u001d\u00af!\u00fd\n\u00aa:4\u0004\u00cct)\u0082I\u0091\u0094\u0018\u001c\u00ab\u00db\u00e0u\u00bc\u00b4\u00b9&\u009d\u0004#\u009b\u008a\u0089;\u00f5y\u000f\u0002\u00ca\u00c8Q\u00b5";
                  k1 = "\u001d\u00af!\u00fd\n\u00aa:4\u0004\u00cct)\u0082I\u0091\u0094\u0018\u001c\u00ab\u00db\u00e0u\u00bc\u00b4\u00b9&\u009d\u0004#\u009b\u008a\u0089;\u00f5y\u000f\u0002\u00ca\u00c8Q\u00b5"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 3817;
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
            throw new RuntimeException("su/catlean/la", exception);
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
         throw new RuntimeException("su/catlean/la" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 20610;
      if (g[i] == null) {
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
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/la", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/la" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
