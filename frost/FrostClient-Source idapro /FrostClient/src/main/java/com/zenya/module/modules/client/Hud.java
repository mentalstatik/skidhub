package com.zenya.module.modules.client;

import com.zenya.gui.ClickGUI;
import com.zenya.gui.FrostBrandRenderer;
import com.zenya.gui.FrostIcons;
import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.ModuleManager;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.TickRateUtil;
import com.zenya.utils.HudColorAnimator;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public final class Hud extends Module {

    private static final List<Module> ENABLED_BUFFER = new ArrayList<>(64);
    private static final java.util.Map<Module, Float> moduleAnimations = new java.util.IdentityHashMap<>();
    private static long lastModuleFrame;
    private static long nextModuleMeasure;
    private static final java.util.Map<Module, ModuleLabel> moduleLabels = new java.util.IdentityHashMap<>();
    private static float[] moduleWidths = new float[128];
    private static float[] moduleHeights = new float[128];
    private static final List<NotificationEntry> NOTIFICATIONS = new ArrayList<>(8);
    private static final int TEXT_PRIMARY = 0xFFE8EEF5;
    private static final int TEXT_SECONDARY = 0xFF9AA9BB;
    private static final float CARD_RADIUS = 6f;
    // A fractional global scale made small textures shimmer and appear to change
    // size as their position crossed subpixel boundaries while being dragged.
    private static final float HUD_SCALE = 1.0f;
    private static final EnumMap<HudElement, int[]> positions = new EnumMap<>(HudElement.class);
    private static final EnumMap<HudElement, Boolean> dragging = new EnumMap<>(HudElement.class);
    private static final EnumMap<HudElement, Float> elementScales = new EnumMap<>(HudElement.class);
    private static final EnumMap<HudElement, HudBounds> editorBounds = new EnumMap<>(HudElement.class);
    private static final java.util.Map<String, Float> keyAnimations = new java.util.HashMap<>();
    // CPS Tracking
    private static final List<Long> lmbClickTimes = new ArrayList<>();
    private static final List<Long> rmbClickTimes = new ArrayList<>();
    private static final String[] STAFF_NAMES = {
            "OGsummer", "ItsDefRealMe", "LzouZMp5", "Munkerlich", "Showered",
            "ArchivePedro", "Evify", "Noah", "Zababi", "Nathan", "PastaGamer", "Pastagamer08",
            "Bautiegar", "BloodSplulse", "GsMusie", "Frwost", "FluffyMaster07",
            "W1zox_", "ItsZDeath", "Chaon"
    };
    private static final java.util.Set<String> STAFF_LOOKUP = java.util.Arrays.stream(STAFF_NAMES)
            .map(name -> name.toLowerCase(java.util.Locale.ROOT)).collect(java.util.stream.Collectors.toUnmodifiableSet());
    public static boolean isKnownStaff(String name) {
        return name != null && STAFF_LOOKUP.contains(name.toLowerCase(java.util.Locale.ROOT));
    }
    private static final List<net.minecraft.client.network.PlayerListEntry> onlineStaffBuffer = new ArrayList<>(STAFF_NAMES.length);
    private static net.minecraft.client.network.ClientPlayNetworkHandler staffConnection;
    private static long nextStaffRefresh;
    private static int staffWidth = 148;
    private static net.minecraft.client.world.ClientWorld radarWorld;
    private static long nextRadarRefresh;
    private static final List<RadarContact> radarContacts = new ArrayList<>(32);
    private static int radarPlayerCount;
    private static int radarMobCount;
    private static int radarRange;
    private static boolean radarPlayers;
    private static boolean radarMobs;
    private static float activeHudScale = 1.0f;
    private static float hudCenterX;
    private static float hudCenterY;
    private static Hud INSTANCE;
    private static int CARD_BG = 0xFF080E17;
    private static int PILL_BG = 0xFF0D1622;
    private static int dragX, dragY;
    private static net.minecraft.client.gui.screen.Screen lastScreen;
    private static boolean lmbWasPressed = false;
    private static boolean rmbWasPressed = false;
    private static long minarValueFrame;
    private static double minarX, minarY, minarZ, minarBps, minarTps, minarPing;
    private static long minarCompassFrame;
    private static float minarCompassYaw = Float.NaN;
    private final Setting<Boolean> watermark = new Setting<>("Watermark", true);
    private final Setting<Boolean> frostLogo = new Setting<>("Frost Logo", true);
    private final Setting<Boolean> potionUi = new Setting<>("Potion UI", true);
    // Clean HUD is now the single default presentation; no mode toggle is exposed.
    private final Setting<Boolean> combatMode = new Setting<>("Clean Mode", true);
    private final ModeSetting hudStyle = new ModeSetting("HUD Style", "Clean", "Clean", "Original", "Minar", "Classic");
    private final ModeSetting hudQuality = new ModeSetting("HUD Quality", "Balanced",
            "High", "Balanced", "Performance");
    private final ModeSetting iconStyle = new ModeSetting("Icon Color", "Theme",
            "Theme", "Text", "White", "Custom");
    private final Setting<java.awt.Color> iconColor =
            new Setting<>("Custom Icon Color", new java.awt.Color(140, 205, 255, 255));
    private final Setting<Integer> iconOpacity = new Setting<>("Icon Opacity", 100, 25, 100);
    private final Setting<Boolean> iconShading = new Setting<>("Icon Shading", true);
    private final Setting<Boolean> showUsername = new Setting<>("Player Username", true);
    private final Setting<Boolean> hotKeys = new Setting<>("Hot Keys", false);
    private final Setting<Boolean> colorShading = new Setting<>("Animated Shading", true) {
        @Override public boolean matchesName(String name) {
            return super.matchesName(name) || "Color Shading".equalsIgnoreCase(name);
        }
    };
    private final Setting<Float> shadingSpeed = new Setting<>("Shading Speed", .65f, .1f, 3f).visibleWhen(colorShading::getValue);
    private final Setting<Float> gradientSpread = new Setting<>("Gradient Spread", 1.15f, .25f, 3f).visibleWhen(colorShading::getValue);
    private final Setting<Float> darkStrength = new Setting<>("Dark Strength", .24f, 0f, .75f).visibleWhen(colorShading::getValue);
    private final Setting<Float> highlightStrength = new Setting<>("Highlight Strength", .58f, 0f, 1f).visibleWhen(colorShading::getValue);
    private final Setting<Float> highlightWidth = new Setting<>("Highlight Width", .42f, .12f, 1f).visibleWhen(colorShading::getValue);
    private final Setting<Boolean> breathing = new Setting<>("Breathing", true).visibleWhen(colorShading::getValue);
    private final Setting<Float> breathingStrength = new Setting<>("Breathing Strength", .025f, 0f, .15f)
            .visibleWhen(() -> colorShading.getValue() && breathing.getValue());
    private final Setting<Float> breathingSpeed = new Setting<>("Breathing Speed", .38f, .1f, 3f)
            .visibleWhen(() -> colorShading.getValue() && breathing.getValue());
    private final ModeSetting flowDirection = new ModeSetting("Flow Direction", "Diagonal",
            "Horizontal", "Vertical", "Diagonal", "Reverse Horizontal", "Reverse Vertical");
    private final Setting<Boolean> showFps = new Setting<>("FPS Counter", true);
    private final Setting<Boolean> showTime = new Setting<>("Time Counter", true);
    private final Setting<Boolean> showPing = new Setting<>("Ping Counter", true);
    private final Setting<Boolean> showXyz = new Setting<>("XYZ Coords", true);
    private final Setting<Boolean> showTps = new Setting<>("TPS", true);
    private final Setting<Boolean> showBps = new Setting<>("BPS", true);
    private final Setting<Boolean> moduleList = new Setting<>("Module List", true);
    private final Setting<Boolean> notifications = new Setting<>("Notifications", true);
    private final Setting<Integer> notificationTime = new Setting<>("Notification Time", 2, 1, 5);
    private final ModeSetting notificationStyle = new ModeSetting("Notification Style", "Card",
            "Card", "Compact", "Bar");
    private final ModeSetting notificationMotion = new ModeSetting("Notification Motion", "Slide",
            "Slide", "Rise", "Fade");
    private final Setting<Integer> notificationLimit = new Setting<>("Notification Stack", 4, 1, 6);
    private final Setting<Boolean> showCompass = new Setting<>("Compass", true);
    private final Setting<Boolean> compassPlayers = new Setting<>("Compass Players", true);
    private final Setting<Boolean> compassMobs = new Setting<>("Compass Mobs", true);
    private final Setting<Integer> compassSize = new Setting<>("Compass Size", 35, 15, 100);
    private final Setting<Integer> compassRange = new Setting<>("Radar Range", 64, 16, 128);
    private final Setting<Integer> moduleGap = new Setting<>("Module List Gap", 3, 2, 8);
    private final Setting<Integer> moduleSpacing = new Setting<>("Module List Spacing", 14, 12, 18);
    private final Setting<Boolean> totemCounter = new Setting<>("Totem Counter", true);
    private final Setting<Boolean> keystrokes = new Setting<>("Keystrokes", true);
    private final Setting<Boolean> armorHud = new Setting<>("Armor HUD", true);
    private final Setting<Boolean> inventoryHud = new Setting<>("Inventory HUD", false);
    private final Setting<Boolean> hotbarHud = new Setting<>("Hotbar HUD", false);
    private final Setting<Boolean> staffList = new Setting<>("Staff List", true);
    private final Setting<Boolean> resetHud = new Setting<>("Reset HUD Positions", false);

    public Hud() {
        super("Hud", Category.CLIENT);
        setDescription("Draws the on-screen overlay. Move elements by opening Chat.");
        addSetting(resetHud);
        addSetting(watermark);
        addSetting(frostLogo);
        addSetting(potionUi);
        addSetting(colorShading);
        addSetting(shadingSpeed); addSetting(gradientSpread); addSetting(darkStrength);
        addSetting(highlightStrength); addSetting(highlightWidth); addSetting(breathing);
        addSetting(breathingStrength); addSetting(breathingSpeed); addSetting(flowDirection);
        flowDirection.visibleWhen(colorShading::getValue);
        addSetting(hudStyle);
        addSetting(hudQuality);
        addSetting(iconStyle);
        iconColor.visibleWhen(() -> iconStyle.is("Custom"));
        addSetting(iconColor);
        addSetting(iconOpacity);
        addSetting(iconShading);
        combatMode.visibleWhen(() -> false);
        addSetting(showUsername);
        addSetting(showFps);
        addSetting(showTime);
        addSetting(showPing);
        addSetting(showXyz);
        addSetting(showTps);
        addSetting(showBps);
        addSetting(hotKeys);
        addSetting(moduleList);
        moduleSpacing.visibleWhen(moduleList::getValue);
        addSetting(moduleSpacing);
        moduleGap.visibleWhen(moduleList::getValue);
        addSetting(moduleGap);
        addSetting(notifications);
        notificationTime.visibleWhen(notifications::getValue);
        addSetting(notificationTime);
        notificationStyle.visibleWhen(notifications::getValue);
        addSetting(notificationStyle);
        notificationMotion.visibleWhen(notifications::getValue);
        addSetting(notificationMotion);
        notificationLimit.visibleWhen(notifications::getValue);
        addSetting(notificationLimit);
        addSetting(showCompass);
        addSetting(compassPlayers);
        addSetting(compassMobs);
        addSetting(compassSize);
        compassRange.visibleWhen(showCompass::getValue);
        addSetting(compassRange);
        addSetting(totemCounter);
        addSetting(keystrokes);
        addSetting(armorHud);
        addSetting(inventoryHud);
        addSetting(hotbarHud);
        addSetting(staffList);
        INSTANCE = this;
    }

    public static boolean elementEnabled(HudElement element) {
        if (INSTANCE == null) return false;
        Setting<Boolean> setting = elementSetting(element);
        if (setting != null) return INSTANCE.isEnabled() && setting.getValue();
        Module external = externalElement(element);
        return external != null && external.isEnabled();
    }
    private static Module externalElement(HudElement e) {
        String name = switch(e) { case TARGET_HUD -> "TargetHud"; case SPOTIFY_HUD -> "SpotifyHUD"; case ALBUM_COVER -> "Album Cover"; case REGION_MAP -> "Region Map"; case AUTO_MINER -> "Auto Miner"; default -> ""; };
        return ModuleManager.INSTANCE.getModules().stream().filter(m -> m.getName().replace(" ", "").equalsIgnoreCase(name.replace(" ", ""))).findFirst().orElse(null);
    }
    public static void toggleElement(HudElement e) {
        Setting<Boolean> setting = elementSetting(e);
        if (setting != null) { if (!INSTANCE.isEnabled()) { INSTANCE.setEnabled(true); setting.setValue(true); } else setting.setValue(!setting.getValue()); }
        else { Module external = externalElement(e); if (external != null) external.toggle(); }
    }
    private static Setting<Boolean> elementSetting(HudElement e) {
        if (INSTANCE == null) return null;
        return switch(e) {
            case WATERMARK -> INSTANCE.watermark; case USERNAME -> INSTANCE.showUsername; case FPS -> INSTANCE.showFps; case TIME -> INSTANCE.showTime;
            case FROST_LOGO -> INSTANCE.frostLogo; case POTION_UI -> INSTANCE.potionUi;
            case PING -> INSTANCE.showPing; case XYZ -> INSTANCE.showXyz; case TPS -> INSTANCE.showTps; case BPS -> INSTANCE.showBps;
            case MODULE_LIST -> INSTANCE.moduleList; case HOT_KEYS -> INSTANCE.hotKeys; case NOTIFICATIONS -> INSTANCE.notifications;
            case COMPASS -> INSTANCE.showCompass; case TOTEM_COUNTER -> INSTANCE.totemCounter; case KEYSTROKES -> INSTANCE.keystrokes;
            case ARMOR_HUD -> INSTANCE.armorHud; case STAFF_LIST -> INSTANCE.staffList;
            case INVENTORY -> INSTANCE.inventoryHud; case HOTBAR -> INSTANCE.hotbarHud; default -> null;
        };
    }
    public static void drawDisabledPreview(DrawContext ctx, HudElement el) {
        int[] pos = getElementPos(el);
        renderElementScaled(ctx, el, () -> {
            RenderUtil.drawRoundedRect(ctx, pos[0], pos[1], 112, 24, 6f, 0x99383C50, false);
            ZenyaFont.draw(ctx, MinecraftClient.getInstance().textRenderer, el.label + " (off)", pos[0] + 6, pos[1] + 8, 0xFFADAFBE, false);
            handleDrag(el, 112, 24);
        });
    }

    public static int[] getElementPos(HudElement el) {
        return positions.computeIfAbsent(el, k -> defaultPos(k));
    }

    public static void setElementPos(HudElement el, int x, int y) {
        positions.put(el, new int[]{x, y});
    }

    public static float getElementScale(HudElement el) {
        return elementScales.getOrDefault(el, 1.0f);
    }

    public static void setElementScale(HudElement el, float scale) {
        elementScales.put(el, Math.max(0.50f, Math.min(2.00f, scale)));
    }

    private static int[] defaultPos(HudElement el) {
        MinecraftClient mc = MinecraftClient.getInstance();
        // Config loading runs during the client entrypoint, before Minecraft's
        // window is guaranteed to exist. Use stable defaults until first render.
        int W = mc != null && mc.getWindow() != null ? mc.getWindow().getScaledWidth() : 800;
        int H = mc != null && mc.getWindow() != null ? mc.getWindow().getScaledHeight() : 480;
        return switch (el) {
            case REGION_MAP -> new int[]{12, 148};
            case AUTO_MINER -> new int[]{Math.max(8, W / 2 - 165), 18};
            case INVENTORY -> new int[]{Math.max(8, W / 2 - 103), Math.max(8, H - 188)};
            case HOTBAR -> new int[]{Math.max(8, W / 2 - 103), Math.max(8, H - 96)};
            case WATERMARK -> new int[]{8, 8};
            case USERNAME -> new int[]{105, 8};
            case FPS -> new int[]{230, 8};
            case TIME -> new int[]{310, 8};
            case FROST_LOGO -> new int[]{8, 34};
            case POTION_UI -> new int[]{Math.max(8, W - 150), Math.max(44, H / 2 - 60)};
            case PING -> new int[]{10, H - 42};
            case XYZ -> new int[]{10, H - 62};
            case TPS -> new int[]{92, H - 42};
            case BPS -> new int[]{160, H - 42};
            case MODULE_LIST -> new int[]{W - 8, 8};
            case HOT_KEYS -> new int[]{Math.max(8, W - 178), Math.max(8, H / 2 - 70)};
            case NOTIFICATIONS -> new int[]{Math.max(8, W - 232), Math.max(8, H - 228)};
            case COMPASS -> new int[]{W / 2 - 54, 12};
            case TOTEM_COUNTER -> new int[]{W / 2 + 72, 12};
            case KEYSTROKES -> new int[]{10, Math.max(84, Math.min(300, H - 118))};
            case ARMOR_HUD -> new int[]{W / 2 + 92, H - 52};
            case STAFF_LIST -> new int[]{10, 84};
            case TARGET_HUD -> new int[]{W / 2 + 70, H / 2 - 40};
            case SPOTIFY_HUD -> new int[]{Math.max(8, W - 260), Math.max(8, H - 122)};
            case ALBUM_COVER -> new int[]{Math.max(8, W - 124), Math.max(8, H - 192)};
        };
    }

    public static void handleExternalElement(HudElement element, int x, int y, int width, int height) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && (client.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen
                || client.currentScreen instanceof net.minecraft.client.gui.screen.ingame.InventoryScreen
                || client.currentScreen instanceof com.zenya.gui.HudEditorScreen)) {
            handleDrag(element, x, y, width, height, 0, 0);
        }
    }

    public static String moduleListLayout() {
        return "Top";
    }

    public static boolean showModuleList() {
        return INSTANCE != null && INSTANCE.isEnabled() && INSTANCE.moduleList.getValue();
    }

    public static boolean hideVanillaPotionEffects() {
        return INSTANCE != null && INSTANCE.isEnabled() && INSTANCE.potionUi.getValue();
    }

    public static void renderHud(DrawContext context) {
        if (INSTANCE == null) return;
        final MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.player == null) return;
        if (mc.getDebugHud().shouldShowDebugHud()) return;
        CARD_BG = Themes.sharedGlassSurface(0.18f, false);
        PILL_BG = Themes.sharedGlassSurface(0.26f, true);
        // HUD cards must remain translucent or they hide the framebuffer blur
        // and liquid refraction drawn directly behind them.

        // Module notifications are global feedback, not a HUD element. Keep
        // them visible even when the optional HUD module itself is disabled,
        // while still using the current theme/glass palette.
        if (!INSTANCE.isEnabled()) {
            ZenyaFont.setHudRendering(true);
            drawNotifications(context, mc.textRenderer, false);
            ZenyaFont.setHudRendering(false);
            return;
        }
        ZenyaFont.setHudRendering(true);

        final TextRenderer tr = mc.textRenderer;
        final int accent = themeAccent(0);
        boolean isEditing = mc.currentScreen instanceof com.zenya.gui.HudEditorScreen || mc.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen
                || mc.currentScreen instanceof net.minecraft.client.gui.screen.ingame.InventoryScreen
                || mc.currentScreen instanceof ClickGUI;
        editorBounds.clear();

        hudCenterX = mc.getWindow().getScaledWidth() / 2f;
        hudCenterY = mc.getWindow().getScaledHeight() / 2f;
        // Old configs may contain positions saved for another GUI scale or
        // resolution. Normalize them immediately so the first rendered frame
        // never places an element outside the visible HUD.
        for (int[] position : positions.values()) {
            position[0] = Math.max(0, Math.min(mc.getWindow().getScaledWidth(), position[0]));
            position[1] = Math.max(0, Math.min(mc.getWindow().getScaledHeight(), position[1]));
        }
        activeHudScale = HUD_SCALE;
        // Flush any elements queued by earlier HUD renderers before Frost's
        // local transform is applied.
        context.drawDeferredElements();
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(hudCenterX, hudCenterY);
        context.getMatrices().scale(activeHudScale, activeHudScale);
        context.getMatrices().translate(-hudCenterX, -hudCenterY);

        if (INSTANCE.hudStyle.is("Original")) {
            drawOriginalHud(context, tr, mc, accent, isEditing);
        } else if (INSTANCE.hudStyle.is("Clean")) {
            drawCombatHud(context, tr, mc, accent, isEditing);
        } else if (INSTANCE.hudStyle.is("Minar")) {
            // Minar is one grouped HUD module. Apply its saved scale to the
            // entire brand/stat composition instead of only resizing the
            // individual chips.
            renderElementScaled(context, HudElement.WATERMARK,
                    () -> drawMinarHud(context, tr, mc, accent, isEditing));
        } else {
            if (INSTANCE.watermark.getValue()) renderElementScaled(context, HudElement.WATERMARK, () -> renderComponent(context, tr, HudElement.WATERMARK, "Frost Client", "", accent, isEditing));
            if (INSTANCE.showPing.getValue()) renderElementScaled(context, HudElement.PING, () -> renderComponent(context, tr, HudElement.PING, "Ping: ", getPing(mc) + "ms", accent, isEditing));
            if (INSTANCE.showXyz.getValue()) {
                String coords = String.format("%.1f %.1f %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
                renderElementScaled(context, HudElement.XYZ, () -> renderComponent(context, tr, HudElement.XYZ, "XYZ: ", coords, accent, isEditing));
            }
            if (INSTANCE.showTps.getValue()) renderElementScaled(context, HudElement.TPS, () -> renderComponent(context, tr, HudElement.TPS, "TPS: ", String.format("%.1f", TickRateUtil.INSTANCE.getTPS()), accent, isEditing));
            if (INSTANCE.showBps.getValue()) {
                double deltaX = mc.player.getX() - mc.player.lastRenderX;
                double deltaZ = mc.player.getZ() - mc.player.lastRenderZ;
                double speed = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ) * 20;
                renderElementScaled(context, HudElement.BPS, () -> renderComponent(context, tr, HudElement.BPS, "BPS: ", String.format("%.1f", speed), accent, isEditing));
            }
        }
        if (INSTANCE.moduleList.getValue()) {
            renderElementScaled(context, HudElement.MODULE_LIST, () -> drawModuleList(context, tr, isEditing));
        }
        if (INSTANCE.hotKeys.getValue()) {
            renderElementScaled(context, HudElement.HOT_KEYS, () -> drawHotKeys(context, tr, isEditing));
        }
        // Module state feedback is always visible; it is independent from the
        // optional HUD element toggle so enabling HUD cannot hide it.
        renderElementScaled(context, HudElement.NOTIFICATIONS, () -> drawNotifications(context, tr, isEditing));
        if (INSTANCE.showCompass.getValue()) {
            renderElementScaled(context, HudElement.COMPASS, () -> drawCompass(context, tr, isEditing));
        }
        if (INSTANCE.totemCounter.getValue()) {
            renderElementScaled(context, HudElement.TOTEM_COUNTER, () -> drawTotemCounter(context, tr, isEditing));
        }
        if (INSTANCE.keystrokes.getValue()) {
            renderElementScaled(context, HudElement.KEYSTROKES, () -> drawKeystrokes(context, tr, isEditing));
        }
        if (INSTANCE.armorHud.getValue()) {
            renderElementScaled(context, HudElement.ARMOR_HUD, () -> drawArmorHud(context, tr, isEditing));
        }
        if (INSTANCE.inventoryHud.getValue()) renderElementScaled(context, HudElement.INVENTORY, () -> drawInventoryPanel(context, tr, false, isEditing));
        if (INSTANCE.hotbarHud.getValue()) renderElementScaled(context, HudElement.HOTBAR, () -> drawInventoryPanel(context, tr, true, isEditing));
        if (INSTANCE.staffList.getValue()) {
            renderElementScaled(context, HudElement.STAFF_LIST, () -> drawStaffList(context, tr, isEditing));
        }
        if (INSTANCE.frostLogo.getValue() && !INSTANCE.hudStyle.is("Minar")) {
            renderElementScaled(context, HudElement.FROST_LOGO, () -> drawFrostLogo(context, isEditing));
        }
        if (INSTANCE.potionUi.getValue()) {
            renderElementScaled(context, HudElement.POTION_UI, () -> drawPotionUi(context, tr, isEditing));
        }

        // Text, item icons and textured marks are deferred by DrawContext.
        // They must be emitted while the same matrix that positioned them is
        // still active; Freelook otherwise exposes them as missing panels.
        context.drawDeferredElements();
        context.getMatrices().popMatrix();
        ZenyaFont.setHudRendering(false);
        activeHudScale = 1.0f;

        // Save when screen closes
        if (lastScreen != null && mc.currentScreen == null) {
            if (lastScreen instanceof net.minecraft.client.gui.screen.ChatScreen || lastScreen instanceof ClickGUI) {
                ModuleManager.INSTANCE.saveConfig();
            }
        }
        lastScreen = mc.currentScreen;
    }

    public static void pushModuleNotification(Module module, boolean enabled) {
        if (module == null) return;
        long now = System.currentTimeMillis();
        long lifetime = notificationLifetimeMs();
        String title = module.getDisplayName();
        enqueueNotification(new NotificationEntry(title, enabled ? "Enabled" : "Disabled", getModuleIcon(module), now, enabled));
        trimNotifications();
    }

    private static int forceOpaque(int color) {
        return 0xFF000000 | (color & 0xFFFFFF);
    }

    /** Captures one timestamp/config snapshot for every HUD renderer in this frame. */
    public static void beginColorFrame() {
        if (INSTANCE == null) return;
        HudColorAnimator.beginFrame(System.nanoTime(), INSTANCE.colorShading.getValue(),
                INSTANCE.shadingSpeed.getValue(), INSTANCE.gradientSpread.getValue(), INSTANCE.darkStrength.getValue(),
                INSTANCE.highlightStrength.getValue(), INSTANCE.highlightWidth.getValue(), INSTANCE.breathing.getValue(),
                INSTANCE.breathingStrength.getValue(), INSTANCE.breathingSpeed.getValue(), INSTANCE.flowDirection.getValue());
    }

    private static int themeAccent(int index) {
        int base = Themes.isRainbow() ? Themes.rainbowAt(index, .05f) : Themes.currentTheme().accentArgb();
        return HudColorAnimator.colorAt(base, index * 28f, index * 11f);
    }

    private static int themeAccentAt(float x, float y) {
        return HudColorAnimator.colorAt(Themes.currentTheme().accentArgb(), x, y);
    }

    /** Position-aware accent for HUD modules rendered outside this class. */
    public static int animatedThemeColor(int baseArgb, float x, float y) {
        return Themes.isRainbow() ? baseArgb : HudColorAnimator.colorAt(baseArgb, x, y);
    }

    /** Pushes a detection card using a caller-supplied icon. */
    public static void pushDetectionNotification(String title, String message, net.minecraft.item.Item icon) {
        if (title == null || message == null || icon == null) return;
        long now = System.currentTimeMillis();
        long lifetime = notificationLifetimeMs();
        enqueueNotification(new NotificationEntry(title, message, icon, now, true));
        trimNotifications();
    }

    private static void enqueueNotification(NotificationEntry incoming) {
        long lifetime = notificationLifetimeMs();
        for (NotificationEntry previous : NOTIFICATIONS) {
            if (previous.title.equals(incoming.title) && !notificationExpired(previous, incoming.createdAt, lifetime)) {
                incoming.visualY = previous.visualY;
                if (previous.message.equals(incoming.message)) incoming.repeats = Math.min(99, previous.repeats + 1);
                break;
            }
        }
        NOTIFICATIONS.removeIf(entry -> entry.title.equals(incoming.title) || notificationExpired(entry, incoming.createdAt, lifetime));
        NOTIFICATIONS.add(0, incoming);
    }

    private static void trimNotifications() {
        int limit = INSTANCE == null ? 4 : Math.max(1, Math.min(6, INSTANCE.notificationLimit.getValue()));
        while (NOTIFICATIONS.size() > limit) NOTIFICATIONS.remove(NOTIFICATIONS.size() - 1);
    }

    private static boolean notificationsCompact() {
        return INSTANCE != null && INSTANCE.notificationStyle.is("Compact");
    }

    private static boolean notificationsBar() {
        return INSTANCE != null && INSTANCE.notificationStyle.is("Bar");
    }

    private static long notificationLifetimeMs() {
        int seconds = INSTANCE == null ? 2 : INSTANCE.notificationTime.getValue();
        return Math.max(1, Math.min(5, seconds)) * 1000L;
    }

    private static int getPing(MinecraftClient mc) {
        try {
            if (mc.getNetworkHandler() != null) {
                var entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                if (entry != null) return entry.getLatency();
            }
        } catch (Exception ignored) {
        }
        return 0;
    }

    private static void drawCombatHud(DrawContext context, TextRenderer tr, MinecraftClient mc, int accent, boolean editing) {
        long now = System.currentTimeMillis();
        java.util.List<String> headerItems = new java.util.ArrayList<>();
        if (INSTANCE.watermark.getValue()) headerItems.add("Frost");
        if (INSTANCE.showPing.getValue()) headerItems.add(getPing(mc) + "ms");
        if (INSTANCE.showFps.getValue()) headerItems.add(mc.getCurrentFps() + " fps");
        if (INSTANCE.showTime.getValue()) headerItems.add(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        if (!headerItems.isEmpty()) {
            int width = 16 + Math.max(0, headerItems.size() - 1) * 14;
            for (int i = 0; i < headerItems.size(); i++) {
                width += i == 0 ? ZenyaFont.emphasisWidth(tr, headerItems.get(i)) : ZenyaFont.width(tr, headerItems.get(i));
            }
            int finalWidth = width;
            renderElementScaled(context, HudElement.WATERMARK,
                    () -> drawCombatHeader(context, tr, headerItems, finalWidth, accent, now, editing));
        }
        if (INSTANCE.showXyz.getValue()) {
            int[] pos = getElementPos(HudElement.XYZ);
            String text = String.format(java.util.Locale.ROOT, "XYZ  %.1f  %.1f  %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
            drawCombatStat(context, tr, HudElement.XYZ, pos, text, accent, editing);
        }
        if (INSTANCE.showTps.getValue()) {
            int[] pos = getElementPos(HudElement.TPS);
            drawCombatStat(context, tr, HudElement.TPS, pos,
                    String.format(java.util.Locale.ROOT, "TPS  %.1f", TickRateUtil.INSTANCE.getTPS()), accent, editing);
        }
        if (INSTANCE.showBps.getValue()) {
            double dx = mc.player.getX() - mc.player.lastRenderX;
            double dz = mc.player.getZ() - mc.player.lastRenderZ;
            int[] pos = getElementPos(HudElement.BPS);
            drawCombatStat(context, tr, HudElement.BPS, pos,
                    String.format(java.util.Locale.ROOT, "BPS  %.1f", Math.sqrt(dx * dx + dz * dz) * 20.0), accent, editing);
        }
    }

    /** One pill of the Original strip: a vector glyph followed by its readout. */
    private record HudChip(HudElement element, String icon, String text) {}

    /** Two-row pill HUD ported from the supplied layout, using Frost artwork throughout. */
    private static void drawMinarHud(DrawContext context, TextRenderer tr, MinecraftClient mc,
                                     int accent, boolean editing) {
        if (!INSTANCE.watermark.getValue()) return;
        long frame = System.nanoTime();
        boolean firstValueFrame = minarValueFrame == 0;
        double dt = firstValueFrame ? 1.0 / 60.0 : Math.min(.1, (frame - minarValueFrame) / 1_000_000_000.0);
        minarValueFrame = frame;
        double response = 1.0 - Math.exp(-13.0 * dt);
        if (firstValueFrame) {
            minarX=mc.player.getX(); minarY=mc.player.getY(); minarZ=mc.player.getZ();
            minarPing=getPing(mc); minarTps=TickRateUtil.INSTANCE.getTPS();
            double firstDx=mc.player.getX()-mc.player.lastRenderX, firstDz=mc.player.getZ()-mc.player.lastRenderZ;
            minarBps=Math.sqrt(firstDx*firstDx+firstDz*firstDz)*20.0;
        }
        minarX += (mc.player.getX() - minarX) * response;
        minarY += (mc.player.getY() - minarY) * response;
        minarZ += (mc.player.getZ() - minarZ) * response;
        minarPing += (getPing(mc) - minarPing) * response;
        minarTps += (TickRateUtil.INSTANCE.getTPS() - minarTps) * response;
        double dxNow = mc.player.getX() - mc.player.lastRenderX, dzNow = mc.player.getZ() - mc.player.lastRenderZ;
        minarBps += (Math.sqrt(dxNow * dxNow + dzNow * dzNow) * 20.0 - minarBps) * response;
        List<HudChip> top = new ArrayList<>();
        if (INSTANCE.showUsername.getValue()) top.add(new HudChip(HudElement.USERNAME, "user", mc.player.getGameProfile().name()));
        if (INSTANCE.showPing.getValue()) top.add(new HudChip(HudElement.PING, "globe", String.format(java.util.Locale.ROOT, "%4.0f ms", minarPing)));

        List<HudChip> bottom = new ArrayList<>();
        if (INSTANCE.showXyz.getValue()) bottom.add(new HudChip(HudElement.XYZ, "package",
                String.format(java.util.Locale.ROOT, "%6.0f %4.0f %6.0f", minarX, minarY, minarZ)));
        if (INSTANCE.showBps.getValue()) {
            bottom.add(new HudChip(HudElement.BPS, "rocket",
                    String.format(java.util.Locale.ROOT, "%4.1f BPS", minarBps)));
        }
        if (INSTANCE.showTps.getValue()) bottom.add(new HudChip(HudElement.TPS, "clock",
                String.format(java.util.Locale.ROOT, "%4.1f TPS", minarTps)));

        int brandWidth = 34 + ZenyaFont.emphasisWidth(tr, "Frost+");
        int topWidth = brandWidth + 3 + minarPillRowWidth(tr, top);
        int bottomWidth = minarPillRowWidth(tr, bottom);
        int[] origin = getElementPos(HudElement.WATERMARK);
        drawMinarBrand(context, tr, origin[0], origin[1], brandWidth, accent);
        if (!top.isEmpty()) drawMinarPillRow(context, tr, top, origin[0] + brandWidth + 3, origin[1], accent);
        if (!bottom.isEmpty()) drawMinarPillRow(context, tr, bottom, origin[0], origin[1] + 25, accent);
        int height = bottom.isEmpty() ? 22 : 47;
        if (editing) handleDrag(HudElement.WATERMARK, origin[0], origin[1],
                Math.max(topWidth, bottomWidth), height, 0, 0);
    }

    private static void drawMinarBrand(DrawContext context, TextRenderer tr, int x, int y, int width, int accent) {
        minarGlassPanel(context, x, y, width, 22, 7f, accent);
        // The Frost mark follows the selected theme directly and samples the
        // same frame-locked shading animation as the rest of the Minar HUD.
        int logoColor = animatedThemeColor(Themes.currentTheme().accentArgb(), x + 12, y + 11);
        FrostBrandRenderer.drawHud(context, x + 5, y + 4, 14, 14, logoColor);
        RenderUtil.drawRoundedRect(context, x + 22, y + 6, 1, 10, .5f, withAlpha(accent, 76), false);
        ZenyaFont.drawEmphasis(context, tr, "Frost+", x + 27, y + 7,
                blendArgb(TEXT_PRIMARY, themeAccentAt(x + 30, y + 11), .22f), false);
    }

    private static int minarRowWidth(TextRenderer tr, List<HudChip> chips) {
        int width = 10;
        for (HudChip chip : chips) width += 16 + ZenyaFont.width(tr, chip.text()) + 11;
        return Math.max(42, width);
    }

    private static int minarPillRowWidth(TextRenderer tr, List<HudChip> chips) {
        int width = 0;
        for (int i = 0; i < chips.size(); i++) {
            if (i > 0) width += 3;
            width += 24 + ZenyaFont.width(tr, chips.get(i).text()) + 9;
        }
        return width;
    }

    private static void drawMinarRow(DrawContext context, TextRenderer tr, List<HudChip> chips,
                                     int x, int y, int width, int accent) {
        minarGlassPanel(context, x, y, width, 22, 7f, accent);
        int cursor = x + 7;
        for (int i = 0; i < chips.size(); i++) {
            HudChip chip = chips.get(i);
            if (i > 0) {
                RenderUtil.drawRoundedRect(context, cursor - 5, y + 6, 1, 10, .5f, withAlpha(accent, 72), false);
            }
            FrostIcons.draw(context, chip.icon(), cursor, y + 5, 12f, hudIconColor(accent, TEXT_PRIMARY));
            cursor += 17;
            ZenyaFont.draw(context, tr, chip.text(), cursor, y + 7,
                    blendArgb(TEXT_PRIMARY, combatColorAt(Themes.currentTheme().accentArgb(), cursor, y + 11f), .16f), false);
            cursor += ZenyaFont.width(tr, chip.text()) + 11;
        }
    }

    private static void drawMinarPillRow(DrawContext context, TextRenderer tr, List<HudChip> chips,
                                         int x, int y, int accent) {
        int cursor = x;
        for (HudChip chip : chips) {
            int width = 24 + ZenyaFont.width(tr, chip.text()) + 9;
            minarGlassPanel(context, cursor, y, width, 22, 7f, accent);
            FrostIcons.draw(context, chip.icon(), cursor + 6, y + 5, 12f, hudIconColor(accent, TEXT_PRIMARY));
            RenderUtil.drawRoundedRect(context, cursor + 21, y + 6, 1, 10, .5f, withAlpha(accent, 68), false);
            ZenyaFont.draw(context, tr, chip.text(), cursor + 26, y + 7, TEXT_PRIMARY, false);
            cursor += width + 3;
        }
    }

    private static void drawMinarLogoBox(DrawContext context, int x, int y, int size, int accent) {
        minarGlassPanel(context, x, y, size, size, 7f, accent);
        FrostBrandRenderer.drawHud(context, x + 3, y + 3, size - 6, size - 6,
                hudIconColor(accent, TEXT_PRIMARY));
    }

    private static void drawMinarIconBox(DrawContext context, int x, int y, int size, String icon, int accent) {
        minarGlassPanel(context, x, y, size, size, 7f, accent);
        FrostIcons.draw(context, icon, x + 5, y + 5, size - 10, hudIconColor(accent, TEXT_PRIMARY));
    }

    /** Minar always uses the real cached world blur unless HUD quality is explicitly Performance. */
    private static void minarGlassPanel(DrawContext context, float x, float y, float width, float height,
                                        float radius, int accent) {
        long now = System.currentTimeMillis();
        int top = blendArgb(hudSurfaceAt(x + width * .5f, y, .05f, now), 0xFFFFFFFF, .035f);
        int middle = hudSurfaceAt(x + width * .5f, y + height * .5f, .48f, now);
        int bottom = blendArgb(hudSurfaceAt(x + width * .5f, y + height, .95f, now), 0xFF02060C, .08f);
        if (hudPerformanceMode()) {
            RenderUtil.drawRoundedRect(context, x, y, width, height, radius, false,
                    top, top, top, middle, middle, middle, bottom, bottom, bottom);
        } else {
            RenderUtil.drawFrostedPanel(context, x, y, width, height, radius, radius, radius, radius,
                    top, middle, bottom);
        }
        int edge = Themes.isRainbow() ? accent : themeAccentAt(x + width * .5f, y + height * .5f);
        RenderUtil.drawOutline(context, x, y, width, height, radius, .65f, withAlpha(edge, 72), false);
        RenderUtil.drawRoundedRect(context, x + 3, y + 1, Math.max(0, width - 6), 1, .5f,
                withAlpha(0xFFFFFFFF, 18), false);
    }

    /**
     * Original layout: independent rounded pills that flow left to right and
     * wrap, each carrying its own icon. Unlike the Clean header this keeps every
     * stat visually separate, which is what makes it readable at a glance.
     */
    private static void drawOriginalHud(DrawContext context, TextRenderer tr, MinecraftClient mc,
                                        int accent, boolean editing) {
        java.util.List<HudChip> chips = new java.util.ArrayList<>();
        if (INSTANCE.watermark.getValue()) chips.add(new HudChip(HudElement.WATERMARK, "snowflake", "Frost+"));
        if (INSTANCE.showUsername.getValue()) chips.add(new HudChip(HudElement.USERNAME, "user", mc.player.getGameProfile().name()));
        if (INSTANCE.showFps.getValue()) chips.add(new HudChip(HudElement.FPS, "flame", mc.getCurrentFps() + " fps"));
        if (INSTANCE.showPing.getValue()) chips.add(new HudChip(HudElement.PING, "globe", getPing(mc) + " Ping"));
        if (INSTANCE.showTps.getValue()) {
            chips.add(new HudChip(HudElement.TPS, "clock", String.format(java.util.Locale.ROOT, "%.1f Ticks",
                    TickRateUtil.INSTANCE.getTPS())));
        }
        if (INSTANCE.showBps.getValue()) {
            double dx = mc.player.getX() - mc.player.lastRenderX;
            double dz = mc.player.getZ() - mc.player.lastRenderZ;
            chips.add(new HudChip(HudElement.BPS, "rocket", String.format(java.util.Locale.ROOT, "%.1f Bps",
                    Math.sqrt(dx * dx + dz * dz) * 20.0)));
        }
        if (INSTANCE.showTime.getValue()) {
            chips.add(new HudChip(HudElement.TIME, "clock", LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"))));
        }
        if (INSTANCE.showXyz.getValue()) {
            chips.add(new HudChip(HudElement.XYZ, "package", String.format(java.util.Locale.ROOT, "%.0f %.0f %.0f",
                    mc.player.getX(), mc.player.getY(), mc.player.getZ())));
        }
        if (chips.isEmpty()) return;
        for (HudChip chip : chips) renderElementScaled(context, chip.element(), () -> {
            int[] p = getElementPos(chip.element());
            int w = originalChipWidth(tr, chip);
            glassPanelBatched(context, p[0], p[1], w, 20, 7f, accent);
            FrostIcons.draw(context, chip.icon(), p[0] + 7, p[1] + 5, 11f, hudIconColor(accent, TEXT_PRIMARY));
            ZenyaFont.draw(context, tr, chip.text(), p[0] + 22, p[1] + 6, TEXT_PRIMARY, false);
            if (editing) handleDrag(chip.element(), w, 20);
        });
    }

    private static int originalChipWidth(TextRenderer tr, HudChip chip) {
        int text = chip.icon().equals("snowflake")
                ? ZenyaFont.emphasisWidth(tr, chip.text()) : ZenyaFont.width(tr, chip.text());
        return 22 + text + 9;
    }

    /**
     * Card listing every module that currently has a bind, newest binds last.
     * Uses the same glass surface as the rest of the HUD so it sits in the set
     * rather than beside it.
     */
    private static final java.util.List<Module> HOT_KEY_MODULES = new java.util.ArrayList<>();
    private static long hotKeysRefreshedAt;
    private static int hotKeysWidth = 118;

    /**
     * Binds change only when the user edits one, so rescanning and re-measuring
     * every module on every frame is pure waste. Refresh twice a second instead.
     */
    private static void refreshHotKeys(TextRenderer tr) {
        long now = System.currentTimeMillis();
        if (now - hotKeysRefreshedAt < 500L && !HOT_KEY_MODULES.isEmpty()) return;
        hotKeysRefreshedAt = now;
        HOT_KEY_MODULES.clear();
        for (Module module : ModuleManager.INSTANCE.getModules()) {
            if (module.getBind() != 0) HOT_KEY_MODULES.add(module);
        }
        HOT_KEY_MODULES.sort(java.util.Comparator.comparing(Module::getDisplayName, String.CASE_INSENSITIVE_ORDER));
        int width = 118;
        for (Module module : HOT_KEY_MODULES) {
            String key = ClickGUI.getKeyDisplayNameStatic(module.getBind());
            width = Math.max(width, 18 + ZenyaFont.width(tr, module.getDisplayName())
                    + 14 + ZenyaFont.detailWidth(tr, key) + 18);
        }
        hotKeysWidth = width;
    }

    private static void drawHotKeys(DrawContext context, TextRenderer tr, boolean isEditing) {
        refreshHotKeys(tr);
        java.util.List<Module> bound = HOT_KEY_MODULES;

        int[] pos = getElementPos(HudElement.HOT_KEYS);
        int rowH = 14;
        int headerH = 22;
        int accent = themeAccent(0);
        int width = hotKeysWidth;
        int height = headerH + Math.max(1, bound.size()) * rowH + 6;

        if (isEditing) {
            handleDrag(HudElement.HOT_KEYS, width, height);
            RenderUtil.drawOutline(context, pos[0], pos[1], width, height, 8f, 1f, 0x884A9CFF, false);
        }

        glassPanel(context, pos[0], pos[1], width, height, 8f, accent);
        FrostIcons.draw(context, "keyboard", pos[0] + 8, pos[1] + 5, 12f,
                hudIconColor(accent, TEXT_PRIMARY));
        ZenyaFont.drawEmphasis(context, tr, "Hot Keys", pos[0] + 23, pos[1] + 7, TEXT_PRIMARY, false);
        RenderUtil.drawRoundedRect(context, pos[0] + 8, pos[1] + headerH - 4, width - 16, 1, .5f,
                withAlpha(accent, 90), false);

        if (bound.isEmpty()) {
            ZenyaFont.drawDetail(context, tr, "No modules bound", pos[0] + 10, pos[1] + headerH + 3,
                    0xFF8294AA, false);
            return;
        }
        int y = pos[1] + headerH + 1;
        for (Module module : bound) {
            String key = ClickGUI.getKeyDisplayNameStatic(module.getBind());
            int keyW = ZenyaFont.detailWidth(tr, key) + 10;
            int keyX = pos[0] + width - 8 - keyW;
            // Enabled modules take the accent so the card doubles as a state readout.
            ZenyaFont.draw(context, tr, module.getDisplayName(), pos[0] + 10, y + 2,
                    module.isEnabled() ? accent : 0xFFD5DCE5, false);
            RenderUtil.drawRoundedRect(context, keyX, y, keyW, 11, 3.5f, withAlpha(accent, 46), false);
            RenderUtil.drawOutline(context, keyX, y, keyW, 11, 3.5f, 0.6f, withAlpha(accent, 105), false);
            ZenyaFont.drawDetail(context, tr, key, keyX + 5, y + 2, TEXT_PRIMARY, false);
            y += rowH;
        }
    }

    private static void drawCombatHeader(DrawContext context, TextRenderer tr, java.util.List<String> items,
                                         int width, int accent, long now, boolean editing) {
        int[] origin = getElementPos(HudElement.WATERMARK);
        if (editing) handleDrag(HudElement.WATERMARK, origin[0], origin[1], width, 20, 0, 0);
        glassPanel(context, origin[0], origin[1], width, 20, 6f, accent);
        int x = origin[0] + 8;
        for (int i = 0; i < items.size(); i++) {
            String item = items.get(i);
            if (i > 0) RenderUtil.drawRoundedRect(context, x - 7, origin[1] + 5, 1, 10, 0.5f, withAlpha(accent, 190), false);
            int itemColor = combatColorAt(Themes.currentTheme().accentArgb(), x, origin[1] + 10f);
            if (i == 0) ZenyaFont.drawEmphasis(context, tr, item, x, origin[1] + 6, itemColor, false);
            else ZenyaFont.draw(context, tr, item, x, origin[1] + 6, itemColor, false);
            x += (i == 0 ? ZenyaFont.emphasisWidth(tr, item) : ZenyaFont.width(tr, item)) + 14;
        }
    }

    private static void drawCombatStat(DrawContext context, TextRenderer tr, HudElement element,
                                       int[] pos, String text, int color, boolean editing) {
        float scale = getElementScale(element);
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(pos[0], pos[1]);
        context.getMatrices().scale(scale, scale);
        context.getMatrices().translate(-pos[0], -pos[1]);
        int width = ZenyaFont.width(tr, text) + 16;
        if (editing) handleDrag(element, pos[0], pos[1], width, 16, 0, 0);
        glassPanel(context, pos[0], pos[1], width, 16, 5f, color);
        ZenyaFont.draw(context, tr, text, pos[0] + 8, pos[1] + 5,
                combatColorAt(Themes.currentTheme().accentArgb(), pos[0] + width * .5f, pos[1] + 8f), false);
        context.drawDeferredElements();
        context.getMatrices().popMatrix();
    }

    private static int combatColor(int base, float index, long now) {
        if (INSTANCE == null || !INSTANCE.colorShading.getValue()) return TEXT_PRIMARY;
        return HudColorAnimator.colorAt(base, index * 28f, index * 11f);
    }

    private static int combatColorAt(int base, float x, float y) {
        if (INSTANCE == null || !INSTANCE.colorShading.getValue()) return TEXT_PRIMARY;
        return HudColorAnimator.colorAt(base, x, y);
    }

    /** One shared tone, opacity and animated tint for every HUD background. */
    private static int hudSurface(float screenY, long now) {
        return hudSurfaceAt(0f, screenY, 0.5f, now);
    }

    /**
     * Surface colour at a vertical position inside a panel. {@code t} runs from 0 at
     * the top edge to 1 at the bottom, giving every panel a soft glass highlight
     * above and a cooler shade below while the opacity stays steady.
     */
    private static int hudSurfaceAt(float screenY, float t, long now) {
        return hudSurfaceAt(0f, screenY, t, now);
    }

    private static int hudSurfaceAt(float screenX, float screenY, float t, long now) {
        // Keep the glass neutral, then add only a restrained position-based theme tint.
        boolean milky = GuiSettings.milkyBlurEnabled();
        int base = Themes.sharedGlassSurface(0.18f, false);
        int deep = base;
        float shade = clamp01(t);
        int surface = blendArgb(deep, 0xFFFFFFFF, (1f - shade) * 0.05f);
        surface = blendArgb(surface, 0xFF02060C, shade * 0.18f);
        surface = blendArgb(surface, HudColorAnimator.colorAt(Themes.currentTheme().accentArgb(), screenX, screenY), .075f);
        if (milky) surface = blendArgb(surface, 0xFFEFF7FC, 0.30f);
        int alpha = Math.round(((base >>> 24) & 255) * GuiSettings.panelAlphaScale());
        return withAlpha(surface, alpha);
    }

    private static int[] hudVerticalGradient(int top, int bottom) {
        int middle = blendArgb(top, bottom, 0.5f);
        return new int[]{top, top, top, middle, middle, middle, bottom, bottom, bottom};
    }

    private static int[] hudHorizontalGradient(int left, int right) {
        int middle = blendArgb(left, right, 0.5f);
        return new int[]{left, middle, right, left, middle, right, left, middle, right};
    }

    private static float hudSmoothStep(float value) {
        float t = clamp01(value);
        return t * t * (3f - 2f * t);
    }

    private static float hudEaseOutBack(float value) {
        float t = clamp01(value) - 1f;
        float overshoot = 1.25f;
        return 1f + (overshoot + 1f) * t * t * t + overshoot * t * t;
    }

    private static void renderComponent(DrawContext context, TextRenderer tr, HudElement el, String label, String value, int accent, boolean isEditing) {
        int[] pos = getElementPos(el);
        boolean watermark = el == HudElement.WATERMARK;
        int labelW = watermark ? ZenyaFont.emphasisWidth(tr, label) : ZenyaFont.width(tr, label);
        int valueW = ZenyaFont.width(tr, value);
        int bw = labelW + valueW + 18;
        int bh = watermark ? 20 : 16;

        if (isEditing) {
            handleDrag(el, bw, bh);
            RenderUtil.drawOutline(context, pos[0], pos[1], bw, bh, 5f, 1f, 0x887EA8C0, false);
        }

        // The panel border stays a steady tone (rainbow or plain accent); only
        // the text underneath shades and glows with Color Shading.
        boolean rainbow = Themes.isRainbow();
        int borderAccent = rainbow ? Themes.rainbowAt(el.ordinal(), 0.05f) : accent;
        long now = System.currentTimeMillis();

        if (watermark) {
            glassPanel(context, pos[0], pos[1], bw, bh, 6f, borderAccent);
            int watermarkText = rainbow ? borderAccent : combatColorAt(Themes.currentTheme().accentArgb(), pos[0] + bw * .5f, pos[1] + bh * .5f);
            ZenyaFont.drawEmphasis(context, tr, label, pos[0] + 9, pos[1] + 6, watermarkText, false);
        } else {
            glassPanel(context, pos[0], pos[1], bw, bh, 5f, borderAccent);
            ZenyaFont.drawDetail(context, tr, label.toUpperCase(java.util.Locale.ROOT), pos[0] + 8, pos[1] + 5,
                    0xFFF2F6FA, false);
            int valueColor = rainbow ? borderAccent : combatColorAt(Themes.currentTheme().accentArgb(), pos[0] + 8 + labelW, pos[1] + bh * .5f);
            ZenyaFont.draw(context, tr, value, pos[0] + 8 + labelW, pos[1] + 5,
                    withAlpha(valueColor, 255), false);
        }
    }

    private static void renderElementScaled(DrawContext context, HudElement element, Runnable renderer) {
        float scale = getElementScale(element);
        int[] pivot = getElementPos(element);
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(pivot[0], pivot[1]);
        context.getMatrices().scale(scale, scale);
        context.getMatrices().translate(-pivot[0], -pivot[1]);
        renderer.run();
        // Custom fonts and items can be deferred; flush them before restoring
        // the matrix so their element-specific scale is preserved.
        context.drawDeferredElements();
        context.getMatrices().popMatrix();
    }

    public static boolean handleEditorScroll(double mouseX, double mouseY, double amount) {
        if (INSTANCE == null || !INSTANCE.isEnabled() || amount == 0.0) return false;
        MinecraftClient client = MinecraftClient.getInstance();
        if (!(client.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen)
                && !(client.currentScreen instanceof net.minecraft.client.gui.screen.ingame.InventoryScreen)) return false;
        HudElement hovered = null;
        float smallestArea = Float.MAX_VALUE;
        for (var entry : editorBounds.entrySet()) {
            HudBounds b = entry.getValue();
            if (b.contains(mouseX, mouseY) && b.width * b.height < smallestArea) {
                hovered = entry.getKey();
                smallestArea = b.width * b.height;
            }
        }
        if (hovered == null) return false;
        float step = amount > 0 ? 0.05f : -0.05f;
        setElementScale(hovered, Math.round((getElementScale(hovered) + step) * 20.0f) / 20.0f);
        ModuleManager.INSTANCE.saveConfig();
        return true;
    }

    private static void handleDrag(HudElement el, int w, int h) {
        int[] pos = getElementPos(el);
        handleDrag(el, pos[0], pos[1], w, h, 0, 0);
    }

    private static void handleDrag(HudElement el, int x, int y, int w, int h, int storeOffsetX, int storeOffsetY) {
        MinecraftClient mc = MinecraftClient.getInstance();
        double mx = mc.mouse.getX() * (double) mc.getWindow().getScaledWidth() / (double) mc.getWindow().getWidth();
        double my = mc.mouse.getY() * (double) mc.getWindow().getScaledHeight() / (double) mc.getWindow().getHeight();
        if (activeHudScale != 1.0f) {
            mx = hudCenterX + (mx - hudCenterX) / activeHudScale;
            my = hudCenterY + (my - hudCenterY) / activeHudScale;
        }

        int[] pos = getElementPos(el);
        float elementScale = getElementScale(el);
        float visualX = pos[0] + (x - pos[0]) * elementScale;
        float visualY = pos[1] + (y - pos[1]) * elementScale;
        editorBounds.put(el, new HudBounds(visualX, visualY, w * elementScale, h * elementScale));
        mx = pos[0] + (mx - pos[0]) / elementScale;
        my = pos[1] + (my - pos[1]) / elementScale;
        boolean blocked = mc.currentScreen instanceof com.zenya.gui.HudEditorScreen editor && editor.blocksHudDrag(mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth(), mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight());
        double screenMouseX = mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth();
        double screenMouseY = mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight();
        blocked |= el == HudElement.SPOTIFY_HUD && com.zenya.module.modules.misc.SpotifyHUD.overControls(screenMouseX, screenMouseY)
                || el == HudElement.ALBUM_COVER && com.zenya.module.modules.render.AlbumCover.overControls(screenMouseX, screenMouseY);
        boolean hovered = !blocked && mx >= x && mx <= x + w && my >= y && my <= y + h;

        if (org.lwjgl.glfw.GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS) {
            if (hovered && !isAnyDragging() && !(mc.currentScreen instanceof com.zenya.gui.HudEditorScreen)) {
                dragging.put(el, true);
                dragX = (int) ((mx - pos[0]) * elementScale);
                dragY = (int) ((my - pos[1]) * elementScale);
            }
            if (dragging.getOrDefault(el, false)) {
                pos[0] = Math.round(pos[0] + (float)(mx - pos[0]) * elementScale - dragX);
                pos[1] = Math.round(pos[1] + (float)(my - pos[1]) * elementScale - dragY);
                int screenW = mc.getWindow().getScaledWidth();
                int screenH = mc.getWindow().getScaledHeight();
                // Bounds must be calculated in the pre-scaled HUD coordinate space.
                // Clamping to zero left a visible gap at the top and left whenever
                // HUD_SCALE was below 1.0.
                int minX = Math.round(hudCenterX - hudCenterX / activeHudScale);
                int minY = Math.round(hudCenterY - hudCenterY / activeHudScale);
                int maxX = Math.round(hudCenterX + (screenW - hudCenterX) / activeHudScale - w * elementScale);
                int maxY = Math.round(hudCenterY + (screenH - hudCenterY) / activeHudScale - h * elementScale);
                pos[0] = Math.max(minX + storeOffsetX, Math.min(maxX + storeOffsetX, pos[0]));
                pos[1] = Math.max(minY, Math.min(maxY, pos[1]));
            }
        } else {
            if (dragging.getOrDefault(el, false)) {
                // Just dropped
                ModuleManager.INSTANCE.saveConfig();
            }
            dragging.put(el, false);
        }
    }

    public static void beginEditorDrag(double mouseX, double mouseY) {
        dragging.clear();
        for (var e : editorBounds.entrySet()) if (e.getValue().contains(mouseX, mouseY)) {
            int[] position = getElementPos(e.getKey());
            dragging.put(e.getKey(), true);
            dragX = (int) (mouseX - position[0]); dragY = (int) (mouseY - position[1]);
            return;
        }
    }
    public static void endEditorDrag() { dragging.clear(); }

    private static boolean isAnyDragging() {
        for (boolean b : dragging.values()) if (b) return true;
        return false;
    }

    private record HudBounds(float x, float y, float width, float height) {
        boolean contains(double px, double py) {
            return px >= x && px <= x + width && py >= y && py <= y + height;
        }
    }

    private record ModuleLabel(String source, String text, int width) {}

    private static String moduleLabel(Module module) {
        return moduleLabels.get(module).text();
    }

    private static final java.util.Map<Module, Float> moduleVisualWidths = new java.util.IdentityHashMap<>();

    private static void drawModuleList(DrawContext context, TextRenderer tr, boolean isEditing) {
        int[] pos = getElementPos(HudElement.MODULE_LIST);
        // Keep module-list metrics shared by every HUD style. Minar should not
        // silently switch to a second renderer or a different row layout.
        boolean minar = false;
        // Use the shared frosted surface for module rows in every HUD mode.
        // Performance quality still downgrades it to the flat fallback.
        boolean minarBlur = true;
        long frame = System.nanoTime();
        boolean initial = lastModuleFrame == 0 || frame - lastModuleFrame > 500_000_000L;
        float dt = initial ? 0f : Math.min(0.05f, (frame - lastModuleFrame) / 1_000_000_000f);
        lastModuleFrame = frame;
        float blend = 1f - (float) Math.exp(-14f * dt);
        boolean measure = frame >= nextModuleMeasure;
        if (measure) nextModuleMeasure = frame + 250_000_000L;
        ENABLED_BUFFER.clear();
        for (Module module : ModuleManager.INSTANCE.getModules()) {
            if (module.getCategory() == Category.CLIENT) continue;
            float target = module.isEnabled() ? 1f : 0f;
            float progress = initial ? target : moduleAnimations.getOrDefault(module, 0f);
            progress += (target - progress) * blend;
            if (Math.abs(progress - target) < 0.004f) progress = target;
            if (progress == 0f) { moduleAnimations.remove(module); moduleVisualWidths.remove(module); }
            else {
                moduleAnimations.put(module, progress);
                ModuleLabel cached = moduleLabels.get(module);
                String source = module.getDisplayName();
                if (measure || cached == null || !cached.source().equals(source)) {
                    String label = source.toLowerCase(java.util.Locale.ROOT);
                    moduleLabels.put(module, new ModuleLabel(source, label,
                            minar ? ZenyaFont.interBlackWidth(tr, label) : ZenyaFont.width(tr, label)));
                }
                ENABLED_BUFFER.add(module);
            }
        }
        ENABLED_BUFFER.sort(Comparator.comparingInt((Module m) -> moduleLabels.get(m).width())
                .reversed().thenComparing(Hud::moduleLabel));
        MinecraftClient mc = MinecraftClient.getInstance();
        boolean onRight = pos[0] > mc.getWindow().getScaledWidth() / 2;
        if (ENABLED_BUFFER.isEmpty()) {
            if (isEditing) {
                int x = onRight ? pos[0] - 84 : pos[0];
                handleDrag(HudElement.MODULE_LIST, x, pos[1], 84, 16, onRight ? 84 : 0, 0);
                glassPanel(context, x, pos[1], 84, 16, 4f, themeAccent(0));
                ZenyaFont.draw(context, tr, "module list", x + 7, pos[1] + 3, TEXT_SECONDARY, false);
            }
            return;
        }

        final int rowHeight = minar ? Math.max(13, tr.fontHeight + 4)
                : Math.max(tr.fontHeight + 8, INSTANCE.moduleSpacing.getValue() + 4);
        final float gap = minar ? 1f : INSTANCE.moduleGap.getValue();
        int count = ENABLED_BUFFER.size();
        if (count > moduleWidths.length) {
            moduleWidths = new float[count * 2];
            moduleHeights = new float[count * 2];
        }
        float[] widths = moduleWidths;
        float[] heights = moduleHeights;
        float totalHeight = 0;
        int widest = 0;
        for (int i = 0; i < count; i++) {
            Module entry = ENABLED_BUFFER.get(i);
            float targetWidth = moduleLabels.get(entry).width() + (minar ? 12 : 22);
            float priorWidth = moduleVisualWidths.getOrDefault(entry, targetWidth);
            widths[i] = initial ? targetWidth : priorWidth + (targetWidth - priorWidth) * blend;
            moduleVisualWidths.put(entry, widths[i]);
            heights[i] = rowHeight * moduleAnimations.get(entry);
            totalHeight += heights[i];
            if (i + 1 < count) totalHeight += gap * moduleAnimations.get(entry);
            widest = Math.max(widest, (int) Math.ceil(widths[i]));
        }
        if (isEditing) {
            int x = onRight ? pos[0] - widest : pos[0];
            handleDrag(HudElement.MODULE_LIST, x, pos[1], widest, (int) Math.ceil(totalHeight), onRight ? widest : 0, 0);
        }
        long now = System.currentTimeMillis();
        int accent = themeAccent(0);
        float y = pos[1];
        context.drawDeferredElements();
        if (minar) {
            for (int i = 0; i < count; i++) {
                float width = widths[i], height = heights[i];
                float progress = moduleAnimations.get(ENABLED_BUFFER.get(i));
                if (height > 1f) {
                    float rowX = onRight ? pos[0] - width : pos[0];
                    int rowAccent = Themes.isRainbow() ? Themes.rainbowAt(i, .025f)
                            : combatColorAt(Themes.currentTheme().accentArgb(), rowX + width * .5f, y + height * .5f);
                    minarGlassPanel(context, rowX, y, width, height, Math.min(5f, height * .42f),
                            multiplyAlpha(rowAccent, progress));
                }
                y += height + gap * progress;
            }
            y = pos[1];
            for (int i = 0; i < count; i++) {
                Module module = ENABLED_BUFFER.get(i);
                float progress = moduleAnimations.get(module);
                float textAlpha = clamp01((heights[i] - tr.fontHeight - 1f) / Math.max(1f, rowHeight - tr.fontHeight - 1f));
                if (textAlpha > .025f) {
                    int labelWidth = moduleLabels.get(module).width();
                    float rowX = onRight ? pos[0] - widths[i] : pos[0];
                    float textX = rowX + (widths[i] - labelWidth) * .5f;
                    float textY = y + (heights[i] - tr.fontHeight) * .5f;
                    int textColor = blendArgb(TEXT_PRIMARY,
                            combatColorAt(Themes.currentTheme().accentArgb(), textX + labelWidth * .5f, textY), .08f);
                    ZenyaFont.drawInterBlack(context, tr, moduleLabel(module), textX, textY,
                            multiplyAlpha(textColor, textAlpha));
                }
                y += heights[i] + gap * progress;
            }
            return;
        }
        // Separate rows retain the original layout, using inexpensive gradient cards.
        for (int i = 0; i < count; i++) {
            float width = widths[i], height = heights[i];
            float progress = moduleAnimations.get(ENABLED_BUFFER.get(i));
            if (height > 1) {
                float x = onRight ? pos[0] - width : pos[0];
                int top = multiplyAlpha(hudSurfaceAt(x + width * .5f, y, 0f, now), progress);
                int bottom = multiplyAlpha(hudSurfaceAt(x + width * .5f, y + height, 1f, now), progress);
                int middle = blendArgb(top, bottom, .5f);
                if (minarBlur) {
                    minarGlassPanel(context, x, y, width, height, Math.min(6f, height / 2),
                            multiplyAlpha(accent, progress));
                } else {
                    RenderUtil.drawRoundedRect(context, x, y, width, height, Math.min(6f, height / 2), false,
                            top, top, top, middle, middle, middle, bottom, bottom, bottom);
                }
            }
            y += height + gap * progress;
        }
        y = pos[1];
        for (int i = 0; i < count; i++) {
            Module module = ENABLED_BUFFER.get(i);
            float progress = moduleAnimations.get(module);
            float textAlpha = clamp01((heights[i] - tr.fontHeight - 3f) / Math.max(1f, rowHeight - tr.fontHeight - 3f));
            if (textAlpha > .025f) {
                int x = onRight ? pos[0] - moduleLabels.get(module).width() - 11 : pos[0] + 11;
                int tinted = Themes.isRainbow() ? Themes.rainbowAt(i, .025f)
                        : combatColorAt(Themes.currentTheme().accentArgb(), x, y + heights[i] * .5f);
                int color = blendArgb(tinted, TEXT_PRIMARY, .42f);
                float textY = y + (heights[i] - tr.fontHeight) * .5f;
                int baseline = (int) Math.floor(textY);
                // Move the text and card together at fractional positions, without scaling glyphs.
                context.getMatrices().pushMatrix();
                context.getMatrices().translate(0f, textY - baseline);
                ZenyaFont.draw(context, tr, moduleLabel(module), x, baseline,
                        multiplyAlpha(color, textAlpha), false);
                context.getMatrices().popMatrix();
            }
            y += heights[i] + gap * progress;
        }
    }

    private static final int NOTIFICATION_W = 224;
    private static final int NOTIFICATION_H = 46;
    private static final int NOTIFICATION_GAP = 6;
    private static final long NOTIFICATION_ENTER_MS = 340L;
    private static final long NOTIFICATION_EXIT_MS = 300L;
    private static long lastNotificationFrame;

    private static boolean notificationExpired(NotificationEntry entry, long now, long lifetime) {
        return now - entry.createdAt > lifetime + NOTIFICATION_EXIT_MS;
    }

    private static void drawNotifications(DrawContext context, TextRenderer tr, boolean isEditing) {
        if (INSTANCE != null && !INSTANCE.notifications.getValue() && !isEditing) { NOTIFICATIONS.clear(); return; }
        long now = System.currentTimeMillis();
        long lifetime = notificationLifetimeMs();
        NOTIFICATIONS.removeIf(entry -> notificationExpired(entry, now, lifetime));
        long frame = System.nanoTime();
        float dt = lastNotificationFrame == 0L || frame - lastNotificationFrame > 500_000_000L
                ? 0f : Math.min(0.05f, (frame - lastNotificationFrame) / 1_000_000_000f);
        lastNotificationFrame = frame;
        float smoothing = 1f - (float) Math.exp(-16f * dt);

        boolean compact = notificationsCompact();
        boolean bar = notificationsBar();
        int width = bar ? 250 : compact ? 186 : NOTIFICATION_W;
        int rowH = bar ? 26 : compact ? 34 : NOTIFICATION_H;
        int gap = compact || bar ? 4 : NOTIFICATION_GAP;
        int height = Math.max(rowH, NOTIFICATIONS.size() * rowH + Math.max(0, NOTIFICATIONS.size() - 1) * gap);
        int[] pos = getElementPos(HudElement.NOTIFICATIONS);

        if (isEditing) {
            handleDrag(HudElement.NOTIFICATIONS, width, height);
            RenderUtil.drawOutline(context, pos[0], pos[1], width, height, 8f, 1f, 0x884A9CFF, false);
            if (NOTIFICATIONS.isEmpty()) {
                card(context, pos[0], pos[1], width, rowH);
                ZenyaFont.draw(context, tr, "[Notifications]", pos[0] + 12, pos[1] + 15, 0x88FFFFFF, false);
                return;
            }
        }

        if (NOTIFICATIONS.isEmpty()) {
            return;
        }

        boolean rainbow = Themes.isRainbow();
        // The newest card sits at the bottom. Older cards stack upwards and their
        // slot collapses smoothly as they leave, so the column never jumps.
        float cursor = pos[1] + height;
        int index = 0;
        for (NotificationEntry entry : NOTIFICATIONS) {
            long age = now - entry.createdAt;
            float enterRaw = clamp01(age / (float) NOTIFICATION_ENTER_MS);
            float exitRaw = clamp01((lifetime + NOTIFICATION_EXIT_MS - age) / (float) NOTIFICATION_EXIT_MS);
            float enter = easeOutCubic(enterRaw);
            float presence = easeOutCubic(exitRaw);
            float alpha = Math.min(easeOutCubic(enterRaw), presence);
            float slot = hudSmoothStep(exitRaw);
            cursor -= rowH * slot;
            float targetY = cursor;
            cursor -= gap * slot;
            if (Float.isNaN(entry.visualY)) entry.visualY = targetY + 8f;
            entry.visualY += (targetY - entry.visualY) * smoothing;
            float y = entry.visualY;
            String motion = INSTANCE == null ? "Slide" : INSTANCE.notificationMotion.getValue();
            float travel = (1f - enter) + (1f - presence);
            float x = pos[0];
            if ("Slide".equals(motion)) x += travel * 24f;
            else if ("Rise".equals(motion)) y += travel * 14f;

            int accentColor = rainbow ? Themes.rainbowAt(index, 0.05f) : themeAccent(index);
            int stateColor = entry.enabled ? 0xFF8ADCB3 : 0xFFCFABAE;

            context.getMatrices().pushMatrix();
            // Grow in from the right edge, the direction the card slides from.
            float scale = "Fade".equals(motion) ? 0.97f + 0.03f * Math.min(1.04f, enter)
                    : 0.94f + 0.06f * Math.min(1.04f, enter);
            float pivotX = x + width;
            float pivotY = y + rowH / 2f;
            context.getMatrices().translate(pivotX, pivotY);
            context.getMatrices().scale(scale, scale);
            context.getMatrices().translate(-pivotX, -pivotY);

            int top = multiplyAlpha(hudSurfaceAt(x + width * .5f, y, 0f, now), alpha);
            int middle = multiplyAlpha(hudSurfaceAt(x + width * .5f, y + rowH * 0.5f, 0.5f, now), alpha);
            int bottom = multiplyAlpha(hudSurfaceAt(x + width * .5f, y + rowH, 1f, now), alpha);
            context.drawDeferredElements();
            RenderUtil.drawFrostedPanel(context, x, y, width, rowH, 8f, 8f, 8f, 8f, top, middle, bottom);
            RenderUtil.drawOutline(context, x, y, width, rowH, 8f, 0.8f,
                    multiplyAlpha(withAlpha(blendArgb(accentColor, stateColor, 0.35f), 60), alpha), false);
            RenderUtil.drawRoundedRect(context, x + 6, y + 10, 2.5f, rowH - 20, 1.25f,
                    multiplyAlpha(stateColor, alpha), false);

            float iconSize = bar ? 0f : compact ? 22f : 30f;
            float textX = x + 14;
            if (iconSize > 0f) {
                float tileX = x + 14;
                float tileY = y + (rowH - iconSize) / 2f;
                RenderUtil.drawRoundedRect(context, tileX, tileY, iconSize, iconSize, iconSize / 3.3f, false,
                        hudVerticalGradient(multiplyAlpha(withAlpha(stateColor, 32), alpha),
                                multiplyAlpha(withAlpha(stateColor, 12), alpha)));
                RenderUtil.drawOutline(context, tileX, tileY, iconSize, iconSize, iconSize / 3.3f, 0.9f,
                        multiplyAlpha(withAlpha(stateColor, 65), alpha), false);
                context.getMatrices().pushMatrix();
                context.getMatrices().translate(tileX + iconSize / 2f, tileY + iconSize / 2f);
                float itemScale = iconSize / 26f;
                context.getMatrices().scale(itemScale, itemScale);
                context.drawItem(new ItemStack(entry.icon), -8, -8);
                context.getMatrices().popMatrix();
                context.drawDeferredElements();
                textX = tileX + iconSize + 8;
            }
            context.drawDeferredElements();

            if (alpha > 0.03f) {
                int tx = Math.round(textX);
                String title = entry.title + (entry.repeats > 1 ? " ×" + entry.repeats : "");
                int textSpace = Math.max(20, Math.round(x + width - 12) - tx);
                if (bar || compact) {
                    int ty = Math.round(y + (rowH - 8) / 2f);
                    String state = notificationText(tr, entry.message, Math.min(70, textSpace / 2), false);
                    int stateWidth = ZenyaFont.detailWidth(tr, state);
                    ZenyaFont.drawEmphasis(context, tr, notificationText(tr, title, textSpace - stateWidth - 12, true), tx, ty,
                            multiplyAlpha(TEXT_PRIMARY, alpha), false);
                    ZenyaFont.drawDetail(context, tr, state,
                            Math.round(x + width - 12 - stateWidth), ty + 1,
                            multiplyAlpha(stateColor, alpha));
                } else {
                    int titleY = Math.round(y) + 9;
                    ZenyaFont.drawEmphasis(context, tr, notificationText(tr, title, textSpace, true), tx, titleY,
                            multiplyAlpha(TEXT_PRIMARY, alpha), false);
                    RenderUtil.drawRoundedRect(context, tx, titleY + 18.5f, 3, 3, 1.5f,
                            multiplyAlpha(stateColor, alpha), false);
                    ZenyaFont.drawDetail(context, tr, notificationText(tr, entry.message, textSpace - 8, false),
                            tx + 8, titleY + 16,
                            multiplyAlpha(blendArgb(stateColor, TEXT_SECONDARY, 0.6f), alpha));
                }
            }
            // Remaining lifetime drains along the bottom edge.
            float remaining = clamp01((lifetime - age) / (float) lifetime);
            float barInset = bar ? 6f : 8f;
            float barW = (width - barInset * 2f) * remaining;
            RenderUtil.drawRoundedRect(context, x + barInset, y + rowH - 3.5f, width - barInset * 2f, 2, 1f,
                    multiplyAlpha(withAlpha(0xFFFFFFFF, 18), alpha), false);
            if (barW > 1f) {
                RenderUtil.drawRoundedRect(context, x + barInset, y + rowH - 3.5f, barW, 2, 1f, false,
                        hudHorizontalGradient(multiplyAlpha(stateColor, alpha), multiplyAlpha(accentColor, alpha)));
            }
            context.drawDeferredElements();
            context.getMatrices().popMatrix();
            index++;
        }
    }

    private static String notificationText(TextRenderer renderer, String text, int maxWidth, boolean emphasis) {
        if (maxWidth < 8) return "";
        if ((emphasis ? ZenyaFont.emphasisWidth(renderer, text) : ZenyaFont.detailWidth(renderer, text)) <= maxWidth) return text;
        while (!text.isEmpty() && (emphasis ? ZenyaFont.emphasisWidth(renderer, text + "…") : ZenyaFont.detailWidth(renderer, text + "…")) > maxWidth)
            text = text.substring(0, text.offsetByCodePoints(text.length(), -1));
        return text + "…";
    }

    public static net.minecraft.item.Item getModuleIcon(Module module) {
        String name = module.getName().toLowerCase(java.util.Locale.ROOT).replace(" ", "");
        return switch (name) {
            case "freelook" -> Items.ENDER_EYE;
            case "freecam", "cameratweaks" -> Items.SPYGLASS;
            case "storageesp", "stashnotifier" -> Items.CHEST;
            case "blockesp", "lightesp" -> Items.GLOWSTONE_DUST;
            case "playeresp", "nametags" -> Items.PLAYER_HEAD;
            case "voidesp" -> Items.OBSIDIAN;
            case "fullbright" -> Items.TORCH;
            case "hud" -> Items.MAP;
            case "configmanager" -> Items.WRITABLE_BOOK;
            case "themes", "themechanger", "frost+", "zenya+" -> Items.NETHER_STAR;
            case "autototem", "hovertotem", "autoinvtotem" -> Items.TOTEM_OF_UNDYING;
            case "triggerbot", "aimassist" -> Items.CROSSBOW;
            case "autocrystal", "autohitcrystal", "crystaloptimizer" -> Items.END_CRYSTAL;
            case "anchormacro", "safeanchor", "doubleanchor" -> Items.RESPAWN_ANCHOR;
            case "elytraswap" -> Items.ELYTRA;
            case "shieldbreaker" -> Items.SHIELD;
            case "automace", "maceswap" -> Items.MACE;
            case "swingspeed" -> Items.DIAMOND_SWORD;
            case "automine" -> Items.DIAMOND_PICKAXE;
            case "fastbridge" -> Items.BRICKS;
            case "tridentfly" -> Items.TRIDENT;
            case "autofireworks" -> Items.FIREWORK_ROCKET;
            case "autotool" -> Items.IRON_PICKAXE;
            case "autolog" -> Items.OAK_DOOR;
            case "sprint" -> Items.LEATHER_BOOTS;
            case "weathernotifier" -> Items.WATER_BUCKET;
            case "spotifyhud" -> Items.MUSIC_DISC_13;
            case "spawnertags" -> Items.IRON_BARS;
            case "blockentitydebug" -> Items.COMMAND_BLOCK;
            case "playerchunkfinder", "silentchunkfinder", "baseblocksdetection", "chunkreload", "tunnelbasefinder",
                 "deltasensor",
                 "grasmuster" -> Items.COMPASS;
            case "fakestats" -> Items.NAME_TAG;
            case "fakepay" -> Items.EMERALD;
            case "regionmap" -> Items.FILLED_MAP;
            case "autorelog" -> Items.CLOCK;
            case "antitrap" -> Items.IRON_BARS;
            case "spawnerfinder" -> Items.ECHO_SHARD;
            case "amethystesp" -> Items.AMETHYST_SHARD;
            default -> switch (module.getCategory()) {
                case COMBAT -> Items.DIAMOND_SWORD;
                case RENDER -> Items.SPYGLASS;
                case VISUAL -> Items.PAINTING;
                case MISC -> Items.COMPASS;
                case DONUT -> Items.AMETHYST_SHARD;
                case SMPS -> Items.CHEST;
                case CLIENT -> Items.NETHER_STAR;
            };
        };
    }

    private static void card(DrawContext ctx, int x, int y, int w, int h) {
        card(ctx, x, y, w, h, themeAccent(0));
    }

    private static void card(DrawContext ctx, int x, int y, int w, int h, int accent) {
        float radius = Math.min(5f, h * 0.35f);
        glassPanel(ctx, x, y, w, h, radius, accent);
    }

    /**
     * Every primitive drawn here costs its own GPU render pass, so the number of
     * calls per panel is the HUD's frame budget. Quality trades panel detail for
     * that count: High keeps the blurred surface and its border (two passes),
     * Balanced drops the border, and Performance also swaps the blur composite
     * for a flat gradient, which additionally stops sampling the backdrop.
     */
    private static void glassPanel(DrawContext ctx, int x, int y, int w, int h,
                                   float radius, int accent) {
        ctx.drawDeferredElements();
        glassPanelBatched(ctx, x, y, w, h, radius, accent);
    }

    /**
     * Colour for a HUD glyph.
     *
     * <p>The icon artwork is a white alpha mask, so whatever comes back here is
     * exactly what shows on screen. "Theme" leans on the element's accent but
     * blends toward white so a dark theme accent never sinks into the panel,
     * "Text" matches the label beside it, and "Custom" is taken verbatim.
     */
    public static int hudIconColor(int accent, int textColor) {
        if (INSTANCE != null && INSTANCE.iconShading.getValue() && !Themes.isRainbow()) {
            accent = HudColorAnimator.colorAt(accent,
                    (System.nanoTime() % 8_000_000_000L) / 18_000_000f, 18f);
        }
        int base = switch (INSTANCE == null ? "Theme" : INSTANCE.iconStyle.getValue()) {
            case "Text" -> textColor;
            case "White" -> 0xFFFFFFFF;
            case "Custom" -> INSTANCE.iconColor.getValue() == null
                    ? 0xFFFFFFFF : INSTANCE.iconColor.getValue().getRGB();
            // Keep at least a third of the way to white: a deep accent on dark
            // glass is legible as a panel border but not as a 11px glyph.
            default -> blendArgb(accent, 0xFFFFFFFF, 0.34f);
        };
        float opacity = INSTANCE == null ? 1f : Math.max(25, Math.min(100, INSTANCE.iconOpacity.getValue())) / 100f;
        return multiplyAlpha(withAlpha(base, 255), opacity);
    }

    /**
     * The one place a HUD backdrop is drawn. Performance swaps the blur
     * composite for a flat gradient, which is both a pass cheaper and stops
     * sampling the framebuffer.
     */
    private static void hudSurfacePanel(DrawContext ctx, float x, float y, float w, float h,
                                        float radius, int top, int middle, int bottom) {
        if (!hudPanelBorders()) {
            RenderUtil.drawRoundedRect(ctx, x, y, w, h, radius, false,
                    top, top, top, middle, middle, middle, bottom, bottom, bottom);
            return;
        }
        RenderUtil.drawFrostedPanel(ctx, x, y, w, h, radius, radius, radius, radius, top, middle, bottom);
    }

    private static boolean hudPerformanceMode() {
        return INSTANCE != null && INSTANCE.hudQuality.is("Performance");
    }

    private static boolean hudPanelBorders() {
        return INSTANCE == null || INSTANCE.hudQuality.is("High");
    }

    /**
     * Same surface as {@link #glassPanel} without the deferred-element flush.
     * Only safe when the caller has already flushed and draws no text between
     * consecutive panels.
     */
    private static void glassPanelBatched(DrawContext ctx, int x, int y, int w, int h,
                                          float radius, int accent) {
        long now = System.currentTimeMillis();
        int top = hudSurfaceAt(x + w * .5f, y, 0f, now);
        int middle = hudSurfaceAt(x + w * .5f, y + h * 0.5f, 0.5f, now);
        int bottom = hudSurfaceAt(x + w * .5f, y + h, 1f, now);
        hudSurfacePanel(ctx, x, y, w, h, radius, top, middle, bottom);
        if (!hudPanelBorders()) return;
        int edgeAlpha = 18 + Math.round(24f * Themes.glassBorderGlow());
        int animatedEdge = Themes.isRainbow() ? accent : themeAccentAt(x + w * .5f, y + h * .5f);
        RenderUtil.drawOutline(ctx, x, y, w, h, radius, 0.65f, withAlpha(animatedEdge, edgeAlpha), false);
    }

    /** Shared live Frost surface for HUD modules rendered outside this class. */
    public static void drawThemedPanel(DrawContext ctx, int x, int y, int w, int h, float radius) {
        if (ctx == null) return;
        glassPanel(ctx, x, y, w, h, radius, themeAccentAt(x + w * .5f, y + h * .5f));
    }

    private static void drawFrostLogo(DrawContext context, boolean isEditing) {
        int[] pos = getElementPos(HudElement.FROST_LOGO);
        int size = 44;
        int accent = themeAccent(0);
        if (isEditing) {
            handleDrag(HudElement.FROST_LOGO, size, size);
            RenderUtil.drawOutline(context, pos[0], pos[1], size, size, 10f, 1f,
                    withAlpha(accent, 150), false);
        }
        glassPanel(context, pos[0], pos[1], size, size, 10f, accent);
        FrostBrandRenderer.drawHud(context, pos[0] + 7, pos[1] + 7, 30, 30,
                withAlpha(accent, 255));
    }

    private static void drawPotionUi(DrawContext context, TextRenderer tr, boolean isEditing) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        java.util.List<net.minecraft.entity.effect.StatusEffectInstance> effects =
                new java.util.ArrayList<>(mc.player.getStatusEffects());
        int width = 142;
        int rowH = 17;
        int height = 27 + Math.max(1, effects.size()) * rowH;
        int[] pos = getElementPos(HudElement.POTION_UI);
        int accent = themeAccent(0);
        if (isEditing) {
            handleDrag(HudElement.POTION_UI, width, height);
            RenderUtil.drawOutline(context, pos[0], pos[1], width, height, 8f, 1f,
                    withAlpha(accent, 145), false);
        }
        glassPanel(context, pos[0], pos[1], width, height, 8f, accent);
        ZenyaFont.drawEmphasis(context, tr, "Potion Effects", pos[0] + 10, pos[1] + 8,
                TEXT_PRIMARY, false);
        RenderUtil.drawRoundedRect(context, pos[0] + 10, pos[1] + 22, width - 20, 1, 0.5f,
                withAlpha(accent, 95), false);
        if (effects.isEmpty()) {
            ZenyaFont.drawDetail(context, tr, "No active effects", pos[0] + 10, pos[1] + 30,
                    TEXT_SECONDARY);
            return;
        }
        int y = pos[1] + 29;
        int effectIndex = 0;
        for (net.minecraft.entity.effect.StatusEffectInstance effect : effects) {
            String name = effect.getEffectType().value().getName().getString();
            if (effect.getAmplifier() > 0) name += " " + (effect.getAmplifier() + 1);
            int seconds = Math.max(0, effect.getDuration() / 20);
            String duration = String.format(java.util.Locale.ROOT, "%d:%02d", seconds / 60, seconds % 60);
            RenderUtil.drawRoundedRect(context, pos[0] + 6, y - 3, width - 12, 15, 5f,
                    withAlpha(accent, 25), false);
            RenderUtil.drawRoundedRect(context, pos[0] + 7, y, 2, 7, 1f,
                    withAlpha(accent, 210), false);
            ZenyaFont.draw(context, tr, name, pos[0] + 13, y,
                    combatColorAt(Themes.currentTheme().accentArgb(), pos[0] + 13, y), false);
            ZenyaFont.drawDetail(context, tr, duration,
                    pos[0] + width - 10 - ZenyaFont.detailWidth(tr, duration), y, withAlpha(accent, 255));
            y += rowH;
            effectIndex++;
        }
    }

    private record RadarContact(net.minecraft.entity.LivingEntity entity, com.zenya.utils.RadarHeads.Head head) {}

    private static void refreshRadar(MinecraftClient mc) {
        long now = System.nanoTime();
        int range = INSTANCE.compassRange.getValue();
        boolean players = INSTANCE.compassPlayers.getValue(), mobs = INSTANCE.compassMobs.getValue();
        if (radarWorld == mc.world && now < nextRadarRefresh && range == radarRange
                && players == radarPlayers && mobs == radarMobs) return;
        radarWorld = mc.world;
        radarRange = range;
        radarPlayers = players;
        radarMobs = mobs;
        nextRadarRefresh = now + 250_000_000L;
        radarContacts.clear();
        radarPlayerCount = radarMobCount = 0;
        if (mc.world == null || mc.player == null) return;
        Comparator<net.minecraft.entity.LivingEntity> priority = Comparator
                .comparingInt((net.minecraft.entity.LivingEntity e) -> e instanceof net.minecraft.entity.player.PlayerEntity ? 0 : 1)
                .thenComparingDouble(e -> e.squaredDistanceTo(mc.player));
        java.util.PriorityQueue<net.minecraft.entity.LivingEntity> nearest = new java.util.PriorityQueue<>(32, priority.reversed());
        for (net.minecraft.entity.Entity entity : mc.world.getEntities()) {
            if (entity == mc.player || !(entity instanceof net.minecraft.entity.LivingEntity living)
                    || !entity.isAlive() || entity.isRemoved()) continue;
            boolean player = entity instanceof net.minecraft.entity.player.PlayerEntity;
            if (player && (!players || ((net.minecraft.entity.player.PlayerEntity) entity).isSpectator())) continue;
            if (!player && (!mobs || !(entity instanceof net.minecraft.entity.mob.MobEntity))) continue;
            double dx = entity.getX() - mc.player.getX(), dz = entity.getZ() - mc.player.getZ();
            if (dx * dx + dz * dz > range * range) continue;
            if (player) radarPlayerCount++; else radarMobCount++;
            if (nearest.size() < 32) nearest.add(living);
            else if (priority.compare(living, nearest.peek()) < 0) {
                nearest.poll();
                nearest.add(living);
            }
        }
        var sorted = new ArrayList<>(nearest);
        sorted.sort(priority.reversed());
        for (var entity : sorted) {
            var head = entity instanceof net.minecraft.entity.player.PlayerEntity ? null : com.zenya.utils.RadarHeads.resolve(mc, entity);
            radarContacts.add(new RadarContact(entity, head));
        }
    }

    private static void radarLine(DrawContext context, float x, float y, float dx, float dy, float thickness, int color) {
        float length = (float) Math.sqrt(dx * dx + dy * dy);
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(x, y);
        context.getMatrices().rotate((float) Math.atan2(dy, dx));
        RenderUtil.drawRoundedRect(context, 0, -thickness * 0.5f, length, thickness, thickness * 0.5f, color, false);
        context.getMatrices().popMatrix();
    }

    private static void drawCompass(DrawContext context, TextRenderer tr, boolean isEditing) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;
        refreshRadar(mc);
        int[] pos = getElementPos(HudElement.COMPASS);
        int w = Math.max(120, Math.min(188, 94 + INSTANCE.compassSize.getValue())) / 2 * 2;
        if (isEditing) handleDrag(HudElement.COMPASS, w, w);
        int baseAccent = themeAccent(0);
        int accent = combatColorAt(Themes.currentTheme().accentArgb(), pos[0] + w * .5f, pos[1] + w * .5f);
        boolean staticMinarCompass = INSTANCE.hudStyle.is("Minar");
        // The frosted background and its outline share a true circular mask;
        // the ring itself stays a steady tone while the sweep and labels shade.
        glassPanel(context, pos[0], pos[1], w, w, w / 2f, baseAccent);
        int cx = pos[0] + w / 2, cy = pos[1] + w / 2;
        float radius = w / 2f - 20f;
        // Compass ticks sit on the circular rim; cardinal labels get their own space.
        for (int tickIndex = 0; tickIndex < 24; tickIndex++) {
            if (tickIndex % 6 == 0) continue;
            double angle = Math.PI * 2 * tickIndex / 24.0;
            float dx = (float) Math.sin(angle), dy = (float) -Math.cos(angle);
            float tickRadius = w / 2f - 6f;
            float length = tickIndex % 3 == 0 ? 4f : 2f;
            radarLine(context, cx + dx * (tickRadius - length), cy + dy * (tickRadius - length),
                    dx * length, dy * length, 0.65f, withAlpha(TEXT_PRIMARY, tickIndex % 3 == 0 ? 75 : 35));
        }
        // North-up world coordinates: east is +X/right and south is +Z/down.
        for (int ring = 1; ring <= 2; ring++) {
            float r = radius * ring / 2f;
            RenderUtil.drawOutline(context, cx - r, cy - r, r * 2, r * 2, r, 0.65f,
                    withAlpha(TEXT_PRIMARY, ring == 2 ? 65 : 30), false);
        }
        radarLine(context, cx - radius, cy, radius * 2, 0, 0.65f, withAlpha(TEXT_PRIMARY, 28));
        radarLine(context, cx, cy - radius, 0, radius * 2, 0.65f, withAlpha(TEXT_PRIMARY, 28));
        double yaw = Math.toRadians(mc.gameRenderer.getCamera().getYaw());
        if (!staticMinarCompass) {
            double sweepAngle = System.currentTimeMillis() / 850.0;
            radarLine(context, cx, cy, (float) Math.sin(sweepAngle) * radius,
                    (float) -Math.cos(sweepAngle) * radius, 1.1f, withAlpha(accent, 105));
            for (int side = -1; side <= 1; side++) {
                double angle = yaw + Math.toRadians(side * 30);
                radarLine(context, cx, cy, (float) -Math.sin(angle) * radius, (float) Math.cos(angle) * radius,
                        side == 0 ? 1f : 0.7f, withAlpha(accent, side == 0 ? 155 : 65));
            }
        }
        // Markers are inset so entire faces remain inside the radar circumference.
        float tick = mc.getRenderTickCounter().getTickProgress(false);
        var origin = mc.player.getLerpedPos(tick);
        for (RadarContact contact : radarContacts) {
            var entity = contact.entity();
            if (!entity.isAlive() || entity.isRemoved()) continue;
            var location = entity.getLerpedPos(tick);
            double dx = location.x - origin.x, dz = location.z - origin.z;
            if (dx * dx + dz * dz > radarRange * radarRange) continue;
            int ex = cx + (int) Math.round(dx / radarRange * (radius - 8));
            int ey = cy + (int) Math.round(dz / radarRange * (radius - 8));
            boolean player = entity instanceof net.minecraft.client.network.AbstractClientPlayerEntity;
            int marker = player ? 0xFF91C8FF : entity instanceof net.minecraft.entity.mob.HostileEntity ? 0xFFF0A79B : 0xFF8EDBC0;
            context.drawDeferredElements();
            RenderUtil.drawRoundedRect(context, ex - 6, ey - 6, 12, 12, 3f, withAlpha(marker, 150), false);
            if (player) {
                net.minecraft.client.gui.PlayerSkinDrawer.draw(context,
                        ((net.minecraft.client.network.AbstractClientPlayerEntity) entity).getSkin(), ex - 4, ey - 4, 8);
            } else if (contact.head() != null) {
                contact.head().draw(context, ex - 4, ey - 4, 8);
            } else {
                ZenyaFont.drawDetail(context, tr, entity.getType().getName().getString().substring(0, 1), ex - 2, ey - 4, TEXT_PRIMARY);
            }
        }
        context.drawDeferredElements();
        // The small chevron shows the camera direction, even when using Freelook.
        if (!staticMinarCompass) {
            float fx = (float) -Math.sin(yaw), fy = (float) Math.cos(yaw);
            float tipX = cx + fx * 5, tipY = cy + fy * 5;
            radarLine(context, tipX, tipY, -fx * 8 + fy * 3, -fy * 8 - fx * 3, 1.7f, TEXT_PRIMARY);
            radarLine(context, tipX, tipY, -fx * 8 - fy * 3, -fy * 8 + fx * 3, 1.7f, TEXT_PRIMARY);
        } else {
            RenderUtil.drawRoundedRect(context, cx - 3, cy - 3, 6, 6, 3f, withAlpha(accent, 72), false);
            RenderUtil.drawRoundedRect(context, cx - 1.5f, cy - 1.5f, 3, 3, 1.5f, TEXT_PRIMARY, false);
        }
        if (staticMinarCompass) {
            long now = System.nanoTime();
            float target = net.minecraft.util.math.MathHelper.wrapDegrees(mc.gameRenderer.getCamera().getYaw());
            if (Float.isNaN(minarCompassYaw)) minarCompassYaw = target;
            float dt = minarCompassFrame == 0 ? 1f / 60f
                    : Math.min(.1f, (now - minarCompassFrame) / 1_000_000_000f);
            minarCompassFrame = now;
            float difference = net.minecraft.util.math.MathHelper.wrapDegrees(target - minarCompassYaw);
            minarCompassYaw = net.minecraft.util.math.MathHelper.wrapDegrees(
                    minarCompassYaw + difference * (1f - (float)Math.exp(-16f * dt)));
            String[] labels = {"N", "E", "S", "W"};
            float labelRadius = radius + 8f;
            for (int i = 0; i < labels.length; i++) {
                double labelAngle = Math.toRadians(i * 90f - minarCompassYaw - 90f);
                float labelX = cx + (float)Math.cos(labelAngle) * labelRadius;
                float labelY = cy + (float)Math.sin(labelAngle) * labelRadius - 4f;
                float facing = Math.abs(net.minecraft.util.math.MathHelper.wrapDegrees(i * 90f - minarCompassYaw));
                int labelColor = facing < 26f ? accent : TEXT_SECONDARY;
                ZenyaFont.drawCentered(context, tr, labels[i], labelX, labelY, labelColor, false);
            }
        } else {
            ZenyaFont.drawCentered(context, tr, "N", cx, (int) (cy - radius - 11), accent, false);
            ZenyaFont.drawCentered(context, tr, "S", cx, (int) (cy + radius + 3), TEXT_SECONDARY, false);
            ZenyaFont.drawCentered(context, tr, "W", (int) (cx - radius - 8), cy - 4, TEXT_SECONDARY, false);
            ZenyaFont.drawCentered(context, tr, "E", (int) (cx + radius + 8), cy - 4, TEXT_SECONDARY, false);
        }
    }

    private static void drawTotemCounter(DrawContext context, TextRenderer tr, boolean isEditing) {
        int[] pos = getElementPos(HudElement.TOTEM_COUNTER);

        MinecraftClient mc = MinecraftClient.getInstance();
        int totems = 0;
        if (mc.player != null) {
            for (int i = 0; i < mc.player.getInventory().size(); i++) {
                if (mc.player.getInventory().getStack(i).getItem() == net.minecraft.item.Items.TOTEM_OF_UNDYING) {
                    totems += mc.player.getInventory().getStack(i).getCount();
                }
            }
            if (mc.player.getOffHandStack().getItem() == net.minecraft.item.Items.TOTEM_OF_UNDYING) {
                totems += mc.player.getOffHandStack().getCount();
            }
        }

        String text = "Totems: " + totems;
        int textW = ZenyaFont.width(tr, text);
        int totemSize = 16;
        int pad = 10;
        int w = pad + totemSize + 6 + textW + pad;
        int h = 24;

        if (isEditing) {
            handleDrag(HudElement.TOTEM_COUNTER, w, h);
            RenderUtil.drawOutline(context, pos[0], pos[1], w, h, 6f, 1f, 0x884A9CFF, false);
        }

        boolean rainbow = Themes.isRainbow();
        int accent = rainbow ? Themes.rainbowAt(0, 0.05f) : themeAccent(0);

        card(context, pos[0], pos[1], w, h, accent);

        context.drawItem(new ItemStack(net.minecraft.item.Items.TOTEM_OF_UNDYING), pos[0] + pad, pos[1] + (h - totemSize) / 2);
        context.drawDeferredElements();
        ZenyaFont.draw(context, tr, text, pos[0] + pad + totemSize + 6,
                pos[1] + (h - tr.fontHeight) / 2 + 1, rainbow ? accent : TEXT_PRIMARY, false);
    }

    private static void drawKeystrokes(DrawContext context, TextRenderer tr, boolean isEditing) {
        int[] pos = getElementPos(HudElement.KEYSTROKES);
        MinecraftClient mc = MinecraftClient.getInstance();

        // Key dimensions
        int keyW = 24;
        int keyH = 24;
        int gap = 4;
        int spaceW = keyW * 3 + gap * 2;
        int spaceH = keyH;

        // Calculate total dimensions
        int totalW = keyW * 3 + gap * 2; // WASD width
        int totalH = keyH * 3 + gap * 3 + 18; // WASD + space + LMB/RMB row

        if (isEditing) {
            handleDrag(HudElement.KEYSTROKES, totalW, totalH);
            RenderUtil.drawOutline(context, pos[0], pos[1], totalW, totalH, 6f, 1f, 0x884A9CFF, false);
        }

        boolean rainbow = Themes.isRainbow();
        int accent = rainbow ? Themes.rainbowAt(0, 0.05f) : themeAccent(0);

        // Get key states using Minecraft's Input system
        boolean wPressed = mc.options.forwardKey.isPressed();
        boolean aPressed = mc.options.leftKey.isPressed();
        boolean sPressed = mc.options.backKey.isPressed();
        boolean dPressed = mc.options.rightKey.isPressed();
        boolean spacePressed = mc.options.jumpKey.isPressed();

        boolean lmbPressed = mc.options.attackKey.isPressed();
        boolean rmbPressed = mc.options.useKey.isPressed();

        // Draw WASD keys
        int startY = pos[1];

        // W key (top center)
        int wX = pos[0] + keyW + gap;
        int wY = startY;
        drawKey(context, tr, "W", wX, wY, keyW, keyH, wPressed, accent);

        // A key (middle left)
        int aX = pos[0];
        int aY = startY + keyH + gap;
        drawKey(context, tr, "A", aX, aY, keyW, keyH, aPressed, accent);

        // S key (middle center)
        int sX = pos[0] + keyW + gap;
        int sY = startY + keyH + gap;
        drawKey(context, tr, "S", sX, sY, keyW, keyH, sPressed, accent);

        // D key (middle right)
        int dX = pos[0] + keyW * 2 + gap * 2;
        int dY = startY + keyH + gap;
        drawKey(context, tr, "D", dX, dY, keyW, keyH, dPressed, accent);

        // Space bar (bottom)
        int spaceX = pos[0];
        int spaceY = startY + keyH * 2 + gap * 2;
        drawKey(context, tr, "SPACE", spaceX, spaceY, spaceW, spaceH, spacePressed, accent);

        // Clean mouse-button row (no CPS counters).
        int clickY = spaceY + spaceH + gap;
        int clickW = (totalW - gap) / 2;
        drawClickCounter(context, tr, "LMB", pos[0], clickY, clickW, 18, lmbPressed, accent);
        drawClickCounter(context, tr, "RMB", pos[0] + clickW + gap, clickY, clickW, 18, rmbPressed, accent);
    }

    private static void drawKey(DrawContext context, TextRenderer tr, String label, int x, int y, int w, int h, boolean pressed, int accent) {
        float radius = 6f;
        accent = animatedThemeColor(accent, x + w * .5f, y + h * .5f);
        float anim = animateKey("key:" + label, pressed);
        glassPanel(context, x, y, w, h, radius, accent);
        if (anim > 0.01f) RenderUtil.drawRoundedRect(context, x, y, w, h, radius,
                withAlpha(accent, Math.round(215 * anim)), false);
        int textColor = blendArgb(TEXT_PRIMARY, 0xFFFFFFFF, anim);

        int textW = ZenyaFont.width(tr, label);
        ZenyaFont.draw(context, tr, label, x + (w - textW) / 2, y + (h - tr.fontHeight) / 2 + 1, textColor, false);
    }

    private static void drawClickCounter(DrawContext context, TextRenderer tr, String label, int x, int y, int w, int h, boolean pressed, int accent) {
        float radius = 6f;
        accent = animatedThemeColor(accent, x + w * .5f, y + h * .5f);
        String key = label.startsWith("LMB") ? "click:lmb" : "click:rmb";
        float anim = animateKey(key, pressed);
        glassPanel(context, x, y, w, h, radius, accent);
        if (anim > 0.01f) RenderUtil.drawRoundedRect(context, x, y, w, h, radius,
                withAlpha(accent, Math.round(215 * anim)), false);
        int textColor = blendArgb(TEXT_PRIMARY, 0xFFFFFFFF, anim);

        int textW = ZenyaFont.width(tr, label);
        ZenyaFont.draw(context, tr, label, x + (w - textW) / 2, y + (h - tr.fontHeight) / 2 + 1, textColor, false);
    }

    private static float animateKey(String key, boolean pressed) {
        float current = keyAnimations.getOrDefault(key, pressed ? 1f : 0f);
        float target = pressed ? 1f : 0f;
        current += (target - current) * 0.24f;
        if (Math.abs(target - current) < 0.01f) current = target;
        keyAnimations.put(key, current);
        return current;
    }

    private static int getLmbCPS() {
        MinecraftClient mc = MinecraftClient.getInstance();
        boolean nowPressed = mc.options.attackKey.isPressed();
        long now = System.currentTimeMillis();

        // Register new click
        if (nowPressed && !lmbWasPressed) {
            lmbClickTimes.add(now);
        }
        lmbWasPressed = nowPressed;

        // Remove clicks older than 1 second
        lmbClickTimes.removeIf(time -> now - time > 1000);

        // Calculate CPS (capped at 20)
        int cps = lmbClickTimes.size();
        return Math.min(cps, 20);
    }

    private static int getRmbCPS() {
        MinecraftClient mc = MinecraftClient.getInstance();
        boolean nowPressed = mc.options.useKey.isPressed();
        long now = System.currentTimeMillis();

        // Register new click
        if (nowPressed && !rmbWasPressed) {
            rmbClickTimes.add(now);
        }
        rmbWasPressed = nowPressed;

        // Remove clicks older than 1 second
        rmbClickTimes.removeIf(time -> now - time > 1000);

        // Calculate CPS (capped at 20)
        int cps = rmbClickTimes.size();
        return Math.min(cps, 20);
    }

    private static void drawArmorHud(DrawContext context, TextRenderer tr, boolean isEditing) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.player == null) return;

        int[] pos = getElementPos(HudElement.ARMOR_HUD);

        // Get armor pieces
        ItemStack helmet = mc.player.getEquippedStack(net.minecraft.entity.EquipmentSlot.HEAD);
        ItemStack chestplate = mc.player.getEquippedStack(net.minecraft.entity.EquipmentSlot.CHEST);
        ItemStack leggings = mc.player.getEquippedStack(net.minecraft.entity.EquipmentSlot.LEGS);
        ItemStack boots = mc.player.getEquippedStack(net.minecraft.entity.EquipmentSlot.FEET);

        // Constants
        int ITEM_SIZE = 16;
        int ITEM_SPACING = 4;
        int PADDING = 8;
        int DURABILITY_BAR_HEIGHT = 3;
        int DURABILITY_BAR_WIDTH = ITEM_SIZE;
        int DURABILITY_BAR_SPACING = 2;
        int DURABILITY_BG_COLOR = 0xFF333333;

        // Calculate dimensions
        int totalWidth = PADDING * 2 + ITEM_SIZE * 4 + ITEM_SPACING * 3;
        int totalHeight = PADDING * 2 + ITEM_SIZE + DURABILITY_BAR_SPACING + DURABILITY_BAR_HEIGHT;

        // Check if player has any armor for placeholder
        boolean hasArmor = !helmet.isEmpty() || !chestplate.isEmpty() || !leggings.isEmpty() || !boots.isEmpty();

        if (isEditing) {
            handleDrag(HudElement.ARMOR_HUD, totalWidth, totalHeight);
            RenderUtil.drawOutline(context, pos[0], pos[1], totalWidth, totalHeight, 6f, 1f, 0x884A9CFF, false);
            if (!hasArmor) {
                card(context, pos[0], pos[1], totalWidth, totalHeight);
                ZenyaFont.draw(context, tr, "[Armor HUD]", pos[0] + 18, pos[1] + 15, 0x88FFFFFF, false);
                return;
            }
        }

        if (!hasArmor && !isEditing) {
            return;
        }

        boolean rainbow = Themes.isRainbow();
        int accent = rainbow ? Themes.rainbowAt(0, 0.05f) : themeAccent(0);

        // Draw background card
        card(context, pos[0], pos[1], totalWidth, totalHeight, accent);

        // Render armor pieces from left to right: boots, leggings, chestplate, helmet
        ItemStack[] armorPieces = {boots, leggings, chestplate, helmet};

        for (int i = 0; i < armorPieces.length; i++) {
            ItemStack armor = armorPieces[i];
            int itemX = pos[0] + PADDING + i * (ITEM_SIZE + ITEM_SPACING);
            int itemY = pos[1] + PADDING;

            // Draw armor item
            if (!armor.isEmpty()) {
                context.drawItem(armor, itemX, itemY);
                context.drawDeferredElements();

                // Draw durability bar if item is damageable
                if (armor.isDamageable()) {
                    int maxDurability = armor.getMaxDamage();
                    int currentDurability = maxDurability - armor.getDamage();
                    float durabilityPercent = (float) currentDurability / (float) maxDurability;

                    int barX = itemX;
                    int barY = itemY + ITEM_SIZE + DURABILITY_BAR_SPACING;
                    int barWidth = Math.round(DURABILITY_BAR_WIDTH * durabilityPercent);

                    // Draw background bar
                    RenderUtil.drawRoundedRect(context, barX, barY, DURABILITY_BAR_WIDTH, DURABILITY_BAR_HEIGHT, 1.5f, DURABILITY_BG_COLOR, false);

                    // Draw filled bar based on durability percentage
                    if (barWidth > 0) {
                        // Color transitions from red to yellow to green based on durability
                        int barColor = getDurabilityColor(durabilityPercent);
                        RenderUtil.drawRoundedRect(context, barX, barY, barWidth, DURABILITY_BAR_HEIGHT, 1.5f, barColor, false);
                    }
                }
            }
        }
    }

    private static int getDurabilityColor(float percent) {
        // Red (low) -> Yellow (medium) -> Green (high)
        if (percent > 0.5f) {
            // Green to Yellow (0.5 to 1.0)
            float t = (percent - 0.5f) * 2.0f; // 0 to 1
            int r = (int) (255 * (1.0f - t));
            int g = 255;
            return 0xFF000000 | (r << 16) | (g << 8);
        } else {
            // Red to Yellow (0.0 to 0.5)
            float t = percent * 2.0f; // 0 to 1
            int r = 255;
            int g = (int) (255 * t);
            return 0xFF000000 | (r << 16) | (g << 8);
        }
    }

    private static int multiplyAlpha(int color, float alpha) {
        int a = Math.round(((color >>> 24) & 0xFF) * clamp01(alpha));
        return (a << 24) | (color & 0xFFFFFF);
    }

    private static int withAlpha(int color, int alpha) {
        return (Math.max(0, Math.min(255, alpha)) << 24) | (color & 0xFFFFFF);
    }

    private static int blendArgb(int from, int to, float amount) {
        float t = clamp01(amount);
        int a = Math.round(((from >>> 24) & 255) + (((to >>> 24) & 255) - ((from >>> 24) & 255)) * t);
        int r = Math.round(((from >>> 16) & 255) + (((to >>> 16) & 255) - ((from >>> 16) & 255)) * t);
        int g = Math.round(((from >>> 8) & 255) + (((to >>> 8) & 255) - ((from >>> 8) & 255)) * t);
        int b = Math.round((from & 255) + ((to & 255) - (from & 255)) * t);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int brightenArgb(int color, float gain, int lift) {
        int a = (color >>> 24) & 0xFF;
        int r = Math.min(255, Math.round(((color >>> 16) & 0xFF) * gain) + lift);
        int g = Math.min(255, Math.round(((color >>> 8) & 0xFF) * gain) + lift);
        int b = Math.min(255, Math.round((color & 0xFF) * gain) + lift);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int darken(int color, float amount) {
        float factor = clamp01(amount);
        int r = Math.round(((color >>> 16) & 0xFF) * factor);
        int g = Math.round(((color >>> 8) & 0xFF) * factor);
        int b = Math.round((color & 0xFF) * factor);
        return (color & 0xFF000000) | (r << 16) | (g << 8) | b;
    }

    private static float clamp01(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }

    private static float easeOutCubic(float value) {
        float t = clamp01(value);
        float inv = 1.0f - t;
        return 1.0f - inv * inv * inv;
    }

    private static void drawStaffList(DrawContext context, TextRenderer tr, boolean isEditing) {
        int[] pos = getElementPos(HudElement.STAFF_LIST);
        MinecraftClient mc = MinecraftClient.getInstance();
        long now = System.nanoTime();
        if (staffConnection != mc.getNetworkHandler() || now >= nextStaffRefresh) {
            staffConnection = mc.getNetworkHandler();
            nextStaffRefresh = now + 1_000_000_000L;
            onlineStaffBuffer.clear();
            staffWidth = 148;
            if (staffConnection != null) {
                for (var entry : staffConnection.getPlayerList()) {
                    var team = entry.getScoreboardTeam();
                    if (com.zenya.utils.StaffTabDetector.matches(entry.getDisplayName(), entry.getProfile().name())
                            || team != null && (com.zenya.utils.StaffTabDetector.matches(team.getPrefix(), null)
                            || com.zenya.utils.StaffTabDetector.matches(team.getSuffix(), null))) {
                        onlineStaffBuffer.add(entry);
                        staffWidth = Math.max(staffWidth, ZenyaFont.width(tr, entry.getProfile().name()) + 52);
                    }
                }
                onlineStaffBuffer.sort(Comparator.comparing(entry -> entry.getProfile().name(), String.CASE_INSENSITIVE_ORDER));
            }
        }
        int visible = Math.min(8, onlineStaffBuffer.size());
        boolean overflow = onlineStaffBuffer.size() > visible;
        int height = onlineStaffBuffer.isEmpty() ? 47 : 30 + visible * 21 + (overflow ? 14 : 0);
        if (isEditing) handleDrag(HudElement.STAFF_LIST, staffWidth, height);
        long nowMillis = System.currentTimeMillis();
        int baseAccent = themeAccent(0);
        int accent = combatColorAt(Themes.currentTheme().accentArgb(), pos[0] + staffWidth * .5f, pos[1] + 10f);
        glassPanel(context, pos[0], pos[1], staffWidth, height, 8f, baseAccent);
        RenderUtil.drawRoundedRect(context, pos[0] + 9, pos[1] + 23, staffWidth - 18, 0.65f, 0.3f,
                withAlpha(TEXT_PRIMARY, 28), false);
        ZenyaFont.drawEmphasis(context, tr, "staff online", pos[0] + 9, pos[1] + 8, TEXT_PRIMARY, false);
        String count = String.valueOf(onlineStaffBuffer.size());
        ZenyaFont.draw(context, tr, count, pos[0] + staffWidth - 10 - ZenyaFont.width(tr, count), pos[1] + 8, accent, false);
        if (onlineStaffBuffer.isEmpty()) {
            ZenyaFont.draw(context, tr, "No staff badges found", pos[0] + 9, pos[1] + 31, TEXT_SECONDARY, false);
            return;
        }
        for (int i = 0; i < visible; i++) {
            var entry = onlineStaffBuffer.get(i);
            int y = pos[1] + 29 + i * 21;
            int rowAccent = combatColorAt(Themes.currentTheme().accentArgb(), pos[0] + staffWidth - 13f, y + 7f);
            RenderUtil.drawRoundedRect(context, pos[0] + 6, y - 2, staffWidth - 12, 18, 6f,
                    withAlpha(baseAccent, 22), false);
            net.minecraft.client.gui.PlayerSkinDrawer.draw(context, entry.getSkinTextures(), pos[0] + 10, y + 1, 12);
            ZenyaFont.draw(context, tr, entry.getProfile().name(), pos[0] + 29, y + 3, TEXT_PRIMARY, false);
            context.drawDeferredElements();
            RenderUtil.drawRoundedRect(context, pos[0] + staffWidth - 16, y + 4, 6, 6, 3f,
                    withAlpha(rowAccent, 235), false);
        }
        if (overflow) {
            ZenyaFont.drawDetail(context, tr, "+" + (onlineStaffBuffer.size() - visible) + " more online",
                    pos[0] + 10, pos[1] + height - 13, TEXT_SECONDARY);
        }
    }

    @Override
    public void onTick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (!showCompass.getValue() || radarWorld != mc.world) {
            radarContacts.clear();
            radarWorld = null;
            nextRadarRefresh = 0;
        }
        if (!staffList.getValue() || staffConnection != mc.getNetworkHandler()) {
            onlineStaffBuffer.clear();
            staffConnection = null;
            nextStaffRefresh = 0;
        }
        if (resetHud.getValue()) {
            resetPositions();
            resetHud.setValue(false);
        }
    }

    @Override
    public void onDisable() {
        radarContacts.clear();
        radarWorld = null;
        onlineStaffBuffer.clear();
        staffConnection = null;
        nextRadarRefresh = nextStaffRefresh = 0;
    }

    // ── Staff List ────────────────────────────────────────────────────────────

    private void resetPositions() {
        positions.clear();
        elementScales.clear();
        for (HudElement el : HudElement.values()) {
            int[] def = defaultPos(el);
            setElementPos(el, def[0], def[1]);
        }
    }

    /** Resets only layout state; module toggles and visual settings are kept. */
    public static void resetHudPositions() {
        if (INSTANCE != null) INSTANCE.resetPositions();
    }

    /** Read-only view of the real inventory. Rendering never moves or copies stacks. */
    private static void drawInventoryPanel(DrawContext context, TextRenderer tr, boolean hotbar, boolean editing) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;
        HudElement element = hotbar ? HudElement.HOTBAR : HudElement.INVENTORY;
        int[] pos = getElementPos(element);
        int rows = hotbar ? 1 : 3, width = 206, height = 26 + rows * 22;
        if (editing) handleDrag(element, width, height);
        drawThemedPanel(context, pos[0], pos[1], width, height, 8);
        ZenyaFont.drawEmphasis(context, tr, hotbar ? "Hotbar" : "Inventory", pos[0] + 8, pos[1] + 7, TEXT_PRIMARY, false);
        int selected = client.player.getInventory().getSelectedSlot();
        for (int row = 0; row < rows; row++) for (int column = 0; column < 9; column++) {
            int x = pos[0] + 5 + column * 22, y = pos[1] + 23 + row * 22;
            boolean active = hotbar && column == selected;
            int accent = themeAccent(0);
            RenderUtil.drawRoundedRect(context, x, y, 20, 20, 4,
                    active ? withAlpha(accent, 65) : 0x22101824, false);
            if (active) RenderUtil.drawOutline(context, x, y, 20, 20, 4, 1f, withAlpha(accent, 210), false);
            int slot = hotbar ? column : 9 + row * 9 + column;
            ItemStack stack = client.player.getInventory().getStack(slot);
            if (stack.isEmpty()) continue;
            context.drawItem(stack, x + 2, y + 2);
            context.drawStackOverlay(tr, stack, x + 2, y + 2);
        }
        context.drawDeferredElements();
    }

    public enum HudElement {
        INVENTORY("Inventory"), HOTBAR("Hotbar"),
        WATERMARK("Frost+"),
        USERNAME("Username"), FPS("FPS"), TIME("Time"),
        FROST_LOGO("Frost Logo"),
        POTION_UI("Potion UI"),
        PING("Ping"),
        XYZ("XYZ"),
        TPS("TPS"),
        BPS("BPS"),
        MODULE_LIST("Module List"),
        HOT_KEYS("Hot Keys"),
        NOTIFICATIONS("Notifications"),
        COMPASS("Radar"),
        TOTEM_COUNTER("Totem Counter"),
        KEYSTROKES("Keystrokes"),
        ARMOR_HUD("Armor HUD"),
        STAFF_LIST("Staff List"),
        TARGET_HUD("Target HUD"),
        SPOTIFY_HUD("Spotify HUD"),
        ALBUM_COVER("Album Cover"),
        AUTO_MINER("Auto Miner"),
        REGION_MAP("Region Map");

        public final String label;

        HudElement(String label) {
            this.label = label;
        }
    }

    private static final class NotificationEntry {
        final String title;
        final String message;
        final net.minecraft.item.Item icon;
        final long createdAt;
        final boolean enabled;
        /** Smoothed on-screen top edge so cards glide when the stack changes. */
        float visualY = Float.NaN;
        int repeats = 1;

        NotificationEntry(String title, String message, net.minecraft.item.Item icon, long createdAt, boolean enabled) {
            this.title = title;
            this.message = message;
            this.icon = icon;
            this.createdAt = createdAt;
            this.enabled = enabled;
        }
    }
}
