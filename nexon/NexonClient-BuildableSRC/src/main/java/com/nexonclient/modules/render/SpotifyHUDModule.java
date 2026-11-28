package com.nexonclient.modules.render;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.nexonclient.gui.Gfx;
import com.nexonclient.gui.Glass;
import com.nexonclient.gui.HudStyle;
import com.nexonclient.gui.HudWidget;
import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Ui;
import com.nexonclient.gui.UiSounds;
import com.nexonclient.media.MediaBridge;
import com.nexonclient.media.MediaLookup;
import com.nexonclient.media.SpotifyVolume;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.Colors;
import com.nexonclient.util.Keys;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class SpotifyHUDModule extends Module implements HudWidget {
   private static final boolean WINDOWS = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win");
   private static final Identifier COVER_ID = Identifier.of("nexonclient", "spotify_cover");
   private final SliderSetting scale = this.addSetting(new SliderSetting("Scale", 0.6F, 2.0F, 1.0F, 0.05F));
   private final SliderSetting xPercent = this.addSetting(new SliderSetting("X Position", 0.0F, 100.0F, 2.0F, 0.5F));
   private final SliderSetting yPercent = this.addSetting(new SliderSetting("Y Position", 0.0F, 100.0F, 78.0F, 0.5F));
   private final SliderSetting opacity = this.addSetting(new SliderSetting("Background opacity", 0.1F, 1.0F, 0.62F, 0.05F));
   private final BooleanSetting lyrics = this.addSetting(new BooleanSetting("Lyrics", true));
   private final BooleanSetting controls = this.addSetting(new BooleanSetting("Show controls", true));
   private final BooleanSetting volumeBar = this.addSetting(new BooleanSetting("Volume slider", false));
   private final BooleanSetting hideWhenPaused = this.addSetting(new BooleanSetting("Hide when paused", false));
   private final KeybindSetting playKey = this.addSetting(new KeybindSetting("Play / pause key", -1));
   private final KeybindSetting nextKey = this.addSetting(new KeybindSetting("Next song key", -1));
   private final KeybindSetting prevKey = this.addSetting(new KeybindSetting("Previous song key", -1));
   private static SpotifyHUDModule instance;
   private static boolean registered;
   private final Gson gson = new Gson();
   private final MediaBridge bridge = new MediaBridge();
   private volatile SpotifyHUDModule.State state = SpotifyHUDModule.State.EMPTY;
   private volatile long stateAt;
   private String coverKey = "";
   private NativeImageBackedTexture coverTexture;
   private boolean hasCover;
   private volatile byte[] pendingCoverBytes;
   private volatile boolean coverFromWindows;
   private String lastCoverError = "";
   private volatile List<SpotifyHUDModule.LyricLine> lyricLines = List.of();
   private volatile String lyricsKey = "";
   private final float[] bounds = new float[4];
   private final float[][] buttons = new float[3][];
   private final SpotifyVolume volume = new SpotifyVolume();
   private float[] volRect;
   private float volX;
   private float volW = 1.0F;
   private boolean volDragging;
   private float dragVol;
   private long volHoldUntil;
   private final boolean[] keyWas = new boolean[3];
   private static final Pattern LRC = Pattern.compile("\\[(\\d+):(\\d+)(?:[.:](\\d+))?\\](.*)");
   private static final String[] COMMANDS = new String[]{"prev", "toggle", "next"};

   public SpotifyHUDModule() {
      super("Spotify HUD", "RENDER", "Now playing with cover, controls, a volume bar and synced lyrics (Windows).");
      this.volumeBar.visibleWhen(this.controls::get);
      instance = this;
   }

   public static void init() {
      if (instance != null && !registered) {
         registered = true;
         HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, Identifier.of("nexonclient", "spotify_hud"), instance::render);
         ClientTickEvents.END_CLIENT_TICK.register(instance::tick);
         ClientLifecycleEvents.CLIENT_STOPPING.register(c -> instance.stopBridge());
         ScreenEvents.AFTER_INIT.register((client, screen, w, h) -> {
            if (screen instanceof ChatScreen) {
               ScreenMouseEvents.allowMouseDrag(screen).register((s, click, dx, dy) -> {
                  if (!instance.volDragging) {
                     return true;
                  } else {
                     instance.dragTo(click.x());
                     return false;
                  }
               });
               ScreenMouseEvents.allowMouseRelease(screen).register((s, click) -> {
                  if (!instance.volDragging) {
                     return true;
                  } else {
                     instance.dragTo(click.x());
                     instance.volDragging = false;
                     instance.volHoldUntil = System.currentTimeMillis() + 1500L;
                     return false;
                  }
               });
               ScreenEvents.remove(screen).register(s -> instance.volDragging = false);
            }
         });
      }
   }

   @Override
   protected void onDisable() {
      this.stopBridge();
   }

   private void tick(MinecraftClient mc) {
      if (this.isEnabled() && WINDOWS) {
         if (!this.bridge.isRunning()) {
            this.bridge.start(this::onBridgeLine);
         }

         if (this.controls.get() && this.volumeBar.get()) {
            this.volume.start();
         } else {
            this.volume.stop();
         }

         if (!(mc.currentScreen instanceof ChatScreen)) {
            this.volDragging = false;
         }

         if (mc.currentScreen == null) {
            this.checkKey(mc, 0, this.playKey, "toggle");
            this.checkKey(mc, 1, this.nextKey, "next");
            this.checkKey(mc, 2, this.prevKey, "prev");
         }

         byte[] cover = this.pendingCoverBytes;
         if (this.pendingCoverBytes != null) {
            this.pendingCoverBytes = null;
            this.loadCover(mc, cover);
         }
      } else {
         if (this.bridge.isRunning()) {
            this.stopBridge();
         }
      }
   }

   private void checkKey(MinecraftClient mc, int i, KeybindSetting key, String command) {
      int k = key.getValue();
      boolean down = k > 0 && Keys.isDown(mc.getWindow().getHandle(), k);
      if (down && !this.keyWas[i]) {
         this.send(command);
      }

      this.keyWas[i] = down;
   }

   private void onBridgeLine(String line) {
      try {
         JsonObject o = this.gson.fromJson(line, JsonObject.class);
         if (!o.has("available") || !o.get("available").getAsBoolean()) {
            this.state = SpotifyHUDModule.State.EMPTY;
            return;
         }

         SpotifyHUDModule.State s;
         this.state = s = new SpotifyHUDModule.State(
            true,
            str(o, "title"),
            str(o, "artist"),
            str(o, "album"),
            o.has("playing") && o.get("playing").getAsBoolean(),
            o.has("position") ? o.get("position").getAsLong() : 0L,
            o.has("duration") ? o.get("duration").getAsLong() : 0L,
            ""
         );
         this.stateAt = System.currentTimeMillis();
         String key = s.title() + "|" + s.artist();
         if (!key.equals(this.lyricsKey)) {
            this.lyricsKey = key;
            this.lyricLines = List.of();
            this.hasCover = false;
            this.coverFromWindows = false;
            this.fetchLyrics(s, key);
            CompletableFuture.delayedExecutor(2L, TimeUnit.SECONDS).execute(() -> {
               if (key.equals(this.lyricsKey) && !this.coverFromWindows) {
                  this.fetchCoverOnline(s, key);
               }
            });
         }

         String data;
         if (!(data = str(o, "coverData")).isEmpty()) {
            try {
               this.pendingCoverBytes = Base64.getDecoder().decode(data);
               this.coverFromWindows = true;
            } catch (IllegalArgumentException var8) {
            }
         }

         String err;
         if (!(err = str(o, "coverError")).isEmpty() && !err.equals(this.lastCoverError)) {
            this.lastCoverError = err;
            System.out.println("[Nexon Client] Spotify HUD cover: " + err);
         }
      } catch (RuntimeException var9) {
      }
   }

   private static String str(JsonObject o, String k) {
      return o.has(k) && !o.get(k).isJsonNull() ? o.get(k).getAsString() : "";
   }

   private void send(String command) {
      this.bridge.send(command);
   }

   private void stopBridge() {
      this.bridge.stop();
      this.volume.stop();
      this.volDragging = false;
      this.state = SpotifyHUDModule.State.EMPTY;
   }

   private void loadCover(MinecraftClient mc, byte[] data) {
      try {
         BufferedImage img = ImageIO.read(new ByteArrayInputStream(data));
         if (img == null) {
            System.out.println("[Nexon Client] Spotify HUD cover is not a readable image");
            return;
         }

         int iw = img.getWidth();
         int ih = img.getHeight();
         NativeImage image = new NativeImage(iw, ih, false);
         float r = Math.min(iw, ih) * 0.12F;

         for (int y = 0; y < ih; y++) {
            for (int x = 0; x < iw; x++) {
               float cx = Math.max(r - x - 0.5F, Math.max(0.0F, x + 0.5F - (iw - r)));
               float cy = Math.max(r - y - 0.5F, Math.max(0.0F, y + 0.5F - (ih - r)));
               float a = 1.0F;
               if (cx > 0.0F && cy > 0.0F) {
                  a = Math.max(0.0F, Math.min(1.0F, r - (float)Math.sqrt(cx * cx + cy * cy) + 0.5F));
               }

               image.setColorArgb(x, y, Math.round(a * 255.0F) << 24 | img.getRGB(x, y) & 16777215);
            }
         }

         if (this.coverTexture != null) {
            this.coverTexture.close();
         }

         this.coverTexture = new NativeImageBackedTexture(() -> "nexonclient_spotify_cover", image);
         mc.getTextureManager().registerTexture(COVER_ID, this.coverTexture);
         this.hasCover = true;
      } catch (Exception var13) {
         this.hasCover = false;
         System.out.println("[Nexon Client] Spotify HUD could not read cover image: " + var13);
      }
   }

   private void fetchCoverOnline(SpotifyHUDModule.State s, String key) {
      MediaLookup.cover(s.title(), s.artist()).thenAccept(bytes -> {
         if (bytes != null && key.equals(this.lyricsKey) && !this.coverFromWindows) {
            this.pendingCoverBytes = bytes;
         }
      });
   }

   private void fetchLyrics(SpotifyHUDModule.State s, String key) {
      if (!s.title().isBlank()) {
         MediaLookup.syncedLyrics(s.title(), s.artist(), s.album(), s.duration()).thenAccept(synced -> {
            if (key.equals(this.lyricsKey) && !synced.isEmpty()) {
               ArrayList<SpotifyHUDModule.LyricLine> lines = new ArrayList<>();

               for (String raw : synced.split("\n")) {
                  Matcher m = LRC.matcher(raw.trim());
                  if (m.matches()) {
                     long ms = Long.parseLong(m.group(1)) * 60000L + Long.parseLong(m.group(2)) * 1000L;
                     if (m.group(3) != null) {
                        String frac = (m.group(3) + "00").substring(0, 3);
                        ms += Long.parseLong(frac);
                     }

                     lines.add(new SpotifyHUDModule.LyricLine(ms, m.group(4).trim()));
                  }
               }

               if (key.equals(this.lyricsKey)) {
                  this.lyricLines = lines;
               }
            }
         });
      }
   }

   private long livePosition(SpotifyHUDModule.State s) {
      long pos = s.position();
      if (s.playing()) {
         pos += System.currentTimeMillis() - this.stateAt;
      }

      return s.duration() > 0L ? Math.min(pos, s.duration()) : pos;
   }

   private void render(DrawContext ctx, RenderTickCounter tickCounter) {
      this.bounds[2] = 0.0F;
      this.volRect = null;
      if (this.isEnabled()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null && !mc.options.hudHidden) {
            HudStyle.frame();
            SpotifyHUDModule.State s = this.state;
            float shown = HudStyle.anim("sp:shown", !s.available() && WINDOWS || this.hideWhenPaused.get() && !s.playing() ? 0.0F : 1.0F, 8.0F);
            if (!(shown < 0.01F)) {
               float sc = this.scale.getFloat();
               float w = 152.0F * sc;
               float pad = 7.0F * sc;
               float art = 34.0F * sc;
               float rowH = 11.0F * sc;
               float lh = 9.5F * sc;
               List<SpotifyHUDModule.LyricLine> lines = this.lyricLines;
               boolean showLyrics = this.lyrics.get() && !lines.isEmpty();
               boolean vol = this.controls.get() && this.volumeBar.get();
               float lyricH = HudStyle.anim("sp:lyricH", showLyrics ? lh * 3.0F + 3.0F * sc : 0.0F, 10.0F);
               float volH = vol ? 9.0F * sc : 0.0F;
               float h = pad + art + 5.0F * sc + (this.controls.get() ? rowH : 0.0F) + volH + lyricH + pad - 1.0F * sc;
               float sw = ctx.getScaledWindowWidth();
               float sh = ctx.getScaledWindowHeight();
               float x = HudStyle.clamp(this.xPercent.getFloat() / 100.0F * (sw - w), w, sw);
               float y = HudStyle.clamp(this.yPercent.getFloat() / 100.0F * (sh - h), h, sh);
               this.bounds[0] = x;
               this.bounds[1] = y;
               this.bounds[2] = w;
               this.bounds[3] = h;
               float prevAlpha = Gfx.alpha;
               Gfx.alpha = prevAlpha * shown;

               try {
                  Glass.frosted(ctx, x, y, w, h, 9.0F * sc, this.opacity.getFloat(), true);
                  float ax = x + pad;
                  float ay = y + pad;
                  if (this.hasCover && this.coverTexture != null) {
                     int ix = Math.round(ax);
                     int iy = Math.round(ay);
                     int is = Math.round(art);
                     ctx.drawTexture(RenderPipelines.GUI_TEXTURED, COVER_ID, ix, iy, 0.0F, 0.0F, is, is, is, is, Colors.withAlpha(-1, Gfx.alpha));
                  } else {
                     Ui.round(ctx, ax, ay, art, art, 4.0F * sc, -14539476);
                     Icons.draw(ctx, Icons.Type.MUSIC, ax + art * 0.3F, ay + art * 0.3F, art * 0.4F, -7630951);
                  }

                  float tx = ax + art + 7.0F * sc;
                  float tw = x + w - pad - tx;
                  float small = px(0.62F * sc);
                  float big = px(0.92F * sc);
                  if (WINDOWS) {
                     Ui.text(ctx, mc("now playing", false), tx, ay + 3.5F * sc, small, -6446936);
                     String title = s.title().isEmpty() ? "Nothing playing" : s.title();
                     this.marquee(ctx, mc(title, true), title, tx, ay + 11.5F * sc, tw, big, -1, "sp:t");
                     Ui.text(ctx, fitMc(s.artist(), false, tw, small), tx, ay + 22.5F * sc, small, -6446936);
                     long pos = this.livePosition(s);
                     float ry = ay + art + 5.0F * sc;

                     for (int i = 0; i < this.buttons.length; i++) {
                        this.buttons[i] = null;
                     }

                     if (this.controls.get()) {
                        Text cur = mc(time(pos), false);
                        Text left = mc("-" + time(Math.max(0L, s.duration() - pos)), false);
                        float ty = ry + (rowH - 7.0F * small) / 2.0F;
                        Ui.text(ctx, cur, x + pad, ty, small, -4736319);
                        Ui.text(ctx, left, x + w - pad - Ui.width(left, small), ty, small, -4736319);
                        float bw = 16.0F * sc;
                        float gap = 3.5F * sc;
                        float bx = x + (w - bw * 3.0F - gap * 2.0F) / 2.0F;
                        this.button(ctx, 0, Icons.Type.SKIP_PREV, bx, ry, bw, rowH, sc);
                        this.button(ctx, 1, s.playing() ? Icons.Type.PAUSE : Icons.Type.PLAY, bx + bw + gap, ry, bw, rowH, sc);
                        this.button(ctx, 2, Icons.Type.SKIP_NEXT, bx + (bw + gap) * 2.0F, ry, bw, rowH, sc);
                        ry += rowH;
                        if (vol) {
                           this.drawVolume(ctx, x + pad + 2.0F * sc, ry + 4.0F * sc, w - pad * 2.0F - 4.0F * sc, sc);
                           ry += volH;
                        }
                     }

                     if (!(lyricH > 1.0F)) {
                        return;
                     }

                     float top = ry + 3.0F * sc;
                     ctx.enableScissor((int)x, (int)Math.floor(top), (int)Math.ceil(x + w), (int)Math.ceil(Math.min(y + h - 2.0F * sc, top + lyricH)));
                     int idx = -1;
                     int i = 0;

                     while (i < lines.size() && lines.get(i).time() <= pos + 200L) {
                        idx = i++;
                     }

                     float slide = HudStyle.anim("sp:lyricIdx", idx, 10.0F);
                     float ls = px(0.66F * sc);

                     for (int ix = Math.max(-1, idx - 1); ix <= Math.min(lines.size() - 1, idx + 3); ix++) {
                        float off = ix - slide;
                        if (!(off < -1.0F) && !(off > 3.0F)) {
                           float a = off < 0.0F ? 1.0F + off : (off <= 1.0F ? 1.0F - 0.55F * off : Math.max(0.0F, 0.45F - 0.2F * (off - 1.0F)));
                           String text = ix < 0 ? "• • •" : (lines.get(ix).text().isEmpty() ? "♪" : lines.get(ix).text());
                           int col = Colors.withAlpha(ix < 0 ? -6446936 : -1, a);
                           Ui.text(ctx, fitMc(text, false, w - pad * 2.0F, ls), x + pad, top + (lh - 7.0F * ls) / 2.0F + off * lh, ls, col);
                        }
                     }

                     ctx.disableScissor();
                     return;
                  }

                  Ui.text(ctx, mc("Spotify HUD", true), tx, ay + 6.0F * sc, big, -1);
                  Ui.text(ctx, mc("Windows only", false), tx, ay + 17.0F * sc, small, -6446936);
               } finally {
                  Gfx.alpha = prevAlpha;
               }
            }
         }
      }
   }

   private static Text mc(String s, boolean bold) {
      return Text.literal(s);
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

   private void button(DrawContext ctx, int i, Icons.Type icon, float x, float y, float w, float h, float sc) {
      MinecraftClient mc = MinecraftClient.getInstance();
      boolean chat = mc.currentScreen instanceof ChatScreen;
      double mx = mc.mouse.getX() * ctx.getScaledWindowWidth() / Math.max(1, mc.getWindow().getWidth());
      double my = mc.mouse.getY() * ctx.getScaledWindowHeight() / Math.max(1, mc.getWindow().getHeight());
      boolean hover = chat && mx >= x && mx < x + w && my >= y && my < y + h;
      float hv = HudStyle.anim("sp:btn" + i, hover ? 1.0F : 0.0F, 16.0F);
      float r = 3.0F * sc;
      Ui.round(ctx, x, y, w, h, r, Colors.withAlpha(16777215, 0.075F + 0.07F * hv));
      Ui.outline(ctx, x, y, w, h, r, Colors.withAlpha(16777215, 0.07F + 0.1F * hv));
      float is = 5.0F * sc;
      Icons.draw(ctx, icon, x + (w - is) / 2.0F, y + (h - is) / 2.0F, is, Ui.lerp(-1644566, -1, hv));
      this.buttons[i] = new float[]{x, y, w, h};
   }

   private void drawVolume(DrawContext ctx, float x, float y, float w, float sc) {
      MinecraftClient mc = MinecraftClient.getInstance();
      boolean chat = mc.currentScreen instanceof ChatScreen;
      double mx = mc.mouse.getX() * ctx.getScaledWindowWidth() / Math.max(1, mc.getWindow().getWidth());
      double my = mc.mouse.getY() * ctx.getScaledWindowHeight() / Math.max(1, mc.getWindow().getHeight());
      float th = 3.0F * sc;
      this.volX = x;
      this.volW = Math.max(1.0F, w);
      boolean ok = this.volume.available();
      if (!ok) {
         Ui.round(ctx, x, y, w, th, th / 2.0F, 553648127);
         boolean hover = chat && mx >= x && mx < x + w && my >= y - 5.0F * sc && my < y + 8.0F * sc;
         if (hover) {
            Ui.tooltip(ctx, "Play something in Spotify first", (float)mx + 8.0F, (float)my + 10.0F);
         }
      } else {
         boolean hover = chat && mx >= x - 3.0F * sc && mx < x + w + 3.0F * sc && my >= y - 5.0F * sc && my < y + 8.0F * sc;
         float hv = HudStyle.anim("sp:volHover", !hover && !this.volDragging ? 0.0F : 1.0F, 16.0F);
         float v = !this.volDragging && System.currentTimeMillis() >= this.volHoldUntil ? this.volume.level() : this.dragVol;
         float shown = HudStyle.anim("sp:vol", v, 18.0F);
         Ui.round(ctx, x, y, w, th, th / 2.0F, 1090519039);
         if (shown > 0.005F) {
            Ui.round(ctx, x, y, Math.max(th, w * shown), th, th / 2.0F, Ui.lerp(-1447444, Ui.ACCENT | 0xFF000000, hv));
         }

         if (hv > 0.01F) {
            float kx = x + w * shown;
            float ky = y + th / 2.0F;
            Gfx.circle(ctx, kx, ky + 0.5F, (2.4F + 1.4F * hv) * sc, Colors.withAlpha(0, 0.25F * hv));
            Gfx.circle(ctx, kx, ky, (2.2F + 1.4F * hv) * sc, Colors.withAlpha(-1, hv));
         }

         if (this.volDragging) {
            MutableText pct = Ui.bold(Math.round(v * 100.0F) + "%");
            float ps = 0.62F * sc;
            float pw = Ui.width(pct, ps) + 6.0F * sc;
            float ph = 9.0F * sc;
            float px = Math.max(x - 2.0F * sc, Math.min(x + w - pw + 2.0F * sc, x + w * shown - pw / 2.0F));
            Ui.round(ctx, px, y - ph - 3.0F * sc, pw, ph, ph / 2.0F, -434496736);
            Ui.text(ctx, pct, px + 3.0F * sc, y - ph - 3.0F * sc + (ph - 8.0F * ps) / 2.0F, ps, -1);
         }

         this.volRect = new float[]{x - 3.0F * sc, y - 5.0F * sc, w + 6.0F * sc, 13.0F * sc};
      }
   }

   private void dragTo(double mouseX) {
      this.dragVol = Math.max(0.0F, Math.min(1.0F, (float)((mouseX - this.volX) / this.volW)));
      this.volume.set(this.dragVol);
   }

   @Override
   public boolean widgetClick(double x, double y) {
      float[] v = this.volRect;
      if (v != null && x >= v[0] && x < v[0] + v[2] && y >= v[1] && y < v[1] + v[3]) {
         this.volDragging = true;
         this.dragTo(x);
         return true;
      } else {
         for (int i = 0; i < this.buttons.length; i++) {
            float[] b = this.buttons[i];
            if (b != null && x >= b[0] && x < b[0] + b[2] && y >= b[1] && y < b[1] + b[3]) {
               this.send(COMMANDS[i]);
               UiSounds.click();
               return true;
            }
         }

         return false;
      }
   }

   private void marquee(DrawContext ctx, Text t, String raw, float x, float y, float w, float sc, int color, String key) {
      float tw = Ui.width(t, sc);
      if (tw <= w) {
         Ui.text(ctx, t, x, y, sc, color);
      } else {
         double over = tw - w;
         double period = 2.5 + over / 18.0;
         double phase = System.currentTimeMillis() / 1000.0 % (period * 2.0) / period;
         double k = phase < 1.0 ? phase : 2.0 - phase;
         k = Math.max(0.0, Math.min(1.0, (k - 0.15) / 0.7));
         ctx.enableScissor((int)x, (int)(y - 2.0F), (int)Math.ceil(x + w), (int)Math.ceil(y + 10.0F * sc));
         Ui.text(ctx, t, (float)(x - over * k), y, sc, color);
         ctx.disableScissor();
      }
   }

   private static String time(long ms) {
      long s = Math.max(0L, ms / 1000L);
      return s / 60L + ":" + String.format("%02d", s % 60L);
   }

   @Override
   public String widgetName() {
      return "Spotify";
   }

   @Override
   public boolean widgetVisible() {
      return this.isEnabled() && this.bounds[2] > 0.0F;
   }

   @Override
   public float[] widgetBounds() {
      return this.bounds;
   }

   @Override
   public void widgetMoveTo(float x, float y, float sw, float sh) {
      this.xPercent.setValue(Math.max(0.0F, Math.min(100.0F, x / Math.max(1.0F, sw - this.bounds[2]) * 100.0F)));
      this.yPercent.setValue(Math.max(0.0F, Math.min(100.0F, y / Math.max(1.0F, sh - this.bounds[3]) * 100.0F)));
   }

   @Override
   public void widgetScale(float amount) {
      this.scale.setValue(Math.round((this.scale.getFloat() + amount) * 100.0F) / 100.0F);
   }

   private record LyricLine(long time, String text) {
   }

   private record State(boolean available, String title, String artist, String album, boolean playing, long position, long duration, String cover) {
      static final SpotifyHUDModule.State EMPTY = new SpotifyHUDModule.State(false, "", "", "", false, 0L, 0L, "");
   }
}
