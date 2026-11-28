package com.zenya.gui;

import com.zenya.module.modules.misc.AutoBuilder;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.text.OrderedText;
import java.util.ArrayList;
import java.util.List;

/** Scrollable, complete report; long reasons/coordinates are wrapped rather than truncated. */
public final class SchematicManualTasksScreen extends Screen {
    private final Screen parent;
    private final AutoBuilder builder;
    private List<OrderedText> lines=List.of();
    private int scroll,left,top,w,h;
    public SchematicManualTasksScreen(Screen parent,AutoBuilder builder){super(Text.literal("Manual Tasks"));this.parent=parent;this.builder=builder;}
    @Override protected void init(){
        w=Math.min(740,width-20);h=Math.min(470,height-20);left=(width-w)/2;top=(height-h)/2;
        var wrapped=new ArrayList<OrderedText>();
        for(String line:builder.manualTaskLines())wrapped.addAll(textRenderer.wrapLines(BuilderUi.text(line,false),Math.max(50,w-40)));
        lines=List.copyOf(wrapped);scroll=Math.min(scroll,maxScroll());
        addDrawableChild(ButtonWidget.builder(BuilderUi.text("Back",true),b->close()).dimensions(left+w-70,top+12,56,22).build());
    }
    private int visibleRows(){return Math.max(1,(h-78)/14);}
    private int maxScroll(){return Math.max(0,lines.size()-visibleRows());}
    @Override public void render(DrawContext ctx,int mx,int my,float delta){
        ctx.fill(0,0,width,height,0xA0091019);
        BuilderUi.panel(ctx,left,top,w,h,12,0xFA111D29,0xFF395269);
        BuilderUi.label(ctx,textRenderer,"MANUAL SETUP",left+16,top+18,w-110,0xFFFFCD8E,true);
        ctx.enableScissor(left+12,top+48,left+w-12,top+h-24);
        for(int i=0;i<visibleRows()&&scroll+i<lines.size();i++)ctx.drawText(textRenderer,lines.get(scroll+i),left+18,top+48+i*14,BuilderUi.TEXT,false);
        ctx.disableScissor();
        BuilderUi.label(ctx,textRenderer,"Scroll to review every position · "+(scroll+1)+" / "+Math.max(1,lines.size()),left+16,top+h-16,w-32,BuilderUi.MUTED,false);
        super.render(ctx,mx,my,delta);
    }
    @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical){scroll=Math.max(0,Math.min(maxScroll(),scroll-(int)(vertical*3)));return true;}
    @Override public boolean shouldPause(){return false;}
    @Override public void close(){client.setScreen(parent);}
}
