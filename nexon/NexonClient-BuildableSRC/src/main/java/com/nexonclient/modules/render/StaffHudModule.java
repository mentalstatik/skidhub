package com.nexonclient.modules.render;

import com.nexonclient.gui.Gfx;
import com.nexonclient.gui.HudStyle;
import com.nexonclient.gui.HudText;
import com.nexonclient.gui.HudWidget;
import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Ui;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.modules.misc.StaffTracker;
import com.nexonclient.util.Colors;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.MutableText;
import net.minecraft.util.Identifier;

public class StaffHudModule extends Module implements HudWidget {
   private static final int RISKY = 3;
   private static final int DANGER = 5;
   private static final int ORANGE = -24806;
   private static final int RED = -45747;
   private final SliderSetting xPercent = this.addSetting(new SliderSetting("X position", 0.0F, 100.0F, 2.0F, 0.5F));
   private final SliderSetting yPercent = this.addSetting(new SliderSetting("Y position", 0.0F, 100.0F, 4.0F, 0.5F));
   private final SliderSetting scale = this.addSetting(new SliderSetting("Scale", 0.6F, 2.0F, 1.0F, 0.05F));
   private final SliderSetting opacity = this.addSetting(new SliderSetting("Background opacity", 0.1F, 1.0F, 0.6F, 0.05F));
   private static StaffHudModule instance;
   private static boolean registered;
   private final float[] bounds = new float[4];
   public static volatile boolean rendering;

   public StaffHudModule() {
      super("Staff HUD", "RENDER", "Shows which staff are online. Set who is staff in Staff Detector.");
      instance = this;
   }

   public static StaffHudModule get() {
      return instance;
   }

   public static void init() {
      if (instance != null && !registered) {
         registered = true;
         HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, Identifier.of("nexonclient", "staff_hud"), (ctx, tickCounter) -> {
            rendering = true;

            try {
               instance.render(ctx, tickCounter);
            } finally {
               rendering = false;
            }
         });
      }
   }

   private void render(DrawContext ctx, RenderTickCounter tickCounter) {
      if (this.isEnabled()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null && !mc.options.hudHidden) {
            HudStyle.frame();
            Map<String, String> online = StaffTracker.online();
            boolean ranks = StaffTracker.showRanks();
            float s = this.scale.getFloat();
            float pad = 7.0F * s;
            float rowH = 12.0F * s;
            float headH = 18.0F * s;
            MutableText title = HudText.bold("Staff");
            float contentW = Ui.width(title) * HudText.s(s) + 40.0F * s;

            for (Entry<String, String> e : online.entrySet()) {
               String line = rowText(e.getKey(), e.getValue(), ranks);
               contentW = Math.max(contentW, Ui.width(HudText.t(line)) * HudText.s(0.9F * s) + 14.0F * s);
            }

            if (online.isEmpty()) {
               contentW = Math.max(contentW, Ui.width(HudText.t("No staff online")) * HudText.s(0.9F * s) + 14.0F * s);
            }

            int risk = online.size() >= 5 ? 2 : (online.size() >= 3 ? 1 : 0);
            MutableText warning = HudText.bold(risk == 2 ? "HIGH RISK" : "USE AT OWN RISK");
            float warnH = risk > 0 ? 16.0F * s : 0.0F;
            if (risk > 0) {
               contentW = Math.max(contentW, Ui.width(warning) * HudText.s(0.8F * s) + 24.0F * s);
            }

            float w = HudStyle.anim("staff:w", contentW + pad * 2.0F, 14.0F);
            float targetH = headH + warnH + Math.max(1, online.size()) * rowH + pad;
            float h = HudStyle.anim("staff:h", targetH, 14.0F);
            float sw = ctx.getScaledWindowWidth();
            float sh = ctx.getScaledWindowHeight();
            float x = HudStyle.clamp(this.xPercent.getFloat() / 100.0F * (sw - w), w, sw);
            float y = HudStyle.clamp(this.yPercent.getFloat() / 100.0F * (sh - h), h, sh);
            this.bounds[0] = x;
            this.bounds[1] = y;
            this.bounds[2] = w;
            this.bounds[3] = h;
            float r = 7.0F * s;
            HudStyle.panel(ctx, x, y, w, h, r, this.opacity.getFloat());
            boolean any = !online.isEmpty();
            int tone = risk == 2 ? -45747 : (risk == 1 ? -24806 : (any ? -38037 : -10300533));
            Icons.draw(ctx, Icons.Type.SHIELD, x + pad, y + pad - 1.0F * s, 10.0F * s, tone);
            Ui.text(ctx, title, x + pad + 14.0F * s, y + pad, HudText.s(s), -1447444);
            String count = String.valueOf(online.size());
            MutableText countText = HudText.bold(count);
            float bw = Math.max(13.0F * s, Ui.width(countText) * HudText.s(0.8F * s) + 8.0F * s);
            float bx = x + w - pad - bw;
            Ui.round(ctx, bx, y + pad - 2.0F * s, bw, 12.0F * s, 6.0F * s, Colors.withAlpha(any ? tone : HudStyle.accent(), 0.85F));
            Ui.text(ctx, countText, bx + (bw - Ui.width(countText) * HudText.s(0.8F * s)) / 2.0F, y + pad + HudText.s(0.5F * s), HudText.s(0.8F * s), -15592681);
            Ui.hLine(ctx, x + pad, x + w - pad, y + headH, 520093695);
            ctx.enableScissor((int)x, (int)y, (int)Math.ceil(x + w), (int)Math.ceil(y + h));
            float ry = y + headH + 3.0F * s;
            if (risk > 0) {
               float in = HudStyle.anim("staff:warn", 1.0F, 10.0F);
               float pulse = risk == 2 ? 0.75F + 0.25F * (float)Math.sin(System.currentTimeMillis() / 160.0) : 1.0F;
               int warnC = risk == 2 ? -45747 : -24806;
               float prev = Gfx.alpha;
               Gfx.alpha = prev * in;
               Ui.round(ctx, x + pad, ry, w - pad * 2.0F, 12.0F * s, 6.0F * s, Colors.withAlpha(warnC, 0.9F * pulse));
               Icons.draw(ctx, risk == 2 ? Icons.Type.SKULL : Icons.Type.BELL, x + pad + 3.0F * s, ry + 2.0F * s, 8.0F * s, -15592681);
               Ui.text(ctx, warning, x + pad + 14.0F * s, ry + 2.5F * s, HudText.s(0.8F * s), -15592681);
               Gfx.alpha = prev;
               ry += warnH;
            }

            if (!any) {
               Icons.draw(ctx, Icons.Type.CHECK, x + pad, ry + 1.0F * s, 8.0F * s, -10300533);
               Ui.text(ctx, HudText.t("No staff online"), x + pad + 12.0F * s, ry + 1.5F * s, HudText.s(0.9F * s), -6644573);
            } else {
               for (Entry<String, String> e : online.entrySet()) {
                  float in = HudStyle.anim("staff:row:" + e.getKey(), 1.0F, 10.0F);
                  float prev = Gfx.alpha;
                  Gfx.alpha = prev * in;
                  Gfx.circle(ctx, x + pad + 3.0F * s, ry + 4.5F * s, 2.2F * s, -38037);
                  float tx = x + pad + 10.0F * s + (1.0F - in) * 6.0F * s;
                  if (ranks && !e.getValue().isEmpty()) {
                     MutableText rank = HudText.bold(e.getValue());
                     Ui.text(ctx, rank, tx, ry + 1.5F * s, HudText.s(0.9F * s), Colors.withAlpha(HudStyle.accent(), 0.95F));
                     tx += Ui.width(rank) * HudText.s(0.9F * s) + 4.0F * s;
                  }

                  Ui.text(ctx, HudText.t(e.getKey()), tx, ry + 1.5F * s, HudText.s(0.9F * s), -1447444);
                  Gfx.alpha = prev;
                  ry += rowH;
               }
            }

            ctx.disableScissor();
         }
      }
   }

   private static String rowText(String name, String rank, boolean ranks) {
      return ranks && !rank.isEmpty() ? rank + "  " + name : name;
   }

   @Override
   public float[] widgetBounds() {
      return this.bounds;
   }

   @Override
   public boolean widgetVisible() {
      return this.isEnabled() && this.bounds[2] > 0.0F;
   }

   @Override
   public void widgetScale(float amount) {
      this.scale.setValue(Math.round((this.scale.getFloat() + amount) * 100.0F) / 100.0F);
   }

   @Override
   public String widgetName() {
      return "Staff HUD";
   }

   @Override
   public void widgetMoveTo(float x, float y, float sw, float sh) {
      float w = this.bounds[2];
      float h = this.bounds[3];
      this.xPercent.setValue(Math.max(0.0F, Math.min(100.0F, x / Math.max(1.0F, sw - w) * 100.0F)));
      this.yPercent.setValue(Math.max(0.0F, Math.min(100.0F, y / Math.max(1.0F, sh - h) * 100.0F)));
   }
}
