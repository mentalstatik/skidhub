package com.nexonclient.gui;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.Module;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;

public final class HudEditor {
   public static final List<HudWidget> EXTRA = new ArrayList<>();
   private static HudWidget dragging;
   private static float offX;
   private static float offY;

   private HudEditor() {
   }

   private static List<HudWidget> widgets() {
      List<HudWidget> list = new ArrayList<>();
      if (NexonClient.moduleManager != null) {
         for (Module m : NexonClient.moduleManager.getModules()) {
            if (m instanceof HudWidget w) {
               list.add(w);
            }
         }
      }

      list.addAll(EXTRA);
      return list;
   }

   public static void init() {
      ScreenEvents.AFTER_INIT.register((client, screen, w, h) -> {
         if (screen instanceof ChatScreen) {
            ScreenMouseEvents.allowMouseClick(screen).register((s, click) -> {
               if (click.button() != 0) {
                  return true;
               } else {
                  HudWidget wdg = widgetAt(click.x(), click.y());
                  if (wdg == null) {
                     return true;
                  } else if (wdg.widgetClick(click.x(), click.y())) {
                     return false;
                  } else {
                     float[] b = wdg.widgetBounds();
                     dragging = wdg;
                     offX = (float)click.x() - b[0];
                     offY = (float)click.y() - b[1];
                     return false;
                  }
               }
            });
            ScreenMouseEvents.allowMouseDrag(screen).register((s, click, dx, dy) -> {
               if (dragging == null) {
                  return true;
               } else {
                  dragging.widgetMoveTo((float)click.x() - offX, (float)click.y() - offY, s.width, s.height);
                  return false;
               }
            });
            ScreenMouseEvents.allowMouseRelease(screen).register((s, click) -> {
               if (dragging == null) {
                  return true;
               } else {
                  dragging = null;
                  NexonClient.moduleManager.save();
                  return false;
               }
            });
            ScreenMouseEvents.allowMouseScroll(screen).register((s, mx, my, h2, v) -> {
               HudWidget wdg = widgetAt(mx, my);
               if (wdg != null && v != 0.0) {
                  wdg.widgetScale((float)Math.signum(v) * 0.05F);
                  NexonClient.moduleManager.save();
                  return false;
               } else {
                  return true;
               }
            });
            ScreenEvents.afterRender(screen).register((s, ctx, mx, my, delta) -> drawFrames(s, ctx, mx, my));
            ScreenEvents.remove(screen).register(s -> dragging = null);
         }
      });
   }

   private static HudWidget widgetAt(double x, double y) {
      if (NexonClient.moduleManager == null) {
         return null;
      } else {
         HudWidget found = null;

         for (HudWidget w : widgets()) {
            if (w.widgetVisible()) {
               float[] b = w.widgetBounds();
               if (x >= b[0] && x < b[0] + b[2] && y >= b[1] && y < b[1] + b[3]) {
                  found = w;
               }
            }
         }

         return found;
      }
   }

   private static void drawFrames(Screen s, DrawContext ctx, int mx, int my) {
      HudFrame.begin();
      HudWidget hover = dragging != null ? dragging : widgetAt(mx, my);

      for (HudWidget w : widgets()) {
         if (w.widgetVisible()) {
            float[] b = w.widgetBounds();
            if (!(b[2] <= 0.0F) && !(b[3] <= 0.0F)) {
               boolean active = w == hover;
               float a = HudStyle.anim("edit:" + w.widgetName(), active ? 1.0F : 0.0F, 14.0F);
               dashed(ctx, b[0] - 2.0F, b[1] - 2.0F, b[2] + 4.0F, b[3] + 4.0F, Ui.lerp(1627389951, Ui.ACCENT | 0xFF000000, a));
               if (active) {
                  String label = w.widgetName() + "  -  drag to move, scroll to resize";
                  float lw = Ui.width(Ui.t(label), 0.75F) + 10;
                  float ly = b[1] - 15.0F < 2.0F ? b[1] + b[3] + 4.0F : b[1] - 15.0F;
                  Ui.round(ctx, b[0] - 2.0F, ly, lw, 12.0F, 4.0F, -535686377);
                  Ui.text(ctx, Ui.t(label), b[0] + 3.0F, ly + 2.5F, 0.75F, -1447444);
               }
            }
         }
      }
   }

   private static void dashed(DrawContext ctx, float x, float y, float w, float h, int color) {
      float dash = 4.0F;
      float gap = 3.0F;

      for (float i = 0.0F; i < w; i += dash + gap) {
         Gfx.fill(ctx, x + i, y, Math.min(x + w, x + i + dash), y + 1.0F, color);
         Gfx.fill(ctx, x + i, y + h - 1.0F, Math.min(x + w, x + i + dash), y + h, color);
      }

      for (float i = 0.0F; i < h; i += dash + gap) {
         Gfx.fill(ctx, x, y + i, x + 1.0F, Math.min(y + h, y + i + dash), color);
         Gfx.fill(ctx, x + w - 1.0F, y + i, x + w, Math.min(y + h, y + i + dash), color);
      }
   }
}
