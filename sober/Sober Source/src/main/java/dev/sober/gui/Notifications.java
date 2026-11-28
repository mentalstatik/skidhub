package dev.sober.gui;

import dev.sober.SoberClient;
import dev.sober.modules.Hud;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.text.OrderedText;

public final class Notifications {
   private static final int WIDTH = 220;
   private static final int MAX_VISIBLE = 4;
   private static final float ENTER = 0.45F;
   private static final float EXIT = 0.45F;
   private static final List<Notifications.Entry> ENTRIES = new ArrayList<>();
   private static long lastSound;
   private static long lastFrame = System.nanoTime();

   private Notifications() {
   }

   public static void push(String title, String message, Notifications.Type type) {
      MinecraftClient mc = MinecraftClient.getInstance();
      mc.execute(() -> {
         Hud hud = SoberClient.MODULES.get(Hud.class);
         float duration = hud != null ? hud.notificationTime.get().intValue() / 10.0F : 4.5F;

         for (Notifications.Entry entry : ENTRIES) {
            if (entry.title.equals(title) && entry.message.equals(message) && entry.age < duration - 0.45F) {
               entry.age = Math.min(entry.age, 0.45F);
               entry.count++;
               return;
            }
         }

         ENTRIES.add(0, new Notifications.Entry(title, message, type, duration));
         if (ENTRIES.size() > 12) {
            ENTRIES.remove(ENTRIES.size() - 1);
         }

         long now = System.currentTimeMillis();
         boolean quiet = now - lastSound < 350L || UiSounds.playedWithin(400L);
         if (hud != null && hud.notificationSound.get() && mc.getSoundManager() != null && !quiet) {
            lastSound = now;
            Hud.SoundType sound = hud.soundType.get();
            float volume = hud.notificationVolume.get().intValue() / 100.0F * sound.volume;

            float shift = switch (type) {
               case INFO, SUCCESS -> 1.0F;
               case WARNING -> 0.9F;
               case ERROR -> 0.8F;
            };
            mc.getSoundManager().play(PositionedSoundInstance.master(sound.event(), sound.pitch * shift, volume));
         }
      });
   }

   private static float easeOutCubic(float t) {
      float f = 1.0F - t;
      return 1.0F - f * f * f;
   }

   private static float easeInCubic(float t) {
      return t * t * t;
   }

   private static int withAlpha(int color, float alpha) {
      int a = Math.round((color >>> 24) * Math.max(0.0F, Math.min(1.0F, alpha)));
      return a << 24 | color & 16777215;
   }

   public static void render(DrawContext context) {
      render(context, false);
   }

   public static void render(DrawContext context, boolean bottomRight) {
      long now = System.nanoTime();
      float delta = Math.min(0.05F, (float)(now - lastFrame) / 1.0E9F);
      lastFrame = now;
      if (!ENTRIES.isEmpty()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         TextRenderer font = mc.textRenderer;
         float scale = HudRenderer.uiScale(context);
         int screenWidth = Math.round(context.getScaledWindowWidth() / scale);
         int screenHeight = Math.round(context.getScaledWindowHeight() / scale);
         context.getMatrices().pushMatrix();
         context.getMatrices().scale(scale, scale);
         float y = bottomRight ? 6.0F : HudRenderer.topClearance((screenWidth - 220) / 2, (screenWidth + 220) / 2);
         int shown = 0;
         Iterator<Notifications.Entry> it = ENTRIES.iterator();

         while (it.hasNext()) {
            Notifications.Entry entry = it.next();
            entry.age += delta;
            if (entry.age >= entry.duration) {
               it.remove();
            } else if (shown < 4) {
               shown++;
               float in = easeOutCubic(Math.min(1.0F, entry.age / 0.45F));
               float out = easeInCubic(Math.max(0.0F, (entry.age - (entry.duration - 0.45F)) / 0.45F));
               float visible = in * (1.0F - out);
               List<OrderedText> lines = font.wrapLines(Theme.text(entry.message), 178);
               if (lines.size() > 3) {
                  lines = lines.subList(0, 3);
               }

               int height = 22 + lines.size() * 10;
               entry.shownY = entry.shownY + (y - entry.shownY) * (1.0F - (float)Math.exp(-14.0F * delta));
               if (entry.age < 0.05F) {
                  entry.shownY = y;
               }

               int x = bottomRight ? screenWidth - 220 - 6 : (screenWidth - 220) / 2;
               float top = bottomRight
                  ? screenHeight - entry.shownY - height + (1.0F - in) * 14.0F + out * 10.0F
                  : entry.shownY - (1.0F - in) * 14.0F - out * 10.0F;
               context.getMatrices().pushMatrix();
               context.getMatrices().translate(0.0F, top);
               int iy = 0;
               int barColor = entry.type == Notifications.Type.INFO ? 16053493 : entry.type.color;
               if (Theme.liquidGlass()) {
                  HudRenderer.glass(context, x, iy, 220, height, 12, visible);
               } else {
                  Smooth.rect(context, x, iy + 2, 220, height, 4, withAlpha(855638016, visible));
                  Smooth.rect(context, x, iy, 220, height, 3, withAlpha(HudPalette.card(), visible));
                  Smooth.outline(context, x, iy, 220, height, 3, withAlpha(-13750733, visible));
               }

               Smooth.rect(context, x + 1, iy + 4, 2, height - 8, 1, withAlpha(0xFF000000 | barColor, visible));
               float logoHeight = Math.min(height - 10.0F, 21.0F / HudRenderer.logoWidth(1.0F));
               HudRenderer.logo(
                  context, x + 17.0F - HudRenderer.logoWidth(logoHeight) / 2.0F, iy + (height - logoHeight) / 2.0F, logoHeight, withAlpha(-1, visible)
               );
               HudRenderer.label(context, entry.title.toUpperCase(Locale.ROOT), x + 33, iy + 5.6F, withAlpha(-2565922, visible));
               if (entry.count > 1) {
                  String count = "x" + entry.count;
                  HudRenderer.label(context, count, x + 220 - 9 - HudRenderer.labelWidth(count), iy + 5.6F, withAlpha(-5329226, visible));
               }

               int ly = iy + 19;

               for (OrderedText line : lines) {
                  context.drawText(font, line, x + 33, ly, withAlpha(-723723, visible), false);
                  ly += 10;
               }

               float remaining = 1.0F - Math.min(1.0F, entry.age / entry.duration);
               int barWidth = Math.round(204.0F * remaining);
               context.fill(x + 8, iy + height - 3, x + 220 - 8, iy + height - 2, withAlpha(653587701, visible));
               if (barWidth > 0) {
                  context.fill(x + 8, iy + height - 3, x + 8 + barWidth, iy + height - 2, withAlpha(0xFF000000 | barColor, visible));
               }

               context.getMatrices().popMatrix();
               y += (height + 5) * visible;
            }
         }

         context.getMatrices().popMatrix();
      }
   }

   private static final class Entry {
      final String title;
      final String message;
      final Notifications.Type type;
      final float duration;
      float age;
      float shownY = 6.0F;
      int count = 1;

      Entry(String title, String message, Notifications.Type type, float duration) {
         this.title = title;
         this.message = message;
         this.type = type;
         this.duration = duration;
      }
   }

   public enum Type {
      INFO(0),
      SUCCESS(-11746422),
      WARNING(-1525686),
      ERROR(-2075307);

      final int color;

      Type(int color) {
         this.color = color;
      }
   }
}
