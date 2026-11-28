package com.zenya.gui;

import com.zenya.module.modules.client.CustomFont;
import com.zenya.module.modules.client.Themes;
import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.module.modules.client.GuiSettings;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.*;

/** Shared custom typography and rounded surfaces for the schematic workflow. */
public final class BuilderUi {
    // Use the exact ClickGUI hierarchy instead of a separate blue builder skin.
    public static final int TEXT=0xFFF2F6FA,MUTED=0xFF8294AA;
    private BuilderUi(){}
    public static Text text(String value,boolean emphasis){
        var id=CustomFont.isActive()?CustomFont.selected(false,emphasis?"emphasis":"regular"):(emphasis?ZenyaFont.EMPHASIS_ID:ZenyaFont.ID);
        return Text.literal(value).setStyle(Style.EMPTY.withFont(new StyleSpriteSource.Font(id)));
    }
    public static void label(DrawContext ctx,TextRenderer font,String value,int x,int y,int max,int color,boolean emphasis){
        String visible=value==null?"":value;
        if(font.getWidth(text(visible,emphasis))>max){
            while(!visible.isEmpty()&&font.getWidth(text(visible+"…",emphasis))>max)visible=visible.substring(0,visible.offsetByCodePoints(visible.length(),-1));
            visible+="…";
        }
        ctx.drawText(font,text(visible,emphasis),x,y,color,false);
    }
    public static void panel(DrawContext ctx,float x,float y,float w,float h,float radius,int fill,int border){
        RenderUtil.drawRoundedRect(ctx,x,y,w,h,radius,fill,false);
        RenderUtil.drawOutline(ctx,x,y,w,h,radius,.7f,border,false);
    }
    public static int accent(){return ZenyaPlus.getAccentARGB();}
    public static int surface(boolean hover){
        if(GuiSettings.compactTowerGuiEnabled())return hover?0xFF151515:0xFF080808;
        return Themes.sharedGlassSurface(hover?.12f:0f,hover);
    }
    public static int alpha(int color,int alpha){return (Math.max(0,Math.min(255,alpha))<<24)|(color&0x00FFFFFF);}
    public static int border(boolean strong){
        if(GuiSettings.compactTowerGuiEnabled())return strong?alpha(accent(),185):0xFF292929;
        return alpha(accent(),strong?180:92);
    }
    public static void progress(DrawContext ctx,float x,float y,float w,float amount,int accent){
        RenderUtil.drawRoundedRect(ctx,x,y,w,5,2.5f,0xFF243443,false);
        float fill=w*Math.max(0,Math.min(1,amount));
        if(fill>.5f)RenderUtil.drawRoundedRect(ctx,x,y,fill,5,Math.min(2.5f,fill/2),accent,false);
    }
}
