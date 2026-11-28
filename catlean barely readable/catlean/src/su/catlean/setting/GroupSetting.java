package su.catlean.setting;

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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;

public final class GroupSetting extends Setting {
   @NotNull
   private final Json b;
   private static int W;
   private static final long f = xf.a(7951277094951802695L, 6518940137389083250L, MethodHandles.lookup().lookupClass()).a(255362368104901L);
   private static final String[] g;
   private static final String[] k;
   private static final Map m = new HashMap(13);
   private static final long n;

   public GroupSetting(@NotNull String var1, long var2, @NotNull Condition var4, short var5, @NotNull Function0 var6) {
      long i = (var2 << 16 | (long)var5 << 48 >>> 48) ^ f;
      long j = i ^ 19076631316514L;
      Intrinsics.checkNotNullParameter(var1, b<"n">(17383, 7146791739178331582L ^ i));
      Intrinsics.checkNotNullParameter(var4, b<"n">(11845, 3825979719357644830L ^ i));
      Intrinsics.checkNotNullParameter(var6, b<"n">(2983, 2336570416602768889L ^ i));
      super(var1, var4, null, null, var6, j, (int)n, null);
      this.b = JsonKt.Json$default(null, GroupSetting::g, 1, null);
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, b<"n">(2638, 8462402086479842518L ^ var2));
      this.f(this.f());
   }

   @NotNull
   @Override
   public String toString() {
      long i = f ^ 130259709223064L;
      return b<"n">(19105, 4710854888365580973L ^ i) + this.J();
   }

   private static final boolean y() {
      return true;
   }

   private static final Unit g(JsonBuilder var0) {
      long i = f ^ 31091903206678L;
      Intrinsics.checkNotNullParameter(var0, b<"n">(31951, 5533832559748456783L ^ i));
      var0.setIgnoreUnknownKeys(true);
      var0.setEncodeDefaults(true);
      return Unit.INSTANCE;
   }

   public static void W(int var0) {
      W = var0;
   }

   public static int g() {
      return W;
   }

   public static int x() {
      int i = g();

      try {
         return i == 0 ? 123 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long j1 = f ^ 45366235941666L;
      xm.a<"m">(124, -7362249370253233419L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int kx = 1; kx < 8; kx++) {
         abyte2[kx] = (byte)(j1 << kx * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int l = 0;
      String s = "\u00e5\u001b\u0099\u0016\u00c2\u00a5\u009f\u001d\u0010\u001a<\u008d\u0012\u0001\u00be@+l\u00ea\u0091\u00f8KF>\u0018\u00b1\u0090\u00f4*\u00c4v\u0094\u00f9\\'\u009d\u00d0iI\u00d4\u00f3\u0089:\u0012\u00f0\u00a5\u008a\u00fd&\u0010\u00c9\u00d0\u000f[\u0089\u00eb\u00ec\u00b8\u0011OP8\u001c\u0082\u009b-\u0010$\u00d1\u00f7L\u00de\u008b\u00fa.\u009f\u009aP\u00ba\u0013\\\u0007\u00a6";
      int i1 = "\u00e5\u001b\u0099\u0016\u00c2\u00a5\u009f\u001d\u0010\u001a<\u008d\u0012\u0001\u00be@+l\u00ea\u0091\u00f8KF>\u0018\u00b1\u0090\u00f4*\u00c4v\u0094\u00f9\\'\u009d\u00d0iI\u00d4\u00f3\u0089:\u0012\u00f0\u00a5\u008a\u00fd&\u0010\u00c9\u00d0\u000f[\u0089\u00eb\u00ec\u00b8\u0011OP8\u001c\u0082\u009b-\u0010$\u00d1\u00f7L\u00de\u008b\u00fa.\u009f\u009aP\u00ba\u0013\\\u0007\u00a6"
         .length();
      char c0 = 24;
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     g = astring;
                     k = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 6701255715996603832L;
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
                     n = l1;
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

                  s = "\u00ddYu\u00ca\u009f\u00fa\u00eb\u00d6\u00fe\u00cfR\u009e\u00ef\u00dfkQ\u0010\u00c7}\u00b90PK&\u000fy\u0000@:9\u0004\u00e9N";
                  i1 = "\u00ddYu\u00ca\u009f\u00fa\u00eb\u00d6\u00fe\u00cfR\u009e\u00ef\u00dfkQ\u0010\u00c7}\u00b90PK&\u000fy\u0000@:9\u0004\u00e9N".length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 7108;
      if (k[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])m.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/hf", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = g[i].getBytes("ISO-8859-1");
         k[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return k[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/hf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
