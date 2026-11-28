package su.catlean.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.l;

public abstract class Setting {
   @NotNull
   public static final l J;
   @NotNull
   private final String r;
   private final Object w;
   private Object O;
   @Nullable
   private Condition S;
   @NotNull
   private Function0 c;
   @NotNull
   private final String d;
   @NotNull
   private static final Json e;
   private static boolean l;
   private static final long a = xf.a(-8085248187529745310L, 5786544430682547929L, MethodHandles.lookup().lookupClass()).a(264235006528261L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long[] o;
   private static final Integer[] p;
   private static final Map s;

   public Setting(@NotNull String var1, Object var2, Object var3, short var4, @Nullable Condition var5, int var6, @NotNull Function0 var7, char var8) {
      long ix = ((long)var4 << 48 | (long)var6 << 32 >>> 16 | (long)var8 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"l">(296, 751835731005729408L ^ ix));
      Intrinsics.checkNotNullParameter(var7, a<"l">(2568, 5718874310305276322L ^ ix));
      super();
      this.r = var1;
      this.w = var2;
      this.O = var3;
      this.S = var5;
      this.c = var7;
      StringBuilder stringbuilder = new StringBuilder();
      StringBuilder stringbuilder1 = stringbuilder;
      boolean flag = false;
      CharSequence charsequence = this.r;
      String[] astring = new String[]{"-"};
      Iterable iterable = StringsKt.split$default(charsequence, astring, false, 0, c<"d">(28363, 5944550628039289824L ^ ix), null);
      boolean flag1 = false;
      var arraylist = new ArrayList();
      boolean flag2 = false;
      Iterator iterator1 = iterable.iterator();

      while (true) {
         if (iterator1.hasNext()) {
            Object object = iterator1.next();
            String sx = (String)object;
            boolean flag3 = false;

            label51: {
               try {
                  jx = sx.length();
                  if (var8 <= 0) {
                     break;
                  }

                  if (var4 < 0) {
                     break label51;
                  }

                  if (jx > 0) {
                     jx = 1;
                     break label51;
                  }
               } catch (NumberFormatException numberformatexception) {
                  throw xm.a<"m">(numberformatexception, -2803615634571175089L, ix);
               }

               jx = 0;
            }

            if (var4 >= 0) {
               if (jx == 0) {
                  continue;
               }

               arraylist.add(object);
            }

            if (var4 >= 0) {
               continue;
            }
         }

         iterable = arraylist;
         boolean flag5 = false;
         break;
      }

      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object1 = iterator.next();
            String s1 = (String)object1;
            boolean flag4 = false;
            stringbuilder1.append(" ");
            String s2 = s1.substring(0, 1);
            Intrinsics.checkNotNullExpressionValue(s2, a<"l">(23226, 1088544601658044694L ^ ix));
            s2 = s2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(s2, a<"l">(16381, 2036750990073680979L ^ ix));
            stringbuilder1.append(s2);
            s2 = s1.substring(1);
            Intrinsics.checkNotNullExpressionValue(s2, a<"l">(30118, 2528664209414364677L ^ ix));
            s2 = s2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(s2, a<"l">(16833, 8749359461017037416L ^ ix));
            stringbuilder1.append(s2);
            if (var8 <= 0) {
               break;
            }

            if (var6 >= 0) {
               continue;
            }
         }

         this.d = stringbuilder.toString();
         break;
      }
   }

   public Setting(String var1, Object var2, Object var3, nl var4, Function0 var5, long var6, int var8, DefaultConstructorMarker var9) {
      var6 = a ^ var6;
      long lx = var6 ^ 132151238813165L;
      int ix = (int)((var6 ^ 132151238813165L) >>> 48);
      int jx = (int)((var6 ^ 132151238813165L) << 16 >>> 32);
      int k = (int)(lx << 48 >>> 48);
      if ((var8 & 4) != 0) {
         var3 = var2;
      }

      if ((var8 & c<"d">(3172, 691749407743520857L ^ var6)) != 0) {
         var4 = null;
      }

      if ((var8 & c<"d">(10517, 3565526668344661289L ^ var6)) != 0) {
         var5 = Setting::E;
      }

      this(var1, var2, var3, (short)ix, var4, jx, var5, (char)k);
   }

   @NotNull
   public final String J() {
      return this.r;
   }

   public final Object f() {
      return this.w;
   }

   public final Object v() {
      return this.O;
   }

   public final void f(Object var1) {
      this.O = var1;
   }

   @Nullable
   public final Condition b() {
      return this.S;
   }

   public final void K(@Nullable Condition var1) {
      this.S = var1;
   }

   @NotNull
   public final Function0 p() {
      return this.c;
   }

   public final void q(@NotNull Function0 var1, long var2, short var4) {
      long ix = (var2 << 16 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"l">(24297, 4870160802017393119L ^ ix));
      this.c = var1;
   }

   @NotNull
   public final String d() {
      return this.d;
   }

   public final Object p(@Nullable Object var1, long var2, @NotNull KProperty var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var4, a<"l">(31558, 6034264669587047845L ^ var2));
      return this.O;
   }

   public final void E(@Nullable Object var1, long var2, @NotNull KProperty var4, Object var5) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var4, a<"l">(10461, 5584022849482953663L ^ var2));
      this.O = var5;
   }

   public final void w() {
      this.O = this.w;
   }

   public abstract void e(@NotNull String var1, long var2);

   private static final boolean E() {
      return true;
   }

   private static final Unit D(JsonBuilder var0) {
      long ix = a ^ 83650582489062L;
      Intrinsics.checkNotNullParameter(var0, a<"l">(15242, 2662140062456050537L ^ ix));
      var0.setIgnoreUnknownKeys(true);
      var0.setEncodeDefaults(true);
      return Unit.INSTANCE;
   }

   public static final Json j() {
      return e;
   }

   static {
      long l1 = a ^ 132929609985175L;
      xm.a<"m">(true, -5634052381710060203L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Setting/1.txt>";
      int k1 = 887 /* encrypted table #0, raw/blobs/Setting/0.txt */;
      char c0 = 16;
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
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     h = astring;
                     i = new String[10];
                     s = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int jx = 0;
                     String sx = "\\e\u001c\u0081\u0097d\u0096\u00c8-\u00b6\u00af\u0015\u0084\u0003\u0081d\u00d5\"\u00e26\u0080\u00d7\t\u009f";
                     int k = "\\e\u001c\u0081\u0097d\u0096\u00c8-\u00b6\u00af\u0015\u0084\u0003\u0081d\u00d5\"\u00e26\u0080\u00d7\t\u009f".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = jx++;
                        long lx = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte[] abyte1 = cipher.doFinal(
                           new byte[]{
                              (byte)(lx >>> 56),
                              (byte)(lx >>> 48),
                              (byte)(lx >>> 40),
                              (byte)(lx >>> 32),
                              (byte)(lx >>> 24),
                              (byte)(lx >>> 16),
                              (byte)(lx >>> 8),
                              (byte)lx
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

                     o = along;
                     p = new Integer[3];
                     J = new l(null);
                     e = JsonKt.Json$default(null, Setting::D, 1, null);
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "l\u00e9\u00a5g\n\u00b85'\u0012\u00fe\u00cc\u00c3\"\u0006\u00a2\u00ac[\u00c7\u00e8v3/\u0004?\u0019\u0093\u00ee\u00bd\u0013b\u0000\u00c7 \u008c\u00be\u008b\u00de\u009f\u008d`\u0085\u00d1\u00e4\u00e9\u00d3\u00cbpt\u00be`\u00f9XU\u0010\u00e3\u00ba\u00b4\u000e\u0083\u0093\u00e1\u008e>\u00c1t";
                  k1 = "l\u00e9\u00a5g\n\u00b85'\u0012\u00fe\u00cc\u00c3\"\u0006\u00a2\u00ac[\u00c7\u00e8v3/\u0004?\u0019\u0093\u00ee\u00bd\u0013b\u0000\u00c7 \u008c\u00be\u008b\u00de\u009f\u008d`\u0085\u00d1\u00e4\u00e9\u00d3\u00cbpt\u00be`\u00f9XU\u0010\u00e3\u00ba\u00b4\u000e\u0083\u0093\u00e1\u008e>\u00c1t"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
         }
      }
   }

   public static void w(boolean var0) {
      l = var0;
   }

   public static boolean G() {
      return l;
   }

   public static boolean M() {
      boolean flag = G();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw b(numberformatexception);
      }
   }

   private static NumberFormatException b(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13306;
      if (i[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])j.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/hs", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = h[ix].getBytes("ISO-8859-1");
         i[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return i[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = a(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/hs" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23928;
      if (p[ix] == null) {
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
         long jx = o[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])s.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               s.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/hs", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         p[ix] = k;
      }

      return p[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/hs" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
