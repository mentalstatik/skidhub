package dev.nova.client.session;

import dev.nova.client.network.NetworkGuard;

public final class InstallationIdBridge {
   public static String r() {
      Object var0;
      try {
         var0 = NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getDeclaredMethod(dev.nova.client.loader.MappedReflection.forName("dev.nova.client.session.DisabledSessionSharingControls"), "z"), null, new Object[0]);
      } catch (ReflectiveOperationException var3) {
         IllegalStateException var1 = new IllegalStateException(var3);
         throw var1;
      }

      return (String)var0;
   }
}
