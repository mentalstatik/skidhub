package com.nexonclient.gui;

import com.nexonclient.ModuleManager;
import com.nexonclient.NexonClient;
import com.nexonclient.keybinds.KeybindHandler;
import com.nexonclient.modules.BlockListSetting;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ButtonSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.IconListSetting;
import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.Setting;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.modules.StringSetting;
import com.nexonclient.modules.combat.KeyPearlModule;
import com.nexonclient.modules.combat.LungeMacroModule;
import com.nexonclient.modules.combat.PearlCatchModule;
import com.nexonclient.modules.misc.KeyCommandModule;
import com.nexonclient.modules.misc.SilentHomeSetModule;
import com.nexonclient.modules.render.HudModule;
import com.nexonclient.social.ConfigShare;
import com.nexonclient.social.ShareActions;
import com.nexonclient.util.Colors;
import com.nexonclient.util.Keys;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.Window;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;
import org.lwjgl.glfw.GLFW;

public class NexonClientScreen extends NexonScreen {
   private static final String[] ORDER = new String[]{"COMBAT", "DONUT", "VISUALS", "RENDER", "MISC", "AC OFF"};
   private static final float HEAD = 13.5F;
   private static final float ROW = 9.5F;
   private static final float GAP = 1.0F;
   private static final float TOP = 25.0F;
   private static final float R_PANEL = 6.5F;
   private static final float R_ROW = 3.0F;
   private static final float R_WELL = 3.5F;
   private static final float R_BTN = 3.5F;
   private static final float H_SWITCH = 8.0F;
   private static final float H_SLIDER = 12.5F;
   private static final float H_FIELD = 9.5F;
   private static final float H_BUTTON = 9.5F;
   private static final float H_CHIP = 7.0F;
   private static final float ITEM_GAP = 1.5F;
   private static final String P_SETTINGS = "Settings";
   private static final String P_CONFIGS = "Configs";
   private static final String P_THEMES = "Themes";
   private static final String P_HUD = "HUD";
   private final TextField search = new TextField(32);
   private final TextField settingField = new TextField(64);
   private final TextField profileName = new TextField(32).filter(c -> Character.isLetterOrDigit(c) || c == 32 || c == 45 || c == 95);
   private final TextField shareCode = new TextField(5).filter(c -> c >= 48 && c <= 57);
   private List<ModuleManager.Profile> profiles = List.of();
   private String pendingDelete;
   private long pendingDeleteUntil;
   private Module bindingModule;
   private KeybindSetting bindingSetting;
   private boolean bindingMenuKey;
   private boolean justBound;
   private StringSetting editingSetting;
   private Object dragKey;
   private DoubleConsumer dragTo;
   private Runnable dragEnd;
   private String toast;
   private boolean toastError;
   private long toastAt;
   private String tooltip;
   private float tooltipX;
   private float tooltipY;
   private String shownTooltip;
   private float tooltipAnim;
   private String press;
   private float pressX;
   private float pressY;
   private float startX;
   private float startY;
   private boolean dragging;
   private final Map<String, float[]> rects = new HashMap<>();
   private final long openedAt = System.nanoTime();
   private String page;
   private String shownPage;
   private float popScroll;
   private float[] popRect;
   private final Map<String, float[]> dockButtons = new HashMap<>();
   private Module hoverModule;
   private Module topResult;
   private int resultCount;
   private final Map<String, Long> shineAt = new HashMap<>();
   private final Map<String, String> lastCount = new HashMap<>();
   private final Map<String, Long> countChangedAt = new HashMap<>();
   private final Map<Object, float[]> springs = new HashMap<>();
   private long allOffArmedUntil;
   private int panelIndex;
   private Float pendingMenuScale;
   private static final float PW = 300.0F;
   private static final float PH = 196.0F;
   private static final float PL = 166.0F;
   private final TextField pageSearch = new TextField(32);
   private final TextField postName = new TextField(40);
   private int cfgTab;
   private int cfgSort;
   private String cfgSel;
   private boolean cfgNew;
   private List<ConfigShare.Community> community = List.of();
   private boolean communityLoading;
   private final Set<String> liked = loadLiked();
   private int setSection;
   private int hudPart;
   private UiSettings.Theme themeSel;
   private final Map<String, Float> pageScroll = new HashMap<>();
   private float[] listRect;
   private String listKey;
   private float listMax;
   private static final Map<Module, String[]> KEYS = new IdentityHashMap<>();
   private static final Map<String, Text> FITTED = new HashMap<>();

   public NexonClientScreen() {
      super(Text.literal("NexonClientCRACKEDBYM4"));
      if (NexonClient.moduleManager != null) {
         this.profiles = NexonClient.moduleManager.listProfiles();
      }
   }

   public static NexonClientScreen configs() {
      NexonClientScreen s = new NexonClientScreen();
      s.page = "Configs";
      return s;
   }

   @Override
   protected float uiScale() {
      Window w = MinecraftClient.getInstance().getWindow();
      float gs = (float)w.getFramebufferWidth() / Math.max(1, w.getScaledWidth());
      return Math.max(1.0F, 3.0F / Math.max(1.0F, gs)) * UiSettings.menuScale;
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      if (UiSettings.menuBlur && this.page == null && this.client != null && this.client.world != null) {
         try {
            this.applyBlur(context);
         } catch (RuntimeException var6) {
         }
      }

      super.renderBackground(context, mouseX, mouseY, deltaTicks);
   }

   @Override
   protected void renderScreen(DrawContext ctx, int mx, int my) {
      this.tooltip = null;
      this.hoverModule = null;
      float sw = this.width;
      float sh = this.height;
      this.rects.clear();
      String q = this.search.getText().trim().toLowerCase(Locale.ROOT);
      Map<String, List<Module>> cats = new LinkedHashMap<>();

      for (String c : ORDER) {
         cats.put(c, new ArrayList<>());
      }

      if (NexonClient.moduleManager != null) {
         for (Module m : NexonClient.moduleManager.getModules()) {
            if ((!m.isUnderMaintenance() || UiSettings.showLockedModules) && !(m instanceof HudModule)) {
               cats.computeIfAbsent(m.getCategory(), kx -> new ArrayList<>()).add(m);
            }
         }
      }

      List<String> keys = new ArrayList<>();
      Map<String, Float> heights = new HashMap<>();

      for (Entry<String, List<Module>> e : cats.entrySet()) {
         if (!e.getValue().isEmpty()) {
            keys.add(e.getKey());
            heights.put(e.getKey(), 13.5F + (MenuStyle.folded(e.getKey()) ? 0.0F : 4.0F + e.getValue().size() * 10.5F));
         }
      }

      this.topResult = null;
      this.resultCount = 0;
      int onCount = 0;
      int total = 0;

      for (String k : keys) {
         for (Module mxx : cats.get(k)) {
            total++;
            if (mxx.isEnabled()) {
               onCount++;
            }

            if (!q.isEmpty() && matches(mxx, q)) {
               this.resultCount++;
               if (this.topResult == null && !mxx.isUnderMaintenance()) {
                  this.topResult = mxx;
               }
            }
         }
      }

      int n = Math.max(1, keys.size());
      float pw = Math.max(74.0F, Math.min(92.0F, (sw - 16.0F - 5.0F * (n - 1)) / n));
      Map<String, float[]> spots = layout(keys, heights, pw, sw);

      for (String k : keys) {
         if (!MenuStyle.ORDER.contains(k)) {
            MenuStyle.ORDER.add(k);
         }
      }

      MenuStyle.ORDER.retainAll(keys);
      float t = (float)(System.nanoTime() - this.openedAt) / 1.0E9F;
      this.ambientGlow(ctx, sw, sh, t);
      this.searchIsland(ctx, sw, mx, my);
      this.statusCard(ctx, onCount, total, t);
      this.allOffButton(ctx, sw, mx, my, t);

      for (String kx : new ArrayList<>(MenuStyle.ORDER)) {
         float[] p = spots.get(kx);
         float x = Math.max(30.0F - pw, Math.min(sw - 30.0F, p[0]));
         float y = Math.max(0.0F, Math.min(sh - 13.5F, p[1]));
         List<Module> all = cats.get(kx);
         List<Module> shown = new ArrayList<>();
         int on = 0;

         for (Module mxx : all) {
            if (mxx.isEnabled()) {
               on++;
            }

            if (q.isEmpty() || matches(mxx, q)) {
               shown.add(mxx);
            }
         }

         if (q.isEmpty() || !shown.isEmpty()) {
            this.panelIndex = keys.indexOf(kx);
            float a = UiSettings.animations ? Ui.easeOut(Math.max(0.0F, Math.min(1.0F, (t - 0.035F * keys.indexOf(kx)) / 0.32F))) : 1.0F;
            Matrix3x2fStack mat = ctx.getMatrices();
            mat.pushMatrix();
            mat.translate(0.0F, (1.0F - a) * 8.0F);
            String count = on + "/" + all.size();
            boolean lit = on > 0;
            this.withAlpha(a, () -> this.modulePanel(ctx, kx, shown, count, lit, x, y, pw, mx, my));
            mat.popMatrix();
         }
      }

      if (this.page != null) {
         this.tooltip = null;
      }

      this.dock(ctx, sw, sh, mx, my, t);
      this.popover(ctx, sw, sh, mx, my);
      float[] pr = this.popRect;
      if (this.page != null && (pr == null || !Ui.inside(mx, my, pr[0], pr[1], pr[2], pr[3]))) {
         this.tooltip = null;
      }

      this.renderToast(ctx, sw, sh);
      this.renderTooltip(ctx);
   }

   private static Map<String, float[]> layout(List<String> keys, Map<String, Float> heights, float pw, float sw) {
      float gap = 5.0F;
      int cols = Math.max(1, Math.min(keys.size(), (int)((sw - 16.0F + gap) / (pw + gap))));
      float left = (sw - (cols * pw + (cols - 1) * gap)) / 2.0F;
      float[] bottom = new float[cols];
      Arrays.fill(bottom, 25.0F);
      Map<String, float[]> out = new HashMap<>();

      for (String k : keys) {
         float[] saved = MenuStyle.pos(k);
         if (saved != null) {
            out.put(k, saved);
         } else {
            int c = 0;

            for (int i = 1; i < cols; i++) {
               if (bottom[i] < bottom[c] - 0.5F) {
                  c = i;
               }
            }

            out.put(k, new float[]{left + c * (pw + gap), bottom[c]});
            bottom[c] += heights.get(k) + gap;
         }
      }

      return out;
   }

   private static boolean matches(Module m, String q) {
      if (m.getName().toLowerCase(Locale.ROOT).contains(q)) {
         return true;
      } else {
         String d = m.getDescription();
         return d != null && d.toLowerCase(Locale.ROOT).contains(q);
      }
   }

   private void ambientGlow(DrawContext ctx, float sw, float sh, float t) {
      if (UiSettings.ambientGlow) {
         int accent = accent();
         float in = UiSettings.animations ? Math.min(1.0F, t / 0.8F) : 1.0F;

         for (int i = 0; i < 3; i++) {
            double ph = t * (0.06 + 0.025 * i) + i * 2.1;
            float cx = sw * (0.5F + 0.36F * (float)Math.cos(ph));
            float cy = sh * (0.5F + 0.3F * (float)Math.sin(ph * 1.3 + i));
            int c = i == 1 ? Ui.lerp(accent, -1, 0.3F) : accent;
            Glass.glow(ctx, cx, cy, sw * 0.3F, sh * 0.36F, Colors.withAlpha(c, 0.07F * in));
         }
      }
   }

   private void statusCard(DrawContext ctx, int onCount, int total, float t) {
      MinecraftClient mc = MinecraftClient.getInstance();
      String name = mc.getSession() == null ? "" : mc.getSession().getUsername();
      int hour = LocalTime.now().getHour();
      String originalGreeting = (hour < 5 ? "CRACKEDBYM4" : (hour < 12 ? "CRACKEDBYM4" : (hour < 18 ? "CRACKEDBYM4" : "CRACKEDBYM4"))) + (name.isEmpty() ? "" : ", " + name);
      String hello = "CRACKEDBYM4";
      float a = UiSettings.animations ? Ui.easeOut(Math.max(0.0F, Math.min(1.0F, (t - 0.08F) / 0.35F))) : 1.0F;
      float h = 13.0F;
      float hs = sz(0.44F);
      float cs = sz(0.38F);
      Text ht = fit(hello, true, 110.0F, hs);
      Text ct = text(onCount + " on", false);
      float pillW = Ui.width(ct, cs) + 7.0F;
      float pillH = 7.5F;
      float w = 16.0F + Ui.width(ht, hs) + 5.0F + pillW + 3.5F;
      float x = 6.0F;
      float y = 6.0F - (1.0F - a) * 6.0F;
      int accent = accent();
      float lit = this.anim("gl:status:lit", onCount > 0 ? 1.0F : 0.0F, 8.0F);
      this.withAlpha(a, () -> {
         Glass.shadow(ctx, x, y, w, h, h / 2.0F, 1.0F);
         Ui.round(ctx, x, y, w, h, h / 2.0F, Colors.withAlpha(-16447992, 0.88F));
         Glass.sheen(ctx, x, y, w, h, h / 2.0F, 0.06F);
         Ui.outline(ctx, x, y, w, h, h / 2.0F, Colors.withAlpha(16777215, 0.08F));
         float head = 8.0F;
         float hx = x + 3.0F;
         float hy = y + (h - head) / 2.0F;
         Ui.round(ctx, hx - 0.75F, hy - 0.75F, head + 1.5F, head + 1.5F, 2.0F, Colors.withAlpha(accent, 0.45F));
         if (mc.player != null) {
            Matrix3x2fStack m = ctx.getMatrices();
            m.pushMatrix();
            m.translate(hx, hy);
            PlayerSkinDrawer.draw(ctx, mc.player.getSkin(), 0, 0, 8);
            m.popMatrix();
         } else {
            Icons.draw(ctx, Icons.Type.USER, hx + 1.75F, hy + 1.75F, 4.5F, Ui.lerp(accent, -1, 0.4F));
         }

         Ui.text(ctx, ht, x + 16.0F, mid(y, h, hs), hs, -1447444);
         float px = x + w - 3.5F - pillW;
         float py = y + (h - pillH) / 2.0F;
         Ui.round(ctx, px, py, pillW, pillH, pillH / 2.0F, Ui.lerp(Colors.withAlpha(16777215, 0.08F), Colors.withAlpha(accent, 0.3F), lit));
         Ui.text(ctx, ct, px + 3.5F, mid(py, pillH, cs), cs, Ui.lerp(-6644573, Ui.lerp(accent, -1, 0.5F), lit));
      });
      this.quietHit(null, x, y, w, h, (b, px, py) -> {});
   }

   private static boolean staysOn(Module m) {
      return m instanceof HudModule
         || m instanceof KeyCommandModule
         || m instanceof SilentHomeSetModule
         || m instanceof KeyPearlModule
         || m instanceof PearlCatchModule
         || m instanceof LungeMacroModule;
   }

   private void allOffButton(DrawContext ctx, float sw, int mx, int my, float t) {
      long now = System.currentTimeMillis();
      boolean armed = now < this.allOffArmedUntil;
      float a = UiSettings.animations ? Ui.easeOut(Math.max(0.0F, Math.min(1.0F, (t - 0.1F) / 0.35F))) : 1.0F;
      float h = 13.0F;
      float ts = sz(0.44F);
      float ic = 5.0F;
      Text label = text(armed ? "Click again" : "All off", false);
      float w = 6.0F + ic + 3.5F + Ui.width(label, ts) + 6.5F;
      float x = sw - 6.0F - w;
      float y = 6.0F - (1.0F - a) * 6.0F;
      boolean hov = Ui.inside(mx, my, x, y, w, h);
      float hv = this.anim("gl:alloff", hov ? 1.0F : 0.0F, 16.0F);
      float arm = this.anim("gl:alloff:arm", armed ? 1.0F : 0.0F, 14.0F);
      int red = -1743762;
      this.withAlpha(a, () -> {
         Glass.shadow(ctx, x, y, w, h, h / 2.0F, 1.0F);
         Ui.round(ctx, x, y, w, h, h / 2.0F, Ui.lerp(Colors.withAlpha(-16447992, 0.88F), Colors.withAlpha(red, 0.85F), arm));
         Glass.sheen(ctx, x, y, w, h, h / 2.0F, 0.06F);
         Ui.outline(ctx, x, y, w, h, h / 2.0F, Colors.withAlpha(16777215, 0.08F + 0.14F * hv));
         if (UiSettings.menuGlow && arm > 0.01F) {
            Glass.bloom(ctx, x, y, w, h, red, 0.2F * arm);
         }

         int c = Ui.lerp(Ui.lerp(-6644573, -30061, hv), -1, arm);
         Icons.draw(ctx, Icons.Type.POWER, x + 6.0F, y + (h - ic) / 2.0F, ic, c);
         Ui.text(ctx, label, x + 6.0F + ic + 3.5F, mid(y, h, ts), ts, c);
      });
      if (hov) {
         this.setTooltip(armed ? "Click again to turn every module off" : "Turn every module off", mx + 8.0F, my + 10.0F);
      }

      this.hit(null, x, y, w, h, (b, px, py) -> {
         if (System.currentTimeMillis() >= this.allOffArmedUntil) {
            this.allOffArmedUntil = System.currentTimeMillis() + 3000L;
         } else {
            this.allOffArmedUntil = 0L;
            int n = 0;
            boolean cards = UiSettings.toggleNotifications;
            UiSettings.toggleNotifications = false;

            try {
               if (NexonClient.moduleManager != null) {
                  for (Module m : NexonClient.moduleManager.getModules()) {
                     if (m.isEnabled() && !staysOn(m)) {
                        NexonClient.moduleManager.setEnabled(m, false);
                        n++;
                     }
                  }
               }
            } finally {
               UiSettings.toggleNotifications = cards;
            }

            UiSounds.toggle(false);
            this.toast(n == 0 ? "Nothing was on" : "Turned off " + n + (n == 1 ? " module" : " modules"), false);
         }
      });
   }

   private void searchIsland(DrawContext ctx, float sw, int mx, int my) {
      boolean focused = this.search.isFocused();
      boolean active = focused || !this.search.isEmpty();
      float grow = this.anim("gl:island", active ? 1.0F : 0.0F, 13.0F);
      float h = 13.0F;
      float w = 96.0F + 50.0F * grow;
      float x = (sw - w) / 2.0F;
      float y = 6.0F;
      boolean hovered = Ui.inside(mx, my, x, y, w, h);
      float hv = this.anim("gl:search", !hovered && !focused ? 0.0F : 1.0F, 16.0F);
      int accent = accent();
      Glass.shadow(ctx, x, y, w, h, h / 2.0F, 1.0F);
      Ui.round(ctx, x, y, w, h, h / 2.0F, Colors.withAlpha(-16447992, 0.88F));
      Glass.sheen(ctx, x, y, w, h, h / 2.0F, 0.06F);
      Ui.outline(ctx, x, y, w, h, h / 2.0F, Colors.withAlpha(16777215, 0.08F + 0.12F * hv));
      if (UiSettings.menuGlow && grow > 0.01F) {
         Glass.bloom(ctx, x, y, w, h, accent, 0.1F * grow);
      }

      Icons.draw(ctx, Icons.Type.SEARCH, x + 6.0F, y + (h - 5.0F) / 2.0F, 5.0F, Ui.lerp(-10131602, -1, hv));
      float fx = x + 14.0F;
      float countW = 0.0F;
      if (!this.search.isEmpty()) {
         float cs = sz(0.36F);
         Text ct = text(String.valueOf(this.resultCount), false);
         countW = Ui.width(ct, cs) + 6.0F;
         float px = x + w - 14.0F - countW;
         float ph = 7.0F;
         float py = y + (h - ph) / 2.0F;
         boolean none = this.resultCount == 0;
         Ui.round(ctx, px, py, countW, ph, ph / 2.0F, none ? Colors.withAlpha(-1743762, 0.25F) : Colors.withAlpha(accent, 0.25F));
         Ui.text(ctx, ct, px + 3.0F, mid(py, ph, cs), cs, none ? -25437 : Ui.lerp(accent, -1, 0.5F));
         countW += 2.0F;
      }

      textBox(ctx, fx, y, x + w - 14.0F - countW - fx, h, this.search.getText(), "Search modules", focused, sz(0.44F));
      if (!this.search.isEmpty()) {
         boolean ch = Ui.inside(mx, my, x + w - 13.0F, y, 13.0F, h);
         Icons.draw(ctx, Icons.Type.CLOSE, x + w - 10.0F, y + (h - 4.5F) / 2.0F, 4.5F, ch ? -1 : -10131602);
         this.quietHit(null, x + w - 13.0F, y, 13.0F, h, (b, pxx, pyx) -> {
            this.search.clear();
            this.search.setFocused(true);
         });
      }

      this.quietHit(null, x, y, w - (this.search.isEmpty() ? 0.0F : 13.0F), h, (b, pxx, pyx) -> this.search.setFocused(true));
   }

   private float[] frame(
      DrawContext ctx, String key, Icons.Type icon, String title, String count, boolean lit, float content, float x, float y, float w, int mx, int my
   ) {
      int accent = accent();
      float fold = this.anim("gl:fold:" + key, MenuStyle.folded(key) ? 0.0F : 1.0F, 14.0F);
      float maxBody = Math.max(24.0F, this.height - y - 13.5F - 30.0F);
      float bodyH = Math.min(content, maxBody) * fold;
      float total = 13.5F + bodyH;
      this.rects.put(key, new float[]{x, y, w, total});
      float litA = this.anim("gl:lit:" + key, lit ? 1.0F : 0.0F, 8.0F);
      Glass.panel(ctx, x, y, w, total, 6.5F, glassOpacity(), true);
      this.quietHit(null, x, y, w, total, (b, px, py) -> MenuStyle.toFront(key));
      boolean hHover = Ui.inside(mx, my, x, y, w, 13.5F);
      float hh = this.anim("gl:head:" + key, hHover ? 1.0F : 0.0F, 16.0F);
      float icx = x + 8.0F;
      float icy = y + 6.75F;
      if (UiSettings.menuGlow && litA > 0.01F) {
         Glass.glow(ctx, icx, icy, 7.5F, 7.5F, Colors.withAlpha(accent, 0.35F * litA));
      }

      Gfx.circle(ctx, icx, icy, 4.6F, Ui.lerp(Colors.withAlpha(16777215, 0.07F + 0.05F * hh), Colors.withAlpha(accent, 0.22F), litA));
      Icons.draw(ctx, icon, icx - 2.6F, icy - 2.6F, 5.2F, Ui.lerp(Ui.lerp(-6644573, -1, 0.4F + 0.6F * hh), Ui.lerp(accent, -1, 0.35F), litA));
      Icons.draw(ctx, Icons.Type.CHEVRON_DOWN, x + w - 9.0F, y + 4.25F, 5.0F, -90.0F * (1.0F - fold), Ui.lerp(-10131602, -1447444, hh));
      float right = x + w - 11.0F;
      if (count != null) {
         String before = this.lastCount.put(key, count);
         long nowMs = System.currentTimeMillis();
         if (before != null && !before.equals(count)) {
            this.countChangedAt.put(key, nowMs);
         }

         long age = nowMs - this.countChangedAt.getOrDefault(key, 0L);
         float pop = UiSettings.animations && age < 450L ? 1.0F - (float)age / 450.0F : 0.0F;
         float hop = (float)Math.sin(pop * Math.PI) * 1.3F;
         float cs = sz(0.38F);
         Text c = text(count, false);
         float cw = Ui.width(c, cs) + 6.0F;
         float chh = 6.5F;
         float cx = right - cw;
         float cy = y + (13.5F - chh) / 2.0F - hop;
         if (UiSettings.menuGlow && pop > 0.01F) {
            Glass.bloom(ctx, cx, cy, cw, chh, accent, 0.3F * pop);
         }

         Ui.round(
            ctx,
            cx,
            cy,
            cw,
            chh,
            chh / 2.0F,
            Ui.lerp(Ui.lerp(Colors.withAlpha(16777215, 0.06F), Colors.withAlpha(accent, 0.22F), litA), Colors.withAlpha(accent, 0.55F), pop)
         );
         Ui.text(ctx, c, cx + 3.0F, mid(y, 13.5F, cs) - hop, cs, Ui.lerp(Ui.lerp(-10131602, Ui.lerp(accent, -1, 0.55F), litA), -1, pop));
         right = cx - 2.5F;
      }

      float ts = sz(0.62F);
      Ui.text(ctx, fit(title, true, right - x - 15.0F, ts), x + 15.0F, mid(y, 13.5F, ts), ts, -1);
      this.quietHit(null, x, y, w, 13.5F, (b, px, py) -> this.pressHeader(key, px, py, x, y));
      if (bodyH < 0.5F) {
         return null;
      } else {
         float by = y + 13.5F;
         Ui.hLine(ctx, x + 5.0F, x + w - 5.0F, by, Colors.withAlpha(16777215, 0.07F));
         float maxScroll = Math.max(0.0F, content - maxBody);
         float sc = Math.max(0.0F, Math.min(maxScroll, MenuStyle.SCROLL.getOrDefault(key, 0.0F)));
         MenuStyle.SCROLL.put(key, sc);
         float shown = this.anim("gl:scroll:" + key, sc, 18.0F);
         if (maxScroll > 0.0F && fold > 0.99F) {
            float thumb = Math.max(10.0F, bodyH * bodyH / content);
            float ty = by + 2.0F + (bodyH - 4.0F - thumb) * (shown / maxScroll);
            Ui.round(ctx, x + w - 2.2F, ty, 1.2F, thumb, 0.6F, Colors.withAlpha(16777215, 0.25F));
         }

         return new float[]{by + 0.5F, bodyH - 0.5F, shown};
      }
   }

   private void modulePanel(DrawContext ctx, String key, List<Module> mods, String count, boolean lit, float x, float y, float w, int mx, int my) {
      float[] open = new float[mods.size()];
      float content = 4.0F;

      for (int i = 0; i < mods.size(); i++) {
         Module m = mods.get(i);
         open[i] = this.anim(keys(m)[0], MenuStyle.OPEN.contains(m.getName()) ? 1.0F : 0.0F, 14.0F);
         content += 10.5F;
         if (open[i] > 0.0F && !m.isUnderMaintenance()) {
            content += moduleSettingsHeight(editableSettings(m)) * open[i];
         }
      }

      float[] body = this.frame(ctx, key, icon(key), title(key), count, lit, content, x, y, w, mx, my);
      if (body != null) {
         NexonScreen.Area clip = new NexonScreen.Area(x, body[0], w, body[1]);
         scissor(ctx, clip);
         float ry = body[0] + 2.0F - body[2];
         float t = (float)(System.nanoTime() - this.openedAt) / 1.0E9F;

         for (int ix = 0; ix < mods.size(); ix++) {
            float in = UiSettings.animations ? Ui.easeOut(Math.max(0.0F, Math.min(1.0F, (t - 0.08F - 0.035F * this.panelIndex - 0.018F * ix) / 0.28F))) : 1.0F;
            if (in >= 0.999F) {
               ry = this.moduleRow(ctx, mods.get(ix), open[ix], x + 3.0F, ry, w - 6.0F, clip, mx, my);
            } else {
               int idx = ix;
               float rowY = ry;
               float[] next = new float[]{ry};
               this.withAlpha(in, () -> next[0] = this.moduleRow(ctx, mods.get(idx), open[idx], x + 3.0F + (1.0F - in) * 6.0F, rowY, w - 6.0F, clip, mx, my));
               ry = next[0];
            }
         }

         if (body[2] > 0.5F) {
            edgeFade(ctx, x, body[0], w, true);
         }

         if (content - body[1] - body[2] > 1.0F) {
            edgeFade(ctx, x, body[0] + body[1], w, false);
         }

         ctx.disableScissor();
      }
   }

   private static void edgeFade(DrawContext ctx, float x, float edge, float w, boolean top) {
      int tint = Glass.tint();

      for (int i = 0; i < 6; i++) {
         float y = top ? edge + i : edge - i - 1.0F;
         Gfx.fill(ctx, x + 1.0F, y, x + w - 1.0F, y + 1.0F, Colors.withAlpha(tint, 0.5F * (1.0F - i / 6.0F)));
      }
   }

   private float moduleRow(DrawContext ctx, Module m, float openA, float x, float y, float w, NexonScreen.Area clip, int mx, int my) {
      int accent = accent();
      String id = m.getName();
      boolean locked = m.isUnderMaintenance();
      List<Setting<?>> settings = locked ? List.of() : editableSettings(m);
      boolean hovered = clip.contains(mx, my) && Ui.inside(mx, my, x, y, w, 9.5F);
      String[] ak = keys(m);
      float hv = this.anim(ak[1], hovered && !locked ? 1.0F : 0.0F, 18.0F);
      float on = this.anim(ak[2], m.isEnabled() ? 1.0F : 0.0F, 16.0F);
      if (hovered && !locked) {
         this.hoverModule = m;
      }

      if (y + 9.5F >= clip.y() && y <= clip.y() + clip.h()) {
         if (on > 0.01F) {
            Ui.round(ctx, x, y, w, 9.5F, 3.0F, Colors.withAlpha(accent, (0.11F + 0.04F * hv) * on));
         }

         if (hv > 0.01F) {
            Ui.round(ctx, x, y, w, 9.5F, 3.0F, Colors.withAlpha(16777215, 0.05F * hv));
         }

         if (on > 0.01F) {
            Ui.round(ctx, x + 1.0F, y + 2.5F, 1.2F, 4.5F, 0.6F, Colors.withAlpha(accent, on));
         }

         this.shine(ctx, id, x, y, w);
         float swW = 11.0F;
         float swH = 6.0F;
         float right = x + w - 2.5F - swW;
         if (!locked) {
            float[] knob = this.spring(ak[2] + "#spring", m.isEnabled() ? 1.0F : 0.0F);
            iosSwitch(ctx, right, y + (9.5F - swH) / 2.0F, swW, swH, knob[0], knob[1], hv);
         }

         right -= 2.0F;
         if (!settings.isEmpty()) {
            float arrow = Math.max(hv, openA);
            if (arrow > 0.01F) {
               Icons.draw(
                  ctx,
                  Icons.Type.CHEVRON_DOWN,
                  right - 4.5F,
                  y + 2.5F,
                  4.5F,
                  -90.0F + 90.0F * openA,
                  Colors.withAlpha(Ui.lerp(-10131602, -1447444, arrow), arrow)
               );
            }

            right -= 6.5F;
         }

         int key = m.keybind.getValue();
         if (key > 0 && !locked) {
            float ks = sz(0.34F);
            Text kt = text(keyName(key), false);
            float kw = Ui.width(kt, ks);
            float kh = 5.5F;
            Ui.round(ctx, right - kw - 4.0F, y + (9.5F - kh) / 2.0F, kw + 4.0F, kh, kh / 2.0F, Colors.withAlpha(16777215, 0.08F));
            Ui.text(ctx, kt, right - kw - 2.0F, mid(y, 9.5F, ks), ks, -10131602);
            right -= kw + 6.0F;
         }

         float ts = sz(0.6F);
         int color = locked ? -10131602 : Ui.lerp(Ui.lerp(-6644573, -1447444, hv), onText(), on);
         float tx = x + 4.0F + 1.5F * on;
         boolean beta = ModuleBadges.beta(m);
         float bs = sz(0.32F);
         Text bt = text("BETA", true);
         float bw = Ui.width(bt, bs) + 4.0F;
         float bh = 5.0F;
         float reserve = locked ? 7.0F : (beta ? bw + 2.5F : 0.0F);
         Text shownName = fit(id, false, right - tx - 1.5F - reserve, ts);
         this.nameWithMatch(ctx, id, shownName, tx, mid(y, 9.5F, ts), ts, color);
         float nx = tx + Ui.width(shownName, ts) + 2.5F;
         if (locked) {
            Icons.draw(ctx, Icons.Type.LOCK, nx, y + 2.5F, 4.5F, -6644573);
         } else if (beta) {
            Ui.round(ctx, nx, y + (9.5F - bh) / 2.0F, bw, bh, bh / 2.0F, Colors.withAlpha(-19372, 0.18F));
            Ui.text(ctx, bt, nx + 2.0F, mid(y, 9.5F, bs), bs, -13960);
         }

         if (!locked) {
            this.hit(clip, x, y, w, 9.5F, (b, px, py) -> {
               if (b == 1) {
                  this.toggleOpen(id, !settings.isEmpty());
               } else {
                  NexonClient.moduleManager.setEnabled(m, !m.isEnabled());
                  UiSounds.toggle(m.isEnabled());
                  if (m.isEnabled()) {
                     this.shineAt.put(id, System.currentTimeMillis());
                  }
               }
            });
            if (!settings.isEmpty()) {
               this.hit(clip, x + w - 23.0F, y, 9.0F, 9.5F, (b, px, py) -> this.toggleOpen(id, true));
            }
         }

         String desc = m.getDescription();
         if (hovered && desc != null && !desc.isEmpty()) {
            this.setTooltip(locked ? "Being worked on" : (beta ? "Beta - " + desc : desc), mx + 8.0F, my + 10.0F);
         }
      }

      float below = y + 9.5F + 1.0F;
      if (openA > 0.01F && !settings.isEmpty()) {
         float shown = moduleSettingsHeight(settings) * openA;
         this.section(
            ctx,
            x,
            below - 0.5F,
            w,
            shown,
            openA,
            clip,
            (sclip, usable) -> this.moduleSettings(ctx, m, settings, x + 4.0F, below + 2.5F - (1.0F - openA) * 3.0F, w - 8.0F, sclip, usable, mx, my)
         );
         return below + shown;
      } else {
         return below;
      }
   }

   private void section(DrawContext ctx, float x, float y, float w, float h, float openA, NexonScreen.Area clip, BiConsumer<NexonScreen.Area, Boolean> body) {
      float top = Math.max(clip.y(), y);
      float bottom = Math.min(clip.y() + clip.h(), y + h);
      if (!(bottom <= top)) {
         NexonScreen.Area sclip = new NexonScreen.Area(x, top, w, bottom - top);
         scissor(ctx, sclip);
         float wh = Math.max(0.0F, h - 1.5F);
         Ui.round(ctx, x + 0.5F, y, w - 1.0F, wh, 3.5F, Colors.withAlpha(0, 0.26F));
         Ui.outline(ctx, x + 0.5F, y, w - 1.0F, wh, 3.5F, Colors.withAlpha(16777215, 0.05F));
         this.withAlpha(openA, () -> body.accept(sclip, openA > 0.9F));
         ctx.disableScissor();
      }
   }

   private void toggleOpen(String id, boolean has) {
      if (has) {
         if (!MenuStyle.OPEN.remove(id)) {
            MenuStyle.OPEN.add(id);
         }

         UiSounds.click();
      }
   }

   private static float itemHeight(Setting<?> s) {
      if (s instanceof SliderSetting) {
         return 12.5F;
      } else if (s instanceof StringSetting) {
         return 9.5F;
      } else {
         return s instanceof ButtonSetting ? 9.5F : 8.0F;
      }
   }

   private static float moduleSettingsHeight(List<Setting<?>> settings) {
      float h = 12.5F;

      for (Setting<?> s : settings) {
         h += itemHeight(s) + 1.5F;
      }

      return h + 3.0F;
   }

   private void moduleSettings(
      DrawContext ctx, Module m, List<Setting<?>> settings, float x, float y, float w, NexonScreen.Area clip, boolean usable, int mx, int my
   ) {
      String mid = m.getName();
      boolean listening = this.bindingModule == m;
      int key = m.keybind.getValue();
      float bw = this.chip(
         ctx, "gl:bind:" + mid, Icons.Type.KEY, listening ? "Key or mouse" : (key > 0 ? keyName(key) : "Bind"), listening, x, y, clip, usable, mx, my, b -> {
            if (b == 1) {
               m.keybind.setValue(-1);
               NexonClient.moduleManager.save();
            } else {
               this.bindingMenuKey = false;
               this.bindingSetting = null;
               this.bindingModule = listening ? null : m;
            }
         }
      );
      if (usable && clip.contains(mx, my) && Ui.inside(mx, my, x, y, bw, 7.0F) && !listening) {
         this.setTooltip("Click, then press a key or a mouse button (not left click). Right-click to clear", mx + 8.0F, my + 10.0F);
      }

      float rw = chipWidth(Icons.Type.SPINNER, "Reset");
      this.chip(ctx, "gl:reset:" + mid, Icons.Type.SPINNER, "Reset", false, x + w - rw, y, clip, usable, mx, my, b -> {
         for (Setting<?> sx : m.getSettings()) {
            sx.reset();
         }

         NexonClient.moduleManager.save();
      });
      float cy = y + 7.0F + 3.0F;

      for (Setting<?> s : settings) {
         float h = itemHeight(s);
         if (cy + h >= clip.y() && cy <= clip.y() + clip.h()) {
            this.setting(ctx, mid + "/" + s.getName(), s, x, cy, w, clip, usable, mx, my);
         }

         cy += h + 1.5F;
      }
   }

   private void setting(DrawContext ctx, String id, Setting<?> s, float x, float y, float w, NexonScreen.Area clip, boolean usable, int mx, int my) {
      String name = s.getName();
      String desc = s.getDescription();
      if (s instanceof ButtonSetting bs) {
         this.button(ctx, id, name, desc, bs::press, x, y, w, clip, usable, mx, my);
      } else if (s instanceof BooleanSetting bool) {
         this.switchRow(ctx, id, name, desc, bool.get(), () -> {
            bool.setValue(!bool.get());
            UiSounds.toggle(bool.get());
            NexonClient.moduleManager.save();
         }, x, y, w, clip, usable, mx, my);
      } else if (s instanceof SliderSetting sl) {
         float min = sl.getMin();
         float range = sl.getMax() - sl.getMin();
         float step = sl.getStep();
         float frac = range <= 0.0F ? 0.0F : (sl.getFloat() - min) / range;
         this.slider(ctx, id, name, desc, sl.formatValue(), frac, f -> {
            float v = min + (float)f * range;
            if (step > 0.0F) {
               v = Math.round(v / step) * step;
            }

            sl.setValue(v);
         }, () -> NexonClient.moduleManager.save(), x, y, w, clip, usable, mx, my);
      } else if (s instanceof ModeSetting mode) {
         this.cycle(ctx, id, name, desc, mode.get(), b -> {
            cycleMode(mode, b == 1 ? -1 : 1);
            NexonClient.moduleManager.save();
         }, x, y, w, clip, usable, mx, my);
      } else if (s instanceof ColorSetting cs) {
         this.colorRow(ctx, id, name, desc, cs, x, y, w, clip, usable, mx, my);
      } else if (s instanceof StringSetting str) {
         this.field(ctx, id, name, desc, str, x, y, w, clip, usable, mx, my);
      } else if (s instanceof KeybindSetting kb) {
         boolean listening = this.bindingSetting == kb;
         int key = kb.getValue();
         this.chipRow(ctx, id, name, desc, Icons.Type.KEY, listening ? "Key or mouse" : (key > 0 ? keyName(key) : "None"), listening, b -> {
            if (b == 1) {
               kb.setValue(-1);
               this.bindingSetting = null;
               NexonClient.moduleManager.save();
            } else {
               this.bindingModule = null;
               this.bindingSetting = kb;
            }
         }, x, y, w, clip, usable, mx, my);
      } else if (!(s instanceof BlockListSetting) && !(s instanceof IconListSetting)) {
         float h = 8.0F;
         boolean hov = hover(clip, usable, mx, my, x, y, w, h);
         float vs = sz(0.38F);
         Text vt = fit(String.valueOf(s.getValue()), false, w * 0.45F, vs);
         float vw = Ui.width(vt, vs);
         this.label(ctx, name, desc, x, y, h, w - vw - 3.0F, hov, mx, my);
         Ui.text(ctx, vt, x + w - vw, mid(y, h, vs), vs, -10131602);
      } else {
         int count = s instanceof IconListSetting il ? il.size() : ((BlockListSetting)s).size();
         this.chipRow(ctx, id, name, desc, Icons.Type.GRID, "Edit " + count, false, b -> s.mouseClicked(mx, my, 0), x, y, w, clip, usable, mx, my);
      }
   }

   private static void cycleMode(ModeSetting mode, int dir) {
      String[] modes = mode.getModes();
      if (modes.length != 0) {
         int idx = 0;

         for (int i = 0; i < modes.length; i++) {
            if (modes[i].equals(mode.get())) {
               idx = i;
               break;
            }
         }

         mode.setValue(modes[Math.floorMod(idx + dir, modes.length)]);
      }
   }

   private static boolean hover(NexonScreen.Area clip, boolean usable, int mx, int my, float x, float y, float w, float h) {
      return usable && clip.contains(mx, my) && Ui.inside(mx, my, x - 1.5F, y, w + 3.0F, h);
   }

   private void itemBack(String id, DrawContext ctx, boolean hover, float x, float y, float w, float h) {
      float hv = this.anim("gl:ib:" + id, hover ? 1.0F : 0.0F, 18.0F);
      if (hv > 0.01F) {
         Ui.round(ctx, x - 1.5F, y, w + 3.0F, h, 2.5F, Colors.withAlpha(16777215, 0.05F * hv));
      }
   }

   private void label(DrawContext ctx, String txt, String desc, float x, float y, float h, float maxW, boolean hover, int mx, int my) {
      float ls = sz(0.41F);
      Ui.text(ctx, fit(txt, false, Math.max(8.0F, maxW), ls), x, mid(y, h, ls), ls, hover ? -1447444 : -6644573);
      if (hover && desc != null && !desc.isEmpty()) {
         this.setTooltip(desc, mx + 8.0F, my + 10.0F);
      }
   }

   private static void iosSwitch(DrawContext ctx, float x, float y, float w, float h, float on, float hover) {
      float gs = Math.max(1.0F, Gfx.scale());
      x = Math.round(x * gs) / gs;
      y = Math.round(y * gs) / gs;
      w = Math.round(w * gs) / gs;
      h = Math.max(4.0F / gs, Math.round(h * gs / 2.0F) * 2.0F / gs);
      if (UiSettings.menuGlow && on > 0.01F) {
         Glass.bloom(ctx, x, y, w, h, switchOn(), 0.32F * on);
      }

      int off = Colors.withAlpha(16777215, 0.14F + 0.05F * hover);
      Ui.round(ctx, x, y, w, h, h / 2.0F, Ui.lerp(off, switchOn(), on));
      float gap = Math.max(1.0F, (float)Math.round(0.8F * gs)) / gs;
      float d = h - gap * 2.0F;
      float kx = x + gap + (w - h) * on;
      float ky = y + gap;
      Ui.round(ctx, kx, ky, d, d, d / 2.0F, Ui.lerp(-2499616, -1, on));
      Ui.outline(ctx, kx, ky, d, d, d / 2.0F, Colors.withAlpha(0, 0.22F * on));
   }

   private static void iosSwitch(DrawContext ctx, float x, float y, float w, float h, float pos, float vel, float hover) {
      float on = Math.max(0.0F, Math.min(1.0F, pos));
      float gs = Math.max(1.0F, Gfx.scale());
      x = Math.round(x * gs) / gs;
      y = Math.round(y * gs) / gs;
      w = Math.round(w * gs) / gs;
      h = Math.max(4.0F / gs, Math.round(h * gs / 2.0F) * 2.0F / gs);
      if (UiSettings.menuGlow && on > 0.01F) {
         Glass.bloom(ctx, x, y, w, h, switchOn(), 0.32F * on);
      }

      int off = Colors.withAlpha(16777215, 0.14F + 0.05F * hover);
      Ui.round(ctx, x, y, w, h, h / 2.0F, Ui.lerp(off, switchOn(), on));
      float gap = Math.max(1.0F, (float)Math.round(0.8F * gs)) / gs;
      float d = h - gap * 2.0F;
      float stretch = Math.min(0.45F, Math.abs(vel) * 0.05F);
      float kw = d * (1.0F + stretch);
      float centre = x + gap + d / 2.0F + (w - h) * Math.max(-0.04F, Math.min(1.04F, pos));
      float kx = Math.max(x + gap, Math.min(x + w - gap - kw, centre - kw / 2.0F));
      float ky = y + gap;
      Ui.round(ctx, kx, ky, kw, d, d / 2.0F, Ui.lerp(-2499616, -1, on));
      Ui.outline(ctx, kx, ky, kw, d, d / 2.0F, Colors.withAlpha(0, 0.22F * on));
   }

   private float[] spring(Object key, float target) {
      float[] s = this.springs.computeIfAbsent(key, k -> new float[]{target, 0.0F});
      if (!UiSettings.animations) {
         s[0] = target;
         s[1] = 0.0F;
         return s;
      } else {
         float dt = Math.min(this.dt, 0.05F);
         int steps = Math.max(1, (int)Math.ceil(dt / 0.008F));
         float step = dt / steps;

         for (int i = 0; i < steps; i++) {
            float acc = 260.0F * (target - s[0]) - 24.0F * s[1];
            s[1] += acc * step;
            s[0] += s[1] * step;
         }

         if (Math.abs(target - s[0]) < 0.001F && Math.abs(s[1]) < 0.01F) {
            s[0] = target;
            s[1] = 0.0F;
         }

         return s;
      }
   }

   private void shine(DrawContext ctx, String id, float x, float y, float w) {
      Long at = this.shineAt.get(id);
      if (at != null) {
         long age = System.currentTimeMillis() - at;
         if (age <= 650L && UiSettings.animations) {
            float p = (float)age / 650.0F;
            float bx = x - 12.0F + (w + 24.0F) * Ui.easeOut(p);
            float a = 1.0F - p;
            ctx.enableScissor((int)Math.floor(x), (int)Math.floor(y), (int)Math.ceil(x + w), (int)Math.ceil(y + 9.5F));
            Ui.round(ctx, bx - 6.0F, y, 12.0F, 9.5F, 3.0F, Colors.withAlpha(16777215, 0.08F * a));
            Ui.round(ctx, bx - 2.0F, y, 4.0F, 9.5F, 1.5F, Colors.withAlpha(16777215, 0.16F * a));
            ctx.disableScissor();
         } else {
            this.shineAt.remove(id);
         }
      }
   }

   private void nameWithMatch(DrawContext ctx, String full, Text shown, float x, float y, float s, int color) {
      String q = this.search.getText().trim();
      int at = q.isEmpty() ? -1 : full.toLowerCase(Locale.ROOT).indexOf(q.toLowerCase(Locale.ROOT));
      if (at >= 0 && shown.getString().equals(full)) {
         String before = full.substring(0, at);
         String match = full.substring(at, at + q.length());
         String after = full.substring(at + q.length());
         float tx = x;
         if (!before.isEmpty()) {
            Text b = text(before, false);
            Ui.text(ctx, b, x, y, s, color);
            tx = x + Ui.width(b, s);
         }

         Text mt = text(match, false);
         Ui.round(ctx, tx - 0.5F, y - 1.0F, Ui.width(mt, s) + 1.0F, 7.0F * s + 2.0F, 1.5F, Colors.withAlpha(accent(), 0.22F));
         Ui.text(ctx, mt, tx, y, s, Ui.lerp(accent(), -1, 0.35F));
         tx += Ui.width(mt, s);
         if (!after.isEmpty()) {
            Ui.text(ctx, text(after, false), tx, y, s, color);
         }
      } else {
         Ui.text(ctx, shown, x, y, s, color);
      }
   }

   private void switchRow(
      DrawContext ctx,
      String id,
      String label,
      String desc,
      boolean value,
      Runnable toggle,
      float x,
      float y,
      float w,
      NexonScreen.Area clip,
      boolean usable,
      int mx,
      int my
   ) {
      float h = 8.0F;
      boolean hov = hover(clip, usable, mx, my, x, y, w, h);
      this.itemBack(id, ctx, hov, x, y, w, h);
      float[] knob = this.spring("gl:sw:" + id, value ? 1.0F : 0.0F);
      float tw = 9.5F;
      float th = 5.2F;
      this.label(ctx, label, desc, x, y, h, w - tw - 3.0F, hov, mx, my);
      iosSwitch(ctx, x + w - tw, y + (h - th) / 2.0F, tw, th, knob[0], knob[1], hov ? 1.0F : 0.0F);
      if (usable) {
         this.hit(clip, x - 1.5F, y, w + 3.0F, h, (b, px, py) -> toggle.run());
      }
   }

   private void slider(
      DrawContext ctx,
      String id,
      String label,
      String desc,
      String valueText,
      float frac,
      DoubleConsumer setFrac,
      Runnable end,
      float x,
      float y,
      float w,
      NexonScreen.Area clip,
      boolean usable,
      int mx,
      int my
   ) {
      int accent = accent();
      float h = 12.5F;
      boolean hov = hover(clip, usable, mx, my, x, y, w, h);
      this.itemBack(id, ctx, hov, x, y, w, h);
      float vs = sz(0.39F);
      float topH = 7.0F;
      Text vt = text(valueText, true);
      float vw = Ui.width(vt, vs);
      this.label(ctx, label, desc, x, y, topH, w - vw - 4.0F, hov, mx, my);
      Ui.text(ctx, vt, x + w - vw, mid(y, topH, vs), vs, -1);
      float trX = x + 2.0F;
      float trW = w - 4.0F;
      float trY = y + 8.8F;
      float trH = 1.6F;
      boolean dragging = id.equals(this.dragKey);
      float t = this.anim("gl:sl:" + id, Math.max(0.0F, Math.min(1.0F, frac)), dragging ? 30.0F : 14.0F);
      Ui.round(ctx, trX, trY, trW, trH, trH / 2.0F, Colors.withAlpha(16777215, 0.12F));
      if (trW * t > 0.5F) {
         Ui.round(ctx, trX, trY, Math.max(trH, trW * t), trH, trH / 2.0F, accent);
      }

      float kg = this.anim("gl:knob:" + id, dragging ? 1.0F : (hov ? 0.5F : 0.0F), 18.0F);
      float kx = trX + trW * t;
      float ky = trY + trH / 2.0F;
      if (kg > 0.01F) {
         Gfx.circle(ctx, kx, ky, 3.6F + 0.6F * kg, Colors.withAlpha(accent, 0.16F * kg));
      }

      Gfx.circle(ctx, kx, ky, 2.3F + 0.25F * kg, -723465);
      if (usable) {
         this.quietHit(clip, trX - 3.0F, y + 5.5F, trW + 6.0F, 7.0F, (b, px, py) -> {
            DoubleConsumer set = v -> setFrac.accept(Math.max(0.0, Math.min(1.0, (v - trX) / trW)));
            this.dragKey = id;
            this.dragTo = set;
            this.dragEnd = end;
            set.accept(px);
         });
      }
   }

   private void cycle(
      DrawContext ctx,
      String id,
      String label,
      String desc,
      String value,
      IntConsumer click,
      float x,
      float y,
      float w,
      NexonScreen.Area clip,
      boolean usable,
      int mx,
      int my
   ) {
      float h = 8.0F;
      boolean hov = hover(clip, usable, mx, my, x, y, w, h);
      this.itemBack(id, ctx, hov, x, y, w, h);
      float hv = this.anim("gl:cy:" + id, hov ? 1.0F : 0.0F, 18.0F);
      float vs = sz(0.38F);
      Text vt = fit(value, true, w * 0.5F, vs);
      float vw = Ui.width(vt, vs);
      float ic = 4.0F;
      float cw = vw + 12.0F;
      float ch = 6.2F;
      float cx = x + w - cw;
      float cy = y + (h - ch) / 2.0F;
      Ui.round(ctx, cx, cy, cw, ch, ch / 2.0F, Colors.withAlpha(16777215, 0.07F + 0.05F * hv));
      int arrow = Ui.lerp(-10131602, -1, hv);
      Icons.draw(ctx, Icons.Type.CHEVRON_DOWN, cx + 1.5F, cy + (ch - ic) / 2.0F, ic, 90.0F, arrow);
      Ui.text(ctx, vt, cx + 6.0F, mid(y, h, vs), vs, -1);
      Icons.draw(ctx, Icons.Type.CHEVRON_DOWN, cx + cw - 1.5F - ic, cy + (ch - ic) / 2.0F, ic, -90.0F, arrow);
      this.label(ctx, label, desc, x, y, h, w - cw - 3.0F, hov, mx, my);
      if (usable) {
         this.hit(clip, x - 1.5F, y, w + 3.0F, h, (b, px, py) -> click.accept(b));
      }
   }

   private void colorRow(
      DrawContext ctx, String id, String label, String desc, ColorSetting cs, float x, float y, float w, NexonScreen.Area clip, boolean usable, int mx, int my
   ) {
      float h = 8.0F;
      boolean hov = hover(clip, usable, mx, my, x, y, w, h);
      this.itemBack(id, ctx, hov, x, y, w, h);
      float hv = this.anim("gl:col:" + id, hov ? 1.0F : 0.0F, 18.0F);
      float s = 5.6F;
      float sx = x + w - s;
      float sy = y + (h - s) / 2.0F;
      int c = cs.get() | 0xFF000000;
      Ui.round(ctx, sx, sy, s, s, 1.8F, c);
      Ui.outline(ctx, sx, sy, s, s, 1.8F, Colors.withAlpha(16777215, 0.3F + 0.4F * hv));
      this.label(ctx, label, desc, x, y, h, w - s - 3.0F, hov, mx, my);
      if (usable) {
         this.hit(clip, x - 1.5F, y, w + 3.0F, h, (b, px, py) -> this.openColorPicker(cs, sx + s / 2.0F, y + h));
      }
   }

   private void field(
      DrawContext ctx,
      String id,
      String label,
      String desc,
      StringSetting str,
      float x,
      float y,
      float w,
      NexonScreen.Area clip,
      boolean usable,
      int mx,
      int my
   ) {
      float h = 9.5F;
      boolean hov = hover(clip, usable, mx, my, x, y, w, h);
      this.itemBack(id, ctx, hov, x, y, w, h);
      float fw = w * 0.56F;
      float fx = x + w - fw;
      float fy = y + 0.75F;
      float fh = h - 1.5F;
      boolean editing = this.editingSetting == str;
      String v = editing ? this.settingField.getText() : (str.get() == null ? "" : str.get());
      inputBox(ctx, fx, fy, fw, fh, v, "", editing, hov);
      this.label(ctx, label, desc, x, y, h, w - fw - 3.0F, hov, mx, my);
      if (usable) {
         this.quietHit(clip, fx, fy, fw, fh, (b, px, py) -> this.beginEdit(str));
      }
   }

   private static void inputBox(DrawContext ctx, float x, float y, float w, float h, String txt, String placeholder, boolean focused, boolean hover) {
      Ui.round(ctx, x, y, w, h, h / 2.0F, Colors.withAlpha(0, 0.32F));
      Ui.outline(ctx, x, y, w, h, h / 2.0F, Colors.withAlpha(16777215, focused ? 0.4F : (hover ? 0.18F : 0.08F)));
      textBox(ctx, x + 3.5F, y, w - 7.0F, h, txt, placeholder, focused, sz(0.39F));
   }

   private static void textBox(DrawContext ctx, float x, float y, float w, float h, String txt, String placeholder, boolean focused, float scale) {
      float ty = mid(y, h, scale);
      if (txt.isEmpty() && !focused) {
         Ui.text(ctx, fit(placeholder, false, w, scale), x, ty, scale, -10131602);
      } else {
         String shown = txt;

         while (!shown.isEmpty() && Ui.width(text(shown, false), scale) > w - 2.0F) {
            shown = shown.substring(1);
         }

         Ui.text(ctx, text(shown, false), x, ty, scale, -1447444);
         if (focused && System.currentTimeMillis() / 500L % 2L == 0L) {
            float cx = x + Ui.width(text(shown, false), scale) + 0.5F;
            float capTop = y + h / 2.0F - 3.4F * scale;
            Gfx.fill(ctx, cx, capTop - 0.5F, cx + Math.max(0.4F, scale * 0.8F), capTop + 6.8F * scale + 0.5F, -1447444);
         }
      }
   }

   private void chipRow(
      DrawContext ctx,
      String id,
      String label,
      String desc,
      Icons.Type icon,
      String chip,
      boolean active,
      IntConsumer click,
      float x,
      float y,
      float w,
      NexonScreen.Area clip,
      boolean usable,
      int mx,
      int my
   ) {
      float h = 8.0F;
      boolean hov = hover(clip, usable, mx, my, x, y, w, h);
      this.itemBack(id, ctx, hov, x, y, w, h);
      float cw = chipWidth(icon, chip);
      this.chipLook(ctx, "gl:chipr:" + id, icon, chip, hov || active, x + w - cw, y + (h - 7.0F) / 2.0F);
      this.label(ctx, label, desc, x, y, h, w - cw - 3.0F, hov, mx, my);
      if (usable) {
         this.hit(clip, x - 1.5F, y, w + 3.0F, h, (b, px, py) -> click.accept(b));
      }
   }

   private void button(
      DrawContext ctx, String id, String label, String desc, Runnable press, float x, float y, float w, NexonScreen.Area clip, boolean usable, int mx, int my
   ) {
      float bh = 8.0F;
      float by = y + 0.75F;
      boolean hov = hover(clip, usable, mx, my, x, y, w, 9.5F);
      float hv = this.anim("gl:btn:" + id, hov ? 1.0F : 0.0F, 18.0F);
      if (UiSettings.menuGlow && hv > 0.01F) {
         Glass.bloom(ctx, x, by, w, bh, accent(), 0.1F * hv);
      }

      Ui.round(ctx, x, by, w, bh, 3.5F, Colors.withAlpha(16777215, 0.08F + 0.07F * hv));
      Ui.outline(ctx, x, by, w, bh, 3.5F, Colors.withAlpha(16777215, 0.12F + 0.2F * hv));
      float bs = sz(0.4F);
      Text t = fit(label, true, w - 6.0F, bs);
      Ui.text(ctx, t, x + (w - Ui.width(t, bs)) / 2.0F, mid(by, bh, bs), bs, -1);
      if (hov && desc != null && !desc.isEmpty()) {
         this.setTooltip(desc, mx + 8.0F, my + 10.0F);
      }

      if (usable) {
         this.hit(clip, x, by, w, bh, (b, px, py) -> press.run());
      }
   }

   private static float chipWidth(Icons.Type icon, String label) {
      return Ui.width(text(label, true), sz(0.38F)) + (icon != null ? 10.5F : 6.0F);
   }

   private void chipLook(DrawContext ctx, String id, Icons.Type icon, String label, boolean lit, float x, float y) {
      float w = chipWidth(icon, label);
      float h = 7.0F;
      float cs = sz(0.38F);
      float hv = this.anim(id, lit ? 1.0F : 0.0F, 16.0F);
      Ui.round(ctx, x, y, w, h, h / 2.0F, Colors.withAlpha(16777215, 0.06F + 0.06F * hv));
      Ui.outline(ctx, x, y, w, h, h / 2.0F, Colors.withAlpha(16777215, 0.08F + 0.25F * hv));
      if (icon != null) {
         Icons.draw(ctx, icon, x + 2.5F, y + (h - 4.2F) / 2.0F, 4.2F, Ui.lerp(-6644573, -1, hv));
      }

      Ui.text(ctx, text(label, true), x + (icon != null ? 8.0F : 3.0F), mid(y, h, cs), cs, Ui.lerp(-6644573, -1, hv));
   }

   private float chip(
      DrawContext ctx,
      String id,
      Icons.Type icon,
      String label,
      boolean active,
      float x,
      float y,
      NexonScreen.Area clip,
      boolean usable,
      int mx,
      int my,
      IntConsumer click
   ) {
      float w = chipWidth(icon, label);
      float h = 7.0F;
      boolean hov = usable && clip.contains(mx, my) && Ui.inside(mx, my, x, y, w, h);
      this.chipLook(ctx, id, icon, label, hov || active, x, y);
      if (usable) {
         this.hit(clip, x, y, w, h, (b, px, py) -> click.accept(b));
      }

      return w;
   }

   private void dock(DrawContext ctx, float sw, float sh, int mx, int my, float t) {
      boolean licensed = true;
      String[] labels = new String[]{"Settings", "Configs", "Themes", "HUD"};
      Icons.Type[] icons = new Icons.Type[]{Icons.Type.GEAR, Icons.Type.FOLDER, Icons.Type.PALETTE, Icons.Type.MONITOR};
      String[] tips = new String[]{
         "Blur, glow, sounds, animations, menu key",
         "Save, load and share your setups",
         "Pick the accent colour of the whole client",
         "What your HUD shows and how it looks"
      };
      float h = 12.0F;
      float gap = 3.0F;
      float pad = 4.0F;
      float ts = sz(0.44F);
      float ic = 5.0F;
      float[] widths = new float[labels.length];
      float total = -gap;

      for (int i = 0; i < labels.length; i++) {
         widths[i] = 6.0F + ic + 3.5F + Ui.width(text(labels[i], false), ts) + 6.5F;
         total += widths[i] + gap;
      }

      float a = UiSettings.animations ? Ui.easeOut(Math.max(0.0F, Math.min(1.0F, (t - 0.12F) / 0.35F))) : 1.0F;
      float cw = total + pad * 2.0F;
      float ch = h + pad * 2.0F;
      float cx = (sw - cw) / 2.0F;
      float cy = sh - ch - 6.0F + (1.0F - a) * 8.0F;
      if (this.page != null) {
         this.quietHit(null, 0.0F, 0.0F, sw, sh, (b, px, py) -> this.page = null);
      }

      this.withAlpha(a, () -> card(ctx, cx, cy, cw, ch));
      this.quietHit(null, cx, cy, cw, ch, (b, px, py) -> {});
      this.dockButtons.clear();
      int accent = accent();
      float x = cx + pad;
      float y = cy + pad;

      for (int i = 0; i < labels.length; i++) {
         float bx = x;
         float bw = widths[i];
         String label = labels[i];
         boolean open = label.equals(this.page);
         boolean hov = Ui.inside(mx, my, bx, y, bw, h);
         float hv = this.anim("gl:dock:" + i, hov ? 1.0F : 0.0F, 16.0F);
         float op = this.anim("gl:dockOpen:" + i, open ? 1.0F : 0.0F, 14.0F);
         int idx = i;
         this.withAlpha(a, () -> {
            int fill = primaryFill();
            if (UiSettings.menuGlow && op > 0.01F) {
               Glass.bloom(ctx, bx, y, bw, h, fill, 0.16F * op);
            }

            if (hv > 0.01F && op < 0.99F) {
               Ui.round(ctx, bx, y, bw, h, h / 2.0F, Colors.withAlpha(16777215, 0.07F * hv * (1.0F - op)));
            }

            if (op > 0.01F) {
               Ui.round(ctx, bx, y, bw, h, h / 2.0F, Colors.withAlpha(fill, op));
            }

            int c = Ui.lerp(Ui.lerp(-6644573, -1, 0.35F + 0.65F * hv), onFill(fill), op);
            Icons.draw(ctx, icons[idx], bx + 6.0F, y + (h - ic) / 2.0F, ic, c);
            Ui.text(ctx, text(label, false), bx + 6.0F + ic + 3.5F, mid(y, h, ts), ts, op > 0.5F ? c : Ui.lerp(c, -1, 0.4F));
         });
         this.dockButtons.put(label, new float[]{bx, cy, bw, ch});
         this.hit(null, bx, y, bw, h, (b, px, py) -> this.dockPress(idx, label));
         if (hov) {
            this.setTooltip(tips[i], mx + 8.0F, my - 14.0F);
         }

         x += bw + gap;
      }
   }

   private static void card(DrawContext ctx, float x, float y, float w, float h) {
      card(ctx, x, y, w, h, 7.5F, 0.46F);
   }

   private static void card(DrawContext ctx, float x, float y, float w, float h, float r, float opacity) {
      Ui.round(ctx, x, y + 3.5F, w, h, r, Colors.withAlpha(0, 0.24F));
      Ui.round(ctx, x, y, w, h, r, Colors.withAlpha(921878, opacity));
      Glass.sheen(ctx, x, y, w, h, r, 0.13F);
      Ui.outline(ctx, x, y, w, h, r, Colors.withAlpha(16777215, 0.17F));
      Ui.outline(ctx, x + 0.75F, y + 0.75F, w - 1.5F, h - 1.5F, r - 0.75F, Colors.withAlpha(16777215, 0.05F));
      Glass.highlight(ctx, x + r, y + 0.4F, w - r * 2.0F, 0.5F);
   }

   private void dockPress(int idx, String label) {
      switch (idx) {
         case 0:
         case 1:
         case 2:
         case 3:
            if (label.equals(this.page)) {
               this.page = null;
            } else {
               this.page = label;
               this.popScroll = 0.0F;
               this.pageSearch.clear();
               if (idx == 1 && NexonClient.moduleManager != null) {
                  this.profiles = NexonClient.moduleManager.listProfiles();
               }

               if (idx == 1) {
                  this.fetchCommunity();
               }
            }
      }
   }

   private void fetchCommunity() {
      if (!this.communityLoading) {
         this.communityLoading = true;
         ShareActions.fetchCommunity(list -> {
            this.community = list;
            this.communityLoading = false;
         });
      }
   }

   private void popover(DrawContext ctx, float sw, float sh, int mx, int my) {
      if (this.page != null) {
         this.shownPage = this.page;
      }

      float a = this.anim("gl:pop", this.page != null ? 1.0F : 0.0F, this.page != null ? 14.0F : 20.0F);
      this.popRect = null;
      this.listRect = null;
      if (this.shownPage != null && !(a < 0.02F)) {
         String pg = this.shownPage;
         float x = Math.round((sw - 300.0F) / 2.0F);
         float y = Math.round(Math.max(6.0F, (sh - 196.0F) / 2.0F - 8.0F)) + (1.0F - Ui.easeOut(a)) * 8.0F;
         boolean usable = this.page != null && a > 0.9F;
         if (usable) {
            this.popRect = new float[]{x, y, 300.0F, 196.0F};
         }

         if (this.page != null) {
            try {
               ctx.createNewRootLayer();
               ctx.applyBlur();
            } catch (RuntimeException var12) {
            }
         }

         int accent = accent();
         this.withAlpha(a, () -> {
            Gfx.fill(ctx, 0.0F, 0.0F, sw, sh, Colors.withAlpha(0, 0.3F));
            if (UiSettings.menuGlow) {
               Glass.glow(ctx, x + 150.0F, y, 125.99999F, 16.0F, Colors.withAlpha(accent, 0.1F));
            }

            card(ctx, x, y, 300.0F, 196.0F, 11.0F, 0.6F);
            if (usable) {
               this.quietHit(null, x, y, 300.0F, 196.0F, (b, px, py) -> {});
            }

            Ui.round(ctx, x + 166.0F, y + 12.0F, 0.6F, 172.0F, 0.3F, Colors.withAlpha(16777215, 0.07F));
            float cx = x + 300.0F - 13.0F;
            float cy = y + 13.0F;
            boolean ch = usable && Ui.inside(mx, my, cx - 7.0F, cy - 7.0F, 14.0F, 14.0F);
            Gfx.circle(ctx, cx, cy, 6.5F, Colors.withAlpha(16777215, ch ? 0.16F : 0.08F));
            Icons.draw(ctx, Icons.Type.CLOSE, cx - 2.5F, cy - 2.5F, 5.0F, ch ? -1 : -6644573);
            if (usable) {
               this.quietHit(null, cx - 7.0F, cy - 7.0F, 14.0F, 14.0F, (b, px, py) -> this.page = null);
            }

            switch (pg) {
               case "Configs":
                  this.configsPage(ctx, x, y, usable, mx, my);
                  break;
               case "Themes":
                  this.themesPage(ctx, x, y, usable, mx, my);
                  break;
               case "HUD":
                  this.hudPage(ctx, x, y, usable, mx, my);
                  break;
               default:
                  this.settingsPage(ctx, x, y, usable, mx, my);
            }
         });
      }
   }

   private static int primaryFill() {
      return UiSettings.theme.monochrome ? -1446929 : accent();
   }

   private static int onFill(int fill) {
      float l = (0.299F * (fill >> 16 & 0xFF) + 0.587F * (fill >> 8 & 0xFF) + 0.114F * (fill & 0xFF)) / 255.0F;
      return l > 0.62F ? -15855338 : -1;
   }

   private int selectFill() {
      return UiSettings.theme.monochrome ? Colors.withAlpha(16777215, 0.15F) : Colors.withAlpha(accent(), 0.88F);
   }

   private void pageTitle(DrawContext ctx, String title, float x, float y) {
      float s = sz(1.25F);
      Ui.text(ctx, text(title, true), x + 12.0F, y + 12.0F, s, -1);
   }

   private void roundButton(DrawContext ctx, String id, Icons.Type icon, float cx, float cy, String tip, boolean usable, int mx, int my, Runnable run) {
      boolean hov = usable && Ui.inside(mx, my, cx - 7.0F, cy - 7.0F, 14.0F, 14.0F);
      float hv = this.anim("pg:rb:" + id, hov ? 1.0F : 0.0F, 18.0F);
      Gfx.circle(ctx, cx, cy, 6.8F, Colors.withAlpha(16777215, 0.08F + 0.08F * hv));
      Icons.draw(ctx, icon, cx - 2.75F, cy - 2.75F, 5.5F, Ui.lerp(Ui.lerp(accent(), -1, 0.4F), -1, hv));
      if (usable) {
         this.hit(null, cx - 7.0F, cy - 7.0F, 14.0F, 14.0F, (b, px, py) -> run.run());
         if (hov) {
            this.setTooltip(tip, mx + 8.0F, my + 10.0F);
         }
      }
   }

   private void inputField(
      DrawContext ctx, TextField field, String placeholder, Icons.Type icon, float x, float y, float w, float h, boolean usable, int mx, int my
   ) {
      boolean hov = usable && Ui.inside(mx, my, x, y, w, h);
      boolean focused = field.isFocused();
      Ui.round(ctx, x, y, w, h, 4.0F, Colors.withAlpha(16777215, focused ? 0.1F : 0.065F + (hov ? 0.02F : 0.0F)));
      if (focused) {
         Ui.outline(ctx, x, y, w, h, 4.0F, Colors.withAlpha(16777215, 0.22F));
      }

      float tx = x + 5.0F;
      if (icon != null) {
         Icons.draw(ctx, icon, x + 5.0F, y + (h - 4.5F) / 2.0F, 4.5F, -10131602);
         tx += 8.0F;
      }

      textBox(ctx, tx, y, x + w - 5.0F - tx, h, field.getText(), placeholder, focused, sz(0.45F));
      if (usable) {
         this.quietHit(null, x, y, w, h, (b, px, py) -> {
            this.pageSearch.setFocused(false);
            this.postName.setFocused(false);
            this.profileName.setFocused(false);
            this.shareCode.setFocused(false);
            field.setFocused(true);
         });
      }
   }

   private void segmented(
      DrawContext ctx, String id, String[] options, int chosen, float x, float y, float w, float h, float ts, boolean usable, int mx, int my, IntConsumer pick
   ) {
      Ui.round(ctx, x, y, w, h, 3.5F, Colors.withAlpha(16777215, 0.06F));
      float seg = w / options.length;
      float at = this.anim("pg:seg:" + id, chosen, 16.0F);
      Ui.round(ctx, x + 1.0F + seg * at, y + 1.0F, seg - 2.0F, h - 2.0F, 2.8F, Colors.withAlpha(16777215, 0.16F));
      float s = sz(ts);

      for (int i = 0; i < options.length; i++) {
         Text label = fit(options[i], false, seg - 4.0F, s);
         int c = i == chosen ? -1 : -6644573;
         Ui.text(ctx, label, x + seg * i + (seg - Ui.width(label, s)) / 2.0F, mid(y, h, s), s, c);
         int idx = i;
         if (usable) {
            this.hit(null, x + seg * i, y, seg, h, (b, px, py) -> pick.accept(idx));
         }
      }
   }

   private float listArea(DrawContext ctx, String key, float x, float y, float w, float h, float content) {
      this.listRect = new float[]{x, y, w, h};
      this.listKey = key;
      this.listMax = Math.max(0.0F, content - h);
      float sc = Math.max(0.0F, Math.min(this.listMax, this.pageScroll.getOrDefault(key, 0.0F)));
      this.pageScroll.put(key, sc);
      float shown = this.anim("pg:scroll:" + key, sc, 18.0F);
      if (this.listMax > 0.0F) {
         float thumb = Math.max(12.0F, h * h / content);
         Ui.round(ctx, x + w + 2.0F, y + (h - thumb) * (shown / this.listMax), 1.2F, thumb, 0.6F, Colors.withAlpha(16777215, 0.22F));
      }

      return shown;
   }

   private void listRow(
      DrawContext ctx,
      String id,
      int rank,
      ItemStack item,
      Icons.Type icon,
      int tint,
      String title,
      String line1,
      String line2,
      String pill,
      boolean selected,
      float x,
      float y,
      float w,
      float h,
      NexonScreen.Area clip,
      boolean usable,
      int mx,
      int my,
      Runnable select,
      Runnable pillRun
   ) {
      if (!(y + h < clip.y()) && !(y > clip.y() + clip.h())) {
         if (usable && select != null) {
            this.quietHit(clip, x, y, w, h, (b, px, py) -> select.run());
         }

         boolean hov = usable && clip.contains(mx, my) && Ui.inside(mx, my, x, y, w, h);
         float hv = this.anim("pg:row:" + id, hov ? 1.0F : 0.0F, 18.0F);
         float sel = this.anim("pg:sel:" + id, selected ? 1.0F : 0.0F, 16.0F);
         if (sel > 0.01F) {
            Ui.round(ctx, x, y, w, h, 4.5F, Colors.withAlpha(this.selectFill(), Colors.alpha(this.selectFill()) / 255.0F * sel));
         }

         if (hv > 0.01F && sel < 0.99F) {
            Ui.round(ctx, x, y, w, h, 4.5F, Colors.withAlpha(16777215, 0.05F * hv * (1.0F - sel)));
         }

         boolean light = selected && !UiSettings.theme.monochrome && onFill(accent()) != -1;
         int main = light ? -15855338 : -1;
         int dim = selected ? (light ? -871493354 : -570425345) : -6644573;
         int faint = selected ? (light ? -1727131370 : -1426063361) : -10131602;
         float tx = x + 5.0F;
         if (rank > 0) {
            float rs = sz(0.5F);
            Text r = text(String.valueOf(rank), false);
            Ui.text(ctx, r, x + 7.5F - Ui.width(r, rs) / 2.0F, mid(y, h, rs), rs, dim);
            tx = x + 13.0F;
         }

         float tile = Math.min(15.0F, h - 6.0F);
         float ty = y + (h - tile) / 2.0F;
         Ui.round(ctx, tx, ty, tile, tile, 3.5F, item != null ? Colors.withAlpha(tint, 0.3F) : Colors.withAlpha(tint, 0.22F));
         Ui.outline(ctx, tx, ty, tile, tile, 3.5F, Colors.withAlpha(tint, 0.45F));
         if (item != null) {
            Matrix3x2fStack m = ctx.getMatrices();
            m.pushMatrix();
            float k = (tile - 3.0F) / 16.0F;
            m.translate(tx + 1.5F, ty + 1.5F);
            m.scale(k, k);
            ctx.drawItem(item, 0, 0);
            m.popMatrix();
         } else if (icon != null) {
            Icons.draw(ctx, icon, tx + (tile - 7.0F) / 2.0F, ty + (tile - 7.0F) / 2.0F, 7.0F, Ui.lerp(tint, -1, 0.3F));
         }

         float left = tx + tile + 5.0F;
         float right = x + w - 4.0F;
         if (pill != null) {
            float ps = sz(0.45F);
            Text pt = text(pill, false);
            float pw = Ui.width(pt, ps) + 9.0F;
            float ph = 9.5F;
            float px0 = right - pw;
            float py0 = y + (h - ph) / 2.0F;
            boolean phov = usable && clip.contains(mx, my) && Ui.inside(mx, my, px0, py0, pw, ph);
            int pfill = selected ? Colors.withAlpha(light ? -16777216 : -1, phov ? 0.3F : 0.2F) : Colors.withAlpha(16777215, phov ? 0.14F : 0.08F);
            Ui.round(ctx, px0, py0, pw, ph, ph / 2.0F, pfill);
            Ui.text(ctx, pt, px0 + 4.5F, mid(py0, ph, ps), ps, selected ? main : Ui.lerp(accent(), -1, UiSettings.theme.monochrome ? 1.0F : 0.25F));
            right = px0 - 4.0F;
            if (usable && pillRun != null) {
               this.hit(clip, px0, py0, pw, ph, (b, px, py) -> pillRun.run());
            }
         }

         float ns = sz(0.55F);
         float ls = sz(0.42F);
         int lines = (line1 != null ? 1 : 0) + (line2 != null ? 1 : 0);
         float block = 7.0F * ns + lines * (7.0F * ls + 1.5F);
         float cy = y + (h - block) / 2.0F;
         Ui.text(ctx, fit(title, true, right - left, ns), left, cy, ns, main);
         cy += 7.0F * ns + 1.5F;
         if (line1 != null) {
            Ui.text(ctx, fit(line1, false, right - left, ls), left, cy, ls, dim);
            cy += 7.0F * ls + 1.5F;
         }

         if (line2 != null) {
            Ui.text(ctx, fit(line2, false, right - left, ls), left, cy, ls, faint);
         }
      }
   }

   private void detailHead(DrawContext ctx, ItemStack item, Icons.Type icon, int tint, String title, String sub, float rx, float y, float rw) {
      float tile = 28.0F;
      float tx = rx + (rw - tile) / 2.0F;
      float ty = y + 24.0F;
      if (UiSettings.menuGlow) {
         Glass.glow(ctx, tx + tile / 2.0F, ty + tile / 2.0F, tile * 0.9F, tile * 0.9F, Colors.withAlpha(tint, 0.25F));
      }

      Ui.round(ctx, tx, ty, tile, tile, 7.0F, Colors.withAlpha(tint, 0.24F));
      Ui.outline(ctx, tx, ty, tile, tile, 7.0F, Colors.withAlpha(tint, 0.5F));
      if (item != null) {
         Matrix3x2fStack m = ctx.getMatrices();
         m.pushMatrix();
         float k = (tile - 8.0F) / 16.0F;
         m.translate(tx + 4.0F, ty + 4.0F);
         m.scale(k, k);
         ctx.drawItem(item, 0, 0);
         m.popMatrix();
      } else if (icon != null) {
         Icons.draw(ctx, icon, tx + 7.0F, ty + 7.0F, 14.0F, Ui.lerp(tint, -1, 0.35F));
      }

      float ts = sz(0.85F);
      float ss = sz(0.45F);
      Text t = fit(title, true, rw - 14.0F, ts);
      Ui.text(ctx, t, rx + (rw - Ui.width(t, ts)) / 2.0F, ty + tile + 6.0F, ts, -1);
      if (sub != null) {
         Text st = fit(sub, false, rw - 14.0F, ss);
         Ui.text(ctx, st, rx + (rw - Ui.width(st, ss)) / 2.0F, ty + tile + 6.0F + 7.0F * ts + 3.0F, ss, -6644573);
      }
   }

   private float infoBox(DrawContext ctx, String s, float x, float y, float w) {
      float ts = sz(0.45F);
      List<String> lines = wrap(s != null && !s.isEmpty() ? s : "No description.", w - 10.0F, ts);
      if (lines.size() > 3) {
         lines = lines.subList(0, 3);
      }

      float lh = 7.0F * ts + 2.0F;
      float h = Math.max(15.0F, lines.size() * lh + 7.0F);
      Ui.round(ctx, x, y, w, h, 4.0F, Colors.withAlpha(16777215, 0.065F));
      float ly = y + (h - lines.size() * lh + 2.0F) / 2.0F;

      for (String l : lines) {
         Ui.text(ctx, text(l, false), x + 5.0F, ly, ts, -1447444);
         ly += lh;
      }

      return h;
   }

   private void primaryButton(
      DrawContext ctx, String id, String label, boolean enabled, float x, float y, float w, float h, boolean usable, int mx, int my, Runnable run
   ) {
      boolean hov = usable && enabled && Ui.inside(mx, my, x, y, w, h);
      float hv = this.anim("pg:pb:" + id, hov ? 1.0F : 0.0F, 18.0F);
      int fill = enabled ? primaryFill() : Colors.withAlpha(16777215, 0.08F);
      if (enabled && UiSettings.menuGlow) {
         Glass.bloom(ctx, x, y, w, h, fill, 0.12F + 0.12F * hv);
      }

      Ui.round(ctx, x, y, w, h, h / 2.0F, enabled ? Ui.lerp(fill, -1, 0.12F * hv) : fill);
      float s = sz(0.5F);
      Text t = fit(label, false, w - 8.0F, s);
      Ui.text(ctx, t, x + (w - Ui.width(t, s)) / 2.0F, mid(y, h, s), s, enabled ? onFill(fill) : -10131602);
      if (usable && enabled) {
         this.hit(null, x, y, w, h, (b, px, py) -> run.run());
      }
   }

   private void actionRow2(
      DrawContext ctx,
      String id,
      Icons.Type icon,
      int iconColor,
      String label,
      String value,
      float x,
      float y,
      float w,
      float h,
      boolean usable,
      int mx,
      int my,
      Runnable run
   ) {
      boolean hov = usable && Ui.inside(mx, my, x, y, w, h);
      float hv = this.anim("pg:ar:" + id, hov ? 1.0F : 0.0F, 18.0F);
      Ui.round(ctx, x, y, w, h, 4.0F, Colors.withAlpha(16777215, 0.065F + 0.04F * hv));
      float t = h - 5.0F;
      Ui.round(ctx, x + 3.0F, y + 2.5F, t, t, 2.5F, iconColor);
      Icons.draw(ctx, icon, x + 3.0F + (t - 5.0F) / 2.0F, y + 2.5F + (t - 5.0F) / 2.0F, 5.0F, -1);
      float s = sz(0.5F);
      Ui.text(ctx, text(label, false), x + t + 7.0F, mid(y, h, s), s, -1);
      if (value != null) {
         Text v = text(value, false);
         Ui.text(ctx, v, x + w - 5.0F - Ui.width(v, s), mid(y, h, s), s, -6644573);
      }

      if (usable) {
         this.hit(null, x, y, w, h, (b, px, py) -> run.run());
      }
   }

   private void note(DrawContext ctx, String s, float x, float y, float w) {
      float ts = sz(0.42F);
      float ly = y;

      for (String l : wrap(s, w, ts)) {
         Ui.text(ctx, text(l, false), x, ly, ts, -10131602);
         ly += 7.0F * ts + 2.0F;
      }
   }

   private static String ago(long when) {
      if (when <= 0L) {
         return "";
      } else {
         long m = (System.currentTimeMillis() - when) / 60000L;
         if (m < 1L) {
            return "just now";
         } else if (m < 60L) {
            return m + " min ago";
         } else {
            return m < 1440L ? m / 60L + (m / 60L == 1L ? " hour ago" : " hours ago") : m / 1440L + (m / 1440L == 1L ? " day ago" : " days ago");
         }
      }
   }

   private static ItemStack itemNamed(String id) {
      try {
         Item it = Registries.ITEM.get(Identifier.of("minecraft", id != null && !id.isEmpty() ? id : "paper"));
         return new ItemStack(it);
      } catch (RuntimeException var2) {
         return null;
      }
   }

   private static Set<String> loadLiked() {
      Set<String> out = new HashSet<>();

      try {
         Path f = NexonClient.configDirectory().resolve("liked-configs.txt");
         if (Files.exists(f)) {
            for (String l : Files.readAllLines(f)) {
               if (!l.isBlank()) {
                  out.add(l.trim());
               }
            }
         }
      } catch (Exception var4) {
      }

      return out;
   }

   private void saveLiked() {
      try {
         Path f = NexonClient.configDirectory().resolve("liked-configs.txt");
         Files.write(f, this.liked);
      } catch (Exception var2) {
      }
   }

   private void configsPage(DrawContext ctx, float x, float y, boolean usable, int mx, int my) {
      this.pageTitle(ctx, "Configs", x, y);
      this.roundButton(ctx, "cfg:new", Icons.Type.PLUS, x + 166.0F - 14.0F, y + 16.5F, "Save your settings as a new config", usable, mx, my, () -> {
         this.cfgTab = 0;
         this.cfgNew = !this.cfgNew;
         if (this.cfgNew) {
            this.profileName.setFocused(true);
         }
      });
      this.roundButton(
         ctx, "cfg:share", Icons.Type.GLOBE, x + 166.0F - 31.0F, y + 16.5F, "Share your config as a 5-digit code", usable, mx, my, this::shareMine
      );
      this.inputField(
         ctx,
         this.pageSearch,
         this.cfgTab == 1 ? "Search Community" : "Search your configs",
         Icons.Type.SEARCH,
         x + 10.0F,
         y + 31.0F,
         146.0F,
         12.0F,
         usable,
         mx,
         my
      );
      this.segmented(ctx, "cfg:tab", new String[]{"Your Configs", "Community"}, this.cfgTab, x + 10.0F, y + 47.0F, 146.0F, 12.0F, 0.47F, usable, mx, my, i -> {
         if (i != this.cfgTab) {
            this.cfgTab = i;
            this.cfgSel = null;
            this.pageSearch.clear();
            if (i == 1) {
               this.fetchCommunity();
            }
         }
      });
      float hs = sz(0.42F);
      Ui.text(ctx, text(this.cfgTab == 1 ? "COMMUNITY" : "SAVED ON THIS PC", false), x + 12.0F, y + 66.0F, hs, -10131602);
      if (this.cfgTab == 1) {
         this.segmented(
            ctx,
            "cfg:sort",
            new String[]{"Most Liked", "Newest"},
            this.cfgSort,
            x + 166.0F - 98.0F,
            y + 63.0F,
            88.0F,
            10.0F,
            0.4F,
            usable,
            mx,
            my,
            i -> this.cfgSort = i
         );
      }

      String q = this.pageSearch.getText().trim().toLowerCase(Locale.ROOT);
      float lx = x + 6.0F;
      float lw = 152.0F;
      float ly = y + 76.0F;
      float lh = 114.0F;
      NexonScreen.Area clip = new NexonScreen.Area(lx, ly, lw, lh);
      float rx = x + 166.0F;
      float rw = 134.0F;
      if (this.cfgTab == 0) {
         this.yourConfigs(ctx, q, lx, ly, lw, lh, clip, rx, y, rw, usable, mx, my);
      } else {
         this.communityConfigs(ctx, q, lx, ly, lw, lh, clip, rx, y, rw, usable, mx, my);
      }
   }

   private void yourConfigs(
      DrawContext ctx, String q, float lx, float ly, float lw, float lh, NexonScreen.Area clip, float rx, float y, float rw, boolean usable, int mx, int my
   ) {
      List<ModuleManager.Profile> all = this.profiles == null ? List.of() : this.profiles;
      List<ModuleManager.Profile> list = new ArrayList<>();

      for (ModuleManager.Profile p : all) {
         if (q.isEmpty() || p.name().toLowerCase(Locale.ROOT).contains(q)) {
            list.add(p);
         }
      }

      float rowH = 22.0F;
      float newH = this.cfgNew ? 18.0F : 0.0F;
      float content = newH + Math.max(1, list.size()) * (rowH + 2.0F);
      float sc = this.listArea(ctx, "cfg:yours", lx, ly, lw, lh, content);
      scissor(ctx, clip);
      float cy = ly - sc;
      if (this.cfgNew) {
         float sw = 30.0F;
         this.inputField(ctx, this.profileName, "Name your config", null, lx, cy + 2.0F, lw - sw - 3.0F, 13.0F, usable, mx, my);
         this.primaryButton(ctx, "cfg:save", "Save", true, lx + lw - sw, cy + 2.0F, sw, 13.0F, usable, mx, my, () -> {
            this.saveProfile();
            this.cfgNew = false;
         });
         cy += newH;
      }

      if (list.isEmpty()) {
         float s = sz(0.45F);
         Ui.text(ctx, text(q.isEmpty() ? "No configs yet. Press + to save one." : "Nothing matches.", false), lx + 6.0F, cy + 8.0F, s, -10131602);
      }

      ModuleManager.Profile chosen = null;

      for (ModuleManager.Profile px : list) {
         String name = px.name();
         boolean sel = name.equals(this.cfgSel);
         if (sel) {
            chosen = px;
         }

         this.listRow(
            ctx,
            "cfg:p:" + name,
            -1,
            null,
            Icons.Type.FOLDER,
            accent(),
            name,
            "Saved " + ago(px.modified()),
            null,
            "Load",
            sel,
            lx,
            cy,
            lw,
            rowH,
            clip,
            usable,
            mx,
            my,
            () -> this.cfgSel = name,
            () -> this.loadProfile(name)
         );
         cy += rowH + 2.0F;
      }

      ctx.disableScissor();
      if (chosen != null) {
         String name = chosen.name();
         this.detailHead(ctx, null, Icons.Type.FOLDER, accent(), name, "Saved " + ago(chosen.modified()), rx, y, rw);
         float by = y + 94.0F;
         this.primaryButton(ctx, "cfg:load", "Load Config", true, rx + 9.0F, by, rw - 18.0F, 14.0F, usable, mx, my, () -> this.loadProfile(name));
         boolean confirming = name.equals(this.pendingDelete) && System.currentTimeMillis() < this.pendingDeleteUntil;
         this.actionRow2(
            ctx,
            "cfg:del",
            Icons.Type.TRASH,
            -1743762,
            confirming ? "Click again to delete" : "Delete",
            null,
            rx + 9.0F,
            by + 19.0F,
            rw - 18.0F,
            14.0F,
            usable,
            mx,
            my,
            () -> {
               if (name.equals(this.pendingDelete) && System.currentTimeMillis() < this.pendingDeleteUntil) {
                  boolean ok = NexonClient.moduleManager.deleteProfile(name);
                  this.pendingDelete = null;
                  this.cfgSel = null;
                  this.profiles = NexonClient.moduleManager.listProfiles();
                  this.toast(ok ? "Deleted \"" + name + "\"" : "Couldn't delete \"" + name + "\"", !ok);
               } else {
                  this.pendingDelete = name;
                  this.pendingDeleteUntil = System.currentTimeMillis() + 3000L;
               }
            }
         );
         this.note(ctx, "Loading replaces your current modules and settings.", rx + 10.0F, by + 40.0F, rw - 20.0F);
      } else {
         this.detailHead(ctx, null, Icons.Type.GLOBE, accent(), "Share & load", "Codes for friends", rx, y, rw);
         float by = y + 92.0F;
         this.primaryButton(ctx, "cfg:sharebig", "Share My Config", true, rx + 9.0F, by, rw - 18.0F, 14.0F, usable, mx, my, this::shareMine);
         this.inputField(ctx, this.shareCode, "5-digit code", Icons.Type.KEY, rx + 9.0F, by + 19.0F, rw - 18.0F - 33.0F, 13.0F, usable, mx, my);
         this.actionRow2(
            ctx, "cfg:loadcode", Icons.Type.PLAY, -10628194, "Load", null, rx + rw - 9.0F - 30.0F, by + 19.0F, 30.0F, 13.0F, usable, mx, my, this::loadShared
         );
         float ny = by + 38.0F;
         if (ConfigShare.adminToken() != null) {
            this.inputField(ctx, this.postName, "Name for Community", Icons.Type.STAR, rx + 9.0F, ny, rw - 18.0F, 13.0F, usable, mx, my);
            this.actionRow2(
               ctx,
               "cfg:post",
               Icons.Type.STAR_FILLED,
               -19372,
               "Post to Community",
               null,
               rx + 9.0F,
               ny + 16.0F,
               rw - 18.0F,
               13.0F,
               usable,
               mx,
               my,
               () -> ShareActions.postCommunity(this.postName.getText(), (message, error) -> {
                  this.toast(message, error);
                  if (!error) {
                     this.postName.clear();
                     this.fetchCommunity();
                  }
               })
            );
            ny += 34.0F;
         }

         this.note(ctx, "Pick a config on the left to load or delete it.", rx + 10.0F, ny + 2.0F, rw - 20.0F);
      }
   }

   private void communityConfigs(
      DrawContext ctx, String q, float lx, float ly, float lw, float lh, NexonScreen.Area clip, float rx, float y, float rw, boolean usable, int mx, int my
   ) {
      List<ConfigShare.Community> list = new ArrayList<>();

      for (ConfigShare.Community c : this.community) {
         if (q.isEmpty() || c.name().toLowerCase(Locale.ROOT).contains(q) || c.description().toLowerCase(Locale.ROOT).contains(q)) {
            list.add(c);
         }
      }

      if (this.cfgSort == 0) {
         list.sort(Comparator.comparingInt(ConfigShare.Community::likes).reversed());
      } else {
         list.sort(Comparator.comparingLong(ConfigShare.Community::createdAt).reversed());
      }

      float rowH = 24.0F;
      float sc = this.listArea(ctx, "cfg:community", lx, ly, lw, lh, Math.max(1, list.size()) * (rowH + 2.0F));
      scissor(ctx, clip);
      float cy = ly - sc;
      if (list.isEmpty()) {
         float s = sz(0.45F);
         String msg = this.communityLoading ? "Loading..." : (q.isEmpty() ? "No community configs yet." : "Nothing matches.");
         Ui.text(ctx, text(msg, false), lx + 6.0F, cy + 8.0F, s, -10131602);
      }

      if (this.cfgSel == null && !list.isEmpty()) {
         this.cfgSel = list.get(0).id();
      }

      ConfigShare.Community chosen = null;
      int rank = 0;

      for (ConfigShare.Community cx : list) {
         rank++;
         boolean sel = cx.id().equals(this.cfgSel);
         if (sel) {
            chosen = cx;
         }

         int tint = tileTint(cx.icon());
         this.listRow(
            ctx,
            "cfg:c:" + cx.id(),
            rank,
            itemNamed(cx.icon()),
            null,
            tint,
            cx.name(),
            cx.description().isEmpty() ? null : cx.description(),
            likesText(cx.likes()),
            "Apply",
            sel,
            lx,
            cy,
            lw,
            rowH,
            clip,
            usable,
            mx,
            my,
            () -> this.cfgSel = cx.id(),
            () -> this.applyCommunity(cx)
         );
         cy += rowH + 2.0F;
      }

      ctx.disableScissor();
      if (chosen == null) {
         this.detailHead(ctx, null, Icons.Type.STAR, accent(), "Community", "Configs picked for everyone", rx, y, rw);
         this.note(ctx, this.communityLoading ? "Loading the community configs..." : "Nothing here yet.", rx + 10.0F, y + 96.0F, rw - 20.0F);
      } else {
         ConfigShare.Community cx = chosen;
         this.detailHead(ctx, itemNamed(cx.icon()), null, tileTint(cx.icon()), cx.name(), likesText(cx.likes()), rx, y, rw);
         float by = y + 86.0F;
         float bh = this.infoBox(ctx, cx.description(), rx + 9.0F, by, rw - 18.0F);
         by += bh + 6.0F;
         this.primaryButton(ctx, "cfg:apply", "Apply Config", true, rx + 9.0F, by, rw - 18.0F, 14.0F, usable, mx, my, () -> this.applyCommunity(cx));
         boolean isLiked = this.liked.contains(cx.id());
         this.actionRow2(
            ctx,
            "cfg:like",
            isLiked ? Icons.Type.STAR_FILLED : Icons.Type.STAR,
            isLiked ? -45203 : -10854551,
            isLiked ? "Liked" : "Like",
            String.valueOf(cx.likes()),
            rx + 9.0F,
            by + 19.0F,
            rw - 18.0F,
            14.0F,
            usable,
            mx,
            my,
            () -> ShareActions.like(cx, r -> {
               if (r[1] == 1) {
                  this.liked.add(cx.id());
               } else {
                  this.liked.remove(cx.id());
               }

               this.saveLiked();
               List<ConfigShare.Community> next = new ArrayList<>();

               for (ConfigShare.Community o : this.community) {
                  next.add(o.id().equals(cx.id()) ? o.withLikes(r[0]) : o);
               }

               this.community = next;
            }, (message, error) -> this.toast(message, error))
         );
         this.note(ctx, "Applying replaces your current modules and settings. Yours are saved first.", rx + 10.0F, by + 40.0F, rw - 20.0F);
      }
   }

   private static String likesText(int n) {
      return n + (n == 1 ? " like" : " likes");
   }

   private static int tileTint(String icon) {
      String i = icon == null ? "" : icon;
      if (i.contains("gold") || i.contains("totem")) {
         return -1525968;
      } else if (i.contains("emerald") || i.contains("slime")) {
         return -12723068;
      } else if (i.contains("diamond")) {
         return -11610400;
      } else if (i.contains("netherite") || i.contains("obsidian")) {
         return -9741446;
      } else if (i.contains("redstone") || i.contains("tnt") || i.contains("crystal")) {
         return -1743762;
      } else {
         return !i.contains("amethyst") && !i.contains("ender") ? accent() : -5669889;
      }
   }

   private void loadProfile(String name) {
      boolean ok = NexonClient.moduleManager.loadProfile(name);
      this.toast(ok ? "Loaded \"" + name + "\"" : "Couldn't load \"" + name + "\"", !ok);
   }

   private void applyCommunity(ConfigShare.Community c) {
      ShareActions.loadCommunity(c, (message, error) -> {
         this.toast(message, error);
         if (!error && NexonClient.moduleManager != null) {
            this.profiles = NexonClient.moduleManager.listProfiles();
         }
      });
   }

   private void themesPage(DrawContext ctx, float x, float y, boolean usable, int mx, int my) {
      this.pageTitle(ctx, "Themes", x, y);
      if (this.themeSel == null) {
         this.themeSel = UiSettings.theme;
      }

      float lx = x + 6.0F;
      float lw = 152.0F;
      float ly = y + 32.0F;
      float lh = 158.0F;
      NexonScreen.Area clip = new NexonScreen.Area(lx, ly, lw, lh);
      UiSettings.Theme[] all = UiSettings.Theme.values();
      float rowH = 22.0F;
      float sc = this.listArea(ctx, "themes", lx, ly, lw, lh, all.length * (rowH + 2.0F));
      scissor(ctx, clip);
      float cy = ly - sc;

      for (UiSettings.Theme t : all) {
         boolean sel = t == this.themeSel;
         String sub = t == UiSettings.theme ? "In use" : null;
         this.listRow(
            ctx,
            "th:" + t.name(),
            -1,
            null,
            Icons.Type.PALETTE,
            t.accent | 0xFF000000,
            t.label,
            t.tagline,
            sub,
            t == UiSettings.theme ? null : "Use",
            sel,
            lx,
            cy,
            lw,
            rowH,
            clip,
            usable,
            mx,
            my,
            () -> this.themeSel = t,
            () -> {
               UiSettings.chooseTheme(t);
               UiSounds.toggle(true);
            }
         );
         cy += rowH + 2.0F;
      }

      ctx.disableScissor();
      UiSettings.Theme t = this.themeSel;
      float rx = x + 166.0F;
      float rw = 134.0F;
      this.detailHead(ctx, null, Icons.Type.PALETTE, t.accent | 0xFF000000, t.label, t.tagline, rx, y, rw);
      float by = y + 94.0F;
      boolean inUse = t == UiSettings.theme;
      this.primaryButton(ctx, "th:use", inUse ? "In Use" : "Use Theme", !inUse, rx + 9.0F, by, rw - 18.0F, 14.0F, usable, mx, my, () -> {
         UiSettings.chooseTheme(t);
         UiSounds.toggle(true);
      });
      NexonScreen.Area full = new NexonScreen.Area(rx, y, rw, 196.0F);
      this.switchRow(
         ctx, "ui:themeModules", "Recolor modules", "Sus Chunk Finder, particles and Nexon-coloured effects follow the theme", UiSettings.themeModules, () -> {
            UiSettings.setThemeModules(!UiSettings.themeModules);
            UiSounds.toggle(UiSettings.themeModules);
         }, rx + 11.0F, by + 21.0F, rw - 22.0F, full, usable, mx, my
      );
      this.note(ctx, "The theme colours the menu, the HUD and (with Recolor modules on) the effects.", rx + 10.0F, by + 36.0F, rw - 20.0F);
   }

   private static HudModule hud() {
      if (NexonClient.moduleManager != null) {
         for (Module m : NexonClient.moduleManager.getModules()) {
            if (m instanceof HudModule h) {
               return h;
            }
         }
      }

      return null;
   }

   private void hudPage(DrawContext ctx, float x, float y, boolean usable, int mx, int my) {
      this.pageTitle(ctx, "HUD", x, y);
      HudModule h = hud();
      if (h != null) {
         NexonScreen.Area top = new NexonScreen.Area(x, y, 166.0F, 30.0F);
         float on = this.anim("pg:hudon", h.isEnabled() ? 1.0F : 0.0F, 16.0F);
         iosSwitch(ctx, x + 166.0F - 26.0F, y + 13.5F, 14.0F, 7.5F, on, 0.0F);
         if (usable) {
            this.hit(top, x + 166.0F - 30.0F, y + 9.0F, 22.0F, 16.0F, (b, px, py) -> {
               NexonClient.moduleManager.setEnabled(h, !h.isEnabled());
               UiSounds.toggle(h.isEnabled());
            });
         }

         String[] names = new String[]{"Watermark", "FPS", "Ping", "Time", "Coordinates", "Speed", "Module list"};
         BooleanSetting[] flags = new BooleanSetting[]{h.watermark, h.fps, h.ping, h.time, h.coords, h.speed, h.moduleList};
         Icons.Type[] icons = new Icons.Type[]{
            Icons.Type.STAR, Icons.Type.MONITOR, Icons.Type.GLOBE, Icons.Type.SUN, Icons.Type.MAP_PIN, Icons.Type.PLAY, Icons.Type.GRID
         };
         String[] subs = new String[]{
            "Time, fps and ping", "Frames per second", "Ping to the server", "Real or game time", "Where you are", "Blocks per second", "Modules that are on"
         };
         float lx = x + 6.0F;
         float lw = 152.0F;
         float ly = y + 32.0F;
         float lh = 158.0F;
         NexonScreen.Area clip = new NexonScreen.Area(lx, ly, lw, lh);
         float rowH = 21.0F;
         float sc = this.listArea(ctx, "hud", lx, ly, lw, lh, names.length * (rowH + 2.0F));
         scissor(ctx, clip);
         float cy = ly - sc;

         for (int i = 0; i < names.length; i++) {
            int idx = i;
            BooleanSetting f = flags[i];
            this.listRow(
               ctx,
               "hud:" + i,
               -1,
               null,
               icons[i],
               accent(),
               names[i],
               subs[i],
               null,
               f.get() ? "On" : "Off",
               i == this.hudPart,
               lx,
               cy,
               lw,
               rowH,
               clip,
               usable,
               mx,
               my,
               () -> this.hudPart = idx,
               () -> {
                  f.setValue(!f.get());
                  UiSounds.toggle(f.get());
                  NexonClient.moduleManager.save();
               }
            );
            cy += rowH + 2.0F;
         }

         ctx.disableScissor();
         float rx = x + 166.0F;
         float rw = 134.0F;
         int p = Math.max(0, Math.min(names.length - 1, this.hudPart));
         this.detailHead(ctx, null, icons[p], accent(), names[p], flags[p].get() ? "Showing" : "Hidden", rx, y, rw);
         NexonScreen.Area full = new NexonScreen.Area(rx, y, rw, 196.0F);
         float cx = rx + 11.0F;
         float cw = rw - 22.0F;
         float ry = y + 92.0F;
         BooleanSetting f = flags[p];
         this.switchRow(ctx, "hudp:show", "Show", null, f.get(), () -> {
            f.setValue(!f.get());
            UiSounds.toggle(f.get());
            NexonClient.moduleManager.save();
         }, cx, ry, cw, full, usable, mx, my);
         ry += 9.5F;
         if (p == 0) {
            this.setting(ctx, "HUD/" + h.watermarkStyle.getName(), h.watermarkStyle, cx, ry, cw, full, usable, mx, my);
            ry += 9.5F;
         } else if (p == 3) {
            this.setting(ctx, "HUD/" + h.clock.getName(), h.clock, cx, ry, cw, full, usable, mx, my);
            ry += 9.5F;
            this.setting(ctx, "HUD/" + h.twelveHour.getName(), h.twelveHour, cx, ry, cw, full, usable, mx, my);
            ry += 9.5F;
         } else if (p == 6) {
            this.setting(ctx, "HUD/" + h.listStyle.getName(), h.listStyle, cx, ry, cw, full, usable, mx, my);
            ry += 9.5F;
            if (!h.listStyle.is("Pills")) {
               this.setting(ctx, "HUD/" + h.listColor.getName(), h.listColor, cx, ry, cw, full, usable, mx, my);
               ry += 9.5F;
            }
         }

         this.setting(ctx, "HUD/" + h.opacity.getName(), h.opacity, cx, ry, cw, full, usable, mx, my);
         ry += 14.0F;
         this.note(ctx, "Open chat to drag any piece where you want it, and scroll on it to resize.", rx + 10.0F, ry + 3.0F, rw - 20.0F);
      }
   }

   private void settingsPage(DrawContext ctx, float x, float y, boolean usable, int mx, int my) {
      this.pageTitle(ctx, "Settings", x, y);
      String[] names = new String[]{"Appearance", "Sound", "Notifications", "Menu"};
      String[] subs = new String[]{"Blur, glow, animations", "Clicks and volume", "On/off cards", "Intro, menu key, layout"};
      Icons.Type[] icons = new Icons.Type[]{Icons.Type.PALETTE, Icons.Type.VOLUME, Icons.Type.BELL, Icons.Type.GEAR};
      float lx = x + 6.0F;
      float lw = 152.0F;
      float ly = y + 32.0F;
      NexonScreen.Area clip = new NexonScreen.Area(lx, ly, lw, 158.0F);
      float rowH = 22.0F;
      float cy = ly;

      for (int i = 0; i < names.length; i++) {
         int idx = i;
         this.listRow(
            ctx,
            "set:" + i,
            -1,
            null,
            icons[i],
            accent(),
            names[i],
            subs[i],
            null,
            null,
            i == this.setSection,
            lx,
            cy,
            lw,
            rowH,
            clip,
            usable,
            mx,
            my,
            () -> this.setSection = idx,
            null
         );
         cy += rowH + 2.0F;
      }

      float rx = x + 166.0F;
      float rw = 134.0F;
      int s = Math.max(0, Math.min(names.length - 1, this.setSection));
      float ts = sz(0.75F);
      Ui.text(ctx, text(names[s], true), rx + 11.0F, y + 12.0F, ts, -1);
      Ui.text(ctx, fit(subs[s], false, rw - 40.0F, sz(0.42F)), rx + 11.0F, y + 12.0F + 7.0F * ts + 3.0F, sz(0.42F), -6644573);
      NexonScreen.Area full = new NexonScreen.Area(rx, y, rw, 196.0F);
      float cx = rx + 11.0F;
      float cw = rw - 22.0F;
      float ry = y + 38.0F;
      float sw = 10.5F;
      float sl = 15.0F;
      switch (s) {
         case 0:
            this.switchRow(
               ctx, "ui:blur", "Background blur", "Blurs the game behind the menu (strength: Minecraft's Menu Background Blur)", UiSettings.menuBlur, () -> {
                  UiSettings.menuBlur = !UiSettings.menuBlur;
                  UiSounds.toggle(UiSettings.menuBlur);
                  UiSettings.save();
               }, cx, ry, cw, full, usable, mx, my
            );
            ry += sw;
            this.switchRow(ctx, "ui:glow", "Glow", "Soft coloured light on switches and buttons that are on", UiSettings.menuGlow, () -> {
               UiSettings.menuGlow = !UiSettings.menuGlow;
               UiSounds.toggle(UiSettings.menuGlow);
               UiSettings.save();
            }, cx, ry, cw, full, usable, mx, my);
            ry += sw;
            this.switchRow(ctx, "ui:anim", "Animations", "Fades, slides and easing", UiSettings.animations, () -> {
               UiSettings.animations = !UiSettings.animations;
               UiSounds.toggle(UiSettings.animations);
               UiSettings.save();
            }, cx, ry, cw, full, usable, mx, my);
            ry += sw;
            this.chipRow(
               ctx,
               "ui:font",
               "Font",
               "Menu and notification cards: Minecraft's own, or smooth Inter or Xuong",
               Icons.Type.STAR,
               UiSettings.font.label,
               false,
               b -> {
                  UiSettings.font = UiSettings.font.next();
                  FITTED.clear();
                  UiSounds.click();
                  UiSettings.save();
               },
               cx,
               ry,
               cw,
               full,
               usable,
               mx,
               my
            );
            ry += sw;
            this.switchRow(ctx, "ui:ambient", "Background glow", "Soft lights in the theme colour drifting behind the menu", UiSettings.ambientGlow, () -> {
               UiSettings.ambientGlow = !UiSettings.ambientGlow;
               UiSounds.toggle(UiSettings.ambientGlow);
               UiSettings.save();
            }, cx, ry, cw, full, usable, mx, my);
            ry += sw;
            this.switchRow(
               ctx,
               "ui:frost",
               "Frosted HUD glass",
               "Blurs the game behind HUD and notification cards. Looks great, costs FPS on weaker PCs",
               UiSettings.frostedGlass,
               () -> {
                  UiSettings.frostedGlass = !UiSettings.frostedGlass;
                  UiSounds.toggle(UiSettings.frostedGlass);
                  UiSettings.save();
               },
               cx,
               ry,
               cw,
               full,
               usable,
               mx,
               my
            );
            ry += sw;
            this.slider(
               ctx,
               "ui:dim",
               "Background dim",
               null,
               Math.round(UiSettings.backgroundDim * 100.0F) + "%",
               UiSettings.backgroundDim / 0.7F,
               f -> UiSettings.backgroundDim = 0.7F * (float)f,
               UiSettings::save,
               cx,
               ry,
               cw,
               full,
               usable,
               mx,
               my
            );
            break;
         case 1:
            this.switchRow(ctx, "ui:sounds", "Interface sounds", "Clicks, toggles and chimes", UiSettings.sounds, () -> {
               UiSettings.sounds = !UiSettings.sounds;
               UiSounds.toggle(UiSettings.sounds);
               UiSettings.save();
            }, cx, ry, cw, full, usable, mx, my);
            ry += sw;
            this.slider(
               ctx,
               "ui:volume",
               "Volume",
               null,
               Math.round(UiSettings.soundVolume * 100.0F) + "%",
               UiSettings.soundVolume,
               f -> UiSettings.soundVolume = Math.round((float)f * 20.0F) / 20.0F,
               () -> {
                  UiSettings.save();
                  UiSounds.click();
               },
               cx,
               ry,
               cw,
               full,
               usable,
               mx,
               my
            );
            break;
         case 2:
            this.switchRow(ctx, "ui:toggles", "Module notifications", "A card whenever you switch a module on or off", UiSettings.toggleNotifications, () -> {
               UiSettings.toggleNotifications = !UiSettings.toggleNotifications;
               UiSounds.toggle(UiSettings.toggleNotifications);
               UiSettings.save();
            }, cx, ry, cw, full, usable, mx, my);
            ry += sw;
            this.note(ctx, "Open chat to drag the notification cards anywhere, and scroll on them to resize.", cx - 1.0F, ry + 3.0F, cw);
            break;
         default:
            this.switchRow(ctx, "ui:locked", "Show locked modules", "List modules still being worked on", UiSettings.showLockedModules, () -> {
               UiSettings.showLockedModules = !UiSettings.showLockedModules;
               UiSounds.toggle(UiSettings.showLockedModules);
               UiSettings.save();
            }, cx, ry, cw, full, usable, mx, my);
            ry += sw;
            this.switchRow(ctx, "ui:intro", "Startup intro", "Play the Nexon intro on launch", UiSettings.startupIntro, () -> {
               UiSettings.startupIntro = !UiSettings.startupIntro;
               UiSounds.toggle(UiSettings.startupIntro);
               UiSettings.save();
            }, cx, ry, cw, full, usable, mx, my);
            ry += sw;
            boolean listening = this.bindingMenuKey;
            this.chipRow(
               ctx,
               "ui:menukey",
               "Menu key",
               "The key that opens this menu",
               Icons.Type.KEY,
               listening ? "Press a key" : keyName(KeybindHandler.openGuiKeyCode()),
               listening,
               b -> {
                  this.bindingModule = null;
                  this.bindingSetting = null;
                  this.bindingMenuKey = true;
               },
               cx,
               ry,
               cw,
               full,
               usable,
               mx,
               my
            );
            ry += sw;
            float shownScale = this.pendingMenuScale != null ? this.pendingMenuScale : UiSettings.menuScale;
            this.slider(
               ctx,
               "ui:menuscale",
               "Menu size",
               "Make the whole menu bigger or smaller",
               Math.round(shownScale * 100.0F) + "%",
               (shownScale - 0.8F) / 0.5F,
               f -> this.pendingMenuScale = Math.round((0.8F + 0.5F * (float)f) * 20.0F) / 20.0F,
               () -> {
                  if (this.pendingMenuScale != null) {
                     UiSettings.menuScale = this.pendingMenuScale;
                  }

                  this.pendingMenuScale = null;
                  UiSettings.save();
               },
               cx,
               ry,
               cw,
               full,
               usable,
               mx,
               my
            );
            ry += sl + 3.0F;
            this.primaryButton(ctx, "ui:layout", "Reset Layout", true, cx, ry, cw, 13.0F, usable, mx, my, () -> {
               MenuStyle.resetLayout();
               this.toast("Panels put back in place", false);
            });
            this.note(ctx, "Middle-click a module to set its key. Type to search, Enter switches the top result.", cx - 1.0F, ry + 17.0F, cw);
      }
   }

   private void saveProfile() {
      String name = ModuleManager.cleanProfileName(this.profileName.getText());
      if (name == null) {
         this.toast("Type a name for the config first", true);
         this.profileName.setFocused(true);
      } else {
         boolean ok = NexonClient.moduleManager.saveProfile(name);
         this.profiles = NexonClient.moduleManager.listProfiles();
         this.profileName.clear();
         this.profileName.setFocused(false);
         this.toast(ok ? "Saved \"" + name + "\"" : "Couldn't save \"" + name + "\"", !ok);
      }
   }

   private void shareMine() {
      ShareActions.share((message, error) -> this.toast(message, error));
   }

   private void loadShared() {
      ShareActions.load(this.shareCode.getText(), (message, error) -> {
         this.toast(message, error);
         if (!error) {
            this.shareCode.clear();
            this.profiles = NexonClient.moduleManager.listProfiles();
         }
      });
      this.shareCode.setFocused(false);
   }

   private void beginEdit(StringSetting setting) {
      this.editingSetting = setting;
      this.settingField.setText(setting.get());
      this.settingField.setFocused(true);
   }

   private void commitEdit() {
      if (this.editingSetting != null) {
         this.editingSetting.setValue(this.settingField.getText());
         this.editingSetting = null;
         this.settingField.setFocused(false);
         NexonClient.moduleManager.save();
      }
   }

   private void cancelEdit() {
      this.editingSetting = null;
      this.settingField.setFocused(false);
   }

   private void setTooltip(String txt, float x, float y) {
      this.tooltip = txt;
      this.tooltipX = x;
      this.tooltipY = y;
   }

   private void toast(String message, boolean error) {
      this.toast = message;
      this.toastError = error;
      this.toastAt = System.currentTimeMillis();
   }

   private void renderTooltip(DrawContext ctx) {
      if (this.tooltip != null && !this.tooltip.equals(this.shownTooltip)) {
         this.shownTooltip = this.tooltip;
         this.tooltipAnim = 0.0F;
      }

      this.tooltipAnim = Ui.approach(this.tooltipAnim, this.tooltip != null ? 1.0F : 0.0F, this.dt, this.tooltip != null ? 14.0F : 20.0F);
      if (this.shownTooltip != null && !(this.tooltipAnim < 0.02F)) {
         float s = sz(0.42F);
         List<String> lines = wrap(this.shownTooltip, 120.0F, s);
         float lh = 9.0F * s + 1.5F;
         float widest = 0.0F;

         for (String l : lines) {
            widest = Math.max(widest, (float)Ui.width(text(l, false), s));
         }

         float w = widest + 9.0F;
         float h = lines.size() * lh + 5.0F;
         float x = Math.max(3.0F, Math.min(this.width - w - 3.0F, this.tooltipX));
         float y = Math.max(3.0F, Math.min(this.height - h - 3.0F, this.tooltipY)) + (1.0F - this.tooltipAnim) * 2.0F;
         this.withAlpha(this.tooltipAnim, () -> {
            Glass.shadow(ctx, x, y, w, h, 3.5F, 1.0F);
            Ui.round(ctx, x, y, w, h, 3.5F, Colors.withAlpha(-15724009, 0.96F));
            Ui.outline(ctx, x, y, w, h, 3.5F, Colors.withAlpha(16777215, 0.12F));
            float ly = y + 2.5F;

            for (String l : lines) {
               Ui.text(ctx, text(l, false), x + 4.5F, mid(ly, lh, s), s, -1447444);
               ly += lh;
            }
         });
      }
   }

   private static List<String> wrap(String txt, float maxW, float scale) {
      List<String> out = new ArrayList<>();
      StringBuilder line = new StringBuilder();

      for (String word : txt.split(" ")) {
         String next = line.length() == 0 ? word : line + " " + word;
         if (line.length() > 0 && Ui.width(text(next, false), scale) > maxW) {
            out.add(line.toString());
            line = new StringBuilder(word);
         } else {
            line = new StringBuilder(next);
         }
      }

      if (line.length() > 0) {
         out.add(line.toString());
      }

      return out;
   }

   private void renderToast(DrawContext ctx, float sw, float sh) {
      if (this.toast != null) {
         long age = System.currentTimeMillis() - this.toastAt;
         if (age > 2600L) {
            this.toast = null;
         } else {
            float in = Ui.easeOut(Math.min(1.0F, (float)age / 260.0F));
            float out = age > 2200L ? 1.0F - (float)(age - 2200L) / 400.0F : 1.0F;
            float s = sz(0.44F);
            Text t = text(this.toast, false);
            float h = 12.0F;
            float w = Ui.width(t, s) + 18.0F;
            float x = (sw - w) / 2.0F;
            float y = 22.0F - (1.0F - in) * 6.0F;
            int color = this.toastError ? -1743762 : -10628194;
            this.withAlpha(in * out, () -> {
               if (UiSettings.menuGlow) {
                  Glass.bloom(ctx, x, y, w, h, color, 0.14F);
               }

               Glass.capsule(ctx, x, y, w, h, Math.min(1.0F, glassOpacity() + 0.2F), true);
               Gfx.circle(ctx, x + 6.5F, y + h / 2.0F, 1.8F, color);
               Ui.text(ctx, t, x + 11.5F, mid(y, h, s), s, -1447444);
               float left = Math.max(0.0F, 1.0F - (float)age / 2200.0F);
               if (left > 0.0F) {
                  Ui.round(ctx, x + 6.0F, y + h - 1.6F, (w - 12.0F) * left, 0.8F, 0.4F, Colors.withAlpha(color, 0.6F));
               }
            });
         }
      }
   }

   private static String[] keys(Module m) {
      return KEYS.computeIfAbsent(m, k -> new String[]{"gl:open:" + k.getName(), "gl:hover:" + k.getName(), "gl:on:" + k.getName()});
   }

   private static List<Setting<?>> editableSettings(Module m) {
      List<Setting<?>> list = new ArrayList<>();

      for (Setting<?> s : m.getSettings()) {
         if (s != m.keybind && s.isVisible()) {
            list.add(s);
         }
      }

      return list;
   }

   static String keyName(int key) {
      if (key <= 0) {
         return "None";
      } else {
         String mouse = Keys.mouseName(key);
         if (mouse != null) {
            return mouse;
         } else {
            String special = switch (key) {
               case 32 -> "SPACE";
               case 257 -> "ENTER";
               case 258 -> "TAB";
               case 260 -> "INS";
               case 261 -> "DEL";
               case 262 -> "RIGHT";
               case 263 -> "LEFT";
               case 264 -> "DOWN";
               case 265 -> "UP";
               case 266 -> "PGUP";
               case 267 -> "PGDN";
               case 268 -> "HOME";
               case 269 -> "END";
               case 280 -> "CAPS";
               case 340 -> "LSHIFT";
               case 341 -> "LCTRL";
               case 342 -> "LALT";
               case 344 -> "RSHIFT";
               case 345 -> "RCTRL";
               case 346 -> "RALT";
               default -> null;
            };
            if (special != null) {
               return special;
            } else if (key >= 290 && key <= 314) {
               return "F" + (key - 290 + 1);
            } else if (key >= 320 && key <= 329) {
               return "NUM" + (key - 320);
            } else {
               String glfw = GLFW.glfwGetKeyName(key, 0);
               return glfw != null ? glfw.toUpperCase(Locale.ROOT) : "KEY " + key;
            }
         }
      }
   }

   private static Text text(String s, boolean bold) {
      MutableText t = Text.literal(s);
      return ClientFont.apply(t);
   }

   private static float sz(float target) {
      float gs = Math.max(1.0F, Gfx.scale());
      int k = Math.max(2, Math.round(target * gs));
      if (k / gs < target * 0.8F) {
         k++;
      }

      return k / gs;
   }

   private static float mid(float y, float h, float s) {
      return y + h / 2.0F - 3.5F * s;
   }

   private static Text fit(String s, boolean bold, float maxW, float scale) {
      String key = (bold ? "b" : "n") + ClientFont.key() + ":" + Math.round(maxW * 4.0F) + ":" + Math.round(scale * 100.0F) + ":" + s;
      Text cached = FITTED.get(key);
      if (cached != null) {
         return cached;
      } else {
         Text out = text(s, bold);
         if (Ui.width(out, scale) > maxW) {
            String cut = s;

            while (cut.length() > 1 && Ui.width(text(cut + "..", bold), scale) > maxW) {
               cut = cut.substring(0, cut.length() - 1);
            }

            out = text(cut.trim() + "..", bold);
         }

         if (FITTED.size() > 4000) {
            FITTED.clear();
         }

         FITTED.put(key, out);
         return out;
      }
   }

   private static int accent() {
      return Ui.ACCENT | 0xFF000000;
   }

   private static int switchOn() {
      return UiSettings.theme.monochrome ? -4604217 : accent();
   }

   private static int knobOn() {
      return UiSettings.theme.monochrome ? -15395044 : -1;
   }

   private static int onText() {
      return UiSettings.theme.monochrome ? -1 : Ui.lerp(accent(), -1, 0.35F);
   }

   private static float glassOpacity() {
      return 0.42299998F;
   }

   private static Icons.Type icon(String category) {
      return switch (category) {
         case "COMBAT" -> Icons.Type.SWORDS;
         case "DONUT" -> Icons.Type.DONUT;
         case "VISUALS" -> Icons.Type.EYE;
         case "RENDER" -> Icons.Type.CUBE;
         case "MISC" -> Icons.Type.WRENCH;
         case "AC OFF" -> Icons.Type.SHIELD;
         default -> Icons.Type.HEXAGON;
      };
   }

   private static String title(String category) {
      if (category.equals("AC OFF")) {
         return "AC Off";
      } else {
         String lower = category.toLowerCase(Locale.ROOT);
         return lower.isEmpty() ? lower : Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
      }
   }

   private static void scissor(DrawContext ctx, NexonScreen.Area a) {
      ctx.enableScissor((int)Math.floor(a.x()), (int)Math.floor(a.y()), (int)Math.ceil(a.x() + a.w()), (int)Math.ceil(a.y() + a.h()));
   }

   private void pressHeader(String key, double px, double py, float x, float y) {
      this.press = key;
      this.pressX = (float)px;
      this.pressY = (float)py;
      this.startX = x;
      this.startY = y;
      this.dragging = false;
      MenuStyle.toFront(key);
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      int button = click.button();
      if (button == 0 || this.bindingModule == null && this.bindingSetting == null) {
         if (button == 2 && this.hoverModule != null && this.page == null && this.interactive()) {
            this.commitEdit();
            this.bindingSetting = null;
            this.bindingMenuKey = false;
            this.bindingModule = this.hoverModule;
            UiSounds.click();
            this.toast("Press a key or mouse button for " + this.hoverModule.getName() + " (Esc clears it)", false);
            return true;
         } else if (button != 0 && button != 1) {
            return super.mouseClicked(click, doubled);
         } else {
            this.commitEdit();
            this.bindingModule = null;
            this.bindingSetting = null;
            this.bindingMenuKey = false;
            this.search.setFocused(false);
            this.profileName.setFocused(false);
            this.shareCode.setFocused(false);
            this.pageSearch.setFocused(false);
            this.postName.setFocused(false);
            boolean handled = this.dispatchClick(click.x(), click.y(), button);
            return handled || super.mouseClicked(click, doubled);
         }
      } else {
         int code = Keys.mouse(button);
         String bound;
         if (this.bindingSetting != null) {
            this.bindingSetting.setValue(code);
            bound = this.bindingSetting.getName();
         } else {
            this.bindingModule.keybind.setValue(code);
            bound = this.bindingModule.getName();
         }

         this.bindingModule = null;
         this.bindingSetting = null;
         this.justBound = false;
         NexonClient.moduleManager.save();
         UiSounds.click();
         this.toast(bound + " on " + keyName(code), false);
         return true;
      }
   }

   @Override
   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      if (this.press != null) {
         float mx = (float)this.ux(click.x());
         float my = (float)this.ux(click.y());
         if (!this.dragging && Math.abs(mx - this.pressX) + Math.abs(my - this.pressY) > 3.0F) {
            this.dragging = true;
         }

         if (this.dragging) {
            MenuStyle.setPos(this.press, this.startX + mx - this.pressX, this.startY + my - this.pressY);
         }

         return true;
      } else if (this.dragTo != null) {
         this.dragTo.accept(this.ux(click.x()));
         return true;
      } else {
         return super.mouseDragged(click, offsetX, offsetY);
      }
   }

   @Override
   public boolean mouseReleased(Click click) {
      if (this.press != null) {
         String key = this.press;
         this.press = null;
         if (this.dragging) {
            this.dragging = false;
            MenuStyle.save();
         } else {
            MenuStyle.toggleFold(key);
            UiSounds.click();
         }

         return true;
      } else if (this.dragTo != null) {
         if (this.dragEnd != null) {
            this.dragEnd.run();
         }

         this.dragKey = null;
         this.dragTo = null;
         this.dragEnd = null;
         return true;
      } else {
         return super.mouseReleased(click);
      }
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      double x = this.ux(mouseX);
      double y = this.ux(mouseY);
      float[] pr = this.popRect;
      if (pr != null && Ui.inside(x, y, pr[0], pr[1], pr[2], pr[3])) {
         float[] lr = this.listRect;
         if (lr != null && this.listKey != null && Ui.inside(x, y, lr[0], lr[1], lr[2] + 4.0F, lr[3])) {
            float next = this.pageScroll.getOrDefault(this.listKey, 0.0F) - (float)verticalAmount * 14.0F;
            this.pageScroll.put(this.listKey, Math.max(0.0F, Math.min(this.listMax, next)));
         }

         return true;
      } else {
         for (int i = MenuStyle.ORDER.size() - 1; i >= 0; i--) {
            String k = MenuStyle.ORDER.get(i);
            float[] r = this.rects.get(k);
            if (r != null && Ui.inside(x, y, r[0], r[1], r[2], r[3])) {
               MenuStyle.SCROLL.merge(k, (float)(-verticalAmount * 14.0), Float::sum);
               return true;
            }
         }

         return true;
      }
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      int key = input.key();
      int mods = input.modifiers();
      this.justBound = this.bindingModule != null || this.bindingSetting != null || this.bindingMenuKey;
      if (this.bindingMenuKey) {
         this.bindingMenuKey = false;
         if (key != 256) {
            KeybindHandler.setOpenGuiKey(key);
            this.toast("Menu key set to " + keyName(key), false);
         }

         return true;
      } else if (this.bindingSetting != null) {
         boolean clear = key == 256 || key == 259 || key == 261;
         this.bindingSetting.setValue(clear ? -1 : key);
         this.bindingSetting = null;
         NexonClient.moduleManager.save();
         return true;
      } else if (this.bindingModule != null) {
         boolean clear = key == 256 || key == 259 || key == 261;
         this.bindingModule.keybind.setValue(clear ? -1 : key);
         this.toast(this.bindingModule.getName() + (clear ? ": key cleared" : " on " + keyName(key)), false);
         this.bindingModule = null;
         NexonClient.moduleManager.save();
         return true;
      } else if (this.editingSetting != null) {
         if (key == 257 || key == 335) {
            this.commitEdit();
         } else if (key == 256) {
            this.cancelEdit();
         } else {
            this.settingField.keyPressed(key, mods);
         }

         return true;
      } else if (!this.pageSearch.isFocused() && !this.postName.isFocused()) {
         if (this.profileName.isFocused()) {
            if (key == 257 || key == 335) {
               this.saveProfile();
               if (!this.profileName.isFocused()) {
                  this.cfgNew = false;
               }
            } else if (key == 256) {
               this.profileName.setFocused(false);
            } else {
               this.profileName.keyPressed(key, mods);
            }

            return true;
         } else if (this.shareCode.isFocused()) {
            if (key == 257 || key == 335) {
               this.loadShared();
            } else if (key == 256) {
               this.shareCode.setFocused(false);
            } else {
               this.shareCode.keyPressed(key, mods);
            }

            return true;
         } else if (this.colorPickerOpen()) {
            return super.keyPressed(input);
         } else {
            if (this.search.isFocused() || !this.search.isEmpty()) {
               if (key == 256) {
                  this.search.clear();
                  this.search.setFocused(false);
                  return true;
               }

               if (key == 257 || key == 335) {
                  Module top = this.topResult;
                  if (top != null && !this.search.isEmpty() && NexonClient.moduleManager != null) {
                     NexonClient.moduleManager.setEnabled(top, !top.isEnabled());
                     UiSounds.toggle(top.isEnabled());
                     if (top.isEnabled()) {
                        this.shineAt.put(top.getName(), System.currentTimeMillis());
                     }

                     this.toast(top.getName() + (top.isEnabled() ? " on" : " off"), false);
                     return true;
                  }

                  this.search.setFocused(false);
                  return true;
               }

               if (this.search.isFocused() && this.search.keyPressed(key, mods)) {
                  return true;
               }
            }

            if (key == 256) {
               if (this.page != null) {
                  this.page = null;
                  return true;
               } else {
                  this.close();
                  return true;
               }
            } else if (key == 70 && (mods & 10) != 0) {
               this.search.setFocused(true);
               return true;
            } else {
               return super.keyPressed(input);
            }
         }
      } else {
         TextField f = this.pageSearch.isFocused() ? this.pageSearch : this.postName;
         if (key != 256 && key != 257 && key != 335) {
            f.keyPressed(key, mods);
         } else {
            f.setFocused(false);
         }

         return true;
      }
   }

   @Override
   public boolean charTyped(CharInput input) {
      int c = input.codepoint();
      if (this.justBound || this.bindingModule != null || this.bindingSetting != null || this.bindingMenuKey) {
         this.justBound = false;
         return true;
      } else if (this.editingSetting != null) {
         return this.settingField.charTyped(c);
      } else if (this.pageSearch.isFocused()) {
         return this.pageSearch.charTyped(c);
      } else if (this.postName.isFocused()) {
         return this.postName.charTyped(c);
      } else if (this.profileName.isFocused()) {
         return this.profileName.charTyped(c);
      } else if (this.shareCode.isFocused()) {
         return this.shareCode.charTyped(c);
      } else if (this.search.isFocused()) {
         return this.search.charTyped(c);
      } else if (Character.isLetterOrDigit(c) && "Configs".equals(this.page)) {
         this.pageSearch.setFocused(true);
         return this.pageSearch.charTyped(c);
      } else if (Character.isLetterOrDigit(c) && this.page == null) {
         this.search.setFocused(true);
         return this.search.charTyped(c);
      } else {
         return super.charTyped(input);
      }
   }

   @Override
   public void removed() {
      this.commitEdit();
      if (NexonClient.moduleManager != null) {
         NexonClient.moduleManager.save();
      }

      super.removed();
   }
}
