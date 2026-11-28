package su.catlean;

import java.awt.GridLayout
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.DESKeySpec
import javax.crypto.spec.IvParameterSpec
import javax.swing.JFrame
import javax.swing.SwingUtilities
import javax.swing.Timer
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint
import org.apache.commons.lang3.SystemUtils
import su.catlean.annotation.ExcludeCommon

@ExcludeCommon
public object PreLaunch : PreLaunchEntrypoint {
   private final var O: JFrame?

   public fun c() {
      try {
         if (O != null) {
            O.setVisible(false);
         }
      } catch (numberformatexception: NumberFormatException) {
         throw a(numberformatexception);
      }
   }

   public open fun onPreLaunch() {
      try {
         if (!SystemUtils.IS_OS_WINDOWS) {
            return;
         }
      } catch (numberformatexception: NumberFormatException) {
         throw a(numberformatexception);
      }

      SwingUtilities.invokeLater(PreLaunch::W);
   }

   @JvmStatic
   fun W() {
      val i: Long = a xor 28334744056475L;
      val jframe: JFrame = new JFrame(b);
      jframe.setDefaultCloseOperation(2);
      jframe.getContentPane().add(LoadingPanel.INSTANCE);
      jframe.pack();
      jframe.setVisible(true);
      jframe.setResizable(false);
      jframe.setLayout(new GridLayout());
      jframe.setLocationRelativeTo(null);
      O = jframe;
      val timer: Timer = new Timer((int)c, PreLaunch::W);
      timer.setRepeats(true);
      timer.start();
   }

   @JvmStatic
   fun {
      val j: Long = a xor 101260834189606L;
      val cipher1: Cipher;
      var cipher2: Cipher = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      var secretkeyfactory: SecretKeyFactory = SecretKeyFactory.getInstance("DES");
      var abyte1: ByteArray = new byte[]{(byte)(j ushr 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte1[k] = (byte)((j shl k * 8) ushr 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      b = a(cipher1.doFinal("1B\u0016O\u008b\u0019K\u0095".getBytes("ISO-8859-1"))).intern();
      val cipher: Cipher;
      cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      secretkeyfactory = SecretKeyFactory.getInstance("DES");
      abyte1 = new byte[]{(byte)(j ushr 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)((j shl i * 8) ushr 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      val abyte: ByteArray = cipher.doFinal(
         new byte[]{
            (byte)((int)(8264840158882553164L ushr 56)),
            (byte)((int)(8264840158882553164L ushr 48)),
            (byte)((int)(8264840158882553164L ushr 40)),
            (byte)((int)(8264840158882553164L ushr 32)),
            (byte)((int)(8264840158882553164L ushr 24)),
            (byte)((int)(8264840158882553164L ushr 16)),
            (byte)((int)(8264840158882553164L ushr 8)),
            (byte)((int)8264840158882553164L)
         }
      );
      c = (abyte[0] and 255L) shl 56 or (abyte[1] and 255L) shl 48 or (abyte[2] and 255L) shl 40 or (abyte[3] and 255L) shl 32 or (abyte[4] and 255L) shl 24 or (
         abyte[5] and 255L
      ) shl 16 or (abyte[6] and 255L) shl 8 or abyte[7] and 255L;
      INSTANCE = new PreLaunch();
   }

   @JvmStatic
   fun a(var0: NumberFormatException): NumberFormatException {
      return var0;
   }

   @JvmStatic
   fun a(var0: ByteArray): java.lang.String {
      var i: Int = 0;
      val j: Int;
      val achar: CharArray = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         val l: Int;
         if ((l = 255 and var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            achar[i++] = (char)((char)((char)(l and 31) shl 6) or (char)(var0[++k] and 63));
         } else if (k < j - 2) {
            achar[i++] = (char)((char)((char)((char)(l and 15) shl 12) or (char)(var0[++k] and 63) shl 6) or (char)(var0[++k] and 63));
         }
      }

      return new java.lang.String(achar, 0, i);
   }
}
