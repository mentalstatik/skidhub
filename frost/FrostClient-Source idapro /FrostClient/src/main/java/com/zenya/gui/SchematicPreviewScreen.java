package com.zenya.gui;

import com.zenya.module.modules.misc.AutoBuilder;
import com.zenya.utils.schematic.addon.SchematicPlan;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import net.minecraft.item.Item;
import java.util.*;
import java.nio.file.Path;

/** Compact schematic browser, material ledger and layered isometric preview. */
public final class SchematicPreviewScreen extends Screen {
    /** Visible in-panel marker so a screenshot proves which build is running. */
    public static final String BUILD_TAG="v262";
    /** Default preview zoom: fills the viewport without overflowing. */
    private static final double DEFAULT_ZOOM=1.75;
    private final Screen parent;
    private final AutoBuilder builder;
    private List<String> files=List.of();
    private int filePage,materialPage,cut=127,rotation;
    private boolean materialsTab;
    private double zoom=DEFAULT_ZOOM;
    private long refreshAt;
    private String scanError="";
    private String dropStatus="Drop a schematic here";
    private String hoveredFileName="";
    private SchematicPlan lastPlan;
    private List<SchematicPlan.Cell> sorted=List.of();
    private final Map<Item,Integer> materials=new LinkedHashMap<>(),placed=new HashMap<>(),inventory=new HashMap<>();
    private int left,top,panelWidth,panelHeight,side,viewportX,viewportW,contentTop,contentBottom,listTop,listBottom;
    public SchematicPreviewScreen(Screen parent,AutoBuilder builder){super(Text.literal("Base Preview"));this.parent=parent;this.builder=builder;}
    @Override protected void init(){
        // Match Frost's compact settings dialogs. Fixed bands prevent long
        // names/status text from pushing controls into each other.
        panelWidth=Math.min(420,Math.max(340,width-48));
        panelHeight=Math.min(248,Math.max(224,height-44));
        left=(width-panelWidth)/2;top=(height-panelHeight)/2;side=panelWidth<390?128:136;
        viewportX=left+side+12;viewportW=panelWidth-side-20;
        contentTop=top+52;contentBottom=top+panelHeight-8;
        listTop=contentTop+16;listBottom=contentBottom-48;
        // Header action and navigation occupy separate rows.
        button(left+12,top+31,56,16,"Files",false,()->{materialsTab=false;page(0);});
        button(left+72,top+31,64,16,"Materials",false,()->{materialsTab=true;page(0);});
        button(left+panelWidth-140,top+10,60,18,"Set Area",false,builder::beginAreaSelection);
        button(left+panelWidth-76,top+10,48,18,"Build",true,()->{builder.requestStart();client.setScreen(null);});
        button(left+panelWidth-24,top+10,16,18,"×",false,this::close);
        // Page controls live at the bottom of the list panel.
        button(left+8,contentBottom-22,16,16,"‹",false,()->page(-1));
        button(left+28,contentBottom-22,16,16,"›",false,()->page(1));
        // Viewport tools on their own row. Every button is sized to its own
        // label and placed sequentially, so wide labels can never overlap.
        int y=contentBottom-22;int rightEdge=viewportX+viewportW-2;int tx=viewportX+2;
        tx=toolButton(tx,y,16,16,"‹",()->rotate(-1),rightEdge);
        tx=toolButton(tx,y,16,16,"›",()->rotate(1),rightEdge);
        tx=toolButton(tx,y,16,16,"−",()->zoom=Math.max(.3,zoom/1.25),rightEdge);
        tx=toolButton(tx,y,16,16,"+",()->zoom=Math.min(5,zoom*1.25),rightEdge);
        tx=toolButton(tx,y,20,16,"Y−",()->{cut=Math.max(0,cut-1);rebuild();},rightEdge);
        tx=toolButton(tx,y,20,16,"Y+",()->{cut=Math.min(lastPlan==null?127:lastPlan.height-1,cut+1);rebuild();},rightEdge);
        tx=toolButton(tx,y,0,16,"Reset",()->{rotation=0;zoom=DEFAULT_ZOOM;cut=lastPlan==null?127:lastPlan.height-1;rebuild();},rightEdge);
        toolButton(tx,y,0,16,"Manual Tasks",builder::openManualTasks,rightEdge);
        int areaY=contentBottom-42;tx=viewportX+2;
        tx=toolButton(tx,areaY,20,16,"X−",()->builder.moveOrigin(-1,0,0),rightEdge);
        tx=toolButton(tx,areaY,20,16,"X+",()->builder.moveOrigin(1,0,0),rightEdge);
        tx=toolButton(tx,areaY,20,16,"Z−",()->builder.moveOrigin(0,0,-1),rightEdge);
        tx=toolButton(tx,areaY,20,16,"Z+",()->builder.moveOrigin(0,0,1),rightEdge);
        tx=toolButton(tx,areaY,20,16,"Y−",()->builder.moveOrigin(0,-1,0),rightEdge);
        toolButton(tx,areaY,20,16,"Y+",()->builder.moveOrigin(0,1,0),rightEdge);
        refresh();
    }
    private int rows(){return Math.max(1,(listBottom-listTop)/(materialsTab?28:22));}
    /** Places a button sized to its label; returns the next free x, or x unchanged when it would not fit. */
    private int toolButton(int x,int y,int minW,int h,String name,Runnable action,int rightEdge){
        int w=Math.max(minW,textRenderer.getWidth(name)+10);
        if(x+w>rightEdge)return x;
        button(x,y,w,h,name,false,action);return x+w+4;
    }
    /** Greedy word-wrap capped at maxLines; overflow merges into an ellipsis line. */
    private List<String> wrap(String text,int maxWidth,int maxLines){
        ArrayList<String> out=new ArrayList<>();
        if(text==null||text.isBlank())return out;
        for(String word:text.trim().split(" ")){
            if(out.isEmpty()||textRenderer.getWidth(out.get(out.size()-1)+" "+word)>maxWidth)out.add(word);
            else out.set(out.size()-1,out.get(out.size()-1)+" "+word);
        }
        boolean clipped=false;
        while(out.size()>maxLines){out.remove(out.size()-1);clipped=true;}
        if(clipped&&!out.isEmpty())out.set(out.size()-1,out.get(out.size()-1)+" …");
        return out;
    }
    private int pages(){int count=materialsTab?materials.size():files.size();return Math.max(1,(count+rows()-1)/rows());}
    private void page(int delta){if(materialsTab)materialPage=Math.max(0,Math.min(pages()-1,materialPage+delta));else filePage=Math.max(0,Math.min(pages()-1,filePage+delta));}
    private void button(int x,int y,int w,int h,String name,boolean primary,Runnable action){
        addDrawableChild(new ClickableWidget(x,y,w,h,BuilderUi.text(name,true)){
            @Override public void onClick(Click click,boolean doubled){action.run();}
            @Override public boolean keyPressed(net.minecraft.client.input.KeyInput key){
                if(active&&isFocused()&&(key.key()==org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER||key.key()==org.lwjgl.glfw.GLFW.GLFW_KEY_KP_ENTER||key.key()==org.lwjgl.glfw.GLFW.GLFW_KEY_SPACE)){
                    playDownSound(client.getSoundManager());action.run();return true;
                }
                return false;
            }
            @Override protected void appendClickableNarrations(net.minecraft.client.gui.screen.narration.NarrationMessageBuilder narration){appendDefaultNarrations(narration);}
            @Override public void renderWidget(DrawContext ctx,int mx,int my,float delta){
                boolean hover=isHovered()||isFocused();
                boolean selected=name.equals("Materials")?materialsTab:name.equals("Files")&&!materialsTab;
                int accent=BuilderUi.accent();
                int fill=primary?BuilderUi.alpha(accent,hover?245:220):selected?BuilderUi.alpha(accent,72):BuilderUi.surface(hover);
                int border=primary?BuilderUi.alpha(accent,255):selected?BuilderUi.alpha(accent,190):BuilderUi.border(hover);
                BuilderUi.panel(ctx,getX(),getY(),getWidth(),getHeight(),5,fill,border);
                int tx=getX()+(getWidth()-textRenderer.getWidth(getMessage()))/2;
                ctx.drawText(textRenderer,getMessage(),tx,getY()+(getHeight()-8)/2,BuilderUi.TEXT,false);
            }
        });
    }
    private void refresh(){
        try{files=builder.schematicFiles();scanError="";}catch(Exception ex){files=List.of();scanError="Cannot read schematics folder";}
        if(builder.previewPlan()!=lastPlan){
            lastPlan=builder.previewPlan();cut=lastPlan==null?127:lastPlan.height-1;materialPage=0;zoom=DEFAULT_ZOOM;rebuild();materials.clear();
            if(lastPlan!=null)materials.putAll(com.zenya.utils.schematic.addon.MaterialRequirementService.total(lastPlan).counts());
        }
        placed.clear();placed.putAll(builder.placedMaterials());
        inventory.clear();for(var item:materials.keySet())inventory.put(item,builder.inventoryCount(item));
        page(0);refreshAt=System.currentTimeMillis()+1000;
    }
    private void rotate(int amount){rotation=Math.floorMod(rotation+amount,4);rebuild();}
    private double rx(SchematicPlan.Cell c){double x=c.offset().getX()-(lastPlan.width-1)/2.0,z=c.offset().getZ()-(lastPlan.length-1)/2.0;return switch(rotation){case 1->-z;case 2->-x;case 3->z;default->x;};}
    private double rz(SchematicPlan.Cell c){double x=c.offset().getX()-(lastPlan.width-1)/2.0,z=c.offset().getZ()-(lastPlan.length-1)/2.0;return switch(rotation){case 1->x;case 2->-z;case 3->-x;default->z;};}
    private void rebuild(){if(lastPlan==null){sorted=List.of();return;}sorted=lastPlan.cells.stream().filter(c->c.offset().getY()<=cut).sorted(Comparator.comparingDouble(c->rx(c)+rz(c)+c.offset().getY()*.01)).toList();}
    private void label(DrawContext ctx,String text,int x,int y,int max,int color,boolean bold){BuilderUi.label(ctx,textRenderer,text,x,y,max,color,bold);}
    @Override public void render(DrawContext ctx,int mouseX,int mouseY,float delta){
        if(System.currentTimeMillis()>=refreshAt)refresh();
        int accent=BuilderUi.accent();
        // Same live glass surface and accent treatment as the ClickGUI. This
        // follows theme changes instead of keeping the old cyan/navy skin.
        BuilderUi.panel(ctx,left,top,panelWidth,panelHeight,10,BuilderUi.surface(false),BuilderUi.alpha(accent,170));
        BuilderUi.panel(ctx,left+7,top+7,4,20,2,accent,accent);
        label(ctx,"Auto Schematic Builder",left+18,top+9,panelWidth-112,BuilderUi.TEXT,true);
        label(ctx,"Choose, preview and build",left+18,top+20,panelWidth-112,BuilderUi.MUTED,false);
        // Content: list panel left, viewport panel right.
        BuilderUi.panel(ctx,left+8,contentTop,side-8,contentBottom-contentTop,7,BuilderUi.surface(false),BuilderUi.border(false));
        BuilderUi.panel(ctx,viewportX-2,contentTop,viewportW+4,contentBottom-contentTop,7,BuilderUi.surface(false),BuilderUi.border(false));
        label(ctx,materialsTab?"MATERIALS / "+materials.size()+" types":"SCHEMATICS / "+files.size()+" files",left+12,contentTop+3,side-24,BuilderUi.MUTED,false);
        ctx.enableScissor(left+10,listTop,left+side-4,listBottom);
        hoveredFileName="";
        if(materialsTab)renderMaterials(ctx);else renderFiles(ctx,mouseX,mouseY);
        ctx.disableScissor();
        label(ctx,((materialsTab?materialPage:filePage)+1)+" / "+pages(),left+48,contentBottom-17,60,BuilderUi.MUTED,false);
        if(!materialsTab){
            boolean over=mouseX>=left+10&&mouseX<left+side-4&&mouseY>=listBottom+2&&mouseY<listBottom+22;
            BuilderUi.panel(ctx,left+10,listBottom+2,side-20,18,5,BuilderUi.surface(over),over?BuilderUi.border(true):BuilderUi.border(false));
            label(ctx,dropStatus,left+16,listBottom+7,side-32,over?BuilderUi.TEXT:BuilderUi.MUTED,true);
        }
        int hovered=renderBase(ctx,mouseX,mouseY);
        super.render(ctx,mouseX,mouseY,delta);
        if(hovered>=0){var c=sorted.get(hovered);ctx.drawTooltip(textRenderer,BuilderUi.text(c.state()+" · "+c.offset().toShortString(),false),mouseX,mouseY);}
        else if(!hoveredFileName.isBlank())ctx.drawTooltip(textRenderer,BuilderUi.text(hoveredFileName,false),mouseX,mouseY);
        ctx.drawDeferredElements();
    }
    private void renderFiles(DrawContext ctx,int mouseX,int mouseY){
        if(files.isEmpty()){
            label(ctx,scanError.isEmpty()?"No schematic files yet":scanError,left+12,listTop+4,side-24,BuilderUi.TEXT,true);
            label(ctx,"Add a .litematic",left+12,listTop+16,side-24,BuilderUi.MUTED,false);return;
        }
        for(int i=0;i<rows();i++){
            int index=filePage*rows()+i;if(index>=files.size())break;
            String name=files.get(index);int y=listTop+i*22;boolean selected=name.equals(builder.selectedFile());
            boolean hover=mouseX>=left+10&&mouseX<left+side-10&&mouseY>=y&&mouseY<y+20;
            if(hover)hoveredFileName=name;
            BuilderUi.panel(ctx,left+10,y,side-20,20,5,selected?BuilderUi.alpha(BuilderUi.accent(),64):BuilderUi.surface(hover),selected?BuilderUi.border(true):BuilderUi.border(hover));
            label(ctx,name,left+16,y+6,side-32,selected?BuilderUi.accent():BuilderUi.TEXT,true);
        }
    }
    private void renderMaterials(DrawContext ctx){
        var entries=new ArrayList<>(materials.entrySet());
        if(entries.isEmpty())label(ctx,"Load a schematic to view materials",left+12,listTop+4,side-24,BuilderUi.MUTED,false);
        for(int i=0;i<rows();i++){
            int index=materialPage*rows()+i;if(index>=entries.size())break;
            var e=entries.get(index);int y=listTop+i*28;
            BuilderUi.panel(ctx,left+10,y,side-20,26,5,BuilderUi.surface(false),BuilderUi.border(false));
            ctx.drawItem(e.getKey().getDefaultStack(),left+14,y+5);
            label(ctx,e.getKey().getName().getString(),left+34,y+3,side-46,BuilderUi.TEXT,true);
            int remaining=Math.max(0,e.getValue()-placed.getOrDefault(e.getKey(),0)),need=Math.max(0,remaining-inventory.getOrDefault(e.getKey(),0));
            label(ctx,"Left "+remaining+" · Buy "+need,left+34,y+14,side-46,BuilderUi.MUTED,false);
        }
    }
    private int renderBase(DrawContext ctx,int mx,int my){
        int viewTop=contentTop+28,viewBottom=contentBottom-66,hovered=-1;
        label(ctx,lastPlan==null?"BUILD OVERVIEW":builder.selectedFile(),viewportX+6,contentTop+3,viewportW-12,BuilderUi.TEXT,true);
        label(ctx,lastPlan==null?"Select a file on the left":lastPlan.width+" × "+lastPlan.height+" × "+lastPlan.length+" · "+lastPlan.automaticCells.size()+" blocks · layer "+(cut+1),viewportX+6,contentTop+15,viewportW-12,BuilderUi.MUTED,false);
        // Status lines sit between the view and the tool row: wrapped to two
        // lines so long hints stay readable instead of truncating.
        label(ctx,builder.originText(),viewportX+6,contentBottom-62,viewportW-12,BuilderUi.MUTED,false);
        ctx.enableScissor(viewportX+2,viewTop,viewportX+viewportW-2,viewBottom);
        if(lastPlan!=null){
            double span=lastPlan.width+lastPlan.length;
            double scale=Math.min((viewportW-24)/(span*8+32),(viewBottom-viewTop-20)/(span*4+lastPlan.height*8+24))*zoom;
            double cx=viewportX+viewportW/2.0-8*scale,cy=(viewTop+viewBottom)/2.0+lastPlan.height*4*scale;
            for(int i=0;i<sorted.size();i++){
                var c=sorted.get(i);double px=cx+(rx(c)-rz(c))*8*scale,py=cy+((rx(c)+rz(c))*4-c.offset().getY()*8)*scale;
                if(px+16*scale<viewportX||px>viewportX+viewportW||py+16*scale<viewTop||py>viewBottom)continue;
                ctx.getMatrices().pushMatrix();ctx.getMatrices().translate((float)px,(float)py);ctx.getMatrices().scale((float)scale,(float)scale);ctx.drawItem((c.item()==net.minecraft.item.Items.AIR?(c.state().isOf(net.minecraft.block.Blocks.LAVA)?net.minecraft.item.Items.LAVA_BUCKET:c.state().isOf(net.minecraft.block.Blocks.WATER)||c.state().isOf(net.minecraft.block.Blocks.BUBBLE_COLUMN)?net.minecraft.item.Items.WATER_BUCKET:net.minecraft.item.Items.BARRIER):c.item()).getDefaultStack(),0,0);ctx.getMatrices().popMatrix();
                if(mx>=px&&mx<px+16*scale&&my>=py&&my<py+16*scale)hovered=i;
            }
        }
        ctx.disableScissor();return hovered;
    }
    @Override public boolean mouseClicked(Click click,boolean doubled){
        if(!materialsTab&&click.button()==0&&click.x()>=left+10&&click.x()<left+side-4&&click.y()>=listTop&&click.y()<listBottom){
            int row=((int)click.y()-listTop)/22,index=filePage*rows()+row;
            if(row<rows()&&index<files.size()){builder.selectFile(files.get(index));refresh();}return true;
        }
        return super.mouseClicked(click,doubled);
    }
    @Override public boolean mouseScrolled(double x,double y,double h,double v){
        if(v==0)return false;
        if(x>=viewportX-2&&x<viewportX+viewportW+2&&y>=contentTop&&y<contentBottom){zoom=Math.max(.3,Math.min(5,zoom*Math.pow(1.15,v)));return true;}
        if(x>=left&&x<left+side&&y>=listTop&&y<listBottom){page(v>0?-1:1);return true;}
        return false;
    }
    @Override public void onFilesDropped(List<Path> paths){
        if(paths==null||paths.isEmpty()){dropStatus="Drop a schematic here";return;}
        dropStatus=builder.importSchematic(paths.getFirst());refresh();
    }
    @Override public boolean shouldPause(){return false;}
    @Override public void renderBackground(DrawContext context,int mouseX,int mouseY,float delta){
        // Frost owns this pass: keep the world visible and skip Minecraft's
        // Menu Background Blurriness, which made the panel look smeared.
    }
    @Override protected void applyBlur(DrawContext context){
        // Intentionally empty. See renderBackground.
    }
    @Override public void close(){client.setScreen(parent);}
}
