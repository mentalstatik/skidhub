package Yuki.lumiclient.module.impl;

import Yuki.lumiclient.LumiClient;
import Yuki.lumiclient.module.Category;
import Yuki.lumiclient.module.Module;
import Yuki.lumiclient.render.MotionBlurRenderer;
import Yuki.lumiclient.settings.BooleanSetting;
import Yuki.lumiclient.settings.SliderSetting;
import java.util.Objects;

public class MotionBlurModule extends Module {
   public final SliderSetting strength = (SliderSetting)this.addSetting((new SliderSetting("Strength", "Blur strength", (double)30.0F, (double)5.0F, (double)100.0F, (double)5.0F, "%")).withLabel((v) -> {
      int pct = (int)Math.round(v);
      String tier = pct <= 20 ? "Subtle" : (pct <= 45 ? "Balanced" : (pct <= 70 ? "Smooth" : (pct <= 90 ? "Heavy" : "Cinematic")));
      return pct + "% · " + tier;
   }));
   public final BooleanSetting pinkTrails = (BooleanSetting)this.addSetting(new BooleanSetting("Pink Trails", "Tint the trails with your theme accent (67 look)", true));
   public final SliderSetting tint = (SliderSetting)this.addSetting(new SliderSetting("Tint", "How strongly trails take the theme color", (double)30.0F, (double)0.0F, (double)100.0F, (double)5.0F, "%"));
   public final BooleanSetting fpsCompensated = (BooleanSetting)this.addSetting(new BooleanSetting("FPS Compensated", "Keep the blur consistent across framerates", true));

   public MotionBlurModule() {
      super("MotionBlur", "Cinematic motion blur", Category.VISUALS);
      SliderSetting var10000 = this.tint;
      BooleanSetting var10001 = this.pinkTrails;
      Objects.requireNonNull(var10001);
      Objects.requireNonNull(var10001);
      var10000.visibleWhen(var10001::get);
   }

   protected void onDisable() {
      MotionBlurRenderer.reset();
   }

   public double retention() {
      return Math.clamp((double)this.strength.getFloat() / (double)100.0F, 0.05, 0.95);
   }

   public float tintAmount() {
      return (Boolean)this.pinkTrails.get() ? (float)Math.clamp((double)this.tint.getFloat() / (double)100.0F, (double)0.0F, (double)1.0F) : 0.0F;
   }

   public int accentColor() {
      return LumiClient.themes().current().accent();
   }
}
