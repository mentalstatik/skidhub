package com.zenya.module.modules.render;

import com.zenya.module.modules.client.Themes;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import org.joml.Vector4f;

import java.awt.Color;

/** Smooth world atmosphere with curated Frost visual presets. */
public final class WorldFog extends VisualModule {
    public static WorldFog INSTANCE;
    public final ModeSetting atmosphere = new ModeSetting("Atmosphere", "Nostalgic",
            "Nostalgic", "Pink Haze", "Dark", "Frost", "Dream", "Blood Moon", "Emerald", "Theme", "Custom");
    public final Setting<Integer> density = new Setting<>("Density", 58, 5, 100);
    public final Setting<Integer> intensity = new Setting<>("Colour Intensity", 72, 0, 100);
    public final Setting<Integer> worldTint = new Setting<>("World Tint", 38, 0, 100);
    public final Setting<Boolean> breathing = new Setting<>("Living Atmosphere", true);
    public final Setting<Float> transition = new Setting<>("Transition Speed", 3.2f, .2f, 10f);
    public final Setting<Float> customStart = new Setting<>("Custom Start", 8f, 0f, 200f);
    public final Setting<Float> customEnd = new Setting<>("Custom End", 64f, 4f, 256f);
    private float smoothedStart, smoothedEnd;
    private final Vector4f smoothedColor = new Vector4f();
    private long lastFrame;

    public WorldFog() {
        super("World Fog");
        INSTANCE = this;
        setDescription("Fills the world with smooth cinematic Dark, Nostalgic and themed atmospheres.");
        addSetting(atmosphere); addSetting(density); addSetting(intensity); addSetting(worldTint); addSetting(breathing);
        addSetting(transition); addSetting(customStart); addSetting(customEnd);
        theme.visibleWhen(() -> atmosphere.is("Custom"));
        color.visibleWhen(() -> atmosphere.is("Custom") && !theme.getValue());
        customStart.visibleWhen(() -> atmosphere.is("Custom"));
        customEnd.visibleWhen(() -> atmosphere.is("Custom"));
    }

    public void update(Vector4f vanilla, float vanillaStart, float vanillaEnd) {
        long now = System.nanoTime();
        float dt = lastFrame == 0 ? 0f : Math.min(.1f, (now-lastFrame)/1_000_000_000f);
        Preset preset = preset();
        float amount = density.getValue()/100f;
        float targetStart = preset.start * lerp(1.28f,.52f,amount);
        float targetEnd = preset.end * lerp(1.38f,.48f,amount);
        if (atmosphere.is("Custom")) {
            targetStart = customStart.getValue(); targetEnd = customEnd.getValue();
        }
        // A negative start means the fog blend has already begun at the
        // camera. This produces one cohesive colored world instead of a band
        // that is visible only at the render-distance horizon.
        targetStart -= Math.min(32f, targetEnd * .36f) * (worldTint.getValue()/100f);
        if (breathing.getValue()) {
            float wave = .5f+.5f*(float)Math.sin((now%8_000_000_000L)/8_000_000_000.0*Math.PI*2);
            targetStart += (wave-.5f)*1.6f; targetEnd += (wave-.5f)*4.5f;
        }
        targetStart = Math.max(-32,targetStart); targetEnd = Math.max(targetStart+5,targetEnd);
        Color chosen = preset.color;
        float blend = Math.clamp(intensity.getValue()/100f,0f,1f);
        float glow = breathing.getValue() ? .965f+.035f*(float)Math.sin((now%6_400_000_000L)/6_400_000_000.0*Math.PI*2) : 1f;
        float r = lerp(vanilla.x,chosen.getRed()/255f*glow,blend);
        float g = lerp(vanilla.y,chosen.getGreen()/255f*glow,blend);
        float b = lerp(vanilla.z,chosen.getBlue()/255f*glow,blend);
        if(lastFrame==0){smoothedStart=vanillaStart;smoothedEnd=Math.max(vanillaStart+5,vanillaEnd);smoothedColor.set(vanilla);}
        float ease=1f-(float)Math.exp(-dt*transition.getValue());
        smoothedStart+=(targetStart-smoothedStart)*ease;smoothedEnd+=(targetEnd-smoothedEnd)*ease;
        smoothedColor.lerp(new Vector4f(r,g,b,1),ease);lastFrame=now;
    }

    private Preset preset() {
        return switch(atmosphere.getValue()) {
            case "Dark" -> new Preset(new Color(8,11,18),3,48);
            case "Pink Haze" -> new Preset(new Color(255,92,180),-6,66);
            case "Frost" -> new Preset(new Color(66,122,150),10,82);
            case "Dream" -> new Preset(new Color(91,53,119),7,68);
            case "Blood Moon" -> new Preset(new Color(78,17,27),5,58);
            case "Emerald" -> new Preset(new Color(16,68,52),7,66);
            case "Theme" -> new Preset(shade(new Color(Themes.currentTheme().accentArgb(),true),.48f),8,72);
            case "Custom" -> new Preset(tint(1),customStart.getValue(),customEnd.getValue());
            default -> new Preset(new Color(104,86,67),12,78);
        };
    }

    public float smoothStart(){return smoothedStart;}
    public float smoothEnd(){return Math.max(smoothedStart+5,smoothedEnd);}
    public Vector4f smoothColor(){return smoothedColor;}
    @Override public void onEnable(){lastFrame=0;}
    @Override public void onDisable(){lastFrame=0;}
    @Override public void onWorldChange(){lastFrame=0;}
    public static boolean active(){return INSTANCE!=null&&INSTANCE.isEnabled()&&mc.player!=null
            &&!mc.player.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.BLINDNESS)
            &&!mc.player.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.DARKNESS);}
    private static float lerp(float a,float b,float t){return a+(b-a)*t;}
    private static Color shade(Color c,float amount){return new Color(Math.round(c.getRed()*amount),Math.round(c.getGreen()*amount),Math.round(c.getBlue()*amount));}
    private record Preset(Color color,float start,float end){}
}
