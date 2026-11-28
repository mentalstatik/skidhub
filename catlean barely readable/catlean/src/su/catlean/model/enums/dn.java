package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

enum dn {
   @NotNull
   private final Function0 b;
   @NotNull
   private final Function0 a;
   public static final dn FIREWORK;
   public static final dn FRIEND;
   public static final dn PEARL;
   public static final dn XP;
   public static final dn NONE;
   private static final dn[] R;
   private static final EnumEntries N;
   private static final long c = xf.a(-289385349098153512L, 6944640503552977023L, MethodHandles.lookup().lookupClass()).a(34531078627640L);

   private dn(Function0 var3, Function0 var4) {
      this.b = var3;
      this.a = var4;
   }

   dn(Function0 var3, Function0 var4, int var5, char var6, long var7, DefaultConstructorMarker var9) {
      long i = ((long)var6 << 48 | var7 << 16 >>> 16) ^ c;
      if ((var5 & 2) != 0) {
         var4 = dn::q;
      }

      this(var3, var4);
   }

   @NotNull
   public final Function0 J() {
      return this.b;
   }

   @NotNull
   public final Function0 R() {
      return this.a;
   }

   @NotNull
   public static EnumEntries M() {
      return N;
   }

   private static final dn[] d() {
      return new dn[]{FIREWORK, FRIEND, PEARL, XP, NONE};
   }

   private static final Unit q() {
      return Unit.INSTANCE;
   }

   private static final Unit W() {
      long i = c ^ 32476412599371L;
      long i1 = i ^ 89486710890603L;
      int j = (int)((i ^ 89486710890603L) >>> 48);
      int k = (int)((i ^ 89486710890603L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);
      MiddleClickPearl.n((char)j, (short)k, l, MiddleClickPearl.r);
      return Unit.INSTANCE;
   }

   private static final Unit P() {
      long i = c ^ 37199347639865L;
      long i1 = i ^ 120096410504991L;
      int j = (int)((i ^ 120096410504991L) >>> 48);
      int k = (int)((i ^ 120096410504991L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);
      MiddleClickPearl.l((char)j, MiddleClickPearl.r, (char)k, l);
      return Unit.INSTANCE;
   }

   private static final Unit V() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dn.txt]
   }

   private static final Unit Y() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dn.txt]
   }

   private static final Unit k() {
      long i = c ^ 80981892519489L;
      long i1 = i ^ 136716815539437L;
      int j = (int)((i ^ 136716815539437L) >>> 32);
      int k = (int)((i ^ 136716815539437L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      MiddleClickPearl.F(j, MiddleClickPearl.r, k, (char)l);
      return Unit.INSTANCE;
   }

   private static final Unit x() {
      return Unit.INSTANCE;
   }

   static {
      long l = c ^ 48567703795802L;
      int i1 = (int)((l ^ 102615479613968L) >>> 48);
      long j1 = (l ^ 102615479613968L) << 16 >>> 16;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = ")\u0001\u008f\u0016|\u00f4g\u0097\u00101\u0003\u0015AI/\u0001N\u0016\u00c8\u008d\u00c1\u00d3}\u00b0\u00d7\bgc\u008d\u008e\"'\u0082\u00cf";
      int k = ")\u0001\u008f\u0016|\u00f4g\u0097\u00101\u0003\u0015AI/\u0001N\u0016\u00c8\u008d\u00c1\u00d3}\u00b0\u00d7\bgc\u008d\u008e\"'\u0082\u00cf"
         .length();
      char c0 = '\b';
      int k1 = -1;

      label28:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((k1 += c0) >= k) {
                     FIREWORK = new dn(dn::W, null, 2, (char)i1, j1, null);
                     FRIEND = new dn(dn::P, null, 2, (char)i1, j1, null);
                     PEARL = new dn(dn::V, dn::Y);
                     XP = new dn(dn::k, null, 2, (char)i1, j1, null);
                     NONE = new dn(dn::x, null, 2, (char)i1, j1, null);
                     R = d();
                     N = EnumEntriesKt.enumEntries(R);
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((k1 += c0) < k) {
                     c0 = s.charAt(k1);
                     continue label28;
                  }

                  s = "\u001a7\u0001T\u009d\u00ba\u0006\u0013\b$\u001d\u00ae\u0013\u00baK=Y";
                  k = "\u001a7\u0001T\u009d\u00ba\u0006\u0013\b$\u001d\u00ae\u0013\u00baK=Y".length();
                  c0 = '\b';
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
}
