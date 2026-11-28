package com.zenya.gui;

import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.setting.OptionEntry;
import com.zenya.setting.OptionMultiSelectSetting;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** The Block ESP library layout, reused for item-backed multi-select settings. */
public final class OptionPickerScreen extends Screen {
    private static final int W=620,H=410,PAD=16,CELL=49,GAP=4,COLS=11;
    private static final int PANEL=0xFF080E17,SURFACE=0xFF0D1622,HOVER=0xFF13263A,BORDER=0xFF214866,TEXT=0xFFF2F6FA,MUTED=0xFF7E8B9E;
    private static final float SCALE=1.25f;
    private final Screen parent;private final OptionMultiSelectSetting setting;private final String title,placeholder,help;
    private final Set<String> selected;private String search="";private boolean focused;private int scrollRow;private List<OptionEntry> filtered=List.of();private OptionEntry hovered;
    public OptionPickerScreen(Screen parent,OptionMultiSelectSetting setting,String title,String placeholder){
        this(parent,setting,title,placeholder,"Select the items the trader may buy");
    }
    public OptionPickerScreen(Screen parent,OptionMultiSelectSetting setting,String title,String placeholder,String help){
        super(Text.literal(title));this.parent=parent;this.setting=setting;this.title=title;this.placeholder=placeholder;
        this.help=help;this.selected=new LinkedHashSet<>(setting.getValue());
    }
    @Override public boolean shouldPause(){return false;}@Override public void renderBackground(DrawContext c,int x,int y,float d){}
    @Override public void render(DrawContext c,int mouseX,int mouseY,float delta){
        float scale=scale();int mx=Math.round(mouseX/scale),my=Math.round(mouseY/scale),dw=Math.round(width/scale),dh=Math.round(height/scale),x=(dw-W)/2,y=(dh-H)/2,accent=ZenyaPlus.getAccentARGB();
        c.getMatrices().pushMatrix();c.getMatrices().scale(scale,scale);RenderUtil.drawRoundedRect(c,x,y,W,H,14f,PANEL,false);RenderUtil.drawOutline(c,x,y,W,H,14f,1f,BORDER,false);
        RenderUtil.drawRoundedRect(c,x+PAD,y+15,28,28,8f,accent,false);ZenyaFont.drawCentered(c,textRenderer,"I",x+PAD+14,y+25,0xFFFFFFFF,false);ZenyaFont.drawHeading(c,textRenderer,title,x+PAD+40,y+15,TEXT);ZenyaFont.drawDetail(c,textRenderer,selected.size()+" SELECTED",x+PAD+40,y+37,MUTED);
        int sx=x+W-PAD-210,sy=y+15;RenderUtil.drawRoundedRect(c,sx,sy,210,28,8f,focused?HOVER:SURFACE,false);RenderUtil.drawOutline(c,sx,sy,210,28,8f,1f,focused?accent:BORDER,false);String shown=search.isEmpty()?placeholder:search+(focused&&(System.currentTimeMillis()/500)%2==0?"_":"");ZenyaFont.drawDetail(c,textRenderer,trim(shown,188),sx+11,sy+10,search.isEmpty()?MUTED:TEXT);
        int gridW=COLS*CELL+(COLS-1)*GAP,gx=x+(W-gridW)/2,gy=y+60,bottom=y+H-48,visible=Math.max(1,(bottom-gy)/(CELL+GAP));filtered=setting.filter(search);int rows=(filtered.size()+COLS-1)/COLS;scrollRow=clamp(scrollRow,0,Math.max(0,rows-visible));hovered=null;
        int first=scrollRow*COLS;for(int local=0;local<(visible+1)*COLS&&first+local<filtered.size();local++){OptionEntry e=filtered.get(first+local);int col=local%COLS,row=local/COLS,cx=gx+col*(CELL+GAP),cy=gy+row*(CELL+GAP);if(cy+CELL>bottom)continue;boolean over=hit(mx,my,cx,cy,CELL,CELL),picked=selected.contains(e.value());if(over)hovered=e;int dy2=cy-(over?1:0);RenderUtil.drawRoundedRect(c,cx,dy2,CELL,CELL,10f,over?HOVER:SURFACE,false);RenderUtil.drawOutline(c,cx,dy2,CELL,CELL,10f,picked?1.25f:.75f,picked?accent:BORDER,false);c.getMatrices().pushMatrix();c.getMatrices().translate(cx+CELL/2f,dy2+CELL/2f-1);c.getMatrices().scale(over?1.9f:1.78f,over?1.9f:1.78f);c.drawItem(e.getPreviewStack(),-8,-8);c.getMatrices().popMatrix();if(picked){RenderUtil.drawRoundedRect(c,cx+CELL-12,dy2+5,7,7,3.5f,accent,false);RenderUtil.drawRoundedRect(c,cx+CELL-10,dy2+7,3,3,1.5f,0xFFFFFFFF,false);}}
        int fy=y+H-39;c.fill(x+PAD,fy-7,x+W-PAD,fy-6,BORDER);ZenyaFont.draw(c,textRenderer,hovered==null?trim(help,330):trim(hovered.label()+"  ·  "+hovered.value(),330),x+PAD,fy+8,MUTED,false);button(c,x+W-PAD-150,fy,68,26,"Cancel",false,mx,my,accent);button(c,x+W-PAD-72,fy,72,26,"Save",true,mx,my,accent);c.getMatrices().popMatrix();c.drawDeferredElements();
    }
    @Override public boolean mouseClicked(Click click,boolean doubled){float s=scale();int mx=Math.round((float)click.x()/s),my=Math.round((float)click.y()/s),x=(Math.round(width/s)-W)/2,y=(Math.round(height/s)-H)/2,sx=x+W-PAD-210;if(hit(mx,my,sx,y+15,210,28)){focused=true;if(click.button()==1)search="";return true;}focused=false;if(hovered!=null&&click.button()==0){if(!selected.add(hovered.value()))selected.remove(hovered.value());return true;}int fy=y+H-39;if(click.button()==0&&hit(mx,my,x+W-PAD-150,fy,68,26)){close();return true;}if(click.button()==0&&hit(mx,my,x+W-PAD-72,fy,72,26)){setting.setValue(selected);close();return true;}return true;}
    @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical){double a=vertical!=0?vertical:horizontal;scrollRow=Math.max(0,scrollRow+(a>0?-1:1));return true;}@Override public boolean charTyped(CharInput input){if(!focused)return super.charTyped(input);search+=sanitize(input.asString());scrollRow=0;return true;}@Override public boolean keyPressed(KeyInput input){if(focused){if(input.isEscape()||input.getKeycode()==GLFW.GLFW_KEY_ENTER)focused=false;else if(input.getKeycode()==GLFW.GLFW_KEY_BACKSPACE)search=backspace(search);else if(input.isPaste())search+=sanitize(client.keyboard.getClipboard());scrollRow=0;return true;}if(input.isEscape()){close();return true;}if(input.getKeycode()==GLFW.GLFW_KEY_ENTER){setting.setValue(selected);close();return true;}return super.keyPressed(input);}@Override public void close(){if(client!=null)client.setScreen(parent);}
    private void button(DrawContext c,int x,int y,int w,int h,String label,boolean primary,int mx,int my,int accent){boolean over=hit(mx,my,x,y,w,h);RenderUtil.drawRoundedRect(c,x,y,w,h,7f,primary?accent:(over?HOVER:SURFACE),false);if(!primary)RenderUtil.drawOutline(c,x,y,w,h,7f,1f,BORDER,false);ZenyaFont.drawCentered(c,textRenderer,label,x+w/2,y+8,primary?0xFFFFFFFF:TEXT,false);}private static boolean hit(double mx,double my,int x,int y,int w,int h){return mx>=x&&mx<=x+w&&my>=y&&my<=y+h;}private static int clamp(int v,int a,int b){return Math.max(a,Math.min(b,v));}private static String sanitize(String v){if(v==null)return"";StringBuilder b=new StringBuilder();v.codePoints().filter(ch->ch>=32&&ch!=127).forEach(b::appendCodePoint);return b.toString();}private static String backspace(String v){return v==null||v.isEmpty()?"":v.substring(0,v.offsetByCodePoints(v.length(),-1));}private String trim(String v,int max){if(v==null)return"";String r=v;while(!r.isEmpty()&&ZenyaFont.width(textRenderer,r+"…")>max)r=backspace(r);return r.equals(v)?v:r+"…";}private float scale(){double gs=client==null||client.getWindow()==null?1:client.getWindow().getScaleFactor();return SCALE/(float)Math.max(1,gs);}
}
