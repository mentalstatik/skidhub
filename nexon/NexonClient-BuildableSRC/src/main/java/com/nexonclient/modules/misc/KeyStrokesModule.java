package com.nexonclient.modules.misc;

import com.nexonclient.gui.HudStyle;
import com.nexonclient.gui.HudWidget;
import com.nexonclient.gui.Ui;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.Colors;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class KeyStrokesModule extends Module implements HudWidget {
   private static final AtomicBoolean HUD_REGISTERED = new AtomicBoolean(false);
   private static KeyStrokesModule instance;
   private final SliderSetting scale = this.addSetting(new SliderSetting("Scale", 0.6F, 2.0F, 1.0F, 0.05F));
   private final SliderSetting xPercent = this.addSetting(new SliderSetting("X Position", 0.0F, 100.0F, 2.0F, 0.5F));
   private final SliderSetting yPercent = this.addSetting(new SliderSetting("Y Position", 0.0F, 100.0F, 40.0F, 0.5F));
   private final SliderSetting opacity = this.addSetting(new SliderSetting("Background opacity", 0.1F, 1.0F, 0.55F, 0.05F));
   private final BooleanSetting showMouse = this.addSetting(new BooleanSetting("Mouse buttons", true));
   private final BooleanSetting showCps = this.addSetting(new BooleanSetting("Show CPS", true));
   private final BooleanSetting showSpace = this.addSetting(new BooleanSetting("Space bar", true));
   private final ArrayDeque<Long> leftClicks = new ArrayDeque<>();
   private final ArrayDeque<Long> rightClicks = new ArrayDeque<>();
   private boolean leftWas;
   private boolean rightWas;
   private final float[] bounds = new float[4];

   public KeyStrokesModule() {
      super("KeyStrokes", "VISUALS", "Shows your keys and clicks on screen in the menu's style.");
      instance = this;
   }

   public static void init() {
      if (instance != null && HUD_REGISTERED.compareAndSet(false, true)) {
         HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, Identifier.of("nexonclient", "keystrokes_hud"), instance::render);
      }
   }

   private void render(DrawContext ctx, RenderTickCounter tickCounter) {
      if (this.isEnabled()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null && !mc.options.hudHidden) {
            HudStyle.frame();
            long now = System.currentTimeMillis();
            boolean left = mc.options.attackKey.isPressed();
            boolean right = mc.options.useKey.isPressed();
            if (left && !this.leftWas) {
               this.leftClicks.add(now);
            }

            if (right && !this.rightWas) {
               this.rightClicks.add(now);
            }

            this.leftWas = left;
            this.rightWas = right;

            while (!this.leftClicks.isEmpty() && now - this.leftClicks.peekFirst() > 1000L) {
               this.leftClicks.pollFirst();
            }

            while (!this.rightClicks.isEmpty() && now - this.rightClicks.peekFirst() > 1000L) {
               this.rightClicks.pollFirst();
            }

            float s = this.scale.getFloat();
            float key = 22.0F * s;
            float gap = 3.0F * s;
            float totalW = key * 3.0F + gap * 2.0F;
            float totalH = key * 2.0F + gap;
            if (this.showMouse.get()) {
               totalH += gap + key;
            }

            if (this.showSpace.get()) {
               totalH += gap + key * 0.5F;
            }

            float sw = ctx.getScaledWindowWidth();
            float sh = ctx.getScaledWindowHeight();
            float x = HudStyle.clamp(sw * this.xPercent.getFloat() / 100.0F, totalW, sw);
            float y = HudStyle.clamp(sh * this.yPercent.getFloat() / 100.0F, totalH, sh);
            this.bounds[0] = x;
            this.bounds[1] = y;
            this.bounds[2] = totalW;
            this.bounds[3] = totalH;
            this.cap(ctx, "w", mc.options.forwardKey, x + key + gap, y, key, key, s, null);
            float row = y + key + gap;
            this.cap(ctx, "a", mc.options.leftKey, x, row, key, key, s, null);
            this.cap(ctx, "s", mc.options.backKey, x + key + gap, row, key, key, s, null);
            this.cap(ctx, "d", mc.options.rightKey, x + (key + gap) * 2.0F, row, key, key, s, null);
            row += key + gap;
            if (this.showMouse.get()) {
               float half = (totalW - gap) / 2.0F;
               this.cap(ctx, "lmb", mc.options.attackKey, x, row, half, key, s, this.showCps.get() ? this.leftClicks.size() + " CPS" : null);
               this.cap(ctx, "rmb", mc.options.useKey, x + half + gap, row, half, key, s, this.showCps.get() ? this.rightClicks.size() + " CPS" : null);
               row += key + gap;
            }

            if (this.showSpace.get()) {
               float h = key * 0.5F;
               float p = this.cap(ctx, "space", mc.options.jumpKey, x, row, totalW, h, s, "");
               float lineW = totalW * 0.32F;
               Ui.round(ctx, x + (totalW - lineW) / 2.0F, row + h / 2.0F - 0.75F * s, lineW, 1.5F * s, 0.75F * s, Ui.lerp(-1325400065, -15592681, p));
            }
         }
      }
   }

   private float cap(DrawContext ctx, String id, KeyBinding binding, float x, float y, float w, float h, float s, String sub) {
      boolean down = binding.isPressed();
      float p = HudStyle.anim("ks:" + id, down ? 1.0F : 0.0F, down ? 30.0F : 12.0F);
      float pop = 1.5F * s * p;
      float cx = x - pop / 2.0F;
      float cy = y - pop / 2.0F;
      float cw = w + pop;
      float ch = h + pop;
      float r = 5.0F * s;
      HudStyle.panel(ctx, cx, cy, cw, ch, r, this.opacity.getFloat());
      if (p > 0.01F) {
         Ui.round(ctx, cx, cy, cw, ch, r, Colors.withAlpha(HudStyle.accent(), 0.85F * p));
      }

      if (sub != null && sub.isEmpty()) {
         return p;
      } else {
         int textColor = Ui.lerp(-986894, -15592681, p * 0.85F);
         Text label = Ui.bold(labelFor(id, binding));
         float ts = s * (sub == null ? 1.0F : 0.85F);
         float ty = sub == null ? y + (h - 8.0F * ts) / 2.0F : y + h / 2.0F - 8.0F * ts;
         Ui.text(ctx, label, x + (w - Ui.width(label) * ts) / 2.0F, ty, ts, textColor);
         if (sub != null) {
            Text small = Ui.t(sub);
            float ss = s * 0.6F;
            Ui.text(ctx, small, x + (w - Ui.width(small) * ss) / 2.0F, y + h / 2.0F + 1.5F * s, ss, Colors.withAlpha(textColor, 0.75F));
         }

         return p;
      }
   }

   private static String labelFor(String id, KeyBinding binding) {
      if (id.equals("lmb")) {
         return "LMB";
      } else if (id.equals("rmb")) {
         return "RMB";
      } else {
         String name = binding.getBoundKeyLocalizedText().getString();
         return name.length() > 4 ? name.substring(0, 4).toUpperCase() : name.toUpperCase();
      }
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
      return "Keystrokes";
   }

   @Override
   public void widgetMoveTo(float x, float y, float sw, float sh) {
      this.xPercent.setValue(Math.max(0.0F, Math.min(100.0F, x / sw * 100.0F)));
      this.yPercent.setValue(Math.max(0.0F, Math.min(100.0F, y / sh * 100.0F)));
   }
}
