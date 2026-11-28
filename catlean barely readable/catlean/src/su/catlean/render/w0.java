package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.u9;
import su.catlean.net.su;

public final class w0 extends wp {
   @NotNull
   public static final u9 S;
   @NotNull
   private final Map a;
   @NotNull
   private final vu Z;
   @Nullable
   private static wp U;
   private static String[] p;
   private static final long b = xf.a(6331603355673806354L, -4905673186225288542L, MethodHandles.lookup().lookupClass()).a(30146651640251L);
   private static final String[] d;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] m;
   private static final Integer[] o;
   private static final Map q;

   public w0(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 21560544789086L;
      long j1 = var1 ^ 26440087676112L;
      int j = (int)((var1 ^ 26440087676112L) >>> 32);
      int k = (int)((var1 ^ 26440087676112L) << 32 >>> 40);
      int l = (int)(j1 << 56 >>> 56);
      long i1 = var1 ^ 77807370312938L;
      super(i1);
      xm.a<"m">(-2958650119108157788L, var1);
      this.a = new LinkedHashMap();
      this.Z = new vu(0.0F, 0.0F, 40.0F, 15.0F, j, k, "", w0::e, 0, zo.p.G(), (byte)l, zo.p.I(), 0.0F, 0.0F, c<"x">(30699, 2920742368638284699L ^ var1), null);

      try {
         this.X(ix);
         if (xm.a<"m">(-2989754146215927655L, var1) == 0) {
            xm.a<"m">(new String[3], -2978541184354204682L, var1);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2905303621868688201L, var1);
      }
   }

   private final void D(long var1, String var3) {
      var1 = b ^ var1;
      long ix = var1 ^ 9697790471543L;
      long j = var1 ^ 8406916867357L;
      long k = var1 ^ 33686399750016L;
      String[] astring1 = xm.a<"m">(-443085394391453299L, var1);
      Iterable iterable = un.W.a().E(k);
      wz wzx = un.W.a();
      String[] astring = astring1;
      boolean flag = false;
      Iterator iterator = iterable.iterator();

      label38:
      while (true) {
         if (!iterator.hasNext()) {
            astring1 = null;
            break;
         }

         astring1 = (String[])iterator.next();

         while (true) {
            Object object = astring1;
            astring1 = (String[])object;

            while (true) {
               wx wxx = (wx)astring1;
               boolean flag1 = false;
               if (!Intrinsics.areEqual(wxx.K(), var3)) {
                  continue label38;
               }

               astring1 = (String[])object;
               if (var1 <= 0L) {
                  break;
               }

               if (astring != null) {
                  break label38;
               }
            }
         }
      }

      wx wxx;
      try {
         wz = wzx;
         wxx = (wx)astring1;
         if ((wx)astring1 == null) {
            return;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -538370415272508514L, var1);
      }

      wz.H(j, wxx);
      this.X(ix);
   }

   private final void a(String var1, long var2) {
      var2 = b ^ var2;
      long ix = var2 ^ 12654546008093L;
      long j = var2 ^ 32919129627370L;
      un.W.a().E(j).removeIf(w0::h);
      this.X(ix);
   }

   public final void X(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w0.txt]
   }

   private final void z(int param1, long param2, Item param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w0.txt]
   }

   @Override
   public void k(@NotNull GuiGraphicsExtractor param1, int param2, int param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w0.txt]
   }

   @Override
   public void i(int param1, int param2, char param3, int param4, int param5, int param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w0.txt]
   }

   @Override
   public void J(int param1, int param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w0.txt]
   }

   @Override
   public void u(char param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w0.txt]
   }

   @Override
   public void q(double param1, double param3, long param5, double param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w0.txt]
   }

   private static final Unit w(w0 var0, String var1) {
      long ix = b ^ 24989991632804L;
      long j = ix ^ 10850870167492L;
      Intrinsics.checkNotNullParameter(var1, b<"g">(14642, 2151642127020490223L ^ ix));
      var0.D(j, var1);
      wp wp = U;
      Intrinsics.checkNotNull(U);
      wp.s(true);
      return Unit.INSTANCE;
   }

   private static final Unit L(w0 var0, String var1) {
      long ix = b ^ 77759414323555L;
      long j = ix ^ 99572096836713L;
      Intrinsics.checkNotNullParameter(var1, b<"g">(26021, 2194076379335825341L ^ ix));
      var0.a(var1, j);
      return Unit.INSTANCE;
   }

   private static final Unit e(w0 var0) {
      long ix = b ^ 52494352168180L;
      long j1 = ix ^ 125828296240218L;
      int j = (int)((ix ^ 125828296240218L) >>> 32);
      int k = (int)((ix ^ 125828296240218L) << 32 >>> 48);
      int l = (int)(j1 << 48 >>> 48);
      long i1 = ix ^ 25137469452951L;
      Iterable iterable = un.W.a().E(i1);
      boolean flag = false;
      String[] astring1 = xm.a<"m">(346443270117248154L, ix);
      Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, c<"x">(32686, 2069612910606117357L ^ ix)));
      boolean flag1 = false;
      String[] astring = astring1;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            collection1 = collection;
            wx wx = (wx)object;
            if (astring == null) {
               break;
            }

            boolean flag2 = false;
            collection.add(wx.K());
            if (astring != null) {
               continue;
            }
         }

         collection1 = collection;
         break;
      }

      List list1 = (List)collection1;
      Function1 function1 = w0::L;
      Function1 function11 = w0::w;
      List list = list1;
      U = new wc(list, j, (short)k, function11, (char)l, function1);
      return Unit.INSTANCE;
   }

   private static final boolean I(String var0, wx var1) {
      long ix = b ^ 100625560283465L;
      Intrinsics.checkNotNullParameter(var1, b<"g">(14642, 2151707024659196674L ^ ix));
      return Intrinsics.areEqual(var1.K(), var0);
   }

   private static final boolean h(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final Unit q(w0 var0, int var1, Item var2) {
      long ix = b ^ 12206908817032L;
      long j = ix ^ 45057243651940L;
      Intrinsics.checkNotNullParameter(var2, b<"g">(11254, 7963278265582628352L ^ ix));
      var0.z(var1, j, var2);
      wp wp = U;
      Intrinsics.checkNotNull(U);
      wp.s(true);
      return Unit.INSTANCE;
   }

   private static final Unit Z(Item var0, w0 var1, int var2) {
      long ix = b ^ 118757111330231L;
      long j = ix ^ 54779408945319L;
      Item[] aitem = new Item[]{var0};
      U = new wq(CollectionsKt.mutableListOf(aitem), j, w0::q);
      return Unit.INSTANCE;
   }

   public static final wp b() {
      return U;
   }

   public static final void c(wp var0) {
      U = var0;
   }

   static {
      long l1 = b ^ 55164036647076L;
      String[] astring1 = new String[3];
      xm.a<"m">(astring1, -5132953268212322920L, l1);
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
      String s1 = "!'\u00dc\u00125\u00bf\u00f52\u00c9\u0015T\u00b5\u00e0\u00a92\u00f5w7\u00caf\u0080\u0010\u00fd\u0083\u00b2_\u00c2@2\u00cd\u00af)\u0010pV\u0004\u0083\u0014\u00f9\u009c(\u00ba\u009cDS2\u00cc\u008d\u00be\u0018\u009f\u00f7)\u008dC\u00a4l3\u00ac\u001d-\u0089\u00af_\u00d2\u00ff@\u00a6n\u00af\u0094\u00fe\u009b\u0092\u0010\u0081cI\u0086\u00efp$=0\u0018\u009bDQ!J\u0093\u0010\nA\u00d2|[H\u00fatA\u00a40\u0084\u008e]3x\u0010'\u000f\u00c4\u008bT\u001e]\u0080\u00d4\u00d4\u0001\u00a7\u0006\u00eb\u0091\u00df";
      int k1 = "!'\u00dc\u00125\u00bf\u00f52\u00c9\u0015T\u00b5\u00e0\u00a92\u00f5w7\u00caf\u0080\u0010\u00fd\u0083\u00b2_\u00c2@2\u00cd\u00af)\u0010pV\u0004\u0083\u0014\u00f9\u009c(\u00ba\u009cDS2\u00cc\u008d\u00be\u0018\u009f\u00f7)\u008dC\u00a4l3\u00ac\u001d-\u0089\u00af_\u00d2\u00ff@\u00a6n\u00af\u0094\u00fe\u009b\u0092\u0010\u0081cI\u0086\u00efp$=0\u0018\u009bDQ!J\u0093\u0010\nA\u00d2|[H\u00fatA\u00a40\u0084\u008e]3x\u0010'\u000f\u00c4\u008bT\u001e]\u0080\u00d4\u00d4\u0001\u00a7\u0006\u00eb\u0091\u00df"
         .length();
      char c0 = ' ';
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     d = astring;
                     h = new String[8];
                     q = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[15];
                     int j = 0;
                     String s = "\u00a45\u0014\u00f5\u001b\u00af\u00d0\u00fb7\u00b0\u0083wI\u00a5\u009e\u0004\u00fej#\u00ea\u0087\u00f1\u00ef\u0097\u00c4\u00b8\u0015\u00ba\u00ea\u00a7\u0005\u008ed\u008f\t\u00e4\u0082:\u008d\u00da.E\u00cb\u00f2\u001a\u00c0\u00a8H&\u00ea\u00af[T\u00a0\u00e3{\u00e9\u0013[\u00c6K1\"\u0012\u00a7\u00fc\t\u00c2\u001eY\u0098#\u00e1(\u001a\u0017S\u00b5}\u00caJ\u0006\u0017\u00c7)y\n\bh\u00a6?L\t;\u00c7|\u00883)\u001b\u00cc\u0014Q\u0018";
                     int k = "\u00a45\u0014\u00f5\u001b\u00af\u00d0\u00fb7\u00b0\u0083wI\u00a5\u009e\u0004\u00fej#\u00ea\u0087\u00f1\u00ef\u0097\u00c4\u00b8\u0015\u00ba\u00ea\u00a7\u0005\u008ed\u008f\t\u00e4\u0082:\u008d\u00da.E\u00cb\u00f2\u001a\u00c0\u00a8H&\u00ea\u00af[T\u00a0\u00e3{\u00e9\u0013[\u00c6K1\"\u0012\u00a7\u00fc\t\u00c2\u001eY\u0098#\u00e1(\u001a\u0017S\u00b5}\u00caJ\u0006\u0017\u00c7)y\n\bh\u00a6?L\t;\u00c7|\u00883)\u001b\u00cc\u0014Q\u0018"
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
                                    m = along;
                                    o = new Integer[15];
                                    S = new u9(null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00ba\u0018\u00c61\u0094\u001a@{\u001e\u00f0\u00bf\u0019z\u00a4\u0083\u0081";
                                 k = "\u00ba\u0018\u00c61\u0094\u001a@{\u001e\u00f0\u00bf\u0019z\u00a4\u0083\u0081".length();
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

                  s1 = "\u00aeQ \u009a^0\u001c\u0087x\u001a\u0093\u0005\u00e5\u00a9\u0018\u00b0\u0018v\u00b7\u00c7]\u00b5\u00b3]\u007f\u00d9\u00d0\u007f\u00f1}\u00d5\u00e0\u00cb\u00bb's\u00a4\u00d4\u001b\u008b\u00a3";
                  k1 = "\u00aeQ \u009a^0\u001c\u0087x\u001a\u0093\u0005\u00e5\u00a9\u0018\u00b0\u0018v\u00b7\u00c7]\u00b5\u00b3]\u007f\u00d9\u00d0\u007f\u00f1}\u00d5\u00e0\u00cb\u00bb's\u00a4\u00d4\u001b\u008b\u00a3"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void q(String[] var0) {
      p = var0;
   }

   public static String[] L() {
      return p;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 2811;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])i.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/w0", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         h[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(ix, j);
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
         throw new RuntimeException("su/catlean/w0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4925;
      if (o[ix] == null) {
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
         long j = m[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])q.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/w0", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         o[ix] = k;
      }

      return o[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = c(ix, j);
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
         throw new RuntimeException("su/catlean/w0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
