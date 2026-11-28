package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;

public class MotionBlur extends Module {

    public final NumberSetting strength = this.addSetting(new NumberSetting("Strength", "Blur strength", 30.0, 5.0, 100.0, 5.0, "%").withLabel(percent -> {
        int amount = (int) Math.round(percent);
        String label = amount <= 20 ? "Subtle" : (amount <= 45 ? "Balanced" : (amount <= 70 ? "Smooth" : (amount <= 90 ? "Heavy" : "Cinematic")));
        return amount + "% · " + label;
    }));

    public final BoolSetting pinkTrails = this.addSetting(new BoolSetting("Pink Trails", "Tint the trails with your theme accent (67 look)", true));

    public final NumberSetting tint = this.addSetting(new NumberSetting("Tint", "How strongly trails take the theme color", 30.0, 0.0, 100.0, 5.0, "%"));

    public final BoolSetting fpsCompensated = this.addSetting(new BoolSetting("FPS Compensated", "Keep the blur consistent across framerates", true));

    public MotionBlur() {
        super("MotionBlur", "Cinematic motion blur", Category.VISUALS);
        this.tint.visibleWhen(this.pinkTrails::get);
    }

    @Override
    protected void onDisable() {
        MotionBlurRenderer.reset();
    }

    public double retention() {
        return Math.clamp(this.strength.getFloat() / 100.0, 0.05, 0.95);
    }

    public float tintAmount() {
        return this.pinkTrails.get() ? (float) Math.clamp(this.tint.getFloat() / 100.0, 0.0, 1.0) : 0.0F;
    }

    public int accentColor() {
        return SixSevenClient.themes().current().accent();
    }
}
