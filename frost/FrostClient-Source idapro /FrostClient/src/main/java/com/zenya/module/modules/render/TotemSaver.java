package com.zenya.module.modules.render;

import com.zenya.module.Module;
import com.zenya.module.Category;
import com.zenya.setting.Setting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Items;

/** Visual warning only; never moves inventory items. */
public final class TotemSaver extends Module {
    private static TotemSaver instance;
    private final Setting<Float> strength=new Setting<>("Warning Strength",.65f,.1f,1f);
    private final Setting<Integer> width=new Setting<>("Edge Width",15,5,30);
    private float opacity;
    private long last;
    public TotemSaver(){super("Totem Saver",Category.VISUAL);instance=this;addSetting(strength);addSetting(width);setDescription("Soft red screen edges warn when neither hand holds a totem.");}
    @Override public void onDisable(){opacity=0;last=0;}
    @Override public void onWorldChange(){onDisable();}
    public static void render(DrawContext ctx){
        var s=instance;if(s==null||!s.isEnabled()||mc.player==null||!mc.player.isAlive()||mc.player.isSpectator())return;
        boolean missing=!mc.player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)&&!mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING);
        long now=System.nanoTime();float dt=s.last==0?1f/120:Math.min(.1f,(now-s.last)/1e9f);s.last=now;
        s.opacity+=((missing?1f:0f)-s.opacity)*(1-(float)Math.exp(-dt*7));if(s.opacity<.005f)return;
        int w=mc.getWindow().getScaledWidth(),h=mc.getWindow().getScaledHeight();
        int edge=Math.max(8,Math.min(w,h)*s.width.getValue()/100);
        float pulse=.88f+.12f*(float)Math.sin(now/1e9*2.5);
        for(int i=0;i<24;i++){
            int a=i*edge/24,b=(i+1)*edge/24;
            int alpha=Math.round(125*s.strength.getValue()*s.opacity*pulse*(1-i/24f)*(1-i/24f));
            int color=(alpha<<24)|0xec273b;
            ctx.fill(a,a,w-a,b,color);ctx.fill(a,h-b,w-a,h-a,color);
            ctx.fill(a,b,b,h-b,color);ctx.fill(w-b,b,w-a,h-b,color);
        }
    }
}
