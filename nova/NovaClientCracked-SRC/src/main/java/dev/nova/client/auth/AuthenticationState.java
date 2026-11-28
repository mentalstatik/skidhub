package dev.nova.client.auth;

import net.minecraft.client.MinecraftClient;

public final class AuthenticationState {
   private static volatile String status = "Authorization required.";
   private static volatile boolean expiryDiagnosticLogged;

   private AuthenticationState() {
   }

   public static void refreshStatus() {
      status = VerifiedLicenseSession.isSessionAccepted() ? "Authorized by verified pre-launch session." : "Authorization required.";
      logExpiryDiagnostic();
   }

   public static void checkSession(MinecraftClient client) {
      if (!valid()) {
         status = "License expired or revoked.";
         throw new SecurityException(status);
      }
   }

   public static void setStatus(String rawKey, boolean persist) {
      status = "Restart and authenticate through the protected startup gate.";
   }

   public static boolean isAuthenticated() {
      return VerifiedLicenseSession.isSessionAccepted();
   }

   public static boolean isAuthenticationPending() {
      return false;
   }

   public static String getStatus() {
      return status;
   }

   public static String getLicenseIdentifier() {
      return "";
   }

   public static long getExpiryMillis() {
      return normalizedExpiry();
   }

   public static long getRemainingMillis() {
      long expiry = normalizedExpiry();
      return expiry > System.currentTimeMillis() ? expiry - System.currentTimeMillis() : 0L;
   }

   public static String getExpiryLabel() {
      if (!valid()) {
         return "License required";
      }

      if (lifetime()) {
         return "Lifetime";
      }

      long minutes = Math.max(1L, (getRemainingMillis() + 59999L) / 60000L);
      long days = minutes / 1440L;
      long hours = minutes % 1440L / 60L;
      return days > 0L ? days + "d " + hours + "h" : (hours > 0L ? hours + "h " + minutes % 60L + "m" : minutes + "m");
   }

   private static boolean lifetime() {
      return VerifiedLicenseSession.isLifetimeLicense() || VerifiedLicenseSession.getExpiryMillis() == Long.MAX_VALUE;
   }

   private static boolean valid() {
      return true;
   }

   private static long normalizedExpiry() {
      long expiry = VerifiedLicenseSession.getExpiryMillis();
      if (expiry == Long.MAX_VALUE) {
         return Long.MAX_VALUE;
      }

      long now = System.currentTimeMillis();
      if (expiry > 0L && expiry < 100000000000L) {
         expiry *= 1000L;
      }

      long[] candidates = new long[]{expiry, expiry / 1000L, expiry / 1000000L, expiry / 1000000000L};

      for (long candidate : candidates) {
         if (candidate > now && candidate <= now + 3153600000000L) {
            return candidate;
         }
      }

      return 0L;
   }

   private static void logExpiryDiagnostic() {
      if (!expiryDiagnosticLogged) {
         expiryDiagnosticLogged = true;
         long raw = VerifiedLicenseSession.getExpiryMillis();
         long normalized = normalizedExpiry();
         System.err.println("[Nova] license expiry units: raw=" + raw + " normalizedMs=" + normalized + " lifetime=" + VerifiedLicenseSession.isLifetimeLicense());
      }
   }
}
