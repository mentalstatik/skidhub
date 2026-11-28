package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.DrawContext;

/** Rounded black-glass treatment for vanilla hotbar, status rows and open chat. */
public final class BetterGame extends Module {
    private static BetterGame INSTANCE;
    private final Setting<Integer> opacity = new Setting<>("Glass Opacity", 150, 60, 230);
    private final Setting<Float> blur = new Setting<>("Blur Strength", 1.05f, .3f, 1.8f);
    private final Setting<Boolean> hotbar = new Setting<>("Better Hotbar", true);
    private final Setting<Boolean> status = new Setting<>("Better Health & Hunger", true);
    private final Setting<Boolean> chat = new Setting<>("Better Chat", true);
    private long enabledAt, lastTick;
    private float selectedSlot, chatOpen;

    public BetterGame() {
        super("Better Game", Category.VISUAL);
        setDescription("Rounded black glass for the hotbar, health, hunger and chat backgrounds.");
        addSetting(opacity); addSetting(blur); addSetting(hotbar); addSetting(status); addSetting(chat);
        INSTANCE = this;
    }
    @Override public void onEnable(){enabledAt=System.nanoTime();lastTick=enabledAt;selectedSlot=mc.player==null?0:mc.player.getInventory().getSelectedSlot();chatOpen=0;}
    @Override public void onTick(){long n=System.nanoTime();float dt=Math.min(.1f,(n-lastTick)/1e9f);lastTick=n;float target=mc.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen?1:0;chatOpen+=(target-chatOpen)*(1-(float)Math.exp(-dt*14));}

    public static boolean active() { return INSTANCE != null && INSTANCE.isEnabled(); }
    public static boolean customHotbar() { return active() && INSTANCE.hotbar.getValue(); }
    public static boolean customChat() { return active() && INSTANCE.chat.getValue(); }
    public static void beginFrame() { if (active()) RenderUtil.beginBlurFrame(); }
    public static void endFrame() { if (active()) RenderUtil.endBlurFrame(); }

    public static void renderHotbar(DrawContext c) {
        BetterGame m = INSTANCE; if (m == null || !m.isEnabled() || !m.hotbar.getValue()) return;
        int center = c.getScaledWindowWidth()/2;
        float enter=smoothstep(Math.min(1f,(System.nanoTime()-m.enabledAt)/280_000_000f));
        float y = c.getScaledWindowHeight()-23+(1-enter)*9;
        m.panel(c, center-92, y, 184, 23, 7, enter);
            int selected = mc.player == null ? 0 : mc.player.getInventory().getSelectedSlot();
            m.selectedSlot+=(selected-m.selectedSlot)*.28f;
            for (int i=0;i<9;i++) {
                float x=center-90+i*20;
                int a=30;
                RenderUtil.drawRoundedRect(c,x,y+2,20,19,5,(a<<24)|0xFFFFFF,false);
            }
        float sx=center-90+m.selectedSlot*20;
        RenderUtil.drawRoundedRect(c,sx,y+2,20,19,5,0x5CFFFFFF,false);
        RenderUtil.drawOutline(c,sx,y+2,20,19,5,.8f,0xB0FFFFFF,false);
    }

    public static void renderStatus(DrawContext c) {
        BetterGame m=INSTANCE; if(m==null||!m.isEnabled()||!m.status.getValue())return;
        int center=c.getScaledWindowWidth()/2, y=c.getScaledWindowHeight()-42;
        float enter=smoothstep(Math.min(1f,(System.nanoTime()-m.enabledAt)/320_000_000f));
        m.panel(c,center-93,y+(1-enter)*5,84,13,6,enter); m.panel(c,center+9,y+(1-enter)*5,84,13,6,enter);
    }

    public static void renderChat(DrawContext c, int width, int lines, boolean focused) {
        BetterGame m=INSTANCE; if(m==null||!m.isEnabled()||!m.chat.getValue()||m.chatOpen<.01f)return;
        int h=Math.min(c.getScaledWindowHeight()-55, Math.max(35, lines*9+10));
        int w=Math.min(c.getScaledWindowWidth()-8, width+10), y=c.getScaledWindowHeight()-40-h;
        float open=smoothstep(m.chatOpen);
        m.panel(c,2,y+(1-open)*12,w,h,9,open);
    }

    private void panel(DrawContext c,float x,float y,float w,float h,float r,float fade){
        RenderUtil.drawBlur(c,x,y,w,h,r,blur.getValue(),false);
        int a=Math.clamp(Math.round(opacity.getValue()*fade),0,255);
        RenderUtil.drawRoundedRect(c,x,y,w,h,r,(a<<24)|0x05070B,false);
        RenderUtil.drawOutline(c,x,y,w,h,r,.7f,(Math.round(56*fade)<<24)|0xFFFFFF,false);
    }
    private static float smoothstep(float x){x=Math.clamp(x,0f,1f);return x*x*(3-2*x);}
}
