package dev.nova.client.core;

import dev.nova.client.loader.JavaIntegrityLoader;
import dev.nova.client.auth.VerifiedLicenseSession;
import dev.nova.client.autobuild.AutoBuildClient;
import dev.nova.client.paper.PaperGameClient;
import dev.nova.client.session.DisabledBalanceMonitor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class NovaEntrypoints implements PreLaunchEntrypoint, ModInitializer, ClientModInitializer {
   private static volatile boolean startupReady;

   @Override
   public synchronized void onPreLaunch() {
      startupReady = false;
      VerifiedLicenseSession.resetSession();
      if (!JavaIntegrityLoader.verifyStartup()) {
         throw new SecurityException("Offline startup rejected: packaged Java integrity check failed");
      }
      VerifiedLicenseSession.approveIntegrity();
      if (!VerifiedLicenseSession.isSessionAccepted()) {
         throw new SecurityException("Offline startup rejected: existing session check failed");
      }
      startupReady = true;
      System.err.println("JAVA_OFFLINE_PRELAUNCH_READY: web authentication is disabled in this build");
    }

   @Override
   public void onInitialize() {
      requireStartupReady();
      System.err.println("PROTECTED_MAIN_ENTERED");
      RiggingModInitializer var1 = new RiggingModInitializer();
      var1.onInitialize();
   }

   @Override
   public void onInitializeClient() {
      requireStartupReady();
      System.err.println("PROTECTED_CLIENT_ENTERED");
      NovaClientInitializer var1 = new NovaClientInitializer();
      var1.onInitializeClient();
      CasinoRiggerClient var2 = new CasinoRiggerClient();
      var2.onInitializeClient();
      PaperGameClient var3 = new PaperGameClient();
      var3.onInitializeClient();
      AutoBuildClient var4 = new AutoBuildClient();
      var4.onInitializeClient();
      DisabledBalanceMonitor var5 = new DisabledBalanceMonitor();
      var5.onInitializeClient();
   }

   private static void requireStartupReady() {
      if (!startupReady || !VerifiedLicenseSession.isSessionAccepted()) {
         SecurityException var0 = new SecurityException("PROTECTED INITIALIZATION BLOCKED: combined approval required");
         throw var0;
      }
   }
}
