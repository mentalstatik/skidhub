package su.catlean.config;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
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
import kotlin.collections.CollectionsKt;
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
import su.catlean.model.i9;
import su.catlean.net.su;

@Serializable
public final class t4 {
   @NotNull
   public static final i9 w;
   @NotNull
   private final String G;
   @NotNull
   private List y;
   @JvmField
   @NotNull
   private static final Lazy[] d;
   private static String W;
   private static final long a = xf.a(2262498392461716976L, 6027047045278956330L, MethodHandles.lookup().lookupClass()).a(165180553502862L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;

   public t4(@NotNull String var1, long var2, @NotNull List var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"g">(25748, 5406319633115091249L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"g">(9289, 5129900075351101931L ^ var2));
      super();
      this.G = var1;
      this.y = var4;
   }

   public t4(String var1, char var2, List var3, int var4, DefaultConstructorMarker var5, long var6) {
      long i = ((long)var2 << 48 | var6 << 16 >>> 16) ^ a;
      long j = i ^ 113752343190575L;
      if ((var4 & 2) != 0) {
         var3 = CollectionsKt.emptyList();
      }

      this(var1, j, var3);
   }

   @NotNull
   public final String N() {
      return this.G;
   }

   @NotNull
   public final List q() {
      return this.y;
   }

   public final void d(@NotNull List var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"g">(25021, 6221779106480126941L ^ var2));
      this.y = var1;
   }

   @NotNull
   public final String I() {
      return this.G;
   }

   @NotNull
   public final List m() {
      return this.y;
   }

   @NotNull
   public final t4 L(long var1, @NotNull String var3, @NotNull List var4) {
      var1 = a ^ var1;
      long i = var1 ^ 48829086880856L;
      Intrinsics.checkNotNullParameter(var3, a<"g">(7792, 5807248197770342380L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"g">(10712, 4841633774298945606L ^ var1));
      return new t4(var3, i, var4);
   }

   public static t4 e(t4 var0, long var1, String var3, List var4, int var5, Object var6) {
      var1 = a ^ var1;
      long i = var1 ^ 56992433412805L;
      int j = xm.a<"m">(1960030042638340245L, var1);

      int k;
      label25: {
         label24: {
            try {
               k = var5 & 1;
               if (j != 0) {
                  break label25;
               }

               if (k == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 1919089383994758367L, var1);
            }

            var3 = var0.G;
         }

         k = var5 & 2;
      }

      if (k != 0) {
         var4 = var0.y;
      }

      return var0.L(i, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 46491310590072L;
      String s = this.G;
      List list = this.y;
      return a<"g">(8103, 5959619682755438401L ^ i) + s + a<"g">(2459, 8900851136507638138L ^ i) + list + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 120507795033739L;
      int j = this.G.hashCode();
      return j * (int)f + this.y.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t4.txt]
   }

   @JvmStatic
   public static final void J(t4 param0, long param1, CompositeEncoder param3, SerialDescriptor param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t4.txt]
   }

   public t4(int param1, String param2, long param3, List param5, SerializationConstructorMarker param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t4.txt]
   }

   private static final KSerializer i() {
      return new ArrayListSerializer(uc.Y);
   }

   public static final Lazy[] x() {
      return d;
   }

   static {
      long j1 = a ^ 87834838411519L;
      xm.a<"m">(null, -436222036779810903L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int l = 0;
      String s = "~\u00aaN\u00a5\u00e4A\u0096e);\fb\u0088u\u00ce< \u00c3*\u0082-y\u001aDq\u0019\u009f\u0088\u00e9\u00a7{\u00c3\u00f9\u00d9V\u00c3\u00a1\u00ed?\u00eb\u00d4\u001c\u00ec\u00dd\u00eci\u00b3-\u0017\u0010\u00ef^\u0097\u00dblf\u001e\u0015D\u00bfc\u00a3g\u00dc\u008e\u0087\u0010\u00da\u00ef*M\u00e3\u000b\u00b6T\u00bc\u00e8\u00b8\u00c0\u00f9\u00abi\u00ca\u0010ZtT\u0088\u0080A\u00f2E{\u009f\u00bf\u00f2\u00fe\\\u0013d";
      int i1 = "~\u00aaN\u00a5\u00e4A\u0096e);\fb\u0088u\u00ce< \u00c3*\u0082-y\u001aDq\u0019\u009f\u0088\u00e9\u00a7{\u00c3\u00f9\u00d9V\u00c3\u00a1\u00ed?\u00eb\u00d4\u001c\u00ec\u00dd\u00eci\u00b3-\u0017\u0010\u00ef^\u0097\u00dblf\u001e\u0015D\u00bfc\u00a3g\u00dc\u008e\u0087\u0010\u00da\u00ef*M\u00e3\u000b\u00b6T\u00bc\u00e8\u00b8\u00c0\u00f9\u00abi\u00ca\u0010ZtT\u0088\u0080A\u00f2E{\u009f\u00bf\u00f2\u00fe\\\u0013d"
         .length();
      char c0 = 16;
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     b = astring;
                     c = new String[7];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 3761127573825177059L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     f = l1;
                     w = new i9(null);
                     Lazy[] alazy = new Lazy[]{null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, t4::i)};
                     d = alazy;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((k1 += c0) < i1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "HH:H6\u0084\f~\u0095\u000bxk$y\u000e\u00df(\u00f3\u00bf\u0085\u00ee\u00d0\u00bb\u0089\u0089\u0082\u008d\u000f\u00f5k\b\u00c3I\u00cd\u00ec*\u00a3\u00be\u0093\u00f3u#\u001b\u001a\u00de\u00b0l\u00bd\r\u00eb\u009fp&^\u00a2\u00e30";
                  i1 = "HH:H6\u0084\f~\u0095\u000bxk$y\u000e\u00df(\u00f3\u00bf\u0085\u00ee\u00d0\u00bb\u0089\u0089\u0082\u008d\u000f\u00f5k\b\u00c3I\u00cd\u00ec*\u00a3\u00be\u0093\u00f3u#\u001b\u001a\u00de\u00b0l\u00bd\r\u00eb\u009fp&^\u00a2\u00e30"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   public static void e(String var0) {
      W = var0;
   }

   public static String A() {
      return W;
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 8445;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/t4", exception);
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
         throw new RuntimeException("su/catlean/t4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
