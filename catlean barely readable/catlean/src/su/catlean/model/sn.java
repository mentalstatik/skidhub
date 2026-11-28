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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/sn.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class sn implements GeneratedSerializer {
   @NotNull
   public static final sn Q;
   @NotNull
   private static final SerialDescriptor r;
   private static final long a = xf.a(6878801628884620481L, 3102489969980168601L, MethodHandles.lookup().lookupClass()).a(185292749121676L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private sn() {
   }

   public final void A(long var1, @NotNull Encoder var3, @NotNull ng var4) {
      var1 = a ^ var1;
      long i = var1 ^ 43390796651310L;
      Intrinsics.checkNotNullParameter(var3, a<"q">(5193, 6782833318676704529L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"q">(1809, 6637859838340939328L ^ var1));
      SerialDescriptor serialdescriptor = r;
      CompositeEncoder compositeencoder = var3.beginStructure(serialdescriptor);
      ng.F(var4, compositeencoder, serialdescriptor, i);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final ng B(@NotNull Decoder param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/sn.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return r;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      long i = a ^ 83176749276942L;
      Lazy[] alazy = ng.u();
      KSerializer[] akserializer = new KSerializer[b<"f">(28895, 551897168216584237L ^ i)];
      akserializer[0] = StringSerializer.INSTANCE;
      akserializer[1] = (KSerializer)alazy[1].getValue();
      akserializer[2] = (KSerializer)alazy[2].getValue();
      akserializer[3] = (KSerializer)alazy[3].getValue();
      akserializer[4] = (KSerializer)alazy[4].getValue();
      akserializer[5] = (KSerializer)alazy[5].getValue();
      akserializer[b<"f">(19509, 8701426637646515394L ^ i)] = (KSerializer)alazy[b<"f">(13531, 4692593762347398196L ^ i)].getValue();
      akserializer[b<"f">(11314, 4855748534558502096L ^ i)] = (KSerializer)alazy[b<"f">(4921, 2041646394233164746L ^ i)].getValue();
      akserializer[b<"f">(23848, 7406054957760339404L ^ i)] = (KSerializer)alazy[b<"f">(28800, 6630961631015006311L ^ i)].getValue();
      akserializer[b<"f">(2627, 760357542926355134L ^ i)] = (KSerializer)alazy[b<"f">(22969, 4954331301895199058L ^ i)].getValue();
      akserializer[b<"f">(5659, 3958989262024513219L ^ i)] = (KSerializer)alazy[b<"f">(18337, 2207951499560404812L ^ i)].getValue();
      akserializer[b<"f">(28970, 5714378868345041348L ^ i)] = (KSerializer)alazy[b<"f">(29090, 6185000115360395609L ^ i)].getValue();
      akserializer[b<"f">(29849, 6590216445566514288L ^ i)] = (KSerializer)alazy[b<"f">(26045, 7897748253745669447L ^ i)].getValue();
      return akserializer;
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 65305692416455L;
      long j = i ^ 109666640307566L;
      this.A(j, var1, (ng)var2);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 25180991513183L;
      long j = i ^ 112327777972123L;
      return this.B(var1, j);
   }

   static {
      long l1 = a ^ 37315297100980L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[17];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/sn/2.txt>";
      int k1 = 1836 /* encrypted table #0, raw/blobs/sn/0.txt */;
      char c0 = ' ';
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
                     c = new String[17];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[34];
                     int j = 0;
                     String s = "<encrypted string table #3 — raw/blobs/sn/3.txt>";
                     int k = 1065 /* encrypted table #1, raw/blobs/sn/1.txt */;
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
                                    f = new Integer[34];
                                    Q = new sn();
                                    PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                                       a<"q">(20065, 972801146896177484L ^ l1), Q, b<"f">(21691, 6193448693235388397L ^ l1)
                                    );
                                    plugingeneratedserialdescriptor.addElement(a<"q">(8185, 6070706316272011487L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(8318, 2529199416448104261L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(1707, 1870801373719564672L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(17988, 4923065398034780515L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(4665, 2599877495704192275L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(11245, 7720163453521575106L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(11634, 4018462996241693270L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(8246, 2583827188139865886L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(20325, 2134690824531302473L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(10420, 5635129482963468182L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(2468, 1662477706117029511L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(22300, 3671136364029263922L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement(a<"q">(13020, 7528251424934536701L ^ l1), false);
                                    r = plugingeneratedserialdescriptor;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00d4Tr\u0011\u008f\u0007\u00e4\f\u0080:-\u00f7\u0002X\u0080\u000e";
                                 k = "\u00d4Tr\u0011\u008f\u0007\u00e4\f\u0080:-\u00f7\u0002X\u0080\u000e".length();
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

                  s1 = "\u0005\"@\u00c5z9\u00f9#\u008b\u00f4T\u00e5\u00da?`\u00bd\u00aa\u00cd\u00873JO+\" \u00a19\u00be\u00dd\u009b\u00eb\u00e3\u009an\u00b0\u00cc\u00d9/\u00ad \u0080P\u00eew!\u00c4\u00dbf\u00d0|\u00d2\u00b5=\u000f\u00fa\u008c}";
                  k1 = "\u0005\"@\u00c5z9\u00f9#\u008b\u00f4T\u00e5\u00da?`\u00bd\u00aa\u00cd\u00873JO+\" \u00a19\u00be\u00dd\u009b\u00eb\u00e3\u009an\u00b0\u00cc\u00d9/\u00ad \u0080P\u00eew!\u00c4\u00dbf\u00d0|\u00d2\u00b5=\u000f\u00fa\u008c}"
                     .length();
                  c0 = 24;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 13818;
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
            throw new RuntimeException("su/catlean/sn", exception);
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
         throw new RuntimeException("su/catlean/sn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 31122;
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
            throw new RuntimeException("su/catlean/sn", exception);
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
         throw new RuntimeException("su/catlean/sn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
