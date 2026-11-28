package dev.sober.gui;

import dev.sober.SoberClient;
import dev.sober.module.Module;
import dev.sober.modules.AntiCheat;
import dev.sober.modules.ChunkFinder;
import dev.sober.modules.Freecam;
import dev.sober.modules.Freelook;
import dev.sober.modules.Hotkeys;
import dev.sober.modules.Hud;
import dev.sober.modules.InventoryHud;
import dev.sober.modules.MediaHider;
import dev.sober.modules.SpotifyPlayer;
import dev.sober.modules.StaffLive;
import dev.sober.modules.SusChunk;
import dev.sober.modules.Zoom;
import dev.sober.util.StaffList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.io.InputStream;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Matrix3x2fStack;
import org.lwjgl.glfw.GLFW;

public final class HudRenderer {
   private static final int TEXT = -723723;
   private static final int MUTED = -5329226;
   private static final Map<Module, Float> PROGRESS = new HashMap<>();
   private static final Map<String, Float> KEYS = new HashMap<>();
   private static final int EDGE = 5;
   private static final int SPACING = 4;
   private static final int SNAP = 4;
   private static final EnumMap<HudLayout.Element, HudLayout.Box> SHOWN = new EnumMap<>(HudLayout.Element.class);
   private static final Identifier TOGIS = Identifier.of("sober", "dynamic/togis_keyboard");
   private static final int TOGIS_W = 186;
   private static final int TOGIS_H = 141;
   private static boolean togisLoaded;
   private static boolean togisReady;
   private static final int[][] TOGIS_KEYS = togisKeys();
   private static final Map<Integer, Float> TOGIS_GLOW = new HashMap<>();
   private static long togisFrame = System.nanoTime();
   private static long lastKeysFrame = System.nanoTime();
   private static long lastFrame = System.nanoTime();
   private static HudLayout.Element dragging;
   private static int grabX;
   private static int grabY;
   private static int guideX = -1;
   private static int guideY = -1;
   private static float hudScale = 1.0F;
   private static float tickProgress = 1.0F;
   private static float blueprint;
   private static final Style HUD_FONT = Style.EMPTY.withFont(Fonts.Family.Montserrat.font(Fonts.Weight.Bold));
   private static final String HUD_FILE = "geist-semibold.ttf";
   private static final float HUD_EM = 8.6F;
   private static final float HEADER_EM = 7.2F;
   private static final float HEADER_TRACK = 0.18F;
   private static final float HEADER_LOGO = 7.0F;
   private static final float BRAND_LOGO = 9.5F;
   private static final String BRAND_LEFT = "SOBER";
   private static final String BRAND_RIGHT = "CLIENT";
   private static final int BRAND_SOBER = -5329226;
   private static final float BRAND_EM = 7.2F;
   private static final float BRAND_TRACK = 0.3F;
   private static ItemStack overworldIcon;
   private static ItemStack netherIcon;
   private static ItemStack endIcon;
   private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm");
   private static final Set<String> PURPLE_STAR = Set.of("owen1212055", "archivepedro", "evify", "0g9");
   private static final int ARMOR_W = 128;
   private static final int ARMOR_H = 49;
   private static final EquipmentSlot[] ARMOR_SLOTS = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private static final float ARMOR_EM = 7.0F;

   private HudRenderer() {
   }

   private static void blueprint(DrawContext context, MinecraftClient mc, float scale, float alpha) {
      Window window = mc.getWindow();
      float factor = window.getScaleFactor();
      int width = window.getFramebufferWidth();
      int height = window.getFramebufferHeight();
      int cell = Math.max(8, Math.round(18.0F * scale * factor));
      int cx = width / 2;
      int cy = height / 2;
      int minor = MenuKit.alpha(616555519, alpha);
      int major = MenuKit.alpha(1388307455, alpha);
      int center = MenuKit.alpha(-1929379841, alpha);
      Matrix3x2fStack matrices = context.getMatrices();
      matrices.pushMatrix();
      matrices.scale(1.0F / factor, 1.0F / factor);
      context.fill(0, 0, width, height, MenuKit.alpha(772435199, alpha));

      for (int k = -(cx / cell); cx + k * cell < width; k++) {
         int x = cx + k * cell;
         context.fill(x, 0, x + 1, height, k == 0 ? center : (k % 4 == 0 ? major : minor));
      }

      for (int k = -(cy / cell); cy + k * cell < height; k++) {
         int y = cy + k * cell;
         context.fill(0, y, width, y + 1, k == 0 ? center : (k % 4 == 0 ? major : minor));
      }

      matrices.popMatrix();
   }

   private static Hud hud() {
      return SoberClient.MODULES.get(Hud.class);
   }

   public static float uiScale(DrawContext context) {
      return Math.max(0.3F, context.getScaledWindowHeight() / 540.0F);
   }

   public static void render(DrawContext context, RenderTickCounter tickCounter) {
      MinecraftClient mc = MinecraftClient.getInstance();
      float delta = frameDelta();
      tickProgress = tickCounter.getTickProgress(true);
      Backdrop.capture(mc);
      MediaHider.coverHotbar(context);
      if (!(mc.currentScreen instanceof ModuleMenu)) {
         Hud hud = hud();
         boolean cards = hud != null && hud.isActive() && !mc.options.hudHidden && mc.player != null && !mc.getDebugHud().shouldShowDebugHud();
         boolean standalone = !cards && hud != null && !mc.options.hudHidden && mc.player != null && !mc.getDebugHud().shouldShowDebugHud();
         boolean editing = (cards || standalone) && mc.currentScreen instanceof ChatScreen && hud.chatEditing.get();
         float scale = uiScale(context);
         hudScale = scale;
         int sw = Math.round(context.getScaledWindowWidth() / scale);
         int sh = Math.round(context.getScaledWindowHeight() / scale);
         if (!editing) {
            endDrag();
         }

         blueprint = MenuKit.approach(blueprint, editing ? 1.0F : 0.0F, 12.0F, delta);
         if (blueprint > 0.01F) {
            blueprint(context, mc, scale, blueprint);
         }

         context.getMatrices().pushMatrix();
         context.getMatrices().scale(scale, scale);
         if (editing) {
            updateDrag(mc, hud, sw, sh);
         }

         if (cards) {
            renderCards(context, hud, sw, sh, editing, delta, false);
         } else if (standalone) {
            renderCards(context, hud, sw, sh, editing, delta, true);
         } else {
            SHOWN.clear();
         }

         boolean hintsShown = !mc.options.hudHidden && mc.player != null;
         Freelook freelook = SoberClient.MODULES.get(Freelook.class);
         float hintAlpha = freelook != null && hintsShown ? freelook.hint() : 0.0F;
         if (hintAlpha > 0.01F) {
            cameraHint(context, sw, hintAlpha, "FREELOOK", freelook.getInfoString());
         }

         Freecam freecam = SoberClient.MODULES.get(Freecam.class);
         float camAlpha = freecam != null && hintsShown ? freecam.hint() : 0.0F;
         if (camAlpha > 0.01F) {
            cameraHint(context, sw, camAlpha, "FREECAM", freecam.getInfoString());
         }

         Zoom zoom = SoberClient.MODULES.get(Zoom.class);
         float zoomAlpha = zoom != null && hintsShown && !(hintAlpha > 0.01F) && !(camAlpha > 0.01F) ? zoom.hint() : 0.0F;
         if (zoomAlpha > 0.01F) {
            cameraHint(context, sw, zoomAlpha, "ZOOM", zoom.getInfoString());
         }

         if (editing) {
            context.createNewRootLayer();
            drawEditing(context, mc, sw, sh);
         }

         context.getMatrices().popMatrix();
         if (!mc.options.hudHidden) {
            context.createNewRootLayer();
            Notifications.render(context);
         }
      }
   }

   private static boolean chatEditing(MinecraftClient mc) {
      Hud hud = hud();
      return hud != null
         && hud.chatEditing.get()
         && !mc.options.hudHidden
         && mc.player != null
         && mc.currentScreen instanceof ChatScreen
         && !mc.getDebugHud().shouldShowDebugHud();
   }

   private static HudLayout.Element shownAt(double x, double y) {
      HudLayout.Element[] values = HudLayout.Element.values();

      for (int i = values.length - 1; i >= 0; i--) {
         HudLayout.Box box = SHOWN.get(values[i]);
         if (box != null && box.contains(x, y)) {
            return values[i];
         }
      }

      return null;
   }

   private static boolean inChatField(MinecraftClient mc, double guiY) {
      return guiY >= mc.getWindow().getScaledHeight() - 14;
   }

   public static boolean chatPress(double guiX, double guiY, int button) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (chatEditing(mc) && !inChatField(mc, guiY)) {
         double x = guiX / hudScale;
         double y = guiY / hudScale;
         HudLayout.Element element = shownAt(x, y);
         if (element == null) {
            return false;
         }

         if (element == HudLayout.Element.SPOTIFY && button == 0) {
            HudLayout.Box spotify = SHOWN.get(element);
            if (spotify != null && SpotifyPanel.INSTANCE.press((x - spotify.x()) / spotify.scale(), (y - spotify.y()) / spotify.scale())) {
               return true;
            }
         }

         if (button == 1) {
            HudLayout.resetScale(element);
            HudLayout.save();
            UiSounds.click();
            return true;
         }

         if (button != 0) {
            return false;
         }

         HudLayout.Box box = SHOWN.get(element);
         dragging = element;
         grabX = (int)Math.round(x) - box.x();
         grabY = (int)Math.round(y) - box.y();
         UiSounds.click();
         return true;
      } else {
         return false;
      }
   }

   public static boolean chatScroll(double guiX, double guiY, double amount) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (chatEditing(mc) && !inChatField(mc, guiY) && amount != 0.0) {
         HudLayout.Element element = shownAt(guiX / hudScale, guiY / hudScale);
         if (element == null) {
            return false;
         }

         HudLayout.scale(element, 0.05F * (float)Math.signum(amount));
         HudLayout.save();
         UiSounds.key(0.3F);
         return true;
      } else {
         return false;
      }
   }

   private static void endDrag() {
      if (dragging != null) {
         dragging = null;
         guideX = -1;
         guideY = -1;
         HudLayout.save();
      }
   }

   private static void updateDrag(MinecraftClient mc, Hud hud, int sw, int sh) {
      if (dragging != null) {
         if (GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), 0) != 1) {
            endDrag();
         } else {
            HudLayout.Box box = SHOWN.get(dragging);
            if (box != null) {
               int x = (int)Math.round(mc.mouse.getScaledX(mc.getWindow()) / hudScale) - grabX;
               int y = (int)Math.round(mc.mouse.getScaledY(mc.getWindow()) / hudScale) - grabY;
               int[] snapped = snap(dragging, x, y, box.width(), box.height(), sw, sh, SHOWN, hud.snapping.get() && !mc.isShiftPressed());
               HudLayout.move(dragging, snapped[0], snapped[1], sw, sh, box.width(), box.height());
            }
         }
      }
   }

   private static int[] snap(
      HudLayout.Element element, int x, int y, int w, int h, int sw, int sh, Map<HudLayout.Element, HudLayout.Box> others, boolean enabled
   ) {
      guideX = -1;
      guideY = -1;
      x = Math.max(0, Math.min(sw - w, x));
      y = Math.max(0, Math.min(sh - h, y));
      if (!enabled) {
         return new int[]{x, y};
      }

      List<int[]> xs = new ArrayList<>();
      List<int[]> ys = new ArrayList<>();
      xs.add(new int[]{0, 0});
      xs.add(new int[]{5, 5});
      xs.add(new int[]{sw - w, sw - 1});
      xs.add(new int[]{sw - 5 - w, sw - 5});
      xs.add(new int[]{Math.round((sw - w) / 2.0F), sw / 2});
      ys.add(new int[]{0, 0});
      ys.add(new int[]{5, 5});
      ys.add(new int[]{sh - h, sh - 1});
      ys.add(new int[]{sh - 5 - h, sh - 5});
      ys.add(new int[]{Math.round((sh - h) / 2.0F), sh / 2});

      for (Entry<HudLayout.Element, HudLayout.Box> entry : others.entrySet()) {
         if (entry.getKey() != element) {
            HudLayout.Box o = entry.getValue();
            xs.add(new int[]{o.x(), o.x()});
            xs.add(new int[]{o.x() + o.width() - w, o.x() + o.width()});
            xs.add(new int[]{o.x() + o.width() + 4, o.x() + o.width() + 4});
            xs.add(new int[]{o.x() - 4 - w, o.x() - 4});
            xs.add(new int[]{o.x() + (o.width() - w) / 2, o.x() + o.width() / 2});
            ys.add(new int[]{o.y(), o.y()});
            ys.add(new int[]{o.y() + o.height() - h, o.y() + o.height()});
            ys.add(new int[]{o.y() + o.height() + 4, o.y() + o.height() + 4});
            ys.add(new int[]{o.y() - 4 - h, o.y() - 4});
            ys.add(new int[]{o.y() + (o.height() - h) / 2, o.y() + o.height() / 2});
         }
      }

      int bestX = x;
      int bestY = y;
      int dx = 5;
      int dy = 5;

      for (int[] c : xs) {
         int d = Math.abs(c[0] - x);
         if (d < dx && c[0] >= 0 && c[0] <= sw - w) {
            dx = d;
            bestX = c[0];
            guideX = c[1];
         }
      }

      for (int[] c : ys) {
         int d = Math.abs(c[0] - y);
         if (d < dy && c[0] >= 0 && c[0] <= sh - h) {
            dy = d;
            bestY = c[0];
            guideY = c[1];
         }
      }

      return new int[]{bestX, bestY};
   }

   private static void guides(DrawContext context, int sw, int sh) {
      int thickness = Math.max(1, Math.round(1.0F / hudScale));
      if (guideX >= 0) {
         context.fill(guideX, 0, guideX + thickness, sh, -1930103563);
      }

      if (guideY >= 0) {
         context.fill(0, guideY, sw, guideY + thickness, -1930103563);
      }
   }

   private static void hint(DrawContext context, String value, double mx, double my, int sw, int sh) {
      int w = textWidth(value) + 16;
      int x = (int)Math.round(mx) + 12;
      int y = (int)Math.round(my) + 14;
      if (x + w > sw - 2) {
         x = (int)Math.round(mx) - 12 - w;
      }

      if (y + 18 > sh - 16) {
         y = (int)Math.round(my) - 14 - 18;
      }

      x = Math.max(2, x);
      y = Math.max(2, y);
      widget(context, x, y, w, 18, 6, 1.0F);
      text(context, MinecraftClient.getInstance().textRenderer, value, x + 8, y + 5, -723723);
   }

   private static void drawEditing(DrawContext context, MinecraftClient mc, int sw, int sh) {
      double guiY = mc.mouse.getScaledY(mc.getWindow());
      double mx = mc.mouse.getScaledX(mc.getWindow()) / hudScale;
      double my = guiY / hudScale;
      HudLayout.Element active = dragging != null ? dragging : (inChatField(mc, guiY) ? null : shownAt(mx, my));
      if (dragging != null) {
         guides(context, sw, sh);
      }

      if (active != null) {
         HudLayout.Box box = SHOWN.get(active);
         if (box != null) {
            Smooth.outline(context, box.x() - 2, box.y() - 2, box.width() + 4, box.height() + 4, 11, dragging != null ? -723723 : -1711999755);
            String label = dragging != null ? "Shift for free move" : Math.round(box.scale() * 100.0F) + "%  /  Scroll to resize  /  Right click reset";
            hint(context, label, mx, my, sw, sh);
         }
      }
   }

   private static float frameDelta() {
      long now = System.nanoTime();
      float delta = Math.min(0.1F, (float)(now - lastFrame) / 1.0E9F);
      lastFrame = now;
      return delta;
   }

   private static void renderCards(DrawContext context, Hud hud, int sw, int sh, boolean ghost, float delta, boolean standaloneOnly) {
      MinecraftClient mc = MinecraftClient.getInstance();
      TextRenderer font = mc.textRenderer;
      List<Module> modules = modules(delta);
      SHOWN.clear();

      for (HudLayout.Element element : HudLayout.Element.values()) {
         if ((
               !standaloneOnly
                  || element == HudLayout.Element.REGION
                  || element == HudLayout.Element.SPOTIFY
                  || element == HudLayout.Element.HOTKEYS
                  || element == HudLayout.Element.AC_OFF
            )
            && enabled(hud, element)
            && (element != HudLayout.Element.MODULE_LIST || !modules.isEmpty() || ghost)) {
            int baseW = baseWidth(element, mc, modules);
            int baseH = baseHeight(element, modules, mc, hud);
            HudLayout.Box box = HudLayout.box(element, sw, sh, baseW, baseH);
            SHOWN.put(element, box);
            context.getMatrices().pushMatrix();
            context.getMatrices().translate(box.x(), box.y());
            context.getMatrices().scale(box.scale(), box.scale());
            drawElement(context, mc, hud, font, element, modules, ghost);
            context.getMatrices().popMatrix();
         }
      }
   }

   private static boolean enabled(Hud hud, HudLayout.Element element) {
      return switch (element) {
         case WATERMARK -> hud.watermark.get() || hud.infoLine.get();
         case FPS -> hud.fps.get() && !hud.infoLine.get();
         case BPS -> hud.bps.get() && !hud.infoLine.get();
         case TPS -> hud.tps.get() && !hud.infoLine.get();
         case XYZ -> hud.coordinates.get();
         case RADAR -> hud.radar.get();
         case MODULE_LIST -> hud.moduleList.get();
         case STAFF_LIST -> hud.staffList.get();
         case KEYSTROKES -> hud.keystrokes.get();
         case INVENTORY -> {
            InventoryHud inventory = SoberClient.MODULES.get(InventoryHud.class);
            yield inventory != null && inventory.isActive();
         }
         case REGION -> {
            dev.sober.modules.RegionMap map = SoberClient.MODULES.get(dev.sober.modules.RegionMap.class);
            yield map != null && map.isActive();
         }
         case SPOTIFY -> {
            SpotifyPlayer player = SoberClient.MODULES.get(SpotifyPlayer.class);
            yield player != null && player.isActive();
         }
         case STAFF_LIVE -> {
            StaffLive live = SoberClient.MODULES.get(StaffLive.class);
            yield live != null && live.isActive() && live.hud.get();
         }
         case TOGIS -> hud.togisKeyboard.get();
         case HOTKEYS -> Hotkeys.shouldShowHud();
         case AC_OFF -> AntiCheat.card() != null;
         case ARMOR -> hud.armorHud.get();
      };
   }

   private static void togis(DrawContext context) {
      if (!togisLoaded) {
         togisLoaded = true;

         try (InputStream stream = MinecraftClient.getInstance().getResourceManager().open(Identifier.of("sober", "textures/hud/togis_keyboard.png"))) {
            Smooth.register(TOGIS, NativeImage.read(stream));
            togisReady = true;
         } catch (Exception e) {
            SoberClient.LOG.error("Could not load the Togis keyboard picture", e);
         }
      }

      if (togisReady) {
         context.drawTexture(RenderPipelines.GUI_TEXTURED, TOGIS, 0, 0, 0.0F, 0.0F, 186, 141, 371, 282, 371, 282, -1);
         MinecraftClient mc = MinecraftClient.getInstance();
         long now = System.nanoTime();
         float delta = Math.min(0.1F, (float)(now - togisFrame) / 1.0E9F);
         togisFrame = now;
         float k = 0.5013477F;
         int accent = Theme.accent();

         for (int[] key : TOGIS_KEYS) {
            boolean down = InputUtil.isKeyPressed(mc.getWindow(), key[0]);
            float shown = TOGIS_GLOW.getOrDefault(key[0], 0.0F);
            shown += ((down ? 1.0F : 0.0F) - shown) * (1.0F - (float)Math.exp(-delta * (down ? 32.0F : 9.0F)));
            if (shown < 0.01F) {
               shown = 0.0F;
            }

            TOGIS_GLOW.put(key[0], shown);
            if (!(shown <= 0.0F)) {
               int x = Math.round(key[1] * k);
               int y = Math.round(key[2] * k);
               int w = Math.round(key[3] * k);
               int h = Math.round(key[4] * k);
               int grow = Math.round(1.5F * shown);
               Smooth.glow(context, x + w / 2, y + h / 2, Math.max(w, h), Math.round(112.0F * shown) << 24 | accent & 16777215);
               Smooth.rect(context, x - grow, y - grow, w + grow * 2, h + grow * 2, 4, Math.round(85.0F * shown) << 24 | accent & 16777215);
               Smooth.outline(context, x - grow, y - grow, w + grow * 2, h + grow * 2, 4, Math.round(224.0F * shown) << 24 | 16777215);
            }
         }
      }
   }

   private static int[][] togisKeys() {
      List<int[]> keys = new ArrayList<>();
      int[] top = new int[]{81, 87, 69, 82, 84, 89, 85, 73, 79, 80, 91};
      int[] middle = new int[]{65, 83, 68, 70, 71, 72, 74, 75, 76, 59, 39};
      int[] columns = new int[]{10, 45, 80, 117, 152, 190, 225, 260, 295, 328, 362};

      for (int i = 0; i < top.length; i++) {
         keys.add(new int[]{top[i], Math.max(0, columns[i] - 16), 44, 32, 46});
      }

      for (int i = 0; i < middle.length; i++) {
         keys.add(new int[]{middle[i], Math.max(0, columns[i] - 16), 106, 32, 46});
      }

      int[] bottom = new int[]{90, 88, 67, 86, 66, 78, 77, 44, 46, 47};
      int[] bottomColumns = new int[]{8, 47, 80, 112, 146, 178, 210, 243, 276, 308};

      for (int i = 0; i < bottom.length; i++) {
         keys.add(new int[]{bottom[i], Math.max(0, bottomColumns[i] - 15), 168, 30, 44});
      }

      int[] toolbar = new int[]{15, 58, 100, 145, 185, 228, 275, 315, 358};

      for (int i = 0; i < toolbar.length; i++) {
         keys.add(new int[]{49 + i, Math.max(0, toolbar[i] - 17), 2, 34, 28});
      }

      keys.add(new int[]{259, 330, 170, 40, 40});
      keys.add(new int[]{257, 314, 224, 56, 48});
      keys.add(new int[]{32, 92, 226, 206, 52});
      keys.add(new int[]{263, 148, 236, 24, 32});
      keys.add(new int[]{262, 222, 236, 24, 32});
      keys.add(new int[]{340, 0, 224, 40, 50});
      keys.add(new int[]{341, 42, 224, 44, 50});
      return keys.toArray(new int[0][]);
   }

   private static Text hudText(String value) {
      return Text.literal(value).setStyle(HUD_FONT);
   }

   private static int textWidth(String value) {
      return CrispText.canDisplay(value, "geist-semibold.ttf")
         ? (int)Math.ceil(CrispText.width(value, "geist-semibold.ttf", 8.6F, 0.1F))
         : MinecraftClient.getInstance().textRenderer.getWidth(hudText(value));
   }

   private static void text(DrawContext context, TextRenderer font, String value, int x, int y, int color) {
      if (CrispText.canDisplay(value, "geist-semibold.ttf")) {
         CrispText.draw(context, value, "geist-semibold.ttf", x, y + 7.45F, 8.6F, 0.1F, color);
      } else {
         context.drawText(font, hudText(value), x, y, color, false);
      }
   }

   static float labelWidth(String label) {
      return CrispText.width(label, "geist-semibold.ttf", 7.2F, 0.18F);
   }

   static void label(DrawContext context, String label, float x, float y, int color) {
      CrispText.draw(context, label, "geist-semibold.ttf", x, y + 7.6F, 7.2F, 0.18F, color);
   }

   static float headerWidth(String label) {
      return logoWidth(7.0F) + 4.0F + labelWidth(label);
   }

   static float logoWidth(float height) {
      BrandTextures.Sprite orbit = BrandTextures.get("orbit_mark");
      return orbit == null ? height * 2.0F : height * orbit.width() / orbit.height();
   }

   static float logo(DrawContext context, float x, float y, float height, int color) {
      float width = logoWidth(height);
      BrandTextures.Sprite orbit = BrandTextures.fit("orbit_mark", Math.max(width, height) * Smooth.pixelsPerUnit(context));
      if (orbit != null) {
         SoberScreen.image(context, orbit, x, y, width, height, color);
      }

      return width;
   }

   static void header(DrawContext context, String label, float x, float y) {
      float w = logo(context, x, y + 1.7F, 7.0F, -1);
      label(context, label, x + w + 4.0F, y, -2565922);
   }

   static void glass(DrawContext context, int x, int y, int w, int h, int r, float opacity) {
      Smooth.liquid(context, x, y, w, h, r, opacity, false, false);
      Smooth.rect(context, x, y, w, h, Math.max(0, Math.min(r, Math.min(w, h) / 2)), MenuKit.alpha(-2146430958, opacity));
   }

   static void panel(DrawContext context, int x, int y, int w, int h, int edge) {
      widget(context, x, y, w, h, Math.min(9, Math.min(w, h) / 2), 1.0F);
      if (edge != 0) {
         Smooth.rect(context, x + 1, y + 5, 2, Math.max(2, h - 10), 1, MenuKit.lerp(edge, -1, 0.3F));
      }
   }

   static void widget(DrawContext context, int x, int y, int w, int h, int r, float opacity) {
      Smooth.rect(context, x, y, w, h, r, MenuKit.alpha(HudPalette.widget(), opacity));
      Smooth.outline(context, x, y, w, h, r, MenuKit.alpha(486539263, opacity));
   }

   private static int edgeColor() {
      return 0;
   }

   private static int pillWidth(String label, String value) {
      return 20 + Math.round(labelWidth(label)) + textWidth(value);
   }

   private static float brandPart(String part) {
      return CrispText.width(part, "geist-semibold.ttf", 7.2F, 0.3F);
   }

   private static int brandWidth() {
      return Math.round(brandPart("SOBER") + brandPart("CLIENT"));
   }

   private static int brandBlock() {
      return Math.round(logoWidth(9.5F) + 5.0F) + brandWidth();
   }

   private static void brand(DrawContext ctx, int x) {
      float w = logo(ctx, x, 5.25F, 9.5F, -1);
      float tx = x + Math.round(w + 5.0F);
      CrispText.draw(ctx, "SOBER", "geist-semibold.ttf", tx, 12.6F, 7.2F, 0.3F, -723723);
      CrispText.draw(ctx, "CLIENT", "geist-semibold.ttf", tx + brandPart("SOBER"), 12.6F, 7.2F, 0.3F, -5329226);
   }

   private static void cameraHint(DrawContext ctx, int sw, float alpha, String title, String value) {
      float lw = labelWidth(title) - 1.296F;
      float vw = CrispText.width(value, "geist-semibold.ttf", 8.6F, 0.1F);
      int w = Math.round(17.0F + lw + 9.0F + vw + 11.0F);
      int h = 18;
      int x = (sw - w) / 2;
      int y = topClearance(x, x + w) + Math.round((1.0F - alpha) * -6.0F);
      Smooth.rect(ctx, x, y, w, h, 3, MenuKit.alpha(HudPalette.card(), alpha));
      Smooth.outline(ctx, x, y, w, h, 3, MenuKit.alpha(-13750733, alpha));
      Smooth.circle(ctx, x + 10, y + 9, 2, MenuKit.alpha(-723723, alpha));
      label(ctx, title, x + 17.0F, y + 4.6F, MenuKit.alpha(-2565922, alpha));
      CrispText.draw(ctx, value, "geist-semibold.ttf", x + 17.0F + lw + 9.0F, y + 12.6F, 8.6F, 0.1F, MenuKit.alpha(-723723, alpha));
   }

   static int topClearance(int x0, int x1) {
      int y = 6;

      for (HudLayout.Box box : SHOWN.values()) {
         if (box.y() <= 40 && box.x() < x1 && box.x() + box.width() > x0) {
            y = Math.max(y, box.y() + box.height() + 5);
         }
      }

      return y;
   }

   private static int watermarkWidth() {
      return 14 + brandBlock();
   }

   private static String value(HudLayout.Element element, MinecraftClient mc) {
      return switch (element) {
         case FPS -> Integer.toString(mc.getCurrentFps());
         case BPS -> String.format(Locale.ROOT, "%.1f", HudMetrics.bps());
         case TPS -> HudMetrics.hasTps() ? String.format(Locale.ROOT, "%.1f", HudMetrics.tps()) : "--";
         case XYZ -> mc.player == null
            ? "0  64  0"
            : (int)Math.floor(mc.player.getX()) + "  " + (int)Math.floor(mc.player.getY()) + "  " + (int)Math.floor(mc.player.getZ());
         default -> "";
      };
   }

   private static int baseWidth(HudLayout.Element element, MinecraftClient mc, List<Module> modules) {
      return switch (element) {
         case WATERMARK -> infoLineOn() ? infoWidth(mc) : watermarkWidth();
         case FPS, BPS, TPS -> pillWidth(element.name(), value(element, mc));
         case XYZ -> coordinatesWidth(mc);
         case RADAR -> 88;
         case MODULE_LIST -> Math.max(76, modules.stream().mapToInt(m -> textWidth(Theme.label(m.name)) + 20).max().orElse(76));
         case STAFF_LIST -> 180;
         case KEYSTROKES -> keysBackground() ? 86 : 66;
         case INVENTORY -> 178;
         case REGION -> RegionMap.width(SoberClient.MODULES.get(dev.sober.modules.RegionMap.class));
         case SPOTIFY -> SpotifyPanel.INSTANCE.width(false);
         case STAFF_LIVE -> 186;
         case TOGIS -> 186;
         case HOTKEYS -> hotkeysWidth();
         case AC_OFF -> {
            AcStatusCard.Model card = AntiCheat.card();
            yield card == null ? 1 : AcStatusCard.width(card);
         }
         case ARMOR -> 128;
      };
   }

   private static int baseHeight(HudLayout.Element element, List<Module> modules, MinecraftClient mc, Hud hud) {
      return switch (element) {
         case XYZ -> 8 + 12 * coordinateRows(mc).size();
         case RADAR -> 88;
         case MODULE_LIST -> Math.max(17, Math.round(listHeight(modules)) - 1);
         case STAFF_LIST -> 23 + 18 * Math.max(1, Math.min(hud.staffShown.get(), StaffList.online(mc, hud).size()));
         case KEYSTROKES -> keysBackground() ? 106 : 80;
         case INVENTORY -> 85;
         case REGION -> RegionMap.height(SoberClient.MODULES.get(dev.sober.modules.RegionMap.class));
         case SPOTIFY -> SpotifyPanel.INSTANCE.height(false);
         case STAFF_LIVE -> 23 + 18 * Math.max(1, liveEntries().size());
         case TOGIS -> 141;
         case HOTKEYS -> 23 + 18 * Math.max(1, hotkeyLines().size());
         case AC_OFF -> {
            AcStatusCard.Model card = AntiCheat.card();
            yield card == null ? 1 : AcStatusCard.height(card);
         }
         case ARMOR -> 49;
         default -> 20;
      };
   }

   private static List<Module> modules(float delta) {
      List<Module> list = new ArrayList<>();

      for (Module module : SoberClient.MODULES.all()) {
         if (module.showInHud()) {
            float target = module.isActive() ? 1.0F : 0.0F;
            float current = PROGRESS.getOrDefault(module, 0.0F);
            current += (target - current) * (1.0F - (float)Math.exp(-delta * 13.0F * Theme.animationSpeed()));
            if (Math.abs(current - target) < 0.002F) {
               current = target;
            }

            PROGRESS.put(module, current);
            if (current > 0.01F) {
               list.add(module);
            }
         }
      }

      list.sort(Comparator.<Module>comparingInt(m -> textWidth(Theme.label(m.name))).reversed().thenComparing(m -> m.name));
      return list;
   }

   private static void drawElement(
      DrawContext ctx, MinecraftClient mc, Hud hud, TextRenderer font, HudLayout.Element element, List<Module> modules, boolean preview
   ) {
      switch (element) {
         case WATERMARK:
            if (infoLineOn()) {
               infoLine(ctx, mc, font);
            } else {
               watermark(ctx);
            }
            break;
         case FPS:
         case BPS:
         case TPS:
         default:
            String label = element.name();
            String value = value(element, mc);
            panel(ctx, 0, 0, pillWidth(label, value), 20, edgeColor());
            label(ctx, label, 8.0F, 5.8F, -2565922);
            text(ctx, font, value, 12 + Math.round(labelWidth(label)), 6, -723723);
            break;
         case XYZ:
            coordinates(ctx, mc, font);
            break;
         case RADAR:
            radar(ctx, mc, font, hud);
            break;
         case MODULE_LIST:
            moduleList(ctx, font, modules, preview);
            break;
         case STAFF_LIST:
            staffList(ctx, mc, hud, font);
            break;
         case KEYSTROKES:
            keystrokes(ctx, mc, font);
            break;
         case INVENTORY:
            inventory(ctx, mc, font);
            break;
         case REGION:
            RegionMap.draw(ctx, mc, SoberClient.MODULES.get(dev.sober.modules.RegionMap.class));
            break;
         case SPOTIFY:
            HudLayout.Box box = SHOWN.get(element);
            double mx = mc.mouse.getScaledX(mc.getWindow()) / hudScale;
            double my = mc.mouse.getScaledY(mc.getWindow()) / hudScale;
            double lx = box == null ? -1.0 : (mx - box.x()) / box.scale();
            double ly = box == null ? -1.0 : (my - box.y()) / box.scale();
            SpotifyPanel.INSTANCE.draw(ctx, lx, ly, preview, mc.currentScreen instanceof ChatScreen);
            break;
         case STAFF_LIVE:
            staffLive(ctx, font);
            break;
         case TOGIS:
            togis(ctx);
            break;
         case HOTKEYS:
            hotkeys(ctx, font);
            break;
         case AC_OFF:
            AcStatusCard.Model card = AntiCheat.card();
            if (card != null) {
               AcStatusCard.draw(ctx, card);
            }
            break;
         case ARMOR:
            armor(ctx, mc, font);
      }
   }

   private static List<HudRenderer.CoordinateRow> coordinateRows(MinecraftClient mc) {
      if (overworldIcon == null) {
         overworldIcon = new ItemStack(Items.GRASS_BLOCK);
         netherIcon = new ItemStack(Items.NETHERRACK);
         endIcon = new ItemStack(Items.END_STONE);
      }

      if (mc.player != null && mc.world != null) {
         double x = mc.player.getX();
         double z = mc.player.getZ();
         int y = (int)Math.floor(mc.player.getY());
         RegistryKey<World> dimension = mc.world.getRegistryKey();
         if (dimension == World.END) {
            return List.of(new HudRenderer.CoordinateRow(endIcon, coordinates(x, y, z), true));
         }

         boolean nether = dimension == World.NETHER;
         String overworld = nether ? coordinates(x * 8.0, y, z * 8.0) : coordinates(x, y, z);
         String netherText = nether ? coordinates(x, y, z) : coordinates(x / 8.0, y, z / 8.0);
         return List.of(new HudRenderer.CoordinateRow(overworldIcon, overworld, !nether), new HudRenderer.CoordinateRow(netherIcon, netherText, nether));
      } else {
         return List.of(new HudRenderer.CoordinateRow(overworldIcon, "0  64  0", true), new HudRenderer.CoordinateRow(netherIcon, "0  64  0", false));
      }
   }

   private static String coordinates(double x, int y, double z) {
      return (int)Math.floor(x) + "  " + y + "  " + (int)Math.floor(z);
   }

   private static int coordinatesWidth(MinecraftClient mc) {
      int widest = 0;

      for (HudRenderer.CoordinateRow row : coordinateRows(mc)) {
         widest = Math.max(widest, textWidth(row.text()));
      }

      return 29 + widest;
   }

   private static void coordinates(DrawContext ctx, MinecraftClient mc, TextRenderer font) {
      List<HudRenderer.CoordinateRow> rows = coordinateRows(mc);
      int width = coordinatesWidth(mc);
      int height = 8 + 12 * rows.size();
      panel(ctx, 0, 0, width, height, edgeColor());
      Matrix3x2fStack matrices = ctx.getMatrices();

      for (int i = 0; i < rows.size(); i++) {
         HudRenderer.CoordinateRow row = rows.get(i);
         int y = 4 + i * 12;
         matrices.pushMatrix();
         matrices.translate(8.0F, y + 1);
         matrices.scale(0.625F, 0.625F);
         ctx.drawItem(row.icon(), 0, 0);
         matrices.popMatrix();
         text(ctx, font, row.text(), 21, y + 2, row.current() ? -723723 : -5329226);
      }
   }

   private static void card(DrawContext ctx, int x, int y, int w, int h, int r) {
      if (r < 40) {
         r = Math.min(9, Math.min(w, h) / 2);
      }

      widget(ctx, x, y, w, h, r, 1.0F);
   }

   private static void radar(DrawContext ctx, MinecraftClient mc, TextRenderer font, Hud hud) {
      int c = 44;
      int r = 42;
      card(ctx, 0, 0, 88, 88, 44);
      Smooth.ring(ctx, c, c, 43, 788529151);
      Smooth.ring(ctx, c, c, 28, 452984831);
      Smooth.ring(ctx, c, c, 14, 352321535);
      ctx.fill(c - r + 6, c, c + r - 6, c + 1, 352321535);
      ctx.fill(c, c - r + 6, c + 1, c + r - 6, 352321535);
      boolean rotate = hud.radarRotate.get();
      float playerYaw = mc.player == null ? 180.0F : mc.player.getYaw(tickProgress);
      double yaw = Math.toRadians(rotate ? playerYaw : 180.0);
      double fx = -Math.sin(yaw);
      double fz = Math.cos(yaw);
      double rx = -Math.cos(yaw);
      double rz = -Math.sin(yaw);
      String[] letters = new String[]{"N", "E", "S", "W"};
      int[][] dirs = new int[][]{{0, -1}, {1, 0}, {0, 1}, {-1, 0}};
      Matrix3x2fStack letterMatrices = ctx.getMatrices();

      for (int i = 0; i < 4; i++) {
         double sx = dirs[i][0] * rx + dirs[i][1] * rz;
         double sy = -(dirs[i][0] * fx + dirs[i][1] * fz);
         Text letter = Theme.bold(letters[i]);
         letterMatrices.pushMatrix();
         letterMatrices.translate((float)(c + sx * (r - 9)), (float)(c + sy * (r - 9)));
         letterMatrices.scale(0.9F, 0.9F);
         letterMatrices.translate(-font.getWidth(letter) / 2.0F, -4.0F);
         ctx.drawText(font, letter, 0, 0, i == 0 ? -2565922 : -5329226, false);
         letterMatrices.popMatrix();
      }

      if (mc.player != null && mc.world != null) {
         Vec3d self = mc.player.getLerpedPos(tickProgress);
         double scale = (double)(r - 3) / Math.max(1, hud.radarRange.get());
         if (hud.radarChunks.get()) {
            SusChunk sus = SoberClient.MODULES.get(SusChunk.class);
            if (sus != null) {
               radarArea(ctx, c, r, self, sus.radarChunks(), scale, fx, fz, rx, rz, sus.radarColor(), false);
            }

            ChunkFinder hives = SoberClient.MODULES.get(ChunkFinder.class);
            if (hives != null) {
               radarArea(ctx, c, r, self, hives.radarChunks(), scale, fx, fz, rx, rz, hives.radarColor(), true);
            }
         }

         if (hud.radarPlayers.get()) {
            for (AbstractClientPlayerEntity other : mc.world.getPlayers()) {
               if (other != mc.player) {
                  Vec3d pos = other.getLerpedPos(tickProgress);
                  double dx = pos.x - self.x;
                  double dz = pos.z - self.z;
                  double sx = (dx * rx + dz * rz) * scale;
                  double sy = -(dx * fx + dz * fz) * scale;
                  double distance = Math.hypot(sx, sy);
                  if (distance > r - 9) {
                     if (!(distance > (r - 9) * 3) && !(distance < 0.01)) {
                        double ex = sx / distance * (r - 4);
                        double ey = sy / distance * (r - 4);
                        Smooth.circle(ctx, c + (int)Math.round(ex), c + (int)Math.round(ey), 2, -923470603);
                     }
                  } else {
                     int px = c + (int)Math.round(sx) - 5;
                     int py = c + (int)Math.round(sy) - 5;
                     Smooth.rect(ctx, px - 1, py - 1, 12, 12, 4, -723723);
                     Avatars.draw(ctx, other.getSkin(), px, py, 10);
                  }
               }
            }
         }

         Matrix3x2fStack matrices = ctx.getMatrices();
         matrices.pushMatrix();
         matrices.translate(c, c);
         if (!rotate) {
            matrices.rotate((float)Math.toRadians(playerYaw - 180.0F));
         }

         Smooth.triangle(ctx, 0.0F, 0.0F, 9.0F, -920844);
         matrices.popMatrix();
      }
   }

   private static void radarArea(
      DrawContext ctx, int c, int r, Vec3d self, LongSet chunks, double scale, double fx, double fz, double rx, double rz, int fill, boolean clampFar
   ) {
      if (!chunks.isEmpty()) {
         int edge = Math.min(255, (fill >>> 24) * 3 / 2) << 24
            | Math.min(255, (int)((fill >> 16 & 0xFF) * 0.77F)) << 16
            | Math.min(255, (int)((fill >> 8 & 0xFF) * 0.77F)) << 8
            | Math.min(255, (int)((fill & 0xFF) * 0.77F));
         float angle = (float)Math.atan2(-fx, rx);
         int size = Math.max(1, (int)Math.ceil(16.0 * scale));
         Matrix3x2fStack matrices = ctx.getMatrices();
         LongIterator keys = chunks.iterator();

         while (keys.hasNext()) {
            long key = keys.nextLong();
            int cx = ChunkPos.getPackedX(key);
            int cz = ChunkPos.getPackedZ(key);
            double mx = (cx << 4) + 8 - self.x;
            double mz = (cz << 4) + 8 - self.z;
            double sx = (mx * rx + mz * rz) * scale;
            double sy = -(mx * fx + mz * fz) * scale;
            double distance = Math.hypot(sx, sy);
            if (distance > r - 5) {
               if (clampFar || !(distance > (r - 5) * 3)) {
                  int ex = c + (int)Math.round(sx / distance * (r - 4));
                  int ey = c + (int)Math.round(sy / distance * (r - 4));
                  if (clampFar) {
                     float pulse = 0.5F + 0.5F * (float)Math.sin(System.currentTimeMillis() / 180.0);
                     Smooth.circle(ctx, ex, ey, 4, fill & 16777215 | Math.round(64.0F + 80.0F * pulse) << 24);
                     Smooth.circle(ctx, ex, ey, 2, fill & 16777215 | -268435456);
                  } else {
                     Smooth.circle(ctx, ex, ey, 2, fill & 16777215 | -1342177280);
                  }
               }
            } else {
               double ox = (cx << 4) - self.x;
               double oz = (cz << 4) - self.z;
               double px = (ox * rx + oz * rz) * scale;
               double py = -(ox * fx + oz * fz) * scale;
               matrices.pushMatrix();
               matrices.translate((float)(c + px), (float)(c + py));
               matrices.rotate(angle);
               ctx.fill(0, 0, size, size, fill);
               if (!chunks.contains(ChunkPos.toLong(cx, cz - 1))) {
                  ctx.fill(0, 0, size, 1, edge);
               }

               if (!chunks.contains(ChunkPos.toLong(cx, cz + 1))) {
                  ctx.fill(0, size - 1, size, size, edge);
               }

               if (!chunks.contains(ChunkPos.toLong(cx - 1, cz))) {
                  ctx.fill(0, 0, 1, size, edge);
               }

               if (!chunks.contains(ChunkPos.toLong(cx + 1, cz))) {
                  ctx.fill(size - 1, 0, size, size, edge);
               }

               matrices.popMatrix();
            }
         }
      }
   }

   private static void moduleList(DrawContext ctx, TextRenderer font, List<Module> modules, boolean preview) {
      if (modules.isEmpty()) {
         if (preview) {
            card(ctx, 0, 0, 96, 18, 6);
            text(ctx, font, "MODULE LIST", 8, 5, -5329226);
         }
      } else {
         int width = Math.max(76, modules.stream().mapToInt(m -> textWidth(Theme.label(m.name)) + 20).max().orElse(76));
         float y = 0.0F;
         Matrix3x2fStack matrices = ctx.getMatrices();

         for (Module module : modules) {
            float p = PROGRESS.getOrDefault(module, 1.0F);
            float ease = p * p * (3.0F - 2.0F * p);
            int alpha = Math.round(255.0F * p);
            String name = Theme.label(module.name);
            int rowWidth = textWidth(name) + 20;
            matrices.pushMatrix();
            matrices.translate(width - rowWidth + (1.0F - ease) * 12.0F, y);
            widget(ctx, 0, 0, rowWidth, 16, 7, alpha / 255.0F);
            text(ctx, font, name, (rowWidth - textWidth(name)) / 2, 5, alpha << 24 | 16053493);
            matrices.popMatrix();
            y += 18.0F * ease;
         }
      }
   }

   private static float listHeight(List<Module> modules) {
      float height = 0.0F;

      for (Module module : modules) {
         float p = PROGRESS.getOrDefault(module, 1.0F);
         height += 18.0F * p * p * (3.0F - 2.0F * p);
      }

      return height;
   }

   private static List<HudRenderer.HotkeyLine> hotkeyLines() {
      List<HudRenderer.HotkeyLine> lines = new ArrayList<>();

      for (Module module : SoberClient.MODULES.all()) {
         int key = module.getKey();
         if (key >= 0) {
            lines.add(new HudRenderer.HotkeyLine(module.name, MenuKit.keyName(key).toUpperCase(Locale.ROOT), module.isActive()));
         }
      }

      return lines;
   }

   private static void watermark(DrawContext ctx) {
      panel(ctx, 0, 0, watermarkWidth(), 20, edgeColor());
      brand(ctx, 6);
   }

   private static boolean infoLineOn() {
      Hud hud = SoberClient.MODULES.get(Hud.class);
      return hud != null && hud.infoLine.get();
   }

   private static List<HudRenderer.InfoPart> infoParts(MinecraftClient mc) {
      Hud hud = SoberClient.MODULES.get(Hud.class);
      List<HudRenderer.InfoPart> parts = new ArrayList<>();
      if (hud.fps.get()) {
         parts.add(new HudRenderer.InfoPart(Integer.toString(mc.getCurrentFps()), "FPS"));
      }

      if (hud.linePing.get() && mc.getNetworkHandler() != null && mc.player != null && !mc.isInSingleplayer()) {
         PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
         if (entry != null) {
            parts.add(new HudRenderer.InfoPart(Integer.toString(entry.getLatency()), "ms"));
         }
      }

      if (hud.bps.get()) {
         parts.add(new HudRenderer.InfoPart(String.format(Locale.ROOT, "%.1f", HudMetrics.bps()), "BPS"));
      }

      if (hud.tps.get() && HudMetrics.hasTps()) {
         parts.add(new HudRenderer.InfoPart(String.format(Locale.ROOT, "%.1f", HudMetrics.tps()), "TPS"));
      }

      if (hud.lineServer.get()) {
         ServerInfo server = mc.getCurrentServerEntry();
         if (server != null) {
            String address = server.address.toLowerCase(Locale.ROOT);
            int port = address.lastIndexOf(58);
            if (port > 0 && address.indexOf(58) == port) {
               address = address.substring(0, port);
            }

            parts.add(new HudRenderer.InfoPart(address, ""));
         } else if (mc.isInSingleplayer()) {
            parts.add(new HudRenderer.InfoPart("Singleplayer", ""));
         }
      }

      if (hud.lineTime.get()) {
         parts.add(new HudRenderer.InfoPart(LocalTime.now().format(CLOCK), ""));
      }

      return parts;
   }

   private static int infoWidth(MinecraftClient mc) {
      Hud hud = SoberClient.MODULES.get(Hud.class);
      int w = hud.watermark.get() ? 6 + brandBlock() : -7;

      for (HudRenderer.InfoPart part : infoParts(mc)) {
         w += 15 + textWidth(part.value()) + (part.unit().isEmpty() ? 0 : 3 + unitWidth(part.unit()));
      }

      return w + 8;
   }

   private static int unitWidth(String unit) {
      return Math.round(labelWidth(unit.toUpperCase(Locale.ROOT)));
   }

   private static void infoLine(DrawContext ctx, MinecraftClient mc, TextRenderer font) {
      Hud hud = SoberClient.MODULES.get(Hud.class);
      int w = infoWidth(mc);
      panel(ctx, 0, 0, w, 20, edgeColor());
      int x = 6;
      boolean first = true;
      if (hud.watermark.get()) {
         brand(ctx, 6);
         x = 6 + brandBlock();
         first = false;
      }

      for (HudRenderer.InfoPart part : infoParts(mc)) {
         if (!first) {
            Smooth.rect(ctx, x + 7, 6, 1, 8, 0, 1089203189);
            x += 15;
         } else {
            x += 2;
            first = false;
         }

         text(ctx, font, part.value(), x, 6, -723723);
         x += textWidth(part.value());
         if (!part.unit().isEmpty()) {
            label(ctx, part.unit().toUpperCase(Locale.ROOT), x + 3, 5.8F, -5329226);
            x += 3 + unitWidth(part.unit());
         }
      }
   }

   private static int hotkeysWidth() {
      List<HudRenderer.HotkeyLine> lines = hotkeyLines();
      int title = Math.round(headerWidth("HOTKEYS"));
      if (lines.isEmpty()) {
         return Math.max(title, textWidth("No keys bound")) + 16;
      }

      int name = 0;
      int key = 0;

      for (HudRenderer.HotkeyLine line : lines) {
         name = Math.max(name, textWidth(line.name()));
         key = Math.max(key, textWidth(line.key()));
      }

      return Math.max(title + 16, 16 + name + 16 + key + 10 + 8);
   }

   private static void hotkeys(DrawContext ctx, TextRenderer font) {
      List<HudRenderer.HotkeyLine> lines = hotkeyLines();
      int width = hotkeysWidth();
      panel(ctx, 0, 0, width, 23 + 18 * Math.max(1, lines.size()), edgeColor());
      header(ctx, "HOTKEYS", 8.0F, 6.3F);
      if (lines.isEmpty()) {
         text(ctx, font, "No keys bound", 8, 27, -5329226);
      } else {
         for (int i = 0; i < lines.size(); i++) {
            HudRenderer.HotkeyLine line = lines.get(i);
            int y = 23 + i * 18;
            Smooth.circle(ctx, 10, y + 8, 1, -5329226);
            text(ctx, font, line.name(), 16, y + 4, line.on() ? -723723 : -5329226);
            int capW = textWidth(line.key()) + 10;
            int capX = width - 8 - capW;
            Smooth.rect(ctx, capX, y + 1, capW, 14, 5, 695761024);
            text(ctx, font, line.key(), capX + 5, y + 4, -2565922);
         }
      }
   }

   private static void staffList(DrawContext ctx, MinecraftClient mc, Hud hud, TextRenderer font) {
      List<StaffList.Member> entries = StaffList.online(mc, hud);
      int count = Math.min(hud.staffShown.get(), entries.size());
      int accent = -723723;
      panel(ctx, 0, 0, 180, 23 + 18 * Math.max(1, count), edgeColor());
      header(ctx, "STAFF LIST", 8.0F, 6.3F);
      String online = count + " ONLINE";
      label(ctx, online, 172.0F - labelWidth(online), 6.3F, count > 0 ? accent : -5329226);
      if (count == 0) {
         text(ctx, font, "No staff online", 8, 27, -5329226);
      } else {
         for (int i = 0; i < count; i++) {
            StaffList.Member member = entries.get(i);
            PlayerListEntry entry = member.entry();
            int y = 23 + i * 18;
            Avatars.draw(ctx, entry.getSkinTextures(), 8, y + 2, 12);
            String role = member.role();
            int roleColor = roleColor(role);
            float roleW = labelWidth(role.toUpperCase(Locale.ROOT)) - 1.296F + 10.0F;
            int badgeX = Math.round(172.0F - roleW);
            Smooth.rect(ctx, badgeX, y + 2, Math.round(roleW), 12, 5, MenuKit.withAlpha(roleColor, 61));
            label(ctx, role.toUpperCase(Locale.ROOT), badgeX + 5, y + 4.2F, MenuKit.lerp(roleColor, -1, 0.35F));
            String ping = Math.max(0, entry.getLatency()) + "ms";
            int pingX = badgeX - 6 - textWidth(ping);
            text(ctx, font, ping, pingX, y + 4, -5329226);
            String name = member.name();
            Icons.draw(ctx, Icons.Icon.STAR, 23, y + 3, 10, PURPLE_STAR.contains(name.toLowerCase(Locale.ROOT)) ? -5219073 : -12723049);
            int room = pingX - 6 - 36;

            while (textWidth(name) > room && name.length() > 1) {
               name = name.substring(0, name.length() - 1);
            }

            text(ctx, font, name, 36, y + 4, -723723);
         }
      }
   }

   private static int roleColor(String role) {
      String lower = role.toLowerCase(Locale.ROOT);
      if (lower.contains("owner") || lower.contains("admin") || lower.contains("manager")) {
         return -47814;
      } else if (lower.contains("mod")) {
         return -16087809;
      } else if (lower.contains("helper") || lower.contains("support")) {
         return -13577896;
      } else {
         return !lower.contains("dev") && !lower.contains("builder") ? -7434605 : -4236558;
      }
   }

   private static List<StaffLive.Entry> liveEntries() {
      StaffLive live = SoberClient.MODULES.get(StaffLive.class);
      if (live == null) {
         return List.of();
      }

      List<StaffLive.Entry> result = new ArrayList<>();

      for (StaffLive.Entry entry : live.entries()) {
         if (entry.enabled()) {
            result.add(entry);
         }
      }

      return result;
   }

   private static void staffLive(DrawContext ctx, TextRenderer font) {
      List<StaffLive.Entry> entries = liveEntries();
      int width = 186;
      long count = entries.stream().filter(StaffLive.Entry::live).count();
      panel(ctx, 0, 0, width, 23 + 18 * Math.max(1, entries.size()), count > 0L ? -1750963 : edgeColor());
      header(ctx, "STAFF LIVE", 8.0F, 6.3F);
      String summary = count + " LIVE";
      if (count > 0L) {
         int sw = Math.round(labelWidth(summary)) + 10;
         Smooth.rect(ctx, width - 8 - sw, 5, sw, 12, 5, -47814);
         label(ctx, summary, width - 8 - sw + 5, 5.2F, -1);
      } else {
         label(ctx, summary, width - 8 - labelWidth(summary), 6.3F, -5329226);
      }

      if (entries.isEmpty()) {
         text(ctx, font, "No streamers selected", 8, 27, -5329226);
      } else {
         float pulse = (float)(0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 260.0));

         for (int i = 0; i < entries.size(); i++) {
            StaffLive.Entry entry = entries.get(i);
            int y = 23 + i * 18;
            if (entry.live()) {
               Smooth.circle(ctx, 11, y + 8, 5, Math.round(48.0F + 80.0F * pulse) << 24 | 15026253);
               Smooth.circle(ctx, 11, y + 8, 3, -1750963);
            } else {
               Smooth.circle(ctx, 11, y + 8, 3, -9539978);
            }

            int bw = textWidth(entry.badge()) + 10;
            int bx = width - 8 - bw;
            Smooth.rect(ctx, bx, y + 2, bw, 12, 5, entry.color());
            text(ctx, font, entry.badge(), bx + 5, y + 4, -1);
            int px = bx - 6 - textWidth(entry.platform());
            text(ctx, font, entry.platform(), px, y + 4, -5329226);
            String name = entry.name();

            while (textWidth(name) > px - 26 && name.length() > 1) {
               name = name.substring(0, name.length() - 1);
            }

            text(ctx, font, name, 20, y + 4, entry.live() ? -723723 : -5329226);
         }
      }
   }

   private static void key(DrawContext ctx, TextRenderer font, String label, boolean pressed, int x, int y, int w, float delta) {
      float old = KEYS.getOrDefault(label, 0.0F);
      float value = old + ((pressed ? 1.0F : 0.0F) - old) * (1.0F - (float)Math.exp(-delta * 17.0F));
      KEYS.put(label, value);
      widget(ctx, x, y, w, 18, 6, 1.0F);
      if (value > 0.01F) {
         Smooth.rect(ctx, x, y, w, 18, 6, Math.round(242.0F * value) << 24 | 16053493);
      }

      int color = value > 0.5F ? -15856112 : -5329226;
      if (label.length() > 1) {
         float lw = labelWidth(label) - 1.296F;
         label(ctx, label, x + (w - lw) / 2.0F, y + 3.8F, color);
      } else {
         float lw = CrispText.width(label, "geist-semibold.ttf", 8.6F, 0.1F) - 0.8600001F;
         CrispText.draw(ctx, label, "geist-semibold.ttf", x + (w - lw) / 2.0F, y + 11.9F, 8.6F, 0.1F, color);
      }
   }

   private static void keystrokes(DrawContext ctx, MinecraftClient mc, TextRenderer font) {
      long now = System.nanoTime();
      float delta = Math.min(0.1F, (float)(now - lastKeysFrame) / 1.0E9F);
      lastKeysFrame = now;
      boolean background = keysBackground();
      int ox = background ? 0 : -10;
      int oy = background ? 0 : -21;
      if (background) {
         panel(ctx, 0, 0, 86, 106, edgeColor());
         header(ctx, "KEYS", 8.0F, 6.3F);
      }

      key(ctx, font, "W", mc.options.forwardKey.isPressed(), 34 + ox, 21 + oy, 18, delta);
      key(ctx, font, "A", mc.options.leftKey.isPressed(), 10 + ox, 41 + oy, 18, delta);
      key(ctx, font, "S", mc.options.backKey.isPressed(), 34 + ox, 41 + oy, 18, delta);
      key(ctx, font, "D", mc.options.rightKey.isPressed(), 58 + ox, 41 + oy, 18, delta);
      key(ctx, font, "LMB", mc.options.attackKey.isPressed(), 10 + ox, 62 + oy, 30, delta);
      key(ctx, font, "RMB", mc.options.useKey.isPressed(), 46 + ox, 62 + oy, 30, delta);
      key(ctx, font, "SPACE", mc.options.jumpKey.isPressed(), 10 + ox, 83 + oy, 66, delta);
   }

   private static boolean keysBackground() {
      Hud hud = hud();
      return hud != null && hud.keysBackground.get();
   }

   private static void inventory(DrawContext ctx, MinecraftClient mc, TextRenderer font) {
      panel(ctx, 0, 0, 178, 85, edgeColor());
      header(ctx, "INVENTORY", 8.0F, 6.3F);
      InventoryHud module = SoberClient.MODULES.get(InventoryHud.class);

      for (int row = 0; row < 3; row++) {
         for (int col = 0; col < 9; col++) {
            int x = 8 + col * 18;
            int y = 24 + row * 18;
            ItemStack stack = mc.player == null ? ItemStack.EMPTY : mc.player.getInventory().getStack(9 + row * 9 + col);
            if (module == null || module.emptySlots.get() || !stack.isEmpty()) {
               Smooth.rect(ctx, x, y, 17, 17, 4, 695761024);
            }

            if (!stack.isEmpty()) {
               ctx.drawItem(stack, x, y);
               ctx.drawStackOverlay(font, stack, x, y);
            }
         }
      }
   }

   private static void armor(DrawContext ctx, MinecraftClient mc, TextRenderer font) {
      panel(ctx, 0, 0, 128, 49, edgeColor());

      for (int i = 0; i < ARMOR_SLOTS.length; i++) {
         int x = 8 + i * 29;
         int y = 6;
         ItemStack stack = mc.player == null ? ItemStack.EMPTY : mc.player.getEquippedStack(ARMOR_SLOTS[i]);
         Smooth.rect(ctx, x, y, 25, 37, 7, 695761024);
         if (stack.isEmpty()) {
            Smooth.circle(ctx, x + 12, y + 11, 2, 821359861);
         } else {
            ctx.drawItem(stack, x + 4, y + 3);
            if (stack.isDamageable()) {
               float left = 1.0F - (float)stack.getDamage() / Math.max(1, stack.getMaxDamage());
               int color = durabilityColor(left);
               Smooth.rect(ctx, x + 4, y + 22, 17, 3, 1, 653587701);
               Smooth.rect(ctx, x + 4, y + 22, Math.max(1, Math.round(17.0F * left)), 3, 1, color);
               String percent = Math.round(left * 100.0F) + "%";
               float width = CrispText.width(percent, "geist-semibold.ttf", 7.0F, 0.05F);
               CrispText.draw(ctx, percent, "geist-semibold.ttf", x + 12.5F - width / 2.0F, y + 33.0F, 7.0F, 0.05F, MenuKit.lerp(color, -723723, 0.35F));
            }
         }
      }
   }

   private static int durabilityColor(float left) {
      return left > 0.5F ? MenuKit.lerp(-24822, -13577896, (left - 0.5F) * 2.0F) : MenuKit.lerp(-47814, -24822, left * 2.0F);
   }

   private record CoordinateRow(ItemStack icon, String text, boolean current) {
   }

   private record HotkeyLine(String name, String key, boolean on) {
   }

   private record InfoPart(String value, String unit) {
   }
}
