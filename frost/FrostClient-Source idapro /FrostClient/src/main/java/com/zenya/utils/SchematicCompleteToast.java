package com.zenya.utils;

import com.zenya.gui.BuilderUi;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.item.Items;

public final class SchematicCompleteToast implements Toast {
    private final String name;
    private final int blocks;
    private final int manual;
    private Visibility visibility=Visibility.SHOW;
    private long first=-1;
    public SchematicCompleteToast(String name,int blocks){this(name,blocks,0);}
    public SchematicCompleteToast(String name,int blocks,int manual){this.name=name;this.blocks=blocks;this.manual=manual;}
    @Override public int getWidth(){return 256;}
    @Override public int getHeight(){return 64;}
    @Override public Visibility getVisibility(){return visibility;}
    @Override public void update(ToastManager manager,long time){if(first<0)first=time;if(time-first>=8000)visibility=Visibility.HIDE;}
    @Override public void draw(DrawContext ctx,TextRenderer font,long time){
        BuilderUi.panel(ctx,0,0,256,64,10,0xF3122029,0x665ADCB0);
        ctx.drawItem(Items.EMERALD.getDefaultStack(),12,22);
        BuilderUi.label(ctx,font,manual>0?"PHYSICAL BUILD COMPLETE":"BUILD COMPLETE",38,11,206,0xFF8CE5BC,true);
        BuilderUi.label(ctx,font,name,38,27,206,BuilderUi.TEXT,false);
        BuilderUi.label(ctx,font,manual>0?manual+" tasks remain · review task list":blocks+" blocks placed and verified",38,43,206,BuilderUi.MUTED,false);
        ctx.drawDeferredElements();
    }
}
