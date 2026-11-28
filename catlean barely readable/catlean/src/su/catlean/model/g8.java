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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

/** @deprecated */
// [body not decompilable by Vineflower — bytecode: raw/bytecode/g8.txt]
@Deprecated(
   message = "This synthesized declaration should not be used directly",
   level = DeprecationLevel.HIDDEN
)
public final class g8 implements GeneratedSerializer {
   @NotNull
   public static final g8 r;
   @NotNull
   private static final SerialDescriptor Y;
   private static final long a = xf.a(-7957034212049049319L, -5169693192381612644L, MethodHandles.lookup().lookupClass()).a(191967400147298L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private g8() {
   }

   public final void Y(@NotNull Encoder var1, @NotNull zs var2, long var3) {
      var3 = a ^ var3;
      int i = (int)((var3 ^ 116396005923252L) >>> 56);
      long j = (var3 ^ 116396005923252L) << 8 >>> 8;
      Intrinsics.checkNotNullParameter(var1, a<"t">(28720, 7343028560909652649L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"t">(7940, 2576923939098869151L ^ var3));
      SerialDescriptor serialdescriptor = Y;
      CompositeEncoder compositeencoder = var1.beginStructure(serialdescriptor);
      zs.k((byte)i, var2, j, compositeencoder, serialdescriptor);
      compositeencoder.endStructure(serialdescriptor);
   }

   @NotNull
   public final zs M(@NotNull Decoder param1, int param2, byte param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/g8.txt]
   }

   @NotNull
   @Override
   public final SerialDescriptor getDescriptor() {
      return Y;
   }

   @NotNull
   @Override
   public final KSerializer[] childSerializers() {
      long i = a ^ 125751224827607L;
      KSerializer[] akserializer = new KSerializer[b<"l">(4314, 5987332967605706963L ^ i)];
      akserializer[0] = StringSerializer.INSTANCE;
      akserializer[1] = IntSerializer.INSTANCE;
      akserializer[2] = IntSerializer.INSTANCE;
      akserializer[3] = IntSerializer.INSTANCE;
      akserializer[4] = StringSerializer.INSTANCE;
      akserializer[5] = IntSerializer.INSTANCE;
      akserializer[b<"l">(29021, 4045762690093203798L ^ i)] = BooleanSerializer.INSTANCE;
      return akserializer;
   }

   @NotNull
   @Override
   public KSerializer[] typeParametersSerializers() {
      return GeneratedSerializer.super.typeParametersSerializers();
   }

   @Override
   public void serialize(Encoder var1, Object var2) {
      long i = a ^ 89575164904138L;
      long j = i ^ 15352854980624L;
      this.Y(var1, (zs)var2, j);
   }

   @Override
   public Object deserialize(Decoder var1) {
      long i = a ^ 10900700744592L;
      long i1 = i ^ 60103442922709L;
      int j = (int)((i ^ 60103442922709L) >>> 32);
      int k = (int)((i ^ 60103442922709L) << 32 >>> 56);
      int l = (int)(i1 << 40 >>> 40);
      return this.M(var1, j, (byte)k, l);
   }

   static {
      long l1 = a ^ 83181308362242L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int j1 = 0;
      String s1 = "\u0085\u00ff\u0011G[I&\u0006\u0091\t\u009ftz\u00a6\u00aeF8\u00bb\u001b\u00db\u00cc\u00c9\u00947\u0010\u0000\u00c9\u00aa\u0000\u00d60\u00d7\u00c2\u00c6i\u00c3\u00af\u00ca\u0000\u00a4[\u0010\u000f\u00f7\u00fc\u00d4\u000b\u009a\u00e9S\u00ddR`\u001bWR\u00f4\u00fe\u0010\u00edi70\u00ff\u0092\u00ad^\u008f\u0093\u00c1\u00f4*Zj\u0088\u0018\u0086\u00a6\u009b\u0097&\u00a6\u0003\u0014\u0007Y9\u00c6\u00b6\u00cbWf\u0094\u00b6\u00da\u00ae\u0093\u0094\u0017z\u0010Z\u008duxA\u00a1\u00e4$\u00d2-C&\u009f\u0019n\u00cf";
      int k1 = "\u0085\u00ff\u0011G[I&\u0006\u0091\t\u009ftz\u00a6\u00aeF8\u00bb\u001b\u00db\u00cc\u00c9\u00947\u0010\u0000\u00c9\u00aa\u0000\u00d60\u00d7\u00c2\u00c6i\u00c3\u00af\u00ca\u0000\u00a4[\u0010\u000f\u00f7\u00fc\u00d4\u000b\u009a\u00e9S\u00ddR`\u001bWR\u00f4\u00fe\u0010\u00edi70\u00ff\u0092\u00ad^\u008f\u0093\u00c1\u00f4*Zj\u0088\u0018\u0086\u00a6\u009b\u0097&\u00a6\u0003\u0014\u0007Y9\u00c6\u00b6\u00cbWf\u0094\u00b6\u00da\u00ae\u0093\u0094\u0017z\u0010Z\u008duxA\u00a1\u00e4$\u00d2-C&\u009f\u0019n\u00cf"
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
                     c = new String[8];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[12];
                     int j = 0;
                     String s = "-S\u00f3\u00df&x=\u00a1/\u00cf\u0090T\u00f6\u0085\u00dd\u00a1@\u00c0\u00ce\u00d8'\u00f2F'\b-p\u00ef\u00e3\u00a2r\u0087i$B\u00ea\u00a0v\u00b1\u00d6\u00c1\u00d18\u00108a\u00dfz\u00b8\u0082\u00d8 /\u0002\u00e90\u00e8Rc\u00a9\u00a7?!\u0006\u00a2\u00b2\u0002\t\u00c0\u008c\u00df\u001f\u000e\u0017K?\u00bb\u00b0k\u00d9";
                     int k = "-S\u00f3\u00df&x=\u00a1/\u00cf\u0090T\u00f6\u0085\u00dd\u00a1@\u00c0\u00ce\u00d8'\u00f2F'\b-p\u00ef\u00e3\u00a2r\u0087i$B\u00ea\u00a0v\u00b1\u00d6\u00c1\u00d18\u00108a\u00dfz\u00b8\u0082\u00d8 /\u0002\u00e90\u00e8Rc\u00a9\u00a7?!\u0006\u00a2\u00b2\u0002\t\u00c0\u008c\u00df\u001f\u000e\u0017K?\u00bb\u00b0k\u00d9"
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
                                    f = new Integer[12];
                                    r = new g8();
                                    PluginGeneratedSerialDescriptor plugingeneratedserialdescriptor = new PluginGeneratedSerialDescriptor(
                                       a<"t">(3832, 7590321592882568002L ^ l1), r, b<"l">(31734, 6568559988644875053L ^ l1)
                                    );
                                    plugingeneratedserialdescriptor.addElement(a<"t">(15602, 7833942260380379470L ^ l1), false);
                                    plugingeneratedserialdescriptor.addElement("x", false);
                                    plugingeneratedserialdescriptor.addElement("y", false);
                                    plugingeneratedserialdescriptor.addElement("z", false);
                                    plugingeneratedserialdescriptor.addElement(a<"t">(25564, 808500029703845477L ^ l1), true);
                                    plugingeneratedserialdescriptor.addElement(a<"t">(5979, 8194482038362178277L ^ l1), true);
                                    plugingeneratedserialdescriptor.addElement(a<"t">(28588, 1173249832019196436L ^ l1), true);
                                    Y = plugingeneratedserialdescriptor;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "T\u0085WP\u00ac\u00bc\u0002A\u00c2P\\\bc[\u00ddI";
                                 k = "T\u0085WP\u00ac\u00bc\u0002A\u00c2P\\\bc[\u00ddI".length();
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

                  s1 = "B\u00b4\u00c0\u001dME\u00cakj*<\u00fdL5\u00ad\u0086\u0010hm\u00fd\u00f9q{\u00db\u0014\u0010\u0093\u00fd\u009c\u0010\u0092J\u00cf";
                  k1 = "B\u00b4\u00c0\u001dME\u00cakj*<\u00fdL5\u00ad\u0086\u0010hm\u00fd\u00f9q{\u00db\u0014\u0010\u0093\u00fd\u009c\u0010\u0092J\u00cf"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 2112;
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
            throw new RuntimeException("su/catlean/g8", exception);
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
         throw new RuntimeException("su/catlean/g8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 27941;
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
            throw new RuntimeException("su/catlean/g8", exception);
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
         throw new RuntimeException("su/catlean/g8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
