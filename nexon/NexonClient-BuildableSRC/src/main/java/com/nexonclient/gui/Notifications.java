package com.nexonclient.gui;

import com.nexonclient.modules.Module;
import com.nexonclient.render.Frost;
import com.nexonclient.util.Colors;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public final class Notifications {
   private static final List<Notifications.Entry> ENTRIES = new ArrayList<>();
   private static final long FADE_MS = 220L;
   private static final int GREEN = -10628194;
   private static final int RED = -1743762;
   private static long lastSound;
   private static long burstStart;
   private static int burstCount;
   private static boolean registered;
   private static final float[] BOUNDS = new float[4];
   private static long saveAt;
   private static final HudWidget WIDGET = new HudWidget() {
      @Override
      public String widgetName() {
         return "Notifications";
      }

      @Override
      public boolean widgetVisible() {
         return Notifications.BOUNDS[2] > 0.0F;
      }

      @Override
      public float[] widgetBounds() {
         return Notifications.BOUNDS;
      }

      @Override
      public void widgetMoveTo(float x, float y, float sw, float sh) {
         UiSettings.notifMoved = true;
         UiSettings.notifX = Math.max(0.0F, Math.min(1.0F, x / Math.max(1.0F, sw - Notifications.BOUNDS[2])));
         UiSettings.notifY = Math.max(0.0F, Math.min(1.0F, y / Math.max(1.0F, sh - Notifications.BOUNDS[3])));
         Notifications.saveSoon();
      }

      @Override
      public void widgetScale(float amount) {
         UiSettings.notifScale = Math.max(0.6F, Math.min(1.6F, Math.round((UiSettings.notifScale + amount) * 100.0F) / 100.0F));
         Notifications.saveSoon();
      }
   };

   private Notifications() {
   }

   public static void push(String title, String body, Icons.Type icon, int color) {
      push(title, body, icon, color, 4000L);
   }

   public static void push(String title, String body, Icons.Type icon, int color, long durationMs) {
      MinecraftClient.getInstance().execute(() -> {
         String b = body == null ? "" : body;

         for (Notifications.Entry e : ENTRIES) {
            if (e.toggle == null && e.title.equals(title) && e.body.equals(b)) {
               if (e.start >= 0L) {
                  e.duration = Math.max(e.duration, System.currentTimeMillis() - e.start + durationMs);
               }

               return;
            }
         }

         add(new Notifications.Entry(title, b, icon, color | 0xFF000000, durationMs));
      });
   }

   public static void toggled(Module m, boolean on) {
      UiSettings.ensureLoaded();
      MinecraftClient mc = MinecraftClient.getInstance();
      if (UiSettings.toggleNotifications && mc.player != null) {
         mc.execute(() -> {
            long now = System.currentTimeMillis();
            if (now - burstStart > 250L) {
               burstStart = now;
               burstCount = 0;
            }

            if (++burstCount <= 4) {
               for (Notifications.Entry e : ENTRIES) {
                  if (e.toggle != null && e.title.equals(m.getName())) {
                     e.toggle = on;
                     e.body = on ? "Enabled" : "Disabled";
                     e.start = -1L;
                     e.linesFor = -1.0F;
                     return;
                  }
               }

               Notifications.Entry ex = new Notifications.Entry(m.getName(), on ? "Enabled" : "Disabled", icon(m.getCategory()), Ui.ACCENT | 0xFF000000, 2200L);
               ex.toggle = on;
               ex.module = m;
               add(ex);
            }
         });
      }
   }

   private static void add(Notifications.Entry e) {
      ENTRIES.add(e);

      while (ENTRIES.size() > 5) {
         ENTRIES.remove(0);
      }

      long now = System.currentTimeMillis();
      if (now - lastSound > 150L) {
         lastSound = now;
         UiSounds.notification();
      }
   }

   private static Icons.Type icon(String category) {
      return switch (category) {
         case "COMBAT" -> Icons.Type.SWORDS;
         case "DONUT" -> Icons.Type.DONUT;
         case "VISUALS" -> Icons.Type.EYE;
         case "RENDER" -> Icons.Type.CUBE;
         case "MISC" -> Icons.Type.WRENCH;
         case "AC OFF" -> Icons.Type.SHIELD;
         default -> Icons.Type.POWER;
      };
   }

   public static void render(DrawContext ctx, float dt) {
      if (!registered) {
         registered = true;

         try {
            HudEditor.EXTRA.add(WIDGET);
         } catch (RuntimeException var29) {
         }
      }

      UiSettings.ensureLoaded();
      MinecraftClient mc = MinecraftClient.getInstance();
      boolean editing = mc.currentScreen instanceof ChatScreen;
      float sw = ctx.getScaledWindowWidth();
      float sh = ctx.getScaledWindowHeight();
      float s = UiSettings.notifScale;
      float bw = 150.0F * s;
      float bh = 27.0F * s;
      float bx;
      float by;
      if (UiSettings.notifMoved) {
         bx = HudStyle.clamp(UiSettings.notifX * (sw - bw), bw, sw);
         by = HudStyle.clamp(UiSettings.notifY * (sh - bh), bh, sh);
      } else {
         bx = sw - 5.0F - bw;
         by = startY(sw, sh);
      }

      BOUNDS[0] = bx;
      BOUNDS[1] = by;
      BOUNDS[2] = bw;
      BOUNDS[3] = bh;
      boolean right = bx + bw / 2.0F > sw / 2.0F;
      boolean up = by + bh / 2.0F > sh / 2.0F;
      long now = System.currentTimeMillis();
      if (ENTRIES.isEmpty()) {
         if (editing) {
            drawCard(ctx, preview(), bx, by, bw, s, right, 0.55F, 1.0F, now);
         }
      } else {
         float maxCard = Math.min(sw * 0.4F, 200.0F * s);
         float cursor = up ? by + bh : by;

         for (int i = ENTRIES.size() - 1; i >= 0; i--) {
            Notifications.Entry e = ENTRIES.get(i);
            if (e.start < 0L) {
               e.start = now;
            }

            long age = now - e.start;
            if (age > e.duration + 220L) {
               ENTRIES.remove(i);
            } else {
               float in = Ui.easeOut(Math.min(1.0F, (float)age / 220.0F));
               float out = age > e.duration ? Ui.easeOut(Math.min(1.0F, (float)(age - e.duration) / 220.0F)) : 0.0F;
               float shown = in * (1.0F - out);
               float w = cardWidth(e, s, maxCard);
               float h = cardHeight(e, s, maxCard);
               float targetY = up ? cursor - h : cursor;
               e.y = Float.isNaN(e.y) ? targetY : Ui.approach(e.y, targetY, dt, 14.0F);
               float x = right ? bx + bw - w : bx;
               x += (right ? 1.0F : -1.0F) * 14.0F * s * (1.0F - shown);
               float left = 1.0F - Math.min(1.0F, (float)age / (float)e.duration);
               drawCard(ctx, e, x, e.y, w, s, right, shown, left, now);
               cursor += (up ? -1.0F : 1.0F) * (h + 3.5F * s) * shown;
            }
         }
      }
   }

   private static Notifications.Entry preview() {
      Notifications.Entry e = new Notifications.Entry("Notifications", "Drag to move, scroll to resize", Icons.Type.BELL, Ui.ACCENT | 0xFF000000, 1L);
      e.lines = List.of(e.body);
      return e;
   }

   private static float cardWidth(Notifications.Entry e, float s, float maxCard) {
      float title = px(0.66F * s);
      float body = px(0.6F * s);
      float icon = 15.0F * s;
      float pad = 5.5F * s;
      float textMax = maxCard - pad * 2.0F - icon - 6.0F * s;
      lines(e, textMax, body);
      float tw = Ui.width(mc(e.title, true), title);

      for (String l : e.lines) {
         tw = Math.max(tw, Ui.width(mc(l, false), body) + (e.toggle != null ? 7.0F * s : 0.0F));
      }

      return Math.max(110.0F * s, Math.min(maxCard, pad * 2.0F + icon + 6.0F * s + tw + 4.0F * s));
   }

   private static float cardHeight(Notifications.Entry e, float s, float maxCard) {
      float title = px(0.66F * s);
      float body = px(0.6F * s);
      float pad = 5.5F * s;
      float icon = 15.0F * s;
      lines(e, maxCard - pad * 2.0F - icon - 6.0F * s, body);
      float text = 7.0F * title + e.lines.size() * (7.0F * body + 2.5F * s) + 1.5F * s;
      return pad * 2.0F + Math.max(icon, text) + 3.0F * s;
   }

   private static void lines(Notifications.Entry e, float textMax, float body) {
      if (e.lines == null || e.linesFor != textMax) {
         e.lines = wrap(e.body, textMax, body);
         e.linesFor = textMax;
      }
   }

   private static void drawCard(DrawContext ctx, Notifications.Entry e, float x, float y, float w, float s, boolean right, float alpha, float left, long now) {
      float title = px(0.66F * s);
      float body = px(0.6F * s);
      float pad = 5.5F * s;
      float icon = 15.0F * s;
      float r = 5.0F * s;
      float h = cardHeight(e, s, Math.max(w, 200.0F * s));
      int color = e.color;
      int sub = e.toggle == null ? -4933698 : (e.toggle ? -10628194 : -1743762);
      float prev = Gfx.alpha;
      Gfx.alpha = prev * alpha;

      try {
         Glass.shadow(ctx, x, y, w, h, r, 0.8F);
         boolean frost = Frost.behind(ctx, x, y, w, h, r, 1.0F);
         Ui.round(ctx, x, y, w, h, r, Colors.withAlpha(Glass.tint(), frost ? 0.42F : 0.8F));
         Glass.sheen(ctx, x, y, w, h, r, 0.09F);
         Ui.outline(ctx, x, y, w, h, r, Colors.withAlpha(16777215, 0.13F));
         Glass.highlight(ctx, x + r, y + 0.25F, w - r * 2.0F, 0.4F);
         float ix = x + pad;
         float iy = y + (h - 3.0F * s - icon) / 2.0F;
         Ui.round(ctx, ix, iy, icon, icon, 3.5F * s, Colors.withAlpha(16777215, 0.07F));
         Ui.outline(ctx, ix, iy, icon, icon, 3.5F * s, Colors.withAlpha(e.toggle != null ? sub : color, 0.35F));
         if (e.module != null && alpha > 0.35F) {
            ItemStack item = ModuleIcons.of(e.module);
            Matrix3x2fStack m = ctx.getMatrices();
            m.pushMatrix();
            float k = (icon - 3.0F * s) / 16.0F;
            m.translate(ix + 1.5F * s, iy + 1.5F * s);
            m.scale(k, k);
            ctx.drawItem(item, 0, 0);
            m.popMatrix();
         } else if (e.module == null) {
            float is = 8.0F * s;
            Icons.draw(ctx, e.icon, ix + (icon - is) / 2.0F, iy + (icon - is) / 2.0F, is, Ui.lerp(color, -1, 0.25F));
         }

         float tx = ix + icon + 6.0F * s;
         float maxW = x + w - pad - tx;
         float ty = y + pad + 0.5F * s;
         Ui.text(ctx, fitMc(e.title, true, maxW, title), tx, ty, title, -723465);
         float ly = ty + 7.0F * title + 2.5F * s;

         for (String l : e.lines) {
            float lx = tx;
            if (e.toggle != null) {
               Gfx.circle(ctx, tx + 2.0F * s, ly + 3.5F * body, 1.6F * s, sub);
               lx = tx + 7.0F * s;
            }

            Ui.text(ctx, fitMc(l, false, maxW - (lx - tx), body), lx, ly, body, sub);
            ly += 7.0F * body + 2.5F * s;
         }

         float barW = x + w - pad - tx;
         float barY = y + h - pad + 1.0F * s;
         Ui.round(ctx, tx, barY, barW, 1.2F * s, 0.6F * s, Colors.withAlpha(16777215, 0.1F));
         if (barW * left > 0.6F * s) {
            Ui.round(ctx, tx, barY, barW * left, 1.2F * s, 0.6F * s, Colors.withAlpha(e.toggle != null ? sub : color, 0.9F));
         }
      } finally {
         Gfx.alpha = prev;
      }
   }

   private static void saveSoon() {
      long now = System.currentTimeMillis();
      if (now - saveAt > 500L) {
         saveAt = now;
         UiSettings.save();
      }
   }

   private static Text mc(String s, boolean bold) {
      MutableText t = Text.literal(s);
      return ClientFont.apply(t);
   }

   private static Text fitMc(String s, boolean bold, float maxW, float scale) {
      Text t = mc(s, bold);
      if (Ui.width(t, scale) <= maxW) {
         return t;
      } else {
         String cut = s;

         while (cut.length() > 1 && Ui.width(mc(cut + "..", bold), scale) > maxW) {
            cut = cut.substring(0, cut.length() - 1);
         }

         return mc(cut.trim() + "..", bold);
      }
   }

   private static float px(float target) {
      float gs = Math.max(1.0F, Gfx.scale());
      int k = Math.max(1, Math.round(target * gs));
      if (k / gs < target * 0.8F) {
         k++;
      }

      return k / gs;
   }

   private static float startY(float sw, float sh) {
      try {
         for (HudWidget w : HudEditor.EXTRA) {
            if ("Module list".equals(w.widgetName()) && w.widgetVisible()) {
               float[] b = w.widgetBounds();
               if (b != null && b[0] + b[2] > sw * 0.6F && b[1] < sh * 0.3F && b[3] > 1.0F) {
                  return Math.min(sh * 0.5F, b[1] + b[3] + 4.0F);
               }
            }
         }
      } catch (RuntimeException var5) {
      }

      return 4.0F;
   }

   private static List<String> wrap(String text, float maxW, float body) {
      List<String> out = new ArrayList<>();
      if (text != null && !text.isEmpty()) {
         StringBuilder line = new StringBuilder();
         String[] words = text.split(" ");

         for (int i = 0; i < words.length; i++) {
            String next = line.length() == 0 ? words[i] : line + " " + words[i];
            if (line.length() > 0 && Ui.width(mc(next, false), body) > maxW) {
               out.add(line.toString());
               if (out.size() == 1) {
                  StringBuilder rest = new StringBuilder();

                  for (int j = i; j < words.length; j++) {
                     rest.append(j == i ? "" : " ").append(words[j]);
                  }

                  out.add(rest.toString());
                  return out;
               }

               line = new StringBuilder(words[i]);
            } else {
               line = new StringBuilder(next);
            }
         }

         out.add(line.toString());
         return out;
      } else {
         return out;
      }
   }

   private static final class Entry {
      String title;
      String body;
      Icons.Type icon;
      int color;
      long duration;
      long start = -1L;
      float y = Float.NaN;
      List<String> lines;
      float linesFor = -1.0F;
      Boolean toggle;
      Module module;

      Entry(String title, String body, Icons.Type icon, int color, long duration) {
         this.title = title;
         this.body = body;
         this.icon = icon;
         this.color = color;
         this.duration = duration;
      }
   }
}
