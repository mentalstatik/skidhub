package dev.sober.render;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

public final class GlassGear {
   private static boolean active;

   private GlassGear() {
   }

   public static void set(boolean on) {
      active = on;
   }

   public static RenderLayer layer(Identifier texture) {
      return active && texture != null ? GlassLayers.textured(texture) : null;
   }
}
