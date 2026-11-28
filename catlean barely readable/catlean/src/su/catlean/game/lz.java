package su.catlean.game;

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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class lz {
   @NotNull
   private static final Logger y;
   private static boolean B;
   private static final long a = xf.a(-5255282176082108280L, 5645507971394293069L, MethodHandles.lookup().lookupClass()).a(197662857572745L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public static final Minecraft B(long var0) {
      var0 = a ^ var0;
      Minecraft minecraft = Minecraft.getInstance();
      Intrinsics.checkNotNullExpressionValue(minecraft, a<"c">(15156, 4825358656124039510L ^ var0));
      return minecraft;
   }

   @NotNull
   public static final LocalPlayer l(long var0) {
      var0 = a ^ var0;
      long i = var0 ^ 8768277867350L;
      LocalPlayer localplayer = B(i).player;
      Intrinsics.checkNotNull(localplayer);
      return localplayer;
   }

   @NotNull
   public static final ClientLevel M(long var0) {
      var0 = a ^ var0;
      long i = var0 ^ 7472344567310L;
      ClientLevel clientlevel = B(i).level;
      Intrinsics.checkNotNull(clientlevel);
      return clientlevel;
   }

   @NotNull
   public static final MultiPlayerGameMode j(long var0) {
      var0 = a ^ var0;
      long i = var0 ^ 118860246994667L;
      MultiPlayerGameMode multiplayergamemode = B(i).gameMode;
      Intrinsics.checkNotNull(multiplayergamemode);
      return multiplayergamemode;
   }

   @NotNull
   public static final ClientPacketListener x(long var0) {
      var0 = a ^ var0;
      long i = var0 ^ 137931837716223L;
      ClientPacketListener clientpacketlistener = B(i).getConnection();
      Intrinsics.checkNotNull(clientpacketlistener);
      return clientpacketlistener;
   }

   public static final long S() {
      return System.currentTimeMillis();
   }

   @NotNull
   public static final Logger c() {
      return y;
   }

   static {
      long i1 = a ^ 112986733775393L;
      xm.a<"m">(true, -9076529485581310334L, i1);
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
      String s = "y,jW\u0095V\u0099\u0011'\u00cf\u00a8\u008c\u0097`}\u00dd\u0003/\u00f1#\u00c7\u0010\u009a\u00ab\u00c6d\u00f4+6\u001c\u00e6\u00e7\u0011\u0084\u00c1\u00b8^\u00bf\u00ad\u00b1 Un<\u00c1em\u00b1\u00ea\u008a\u00b0I\u00ecV\u00bdH\u00f8\b;\u00f6\nV'\u008e-*\\\u00ef7;\u00cf\u00aaR\u0010\u008bI\u0011XT\"\u00fc\u00b3\u00c4\u00dcM\b\u0099w\u00bb~";
      int l = "y,jW\u0095V\u0099\u0011'\u00cf\u00a8\u008c\u0097`}\u00dd\u0003/\u00f1#\u00c7\u0010\u009a\u00ab\u00c6d\u00f4+6\u001c\u00e6\u00e7\u0011\u0084\u00c1\u00b8^\u00bf\u00ad\u00b1 Un<\u00c1em\u00b1\u00ea\u008a\u00b0I\u00ecV\u00bdH\u00f8\b;\u00f6\nV'\u008e-*\\\u00ef7;\u00cf\u00aaR\u0010\u008bI\u0011XT\"\u00fc\u00b3\u00c4\u00dcM\b\u0099w\u00bb~"
         .length();
      char c0 = '(';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            b = astring;
            c = new String[3];
            Logger logger = LoggerFactory.getLogger(a<"c">(9407, 8690163807800209618L ^ i1));
            Intrinsics.checkNotNullExpressionValue(logger, a<"c">(30783, 6449017610139462737L ^ i1));
            y = logger;
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void w(boolean var0) {
      B = var0;
   }

   public static boolean W() {
      return B;
   }

   public static boolean q() {
      boolean flag = W();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 5904;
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
            throw new RuntimeException("su/catlean/lz", exception);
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
         throw new RuntimeException("su/catlean/lz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
