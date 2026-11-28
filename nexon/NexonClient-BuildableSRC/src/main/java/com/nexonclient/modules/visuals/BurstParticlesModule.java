package com.nexonclient.modules.visuals;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.awt.Color;
import java.util.Arrays;
import java.util.Random;

public abstract class BurstParticlesModule extends Module {
   public final ModeSetting profile;
   public final ColorSetting colorA;
   public final ColorSetting colorB;
   public final BooleanSetting rainbow;
   public final SliderSetting amount;
   public final SliderSetting size;
   public final SliderSetting speed;
   public final SliderSetting lifetime;
   private final Random random = new Random();

   protected BurstParticlesModule(String name, String description, String defProfile, int defA, int defB, float defAmount) {
      super(name, "VISUALS", description);
      this.profile = this.addSetting(new ModeSetting("Profile", HitParticlesModule.profiles(), defProfile));
      this.colorA = this.addSetting(new ColorSetting("Color 1", defA));
      this.colorB = this.addSetting(new ColorSetting("Color 2", defB));
      this.rainbow = this.addSetting(new BooleanSetting("Rainbow", false));
      this.colorA.visibleWhen(() -> !this.rainbow.get());
      this.colorB.visibleWhen(() -> !this.rainbow.get());
      this.amount = this.addSetting(new SliderSetting("Amount", 4.0F, 80.0F, defAmount, 1.0F));
      this.size = this.addSetting(new SliderSetting("Size", 0.3F, 3.0F, 1.1F, 0.05F, "x"));
      this.speed = this.addSetting(new SliderSetting("Speed", 0.3F, 3.0F, 1.0F, 0.05F, "x"));
      this.lifetime = this.addSetting(new SliderSetting("Lifetime", 0.4F, 3.0F, 1.2F, 0.05F, "x"));
   }

   protected void fire(double x, double y, double z, double footY, double w) {
      String[] names = HitParticlesModule.profiles();
      int idx = Math.max(0, Arrays.asList(names).indexOf(this.profile.get()));
      int count = this.amount.getInt();
      HitParticlesModule.burst(idx, x, y, z, footY, w, count, this.size.getFloat(), this.speed.getFloat(), this.lifetime.getFloat(), i -> this.color(i, count));
   }

   private int color(int i, int count) {
      if (this.rainbow.get()) {
         float hue = (float)(System.currentTimeMillis() % 3000L) / 3000.0F + (float)i / Math.max(1, count);
         return 0xFF000000 | Color.HSBtoRGB(hue, 0.75F, 1.0F) & 16777215;
      } else {
         float t = this.random.nextFloat();
         int a = this.colorA.get();
         int b = this.colorB.get();
         int r = (int)((a >> 16 & 0xFF) * (1.0F - t) + (b >> 16 & 0xFF) * t);
         int g = (int)((a >> 8 & 0xFF) * (1.0F - t) + (b >> 8 & 0xFF) * t);
         int bl = (int)((a & 0xFF) * (1.0F - t) + (b & 0xFF) * t);
         return 0xFF000000 | r << 16 | g << 8 | bl;
      }
   }
}
