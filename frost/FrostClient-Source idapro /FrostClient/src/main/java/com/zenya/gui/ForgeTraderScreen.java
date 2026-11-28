package com.zenya.gui;

import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.module.modules.donut.ForgeTrader;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;
import java.util.Map;

/** Frost-styled equipment and enchantment editor for Auto Forge Profitter. */
public final class ForgeTraderScreen extends Screen {
    private static final int PANEL_W=660,PANEL_H=430,PAD=18;
    private static final int PANEL=0xFF080E17,SURFACE=0xFF0D1622,HOVER=0xFF13263A;
    private static final int BORDER=0xFF214866,TEXT=0xFFF2F6FA,MUTED=0xFF7E8B9E;
    private static final float PHYSICAL_PIXEL_SCALE=1.25f;
    private final Screen parent;
    private final ForgeTrader trader;
    private Item hovered,editing;
    private ForgeTrader.EnchantChoice hoveredEnchant;

    public ForgeTraderScreen(Screen parent,ForgeTrader trader){
        super(Text.literal("Auto Forge Profitter"));this.parent=parent;this.trader=trader;
    }

    @Override public boolean shouldPause(){return false;}
    @Override public void renderBackground(DrawContext context,int mouseX,int mouseY,float delta){}

    @Override public void render(DrawContext ctx,int mouseX,int mouseY,float delta){
        float scale=interfaceScale();int mx=Math.round(mouseX/scale),my=Math.round(mouseY/scale);
        int designW=Math.round(width/scale),designH=Math.round(height/scale);
        int x=(designW-PANEL_W)/2,y=(designH-PANEL_H)/2,accent=ZenyaPlus.getAccentARGB();
        ctx.getMatrices().pushMatrix();ctx.getMatrices().scale(scale,scale);
        RenderUtil.drawRoundedRect(ctx,x,y,PANEL_W,PANEL_H,14f,PANEL,false);
        RenderUtil.drawOutline(ctx,x,y,PANEL_W,PANEL_H,14f,1f,BORDER,false);
        RenderUtil.drawRoundedRect(ctx,x+PAD,y+16,30,30,8f,accent,false);
        ZenyaFont.drawCentered(ctx,textRenderer,"F",x+PAD+15,y+26,0xFFFFFFFF,false);
        ZenyaFont.drawHeading(ctx,textRenderer,"Auto Forge Profitter",x+PAD+42,y+15,TEXT);
        ZenyaFont.drawDetail(ctx,textRenderer,"Value-aware equipment and enchantment plan",x+PAD+42,y+38,MUTED);

        String[] modes={"Diamond","Netherite"};
        int tabX=x+PAD,tabY=y+60;
        for(String mode:modes){
            int w=104;
            boolean active=trader.equipmentSetting().getValue().equals(mode),locked=false;
            RenderUtil.drawRoundedRect(ctx,tabX,tabY,w,28,8f,active?accent:SURFACE,false);
            RenderUtil.drawOutline(ctx,tabX,tabY,w,28,8f,1f,active?accent:BORDER,false);
            ZenyaFont.drawCentered(ctx,textRenderer,locked?"Order  ·  In development":mode,tabX+w/2,tabY+9,
                    active?0xFFFFFFFF:(locked?0xFF667386:TEXT),false);
            tabX+=w+8;
        }

        int split=x+274;
        RenderUtil.drawRoundedRect(ctx,x+PAD,y+102,238,278,11f,SURFACE,false);
        RenderUtil.drawOutline(ctx,x+PAD,y+102,238,278,11f,1f,BORDER,false);
        RenderUtil.drawRoundedRect(ctx,split,y+102,x+PANEL_W-PAD-split,278,11f,0xFF09111C,false);
        RenderUtil.drawOutline(ctx,split,y+102,x+PANEL_W-PAD-split,278,11f,1f,BORDER,false);
        ZenyaFont.drawHeading(ctx,textRenderer,"Equipment",x+PAD+13,y+114,TEXT);
        ZenyaFont.drawDetail(ctx,textRenderer,"Left select · Right edit",x+PAD+13,y+136,MUTED);
        ZenyaFont.drawHeading(ctx,textRenderer,"Enchantments",split+15,y+114,TEXT);

        hovered=null;hoveredEnchant=null;
        List<Item> available=trader.availableItems();
        int gridX=x+PAD+13,gridY=y+158,cell=62,gap=8;
        for(int i=0;i<available.size();i++){
            Item item=available.get(i);int col=i%3,row=i/3,cx=gridX+col*(cell+gap),cy=gridY+row*(cell+gap);
            boolean over=hit(mx,my,cx,cy,cell,cell),selected=trader.selected(item);
            if(over)hovered=item;
            RenderUtil.drawRoundedRect(ctx,cx,cy-(over?1:0),cell,cell,10f,over?HOVER:0xFF101C2A,false);
            RenderUtil.drawOutline(ctx,cx,cy-(over?1:0),cell,cell,10f,selected?1.35f:.8f,selected?accent:BORDER,false);
            ctx.getMatrices().pushMatrix();ctx.getMatrices().translate(cx+31,cy+28);ctx.getMatrices().scale(2f,2f);
            ctx.drawItem(new ItemStack(item),-8,-8);ctx.getMatrices().popMatrix();
            if(selected)RenderUtil.drawRoundedRect(ctx,cx+17,cy+55,28,3,1.5f,accent,false);
        }

        if(editing==null&&!available.isEmpty())editing=available.stream().filter(trader::selected).findFirst().orElse(available.getFirst());
        if(editing==null){
            ZenyaFont.draw(ctx,textRenderer,"Select Diamond or Netherite mode",split+15,y+160,MUTED,false);
        }else{
            ZenyaFont.draw(ctx,textRenderer,editing.getName().getString(),split+15,y+141,TEXT,false);
            Map<String,Integer> selected=trader.preset(editing);
            List<ForgeTrader.EnchantChoice> choices=trader.compatibleEnchantments(editing);
            int rowY=y+169;
            for(ForgeTrader.EnchantChoice choice:choices){
                int current=selected.getOrDefault(choice.id(),0);boolean over=hit(mx,my,split+15,rowY,350,25);
                if(over)hoveredEnchant=choice;
                RenderUtil.drawRoundedRect(ctx,split+15,rowY,350,25,7f,over?HOVER:SURFACE,false);
                if(current>0)RenderUtil.drawOutline(ctx,split+15,rowY,350,25,7f,1f,accent,false);
                ZenyaFont.draw(ctx,textRenderer,choice.label(),split+26,rowY+8,current>0?TEXT:MUTED,false);
                String level=current==0?"Off":ForgeTrader.roman(current);
                ZenyaFont.draw(ctx,textRenderer,level,split+330-ZenyaFont.width(textRenderer,level),rowY+8,current>0?accent:MUTED,false);
                rowY+=29;
                if(rowY>y+367)break;
            }
        }

        int footer=y+393;
        ctx.fill(x+PAD,footer-7,x+PANEL_W-PAD,footer-6,BORDER);
        ZenyaFont.drawDetail(ctx,textRenderer,trader.status(),x+PAD,footer+7,MUTED);
        button(ctx,x+PANEL_W-PAD-82,footer,82,25,"Done",true,mx,my,accent);
        ctx.getMatrices().popMatrix();ctx.drawDeferredElements();
    }

    @Override public boolean mouseClicked(Click click,boolean doubled){
        float scale=interfaceScale();int mx=Math.round((float)click.x()/scale),my=Math.round((float)click.y()/scale);
        int x=(Math.round(width/scale)-PANEL_W)/2,y=(Math.round(height/scale)-PANEL_H)/2;
        int tabX=x+PAD,tabY=y+60;
        String[] modes={"Diamond","Netherite"};
        for(String mode:modes){int w=104;
            if(hit(mx,my,tabX,tabY,w,28)){trader.equipmentSetting().setValue(mode);editing=null;return true;}tabX+=w+8;}
        if(hovered!=null){
            if(click.button()==GLFW.GLFW_MOUSE_BUTTON_RIGHT){editing=hovered;if(!trader.selected(hovered))trader.toggleItem(hovered);}
            else if(click.button()==GLFW.GLFW_MOUSE_BUTTON_LEFT)trader.toggleItem(hovered);
            return true;
        }
        if(hoveredEnchant!=null&&editing!=null){
            int current=trader.preset(editing).getOrDefault(hoveredEnchant.id(),0);
            if(click.button()==GLFW.GLFW_MOUSE_BUTTON_RIGHT)trader.setEnchant(editing,hoveredEnchant.id(),Math.max(0,current-1));
            else trader.setEnchant(editing,hoveredEnchant.id(),current==0?hoveredEnchant.maxLevel():0);
            return true;
        }
        if(hit(mx,my,x+PANEL_W-PAD-82,y+393,82,25)){close();return true;}
        return true;
    }

    @Override public boolean keyPressed(KeyInput input){if(input.isEscape()){close();return true;}return super.keyPressed(input);}
    @Override public void close(){if(client!=null)client.setScreen(parent);}

    private void button(DrawContext ctx,int x,int y,int w,int h,String label,boolean primary,int mx,int my,int accent){
        boolean over=hit(mx,my,x,y,w,h);RenderUtil.drawRoundedRect(ctx,x,y,w,h,7f,primary?accent:(over?HOVER:SURFACE),false);
        ZenyaFont.drawCentered(ctx,textRenderer,label,x+w/2,y+8,0xFFFFFFFF,false);
    }
    private static boolean hit(double mx,double my,int x,int y,int w,int h){return mx>=x&&mx<=x+w&&my>=y&&my<=y+h;}
    private float interfaceScale(){double gameScale=client==null||client.getWindow()==null?1.0:client.getWindow().getScaleFactor();return PHYSICAL_PIXEL_SCALE/(float)Math.max(1.0,gameScale);}
}
