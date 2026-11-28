package dev.nova.client.screen.render;

import dev.nova.client.config.NovaSettings;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class RoundedRectangleRenderer {
   private RoundedRectangleRenderer() {
   }

   public static NovaSettings.RigMode A() {
      return NovaSettings.î();
   }

   public static String B(NovaSettings.RigMode var0) {
      return NovaSettings.A(var0);
   }

   public static boolean A(NovaSettings.RigMode var0) {
      boolean var1;
      if (A() == var0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
