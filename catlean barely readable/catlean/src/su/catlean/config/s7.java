package su.catlean.config;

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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.c1;
import su.catlean.net.su;

@Serializable
public final class s7 {
   @NotNull
   public static final c1 i;
   @NotNull
   private final String y;
   @NotNull
   private final String v;
   private static String[] Q;
   private static final long a = xf.a(-8338075449934128902L, 5742973570848685882L, MethodHandles.lookup().lookupClass()).a(119305705817179L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public s7(long var1, @NotNull String var3, @NotNull String var4) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"q">(13335, 4195540791659890002L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"q">(26045, 5027673804479321337L ^ var1));
      super();
      this.y = var3;
      this.v = var4;
   }

   @NotNull
   public final String a() {
      return this.y;
   }

   @NotNull
   public final String Q() {
      return this.v;
   }

   @NotNull
   public final String G() {
      return this.y;
   }

   @NotNull
   public final String f() {
      return this.v;
   }

   @NotNull
   public final s7 E(@NotNull String var1, char var2, int var3, @NotNull String var4, int var5) {
      long ix = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var5 << 48 >>> 48) ^ a;
      long j = ix ^ 132837411504845L;
      Intrinsics.checkNotNullParameter(var1, a<"q">(8269, 5092002858301385219L ^ ix));
      Intrinsics.checkNotNullParameter(var4, a<"q">(3930, 1717445421400048912L ^ ix));
      return new s7(j, var1, var4);
   }

   public static s7 o(s7 var0, long var1, String var3, String var4, int var5, Object var6) {
      var1 = a ^ var1;
      long j1 = var1 ^ 90496190868426L;
      int ix = (int)((var1 ^ 90496190868426L) >>> 48);
      int j = (int)((var1 ^ 90496190868426L) << 16 >>> 32);
      int k = (int)(j1 << 48 >>> 48);
      int l = xm.a<"m">(8449943368112680875L, var1);

      int i1;
      label25: {
         label24: {
            try {
               i1 = var5 & 1;
               if (l == 0) {
                  break label25;
               }

               if (i1 == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 8456635820385837654L, var1);
            }

            var3 = var0.y;
         }

         i1 = var5 & 2;
      }

      if (i1 != 0) {
         var4 = var0.v;
      }

      return var0.E(var3, (char)ix, j, var4, k);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 21527757564874L;
      String s = this.y;
      String s1 = this.v;
      return a<"q">(12671, 4606862093149949735L ^ ix) + s + a<"q">(19591, 3098540499672085211L ^ ix) + s1 + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 5990115588105L;
      int j = this.y.hashCode();
      return j * (int)e + this.v.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/s7.txt]
   }

   @JvmStatic
   public static final void E(s7 var0, CompositeEncoder var1, SerialDescriptor var2) {
      var1.encodeStringElement(var2, 0, var0.y);
      var1.encodeStringElement(var2, 1, var0.v);
   }

   public s7(int var1, long var2, String var4, String var5, SerializationConstructorMarker var6) {
      var2 = a ^ var2;
      if (3 != (3 & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, 3, g_.K.getDescriptor());
      }

      super();
      this.y = var4;
      this.v = var5;
   }

   static {
      long j1 = a ^ 56065521144786L;
      xm.a<"m">(null, -1477785043449977842L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int l = 0;
      String s = "\u009c\u001a\u00e99\u00da\u00d7\u0007\u00b0\u00bc\u00e3\u00bc\u0018\u00db\u0091\u008a\u00b1:\u009b^\u00bc\f\u007f\u0006\u00b0\u00bb\u00ae\u0084\u00ad\u00f1C\u00f2\u00ba\u00ea\u00b2\u00f1d\u00de?\u0095\u00b7\u0010\u00dc\u0018]\u0092D\u00eb\u000e\u00bf\u0004\u00fdi\u00ba\u0005P6}\u0010\u00de_3\u00d4\u0099\u001d\r_\u009b\u009e|\u0000\u008e>`\u0017\u0010\u00d2wms\u00b7\u00cc\u0010\u0010\u008d\u0085\u00a7\u009b\u00db\u009d\u00f5\u00fc";
      int i1 = "\u009c\u001a\u00e99\u00da\u00d7\u0007\u00b0\u00bc\u00e3\u00bc\u0018\u00db\u0091\u008a\u00b1:\u009b^\u00bc\f\u007f\u0006\u00b0\u00bb\u00ae\u0084\u00ad\u00f1C\u00f2\u00ba\u00ea\u00b2\u00f1d\u00de?\u0095\u00b7\u0010\u00dc\u0018]\u0092D\u00eb\u000e\u00bf\u0004\u00fdi\u00ba\u0005P6}\u0010\u00de_3\u00d4\u0099\u001d\r_\u009b\u009e|\u0000\u008e>`\u0017\u0010\u00d2wms\u00b7\u00cc\u0010\u0010\u008d\u0085\u00a7\u009b\u00db\u009d\u00f5\u00fc"
         .length();
      char c0 = '(';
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
                     c = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte2[ix] = (byte)(j1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 7625370578361549886L;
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
                     e = l1;
                     i = new c1(null);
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

                  s = "\u00c5t1\u0092\u00db\u0085\u001bD\u0085\u00ed\u00e0\u001a\u00dd\u00ff\u00cc\u001cp\u00b2r,\u00dc\u00b5\u00f5|\u0010\u00aa\u0017|\u00a9!+\u0006$\u0097\fV\u00a3\u00ce4k\u00f7";
                  i1 = "\u00c5t1\u0092\u00db\u0085\u001bD\u0085\u00ed\u00e0\u001a\u00dd\u00ff\u00cc\u001cp\u00b2r,\u00dc\u00b5\u00f5|\u0010\u00aa\u0017|\u00a9!+\u0006$\u0097\fV\u00a3\u00ce4k\u00f7"
                     .length();
                  c0 = 24;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   public static void x(String[] var0) {
      Q = var0;
   }

   public static String[] v() {
      return Q;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27735;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/s7", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/s7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
