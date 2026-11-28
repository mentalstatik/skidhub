package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.Themes;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.hit.EntityHitResult;
import java.awt.Color;

/** Bright line-only attack timing indicator with smooth state and hit transitions. */
public final class Indicator extends Module {
    private static Indicator INSTANCE;
    private final ModeSetting colorMode = new ModeSetting("Color Mode", "Theme", "Theme", "Custom");
    private final Setting<Color> readyColor = new Setting<>("Line Color", new Color(102,230,190));
    private final Setting<Boolean> targetOnly = new Setting<>("Target Only", false);
    private final Setting<Integer> width = new Setting<>("Width", 58, 28, 100);
    private final Setting<Integer> offsetY = new Setting<>("Y Offset", 17, 7, 55);
    private final Setting<Float> brightness = new Setting<>("Brightness", 1.15f, .5f, 2f);
    private float cooldown, visibility, hitPulse, targetBlend;
    private long lastFrame;

    public Indicator(){
        super("Indicator", Category.VISUAL);
        setDescription("A bright animated line showing attack readiness and confirmed hit feedback.");
        readyColor.visibleWhen(() -> colorMode.is("Custom"));
        addSetting(colorMode); addSetting(readyColor); addSetting(targetOnly); addSetting(width); addSetting(offsetY); addSetting(brightness);
        INSTANCE=this;
    }
    @Override public void onEnable(){cooldown=0;visibility=0;hitPulse=0;targetBlend=0;lastFrame=0;}
    @Override public void onDisable(){lastFrame=System.nanoTime();}
    public static void recordHit(){if(INSTANCE!=null&&INSTANCE.isEnabled())INSTANCE.hitPulse=1;}
    public static boolean active(){return INSTANCE!=null&&INSTANCE.isEnabled();}
    public static void render(DrawContext c){if(INSTANCE!=null)INSTANCE.draw(c);}

    private void draw(DrawContext c){
        if(mc.player==null||mc.options.hudHidden)return;
        long now=System.nanoTime(); float dt=lastFrame==0?1f/60f:Math.min(.1f,(now-lastFrame)/1e9f); lastFrame=now;
        boolean target=mc.crosshairTarget instanceof EntityHitResult;
        float wanted=isEnabled()&&(!targetOnly.getValue()||target||hitPulse>.02f)?1:0;
        visibility=approach(visibility,wanted,dt,wanted>visibility?18:11);
        targetBlend=approach(targetBlend,target?1:0,dt,14);
        cooldown=approach(cooldown,Math.clamp(mc.player.getAttackCooldownProgress(.5f),0f,1f),dt,20);
        hitPulse*=Math.exp(-dt*8.5f);
        if(visibility<.008f)return;
        float full=width.getValue();
        float cx=mc.getWindow().getScaledWidth()*.5f, y=mc.getWindow().getScaledHeight()*.5f+offsetY.getValue();
        float opening=1-(float)Math.pow(1-visibility,3);
        float trackW=full*opening;
        float fillW=Math.max(1.5f,trackW*cooldown);
        float hitWave=(float)Math.sin((1-hitPulse)*Math.PI)*hitPulse;
        float thick=1.5f+hitWave*1.4f+targetBlend*.25f;
        int base=colorMode.is("Theme")?Themes.animatedAccent(cx*.03f):readyColor.getValue().getRGB();
        int rgb=brighten(base,brightness.getValue());
        float x=cx-trackW*.5f;
        RenderUtil.drawRoundedRect(c,x-2,y-thick*1.8f,trackW+4,thick*3.6f,thick*1.8f,alpha(rgb,visibility*(.10f+hitWave*.12f)),false);
        RenderUtil.drawRoundedRect(c,x,y-thick*.5f,trackW,thick,thick*.5f,alpha(0xFFEDF7FF,visibility*.16f),false);
        float fillX=x+(trackW-fillW)*.5f;
        RenderUtil.drawRoundedRect(c,fillX-1,y-thick,fillW+2,thick*2,thick,alpha(rgb,visibility*(.22f+hitWave*.18f)),false);
        RenderUtil.drawRoundedRect(c,fillX,y-thick*.5f,fillW,thick,thick*.5f,alpha(rgb,visibility),false);
        if(hitPulse>.02f){
            float split=full*(1-hitPulse)*.42f;
            RenderUtil.drawRoundedRect(c,cx-split-5,y-.65f,4,1.3f,.65f,alpha(0xFFFFFFFF,visibility*hitPulse),false);
            RenderUtil.drawRoundedRect(c,cx+split+1,y-.65f,4,1.3f,.65f,alpha(0xFFFFFFFF,visibility*hitPulse),false);
        }
    }
    private static float approach(float a,float b,float dt,float speed){return a+(b-a)*(1-(float)Math.exp(-dt*speed));}
    private static int alpha(int c,float a){return (Math.clamp(Math.round(a*255),0,255)<<24)|(c&0xFFFFFF);}
    private static int brighten(int c,float b){float k=Math.max(.2f,b);return 0xFF000000|(Math.min(255,Math.round(((c>>16)&255)*k))<<16)|(Math.min(255,Math.round(((c>>8)&255)*k))<<8)|Math.min(255,Math.round((c&255)*k));}
}
