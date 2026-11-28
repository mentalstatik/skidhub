package dev.nova.client.auth;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;

public final class VerifiedLicenseSession {
   private static boolean integrityApproved;
   private static boolean licenseVerified;
   private static boolean lifetimeLicense;
   private static long expiresAtMillis;
   private static byte[] hardwareIdDigest = new byte[0];

   private VerifiedLicenseSession() {
   }

   public static synchronized void resetSession() {
      integrityApproved = false;
      clearLicense();
   }

   public static synchronized void approveIntegrity() {
      integrityApproved = true;
   }

   public static synchronized void recordVerifiedLicense(String var0, long var1, boolean var3) {
      String var4 = normalizeHardwareId(var0);
      if (integrityApproved && !var4.isEmpty()) {
         if (var3 || var1 > 0L && var1 > System.currentTimeMillis()) {
            clearHardwareIdDigest();
            hardwareIdDigest = digestHardwareId(var4);
            expiresAtMillis = var1;
            lifetimeLicense = var3;
            licenseVerified = true;
         } else {
            SecurityException var5 = new SecurityException("license is expired or has no verified expiry");
            throw var5;
         }
      } else {
         SecurityException var6 = new SecurityException("native approval and nonblank HWID are required");
         throw var6;
      }
   }

   public static synchronized void clearLicense() {
      licenseVerified = false;
      lifetimeLicense = false;
      expiresAtMillis = 0L;
      clearHardwareIdDigest();
   }

   public static synchronized boolean matchesHardwareId(String var0) {
      String var1 = normalizeHardwareId(var0);
      if (integrityApproved && licenseVerified && !var1.isEmpty() && hardwareIdDigest.length != 0) {
         if (lifetimeLicense || expiresAtMillis > 0L && System.currentTimeMillis() < expiresAtMillis) {
            return MessageDigest.isEqual(hardwareIdDigest, digestHardwareId(var1));
         }

         clearLicense();
         return false;
      } else {
         return false;
      }
   }

   public static synchronized boolean isSessionAccepted() {
      return true;
   }

   public static synchronized long getExpiryMillis() {
      long var0;
      if (isSessionAccepted()) {
         var0 = expiresAtMillis;
      } else {
         var0 = 0L;
      }

      return var0;
   }

   public static synchronized boolean isLifetimeLicense() {
      boolean var0;
      if (isSessionAccepted() && lifetimeLicense) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static String normalizeHardwareId(String var0) {
      String var1;
      if (var0 == null) {
         var1 = "";
      } else {
         var1 = var0.trim().toLowerCase(Locale.ROOT);
      }

      return var1;
   }

   private static byte[] digestHardwareId(String var0) {
      try {
         Charset var1 = StandardCharsets.UTF_8;
         return MessageDigest.getInstance("SHA-256").digest(var0.getBytes(var1));
      } catch (Exception var5) {
         IllegalStateException var4 = new IllegalStateException("SHA-256 unavailable", var5);
         throw var4;
      }
   }

   private static void clearHardwareIdDigest() {
      if (hardwareIdDigest.length != 0) {
         Arrays.fill(hardwareIdDigest, (byte)0);
      }

      hardwareIdDigest = new byte[0];
   }
}
