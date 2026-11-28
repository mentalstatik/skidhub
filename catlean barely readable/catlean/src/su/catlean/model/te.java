package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class te {
   @NotNull
   public static final t7 O;
   @NotNull
   private final List a;
   @NotNull
   private final List j;
   @NotNull
   private final List R;
   @JvmField
   @NotNull
   private static final Lazy[] E;
   private static final long b = xf.a(3858407281220444164L, -7559743835371537344L, MethodHandles.lookup().lookupClass()).a(130966977996782L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public te(@NotNull List var1, @NotNull List var2, @NotNull List var3, long var4) {
      var4 = b ^ var4;
      Intrinsics.checkNotNullParameter(var1, a<"x">(31610, 4523531605555351709L ^ var4));
      Intrinsics.checkNotNullParameter(var2, a<"x">(18118, 7505991822233873707L ^ var4));
      Intrinsics.checkNotNullParameter(var3, a<"x">(15070, 3167576739860042046L ^ var4));
      super();
      this.a = var1;
      this.j = var2;
      this.R = var3;
   }

   public te(long var1, List var3, List var4, List var5, int var6, DefaultConstructorMarker var7) {
      var1 = b ^ var1;
      long i = var1 ^ 4304177491252L;
      if ((var6 & 1) != 0) {
         var3 = new ArrayList();
      }

      if ((var6 & 2) != 0) {
         var4 = new ArrayList();
      }

      if ((var6 & 4) != 0) {
         var5 = new ArrayList();
      }

      this(var3, var4, var5, i);
   }

   @NotNull
   public final List s() {
      return this.a;
   }

   @NotNull
   public final List H() {
      return this.j;
   }

   @NotNull
   public final List O() {
      return this.R;
   }

   @NotNull
   public final List M() {
      return this.a;
   }

   @NotNull
   public final List U() {
      return this.j;
   }

   @NotNull
   public final List j() {
      return this.R;
   }

   @NotNull
   public final te P(@NotNull List var1, long var2, @NotNull List var4, @NotNull List var5) {
      var2 = b ^ var2;
      long i = var2 ^ 32757993998804L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(5067, 5801606922622900240L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"x">(16164, 1958236499484095736L ^ var2));
      Intrinsics.checkNotNullParameter(var5, a<"x">(30772, 4685415787814908908L ^ var2));
      return new te(var1, var4, var5, i);
   }

   public static te t(te var0, List var1, long var2, List var4, List var5, int var6, Object var7) {
      var2 = b ^ var2;
      long i = var2 ^ 37047659290334L;
      int jx = xm.a<"m">(5860068933529574133L, var2);

      int k;
      label41: {
         label40: {
            try {
               k = var6 & 1;
               if (jx != 0) {
                  break label41;
               }

               if (k == 0) {
                  break label40;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 5768586501005566113L, var2);
            }

            var1 = var0.a;
         }

         k = var6 & 2;
      }

      label32: {
         label31: {
            try {
               if (jx != 0) {
                  break label32;
               }

               if (k == 0) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 5768586501005566113L, var2);
            }

            var4 = var0.j;
         }

         k = var6 & 4;
      }

      if (k != 0) {
         var5 = var0.R;
      }

      return var0.P(var1, i, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      long i = b ^ 84345613568642L;
      List list = this.R;
      List list1 = this.j;
      List list2 = this.a;
      return a<"x">(18083, 3523957044463274119L ^ i)
         + list2
         + a<"x">(18121, 2470205068097554666L ^ i)
         + list1
         + a<"x">(3939, 5824955557457445185L ^ i)
         + list
         + ")";
   }

   @Override
   public int hashCode() {
      long i = b ^ 93078061877857L;
      int jx = this.a.hashCode();
      jx = jx * b<"j">(6416, 2059805326045265083L ^ i) + this.j.hashCode();
      return jx * b<"j">(32722, 6020916097470454395L ^ i) + this.R.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/te.txt]
   }

   @JvmStatic
   public static final void N(te param0, CompositeEncoder param1, int param2, SerialDescriptor param3, byte param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/te.txt]
   }

   public te(int param1, List param2, List param3, List param4, long param5, SerializationConstructorMarker param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/te.txt]
   }

   public te(long var1) {
      var1 = b ^ var1;
      long i = var1 ^ 132556929507102L;
      this(i, null, null, null, b<"j">(8164, 3029136685440544069L ^ var1), null);
   }

   private static final KSerializer u() {
      return new ArrayListSerializer(n4.L);
   }

   private static final KSerializer g() {
      return new ArrayListSerializer(zu.y);
   }

   private static final KSerializer Y() {
      return new ArrayListSerializer(la.a);
   }

   public static final Lazy[] E() {
      return E;
   }

   static {
      long i1 = b ^ 96246484386149L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/te/1.txt>";
      int l1 = 939 /* encrypted table #0, raw/blobs/te/0.txt */;
      char c0 = ' ';
      int i2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int j2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (j2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     c = astring;
                     d = new String[9];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int jx = 0;
                     String s = "\tb\u0096d\u00bd\u00e5\u00ce~E<\u0018\u00dc\u00bb\u001d01\u007fGwr\u00df\t!\u00c3";
                     int k = "\tb\u0096d\u00bd\u00e5\u00ce~E<\u0018\u00dc\u00bb\u001d01\u007fGwr\u00df\t!\u00c3".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = jx++;
                        long l = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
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
                        byte b1 = -1;
                        along[j2] = k2;
                     } while (b0 < k);

                     f = along;
                     g = new Integer[3];
                     O = new t7(null);
                     Lazy[] alazy = new Lazy[]{
                        LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, te::u),
                        LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, te::g),
                        LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, te::Y)
                     };
                     E = alazy;
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "\u0007\u0098\u00e0$R\u0098C\u00c8\u00d1\u00bed\u000b\u00ffd5\"QI\u00bd\u0089Fp\u00b7\u00f0)\u00f2\u0019\u00a1\u00fe\u00fa\\' \u00f5(\u00e2\u00f1ik}\u00c8M\u00faVp\u0001\u001f\u000b\u00b9@c\u0005\u00c7\u00a8s\u001f\u009b\u0087\u00fb\u001b\u00d6?\u00fe\u001f\u00ef";
                  l1 = "\u0007\u0098\u00e0$R\u0098C\u00c8\u00d1\u00bed\u000b\u00ffd5\"QI\u00bd\u0089Fp\u00b7\u00f0)\u00f2\u0019\u00a1\u00fe\u00fa\\' \u00f5(\u00e2\u00f1ik}\u00c8M\u00faVp\u0001\u001f\u000b\u00b9@c\u0005\u00c7\u00a8s\u001f\u009b\u0087\u00fb\u001b\u00d6?\u00fe\u001f\u00ef"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27982;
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
            throw new RuntimeException("su/catlean/te", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
      long jx = (Long)var3[1];
      String s = a(i, jx);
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
         throw new RuntimeException("su/catlean/te" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 17953;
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
         long jx = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/te", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(i, jx);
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
         throw new RuntimeException("su/catlean/te" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
