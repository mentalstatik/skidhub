package su.catlean.render;

import com.mojang.blaze3d.platform.Window;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.v8;

public final class ha {
   @NotNull
   public static final ha l;
   @NotNull
   private static final ArrayDeque q;
   private static String p;
   private static final long a = xf.a(-3089517188802185071L, 6345118395792701634L, MethodHandles.lookup().lookupClass()).a(97205953767553L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private ha() {
   }

   public final void x(@NotNull ScreenRectangle var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 87734540104311L;
      Intrinsics.checkNotNullParameter(var1, a<"p">(21681, 6666048885062471116L ^ var2));
      Window window1 = lz.B(i).getWindow();
      Intrinsics.checkNotNullExpressionValue(window1, a<"p">(23924, 1864447259068597258L ^ var2));
      Window window = window1;
      int j = window.getGuiScale();
      int k = RangesKt.coerceIn(var1.left() * j, 0, window.getWidth());
      int lx = RangesKt.coerceIn(window.getHeight() - var1.bottom() * j, 0, window.getHeight());
      int i1 = RangesKt.coerceIn(var1.right() * j, 0, window.getWidth());
      int j1 = RangesKt.coerceIn(window.getHeight() - var1.top() * j, 0, window.getHeight());
      q.addLast(new v8(k, lx, RangesKt.coerceAtLeast(i1 - k, 0), RangesKt.coerceAtLeast(j1 - lx, 0)));
   }

   @NotNull
   public final v8 h(int var1, int var2, byte var3) {
      long i = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      Object object = q.removeLast();
      Intrinsics.checkNotNullExpressionValue(object, a<"p">(10406, 7534479998866425631L ^ i));
      return (v8)object;
   }

   @Nullable
   public final v8 w() {
      return (v8)q.peekLast();
   }

   static {
      long i1 = a ^ 129932501697014L;
      xm.a<"m">("CHHmJb", -4076174821874328013L, i1);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int k = 0;
      String s = "\u00ce\u00b81\u00db+NvU^~\u00dc\u0000\u00eaD\u00c7dYB\u0082\u008e;/\u00cb\u00a2\u00180o\u00ee\u00dc+n\u00aa\u0018\u00b4\u00db\f\u00bc\u00c7\t;:\u000f#\u00fb~\u0081I\u0017\u00aa\u0010\u00e2$\u00f8.%\u001d\u00b0\u00f1\u00866\u0092l\u000e\u001d\u0095\u0019";
      int lx = "\u00ce\u00b81\u00db+NvU^~\u00dc\u0000\u00eaD\u00c7dYB\u0082\u008e;/\u00cb\u00a2\u00180o\u00ee\u00dc+n\u00aa\u0018\u00b4\u00db\f\u00bc\u00c7\t;:\u000f#\u00fb~\u0081I\u0017\u00aa\u0010\u00e2$\u00f8.%\u001d\u00b0\u00f1\u00866\u0092l\u000e\u001d\u0095\u0019"
         .length();
      char c0 = 24;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= lx) {
            b = astring;
            c = new String[3];
            l = new ha();
            q = new ArrayDeque();
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void B(String var0) {
      p = var0;
   }

   public static String H() {
      return p;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16164;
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
            throw new RuntimeException("su/catlean/ha", exception);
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
         throw new RuntimeException("su/catlean/ha" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
