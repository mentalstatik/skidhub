package su.catlean.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;
import net.minecraft.world.phys.Vec2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class sa implements DynamicUniform {
   @NotNull
   private final Vec2 B;
   private static final long a = xf.a(-2958037837760871284L, 5608360521581137076L, MethodHandles.lookup().lookupClass()).a(98750443058297L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public sa(@NotNull Vec2 var1, long var2, byte var4) {
      long i = (var2 << 8 | (long)var4 << 56 >>> 56) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"n">(12159, 969304728996480914L ^ i));
      super();
      this.B = var1;
   }

   @NotNull
   public final Vec2 i() {
      return this.B;
   }

   public void write(@NotNull ByteBuffer var1) {
      long i = a ^ 126263158817995L;
      long j = i ^ 112947131519430L;
      long k = i ^ 51999120729314L;
      long l = i ^ 53539636246095L;
      Intrinsics.checkNotNullParameter(var1, a<"n">(13206, 2331309825323996983L ^ i));
      Std140Builder.intoBuffer(var1)
         .putVec2(this.B.x, this.B.y)
         .putFloat(Math.abs(sf.q.E((lz.l(k).tickCount - 1) / 48.0F, lz.l(k).tickCount / 48.0F, sf.q.a(j))))
         .putInt(StorageESP.M.Sn(l).ordinal());
   }

   @NotNull
   public final Vec2 h() {
      return this.B;
   }

   @NotNull
   public final sa Z(long var1, @NotNull Vec2 var3) {
      var1 = a ^ var1;
      long i = (var1 ^ 111180457508488L) >>> 8;
      int j = (int)((var1 ^ 111180457508488L) << 56 >>> 56);
      Intrinsics.checkNotNullParameter(var3, a<"n">(6911, 4539454478188534421L ^ var1));
      return new sa(var3, i, (byte)j);
   }

   public static sa r(sa var0, Vec2 var1, long var2, int var4, Object var5) {
      var2 = a ^ var2;
      long i = var2 ^ 123302974790822L;
      if ((var4 & 1) != 0) {
         var1 = var0.B;
      }

      return var0.Z(i, var1);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 134491791062283L;
      Vec2 vec2 = this.B;
      return a<"n">(24001, 1255820329516124322L ^ i) + vec2 + ")";
   }

   @Override
   public int hashCode() {
      return this.B.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/sa.txt]
   }

   static {
      long i = a ^ 130685473358964L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int k = 0;
      String s = " P\u000e\u0019I\u0080\u00b6\u0095\u00b9 \u00cd\u00f6\u008d\u0001w\u008d cI\u00d9\u009eV\u00fa\u00f2\u009b\u00e7R>\u008e\u00b1V\u00d8\u00fd\u00e9\u00a8\u00ab\u00e1\u00ee\u0014b\u00db}\u0001\u0087\u00f0\u001d\u000b3\u00f5";
      int l = " P\u000e\u0019I\u0080\u00b6\u0095\u00b9 \u00cd\u00f6\u008d\u0001w\u008d cI\u00d9\u009eV\u00fa\u00f2\u009b\u00e7R>\u008e\u00b1V\u00d8\u00fd\u00e9\u00a8\u00ab\u00e1\u00ee\u0014b\u00db}\u0001\u0087\u00f0\u001d\u000b3\u00f5"
         .length();
      char c0 = 16;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[k++] = s2;
                  if ((i1 += c0) >= l) {
                     b = astring;
                     c = new String[4];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[k++] = s2;
                  if ((i1 += c0) < l) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u00a0tG-\u000eO8\u001a\u00b6\u00bb\u00e9\u00f8\u00e4\u00d8\u0097Z\u0094\u00e48k!\u00dd\u00f0^\u008f\u0087\u001a\u00d6\u00d5e\u0092\u00f6/\u0002~\u00e7\u009b`\u00a1J\u00c0#\u00b7wIbH\u00c0\u00c1\u00e6u\u00d0|%:\u00a3 'p\u008dF\u00bf\u00e3\u008b\u00a8\u0091\u00fcHt\u009c\u00cc\u00025\u00e1hG\u00eem\u0004,)\u008b\u00ea\u00a1\u0003rSP\n";
                  l = "\u00a0tG-\u000eO8\u001a\u00b6\u00bb\u00e9\u00f8\u00e4\u00d8\u0097Z\u0094\u00e48k!\u00dd\u00f0^\u008f\u0087\u001a\u00d6\u00d5e\u0092\u00f6/\u0002~\u00e7\u009b`\u00a1J\u00c0#\u00b7wIbH\u00c0\u00c1\u00e6u\u00d0|%:\u00a3 'p\u008dF\u00bf\u00e3\u008b\u00a8\u0091\u00fcHt\u009c\u00cc\u00025\u00e1hG\u00eem\u0004,)\u008b\u00ea\u00a1\u0003rSP\n"
                     .length();
                  c0 = '8';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 30311;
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
            throw new RuntimeException("su/catlean/sa", exception);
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
         throw new RuntimeException("su/catlean/sa" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
