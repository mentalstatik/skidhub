package com.zenya.gui;

import com.google.gson.*;
import com.zenya.utils.PublicConfigService;
import com.zenya.utils.PublicConfigSnapshot;
import com.zenya.utils.renderer.RenderUtil;
import com.zenya.module.modules.client.CustomFont;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.util.Identifier;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import java.util.*;

public final class PublicConfigsScreen extends Screen {
    private record Card(String id, String name, String category, long created, int uses, int likes, boolean liked, boolean owned) {}
    private record Hit(int x, int y, int w, int h, Runnable action) { boolean contains(double mx, double my) { return mx >= x && mx < x+w && my >= y && my < y+h; } }
    private final List<Card> cards = new ArrayList<>();
    private final List<Hit> hits = new ArrayList<>();
    private TextFieldWidget search, name;
    private final Map<String, Float> hoverMotion = new HashMap<>();
    private final Map<String, Text> labels = new LinkedHashMap<>();
    private Identifier currentFont;
    private float dt = 1f / 60f, visualScroll, tabPosition = Float.NaN;
    private long lastFrame = System.nanoTime(), contentEntered = lastFrame, modalEntered;
    private String animatedModal = "";
    private int mouseX, mouseY, clipTop, clipBottom;
    private boolean clipped;
    private float opacity = 1f;
    private String category = PublicConfigService.CATEGORIES[0], createCategory = category, sort = "Newest", status = "Connecting...", query = "";
    private String modal = "", frozenCode, postId, notice;
    private Card selected;
    private boolean busy, more, online, listView;
    private int page, scroll, requestId;
    private long opened = System.nanoTime(), queryAt, refreshAt;
    private int x, y, w, h, side, contentX, contentW, viewW, viewH;
    private float uiScale = 1;
    public PublicConfigsScreen() { super(Text.literal("Public Configs")); }
    @Override protected void init() {
        String draft = name == null ? "" : name.getText();
        boolean firstOpen = search == null;
        search = new ConfigField("Search configs");
        search.setDrawsBackground(false); search.setTextShadow(false);
        search.setMaxLength(48); search.setPlaceholder(Text.literal("Search configs...")); search.setText(query);
        search.setChangedListener(value -> { query = value; queryAt = System.currentTimeMillis(); });
        name = new ConfigField("Config name");
        name.setDrawsBackground(false); name.setTextShadow(false);
        name.setMaxLength(48); name.setPlaceholder(Text.literal("My config")); name.setVisible(false);
        name.setText(draft);
        addSelectableChild(search); addSelectableChild(name);
        if (modal.equals("create")) { name.setVisible(true); setFocused(name); }
        if (firstOpen) fetch();
    }
    @Override public boolean shouldPause() { return false; }
    @Override public void renderBackground(DrawContext c, int mx, int my, float delta) {}
    private void fetch() {
        int revision = ++requestId; busy = true; status = "Loading configs...";
        String route = "?category=" + PublicConfigService.encode(category) + "&q=" + PublicConfigService.encode(query) + "&page=" + page + "&sort=" + sort;
        PublicConfigService.request("GET", route, null).whenComplete((result, error) -> client.execute(() -> {
            if (revision != requestId) return;
            busy = false; refreshAt = System.currentTimeMillis();
            if (error != null) { online = false; status = PublicConfigService.error(error); return; }
            try {
                List<String> previous = cards.stream().map(Card::id).toList();
                cards.clear();
                for (var value : result.getAsJsonArray("items")) {
                    var a = value.getAsJsonObject();
                    cards.add(new Card(a.get("id").getAsString(), a.get("name").getAsString(), a.get("category").getAsString(),
                            a.get("created").getAsLong(), a.get("useCount").getAsInt(), a.get("likeCount").getAsInt(), a.get("liked").getAsInt() != 0, a.get("owned").getAsInt() != 0));
                }
                if (!previous.equals(cards.stream().map(Card::id).toList())) { contentEntered = System.nanoTime(); hoverMotion.clear(); }
                more = result.get("more").getAsBoolean(); online = true; status = notice != null ? notice : cards.isEmpty() ? "No configs yet. Share the first one." : "Choose a config to import, or share yours."; notice = null;
            } catch (RuntimeException invalid) { online = false; status = "Could not read catalog. Try Refresh."; }
        }));
    }
    @Override public void tick() {
        long now = System.currentTimeMillis();
        if (!busy && modal.isEmpty() && queryAt > 0 && now-queryAt > 400) { queryAt=0; page=0; scroll=0; fetch(); }
        else if (!busy && modal.isEmpty() && now-refreshAt > 20_000) fetch();
    }
    private void layout() {
        w = 824; h = 470; x = (viewW - w) / 2;
        y = (viewH - h) / 2 + Math.round(12 * (1 - ease(age(opened, 340))));
        side = 148; contentX = x + side + 22; contentW = w - side - 44;
    }
    private static float age(long start, long millis) { return Math.max(0, Math.min(1, (System.nanoTime() - start) / (millis * 1_000_000f))); }
    private static float ease(float t) { return 1 - (1-t)*(1-t)*(1-t); }
    private float approach(float from, float to, float speed) { return to + (from-to) * (float)Math.exp(-speed * dt); }
    private int alpha(int color) { return (Math.round((color >>> 24) * opacity) << 24) | (color & 0xFFFFFF); }
    private static int mix(int a, int b, float t) {
        int out = 0; for (int shift : new int[]{0,8,16,24}) out |= Math.round(((a >>> shift)&255)*(1-t)+((b >>> shift)&255)*t) << shift;
        return out;
    }
    private Text label(String value, String variant) {
        Identifier font = CustomFont.selected(false, variant);
        String key = font + "|" + value;
        Text cached = labels.get(key); if (cached != null) return cached;
        if (labels.size() > 512) labels.clear();
        Text result = Text.literal(value).setStyle(Style.EMPTY.withFont(new StyleSpriteSource.Font(font)));
        labels.put(key, result); return result;
    }
    private String fit(String s, int max, String variant) {
        if (textRenderer.getWidth(label(s,variant)) <= max) return s;
        String suffix = "...";
        if (textRenderer.getWidth(label(suffix,variant)) > max) return "";
        while (!s.isEmpty() && textRenderer.getWidth(label(s+suffix,variant)) > max) s = s.substring(0,s.offsetByCodePoints(s.length(),-1));
        return s + suffix;
    }
    private void text(DrawContext c, String s, int x, int y, int color, int max) { type(c,s,x,y,color,max,"regular"); }
    private void type(DrawContext c,String s,int x,int y,int color,int max,String variant) {
        if (max <= 0) return;
        int lineHeight = variant.equals("heading") ? 20 : 14;
        c.drawDeferredElements();
        c.enableScissor(x, y - 2, x + max, y + lineHeight);
        c.drawText(textRenderer,label(fit(s,max,variant),variant),x,y,alpha(color),false);
        c.drawDeferredElements();c.disableScissor();
    }
    private void panel(DrawContext c,int x,int y,int w,int h,int color) {
        if(w>0 && h>0) RenderUtil.drawRoundedRect(c,x,y,w,h,8,alpha(color),false);
    }
    private void border(DrawContext c,int x,int y,int w,int h,int color) {
        RenderUtil.drawOutline(c,x,y,w,h,8,.75f,alpha(color),false);
    }
    private float hover(String key,boolean hovered) {
        float value = approach(hoverMotion.getOrDefault(key,0f),hovered?1:0,15);
        hoverMotion.put(key,value); return value;
    }
    private void button(DrawContext c,String title,int bx,int by,int bw,int bh,boolean enabled,boolean accent,Runnable action) {
        boolean available=enabled && (!clipped || by>=clipTop && by+bh<=clipBottom);
        boolean hovered=available && mouseX>=bx && mouseX<bx+bw && mouseY>=by && mouseY<by+bh;
        float amount=hover(title+":"+bx,hovered);
        panel(c,bx,by,bw,bh,enabled ? mix(accent?0xE15091D3:0xB0202C3D,accent?0xFF73B8F1:0xE031445C,amount):0x40272B3B);
        border(c,bx,by,bw,bh,enabled?mix(accent?0x809DCDF2:0x30455770,0xB99DCEF2,amount):0x153F465F);
        String shown=fit(title,bw-14,"emphasis");
        int tw=textRenderer.getWidth(label(shown,"emphasis"));
        type(c,shown,bx+(bw-tw)/2,by+(bh-9)/2,enabled?0xFFF0EDFF:0xFF71788E,bw-12,"emphasis");
        if(available)hits.add(new Hit(bx,by,bw,bh,action));
    }
    private void field(DrawContext c,TextFieldWidget field,int fx,int fy,int fw,String placeholder,int mx,int my,float delta) {
        field.setX(fx);field.setY(fy);field.setWidth(fw);
        panel(c,fx,fy,fw,27,0xD00C101C);
        border(c,fx,fy,fw,27,field.isFocused()?0xB77BBBE8:0x40394056);
        ((ConfigField)field).hint = placeholder;
        field.render(c,mx,my,delta);
    }
    @Override public void render(DrawContext c,int mx,int my,float delta) {
        long now=System.nanoTime();dt=Math.min(.05f,Math.max(.001f,(now-lastFrame)/1_000_000_000f));lastFrame=now;
        uiScale = Math.max(.2f, Math.min(1f, Math.min(width * .94f / 824f, height * .92f / 470f)));
        viewW = Math.round(width/uiScale); viewH = Math.round(height/uiScale);
        mx = Math.round(mx/uiScale); my = Math.round(my/uiScale);
        c.drawDeferredElements();c.getMatrices().pushMatrix();c.getMatrices().scale(uiScale,uiScale);
        mouseX=mx;mouseY=my;opacity=ease(age(opened,260));layout();hits.clear();
        if(!CustomFont.selected(false).equals(currentFont)) { currentFont=CustomFont.selected(false);labels.clear(); }
        c.fill(0,0,viewW,viewH,alpha(0xB0050910));
        panel(c,x-5,y+5,w+10,h+3,0x38000000);
        panel(c,x-2,y+2,w+4,h+2,0x4A000000);
        panel(c,x,y,w,h,0xFC101720);
        border(c,x,y,w,h,0x80516A85);
        panel(c,x+1,y+1,w-2,64,0x651B2B3B);
        type(c,"FROST / CLOUD",x+22,y+15,0xFF86BDE8,300,"detail");
        type(c,"Community Library",x+22,y+32,0xFFF0F7FD,w-230,"heading");
        button(c,"Share config",x+w-180,y+22,104,28,!busy,true,this::openCreate);
        button(c,"Close",x+w-66,y+22,44,28,true,false,this::close);

        int selectedIndex=Math.max(0,Arrays.asList(PublicConfigService.CATEGORIES).indexOf(category));
        int tabGap=9, tabWidth=138, tabY=y+104;
        panel(c,x+8,y+76,side, h-90,0x75121E2B);
        type(c,"COLLECTIONS",x+20,y+87,0xFF718CA6,130,"detail");
        float destination=tabY+selectedIndex*(36+tabGap);
        if(Float.isNaN(tabPosition))tabPosition=destination;
        tabPosition=approach(tabPosition,destination,17);
        panel(c,x+13,Math.round(tabPosition),tabWidth,36,0x80354D66);
        for(int i=0;i<PublicConfigService.CATEGORIES.length;i++) {
            String item=PublicConfigService.CATEGORIES[i];int tx=x+13, ty=tabY+i*(36+tabGap);
            boolean active=item.equals(category), hovered=modal.isEmpty()&&mx>=tx&&mx<tx+tabWidth&&my>=ty&&my<ty+36;
            float amount=hover("tab:"+item,hovered);
            panel(c,tx,ty,tabWidth,36,mix(0x00243346,0x452D435D,amount));
            FrostIcons.draw(c,categoryIcon(item),tx+9,ty+10,16,alpha(active?0xFFB2D9F7:0xFF6F879E));
            type(c,item,tx+31,ty+13,active?0xFFF0F7FD:0xFF9FB0C1,tabWidth-36,"emphasis");
            if(!busy)hits.add(new Hit(tx,ty,tabWidth,36,()->{
                if(category.equals(item))return;
                category=item;page=0;scroll=0;visualScroll=0;cards.clear();fetch();
            }));
        }
        type(c,category,contentX,y+82,0xFFE9F3FE,contentW,"heading");
        type(c,"Discover, save and share a setup that feels like yours.",contentX,y+105,0xFF839CB5,contentW,"detail");
        type(c,"YOUR NEXT SETUP",x+20,y+h-64,0xFF7794AE,128,"detail");
        type(c,"One import away.",x+20,y+h-45,0xFFAAC0D5,128,"detail");
        search.setEditable(true);
        if(modal.isEmpty()) { search.setVisible(true);field(c,search,contentX,y+124,contentW-245,"Search this collection…",mx,my,delta); }
        else search.setVisible(false);
        button(c,sort,contentX+contentW-237,y+124,77,27,!busy,false,()->{
            sort=sort.equals("Newest")?"Popular":"Newest";page=0;scroll=0;visualScroll=0;fetch();
        });
        button(c,listView?"List view":"Card view",contentX+contentW-152,y+124,78,27,true,false,()->{
            listView=!listView;scroll=0;visualScroll=0;contentEntered=System.nanoTime();
        });
        button(c,"Refresh",contentX+contentW-66,y+124,66,27,!busy,false,this::fetch);
        type(c,categoryDescription(category),contentX,y+165,0xFF9AABBE,contentW-100,"detail");
        type(c,busy?"Updating…":cards.size()+" on this page",contentX+contentW-95,y+165,0xFF7592AB,95,"detail");

        int top=y+185,bottom=y+h-56,available=Math.max(1,bottom-top);
        int columns=listView?1:3,gap=10,cardW=(contentW-(columns-1)*gap)/columns,cardH=listView?76:144;
        int rows=(cards.size()+columns-1)/columns,totalHeight=rows==0?0:rows*(cardH+gap)-gap;
        scroll=Math.max(0,Math.min(scroll,Math.max(0,totalHeight-available)));
        visualScroll=approach(visualScroll,scroll,18);
        if(Math.abs(visualScroll-scroll)<.1f)visualScroll=scroll;
        clipTop=top;clipBottom=bottom;clipped=true;
        c.drawDeferredElements();c.enableScissor(contentX-1,top,contentX+contentW+1,bottom);
        float baseOpacity=opacity;
        for(int i=0;i<cards.size();i++) {
            Card card=cards.get(i);float enter=ease(age(contentEntered+Math.min(i,8)*18_000_000L,260));
            int cx=contentX+(i%columns)*(cardW+gap),cy=top+(i/columns)*(cardH+gap)-Math.round(visualScroll)+Math.round((1-enter)*8);
            if(cy+cardH<top||cy>=bottom)continue;
            opacity=baseOpacity*enter;
            boolean hovered=modal.isEmpty()&&mx>=cx&&mx<cx+cardW&&my>=Math.max(cy,top)&&my<Math.min(cy+cardH,bottom);
            float amount=hover("card:"+card.id,hovered);
            int tint=categoryColor(card.category);
            panel(c,cx,cy,cardW,cardH,mix(0xFF19232F,0xFF203246,amount));
            border(c,cx,cy,cardW,cardH,mix(0x354B617A,0x9889B8DE,amount));
            int tileSize=listView?38:28;
            panel(c,cx+12,cy+12,tileSize,tileSize,0x26000000|(tint&0xFFFFFF));
            FrostIcons.draw(c,categoryIcon(card.category),cx+18,cy+18,tileSize-12,alpha(tint));
            String date=relativeDate(card.created);
            if(listView) {
                type(c,card.name,cx+62,cy+17,0xFFF0F6FE,cardW-340,"emphasis");
                type(c,(card.owned?"Your config":"Community")+" · "+date,cx+62,cy+34,0xFF8CA2B9,cardW-340,"detail");
                type(c,compactCount(card.uses)+" imports",cx+62,cy+53,0xFF7793AC,cardW-340,"detail");
                int right=cx+cardW-12;
                button(c,(card.liked?"Liked ":"Like ")+compactCount(card.likes),right-232,cy+25,72,26,!busy,card.liked,()->like(card));
                button(c,"Import",right-150,cy+25,80,26,!busy,true,()->{selected=card;modal="import";status="";});
                if(card.owned)button(c,"Remove",right-62,cy+25,62,26,!busy,false,()->{selected=card;modal="delete";status="";});
            } else {
                type(c,card.owned?"YOUR CONFIG":"COMMUNITY",cx+49,cy+16,card.owned?0xFF9BE0C2:0xFF87A0B8,cardW-61,"detail");
                type(c,date,cx+49,cy+31,0xFF71879E,cardW-61,"detail");
                type(c,card.name,cx+12,cy+55,0xFFF0F6FE,cardW-24,"emphasis");
                type(c,compactCount(card.uses)+" imports",cx+12,cy+78,0xFF96ACC2,cardW-108,"detail");
                button(c,(card.liked?"Liked ":"Like ")+compactCount(card.likes),cx+cardW-88,cy+73,76,22,!busy,card.liked,()->like(card));
                c.fill(cx+12,cy+104,cx+cardW-12,cy+105,alpha(0x254A617A));
                button(c,"Import config",cx+12,cy+112,card.owned?cardW-90:cardW-24,23,!busy,true,()->{selected=card;modal="import";status="";});
                if(card.owned)button(c,"Remove",cx+cardW-70,cy+112,58,23,!busy,false,()->{selected=card;modal="delete";status="";});
            }
        }
        opacity=baseOpacity;
        if(cards.isEmpty()) {
            int ey=top+Math.max(12,(available-90)/2);
            FrostIcons.draw(c,"globe",contentX+contentW/2-13,ey,26,alpha(0xFF6CA9D4));
            String title=busy?"Loading the collection":!online?"The catalog is unavailable":query.isBlank()?"A fresh collection":"No matching configs";
            String hint=busy?"Fetching the latest community setups.":!online?"Try Refresh to reconnect.":query.isBlank()?"Share your setup and start something useful.":"Try a shorter search or another collection.";
            centered(c,title,contentX+contentW/2,ey+38,0xFFE5F1FE,contentW-32,"heading");
            centered(c,hint,contentX+contentW/2,ey+63,0xFF829AB2,contentW-32,"detail");
            if(busy)panel(c,contentX+contentW/2-28,ey+83,Math.max(10,Math.round(56*(.65f+.35f*(float)Math.sin(now/400_000_000.0)))),2,0xB579BCE6);
        }
        c.drawDeferredElements();c.disableScissor();clipped=false;
        if(totalHeight>available) {
            int thumb=Math.max(18,available*available/totalHeight);
            int sy=top+Math.round((available-thumb)*visualScroll/Math.max(1,totalHeight-available));
            RenderUtil.drawRoundedRect(c,contentX+contentW+8,sy,2,thumb,1,alpha(0x80759DBC),false);
        }
        c.fill(contentX,y+h-46,contentX+contentW,y+h-45,alpha(0x30425268));
        RenderUtil.drawRoundedRect(c,contentX,y+h-27,4,4,2,alpha(busy?0xFF80A9CA:online?0xFF8DDBB6:0xFFD9AB77),false);
        type(c,busy?"Syncing collection":online?"Community connected":"Offline",contentX+11,y+h-30,0xFF819AAF,154,"detail");
        button(c,"Previous",contentX+contentW-204,y+h-36,72,25,!busy&&page>0,false,()->{page--;scroll=0;visualScroll=0;fetch();});
        centered(c,"Page "+(page+1),contentX+contentW-92,y+h-28,0xFFA4B7CB,62,"detail");
        button(c,"Next",contentX+contentW-52,y+h-36,52,25,!busy&&more,false,()->{page++;scroll=0;visualScroll=0;fetch();});
        if(!modal.isEmpty())renderModal(c,mx,my,delta);
        else { animatedModal="";if(!busy&&!status.startsWith("Choose")&&!status.startsWith("No configs"))type(c,status,contentX+163,y+h-29,0xFFB8CDE1,contentW-382,"detail"); }
        opacity=1;c.drawDeferredElements();c.getMatrices().popMatrix();
    }
    private void openCreate() {
        modal="create";status="";createCategory=category;name.setText("");name.setVisible(true);search.setFocused(false);setFocused(name);
    }
    private static String categoryIcon(String category) {
        return switch(category) { case "Base Hunting" -> "globe"; case "Combat" -> "flame"; case "Crystal PVP" -> "torus"; default -> "snowflake"; };
    }
    private static int categoryColor(String category) {
        return switch(category) { case "Base Hunting" -> 0xFF82D4B0; case "Combat" -> 0xFFE7A989; case "Crystal PVP" -> 0xFFBCA2EE; default -> 0xFF80C6EE; };
    }
    private static String categoryDescription(String category) {
        return switch(category) { case "Base Hunting" -> "Explore setups for your next search."; case "Combat" -> "Community setups for close encounters."; case "Crystal PVP" -> "Crystal setups, shared by the community."; default -> "A new look for your world."; };
    }
    private static String relativeDate(long created) {
        long days=Math.max(0,(System.currentTimeMillis()-created)/86_400_000);
        return days==0?"Shared today":days==1?"Shared yesterday":days+" days ago";
    }
    private static String compactCount(int value) {
        return value>=1_000_000?String.format(Locale.ROOT,"%.1fm",value/1_000_000f):value>=1000?String.format(Locale.ROOT,"%.1fk",value/1000f):Integer.toString(value);
    }
    private void centered(DrawContext context,String value,int center,int y,int color,int max,String variant) {
        String visible=fit(value,max,variant);
        type(context,visible,center-textRenderer.getWidth(label(visible,variant))/2,y,color,max,variant);
    }
    private void renderModal(DrawContext c,int mx,int my,float delta) {
        hits.clear();search.setFocused(false);search.setVisible(false);
        if(!modal.equals(animatedModal)){animatedModal=modal;modalEntered=System.nanoTime();}
        float enter=ease(age(modalEntered,230));
        // Keep the catalog visible behind a softened veil; the former opaque
        // black fill made Create Config look like a broken empty screen.
        c.drawDeferredElements();c.fill(0,0,viewW,viewH,0xB8060914);
        int mw=Math.min(350,viewW-28),mh=modal.equals("create")?278:237,px=(viewW-mw)/2,py=(viewH-mh)/2+Math.round((1-enter)*16);
        // Keep the dialog surface opaque so the catalog cannot show through its text.
        opacity=1;
        panel(c,px-4,py+4,mw+8,mh,0x60000000);panel(c,px,py,mw,mh,0xFF172330);border(c,px,py,mw,mh,0x805A8EBA);
        String title=modal.equals("create")?"Create a config":modal.equals("post")?"Ready to share?":modal.equals("delete")?"Remove this config?":"Make it yours";
        type(c,title,px+20,py+19,0xFFF5EFFF,mw-40,"heading");
        type(c,modal.equals("create")?"Your setup. Someone else's new favorite.":modal.equals("post")?"Your config will be available to everyone.":modal.equals("delete")?"This removes the public post.":"A fresh setup, with a backup of your own.",px+20,py+41,0xFF8C97B2,mw-40,"detail");
        name.setVisible(modal.equals("create"));
        if(modal.equals("create")) {
            type(c,"CONFIG NAME",px+20,py+65,0xFFAFA5C8,mw-40,"detail");
            field(c,name,px+20,py+80,mw-40,"Name your config",mx,my,delta);
            type(c,"COLLECTION",px+20,py+119,0xFFAFA5C8,mw-40,"detail");
            for(int i=0;i<4;i++){String type=PublicConfigService.CATEGORIES[i];button(c,type,px+20+(i%2)*(mw-32)/2,py+135+(i/2)*30,(mw-48)/2,24,!busy,type.equals(createCategory),()->createCategory=type);}
            button(c,"Continue",px+20,py+mh-58,105,25,!busy,true,()->{
                if(!name.getText().trim().matches("[\\p{L}\\p{N} _.'-]{1,48}")){status="Use letters, numbers, spaces or . _ - in the name.";return;}
                try { frozenCode=PublicConfigSnapshot.create();postId=UUID.randomUUID().toString();modal="post";name.setFocused(false); }
                catch(Exception e){status="Could not prepare config. Try again.";}
            });
        } else {
            panel(c,px+20,py+65,mw-40,47,0xA027293E);
            type(c,modal.equals("post")?name.getText():selected.name,px+32,py+76,0xFFE0D4FF,mw-64,"emphasis");
            type(c,modal.equals("post")?createCategory:selected.category,px+32,py+95,0xFF9892B5,mw-64,"detail");
            text(c,modal.equals("post")?"Shared without your player username.":modal.equals("import")?"Applies modules, theme and HUD layout.":"Your saved local settings stay with you.",px+20,py+127,0xFFADACC5,mw-40);
            type(c,modal.equals("post")?"Private text and saved coordinates stay local.":modal.equals("import")?"Your current setup is backed up first.":"You can share another config anytime.",px+20,py+145,0xFF858FA9,mw-40,"detail");
            button(c,modal.equals("post")?"Yes, post it":modal.equals("delete")?"Remove":"Import / Use",px+20,py+mh-58,115,25,!busy,true,()->{if(modal.equals("post"))publish();else if(modal.equals("delete"))delete();else use();});
        }
        button(c,"Cancel",px+mw-90,py+mh-58,70,25,!busy,false,()->{modal="";name.setVisible(false);setFocused(null);});
        if(busy||!status.isBlank())type(c,busy?"Working...":status,px+20,py+mh-20,0xFFC8BEDF,mw-40,"detail");
    }
    /** Keeps native editing/clipboard behavior with matching custom-font cursor and hit metrics. */
    private final class ConfigField extends TextFieldWidget {
        private int anchor, first;
        private String hint = "";
        ConfigField(String title) { super(PublicConfigsScreen.this.textRenderer,0,0,100,27,Text.literal(title)); }
        @Override public void setSelectionEnd(int index) { super.setSelectionEnd(index); anchor=Math.max(0,Math.min(index,getText().length())); }
        private int advance(int from,int to) { return textRenderer.getWidth(label(getText().substring(Math.min(from,to),Math.max(from,to)),"regular")); }
        private int at(double mouse) {
            int start=Math.min(first,getText().length()),prev=start;
            for(int i=start;i<getText().length();) {
                int next=getText().offsetByCodePoints(i,1);
                if(mouse-getX()-10 < (advance(start,i)+advance(start,next))/2f)return i;
                prev=next;i=next;
            }
            return prev;
        }
        @Override public void onClick(Click click,boolean doubled) {
            if(click.button()!=0)return;
            setFocused(true);setCursor(at(click.x()),(click.modifiers()&GLFW.GLFW_MOD_SHIFT)!=0);
        }
        @Override protected void onDrag(Click click,double dx,double dy) { setCursor(at(click.x()),true); }
        @Override public void renderWidget(DrawContext c,int mx,int my,float delta) {
            if(!isVisible())return;
            String value=getText();int cursor=Math.min(value.length(),getCursor()),end=Math.min(anchor,value.length());
            first=Math.min(first,cursor);
            while(first<cursor && advance(first,cursor)>getWidth()-25)first=value.offsetByCodePoints(first,1);
            if(advance(0,value.length())<=getWidth()-25)first=0;
            int sx=getX()+10,sy=getY()+9;
            c.drawDeferredElements();c.enableScissor(getX()+7,getY()+3,getX()+getWidth()-7,getY()+25);
            if(isFocused()&&cursor!=end) {
                int left=Math.max(first,Math.min(cursor,end)),right=Math.max(first,Math.max(cursor,end));
                c.fill(sx+advance(first,left),sy-2,sx+advance(first,right),sy+11,alpha(0x8053789E));
            }
            if(value.isEmpty()&&!isFocused())text(c,hint,sx,sy,0xFF73809C,getWidth()-20);
            else c.drawText(textRenderer,label(value.substring(first),"regular"),sx,sy,alpha(0xFFDEECF6),false);
            if(isFocused()) {
                float blink=.55f+.45f*(float)Math.cos(System.nanoTime()/180_000_000.0);
                int cursorX=sx+advance(first,cursor);
                c.fill(cursorX,sy-1,cursorX+1,sy+10,alpha((Math.round(255*blink)<<24)|0xA6D8FF));
            }
            c.drawDeferredElements();c.disableScissor();
        }
    }
    private void publish() {
        busy=true;JsonObject body=new JsonObject();body.addProperty("name",name.getText().trim());body.addProperty("category",createCategory);
        body.addProperty("author","Community");body.addProperty("code",frozenCode);body.addProperty("id",postId);
        PublicConfigService.request("POST","",body).whenComplete((result,error)->client.execute(()->{
            busy=false;if(error!=null){status=PublicConfigService.error(error);return;}
            modal="";category=createCategory;sort="Newest";page=0;scroll=0;notice="Config posted! It is now available to everyone.";search.setText("");queryAt=0;fetch();
        }));
    }
    private void like(Card card) {
        busy=true;JsonObject body=new JsonObject();body.addProperty("liked",!card.liked);
        PublicConfigService.request("POST","/"+card.id+"/like",body).whenComplete((result,error)->client.execute(()->{
            busy=false;if(error!=null){status=PublicConfigService.error(error);return;}fetch();
        }));
    }
    private void delete() {
        busy=true;PublicConfigService.request("DELETE","/"+selected.id,null).whenComplete((result,error)->client.execute(()->{
            busy=false;if(error!=null){status=PublicConfigService.error(error);return;}modal="";fetch();
        }));
    }
    private void use() {
        busy=true;Card card=selected;
        PublicConfigService.request("GET","/"+card.id,null).whenComplete((result,error)->client.execute(()->{
            busy=false;if(error!=null){status=PublicConfigService.error(error);return;}
            if(client.currentScreen!=this)return;
            try {
                if(!PublicConfigSnapshot.apply(result.get("code").getAsString())){status="Invalid config; import was not applied.";return;}
                modal="";status="Imported "+card.name+". Previous settings saved in Cloud Configs.";
                PublicConfigService.request("POST","/"+card.id+"/use",new JsonObject()).whenComplete((used,err)->client.execute(()->{
                    if(err==null) {int i=cards.indexOf(card);if(i>=0)cards.set(i,new Card(card.id,card.name,card.category,card.created,used.get("uses").getAsInt(),card.likes,card.liked,card.owned));}
                }));
            }catch(Exception e){status="Import failed. Your previous setup is saved in Cloud Configs.";}
        }));
    }
    @Override public boolean mouseClicked(Click click,boolean doubled) {
        if (click.button() != GLFW.GLFW_MOUSE_BUTTON_LEFT) return false;
        click = scaledClick(click);
        for(Hit hit:List.copyOf(hits))if(hit.contains(click.x(),click.y())){hits.clear();hit.action.run();return true;}
        // Modal clicks cannot focus fields or activate controls behind the dialog.
        if (!modal.isEmpty() && !modal.equals("create")) return true;
        return super.mouseClicked(click,doubled);
    }
    private Click scaledClick(Click click) { return new Click(click.x()/uiScale,click.y()/uiScale,click.buttonInfo()); }
    @Override public boolean mouseDragged(Click click, double dx, double dy) { return super.mouseDragged(scaledClick(click),dx/uiScale,dy/uiScale); }
    @Override public boolean mouseReleased(Click click) { return super.mouseReleased(scaledClick(click)); }
    @Override public boolean mouseScrolled(double mx,double my,double horizontal,double vertical) {
        mx/=uiScale;my/=uiScale;
        if(modal.isEmpty()&&mx>=contentX&&mx<=contentX+contentW&&my>=y+185&&my<y+h-56){scroll-=(int)(vertical*28);return true;}return false;
    }
    @Override public boolean keyPressed(KeyInput input) {
        if(input.key()==GLFW.GLFW_KEY_ESCAPE&&!modal.isEmpty()) {if(!busy){modal="";name.setVisible(false);}return true;}
        return super.keyPressed(input);
    }
}
