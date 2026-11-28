package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.renderer.wetworld.WetWorldPipeline;
import net.minecraft.client.util.math.MatrixStack;

/** Screen-space wet surfaces, reflections and rain ripples. */
public final class WetWorld extends Module {
    private final ModeSetting quality = new ModeSetting("Quality", "Ultra", "Low", "Medium", "High", "Ultra");
    private final Setting<Float> reflectionStrength = new Setting<>("Reflection Strength", .68f, .1f, 1.5f);
    private final Setting<Float> darkening = new Setting<>("Wet Darkening", .30f, 0f, .8f);
    private final Setting<Boolean> ripples = new Setting<>("Ripples", true);
    private final Setting<Float> rippleSpeed = new Setting<>("Ripple Speed", 1f, .1f, 3f);
    private final Setting<Boolean> rainOnly = new Setting<>("Rain Only", false);

    public WetWorld() {
        super("Wet World", Category.VISUAL);
        setDescription("Makes world surfaces look wet with screen-space reflections and animated ripples.");
        rippleSpeed.visibleWhen(ripples::getValue);
        addSetting(quality); addSetting(reflectionStrength); addSetting(darkening);
        addSetting(ripples); addSetting(rippleSpeed); addSetting(rainOnly);
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null || mc.gameRenderer == null || mc.options == null) return;
        float rain = mc.world.getRainGradient(tickDelta);
        if (rainOnly.getValue() && rain <= .01f) return;
        float strength = reflectionStrength.getValue() * (rainOnly.getValue() ? Math.clamp(rain, 0f, 1f) : 1f);
        int qualityIndex = quality.is("Low") ? 0 : quality.is("Medium") ? 1 : quality.is("Ultra") ? 3 : 2;
        WetWorldPipeline.draw(strength, darkening.getValue(), qualityIndex,
                ripples.getValue(), rippleSpeed.getValue(), rain);
    }

    @Override public void onDisable() { WetWorldPipeline.shutdown(); }
    @Override public void onWorldChange() { WetWorldPipeline.shutdown(); }
}
