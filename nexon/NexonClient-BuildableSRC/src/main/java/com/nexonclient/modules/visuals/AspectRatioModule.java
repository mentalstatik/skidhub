package com.nexonclient.modules.visuals;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;

public class AspectRatioModule extends Module {
   private static AspectRatioModule instance;
   private static int version;
   private static float lastX = 1.0F;
   private static float lastY = 1.0F;
   public static volatile boolean handPass;
   public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", new String[]{"Custom", "4:3", "5:4", "16:10", "3:2", "1:1"}, "Custom"));
   public final SliderSetting stretchX = this.addSetting(new SliderSetting("Stretch X", 0.5F, 2.0F, 1.14F, 0.01F));
   public final SliderSetting stretchY = this.addSetting(new SliderSetting("Stretch Y", 0.5F, 2.0F, 1.0F, 0.01F));
   public final BooleanSetting stretchHand = this.addSetting(new BooleanSetting("Stretch Hand", "Stretch your hand and what you hold the same way.", true));

   public AspectRatioModule() {
      super("Aspect Ratio", "VISUALS", "Stretches the world view, like a stretched resolution (custom or 4:3, 16:10...). The HUD stays normal.");
      instance = this;
      this.stretchX.visibleWhen(() -> this.mode.is("Custom"));
      this.stretchY.visibleWhen(() -> this.mode.is("Custom"));
   }

   public static float[] stretch() {
      AspectRatioModule m = instance;
      float x = 1.0F;
      float y = 1.0F;
      if (m != null && m.isEnabled()) {
         if (m.mode.is("Custom")) {
            x = m.stretchX.getFloat();
            y = m.stretchY.getFloat();
         } else {
            Window w = MinecraftClient.getInstance().getWindow();
            float screen = (float)w.getFramebufferWidth() / Math.max(1, w.getFramebufferHeight());
            String[] p = m.mode.get().split(":");
            float target = Float.parseFloat(p[0]) / Float.parseFloat(p[1]);
            x = screen / target;
         }
      }

      if (x != lastX || y != lastY) {
         lastX = x;
         lastY = y;
         version++;
      }

      return new float[]{x, y};
   }

   public static float[] handStretch() {
      AspectRatioModule m = instance;
      float[] s = stretch();
      return m != null && m.stretchHand.get() ? s : new float[]{1.0F, 1.0F};
   }

   public static int version() {
      return version + (instance != null && instance.stretchHand.get() ? 0 : 1048576);
   }
}
