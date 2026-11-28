package com.nexonclient.modules.render;

import com.nexonclient.NexonClient;
import com.nexonclient.gui.Gfx;
import com.nexonclient.gui.Glass;
import com.nexonclient.gui.HudEditor;
import com.nexonclient.gui.HudStyle;
import com.nexonclient.gui.HudWidget;
import com.nexonclient.gui.Ui;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.Setting;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.Colors;
import java.awt.Color;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class HudModule extends Module {
   private static final int LABEL = -6644573;
   public final BooleanSetting watermark = this.addSetting(new BooleanSetting("Watermark", true));
   public final ModeSetting watermarkStyle = this.addSetting(new ModeSetting("Watermark style", new String[]{"Bar", "Simple"}, "Bar"));
   public final BooleanSetting fps = this.addSetting(new BooleanSetting("FPS", true));
   public final BooleanSetting ping = this.addSetting(new BooleanSetting("Ping", true));
   public final BooleanSetting time = this.addSetting(new BooleanSetting("Time", true));
   public final ModeSetting clock = this.addSetting(new ModeSetting("Clock", new String[]{"Real time", "Game time"}, "Real time"));
   public final BooleanSetting twelveHour = this.addSetting(new BooleanSetting("12-hour clock", false));
   public final BooleanSetting coords = this.addSetting(new BooleanSetting("Coordinates", true));
   public final BooleanSetting speed = this.addSetting(new BooleanSetting("Speed", false));
   public final BooleanSetting moduleList = this.addSetting(new BooleanSetting("Module list", true));
   public final ModeSetting listStyle = this.addSetting(new ModeSetting("List style", new String[]{"Pills", "Clean", "Line"}, "Pills"));
   public final ModeSetting listColor = this.addSetting(new ModeSetting("List colour", new String[]{"Wave", "Theme", "Rainbow"}, "Theme"));
   public final SliderSetting opacity = this.addSetting(new SliderSetting("Background opacity", 0.1F, 1.0F, 0.6F, 0.05F));
   private final HudModule.Part watermarkPart = new HudModule.Part("Watermark", 0.5F, 0.5F, true, () -> this.watermark.get());
   private final HudModule.Part fpsPart = new HudModule.Part("FPS", 0.5F, 7.0F, true, () -> this.fps.get());
   private final HudModule.Part pingPart = new HudModule.Part("Ping", 0.5F, 11.5F, true, () -> this.ping.get());
   private final HudModule.Part timePart = new HudModule.Part("Time", 0.5F, 16.0F, true, () -> this.time.get());
   private final HudModule.Part coordsPart = new HudModule.Part("Coordinates", 0.5F, 99.0F, false, () -> this.coords.get());
   private final HudModule.Part speedPart = new HudModule.Part("Speed", 0.5F, 20.5F, true, () -> this.speed.get());
   private final HudModule.Part listPart = new HudModule.Part("Module list", 100.0F, 0.5F, false, () -> this.moduleList.get());
   private final Map<String, Float> listAnim = new HashMap<>();
   private float shownFps = -1.0F;
   private long lastFpsUpdate;
   private float shownSpeed;
   private double lastX = Double.NaN;
   private double lastZ;
   private long lastSpeedTick = -1L;
   private float stackBottom;
   private static HudModule instance;
   private static boolean registered;
   private static final int DIM = -7630951;

   public HudModule() {
      super("HUD", "RENDER", "Watermark, simple glass boxes for FPS, ping, time and coordinates, and the list of modules that are on.");
      this.watermarkStyle.visibleWhen(this.watermark::get);
      this.listStyle.visibleWhen(this.moduleList::get);
      this.listColor.visibleWhen(() -> this.moduleList.get() && !this.listStyle.is("Pills"));
      this.clock.visibleWhen(this.time::get);
      this.twelveHour.visibleWhen(this.time::get);
      instance = this;
   }

   public static void init() {
      if (instance != null && !registered) {
         registered = true;

         for (HudModule.Part p : new HudModule.Part[]{
            instance.watermarkPart, instance.fpsPart, instance.pingPart, instance.timePart, instance.coordsPart, instance.speedPart, instance.listPart
         }) {
            HudEditor.EXTRA.add(p);
         }

         HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, Identifier.of("nexonclient", "nexon_hud"), instance::render);
      }
   }

   private void render(DrawContext ctx, RenderTickCounter tickCounter) {
      if (this.isEnabled()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null && !mc.options.hudHidden) {
            HudStyle.frame();
            this.sample(mc);
            float sw = ctx.getScaledWindowWidth();
            float sh = ctx.getScaledWindowHeight();
            this.stackBottom = -1.0F;
            boolean bar = this.watermark.get() && this.watermarkStyle.is("Bar");
            if (this.watermark.get()) {
               this.drawWatermark(ctx, mc, sw, sh, bar);
            }

            if (!bar && this.fps.get()) {
               this.box(ctx, this.fpsPart, "FPS", String.valueOf(Math.round(this.shownFps)), null, sw, sh);
            }

            if (!bar && this.ping.get()) {
               this.box(ctx, this.pingPart, "PING", latency(mc) + "ms", null, sw, sh);
            }

            if (!bar && this.time.get()) {
               this.drawTime(ctx, mc, sw, sh);
            }

            if (this.speed.get()) {
               this.box(ctx, this.speedPart, "SPEED", String.format("%.1f", this.shownSpeed), "b/s", sw, sh);
            }

            if (this.coords.get()) {
               this.drawCoords(ctx, mc, sw, sh);
            }

            if (this.moduleList.get()) {
               this.drawModuleList(ctx, sw, sh);
            }
         }
      }
   }

   private void sample(MinecraftClient mc) {
      long ms = System.currentTimeMillis();
      if (this.shownFps < 0.0F || ms - this.lastFpsUpdate >= 500L) {
         this.shownFps = mc.getCurrentFps();
         this.lastFpsUpdate = ms;
      }

      ClientPlayerEntity p = mc.player;
      long tick = p.age;
      if (tick != this.lastSpeedTick) {
         double dx = Double.isNaN(this.lastX) ? 0.0 : p.getX() - this.lastX;
         double dz = Double.isNaN(this.lastX) ? 0.0 : p.getZ() - this.lastZ;
         float bps = (float)Math.sqrt(dx * dx + dz * dz) * 20.0F;
         this.shownSpeed = this.shownSpeed + (bps - this.shownSpeed) * 0.35F;
         this.lastX = p.getX();
         this.lastZ = p.getZ();
         this.lastSpeedTick = tick;
      }
   }

   private static int latency(MinecraftClient mc) {
      if (mc.getNetworkHandler() != null && mc.player != null) {
         PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
         if (entry != null) {
            return entry.getLatency();
         }
      }

      return 0;
   }

   private void glass(DrawContext ctx, float x, float y, float w, float h, float r) {
      HudStyle.glass(ctx, x, y, w, h, r, this.opacity.getFloat(), true);
   }

   private void darkPill(DrawContext ctx, float x, float y, float w, float h, float r) {
      Glass.frosted(ctx, x, y, w, h, r, Math.min(1.0F, this.opacity.getFloat() + 0.2F), true);
   }

   private void drawWatermark(DrawContext ctx, MinecraftClient mc, float sw, float sh, boolean bar) {
      float s = this.watermarkPart.scale();
      float h = 15.0F * s;
      float pad = 6.0F * s;
      float gap = 5.5F * s;
      float ts = px(0.9F * s);
      float us = px(0.72F * s);
      List<Text[]> parts = new ArrayList<>();
      if (bar) {
         if (this.time.get()) {
            LocalTime now = LocalTime.now();
            int hour = this.twelveHour.get() ? (now.getHour() + 11) % 12 + 1 : now.getHour();
            parts.add(new Text[]{mc(String.format("%02d:%02d", hour, now.getMinute()), true), mc(String.format(":%02d", now.getSecond()), false)});
         }

         if (this.fps.get()) {
            parts.add(new Text[]{mc(String.valueOf(Math.round(this.shownFps)), true), mc(" fps", false)});
         }

         if (this.ping.get()) {
            parts.add(new Text[]{mc(String.valueOf(latency(mc)), true), mc(" ms", false)});
         }
      }

      Text nc = mc("NC", true);
      float w = pad + Ui.width(nc) * ts;

      for (Text[] part : parts) {
         w += gap * 2.0F + 1.0F * s + Ui.width(part[0]) * ts + Ui.width(part[1]) * (part[1].getString().startsWith(":") ? ts : us);
      }

      w += pad;
      float[] p = this.watermarkPart.place(w, h, sw, sh);
      float x = p[0];
      float y = p[1];
      this.darkPill(ctx, x, y, w, h, 4.0F * s);
      float tx = x + pad;
      float ty = y + (h - 7.0F * ts) / 2.0F;
      Ui.text(ctx, nc, tx, ty, ts, HudStyle.accent() | 0xFF000000);
      tx += Ui.width(nc) * ts;

      for (Text[] part : parts) {
         tx += gap;
         Ui.round(ctx, tx, y + 3.5F * s, 1.0F * s, h - 7.0F * s, 0.5F * s, Colors.withAlpha(16777215, 0.14F));
         tx += 1.0F * s + gap;
         Ui.text(ctx, part[0], tx, ty, ts, -855051);
         tx += Ui.width(part[0]) * ts;
         boolean seconds = part[1].getString().startsWith(":");
         float s2 = seconds ? ts : us;
         Ui.text(ctx, part[1], tx, seconds ? ty : ty + 7.0F * (ts - us), s2, -7630951);
         tx += Ui.width(part[1]) * s2;
      }
   }

   private static Text mc(String s, boolean bold) {
      return Text.literal(s);
   }

   private static float px(float target) {
      float gs = Math.max(1.0F, Gfx.scale());
      int k = Math.max(1, Math.round(target * gs));
      if (k / gs < target * 0.8F) {
         k++;
      }

      return k / gs;
   }

   private static boolean hiddenFromHud(Module m) {
      for (Setting<?> st : m.getSettings()) {
         if (st instanceof BooleanSetting b && st.getName().equals("Show in HUD")) {
            return !b.get();
         }
      }

      return false;
   }

   private void box(DrawContext ctx, HudModule.Part part, String label, String value, String unit, float sw, float sh) {
      float s = part.scale();
      float h = 16.0F * s;
      float pad = 6.0F * s;
      float ls = px(0.66F * s);
      float vs = px(0.95F * s);
      Text l = mc(label, false);
      Text v = mc(value, true);
      Text u = unit == null ? null : mc(unit, false);
      float w = pad + Ui.width(l) * ls + 4.0F * s + Ui.width(v) * vs + (u == null ? 0.0F : 2.5F * s + Ui.width(u) * ls) + pad;
      float[] p = part.place(w, h, sw, sh);
      float x = p[0];
      float y = p[1];
      this.glass(ctx, x, y, w, h, 5.0F * s);
      float tx = x + pad;
      float base = y + (h - 7.0F * vs) / 2.0F + 7.0F * vs;
      Ui.text(ctx, l, tx, base - 7.0F * ls, ls, -6644573);
      tx += Ui.width(l) * ls + 4.0F * s;
      Ui.text(ctx, v, tx, base - 7.0F * vs, vs, -1);
      if (u != null) {
         Ui.text(ctx, u, tx + Ui.width(v) * vs + 2.5F * s, base - 7.0F * ls, ls, -6644573);
      }
   }

   private void drawTime(DrawContext ctx, MinecraftClient mc, float sw, float sh) {
      String extra = null;
      int hour;
      int minute;
      if (this.clock.is("Game time") && mc.world != null) {
         long t = mc.world.getTimeOfDay() % 24000L;
         hour = (int)((t / 1000L + 6L) % 24L);
         minute = (int)(t % 1000L * 60L / 1000L);
         extra = "day " + (mc.world.getTimeOfDay() / 24000L + 1L);
      } else {
         LocalTime now = LocalTime.now();
         hour = now.getHour();
         minute = now.getMinute();
      }

      String value;
      if (this.twelveHour.get()) {
         value = (hour + 11) % 12 + 1 + ":" + String.format("%02d", minute);
         extra = (hour < 12 ? "am" : "pm") + (extra == null ? "" : "  " + extra);
      } else {
         value = String.format("%02d:%02d", hour, minute);
      }

      this.box(ctx, this.timePart, "TIME", value, extra, sw, sh);
   }

   private void drawCoords(DrawContext ctx, MinecraftClient mc, float sw, float sh) {
      ClientPlayerEntity p = mc.player;
      float s = this.coordsPart.scale();
      int x = (int)Math.floor(p.getX());
      int y = (int)Math.floor(p.getY());
      int z = (int)Math.floor(p.getZ());
      String other = null;
      if (mc.world != null) {
         if (mc.world.getRegistryKey() == World.OVERWORLD) {
            other = "NETHER " + Math.floorDiv(x, 8) + " " + Math.floorDiv(z, 8);
         } else if (mc.world.getRegistryKey() == World.NETHER) {
            other = "OVERWORLD " + x * 8 + " " + z * 8;
         }
      }

      Text l = mc("XYZ " + facing(p.getYaw()), false);
      Text v = mc(x + " " + y + " " + z, true);
      Text o = mc(other == null ? "" : other, false);
      float pad = 6.0F * s;
      float ls = px(0.66F * s);
      float vs = px(0.95F * s);
      float os = px(0.66F * s);
      float line1 = Ui.width(l) * ls + 4.0F * s + Ui.width(v) * vs;
      float w = pad + Math.max(line1, other == null ? 0.0F : Ui.width(o) * os) + pad;
      float h = (other == null ? 16.0F : 25.0F) * s;
      float[] pl = this.coordsPart.place(w, h, sw, sh);
      float px = pl[0];
      float py = pl[1];
      this.glass(ctx, px, py, w, h, 5.0F * s);
      float ly = py + (16.0F * s - 7.0F * vs) / 2.0F;
      Ui.text(ctx, l, px + pad, ly + 7.0F * (vs - ls), ls, -6644573);
      Ui.text(ctx, v, px + pad + Ui.width(l) * ls + 4.0F * s, ly, vs, -1);
      if (other != null) {
         Ui.text(ctx, o, px + pad, py + 15.5F * s, os, -6644573);
      }
   }

   private static String facing(float yaw) {
      String[] dirs = new String[]{"S", "SW", "W", "NW", "N", "NE", "E", "SE"};
      int i = Math.floorMod(Math.round(yaw / 45.0F), 8);
      return dirs[i];
   }

   private int rowColor(int i) {
      int accent = HudStyle.accent() | 0xFF000000;
      double t = System.currentTimeMillis() / 1000.0;
      if (this.listColor.is("Rainbow")) {
         return 0xFF000000 | Color.HSBtoRGB((float)((t * 0.12 + i * 0.06) % 1.0), 0.55F, 1.0F);
      } else if (this.listColor.is("Wave")) {
         float w = 0.5F + 0.5F * (float)Math.sin(t * 2.2 - i * 0.55);
         return Ui.lerp(accent, Ui.lerp(accent, -1, 0.6F), w);
      } else {
         return accent;
      }
   }

   private void drawModuleList(DrawContext ctx, float sw, float sh) {
      float s = this.listPart.scale();
      float dt = HudStyle.dt();
      List<Module> all = NexonClient.moduleManager == null ? List.of() : NexonClient.moduleManager.getModules();
      List<Module> rows = new ArrayList<>();

      for (Module m : all) {
         if (m != this) {
            float target = m.isEnabled() && !hiddenFromHud(m) ? 1.0F : 0.0F;
            float cur = Ui.approach(this.listAnim.getOrDefault(m.getName(), 0.0F), target, dt, 11.0F);
            if (cur < 0.01F && target == 0.0F) {
               this.listAnim.remove(m.getName());
            } else {
               this.listAnim.put(m.getName(), cur);
               rows.add(m);
            }
         }
      }

      float ts = px(0.85F * s);
      rows.sort(Comparator.<Module>comparingDouble(mx -> -Ui.width(mc(mx.getName(), false))).thenComparing(Module::getName));
      boolean clean = this.listStyle.is("Clean");
      boolean line = this.listStyle.is("Line");
      boolean pills = this.listStyle.is("Pills");
      float rowH = (pills ? 11.5F : 12.0F) * s;
      float gap = !clean && !pills ? 1.5F * s : 0.0F;
      float padX = (pills ? 4.5F : 5.0F) * s;
      float bar = !clean && !pills ? 1.5F * s : 0.0F;
      float maxW = 40.0F * s;

      for (Module mx : rows) {
         maxW = Math.max(maxW, Ui.width(mc(mx.getName(), false)) * ts + padX * 2.0F + bar + 1.5F * s);
      }

      float totalH = 0.0F;

      for (Module mx : rows) {
         totalH += (rowH + gap) * this.listAnim.getOrDefault(mx.getName(), 0.0F);
      }

      float[] p = this.listPart.place(maxW, Math.max(rowH, totalH), sw, sh);
      float x = p[0];
      float y = p[1];
      boolean right = x + maxW / 2.0F > sw / 2.0F;
      float yy = y;

      for (int i = 0; i < rows.size(); i++) {
         Module mx = rows.get(i);
         float a = this.listAnim.getOrDefault(mx.getName(), 0.0F);
         float e = Ui.easeOut(a);
         Text name = mc(mx.getName(), false);
         float rw = Ui.width(name) * ts + padX * 2.0F + bar + 1.5F * s;
         float slide = (1.0F - e) * (rw * 0.6F + 8.0F * s);
         float rx = right ? x + maxW - rw + slide : x - slide;
         int color = this.rowColor(i);
         float prev = Gfx.alpha;
         Gfx.alpha = prev * e;
         if (pills) {
            float r = 3.0F * s;
            Ui.round(ctx, rx + (right ? -1.2F : 1.2F) * s, yy + 1.2F * s, rw, rowH, r, Colors.withAlpha(0, 0.3F));
            Ui.round(ctx, rx, yy, rw, rowH, r, Colors.withAlpha(Glass.tint(), Math.min(1.0F, this.opacity.getFloat() + 0.2F)));
            Ui.outline(ctx, rx, yy, rw, rowH, r, Colors.withAlpha(16777215, 0.07F));
         } else if (!clean) {
            HudStyle.glass(ctx, rx, yy, rw, rowH, (line ? 1.5F : 3.5F) * s, this.opacity.getFloat(), false);
            float bx = right ? rx + rw - bar - 1.5F * s : rx + 1.5F * s;
            Ui.round(ctx, bx, yy + 2.5F * s, bar, rowH - 5.0F * s, bar / 2.0F, color);
         }

         float tx = right ? rx + padX : rx + padX + bar + 1.5F * s;
         float ty = yy + (rowH - 7.0F * ts) / 2.0F;
         if (clean) {
            Ui.text(ctx, name, tx + 0.6F * s, ty + 0.6F * s, ts, Colors.withAlpha(0, 0.55F));
         }

         Ui.text(ctx, name, tx, ty, ts, clean ? color : (pills ? -1446929 : -1));
         Gfx.alpha = prev;
         yy += (rowH + gap) * a;
      }
   }

   private final class Part implements HudWidget {
      private final String name;
      private final float defX;
      private final float defY;
      private final boolean stacks;
      private final SliderSetting xPercent;
      private final SliderSetting yPercent;
      private final SliderSetting size;
      private final BooleanSupplier shown;
      private final float[] bounds = new float[4];

      Part(String name, float defX, float defY, boolean stacks, BooleanSupplier shown) {
         this.name = name;
         this.defX = defX;
         this.defY = defY;
         this.stacks = stacks;
         this.shown = shown;
         this.xPercent = HudModule.this.addSetting(new SliderSetting(name + " X", 0.0F, 100.0F, defX, 0.5F));
         this.yPercent = HudModule.this.addSetting(new SliderSetting(name + " Y", 0.0F, 100.0F, defY, 0.5F));
         this.size = HudModule.this.addSetting(new SliderSetting(name + " size", 0.5F, 2.5F, 1.0F, 0.05F));
         this.xPercent.visibleWhen(() -> false);
         this.yPercent.visibleWhen(() -> false);
         this.size.visibleWhen(() -> false);
      }

      float scale() {
         return this.size.getFloat();
      }

      float[] place(float w, float h, float sw, float sh) {
         boolean untouched = Math.abs(this.xPercent.getFloat() - this.defX) < 0.01F && Math.abs(this.yPercent.getFloat() - this.defY) < 0.01F;
         float x;
         float y;
         if (this.stacks && untouched) {
            x = 3.0F;
            y = HudModule.this.stackBottom < 0.0F ? 3.0F : HudModule.this.stackBottom + 2.0F * this.scale();
            HudModule.this.stackBottom = y + h;
         } else {
            x = HudStyle.clamp(this.xPercent.getFloat() / 100.0F * (sw - w), w, sw);
            y = HudStyle.clamp(this.yPercent.getFloat() / 100.0F * (sh - h), h, sh);
         }

         this.bounds[0] = x;
         this.bounds[1] = y;
         this.bounds[2] = w;
         this.bounds[3] = h;
         return this.bounds;
      }

      @Override
      public String widgetName() {
         return this.name;
      }

      @Override
      public boolean widgetVisible() {
         return HudModule.this.isEnabled() && this.shown.getAsBoolean() && this.bounds[2] > 0.0F;
      }

      @Override
      public float[] widgetBounds() {
         return this.bounds;
      }

      @Override
      public void widgetMoveTo(float x, float y, float sw, float sh) {
         float w = this.bounds[2];
         float h = this.bounds[3];
         this.xPercent.setValue(Math.max(0.0F, Math.min(100.0F, x / Math.max(1.0F, sw - w) * 100.0F)));
         this.yPercent.setValue(Math.max(0.0F, Math.min(100.0F, y / Math.max(1.0F, sh - h) * 100.0F)));
      }

      @Override
      public void widgetScale(float amount) {
         this.size.setValue(Math.max(0.5F, Math.min(2.5F, Math.round((this.size.getFloat() + amount) * 100.0F) / 100.0F)));
      }
   }
}
