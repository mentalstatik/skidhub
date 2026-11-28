package com.zenya.gui;

import com.zenya.module.ActivatableModule;
import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.ModuleManager;
import com.zenya.module.modules.client.Hud;
import com.zenya.module.modules.client.GuiSettings;
import com.zenya.module.modules.client.ConfigManager;
import com.zenya.module.modules.client.Themes;
import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.module.modules.render.BlockESP;
import com.zenya.setting.*;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.ConfigStore;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.util.*;
import java.util.List;

/**
 * Frost V2's dashboard-style click interface.
 */
public final class ClickGUI extends Screen {
    private static final int FRAME_W = 800;
    private static final int FRAME_H = 462;
    private static final int SIDEBAR_W = 160;
    private static final int HEADER_H = 58;
    private static final int CARD_H = 42;
    private static final int GAP = 10;
    /**
     * Physical framebuffer pixels per Frost design unit.
     */
    private static final float PHYSICAL_PIXEL_SCALE = 1.0f;
    private static final float TOWER_SIZE_SCALE = 1.20f;
    private static final float COMPACT_TOWER_SIZE_SCALE = 1.08f;
    private static final int COMPACT_BG = 0xFF030303;
    private static final int COMPACT_PANEL = 0xFF080808;
    private static final int COMPACT_ROW = 0xFF0D0D0D;
    private static final int COMPACT_ROW_HOVER = 0xFF151515;
    private static final int COMPACT_BORDER = 0xFF292929;
    private static final int TEXT = 0xFFF2F6FA;
    private static final int MUTED = 0xFF8294AA;
    private static final int DIM = 0xFF53677D;
    private static final int SIDEBAR = 0xFF05080E;
    private static final int SURFACE = 0xFF0D1622;
    private static final int SURFACE_HOVER = 0xFF13263A;
    private static final int BORDER = 0xFF214866;
    private static final int DANGER = 0xFFFF6978;
    private static final String[][] KEYBOARD_ROWS = {
            {"ESC", "F1", "F2", "F3", "F4", "F5", "F6", "F7", "F8", "F9", "F10", "F11", "F12", "DEL"},
            {"`", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", "-", "=", "BACK"},
            {"TAB", "Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P", "[", "]", "\\"},
            {"CAPS", "A", "S", "D", "F", "G", "H", "J", "K", "L", ";", "'", "ENTER"},
            {"SHIFT", "Z", "X", "C", "V", "B", "N", "M", ",", ".", "/", "RSHIFT"},
            {"CTRL", "ALT", "SPACE", "RALT", "RCTRL", "LEFT", "UP", "DOWN", "RIGHT"}
    };
    public static ClickGUI INSTANCE;
    private final Map<Module, Float> toggleProgress = new IdentityHashMap<>();
    private final Map<Module, Float> hoverProgress = new IdentityHashMap<>();
    /** Nano timestamp of the last click on a module, for press feedback. */
    private final Map<Module, Long> pressedAt = new IdentityHashMap<>();
    private Module hoverSoundModule;
    private final EnumMap<Category, Integer> towerScroll = new EnumMap<>(Category.class);
    private final EnumMap<Category, Float> towerScrollVisual = new EnumMap<>(Category.class);
    private final EnumMap<Category, Float> navHoverProgress = new EnumMap<>(Category.class);
    private final EnumMap<Category, Float> towerHoverProgress = new EnumMap<>(Category.class);
    private float gridScrollbarAlpha;
    private final List<ClickRipple> ripples = new ArrayList<>(6);
    private Category category = Category.COMBAT;
    private Module keyboardModule;
    private Module settingsModule;
    private String search = "";
    private boolean searchFocused;
    private int moduleScroll;
    private int settingsScroll;
    private float moduleScrollVisual;
    private float settingsScrollVisual;
    private Module bindTarget;
    private ActivatableModule activationTarget;
    private Setting<Integer> bindSettingTarget;
    private Setting<String> stringTarget;
    private Setting<?> sliderTarget;
    private Module sliderModule;
    private int sliderX;
    private int sliderW;
    /** Scale captured when a slider drag begins so GUI Scale cannot move its own input space. */
    private float sliderDragScale = 1f;
    private boolean closing;
    private long lastFrame;
    private float openProgress;
    private int frameX = Integer.MIN_VALUE;
    private int frameY = Integer.MIN_VALUE;
    private boolean draggingFrame;
    private int frameDragOffsetX;
    private int frameDragOffsetY;
    private float categoryProgress = 1f;
    private float settingsProgress = 1f;
    private float searchFocusProgress;
    private float navIndicatorY = Float.NaN;
    private float titleUnderlineWidth = Float.NaN;
    private float sidebarCollapseProgress;
    private boolean sidebarCollapsed;
    private float frameDelta = 1f / 60f;
    private final java.util.Map<String, Float> configHoverProgress = new java.util.HashMap<>();
    private int windowedScroll;
    private final EnumMap<Category, Integer> windowedScrollByCategory = new EnumMap<>(Category.class);
    private final List<WindowedNotice> windowedNotices = new ArrayList<>(4);
    /** 0 = list, 1 = name, 2 = type, 3 = share choice, 4 = saved, 5 = import. */
    private int configStep;
    private String configName = "";
    private String configType;
    private String configShareCode = "";
    private String configImportCode = "";
    private String configStatus = "";
    private float configModalProgress;
    private static final String[] CONFIG_TYPES = {"UHC", "Mace & Crystal", "Basehunting"};
    private static final String[] CONFIG_TYPE_DESCRIPTIONS = {
            "Optimized for UHC gameplay.",
            "For mace and crystal PvP setups.",
            "Optimized for finding and raiding bases."
    };
    private static final Identifier CONFIG_SAVED_CHECK = Identifier.of("zenya", "textures/gui/check-check.png");

    public ClickGUI() {
        super(Text.literal("Frost Client"));
        INSTANCE = this;
    }

    private static int keyboardRowWidth(String[] row, int gap) {
        int width = Math.max(0, row.length - 1) * gap;
        for (String label : row) width += keyboardKeyWidth(label);
        return width;
    }

    private static int keyboardKeyWidth(String label) {
        return switch (label) {
            case "BACK" -> 68;
            case "TAB" -> 54;
            case "CAPS" -> 62;
            case "ENTER" -> 70;
            case "SHIFT", "RSHIFT" -> 72;
            case "CTRL", "RCTRL", "ALT", "RALT" -> 52;
            case "SPACE" -> 210;
            case "LEFT", "RIGHT", "UP", "DOWN" -> 48;
            default -> 38;
        };
    }

    private static int keyCode(String label) {
        if (label.length() == 1) {
            char c = label.charAt(0);
            if (c >= 'A' && c <= 'Z') return GLFW.GLFW_KEY_A + c - 'A';
            if (c >= '0' && c <= '9') return GLFW.GLFW_KEY_0 + c - '0';
        }
        if (label.startsWith("F") && label.length() <= 3) {
            try {
                return GLFW.GLFW_KEY_F1 + Integer.parseInt(label.substring(1)) - 1;
            } catch (NumberFormatException ignored) {
            }
        }
        return switch (label) {
            case "ESC" -> GLFW.GLFW_KEY_ESCAPE;
            case "DEL" -> GLFW.GLFW_KEY_DELETE;
            case "BACK" -> GLFW.GLFW_KEY_BACKSPACE;
            case "TAB" -> GLFW.GLFW_KEY_TAB;
            case "CAPS" -> GLFW.GLFW_KEY_CAPS_LOCK;
            case "ENTER" -> GLFW.GLFW_KEY_ENTER;
            case "SHIFT" -> GLFW.GLFW_KEY_LEFT_SHIFT;
            case "RSHIFT" -> GLFW.GLFW_KEY_RIGHT_SHIFT;
            case "CTRL" -> GLFW.GLFW_KEY_LEFT_CONTROL;
            case "RCTRL" -> GLFW.GLFW_KEY_RIGHT_CONTROL;
            case "ALT" -> GLFW.GLFW_KEY_LEFT_ALT;
            case "RALT" -> GLFW.GLFW_KEY_RIGHT_ALT;
            case "SPACE" -> GLFW.GLFW_KEY_SPACE;
            case "LEFT" -> GLFW.GLFW_KEY_LEFT;
            case "RIGHT" -> GLFW.GLFW_KEY_RIGHT;
            case "UP" -> GLFW.GLFW_KEY_UP;
            case "DOWN" -> GLFW.GLFW_KEY_DOWN;
            case "`" -> GLFW.GLFW_KEY_GRAVE_ACCENT;
            case "-" -> GLFW.GLFW_KEY_MINUS;
            case "=" -> GLFW.GLFW_KEY_EQUAL;
            case "[" -> GLFW.GLFW_KEY_LEFT_BRACKET;
            case "]" -> GLFW.GLFW_KEY_RIGHT_BRACKET;
            case "\\" -> GLFW.GLFW_KEY_BACKSLASH;
            case ";" -> GLFW.GLFW_KEY_SEMICOLON;
            case "'" -> GLFW.GLFW_KEY_APOSTROPHE;
            case "," -> GLFW.GLFW_KEY_COMMA;
            case "." -> GLFW.GLFW_KEY_PERIOD;
            case "/" -> GLFW.GLFW_KEY_SLASH;
            default -> 0;
        };
    }

    /**
     * Opacity for a scrolling row.
     *
     * <p>There is no scissor available here (text and rounded geometry render in
     * different coordinate spaces, and a shared one clipped cards horizontally),
     * so a row that is not completely inside its viewport must not be drawn at
     * all: letting it bleed past the panel edge put list rows out over the world
     * below the tower. Rows still fade as they approach the boundary, which
     * keeps scrolling smooth without ever overflowing.
     */
    private static float edgeFade(float y, float h, float top, float bottom, float feather) {
        if (y < top || y + h > bottom) return 0f;
        float margin = Math.min(y - top, bottom - (y + h));
        return clamp01(0.35f + 0.65f * (margin / Math.max(1f, feather)));
    }

    private static boolean fullyVisible(int y, int h, int top, int bottom) {
        return y >= top && y + h <= bottom;
    }

    private static float glowWave(float phase) {
        return 0.5f + 0.5f * (float) Math.sin(System.currentTimeMillis() * 0.0016 + phase * Math.PI * 2.0);
    }

    private static boolean isBindSetting(Setting<?> setting) {
        return setting.getValue() instanceof Integer && setting.getName().toLowerCase(Locale.ROOT).contains("bind");
    }

    private static int withAlpha(int color, int alpha) {
        return (Math.max(0, Math.min(255, alpha)) << 24) | (color & 0xFFFFFF);
    }

    private static int blend(int from, int to, float amount) {
        float t = Math.max(0f, Math.min(1f, amount));
        int a = Math.round(((from >>> 24) & 0xFF) + (((to >>> 24) & 0xFF) - ((from >>> 24) & 0xFF)) * t);
        int r = Math.round(((from >>> 16) & 0xFF) + (((to >>> 16) & 0xFF) - ((from >>> 16) & 0xFF)) * t);
        int g = Math.round(((from >>> 8) & 0xFF) + (((to >>> 8) & 0xFF) - ((from >>> 8) & 0xFF)) * t);
        int b = Math.round((from & 0xFF) + ((to & 0xFF) - (from & 0xFF)) * t);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    /**
     * Short inward dip after a click. Peaks immediately and is gone in 170ms,
     * which reads as the row accepting the press without delaying anything.
     */
    private float pressAmount(Module module) {
        Long stamp = pressedAt.get(module);
        if (stamp == null) return 0f;
        float age = (System.nanoTime() - stamp) / 170_000_000f;
        if (age < 0f || age >= 1f) {
            pressedAt.remove(module);
            return 0f;
        }
        return (float) Math.sin((1f - age) * Math.PI * 0.5) * (1f - age);
    }

    private static float easeOutCubic(float value) {
        float t = Math.max(0f, Math.min(1f, value));
        float inv = 1f - t;
        return 1f - inv * inv * inv;
    }

    private static float smoothStep(float value) {
        float t = Math.max(0f, Math.min(1f, value));
        return t * t * (3f - 2f * t);
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static boolean hit(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    private static String sanitize(String value) {
        if (value == null) return "";
        StringBuilder out = new StringBuilder();
        value.codePoints().filter(c -> c >= 32 && c != 127).forEach(out::appendCodePoint);
        return out.toString();
    }

    private static String backspace(String value) {
        if (value == null || value.isEmpty()) return "";
        int end = value.offsetByCodePoints(value.length(), -1);
        return value.substring(0, end);
    }

    public static String getKeyDisplayNameStatic(int keyCode) {
        if (keyCode == 0) return "None";
        String name = GLFW.glfwGetKeyName(keyCode, 0);
        if (name != null && !name.isBlank()) return name.length() == 1 ? name.toUpperCase(Locale.ROOT) : name;
        if (keyCode >= GLFW.GLFW_KEY_F1 && keyCode <= GLFW.GLFW_KEY_F25) return "F" + (keyCode - GLFW.GLFW_KEY_F1 + 1);
        return switch (keyCode) {
            case GLFW.GLFW_KEY_RIGHT_SHIFT -> "RShift";
            case GLFW.GLFW_KEY_LEFT_SHIFT -> "LShift";
            case GLFW.GLFW_KEY_RIGHT_CONTROL -> "RCtrl";
            case GLFW.GLFW_KEY_LEFT_CONTROL -> "LCtrl";
            case GLFW.GLFW_KEY_RIGHT_ALT -> "RAlt";
            case GLFW.GLFW_KEY_LEFT_ALT -> "LAlt";
            case GLFW.GLFW_KEY_ENTER -> "Enter";
            case GLFW.GLFW_KEY_TAB -> "Tab";
            case GLFW.GLFW_KEY_BACKSPACE -> "Backspace";
            case GLFW.GLFW_KEY_DELETE -> "Delete";
            case GLFW.GLFW_KEY_SPACE -> "Space";
            case GLFW.GLFW_KEY_ESCAPE -> "Esc";
            case GLFW.GLFW_KEY_UP -> "Up";
            case GLFW.GLFW_KEY_DOWN -> "Down";
            case GLFW.GLFW_KEY_LEFT -> "Left";
            case GLFW.GLFW_KEY_RIGHT -> "Right";
            default -> "Key " + keyCode;
        };
    }

    @Override
    protected void init() {
        closing = false;
        openProgress = 0f;
        categoryProgress = 1f;
        settingsProgress = 1f;
        toggleProgress.clear();
        pressedAt.clear();
        hoverProgress.clear();
        navHoverProgress.clear();
        towerHoverProgress.clear();
        gridScrollbarAlpha = 0f;
        moduleScrollVisual = moduleScroll;
        settingsScrollVisual = settingsScroll;
        navIndicatorY = Float.NaN;
        sidebarCollapsed = false;
        sidebarCollapseProgress = 0f;
        lastFrame = 0L;
        if (client != null && client.player != null && !ZenyaPlus.compactTowerGuiEnabled())
            com.zenya.sound.SoundManager.playGuiOpen();
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        // Frost owns this pass. Do not call DrawContext.applyBlur here: that
        // pass is controlled by Minecraft's Menu Background Blur option and
        // can reprocess Frost's widgets or replace the world with black.
        // Keep the world untouched. Rounded surfaces request their own blur
        // below, which avoids unsupported full-frame read/write feedback.
    }

    /** Frost's Kawase pass replaces the vanilla, settings-dependent blur. */
    @Override
    protected void applyBlur(DrawContext context) {
        // Intentionally empty. See renderBackground.
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        long now = System.nanoTime();
        float dt = lastFrame == 0L ? 1f / 60f : Math.min(0.1f, (now - lastFrame) / 1_000_000_000f);
        frameDelta = dt;
        lastFrame = now;
        float target = closing ? 0f : 1f;
        if (ZenyaPlus.animationsEnabled() && !ZenyaPlus.compactTowerGuiEnabled()) {
            openProgress += (target - openProgress) * (1f - (float) Math.exp(-(closing ? 18f : 10.5f) * dt));
            categoryProgress += (1f - categoryProgress) * (1f - (float) Math.exp(-13f * dt));
            settingsProgress += (1f - settingsProgress) * (1f - (float) Math.exp(-14f * dt));
            if (configStep > 0) configModalProgress += (1f - configModalProgress) * (1f - (float) Math.exp(-18f * dt));
            else configModalProgress = 0f;
            if (!closing && openProgress > 0.995f) openProgress = 1f;
            if (categoryProgress > 0.995f) categoryProgress = 1f;
            if (settingsProgress > 0.995f) settingsProgress = 1f;
        } else {
            openProgress = target;
            categoryProgress = 1f;
            settingsProgress = 1f;
        }
        float interfaceScale = interfaceScale();
        int designMouseX = Math.round(mouseX / interfaceScale);
        int designMouseY = Math.round(mouseY / interfaceScale);
        ctx.drawDeferredElements();
        // Capture the clean world exactly once before any Frost panel is drawn.
        // All dashboard/tower/settings rectangles reuse this cached blur.
        boolean compactTower = ZenyaPlus.compactTowerGuiEnabled();
        if (!compactTower) RenderUtil.beginBlurFrame();
        RenderUtil.beginGuiCornerStyle(compactTower ? "Clean" : GuiSettings.cornerStyle());
        try {
            ctx.getMatrices().pushMatrix();
            ctx.getMatrices().scale(interfaceScale, interfaceScale);
            float entrance = easeOutBack(openProgress);
            ctx.getMatrices().translate(0f, (1f - entrance) * 9f);
            renderMainGui(ctx, designMouseX, designMouseY);
            ctx.getMatrices().popMatrix();
            ctx.drawDeferredElements();
        } finally {
            RenderUtil.endGuiCornerStyle();
            if (!compactTower) RenderUtil.endBlurFrame();
        }

        if (closing && openProgress < 0.025f) {
            closing = false;
            super.close();
        }
    }

    private void renderMainGui(DrawContext ctx, int mx, int my) {
        if (keyboardModule != null) renderKeyboardOverlay(ctx, mx, my);
        else if (GuiSettings.windowedGuiEnabled()) {
            renderWindowedGui(ctx, mx, my);
            if (settingsModule != null) renderWindowedSettings(ctx, mx, my);
        }
        else if (settingsModule != null) renderSettings(ctx, mx, my);
        else if (ZenyaPlus.compactTowerGuiEnabled()) renderCompactTowerGui(ctx, mx, my);
        else if (ZenyaPlus.towerGuiEnabled()) renderTowerGui(ctx, mx, my);
        else renderDashboard(ctx, mx, my);
    }

    private void renderDashboard(DrawContext ctx, int mx, int my) {
        Rect frame = frame();
        int accent = accent(0);
        boolean insideDashboard = mx > frame.x && mx < frame.x + frame.w
                && my > frame.y && my < frame.y + frame.h;
        if (!insideDashboard || mx < frame.x + 58) sidebarCollapsed = false;
        else if (mx > frame.x + SIDEBAR_W && my > frame.y + HEADER_H) sidebarCollapsed = true;
        sidebarCollapseProgress = approach(sidebarCollapseProgress, sidebarCollapsed ? 1f : 0f, 15f);
        int sidebarW = dashboardSidebarWidth();
        float sidebarTextAlpha = 1f - smoothStep(sidebarCollapseProgress);
        drawGlassSurface(ctx, frame.x, frame.y, frame.w, frame.h, 16f, accent, 0f);
        // A soft accent wash across the header makes the sheet read as lit from above.
        RenderUtil.drawRoundedRect(ctx, frame.x + 1, frame.y + 1, frame.w - 2, HEADER_H + 30,
                15f, 15f, 0f, 0f, false,
                verticalGradient(withAlpha(accent, 24), withAlpha(accent, 0)));
        drawAnimatedGlassBorder(ctx, frame.x, frame.y, frame.w, frame.h, 16f, accent, 0f);
        // The sidebar divider fades out at both ends instead of stopping hard.
        RenderUtil.drawRoundedRect(ctx, frame.x + sidebarW, frame.y + 10, 1, frame.h - 20, 0.5f, false,
                verticalFade(withAlpha(BORDER, 0), withAlpha(BORDER, 160)));

        int brandSize = 34;
        int brandIconX = sidebarTextAlpha > 0.08f ? frame.x + 13 : frame.x + (sidebarW - brandSize) / 2;
        drawAnimatedDashboardBrand(ctx, brandIconX, frame.y + 11, brandSize, accent);
        if (sidebarTextAlpha > 0.08f) {
            int brandAlpha = Math.round(255 * sidebarTextAlpha);
            ZenyaFont.drawHeading(ctx, textRenderer, "Frost", frame.x + 54, frame.y + 14,
                    withAlpha(TEXT, brandAlpha));
            ZenyaFont.drawDetail(ctx, textRenderer, "Client", frame.x + 54, frame.y + 32,
                    withAlpha(MUTED, brandAlpha));
        }
        int navY = frame.y + 64;
        int navW = sidebarW - 16;
        float targetNavY = navY + category.ordinal() * 41;
        if (Float.isNaN(navIndicatorY)) navIndicatorY = targetNavY;
        navIndicatorY = approach(navIndicatorY, targetNavY, 18f);
        // Stretch the indicator slightly while it travels so the motion feels fluid.
        float travel = Math.min(1f, Math.abs(targetNavY - navIndicatorY) / 41f);
        float indicatorY = navIndicatorY - travel * 3f;
        float indicatorH = 34f + travel * 6f;
        int selectedAccent = accent(category.ordinal());
        RenderUtil.drawRoundedRect(ctx, frame.x + 5, indicatorY - 3, navW + 6, indicatorH + 6, 12f,
                withAlpha(selectedAccent, 12), false);
        drawInsetGlass(ctx, frame.x + 8, indicatorY, navW, indicatorH, 9f, selectedAccent);
        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            Category entry = categories[i];
            int y = navY + i * 41;
            boolean selected = entry == category;
            boolean hover = hit(mx, my, frame.x + 8, y, navW, 34);
            float navHover = approach(navHoverProgress.getOrDefault(entry, 0f),
                    hover && !selected ? 1f : 0f, 18f);
            navHoverProgress.put(entry, navHover);
            drawNavHover(ctx, frame.x + 8, y, navW, navHover);
            ctx.getMatrices().pushMatrix();
            ctx.getMatrices().translate(navHover * 2f, 0f);
            // The active category icon sits fractionally larger, so the eye can
            // find the current page without reading the label.
            float iconScale = selected ? 1f + 0.07f * contentEaseFor(categoryProgress) : 1f;
            if (iconScale != 1f) {
                float iconCx = frame.x + 26f;
                float iconCy = y + 17f;
                ctx.getMatrices().translate(iconCx, iconCy);
                ctx.getMatrices().scale(iconScale, iconScale);
                ctx.getMatrices().translate(-iconCx, -iconCy);
            }
            int iconColor = selected ? blend(selectedAccent, 0xFFFFFFFF, .32f)
                    : blend(0xFFB8C6D6, 0xFFFFFFFF, navHover * .72f);
            if (selected || navHover > .05f) {
                float glow = selected ? 1f : navHover;
                RenderUtil.drawRoundedRect(ctx, frame.x + 12, y + 3, 28, 28, 9f,
                        withAlpha(selectedAccent, Math.round(25f * glow)), false);
                RenderUtil.drawOutline(ctx, frame.x + 12, y + 3, 28, 28, 9f, .7f,
                        withAlpha(selectedAccent, Math.round(85f * glow)), false);
            }
            CategoryIconRenderer.draw(ctx, frame.x + 16, y + 7, 20, entry, iconColor);
            if (sidebarTextAlpha > 0.05f) {
                int alpha = Math.round(255 * sidebarTextAlpha);
                int label = selected ? blend(TEXT, selectedAccent, .16f) : blend(0xFFC9D3DF, TEXT, navHover);
                if (selected) ZenyaFont.draw(ctx, textRenderer, entry.getName(), frame.x + 50, y + 14,
                        withAlpha(selectedAccent, Math.round(70f * sidebarTextAlpha)), false);
                ZenyaFont.draw(ctx, textRenderer, entry.getName(), frame.x + 50, y + 13,
                        withAlpha(label, alpha), false);
            }
            ctx.getMatrices().popMatrix();
        }

        float contentEase = easeOutCubic(categoryProgress);
        float contentShift = (1f - contentEase) * 18f;
        int contentX = frame.x + sidebarW + 16;
        int contentW = frame.w - sidebarW - 32;
        String pageName = category.getName();
        int headerAlpha = Math.max(8, Math.round(255 * contentEase));
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(contentShift, 0f);
        ZenyaFont.drawHeading(ctx, textRenderer, pageName, contentX, frame.y + 18, withAlpha(TEXT, headerAlpha));
        // The rule under the title grows to the new heading width when the
        // category changes, which ties the sidebar selection to the content.
        float targetUnderline = ZenyaFont.headingWidth(textRenderer, pageName);
        if (Float.isNaN(titleUnderlineWidth)) titleUnderlineWidth = targetUnderline;
        titleUnderlineWidth = approach(titleUnderlineWidth, targetUnderline, 16f);
        RenderUtil.drawRoundedRect(ctx, contentX, frame.y + 34,
                Math.max(2f, titleUnderlineWidth * contentEase), 2f, 1f, false,
                horizontalFade(withAlpha(selectedAccent, Math.round(220 * contentEase)),
                        withAlpha(selectedAccent, 0)));
        String count = filteredModules().size() + " modules";
        ZenyaFont.drawDetail(ctx, textRenderer, count, contentX, frame.y + 41, withAlpha(MUTED, headerAlpha));

        ctx.getMatrices().popMatrix();
        int searchW = 190;
        int searchX = frame.x + frame.w - searchW - 22;
        int searchY = frame.y + 17;
        boolean searchHover = hit(mx, my, searchX, searchY, searchW, 28);
        float searchTarget = searchFocused ? 1f : searchHover ? 0.45f : 0f;
        searchFocusProgress = approach(searchFocusProgress, searchTarget, 16f);
        int searchSurface = blend(themeSurfaceColor(), themeSurfaceHoverColor(), searchFocusProgress);
        RenderUtil.drawRoundedRect(ctx, searchX, searchY, searchW, 28, 8f, false,
                verticalGradient(blend(searchSurface, 0xFFFFFFFF, 0.04f), blend(searchSurface, 0xFF000000, 0.08f)));
        if (searchFocusProgress > 0.01f) {
            RenderUtil.drawOutline(ctx, searchX - 1.5f, searchY - 1.5f, searchW + 3, 31, 9.5f, 1.2f,
                    withAlpha(accent, Math.round(96f * searchFocusProgress)), false);
        }
        drawAnimatedGlassBorder(ctx, searchX, searchY, searchW, 28, 8f,
                blend(BORDER, accent, searchFocusProgress * 0.7f), 0.7f);
        FrostIcons.draw(ctx, "search", searchX + 10, searchY + 9, 10f,
                blend(withAlpha(MUTED, 200), withAlpha(accent, 255), searchFocusProgress));
        String searchText = search.isEmpty() ? "Search modules" : search + (searchFocused && (System.currentTimeMillis() / 500) % 2 == 0 ? "_" : "");
        ZenyaFont.drawDetail(ctx, textRenderer, trim(searchText, searchW - 40), searchX + 25, searchY + 10,
                search.isEmpty() ? blend(MUTED, TEXT, searchFocusProgress * 0.5f) : TEXT);

        int gridTop = frame.y + HEADER_H + 14;
        int footerY = frame.y + frame.h - 18;
        int gridBottom = footerY - 14;
        List<Module> modules = filteredModules();
        int rows = (modules.size() + 1) / 2;
        int contentHeight = rows == 0 ? 0 : rows * CARD_H + (rows - 1) * GAP;
        int maxScroll = Math.max(0, contentHeight - (gridBottom - gridTop));
        moduleScroll = clamp(moduleScroll, 0, maxScroll);
        moduleScrollVisual = approach(moduleScrollVisual, moduleScroll, 17f);
        if (Math.abs(moduleScroll - moduleScrollVisual) < 0.05f) moduleScrollVisual = moduleScroll;
        int renderedScroll = Math.round(moduleScrollVisual);
        ctx.drawDeferredElements();
        enableContentScissor(ctx, contentX, gridTop, contentX + contentW, gridBottom);
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(0f, renderedScroll - moduleScrollVisual);
        for (int i = 0; i < modules.size(); i++) {
            Module module = modules.get(i);
            int cardW = (contentW - GAP) / 2;
            int x = contentX + (i % 2) * (cardW + GAP);
            int y = gridTop + (i / 2) * (CARD_H + GAP) - renderedScroll;
            float fade = edgeFade(y, CARD_H, gridTop, gridBottom, 12f);
            if (fade <= 0.01f) continue;
            drawModuleCard(ctx, module, x, y, cardW, mx, my, i, fade);
        }
        ctx.getMatrices().popMatrix();
        ctx.drawDeferredElements();
        ctx.disableScissor();

        boolean gridHover = hit(mx, my, contentX, gridTop, contentW, gridBottom - gridTop);
        boolean scrolling = Math.abs(moduleScroll - moduleScrollVisual) > 0.5f;
        gridScrollbarAlpha = approach(gridScrollbarAlpha,
                maxScroll > 0 ? (gridHover || scrolling ? 1f : 0.4f) : 0f, 10f);
        if (gridScrollbarAlpha > 0.01f) {
            float trackH = gridBottom - gridTop;
            float thumbH = Math.max(28f, trackH * trackH / Math.max(trackH, contentHeight));
            float progress = moduleScrollVisual / Math.max(1f, maxScroll);
            float trackX = frame.x + frame.w - 10.5f;
            RenderUtil.drawRoundedRect(ctx, trackX, gridTop, 3, trackH, 1.5f,
                    withAlpha(BORDER, Math.round(44f * gridScrollbarAlpha)), false);
            RenderUtil.drawRoundedRect(ctx, trackX, gridTop + (trackH - thumbH) * progress, 3, thumbH, 1.5f, false,
                    verticalGradient(withAlpha(accent, Math.round(210f * gridScrollbarAlpha)),
                            withAlpha(blend(accent, BORDER, 0.45f), Math.round(170f * gridScrollbarAlpha))));
        }
        drawRipples(ctx);
    }

    /** Soft, frame-rate-independent life for the dashboard mark. */
    private void drawAnimatedDashboardBrand(DrawContext ctx, int x, int y, int size, int accent) {
        double seconds = (System.nanoTime() % 60_000_000_000L) * 1.0E-9;
        float slow = (float)Math.sin(seconds * 1.35);
        float breathe = .5f + .5f * (float)Math.sin(seconds * .92 + .65);
        float bob = slow * .7f;
        float scale = 1f + breathe * .018f;

        float centerX = x + size * .5f, centerY = y + size * .5f;
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(centerX, centerY + bob);
        ctx.getMatrices().scale(scale, scale);
        ctx.getMatrices().translate(-centerX, -centerY);
        FrostBrandRenderer.drawHud(ctx, x, y, size, size, withAlpha(accent, 255));
        ctx.getMatrices().popMatrix();
    }

    /** Animated hover surface shared by every sidebar navigation row. */
    private static float contentEaseFor(float progress) {
        return easeOutCubic(progress);
    }

    private void drawNavHover(DrawContext ctx, int x, int y, int w, float progress) {
        if (progress <= 0.01f) return;
        RenderUtil.drawRoundedRect(ctx, x, y, w, 34, 9f,
                withAlpha(themeSurfaceHoverColor(), Math.round(120f * progress)), false);
        RenderUtil.drawOutline(ctx, x, y, w, 34, 9f, 0.8f,
                withAlpha(BORDER, Math.round(70f * progress)), false);
    }

    /** Registers a click feedback ring; drawn by {@link #drawRipples}. */
    private void spawnRipple(float x, float y, int color) {
        if (!ZenyaPlus.animationsEnabled()) return;
        ripples.add(new ClickRipple(x, y, color, System.nanoTime()));
        while (ripples.size() > 6) ripples.remove(0);
    }

    /** Expanding, fading ring drawn at the click point on every toggle. */
    private void drawRipples(DrawContext ctx) {
        if (ripples.isEmpty()) return;
        long now = System.nanoTime();
        Iterator<ClickRipple> it = ripples.iterator();
        while (it.hasNext()) {
            ClickRipple ripple = it.next();
            float t = (now - ripple.startedNanos()) / 460_000_000f;
            if (t >= 1f) {
                it.remove();
                continue;
            }
            float eased = easeOutCubic(t);
            float radius = 4f + eased * 30f;
            int alpha = Math.round((1f - t) * (1f - t) * 130f);
            RenderUtil.drawOutline(ctx, ripple.x() - radius, ripple.y() - radius, radius * 2f, radius * 2f,
                    radius, 1.4f, withAlpha(ripple.color(), alpha), false);
            RenderUtil.drawRoundedRect(ctx, ripple.x() - radius, ripple.y() - radius, radius * 2f, radius * 2f,
                    radius, withAlpha(ripple.color(), Math.round(alpha * 0.22f)), false);
        }
    }

    private record ClickRipple(float x, float y, int color, long startedNanos) {
    }

    /** Compact floating-column layout inspired by classic windowed clients. */
    private void renderWindowedGui(DrawContext ctx, int mx, int my) {
        int w = designWidth();
        int h = designHeight();
        // Keep the world softly visible behind the GUI without turning the
        // entire screen into a flat black canvas.
        ctx.fill(0, 0, w, h, 0xB0080B12);
        Category[] categories = Category.values();
        int gap = 8;
        int columnW = Math.min(220, Math.max(112, (w - 32 - gap * (categories.length - 1)) / categories.length));
        int groupW = columnW * categories.length + gap * (categories.length - 1);
        int startX = Math.max(10, (w - groupW) / 2);
        int maxAvailableHeight = Math.min(300, h - 34);
        int maxColumnH = 72;
        for (Category category : categories) {
            // Keep the category columns compact. The settings drawer is an
            // overlay and must not stretch every column to its full content
            // height when one module is expanded.
            int candidate = 48 + windowedModules(category).size() * 22;
            maxColumnH = Math.max(maxColumnH, clamp(candidate, 72, maxAvailableHeight));
        }
        int sharedTop = Math.max(16, (h - maxColumnH) / 2);
        for (int index = 0; index < categories.length; index++) {
            Category categoryEntry = categories[index];
            int x = startX + index * (columnW + gap);
            List<Module> modules = windowedModules(categoryEntry);
            int columnH = clamp(48 + modules.size() * 22, 72, maxAvailableHeight);
            int top = sharedTop;
            int bottom = top + columnH;
            int maxRows = Math.max(1, (columnH - 38) / 22);
            float enter = easeOutCubic(clamp01((openProgress - index * 0.055f) / 0.78f));
            int y = top + Math.round((1f - enter) * 18f);
            int accentColor = accent(index);
            int panelAlpha = Math.round(216f * enter);
            int headerAlpha = Math.round(238f * enter);
            ctx.getMatrices().pushMatrix();
            float scale = 0.92f + 0.08f * enter;
            ctx.getMatrices().translate(x + columnW * 0.5f, top + columnH * 0.5f);
            // Animate position/opacity without shrinking the text.
            ctx.getMatrices().translate(-(x + columnW * 0.5f), -(top + columnH * 0.5f));
            RenderUtil.drawRoundedRect(ctx, x, y, columnW, bottom - top, 7f,
                    withAlpha(0xFF0B0D14, panelAlpha), false);
            RenderUtil.drawOutline(ctx, x, y, columnW, bottom - top, 7f, 1f,
                    withAlpha(accentColor, Math.round(105f * enter)), false);
            RenderUtil.drawRoundedRect(ctx, x + 1, y + 1, columnW - 2, 25, 6f,
                    withAlpha(0xFF141720, headerAlpha), false);
            CategoryIconRenderer.draw(ctx, x + 7, y + 5, 18, categoryEntry, withAlpha(accentColor, 245));
            ZenyaFont.drawHeading(ctx, textRenderer, categoryEntry.getName(), x + 29, y + 8,
                    TEXT);
            int columnScroll = windowedScrollByCategory.getOrDefault(categoryEntry, 0);
            int rowY = y + 34 - columnScroll;
            int selectedIndex = modules.indexOf(settingsModule);
            ctx.drawDeferredElements();
            enableContentScissor(ctx, x + 2, y + 28, x + columnW - 2, bottom - 2);
            for (int moduleIndex = 0; moduleIndex < modules.size(); moduleIndex++) {
                if (moduleIndex >= maxRows + Math.max(0, columnScroll / 22) + 1) break;
                Module module = modules.get(moduleIndex);
                // The expanded drawer occupies the rows below its module; do
                // not paint the old module labels through the settings panel.
                if (selectedIndex >= 0 && moduleIndex > selectedIndex) continue;
                int currentY = rowY + moduleIndex * 22;
                if (currentY < y + 30 || currentY > bottom - 20) continue;
                boolean hover = hit(mx, my, x + 4, currentY, columnW - 8, 20);
                float hoverAnim = hoverProgress.computeIfAbsent(module, ignored -> 0f);
                hoverAnim += ((hover ? 1f : 0f) - hoverAnim)
                        * (1f - (float) Math.exp(-22f * frameDelta));
                hoverProgress.put(module, hoverAnim);
                if (hoverAnim > 0.01f || module.isEnabled()) {
                    int rowColor = module.isEnabled() ? withAlpha(accentColor, 210)
                            : withAlpha(0xFF252934, Math.round(145 * hoverAnim));
                    RenderUtil.drawRoundedRect(ctx, x + 4, currentY, columnW - 8, 20, 4f, rowColor, false);
                }
                ZenyaFont.draw(ctx, textRenderer, trim(module.getDisplayName(), columnW - 24),
                        x + 9, currentY + 6,
                        module.isEnabled() ? TEXT : withAlpha(0xFFD0D5DE, 230), false);
                if (module.isEnabled()) {
                    RenderUtil.drawRoundedRect(ctx, x + columnW - 10, currentY + 7, 3, 6, 1.5f,
                            0xFFF4F7FA, false);
                }
            }
            ctx.drawDeferredElements();
            ctx.disableScissor();
            ctx.getMatrices().popMatrix();
        }
        drawWindowedNotice(ctx);
    }

    /** Inline settings drawer used by the Windowed layout. */
    private void renderWindowedSettings(DrawContext ctx, int mx, int my) {
        Rect drawer = windowedSettingsRect();
        if (drawer == null) return;
        float progress = easeOutCubic(clamp01(settingsProgress));
        int visibleHeight = Math.max(1, Math.round(drawer.h * progress));
        int maxScroll = Math.max(0, windowedSettingsHeight() - 207);
        settingsScroll = clamp(settingsScroll, 0, maxScroll);
        settingsScrollVisual += (settingsScroll - settingsScrollVisual)
                * (1f - (float) Math.exp(-18f * frameDelta));
        RenderUtil.drawRoundedRect(ctx, drawer.x, drawer.y, drawer.w, visibleHeight, 6f,
                0xF0191D27, false);
        RenderUtil.drawOutline(ctx, drawer.x, drawer.y, drawer.w, visibleHeight, 6f, 1f,
                withAlpha(accent(0), Math.round(150f * progress)), false);
        if (visibleHeight < 28) return;
        ZenyaFont.draw(ctx, textRenderer, "SETTINGS", drawer.x + 9, drawer.y + 7,
                TEXT, true);
        int y = drawer.y + 25 - Math.round(settingsScrollVisual);
        int contentW = drawer.w - 16;
        ctx.drawDeferredElements();
        enableContentScissor(ctx, drawer.x + 2, drawer.y + 24,
                drawer.x + drawer.w - 2, drawer.y + visibleHeight - 3);
        for (Setting<?> setting : visibleSettings()) {
            int rowH = setting instanceof SectionSetting ? 28
                    : setting.getValue() instanceof Number && !isBindSetting(setting) ? 42 : 34;
            if (y + rowH >= drawer.y + 25 && y < drawer.y + visibleHeight - 6) {
                drawSetting(ctx, setting, drawer.x + 8, y, contentW, mx, my);
            }
            y += rowH + (setting instanceof SectionSetting ? 0 : 8);
        }
        ctx.drawDeferredElements();
        ctx.disableScissor();
    }

    private Rect windowedSettingsRect() {
        if (settingsModule == null) return null;
        Category[] categories = Category.values();
        int gap = 8;
        int w = designWidth();
        int h = designHeight();
        int columnW = Math.min(220, Math.max(112, (w - 32 - gap * (categories.length - 1)) / categories.length));
        int groupW = columnW * categories.length + gap * (categories.length - 1);
        int startX = Math.max(10, (w - groupW) / 2);
        int maxAvailableHeight = Math.min(300, h - 34);
        int maxColumnH = 72;
        for (Category category : categories) {
            maxColumnH = Math.max(maxColumnH,
                    clamp(48 + windowedModules(category).size() * 22, 72, maxAvailableHeight));
        }
        int sharedTop = Math.max(16, (h - maxColumnH) / 2);
        for (int index = 0; index < categories.length; index++) {
            Category category = categories[index];
            List<Module> modules = windowedModules(category);
            int moduleIndex = modules.indexOf(settingsModule);
            if (moduleIndex < 0) continue;
            int columnH = clamp(48 + modules.size() * 22, 72, maxAvailableHeight);
            int scroll = windowedScrollByCategory.getOrDefault(category, 0);
            int moduleY = sharedTop + 34 + moduleIndex * 22 - scroll;
            int drawerX = startX + index * (columnW + gap) + 4;
            int maxDrawerH = Math.max(48, Math.min(240, h - moduleY - 16));
            return new Rect(drawerX, moduleY + 21, columnW - 8,
                    Math.min(maxDrawerH, windowedSettingsHeight()));
        }
        return null;
    }

    private int windowedSettingsHeight() {
        int contentH = 33;
        for (Setting<?> setting : visibleSettings()) {
            contentH += setting instanceof SectionSetting ? 28
                    : (setting.getValue() instanceof Number && !isBindSetting(setting) ? 42 : 34)
                    + (setting instanceof SectionSetting ? 0 : 8);
        }
        // Keep the full content height for scrolling calculations. The drawer
        // itself is capped by windowedSettingsRect(), but clamping here made
        // longer module settings unreachable (the last rows could never be
        // scrolled into view).
        return contentH;
    }

    private boolean windowedSettingsClick(int mx, int my, int button) {
        Rect drawer = windowedSettingsRect();
        if (drawer == null || !hit(mx, my, drawer.x, drawer.y, drawer.w, drawer.h)) {
            closeSettings();
            return true;
        }
        int x = drawer.x + 8;
        int w = drawer.w - 16;
        int y = drawer.y + 25 - Math.round(settingsScrollVisual);
        for (Setting<?> setting : visibleSettings()) {
            int rowH = setting instanceof SectionSetting ? 28
                    : setting.getValue() instanceof Number && !isBindSetting(setting) ? 42 : 34;
            if (hit(mx, my, x, y, w, rowH)) {
                handleSettingClick(setting, x, y, w, mx, button);
                return true;
            }
            y += rowH + (setting instanceof SectionSetting ? 0 : 8);
        }
        return true;
    }

    private void drawWindowedNotice(DrawContext ctx) {
        long now = System.currentTimeMillis();
        long lifetime = 2600L;
        windowedNotices.removeIf(entry -> now - entry.createdAt > lifetime);
        int width = 214;
        int rowH = 48;
        int gap = 6;
        for (int index = 0; index < windowedNotices.size(); index++) {
            WindowedNotice entry = windowedNotices.get(index);
            long age = now - entry.createdAt;
            float in = clamp01(age / 180f);
            float out = clamp01((lifetime - age) / 240f);
            float alpha = easeOutCubic(Math.min(in, out));
            int x = designWidth() - width - 18 + Math.round((1f - alpha) * 22f);
            int y = designHeight() - 18 - (index + 1) * rowH - index * gap;
            int state = entry.enabled ? 0xFF4DDA82 : 0xFFFF5D67;
            RenderUtil.drawRoundedRect(ctx, x, y, width, rowH, 8f,
                    withAlpha(0xFF141A24, Math.round(238f * alpha)), false);
            RenderUtil.drawOutline(ctx, x, y, width, rowH, 8f, 1f,
                    withAlpha(state, Math.round(110f * alpha)), false);
            RenderUtil.drawRoundedRect(ctx, x + 7, y + 7, 32, 32, 16f,
                    withAlpha(state, Math.round(55f * alpha)), false);
            ctx.getMatrices().pushMatrix();
            ctx.getMatrices().translate(x + 23, y + 23);
            ctx.getMatrices().scale(1.22f, 1.22f);
            ctx.drawItem(new ItemStack(Hud.getModuleIcon(entry.module)), -8, -8);
            ctx.getMatrices().popMatrix();
            ctx.drawDeferredElements();
            ZenyaFont.draw(ctx, textRenderer, trim(entry.module.getDisplayName(), width - 58),
                    x + 44, y + 8, withAlpha(TEXT, Math.round(255f * alpha)), false);
            ZenyaFont.draw(ctx, textRenderer, entry.enabled ? "Enabled" : "Disabled",
                    x + 44, y + 24, withAlpha(state, Math.round(255f * alpha)), false);
            float remaining = clamp01((lifetime - age) / (float) lifetime);
            RenderUtil.drawRoundedRect(ctx, x + 9, y + rowH - 5, width - 18, 2, 1f,
                    withAlpha(0xFF303846, Math.round(180f * alpha)), false);
            RenderUtil.drawRoundedRect(ctx, x + 9, y + rowH - 5,
                    Math.max(1, Math.round((width - 18) * remaining)), 2, 1f,
                    withAlpha(state, Math.round(255f * alpha)), false);
        }
    }

    private boolean windowedClick(int mx, int my, int button) {
        Category[] categories = Category.values();
        int gap = 8;
        int columnW = Math.min(220, Math.max(112, (designWidth() - 32 - gap * (categories.length - 1)) / categories.length));
        int groupW = columnW * categories.length + gap * (categories.length - 1);
        int startX = Math.max(10, (designWidth() - groupW) / 2);
        int maxAvailableHeight = Math.min(300, designHeight() - 34);
        int maxColumnH = 72;
        for (Category category : categories) {
            maxColumnH = Math.max(maxColumnH,
                    clamp(48 + windowedModules(category).size() * 22, 72, maxAvailableHeight));
        }
        int sharedTop = Math.max(16, (designHeight() - maxColumnH) / 2);
        for (int index = 0; index < categories.length; index++) {
            Category categoryEntry = categories[index];
            int x = startX + index * (columnW + gap);
            List<Module> modules = windowedModules(categoryEntry);
            int columnH = clamp(48 + modules.size() * 22, 72, maxAvailableHeight);
            int top = sharedTop;
            int bottom = top + columnH;
            if (!hit(mx, my, x, top, columnW, columnH)) continue;
            int rowY = top + 34 - windowedScrollByCategory.getOrDefault(categoryEntry, 0);
            for (int moduleIndex = 0; moduleIndex < modules.size(); moduleIndex++) {
                int currentY = rowY + moduleIndex * 22;
                if (!hit(mx, my, x + 4, currentY, columnW - 8, 20)) continue;
                Module module = modules.get(moduleIndex);
                if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                    settingsModule = module;
                    settingsProgress = 0f;
                    settingsScroll = 0;
                    settingsScrollVisual = 0f;
                } else {
                    module.toggle();
                    windowedNotices.removeIf(entry -> entry.module == module);
                    windowedNotices.add(0, new WindowedNotice(module, module.isEnabled(), System.currentTimeMillis()));
                    while (windowedNotices.size() > 4) windowedNotices.remove(windowedNotices.size() - 1);
                }
                return true;
            }
        }
        return true;
    }

    private void renderTowerGui(DrawContext ctx, int mx, int my) {
        Category[] categories = Category.values();
        int headerAccent = accent(0);

        Rect towerSearch = towerSearchRect();
        boolean searchHover = hit(mx, my, towerSearch.x, towerSearch.y, towerSearch.w, towerSearch.h);
        float searchTarget = searchFocused ? 1f : searchHover ? 0.45f : 0f;
        searchFocusProgress = approach(searchFocusProgress, searchTarget, 16f);
        float searchEnter = easeOutCubic(clamp01(openProgress * 1.15f));
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(0f, (1f - searchEnter) * 16f);
        drawGlassSurface(ctx, towerSearch.x, towerSearch.y, towerSearch.w, towerSearch.h,
                10f, headerAccent, 0.35f);
        if (searchFocusProgress > 0.01f) {
            RenderUtil.drawOutline(ctx, towerSearch.x - 1.5f, towerSearch.y - 1.5f,
                    towerSearch.w + 3, towerSearch.h + 3, 11.5f, 1.2f,
                    withAlpha(headerAccent, Math.round(110f * searchFocusProgress)), false);
        }
        drawAnimatedGlassBorder(ctx, towerSearch.x, towerSearch.y, towerSearch.w, towerSearch.h,
                10f, blend(BORDER, headerAccent, searchFocusProgress * 0.7f), 0.35f);
        FrostIcons.draw(ctx, "search", towerSearch.x + 11, towerSearch.y + 10, 10f,
                blend(withAlpha(MUTED, 200), withAlpha(headerAccent, 255), searchFocusProgress));
        String towerSearchText = search.isEmpty() ? "Search all modules" : search
                + (searchFocused && (System.currentTimeMillis() / 500) % 2 == 0 ? "_" : "");
        ZenyaFont.draw(ctx, textRenderer, trim(towerSearchText, towerSearch.w - 40),
                towerSearch.x + 26, towerSearch.y + 11,
                search.isEmpty() ? blend(MUTED, TEXT, searchFocusProgress * 0.5f) : TEXT, false);
        ctx.getMatrices().popMatrix();

        for (int i = 0; i < categories.length; i++) {
            Category towerCategory = categories[i];
            Rect tower = towerRect(i);
            float rawEnter = clamp01((openProgress - i * 0.05f) / Math.max(0.6f, 1f - i * 0.05f));
            float enter = easeOutCubic(rawEnter);
            float fade = easeOutCubic(rawEnter);
            boolean towerHover = hit(mx, my, tower.x, tower.y, tower.w, tower.h);
            float hoverT = approach(towerHoverProgress.getOrDefault(towerCategory, 0f),
                    towerHover ? 1f : 0f, 12f);
            towerHoverProgress.put(towerCategory, hoverT);
            float centerX = tower.x + tower.w / 2f;
            float centerY = tower.y + tower.h / 2f;
            float scale = 0.94f + 0.06f * enter;
            ctx.getMatrices().pushMatrix();
            // Each tower rises, settles with a tiny overshoot and lifts slightly on hover.
            ctx.getMatrices().translate(centerX, centerY + (1f - enter) * 22f - hoverT * 1.5f);
            ctx.getMatrices().scale(scale, scale);
            ctx.getMatrices().translate(-centerX, -centerY);

            int towerAccent = accent(i);
            if (hoverT > 0.01f) {
                RenderUtil.drawRoundedRect(ctx, tower.x - 3, tower.y - 3, tower.w + 6, tower.h + 6, 17f,
                        withAlpha(towerAccent, Math.round(16f * hoverT)), false);
            }
            drawGlassSurface(ctx, tower.x, tower.y, tower.w, tower.h, 14f, towerAccent, i * 0.14f);
            // Accent wash behind the header so the category reads as a distinct block.
            RenderUtil.drawRoundedRect(ctx, tower.x + 1, tower.y + 1, tower.w - 2, 52, 13f, 13f, 0f, 0f, false,
                    verticalGradient(withAlpha(towerAccent, 32), withAlpha(towerAccent, 0)));
            drawAnimatedGlassBorder(ctx, tower.x, tower.y, tower.w, tower.h, 14f,
                    blend(BORDER, towerAccent, hoverT * 0.6f), i * 0.14f);
            RenderUtil.drawRoundedRect(ctx, tower.x + 12, tower.y + 12, 28, 28, 8f, false,
                    verticalGradient(withAlpha(towerAccent, 56), withAlpha(towerAccent, 22)));
            RenderUtil.drawOutline(ctx, tower.x + 12, tower.y + 12, 28, 28, 8f, 0.8f,
                    withAlpha(towerAccent, 96), false);
            CategoryIconRenderer.draw(ctx, tower.x + 19, tower.y + 19, 14,
                    towerCategory, withAlpha(towerAccent, 255));
            ZenyaFont.drawHeading(ctx, textRenderer, towerCategory.getName(),
                    tower.x + 48, tower.y + 20, withAlpha(TEXT, Math.max(8, Math.round(255f * fade))));
            java.util.List<Module> modules = towerModules(towerCategory);
            String moduleCount = Integer.toString(modules.size());
            int countW = Math.max(18, ZenyaFont.width(textRenderer, moduleCount) + 10);
            RenderUtil.drawRoundedRect(ctx, tower.x + tower.w - countW - 13, tower.y + 17,
                    countW, 18, 9f, withAlpha(towerAccent, 30), false);
            RenderUtil.drawOutline(ctx, tower.x + tower.w - countW - 13, tower.y + 17,
                    countW, 18, 9f, 0.8f, withAlpha(towerAccent, 80), false);
            ZenyaFont.draw(ctx, textRenderer, moduleCount,
                    tower.x + tower.w - countW - 8, tower.y + 22, withAlpha(TEXT, 200), false);
            int listTop = tower.y + 55;
            int listBottom = tower.y + tower.h - 10;
            int rowH = 32;
            int step = 38;
            int contentHeight = modules.isEmpty() ? 0 : modules.size() * step - (step - rowH);
            int maxScroll = Math.max(0, contentHeight - (listBottom - listTop));
            int targetScroll = clamp(towerScroll.getOrDefault(towerCategory, 0), 0, maxScroll);
            towerScroll.put(towerCategory, targetScroll);
            float visualScroll = towerScrollVisual.getOrDefault(towerCategory, (float) targetScroll);
            visualScroll = approach(visualScroll, targetScroll, 17f);
            if (Math.abs(targetScroll - visualScroll) < 0.05f) visualScroll = targetScroll;
            towerScrollVisual.put(towerCategory, visualScroll);

            ctx.drawDeferredElements();
            enableContentScissor(ctx, tower.x + 4, listTop, tower.x + tower.w - 4, listBottom);
            ctx.getMatrices().pushMatrix();
            ctx.getMatrices().translate(0f, Math.round(visualScroll) - visualScroll);
            for (int moduleIndex = 0; moduleIndex < modules.size(); moduleIndex++) {
                int rowY = listTop + moduleIndex * step - Math.round(visualScroll);
                // Text and custom rounded geometry render in different GPU
                // coordinate spaces. Only draw complete rows instead of using a
                // shared scissor, which clipped cards horizontally at GUI scales.
                float clipFade = edgeFade(rowY, rowH, listTop, listBottom, 8f);
                if (clipFade <= 0.01f) continue;
                float rowEnter = easeOutCubic(clamp01(rawEnter * 1.3f - moduleIndex * 0.04f)) * clipFade;
                drawTowerModule(ctx, modules.get(moduleIndex), tower.x + 10, rowY,
                        tower.w - 20, rowH, mx, my, towerAccent, rowEnter);
            }
            ctx.getMatrices().popMatrix();
            ctx.drawDeferredElements();
            ctx.disableScissor();

            if (maxScroll > 0) {
                boolean scrolling = Math.abs(targetScroll - visualScroll) > 0.5f;
                float barAlpha = 0.35f + 0.65f * Math.max(hoverT, scrolling ? 1f : 0f);
                float trackH = listBottom - listTop;
                float thumbH = Math.max(24f, trackH * trackH / Math.max(trackH, contentHeight));
                float progress = visualScroll / Math.max(1f, maxScroll);
                float trackX = tower.x + tower.w - 6;
                RenderUtil.drawRoundedRect(ctx, trackX, listTop, 2.5f, trackH, 1.25f,
                        withAlpha(BORDER, Math.round(40f * barAlpha)), false);
                RenderUtil.drawRoundedRect(ctx, trackX, listTop + (trackH - thumbH) * progress, 2.5f, thumbH, 1.25f, false,
                        verticalGradient(withAlpha(towerAccent, Math.round(210f * barAlpha)),
                                withAlpha(blend(towerAccent, BORDER, 0.45f), Math.round(170f * barAlpha))));
            }
            ctx.getMatrices().popMatrix();
        }
        drawRipples(ctx);
    }

    /**
     * Dense, anchored alternative to the animated glass tower layout.  It is
     * intentionally opaque and still: the accent is reserved for category
     * rails, enabled modules and controls while the rest stays near-black.
     */
    private void renderCompactTowerGui(DrawContext ctx, int mx, int my) {
        Rect searchRect = compactSearchRect();
        int searchAccent = accent(0);
        boolean searchHover = hit(mx, my, searchRect.x, searchRect.y, searchRect.w, searchRect.h);
        RenderUtil.drawRoundedRect(ctx, searchRect.x, searchRect.y, searchRect.w, searchRect.h,
                7f, COMPACT_PANEL, false);
        RenderUtil.drawOutline(ctx, searchRect.x, searchRect.y, searchRect.w, searchRect.h,
                7f, 0.8f, withAlpha(searchFocused || searchHover ? searchAccent : BORDER,
                        searchFocused ? 210 : 120), false);
        FrostIcons.draw(ctx, "search", searchRect.x + 9, searchRect.y + 8, 9f,
                searchFocused ? searchAccent : MUTED);
        String searchText = search.isEmpty() ? "Search modules" : search;
        ZenyaFont.draw(ctx, textRenderer, trim(searchText, searchRect.w - 34),
                searchRect.x + 24, searchRect.y + 8, search.isEmpty() ? MUTED : TEXT, false);

        List<Category> categories = compactTowerCategories();
        for (int i = 0; i < categories.size(); i++) {
            Category entry = categories.get(i);
            Rect tower = compactTowerRect(i, entry);
            int colour = accent(i);
            RenderUtil.drawRoundedRect(ctx, tower.x, tower.y, tower.w, tower.h,
                    10f, COMPACT_BG, false);
            RenderUtil.drawOutline(ctx, tower.x, tower.y, tower.w, tower.h,
                    10f, .8f, withAlpha(blend(COMPACT_BORDER, colour, .30f), 220), false);
            RenderUtil.drawRoundedRect(ctx, tower.x + 1, tower.y + 9, 3, tower.h - 18,
                    1.5f, withAlpha(colour, 225), false);
            RenderUtil.drawRoundedRect(ctx, tower.x + 5, tower.y + 2, tower.w - 7, 33,
                    8f, 8f, 2f, 2f, false, COMPACT_PANEL);
            CategoryIconRenderer.draw(ctx, tower.x + 11, tower.y + 10, 13,
                    entry, colour);
            ZenyaFont.drawHeading(ctx, textRenderer, entry.getName(),
                    tower.x + 31, tower.y + 11, TEXT);

            List<Module> modules = towerModules(entry);
            String count = Integer.toString(modules.size());
            ZenyaFont.drawDetail(ctx, textRenderer, count,
                    tower.x + tower.w - ZenyaFont.detailWidth(textRenderer, count) - 9,
                    tower.y + 12, withAlpha(colour, 210));

            int listTop = tower.y + 38;
            int listBottom = tower.y + tower.h - 7;
            int step = 27;
            int maxScroll = Math.max(0, modules.size() * step - (listBottom - listTop));
            int scroll = clamp(towerScroll.getOrDefault(entry, 0), 0, maxScroll);
            towerScroll.put(entry, scroll);
            towerScrollVisual.put(entry, (float) scroll);

            ctx.drawDeferredElements();
            enableContentScissor(ctx, tower.x + 4, listTop, tower.x + tower.w - 4, listBottom);
            for (int moduleIndex = 0; moduleIndex < modules.size(); moduleIndex++) {
                Module module = modules.get(moduleIndex);
                int rowY = listTop + moduleIndex * step - scroll;
                if (rowY + 24 <= listTop || rowY >= listBottom) continue;
                boolean hover = hit(mx, my, tower.x + 7, rowY, tower.w - 14, 24);
                int row = module.isEnabled() ? withAlpha(colour, 42)
                        : hover ? COMPACT_ROW_HOVER : COMPACT_ROW;
                RenderUtil.drawRoundedRect(ctx, tower.x + 7, rowY, tower.w - 14, 24,
                        5f, row, false);
                if (module.isEnabled()) RenderUtil.drawRoundedRect(ctx, tower.x + 7, rowY + 5,
                        2, 12, 1f, colour, false);
                ZenyaFont.drawDetail(ctx, textRenderer,
                        trim(module.getDisplayName(), tower.w - 52), tower.x + 14, rowY + 8,
                        module.isEnabled() ? colour : hover ? TEXT : 0xFFD0D7E1);
                int tx = tower.x + tower.w - 31;
                RenderUtil.drawRoundedRect(ctx, tx, rowY + 7, 18, 10, 5f,
                        module.isEnabled() ? withAlpha(colour, 230) : 0xFF26303C, false);
                RenderUtil.drawRoundedRect(ctx, tx + (module.isEnabled() ? 10 : 2), rowY + 9,
                        6, 6, 3f, module.isEnabled() ? 0xFFFFFFFF : 0xFF8795A5, false);
            }
            ctx.drawDeferredElements();
            ctx.disableScissor();
            if (maxScroll > 0) {
                float viewport = listBottom - listTop;
                float content = modules.size() * (float) step;
                float thumbH = Math.max(28f, viewport * viewport / content);
                float progress = scroll / (float) maxScroll;
                float trackX = tower.x + tower.w - 5;
                RenderUtil.drawRoundedRect(ctx, trackX, listTop + 2, 2, viewport - 4,
                        1f, 0xFF1D1D1D, false);
                RenderUtil.drawRoundedRect(ctx, trackX, listTop + 2 + (viewport - 4 - thumbH) * progress,
                        2, thumbH, 1f, withAlpha(colour, 230), false);
            }
        }
    }

    private Rect compactSearchRect() {
        return new Rect(12, 12, 236, 28);
    }

    private List<Category> compactTowerCategories() {
        List<Category> categories = new ArrayList<>(Arrays.asList(Category.values()));
        categories.sort(Comparator
                .comparingInt((Category value) -> ModuleManager.INSTANCE.getModulesInCategory(value).size())
                .reversed().thenComparingInt(Enum::ordinal));
        return categories;
    }

    private Rect compactTowerRect(int index, Category category) {
        int count = Category.values().length;
        int gap = 8;
        int available = Math.max(1, designWidth() - 24 - gap * (count - 1));
        int width = clamp(available / Math.max(1, count), 122, 164);
        int visibleRows = towerModules(category).size();
        int wantedHeight = 45 + visibleRows * 27;
        int maxHeight = Math.max(45, Math.min(560, designHeight() - 72));
        int height = clamp(wantedHeight, 45, maxHeight);
        return new Rect(12 + index * (width + gap), 48, width, height);
    }

    private boolean compactTowerClick(int mx, int my, int button) {
        Rect searchRect = compactSearchRect();
        if (hit(mx, my, searchRect.x, searchRect.y, searchRect.w, searchRect.h)) {
            searchFocused = true;
            if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) search = "";
            towerScroll.clear();
            towerScrollVisual.clear();
            return true;
        }
        searchFocused = false;
        List<Category> categories = compactTowerCategories();
        for (int i = 0; i < categories.size(); i++) {
            Category entry = categories.get(i);
            Rect tower = compactTowerRect(i, entry);
            int listTop = tower.y + 38;
            int listBottom = tower.y + tower.h - 7;
            if (!hit(mx, my, tower.x + 7, listTop, tower.w - 14, listBottom - listTop)) continue;
            List<Module> modules = towerModules(entry);
            int scroll = towerScroll.getOrDefault(entry, 0);
            for (int moduleIndex = 0; moduleIndex < modules.size(); moduleIndex++) {
                int rowY = listTop + moduleIndex * 27 - scroll;
                if (rowY + 24 <= listTop || rowY >= listBottom
                        || !hit(mx, my, tower.x + 7, rowY, tower.w - 14, 24)) continue;
                Module module = modules.get(moduleIndex);
                if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                    settingsModule = module;
                    settingsProgress = 1f;
                    settingsScroll = 0;
                    settingsScrollVisual = 0f;
                } else if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                    module.toggle();
                }
                return true;
            }
            return true;
        }
        return true;
    }

    private void drawTowerModule(DrawContext ctx, Module module, int x, int y, int w, int h,
                                 int mx, int my, int towerAccent, float rowEnter) {
        boolean hover = hit(mx, my, x, y, w, h) && rowEnter > 0.01f;
        if (hover && hoverSoundModule != module) {
            hoverSoundModule = module;
            com.zenya.sound.SoundManager.playModuleHover();
        } else if (!hover && hoverSoundModule == module) {
            hoverSoundModule = null;
        }
        float hoverAnim = approach(hoverProgress.computeIfAbsent(module, ignored -> 0f), hover ? 1f : 0f, 20f);
        hoverProgress.put(module, hoverAnim);
        float toggle = approach(toggleProgress.computeIfAbsent(module, ignored -> module.isEnabled() ? 1f : 0f),
                module.isEnabled() ? 1f : 0f, 22f);
        toggleProgress.put(module, toggle);
        float eased = easeOutCubic(toggle);

        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(0f, (1f - rowEnter) * 6f);
        float press = pressAmount(module);
        if (press > 0.001f) {
            float centerX = x + w / 2f;
            float centerY = y + h / 2f;
            float pressScale = 1f - press * 0.03f;
            ctx.getMatrices().translate(centerX, centerY);
            ctx.getMatrices().scale(pressScale, pressScale);
            ctx.getMatrices().translate(-centerX, -centerY);
        }
        // Idle rows stay clear; surface, edge and rail appear for hover/active feedback.
        if (hoverAnim > 0.02f || eased > 0.02f) {
            int surface = blend(withAlpha(themeSurfaceHoverColor(), Math.round(64f * hoverAnim)),
                    withAlpha(towerAccent, Math.round(58f * eased)), eased * 0.4f);
            RenderUtil.drawRoundedRect(ctx, x, y, w, h, 8f, false,
                    verticalGradient(multiplyAlpha(blend(surface, 0xFFFFFFFF, 0.06f), rowEnter),
                            multiplyAlpha(blend(surface, 0xFF000000, 0.08f), rowEnter)));
            int edge = blend(BORDER, towerAccent, Math.max(hoverAnim * 0.5f, eased * 0.4f));
            RenderUtil.drawOutline(ctx, x, y, w, h, 8f, 0.8f,
                    multiplyAlpha(withAlpha(edge, 70 + Math.round(60f * Math.max(hoverAnim, eased))), rowEnter), false);
            if (eased > 0.02f) {
                RenderUtil.drawRoundedRect(ctx, x, y + 8, 2.5f, h - 16, 1.25f,
                        multiplyAlpha(withAlpha(towerAccent, Math.round(230f * eased)), rowEnter), false);
            }
        }
        int moduleText = module.isEnabled()
                ? towerAccent
                : blend(0xFFD5DCE5, TEXT, hoverAnim * 0.6f);
        if (rowEnter > 0.03f) {
            ZenyaFont.draw(ctx, textRenderer, module.getDisplayName(),
                    x + 10, y + 11, multiplyAlpha(moduleText, rowEnter), false);
        }
        drawToggleSwitch(ctx, x + w - 34, y + 10, 24, 12, toggle, towerAccent, rowEnter);
        ctx.getMatrices().popMatrix();
    }

    private Rect towerRect(int index) {
        int count = Category.values().length;
        int gap = 6;
        int available = Math.max(1, designWidth() - 16);
        int maxWidthThatFits = Math.max(120, (available - gap * (count - 1)) / count);
        // Keep towers readable while ensuring every category remains inside
        // the viewport at higher GUI scales.
        int towerW = Math.min(250, Math.max(120, Math.min(towerDesiredWidth(), maxWidthThatFits)));
        Category towerCategory = Category.values()[index];
        int moduleCount = towerModules(towerCategory).size();
        int contentHeight = moduleCount == 0 ? 0 : moduleCount * 38 - 6;
        // Reserve a real footer lane for the global search box. Previously the
        // tallest tower could overlap it or extend below the visible screen.
        int maxTowerH = Math.max(150, Math.min(380, designHeight() - 150));
        int towerH = clamp(65 + contentHeight, 105, maxTowerH);
        int totalW = towerW * count + gap * (count - 1);
        int startX = Math.max(8, (designWidth() - totalW) / 2);
        int startY = (designHeight() - maxTowerH) / 2 + 10;
        return new Rect(startX + index * (towerW + gap), startY, towerW, towerH);
    }

    private int towerDesiredWidth() {
        int desired = 132;
        for (Category towerCategory : Category.values()) {
            desired = Math.max(desired, ZenyaFont.width(textRenderer, towerCategory.getName()) + 56);
            for (Module module : towerModules(towerCategory)) {
                desired = Math.max(desired, ZenyaFont.emphasisWidth(textRenderer, module.getDisplayName()) + 62);
            }
        }
        return desired;
    }

    private Rect towerSearchRect() {
        int searchW = 220;
        return new Rect((designWidth() - searchW) / 2, designHeight() - 88, searchW, 30);
    }

    private boolean towerClick(int mx, int my, int button) {
        Rect towerSearch = towerSearchRect();
        if (hit(mx, my, towerSearch.x, towerSearch.y, towerSearch.w, towerSearch.h)) {
            searchFocused = true;
            if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) search = "";
            towerScroll.clear();
            towerScrollVisual.clear();
            return true;
        }
        searchFocused = false;
        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            Category towerCategory = categories[i];
            Rect tower = towerRect(i);
            int listTop = tower.y + 55;
            int listBottom = tower.y + tower.h - 10;
            if (!hit(mx, my, tower.x + 10, listTop, tower.w - 20, listBottom - listTop)) continue;

            java.util.List<Module> modules = towerModules(towerCategory);
            int scroll = Math.round(towerScrollVisual.getOrDefault(towerCategory, 0f));
            for (int moduleIndex = 0; moduleIndex < modules.size(); moduleIndex++) {
                int rowY = listTop + moduleIndex * 38 - scroll;
                // Match the render threshold so a row you can clearly see is clickable.
                if (edgeFade(rowY, 32, listTop, listBottom, 8f) <= 0.01f
                        || !hit(mx, my, tower.x + 10, rowY, tower.w - 20, 32)) continue;
                Module module = modules.get(moduleIndex);
                if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                    settingsModule = module;
                    settingsProgress = 0f;
                    settingsScroll = 0;
                    settingsScrollVisual = 0f;
                    searchFocused = false;
                } else if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                    module.toggle();
                    pressedAt.put(module, System.nanoTime());
                    spawnRipple(mx, my, accent(i));
                }
                return true;
            }
            return true;
        }
        return true;
    }

    private void drawModuleCard(DrawContext ctx, Module module, int x, int y, int w, int mx, int my, int index) {
        drawModuleCard(ctx, module, x, y, w, mx, my, index, 1f);
    }

    private void drawModuleCard(DrawContext ctx, Module module, int x, int y, int w, int mx, int my,
                                int index, float clipFade) {
        boolean hover = hit(mx, my, x, y, w, CARD_H) && clipFade > 0.01f;
        if (hover && hoverSoundModule != module) {
            hoverSoundModule = module;
            com.zenya.sound.SoundManager.playModuleHover();
        } else if (!hover && hoverSoundModule == module) hoverSoundModule = null;
        float hoverAnim = approach(hoverProgress.computeIfAbsent(module, ignored -> 0f), hover ? 1f : 0f, 20f);
        hoverProgress.put(module, hoverAnim);
        int accent = accent(index);
        float cardEnter = clamp01(categoryProgress * 1.45f - index * 0.035f);
        float easedCard = easeOutCubic(cardEnter) * clamp01(clipFade);
        ctx.getMatrices().pushMatrix();
        // Fractional offsets keep the entrance smooth instead of stepping whole pixels.
        ctx.getMatrices().translate((1f - easedCard) * 14f, (1f - easedCard) * 4f);
        ctx.getMatrices().translate(0f, -hoverAnim * 0.65f);
        float press = pressAmount(module);
        if (press > 0.001f) {
            float centerX = x + w / 2f;
            float centerY = y + CARD_H / 2f;
            float pressScale = 1f - press * 0.028f;
            ctx.getMatrices().translate(centerX, centerY);
            ctx.getMatrices().scale(pressScale, pressScale);
            ctx.getMatrices().translate(-centerX, -centerY);
        }
        float toggle = approach(toggleProgress.computeIfAbsent(module, ignored -> module.isEnabled() ? 1f : 0f),
                module.isEnabled() ? 1f : 0f, 22f);
        toggleProgress.put(module, toggle);
        float easedToggle = easeOutCubic(toggle);
        float activePulse = 0.72f + 0.28f * glowWave(index * 0.17f);
        int rowSurface = blend(blend(themeSurfaceColor(), themeSurfaceHoverColor(), hoverAnim),
                withAlpha(accent, 112), easedToggle * 0.42f);
        int surfaceTop = blend(rowSurface, 0xFFFFFFFF, 0.05f + hoverAnim * 0.03f);
        int surfaceBottom = blend(rowSurface, 0xFF000000, 0.08f);
        if (easedToggle > 0.02f) {
            RenderUtil.drawRoundedRect(ctx, x - 2, y - 2, w + 4, CARD_H + 4, 11f,
                    multiplyAlpha(withAlpha(accent, Math.round(24f * easedToggle * activePulse)), easedCard), false);
        }
        RenderUtil.drawRoundedRect(ctx, x, y, w, CARD_H, 9f, false,
                verticalGradient(multiplyAlpha(surfaceTop, easedCard), multiplyAlpha(surfaceBottom, easedCard)));
        int borderColor = blend(BORDER, accent, Math.max(hoverAnim * 0.55f, easedToggle * 0.35f));
        RenderUtil.drawOutline(ctx, x, y, w, CARD_H, 9f, 0.85f,
                multiplyAlpha(withAlpha(borderColor, 110 + Math.round(60f * hoverAnim)), easedCard), false);
        if (easedToggle > 0.02f) {
            RenderUtil.drawRoundedRect(ctx, x, y + 10, 2.5f, CARD_H - 20, 1.25f,
                    multiplyAlpha(withAlpha(accent, Math.round(230f * easedToggle)), easedCard), false);
        }
        if (easedCard > 0.03f) {
            ZenyaFont.drawEmphasis(ctx, textRenderer, trim(module.getDisplayName(), w - 96), x + 12, y + 17,
                    multiplyAlpha(module.isEnabled() ? accent : blend(0xFFD5DCE5, TEXT, hoverAnim * 0.5f), easedCard), false);
        }
        int keyX = x + w - 76;
        int keyY = y + 9;
        boolean keyHover = hit(mx, my, keyX, keyY, 26, 24);
        int keySurface = keyHover ? themeSurfaceHoverColor() : themeSurfaceColor();
        RenderUtil.drawRoundedRect(ctx, keyX, keyY, 26, 24, 7f, false,
                verticalGradient(multiplyAlpha(blend(keySurface, 0xFFFFFFFF, 0.05f), easedCard),
                        multiplyAlpha(blend(keySurface, 0xFF000000, 0.10f), easedCard)));
        RenderUtil.drawOutline(ctx, keyX, keyY, 26, 24, 7f, keyHover ? 1f : 0.75f,
                multiplyAlpha(withAlpha(keyHover ? accent : BORDER, keyHover ? 155 : 80), easedCard), false);
        String bindLabel = module.getBind() == 0 ? "?" : getKeyDisplayNameStatic(module.getBind());
        if (easedCard > 0.03f) {
            ZenyaFont.drawCentered(ctx, textRenderer, trim(bindLabel, 18), keyX + 13, keyY + 8,
                    multiplyAlpha(keyHover ? TEXT : 0xFFB8C3CE, easedCard), false);
        }
        drawToggleSwitch(ctx, x + w - 44, y + 13, 34, 16, toggle, accent, easedCard);
        ctx.getMatrices().popMatrix();
    }

    private void renderSettings(DrawContext ctx, int mx, int my) {
        if (settingsModule instanceof ConfigManager) {
            renderConfigManager(ctx, mx, my);
            return;
        }
        Rect panel = settingsPanel();
        float easedSettings = easeOutCubic(settingsProgress);
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(0f, (1f - easedSettings) * 10f);
        int accent = accent(0);
        if (compactSettingsLayout()) {
            RenderUtil.drawRoundedRect(ctx, panel.x, panel.y, panel.w, panel.h, 12f, COMPACT_BG, false);
            RenderUtil.drawOutline(ctx, panel.x, panel.y, panel.w, panel.h, 12f, .85f,
                    withAlpha(blend(COMPACT_BORDER, accent, .24f), 230), false);
        } else {
            drawGlassSurface(ctx, panel.x, panel.y, panel.w, panel.h, 16f, accent, 0.2f);
            drawAnimatedGlassBorder(ctx, panel.x, panel.y, panel.w, panel.h, 16f, accent, 0.2f);
        }
        if (compactSettingsLayout()) {
            RenderUtil.drawRoundedRect(ctx, panel.x + 20, panel.y + 16, 2.5f, 14, 1.25f,
                    withAlpha(accent, 230), false);
            ZenyaFont.drawHeading(ctx, textRenderer, trim(settingsModule.getDisplayName(), panel.w - 92),
                    panel.x + 30, panel.y + 13, TEXT);
            int compactCloseX = panel.x + panel.w - 46;
            boolean compactCloseHover = hit(mx, my, compactCloseX, panel.y + 10, 28, 26);
            RenderUtil.drawRoundedRect(ctx, compactCloseX, panel.y + 10, 28, 26, 7f,
                    compactCloseHover ? COMPACT_ROW_HOVER : COMPACT_ROW, false);
            ZenyaFont.drawCentered(ctx, textRenderer, "\u00D7", compactCloseX + 14, panel.y + 17,
                    compactCloseHover ? TEXT : MUTED, true);
            RenderUtil.drawRoundedRect(ctx, panel.x + 14, panel.y + 40, panel.w - 28, 1, .5f,
                    withAlpha(accent, 90), false);
        } else {
        drawInsetGlass(ctx, panel.x + 18, panel.y + 14, 42, 42, 12f, withAlpha(accent, 130));
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(panel.x + 31, panel.y + 27);
        ctx.drawItem(new ItemStack(Hud.getModuleIcon(settingsModule)), 0, 0);
        ctx.drawDeferredElements();
        ctx.getMatrices().popMatrix();
        ZenyaFont.drawHeading(ctx, textRenderer, trim(settingsModule.getDisplayName(), panel.w - 148), panel.x + 72, panel.y + 17, TEXT);
        ZenyaFont.drawDetail(ctx, textRenderer, "MODULE CONFIGURATION", panel.x + 72, panel.y + 40,
                0xFFDCE4ED, true);
        int closeX = panel.x + panel.w - 50;
        RenderUtil.drawRoundedRect(ctx, closeX, panel.y + 18, 32, 28, 8f, hit(mx, my, closeX, panel.y + 18, 32, 28) ? themeSurfaceHoverColor() : themeSurfaceColor(), false);
        ZenyaFont.drawCentered(ctx, textRenderer, "×", closeX + 16, panel.y + 27, TEXT, true);
        }
        int contentX = panel.x + 20;
        int contentY = panel.y + (compactSettingsLayout() ? 48 : 76);
        int contentW = panel.w - 40;
        int contentBottom = panel.y + panel.h - 18;
        int total = settingsContentHeight(contentW);
        settingsScroll = clamp(settingsScroll, 0, Math.max(0, total - (contentBottom - contentY)));
        settingsScrollVisual += (settingsScroll - settingsScrollVisual)
                * (1f - (float) Math.exp(-17f * frameDelta));
        if (Math.abs(settingsScroll - settingsScrollVisual) < 0.05f) settingsScrollVisual = settingsScroll;
        int y = contentY - Math.round(settingsScrollVisual);
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(0f, Math.round(settingsScrollVisual) - settingsScrollVisual);
        if (fullyVisible(y, 34, contentY, contentBottom)) {
            drawBindRow(ctx, "Toggle key", bindTarget == settingsModule ? "Press a key" : getKeyDisplayNameStatic(settingsModule.getBind()), contentX, y, contentW, mx, my);
        }
        y += 42;
        if (settingsModule instanceof ActivatableModule activatable) {
            if (fullyVisible(y, 34, contentY, contentBottom)) {
                drawBindRow(ctx, "Activation key", activationTarget == activatable ? "Press a key" : getKeyDisplayNameStatic(activatable.getActivationKey()), contentX, y, contentW, mx, my);
            }
            y += 42;
        }
        for (Setting<?> setting : visibleSettings()) {
            int h = moduleSettingHeight(setting, contentW);
            if (fullyVisible(y, h, contentY, contentBottom)) drawSetting(ctx, setting, contentX, y, contentW, mx, my);
            y += h + (setting instanceof SectionSetting ? 0 : settingRowGap());
        }
        ctx.getMatrices().popMatrix();

        if (total > contentBottom - contentY) {
            float trackH = contentBottom - contentY;
            float thumbH = Math.max(28, trackH * trackH / total);
            float py = settingsScrollVisual / (float) Math.max(1, total - (contentBottom - contentY));
            RenderUtil.drawRoundedRect(ctx, panel.x + panel.w - 7, contentY + (trackH - thumbH) * py, 2, thumbH, 1f, withAlpha(accent, 190), false);
        }
        ctx.getMatrices().popMatrix();
    }

    private int drawBindRow(DrawContext ctx, String name, String value, int x, int y, int w, int mx, int my) {
        boolean hover = hit(mx, my, x, y, w, 34);
        RenderUtil.drawRoundedRect(ctx, x, y, w, 34, 8f,
                compactSettingsLayout() ? (hover ? COMPACT_ROW_HOVER : COMPACT_ROW)
                        : (hover ? themeSurfaceHoverColor() : themeSurfaceColor()), false);
        if (compactSettingsLayout()) RenderUtil.drawOutline(ctx, x, y, w, 34, 8f, .75f,
                hover ? withAlpha(accent(0), 145) : COMPACT_BORDER, false);
        else drawAnimatedGlassBorder(ctx, x, y, w, 34, 8f, hover ? accent(0) : BORDER, y * 0.013f);
        ZenyaFont.draw(ctx, textRenderer, name, x + 12, y + 13, TEXT, true);
        drawValueChip(ctx, value, x + w - 12, y + 7, accent(0));
        return y + 42;
    }

    private final Map<Setting<?>, Map<String, Float>> compactAnimations = new java.util.IdentityHashMap<>();

    private float compactAnimation(Setting<?> setting, String key, boolean active) {
        Map<String, Float> values = compactAnimations.computeIfAbsent(setting, unused -> new HashMap<>());
        float next = approach(values.getOrDefault(key, active ? 1f : 0f), active ? 1f : 0f, 15f);
        values.put(key, next);
        return next;
    }

    private record ModeChip(String value, Rect rect) {}

    private List<ModeChip> modeChips(ModeSetting mode, int x, int y, int w) {
        List<ModeChip> result = new ArrayList<>();
        int cx = x + 8, cy = y + 24;
        for (String value : mode.getModes()) {
            int cw = Math.min(w - 16, ZenyaFont.detailWidth(textRenderer, value) + 20);
            if (cx + cw > x + w - 8 && cx > x + 8) { cx = x + 8; cy += 23; }
            result.add(new ModeChip(value, new Rect(cx, cy, cw, 19)));
            cx += cw + 4;
        }
        return result;
    }

    /** Vertical space between two setting rows. */
    private int settingRowGap() {
        return compactSettingsLayout() ? 5 : 8;
    }

    private boolean compactSettingsLayout() {
        return GuiSettings.compactModuleSettings() || ZenyaPlus.compactTowerGuiEnabled();
    }

    private int moduleSettingHeight(Setting<?> setting, int w) {
        if (setting instanceof SectionSetting) return compactSettingsLayout() ? 24 : 28;
        boolean slider = setting.getValue() instanceof Number && !isBindSetting(setting);
        if (compactSettingsLayout()) {
            if (setting instanceof ModeSetting mode) return modeChips(mode, 0, 0, w).getLast().rect.y + 25;
            return slider ? 38 : 30;
        }
        return slider ? 42 : 34;
    }

    private int drawSetting(DrawContext ctx, Setting<?> setting, int x, int y, int w, int mx, int my) {
        if (compactSettingsLayout() && setting instanceof ModeSetting mode) {
            int h = moduleSettingHeight(setting, w);
            int accent = accent(0);
            drawCompactRow(ctx, x, y, w, h, hit(mx, my, x, y, w, h));
            ZenyaFont.drawDetail(ctx, textRenderer,
                    trim(setting.getDisplayName().toUpperCase(Locale.ROOT), w - 20), x + 10, y + 7,
                    0xFFA9B8C9, true);
            for (ModeChip chip : modeChips(mode, x, y, w)) {
                Rect r = chip.rect;
                boolean selected = mode.is(chip.value);
                boolean hover = hit(mx, my, r.x, r.y, r.w, r.h);
                float pick = compactAnimation(mode, chip.value, selected);
                float warm = compactAnimation(mode, chip.value + "#h", hover && !selected);
                // A selected chip fills with the accent; hover only warms it, so
                // the current mode is never ambiguous.
                RenderUtil.drawRoundedRect(ctx, r.x, r.y, r.w, r.h, 5f,
                        blend(withAlpha(themeSurfaceHoverColor(), Math.round(70 + 90 * warm)),
                                withAlpha(accent, 205), pick), false);
                RenderUtil.drawOutline(ctx, r.x, r.y, r.w, r.h, 5f, 0.8f,
                        withAlpha(accent, Math.round(60 + 150 * Math.max(pick, warm))), false);
                ZenyaFont.drawDetail(ctx, textRenderer, chip.value,
                        r.x + (r.w - ZenyaFont.detailWidth(textRenderer, chip.value)) / 2, r.y + 6,
                        blend(0xFFC3CEDB, TEXT, Math.max(pick, warm)), false);
            }
            return y + h + settingRowGap();
        }
        if (compactSettingsLayout() && setting.getValue() instanceof Boolean enabled) {
            int h = moduleSettingHeight(setting, w);
            drawCompactRow(ctx, x, y, w, h, hit(mx, my, x, y, w, h));
            ZenyaFont.draw(ctx, textRenderer, trim(setting.getDisplayName(), w - 56), x + 10, y + 11,
                    enabled ? TEXT : 0xFFA9B8C9, false);
            drawToggleSwitch(ctx, x + w - 40, y + 9, 30, 14,
                    compactAnimation(setting, "toggle", enabled), accent(0), 1f);
            return y + h + settingRowGap();
        }
        if (setting instanceof SectionSetting) {
            String section = setting.getDisplayName().toUpperCase(Locale.ROOT);
            RenderUtil.drawRoundedRect(ctx, x, y + 3, w, 22, 7f,
                    compactSettingsLayout() ? COMPACT_PANEL : 0x44172232, false);
            int labelWidth = ZenyaFont.detailWidth(textRenderer, section);
            ZenyaFont.drawDetail(ctx, textRenderer, section, x + 10, y + 9, 0xFFF2F6FA, true);
            int lineX = x + 20 + labelWidth;
            if (lineX < x + w - 10) {
                RenderUtil.drawRoundedRect(ctx, lineX, y + 14, x + w - 10 - lineX, 1, 0.5f,
                        withAlpha(accent(0), 70), false);
            }
            return y + 28;
        }
        int h = moduleSettingHeight(setting, w);
        boolean hover = hit(mx, my, x, y, w, h);
        RenderUtil.drawRoundedRect(ctx, x, y, w, h, 8f,
                compactSettingsLayout() ? (hover ? COMPACT_ROW_HOVER : COMPACT_ROW)
                        : (hover ? themeSurfaceHoverColor() : themeSurfaceColor()), false);
        if (compactSettingsLayout()) RenderUtil.drawOutline(ctx, x, y, w, h, 8f, .75f,
                hover ? withAlpha(accent(0), 145) : COMPACT_BORDER, false);
        else drawAnimatedGlassBorder(ctx, x, y, w, h, 8f, hover ? accent(0) : BORDER, y * 0.013f);
        if (setting instanceof WarningSetting) {
            ZenyaFont.draw(ctx, textRenderer, trim(setting.getDisplayName(), w - 24), x + 12, y + 13, DANGER, false);
            return y + h + 8;
        }
        if (setting instanceof ActionSetting action) {
            ZenyaFont.draw(ctx, textRenderer, trim(setting.getDisplayName(), w - 225), x + 12, y + 13, TEXT, false);
            drawValueChip(ctx, action.getValue(), x + w - 12, y + 7, accent(0));
            return y + h + settingRowGap();
        }
        Object value = setting.getValue();
        if (value instanceof Boolean enabled) {
            ZenyaFont.draw(ctx, textRenderer, trim(setting.getDisplayName(), w - 66), x + 12, y + 13, enabled ? TEXT : MUTED, false);
            drawToggle(ctx, x + w - 40, y + 11, enabled, accent(0));
        } else if (setting instanceof ModeSetting mode) {
            ZenyaFont.draw(ctx, textRenderer, trim(setting.getDisplayName(), w - 225), x + 12, y + 13, TEXT, false);
            drawValueChip(ctx, mode.getValue(), x + w - 12, y + 7, accent(0));
        } else if (setting instanceof OptionSelectSetting option) {
            ZenyaFont.draw(ctx, textRenderer, trim(setting.getDisplayName(), w - 225), x + 12, y + 13, TEXT, false);
            drawValueChip(ctx, option.getSummary(), x + w - 12, y + 7, accent(0));
        } else if (setting instanceof OptionMultiSelectSetting option) {
            ZenyaFont.draw(ctx, textRenderer, trim(setting.getDisplayName(), w - 225), x + 12, y + 13, TEXT, false);
            drawValueChip(ctx, option.getSummary(), x + w - 12, y + 7, accent(0));
        } else if (isBindSetting(setting) && value instanceof Integer bind) {
            ZenyaFont.draw(ctx, textRenderer, trim(setting.getDisplayName(), w - 112), x + 12, y + 13, TEXT, false);
            String shown = bindSettingTarget == setting ? "Press a key" : getKeyDisplayNameStatic(bind);
            drawValueChip(ctx, shown, x + w - 12, y + 7, accent(0));
        } else if (value instanceof Number number) {
            String shown = value instanceof Integer ? Integer.toString(number.intValue()) : String.format(Locale.ROOT, "%.1f", number.doubleValue());
            ZenyaFont.draw(ctx, textRenderer, trim(setting.getDisplayName(), w - 96), x + 12, y + 8, TEXT, true);
            ZenyaFont.draw(ctx, textRenderer, shown,
                    x + w - 12 - ZenyaFont.width(textRenderer, shown), y + 8, 0xFFF5F8FC, true);
            drawSlider(ctx, setting, x + 12, y + 28, w - 24);
            if (setting instanceof ThresholdSetting threshold)
                drawToggle(ctx, x + w - 76, y + 8, threshold.isEnabled(), accent(0));
        } else if (value instanceof Color color) {
            ZenyaFont.draw(ctx, textRenderer, trim(setting.getDisplayName(), w - 66), x + 12, y + 13, TEXT, false);
            RenderUtil.drawRoundedRect(ctx, x + w - 40, y + 8, 28, 18, 6f, color.getRGB(), false);
            RenderUtil.drawOutline(ctx, x + w - 40, y + 8, 28, 18, 6f, 0.75f,
                    withAlpha(accent(0), 62), false);
        } else if (setting instanceof BlocksSetting blocks) {
            drawPickerRow(ctx, setting.getDisplayName(), blocks.size() + " selected", x, y, w);
        } else if (setting instanceof StorageBlocksSetting storage) {
            drawPickerRow(ctx, setting.getDisplayName(), storage.getSelected().size() + " selected", x, y, w);
        } else if (setting instanceof MobsSetting mobs) {
            drawPickerRow(ctx, setting.getDisplayName(), mobs.size() + " selected", x, y, w);
        } else if (value instanceof String text) {
            ZenyaFont.draw(ctx, textRenderer, trim(setting.getDisplayName(), w - 225), x + 12, y + 13, TEXT, false);
            String shown = stringTarget == setting ? text + "_" : text;
            drawValueChip(ctx, trim(shown, 160), x + w - 12, y + 7, accent(0));
        } else {
            ZenyaFont.draw(ctx, textRenderer, setting.getDisplayName(), x + 12, y + 13, TEXT, false);
        }
        return y + h + settingRowGap();
    }

    /** Flat, low-contrast row used by every compact setting. */
    private void drawCompactRow(DrawContext ctx, int x, int y, int w, int h, boolean hover) {
        if (ZenyaPlus.compactTowerGuiEnabled()) {
            RenderUtil.drawRoundedRect(ctx, x, y, w, h, 7f, hover ? COMPACT_ROW_HOVER : COMPACT_ROW, false);
            RenderUtil.drawOutline(ctx, x, y, w, h, 7f, .7f,
                    hover ? withAlpha(accent(0), 135) : COMPACT_BORDER, false);
            return;
        }
        int surface = blend(themeSurfaceColor(), themeSurfaceHoverColor(), hover ? 1f : 0f);
        RenderUtil.drawRoundedRect(ctx, x, y, w, h, 7f, false,
                verticalGradient(blend(surface, 0xFFFFFFFF, 0.04f), blend(surface, 0xFF000000, 0.08f)));
        RenderUtil.drawOutline(ctx, x, y, w, h, 7f, 0.7f,
                withAlpha(blend(BORDER, accent(0), hover ? 0.45f : 0f), hover ? 130 : 70), false);
    }

    private void drawPickerRow(DrawContext ctx, String name, String summary, int x, int y, int w) {
        ZenyaFont.draw(ctx, textRenderer, trim(name, w - 225), x + 12, y + 13, TEXT, true);
        drawValueChip(ctx, summary + "  ›", x + w - 12, y + 7, accent(0));
    }

    private void drawSlider(DrawContext ctx, Setting<?> setting, int x, int y, int w) {
        double p = numericProgress(setting);
        RenderUtil.drawRoundedRect(ctx, x, y, w, 3, 1.5f, 0xFF263243, false);
        RenderUtil.drawRoundedRect(ctx, x, y, (float) (w * p), 3, 1.5f, accent(0), false);
        RenderUtil.drawRoundedRect(ctx, x + (float) (w * p) - 3, y - 2, 7, 7, 3.5f, 0xFFDDEAF2, false);
    }

    private void drawToggle(DrawContext ctx, int x, int y, boolean enabled, int accent) {
        RenderUtil.drawRoundedRect(ctx, x, y, 28, 14, 7f, enabled ? accent : 0xFF2B3747, false);
        RenderUtil.drawRoundedRect(ctx, x + (enabled ? 15 : 3), y + 3, 8, 8, 4f, 0xFFF5F8FB, false);
    }

    private void drawValueChip(DrawContext ctx, String value, int right, int y, int color) {
        String shown = value == null || value.isBlank() ? "None" : value;
        int w = Math.min(190, ZenyaFont.width(textRenderer, shown) + 18);
        int x = right - w;
        RenderUtil.drawRoundedRect(ctx, x, y, w, 20, 6f,
                ZenyaPlus.compactTowerGuiEnabled() ? COMPACT_BG : 0x52182332, false);
        RenderUtil.drawOutline(ctx, x, y, w, 20, 6f, 0.75f, withAlpha(color, 90), false);
        ZenyaFont.draw(ctx, textRenderer, trim(shown, w - 14), x + 9, y + 7,
                0xFFF5F8FC, true);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        float scale = interfaceScale();
        int mx = Math.round((float) click.x() / scale);
        int my = Math.round((float) click.y() / scale);
        int button = click.button();
        if (keyboardModule != null) return keyboardClick(mx, my);
        if (settingsModule == null && !ZenyaPlus.towerGuiEnabled()
                && !ZenyaPlus.compactTowerGuiEnabled()
                && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            Rect frame = frame();
            int searchX = frame.x + frame.w - 212;
            boolean header = hit(mx, my, frame.x + 8, frame.y + 6, frame.w - 16, HEADER_H - 4);
            if (header && !hit(mx, my, searchX, frame.y + 17, 190, 28)) {
                draggingFrame = true;
                frameDragOffsetX = mx - frame.x;
                frameDragOffsetY = my - frame.y;
                searchFocused = false;
                return true;
            }
        }
        sliderTarget = null;
        sliderModule = null;
        if (settingsModule == null) {
            if (ZenyaPlus.compactTowerGuiEnabled()) return compactTowerClick(mx, my, button);
            if (ZenyaPlus.towerGuiEnabled()) return towerClick(mx, my, button);
            if (com.zenya.module.modules.client.GuiSettings.windowedGuiEnabled())
                return windowedClick(mx, my, button);
            return dashboardClick(mx, my, button) || super.mouseClicked(click, doubled);
        }
        if (GuiSettings.windowedGuiEnabled()) return windowedSettingsClick(mx, my, button);
        return settingsClick(mx, my, button) || super.mouseClicked(click, doubled);
    }

    private boolean dashboardClick(int mx, int my, int button) {
        Rect frame = frame();
        int searchX = frame.x + frame.w - 212;
        if (hit(mx, my, searchX, frame.y + 17, 190, 28)) {
            searchFocused = true;
            if (button == 1) search = "";
            return true;
        }
        searchFocused = false;
        int sidebarW = dashboardSidebarWidth();
        int navY = frame.y + 64;
        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            if (hit(mx, my, frame.x + 8, navY + i * 41, sidebarW - 16, 34)) {
                if (category != categories[i]) {
                    category = categories[i];
                    categoryProgress = 0f;
                }
                moduleScroll = 0;
                return true;
            }
        }
        int contentShift = Math.round((1f - easeOutCubic(categoryProgress)) * 18f);
        int contentX = frame.x + sidebarW + 16 + contentShift;
        int contentW = frame.w - sidebarW - 32;
        int gridTop = frame.y + HEADER_H + 14;
        int gridBottom = frame.y + frame.h - 18;
        if (my < gridTop || my > gridBottom) return true;
        List<Module> modules = filteredModules();
        for (int i = 0; i < modules.size(); i++) {
            int cardW = (contentW - GAP) / 2;
            int x = contentX + (i % 2) * (cardW + GAP);
            int y = gridTop + (i / 2) * (CARD_H + GAP) - Math.round(moduleScrollVisual);
            if (!hit(mx, my, x, y, cardW, CARD_H)) continue;
            Module module = modules.get(i);
            if (hit(mx, my, x + cardW - 78, y + 7, 36, 28)) {
                keyboardModule = module;
                return true;
            }
            if (button == 1) {
                settingsModule = module;
                settingsProgress = 0f;
                settingsScroll = 0;
                settingsScrollVisual = 0f;
                searchFocused = false;
            } else if (button == 0) {
                module.toggle();
                pressedAt.put(module, System.nanoTime());
                spawnRipple(mx, my, accent(i));
            }
            return true;
        }
        return true;
    }

    private boolean settingsClick(int mx, int my, int button) {
        if (settingsModule instanceof ConfigManager) return configManagerClick(mx, my, button);
        my -= Math.round((1f - easeOutCubic(settingsProgress)) * 10f);
        Rect panel = settingsPanel();
        if (!hit(mx, my, panel.x, panel.y, panel.w, panel.h)) {
            closeSettings();
            return true;
        }
        if (hit(mx, my, panel.x + panel.w - 50, panel.y + (compactSettingsLayout() ? 8 : 18), 38, 30)) {
            closeSettings();
            return true;
        }
        int contentTop = panel.y + (compactSettingsLayout() ? 48 : 76);
        if (my < contentTop || my > panel.y + panel.h - 18) return true;
        int x = panel.x + 20;
        int y = contentTop - Math.round(settingsScrollVisual);
        int w = panel.w - 40;
        if (fullyVisible(y, 34, contentTop, panel.y + panel.h - 18) && hit(mx, my, x, y, w, 34)) {
            if (button == 1) settingsModule.setBind(0);
            else bindTarget = settingsModule;
            return true;
        }
        y += 42;
        if (settingsModule instanceof ActivatableModule activatable) {
            if (fullyVisible(y, 34, contentTop, panel.y + panel.h - 18) && hit(mx, my, x, y, w, 34)) {
                if (button == 1) activatable.setActivationKey(0);
                else activationTarget = activatable;
                return true;
            }
            y += 42;
        }
        for (Setting<?> setting : visibleSettings()) {
            int h = moduleSettingHeight(setting, w);
            int step = h + (setting instanceof SectionSetting ? 0 : settingRowGap());
            if (fullyVisible(y, h, contentTop, panel.y + panel.h - 18) && hit(mx, my, x, y, w, h)) {
                if (compactSettingsLayout() && setting instanceof ModeSetting mode) {
                    for (ModeChip chip : modeChips(mode, x, y, w)) {
                        Rect r = chip.rect;
                        if (hit(mx, my, r.x, r.y, r.w, r.h)) {
                            mode.setValue(chip.value);
                            if (settingsModule instanceof Themes) Themes.applySelected();
                            break;
                        }
                    }
                } else handleSettingClick(setting, x, y, w, mx, button);
                return true;
            }
            y += step;
        }
        return true;
    }

    private boolean configManagerClick(int mx, int my, int button) {
        Rect panel = configPanel();
        if (configStep > 0) {
            Rect modal = configModal(panel, configModalHeight());
            if (hit(mx, my, modal.x + modal.w - 34, modal.y + 12, 24, 24)) {
                configStep = 0;
                return true;
            }
            if (configStep == 1) {
                if (hit(mx, my, modal.x + 20, modal.y + modal.h - 50, 82, 32)) configStep = 0;
                else if (hit(mx, my, modal.x + modal.w - 102, modal.y + modal.h - 50, 82, 32) && !configName.isBlank()) { configStep = 2; configModalProgress = 0f; }
            } else if (configStep == 2) {
                for (int i = 0; i < CONFIG_TYPES.length; i++) {
                    int oy = modal.y + 64 + i * 52;
                    if (hit(mx, my, modal.x + 20, oy, modal.w - 40, 46)) {
                        configType = CONFIG_TYPES[i];
                        configStep = 3;
                        configModalProgress = 0f;
                        return true;
                    }
                }
                if (hit(mx, my, modal.x + 20, modal.y + modal.h - 46, 76, 30)) configStep = 1;
            } else if (configStep == 3) {
                int buttonY = modal.y + modal.h - 58;
                if (hit(mx, my, modal.x + 20, buttonY, (modal.w - 52) / 2, 34)) saveCloudConfig(false);
                else if (hit(mx, my, modal.x + 32 + (modal.w - 52) / 2, buttonY, (modal.w - 52) / 2, 34)) saveCloudConfig(true);
            } else if (configStep == 4) {
                if (!configShareCode.isEmpty() && hit(mx, my, modal.x + modal.w - 94, modal.y + 157, 66, 32)) {
                    client.keyboard.setClipboard(configShareCode);
                    configStatus = "Share code copied.";
                } else if (hit(mx, my, modal.x + (modal.w - 120) / 2, modal.y + modal.h - 52, 120, 32)) configStep = 0;
            } else if (configStep == 5) {
                if (hit(mx, my, modal.x + 20, modal.y + modal.h - 50, 82, 32)) configStep = 0;
                else if (hit(mx, my, modal.x + modal.w - 112, modal.y + modal.h - 50, 92, 32) && !configImportCode.isBlank()) {
                    boolean loaded = ConfigStore.redeemShareCode(configImportCode.trim());
                    configStatus = loaded ? "Cloud config imported and applied." : "That share code is invalid.";
                    if (loaded) client.setScreen(null);
                }
            }
            return true;
        }
        if (!hit(mx, my, panel.x, panel.y, panel.w, panel.h)) {
            closeSettings();
            return true;
        }
        int createX = panel.x + panel.w - 246;
        if (hit(mx, my, createX, panel.y + 18, 104, 30)) {
            configStep = 1;
            configModalProgress = 0f;
            configName = "";
            configType = null;
            configStatus = "";
            return true;
        }
        if (hit(mx, my, panel.x + panel.w - 136, panel.y + 18, 94, 30)) {
            configStep = 5;
            configModalProgress = 0f;
            configImportCode = "";
            configStatus = "";
            return true;
        }
        if (hit(mx, my, panel.x + panel.w - 36, panel.y + 18, 28, 30)) {
            closeSettings();
            return true;
        }
        List<String> configs = ConfigStore.list();
        int listY = panel.y + 82;
        for (int i = 0; i < configs.size() && i < 6; i++) {
            int y = listY + i * 48;
            String name = configs.get(i);
            if (hit(mx, my, panel.x + panel.w - 132, y, 55, 38)) {
                configStatus = ConfigStore.load(name) ? "Loaded " + name + "." : "Couldn't load " + name + ".";
                return true;
            }
            if (hit(mx, my, panel.x + panel.w - 77, y, 53, 38)) {
                configStatus = ConfigStore.delete(name) ? "Deleted " + name + "." : "Couldn't delete " + name + ".";
                return true;
            }
        }
        return true;
    }

    @SuppressWarnings("unchecked")
    private void handleSettingClick(Setting<?> setting, int x, int y, int w, int mx, int button) {
        if (setting instanceof SectionSetting || setting instanceof WarningSetting) return;
        if (!ZenyaPlus.compactTowerGuiEnabled()) com.zenya.sound.SoundManager.playSetting();
        if (setting instanceof ActionSetting action) {
            if (button == 0) action.trigger();
            return;
        }
        if (setting instanceof ModeSetting mode) {
            if (button == 1) mode.cyclePrevious();
            else mode.cycleNext();
            if (settingsModule instanceof Themes) Themes.applySelected();
            return;
        }
        if (setting instanceof OptionSelectSetting option) {
            List<OptionEntry> choices = option.getOptions();
            if (choices.isEmpty()) return;
            int current = 0;
            for (int i = 0; i < choices.size(); i++) if (option.isSelected(choices.get(i))) current = i;
            int next = Math.floorMod(current + (button == 1 ? -1 : 1), choices.size());
            option.select(choices.get(next).value());
            return;
        }
        if (setting instanceof OptionMultiSelectSetting option) {
            if (settingsModule instanceof com.zenya.module.modules.smps.HighlySuspiciousChunks) {
                client.setScreen(new OptionPickerScreen(this, option, "Growth Detections", "Search detections",
                        "Click to add or remove - Save applies this group"));
                return;
            }

            if (settingsModule instanceof com.zenya.module.modules.donut.AuctionTrader trader
                    && setting == trader.itemsSetting()) {
                client.setScreen(new OptionPickerScreen(this, option, "Item Library", "Search items"));
                return;
            }
            if (settingsModule instanceof com.zenya.module.modules.donut.ForgeTrader trader
                    && setting == trader.itemsSetting()) {
                client.setScreen(new ForgeTraderScreen(this, trader));
                return;
            }
            if (button == 1) option.clear();
            else if (!option.getOptions().isEmpty()) option.toggle(option.getOptions().getFirst().value());
            return;
        }
        if (setting instanceof BlocksSetting blocks) {
            if (button == 1) blocks.clear();
            else
                client.setScreen(new BlockPickerScreen(this, blocks, settingsModule instanceof BlockESP esp ? esp : null));
            return;
        }
        if (setting instanceof StorageBlocksSetting storage) {
            if (button == 1) storage.setValue(new java.util.LinkedHashSet<>());
            else client.setScreen(new BlockPickerScreen(this, storage));
            return;
        }
        if (setting instanceof MobsSetting mobs) {
            if (button == 1) mobs.clear();
            else client.setScreen(new MobPickerScreen(this, mobs));
            return;
        }
        Object value = setting.getValue();
        if (value instanceof Boolean enabled) {
            ((Setting<Boolean>) setting).setValue(!enabled);
        } else if (value instanceof Color) {
            client.setScreen(new ColorPickerScreen(this, (Setting<Color>) setting));
        } else if (value instanceof Number && !isBindSetting(setting)) {
            if (setting instanceof ThresholdSetting threshold && mx > x + w - 88 && mx < x + w - 42) {
                threshold.setEnabled(!threshold.isEnabled());
            } else {
                sliderTarget = setting;
                sliderModule = settingsModule;
                sliderX = x + 12;
                sliderW = w - 24;
                sliderDragScale = interfaceScale();
                updateSlider(mx);
            }
        } else if (isBindSetting(setting) && value instanceof Integer) {
            if (button == 1) ((Setting<Integer>) setting).setValue(0);
            else bindSettingTarget = (Setting<Integer>) setting;
        } else if (value instanceof String) {
            stringTarget = (Setting<String>) setting;
        }
    }

    @Override
    public boolean mouseDragged(Click click, double dx, double dy) {
        if (draggingFrame) {
            Rect frame = frame();
            int mx = Math.round((float) click.x() / interfaceScale());
            int my = Math.round((float) click.y() / interfaceScale());
            frameX = clamp(mx - frameDragOffsetX, 14, designWidth() - frame.w - 14);
            frameY = clamp(my - frameDragOffsetY, 14, designHeight() - frame.h - 14);
            return true;
        }
        if (sliderTarget != null) {
            updateSlider(click.x() / Math.max(0.01f, sliderDragScale));
            return true;
        }
        return super.mouseDragged(click, dx, dy);
    }

    @Override
    public boolean mouseReleased(Click click) {
        draggingFrame = false;
        sliderTarget = null;
        sliderModule = null;
        sliderDragScale = 1f;
        return super.mouseReleased(click);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        int amount = (int) Math.round((vertical != 0 ? vertical : horizontal) * 34);
        if (amount != 0 && !ZenyaPlus.compactTowerGuiEnabled()) com.zenya.sound.SoundManager.playScroll();
        if (settingsModule != null) {
            if (com.zenya.module.modules.client.GuiSettings.windowedGuiEnabled()) {
                settingsScroll = clamp(settingsScroll - amount, 0,
                        Math.max(0, windowedSettingsHeight() - 207));
            } else {
                settingsScroll = Math.max(0, settingsScroll - amount);
            }
        } else if (ZenyaPlus.compactTowerGuiEnabled()) {
            int mx = Math.round((float) mouseX / interfaceScale());
            int my = Math.round((float) mouseY / interfaceScale());
            List<Category> categories = compactTowerCategories();
            for (int i = 0; i < categories.size(); i++) {
                Category entry = categories.get(i);
                Rect tower = compactTowerRect(i, entry);
                if (!hit(mx, my, tower.x, tower.y, tower.w, tower.h)) continue;
                List<Module> modules = towerModules(entry);
                int listHeight = tower.h - 45;
                int maxScroll = Math.max(0, modules.size() * 27 - listHeight);
                int current = towerScroll.getOrDefault(entry, 0);
                towerScroll.put(entry, clamp(current - amount, 0, maxScroll));
                break;
            }
        } else if (ZenyaPlus.towerGuiEnabled()) {
            int mx = Math.round((float) mouseX / interfaceScale());
            int my = Math.round((float) mouseY / interfaceScale());
            Category[] categories = Category.values();
            for (int i = 0; i < categories.length; i++) {
                Rect tower = towerRect(i);
                if (!hit(mx, my, tower.x, tower.y, tower.w, tower.h)) continue;
                Category towerCategory = categories[i];
                int current = towerScroll.getOrDefault(towerCategory, 0);
                towerScroll.put(towerCategory, Math.max(0, current - amount));
                break;
            }
        } else if (com.zenya.module.modules.client.GuiSettings.windowedGuiEnabled()) {
            int mx = Math.round((float) mouseX / interfaceScale());
            int my = Math.round((float) mouseY / interfaceScale());
            Category[] categories = Category.values();
            int gap = 8;
            int columnW = Math.min(220, Math.max(112, (designWidth() - 32 - gap * (categories.length - 1)) / categories.length));
            int groupW = columnW * categories.length + gap * (categories.length - 1);
            int startX = Math.max(10, (designWidth() - groupW) / 2);
            int maxAvailableHeight = Math.min(300, designHeight() - 34);
            int maxColumnH = 72;
            for (Category category : categories) {
                maxColumnH = Math.max(maxColumnH,
                        clamp(48 + windowedModules(category).size() * 22, 72, maxAvailableHeight));
            }
            int sharedTop = Math.max(16, (designHeight() - maxColumnH) / 2);
            for (int i = 0; i < categories.length; i++) {
                Category entry = categories[i];
                List<Module> modules = windowedModules(entry);
                int columnH = clamp(48 + modules.size() * 22, 72, maxAvailableHeight);
                int top = sharedTop;
                int x = startX + i * (columnW + gap);
                if (!hit(mx, my, x, top, columnW, columnH)) continue;
                int maxScroll = Math.max(0, modules.size() * 22 - (columnH - 38));
                int current = windowedScrollByCategory.getOrDefault(entry, 0);
                windowedScrollByCategory.put(entry, clamp(current - amount, 0, maxScroll));
                break;
            }
        } else {
            moduleScroll = Math.max(0, moduleScroll - amount);
        }
        return true;
    }

    @Override
    public boolean charTyped(CharInput input) {
        String value = sanitize(input.asString());
        if (value.isEmpty()) return super.charTyped(input);
        if (configStep == 1) {
            if (configName.length() < 32) configName += value;
            return true;
        }
        if (configStep == 5) {
            if (configImportCode.length() < 32768) configImportCode += value;
            return true;
        }
        if (searchFocused) {
            search += value;
            moduleScroll = 0;
            towerScroll.clear();
            towerScrollVisual.clear();
            return true;
        }
        if (stringTarget != null) {
            stringTarget.setValue(stringTarget.getValue() + value);
            return true;
        }
        return super.charTyped(input);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (configStep > 0) {
            if (input.isEscape()) configStep = configStep == 2 ? 1 : 0;
            else if (input.getKeycode() == GLFW.GLFW_KEY_BACKSPACE) {
                if (configStep == 1) configName = backspace(configName);
                else if (configStep == 5) configImportCode = backspace(configImportCode);
            }
            else if (input.getKeycode() == GLFW.GLFW_KEY_ENTER && configStep == 1 && !configName.isBlank()) configStep = 2;
            else if (input.isPaste() && configStep == 1) {
                configName = sanitize(configName + client.keyboard.getClipboard());
                if (configName.length() > 32) configName = configName.substring(0, 32);
            } else if (input.isPaste() && configStep == 5) {
                configImportCode = sanitize(configImportCode + client.keyboard.getClipboard());
            }
            return true;
        }
        if (keyboardModule != null) {
            if (input.isEscape()) keyboardModule = null;
            return true;
        }
        if (bindTarget != null || activationTarget != null || bindSettingTarget != null) {
            int code = input.isEscape() || input.getKeycode() == GLFW.GLFW_KEY_BACKSPACE ? 0 : input.getKeycode();
            if (bindTarget != null) bindTarget.setBind(code);
            if (activationTarget != null) activationTarget.setActivationKey(code);
            if (bindSettingTarget != null) bindSettingTarget.setValue(code);
            bindTarget = null;
            activationTarget = null;
            bindSettingTarget = null;
            return true;
        }
        if (searchFocused) {
            if (input.isEscape() || input.getKeycode() == GLFW.GLFW_KEY_ENTER) searchFocused = false;
            else if (input.getKeycode() == GLFW.GLFW_KEY_BACKSPACE) {
                search = backspace(search);
                towerScroll.clear();
                towerScrollVisual.clear();
            } else if (input.isPaste()) {
                search += sanitize(client.keyboard.getClipboard());
                towerScroll.clear();
                towerScrollVisual.clear();
            }
            return true;
        }
        if (stringTarget != null) {
            if (input.isEscape() || input.getKeycode() == GLFW.GLFW_KEY_ENTER) stringTarget = null;
            else if (input.getKeycode() == GLFW.GLFW_KEY_BACKSPACE)
                stringTarget.setValue(backspace(stringTarget.getValue()));
            else if (input.isPaste())
                stringTarget.setValue(stringTarget.getValue() + sanitize(client.keyboard.getClipboard()));
            return true;
        }
        if (input.isEscape() && settingsModule != null) {
            closeSettings();
            return true;
        }
        if (input.isEscape()) {
            requestClose();
            return true;
        }
        return super.keyPressed(input);
    }

    public void requestClose() {
        if (!closing && !ZenyaPlus.compactTowerGuiEnabled()) com.zenya.sound.SoundManager.playGuiClose();
        closing = true;
    }

    @Override
    public void close() {
        requestClose();
    }

    private void closeSettings() {
        if (settingsModule != null && !ZenyaPlus.compactTowerGuiEnabled())
            com.zenya.sound.SoundManager.playSettingClose();
        settingsModule = null;
        settingsScroll = 0;
        settingsScrollVisual = 0f;
        bindTarget = null;
        activationTarget = null;
        bindSettingTarget = null;
        stringTarget = null;
        configStep = 0;
    }

    private void renderKeyboardOverlay(DrawContext ctx, int mx, int my) {
        int canvasW = designWidth();
        int canvasH = designHeight();
        ctx.fill(0, 0, canvasW, canvasH, 0x30040910);
        Rect keyboardPanel = keyboardPanel();
        int panelW = keyboardPanel.w;
        int panelH = keyboardPanel.h;
        int px = keyboardPanel.x;
        int py = keyboardPanel.y;
        drawGlassSurface(ctx, px, py, panelW, panelH, 16f, accent(0), 0.45f);
        drawAnimatedGlassBorder(ctx, px, py, panelW, panelH, 16f, accent(0), 0.45f);
        drawGlassLine(ctx, px + 18, py + 54, panelW - 36, 1, accent(0), 0.8f);
        ZenyaFont.drawHeading(ctx, textRenderer, "Set keybind", px + 18, py + 17, TEXT);
        ZenyaFont.draw(ctx, textRenderer, keyboardModule.getDisplayName(), px + 18, py + 39, MUTED, false);
        RenderUtil.drawRoundedRect(ctx, px + panelW - 43, py + 14, 28, 25, 7f,
                hit(mx, my, px + panelW - 43, py + 14, 28, 25) ? themeSurfaceHoverColor() : themeSurfaceColor(), false);
        ZenyaFont.drawCentered(ctx, textRenderer, "×", px + panelW - 29, py + 22, TEXT, false);

        int keyH = 34;
        int gap = 5;
        int y = py + 70;
        for (String[] row : KEYBOARD_ROWS) {
            int rowW = keyboardRowWidth(row, gap);
            int x = px + (panelW - rowW) / 2;
            for (String label : row) {
                int keyW = keyboardKeyWidth(label);
                boolean hover = hit(mx, my, x, y, keyW, keyH);
                boolean selected = keyboardModule.getBind() == keyCode(label);
                drawKeyboardKey(ctx, x, y, keyW, keyH, hover, selected);
                ZenyaFont.drawCentered(ctx, textRenderer, label, x + keyW / 2, y + 12,
                        selected ? TEXT : MUTED, false);
                x += keyW + gap;
            }
            y += keyH + 7;
        }
    }

    private boolean keyboardClick(int mx, int my) {
        Rect keyboardPanel = keyboardPanel();
        int panelW = keyboardPanel.w;
        int panelH = keyboardPanel.h;
        int px = keyboardPanel.x;
        int py = keyboardPanel.y;
        if (hit(mx, my, px + panelW - 43, py + 14, 28, 25) || !hit(mx, my, px, py, panelW, panelH)) {
            keyboardModule = null;
            return true;
        }
        int keyH = 34;
        int gap = 5;
        int y = py + 70;
        for (String[] row : KEYBOARD_ROWS) {
            int rowW = keyboardRowWidth(row, gap);
            int x = px + (panelW - rowW) / 2;
            for (String label : row) {
                int keyW = keyboardKeyWidth(label);
                if (hit(mx, my, x, y, keyW, keyH)) {
                    keyboardModule.setBind(keyCode(label));
                    ModuleManager.INSTANCE.saveConfig();
                    keyboardModule = null;
                    return true;
                }
                x += keyW + gap;
            }
            y += keyH + 7;
        }
        return true;
    }

    private void drawKeyboardKey(DrawContext ctx, int x, int y, int w, int h, boolean hover, boolean selected) {
        int border = selected ? accent(0) : hover ? 0xFF607A9A : 0xFF3B4E65;
        int face = selected ? blend(themeSurfaceHoverColor(), accent(0), 0.32f) : hover ? themeSurfaceHoverColor() : themeSurfaceColor();
        RenderUtil.drawRoundedRect(ctx, x, y + 3, w, h, 6f, 0x50030910, false);
        RenderUtil.drawRoundedRect(ctx, x, y, w, h, 6f, face, false);
        drawAnimatedGlassBorder(ctx, x, y, w, h, 6f, border, (x + y) * 0.01f);
        if (selected) RenderUtil.drawRoundedRect(ctx, x + 5, y + 3, w - 10, 1, 0.5f,
                withAlpha(accent(0), 100), false);
    }

    private List<Module> filteredModules() {
        String query = search.trim().toLowerCase(Locale.ROOT);
        List<Module> out = new ArrayList<>();
        List<Module> source = ModuleManager.INSTANCE.getModulesInCategory(category);
        for (Module module : source) {
            if (isGuiHidden(module)) continue;
            if (query.isEmpty() || module.getDisplayName().toLowerCase(Locale.ROOT).contains(query)
                    || module.getDescription().toLowerCase(Locale.ROOT).contains(query)) out.add(module);
        }
        return out;
    }

    private List<Module> towerModules(Category towerCategory) {
        String query = search.trim().toLowerCase(Locale.ROOT);
        List<Module> out = new ArrayList<>();
        for (Module module : ModuleManager.INSTANCE.getModulesInCategory(towerCategory)) {
            if (isGuiHidden(module)) continue;
            if (query.isEmpty() || module.getDisplayName().toLowerCase(Locale.ROOT).contains(query)
                    || module.getDescription().toLowerCase(Locale.ROOT).contains(query)) out.add(module);
        }
        return out;
    }

    private List<Module> windowedModules(Category categoryEntry) {
        List<Module> out = new ArrayList<>();
        for (Module module : ModuleManager.INSTANCE.getModulesInCategory(categoryEntry)) {
            if (!isGuiHidden(module)) out.add(module);
        }
        return out;
    }

    private static boolean isGuiHidden(Module module) {
        return false;
    }

    private void renderConfigManager(DrawContext ctx, int mx, int my) {
        Rect panel = configPanel();
        int accent = accent(0);
        // The list settles back while a modal is open so the two layers never
        // compete for attention.
        float recede = configStep > 0 ? easeOutCubic(configModalProgress) : 0f;
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(0f, recede * 4f);
        drawGlassSurface(ctx, panel.x, panel.y, panel.w, panel.h, 18f, accent, 0.2f);
        drawAnimatedGlassBorder(ctx, panel.x, panel.y, panel.w, panel.h, 18f, accent, 0.2f);
        ZenyaFont.drawHeading(ctx, textRenderer, "Cloud Configs", panel.x + 24, panel.y + 20, TEXT);
        List<String> configs = ConfigStore.list();
        String subtitle = configs.isEmpty()
                ? "Saved presets and share codes"
                : configs.size() + (configs.size() == 1 ? " saved preset" : " saved presets");
        ZenyaFont.drawDetail(ctx, textRenderer, subtitle, panel.x + 24, panel.y + 41, MUTED);
        RenderUtil.drawRoundedRect(ctx, panel.x + 20, panel.y + 62, panel.w - 40, 1, 0.5f,
                withAlpha(BORDER, 120), false);

        int createX = panel.x + panel.w - 246;
        int createY = panel.y + 18;
        drawConfigAction(ctx, "Create Config", createX, createY, 104, 30, true, accent, mx, my);
        int importX = panel.x + panel.w - 136;
        drawConfigAction(ctx, "Import Config", importX, createY, 94, 30, false, accent, mx, my);
        int closeX = panel.x + panel.w - 36;
        boolean closeHover = hit(mx, my, closeX, createY, 28, 30);
        RenderUtil.drawRoundedRect(ctx, closeX, createY, 28, 30, 8f,
                withAlpha(themeSurfaceHoverColor(), closeHover ? 220 : 90), false);
        ZenyaFont.drawCentered(ctx, textRenderer, "×", closeX + 14, createY + 9,
                closeHover ? TEXT : MUTED, true);

        int listY = panel.y + 82;
        configHoverProgress.keySet().removeIf(key -> !key.startsWith("btn:")
                && !key.startsWith("type:") && !configs.contains(key));
        if (configs.isEmpty()) {
            int emptyY = listY + 46;
            RenderUtil.drawRoundedRect(ctx, panel.x + 24, emptyY, panel.w - 48, 76, 10f,
                    withAlpha(themeSurfaceColor(), 150), false);
            RenderUtil.drawOutline(ctx, panel.x + 24, emptyY, panel.w - 48, 76, 10f, 0.8f,
                    withAlpha(BORDER, 90), false);
            ZenyaFont.drawCentered(ctx, textRenderer, "No saved configs yet",
                    panel.x + panel.w / 2, emptyY + 26, TEXT, false);
            String hint = "Create one to snapshot every module and setting.";
            ZenyaFont.drawDetail(ctx, textRenderer, hint,
                    panel.x + panel.w / 2 - ZenyaFont.detailWidth(textRenderer, hint) / 2, emptyY + 46, MUTED);
        } else {
            for (int i = 0; i < configs.size() && i < 6; i++) {
                String name = configs.get(i);
                int y = listY + i * 48;
                boolean rowHover = hit(mx, my, panel.x + 24, y, panel.w - 48, 38);
                float rowHoverAmount = approach(configHoverProgress.getOrDefault(name, 0f), rowHover ? 1f : 0f, 16f);
                configHoverProgress.put(name, rowHoverAmount);
                ctx.getMatrices().pushMatrix();
                ctx.getMatrices().translate(rowHoverAmount * 3f, 0f);
                RenderUtil.drawRoundedRect(ctx, panel.x + 24, y, panel.w - 48, 38, 9f, false,
                        verticalGradient(blend(themeSurfaceColor(), themeSurfaceHoverColor(), rowHoverAmount),
                                blend(themeSurfaceColor(), 0xFF000000, 0.10f)));
                RenderUtil.drawOutline(ctx, panel.x + 24, y, panel.w - 48, 38, 9f, 0.7f,
                        withAlpha(accent, Math.round(35 + rowHoverAmount * 65)), false);
                // An accent rail grows in from the left edge on hover.
                if (rowHoverAmount > 0.02f) {
                    RenderUtil.drawRoundedRect(ctx, panel.x + 24, y + 9, 2.5f, 20 * rowHoverAmount, 1.25f,
                            withAlpha(accent, Math.round(230f * rowHoverAmount)), false);
                }
                ZenyaFont.draw(ctx, textRenderer, trim(name, panel.w - 246), panel.x + 38, y + 8, TEXT, true);
                ZenyaFont.drawDetail(ctx, textRenderer,
                        ConfigStore.typeOf(name).toUpperCase(Locale.ROOT), panel.x + 38, y + 23, MUTED, true);

                boolean loadHover = hit(mx, my, panel.x + panel.w - 132, y, 55, 38);
                boolean deleteHover = hit(mx, my, panel.x + panel.w - 77, y, 53, 38);
                RenderUtil.drawRoundedRect(ctx, panel.x + panel.w - 128, y + 6, 47, 26, 7f,
                        withAlpha(accent, loadHover ? 175 : Math.round(38 + rowHoverAmount * 40)), false);
                ZenyaFont.drawCentered(ctx, textRenderer, "Load", panel.x + panel.w - 104, y + 13,
                        0xFFF2F6FA, true);
                RenderUtil.drawRoundedRect(ctx, panel.x + panel.w - 76, y + 6, 50, 26, 7f,
                        withAlpha(DANGER, deleteHover ? 120 : Math.round(18 + rowHoverAmount * 22)), false);
                ZenyaFont.drawCentered(ctx, textRenderer, "Delete", panel.x + panel.w - 51, y + 13,
                        deleteHover ? 0xFFFFF0F1 : DANGER, true);
                ctx.getMatrices().popMatrix();
            }
        }
        if (!configStatus.isEmpty()) {
            ZenyaFont.drawDetail(ctx, textRenderer, configStatus, panel.x + 24, panel.y + panel.h - 24, MUTED);
        }
        ctx.getMatrices().popMatrix();

        if (configStep <= 0) return;

        float veil = easeOutCubic(configModalProgress);
        ctx.fill(panel.x, panel.y, panel.x + panel.w, panel.y + panel.h,
                (Math.round(0x9E * veil) << 24) | 0x02070D);
        Rect modal = configModal(panel, configModalHeight());
        float modalScale = 0.94f + 0.06f * easeOutBack(configModalProgress);
        float modalCx = modal.x + modal.w / 2f;
        float modalCy = modal.y + modal.h / 2f;
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(modalCx, modalCy);
        ctx.getMatrices().scale(modalScale, modalScale);
        ctx.getMatrices().translate(-modalCx, -modalCy);
        ctx.getMatrices().translate(0f, (1f - veil) * 10f);
        drawGlassSurface(ctx, modal.x, modal.y, modal.w, modal.h, 14f, accent, 0.7f);
        drawAnimatedGlassBorder(ctx, modal.x, modal.y, modal.w, modal.h, 14f, accent, 0.7f);
        String title = switch (configStep) {
            case 1 -> "Create Config";
            case 2 -> "Select Config Type";
            case 3 -> "Share Config";
            case 4 -> "Config Created";
            default -> "Import Config";
        };
        ZenyaFont.drawHeading(ctx, textRenderer, title, modal.x + 20, modal.y + 18, TEXT);
        boolean modalCloseHover = hit(mx, my, modal.x + modal.w - 34, modal.y + 12, 24, 24);
        ZenyaFont.drawCentered(ctx, textRenderer, "×", modal.x + modal.w - 22, modal.y + 20,
                modalCloseHover ? TEXT : MUTED, true);
        drawConfigSteps(ctx, modal, accent);
        RenderUtil.drawRoundedRect(ctx, modal.x + 14, modal.y + 48, modal.w - 28, 1, 0.5f, 0x223F5267, false);

        if (configStep == 1) {
            ZenyaFont.drawDetail(ctx, textRenderer, "NAME", modal.x + 21, modal.y + 66, MUTED, true);
            RenderUtil.drawRoundedRect(ctx, modal.x + 20, modal.y + 82, modal.w - 40, 36, 8f,
                    themeSurfaceColor(), false);
            RenderUtil.drawOutline(ctx, modal.x + 20, modal.y + 82, modal.w - 40, 36, 8f, 1f,
                    withAlpha(accent, 175), false);
            String shown = configName.isEmpty() ? "My Config"
                    : configName + ((System.currentTimeMillis() / 500) % 2 == 0 ? "_" : "");
            ZenyaFont.draw(ctx, textRenderer, trim(shown, modal.w - 64), modal.x + 31, modal.y + 95,
                    configName.isEmpty() ? DIM : TEXT, false);
            drawConfigAction(ctx, "Cancel", modal.x + 20, modal.y + modal.h - 50, 82, 32, false, accent, mx, my);
            drawConfigAction(ctx, "Next", modal.x + modal.w - 102, modal.y + modal.h - 50, 82, 32,
                    !configName.isBlank(), accent, mx, my);
        } else if (configStep == 2) {
            ZenyaFont.drawDetail(ctx, textRenderer, "What kind of config is this?",
                    modal.x + 20, modal.y + 53, MUTED);
            for (int i = 0; i < CONFIG_TYPES.length; i++) {
                int oy = modal.y + 64 + i * 52;
                boolean typeHover = hit(mx, my, modal.x + 20, oy, modal.w - 40, 46);
                float typeAnim = approach(configHoverProgress.getOrDefault("type:" + i, 0f),
                        typeHover ? 1f : 0f, 16f);
                configHoverProgress.put("type:" + i, typeAnim);
                RenderUtil.drawRoundedRect(ctx, modal.x + 20, oy, modal.w - 40, 46, 8f,
                        blend(themeSurfaceColor(), themeSurfaceHoverColor(), typeAnim), false);
                RenderUtil.drawOutline(ctx, modal.x + 20, oy, modal.w - 40, 46, 8f, 0.75f,
                        withAlpha(blend(BORDER, accent, typeAnim), Math.round(100 + typeAnim * 90)), false);
                if (typeAnim > 0.02f) {
                    RenderUtil.drawRoundedRect(ctx, modal.x + 20, oy + 12, 2.5f, 22 * typeAnim, 1.25f,
                            withAlpha(accent, Math.round(230f * typeAnim)), false);
                }
                ZenyaFont.draw(ctx, textRenderer, CONFIG_TYPES[i],
                        modal.x + 34 + Math.round(typeAnim * 3f), oy + 10, TEXT, true);
                ZenyaFont.drawDetail(ctx, textRenderer, CONFIG_TYPE_DESCRIPTIONS[i],
                        modal.x + 34 + Math.round(typeAnim * 3f), oy + 27, MUTED);
            }
            drawConfigAction(ctx, "Back", modal.x + 20, modal.y + modal.h - 46, 76, 30, false, accent, mx, my);
        } else if (configStep == 3) {
            int cx = modal.x + modal.w / 2;
            ZenyaFont.drawCentered(ctx, textRenderer, "Generate a shareable code?", cx, modal.y + 76, TEXT, true);
            String note = "Anyone with the code can import this config.";
            ZenyaFont.drawDetail(ctx, textRenderer, note,
                    cx - ZenyaFont.detailWidth(textRenderer, note) / 2, modal.y + 101, MUTED);
            int bw = (modal.w - 52) / 2;
            int by = modal.y + modal.h - 58;
            drawConfigAction(ctx, "No", modal.x + 20, by, bw, 34, false, accent, mx, my);
            drawConfigAction(ctx, "Yes", modal.x + 32 + bw, by, bw, 34, true, accent, mx, my);
        } else if (configStep == 4) {
            int cx = modal.x + modal.w / 2;
            // The confirmation mark scales in on its own short curve.
            float mark = easeOutBack(clamp01(configModalProgress * 1.6f));
            float markR = 27f * (0.7f + 0.3f * mark);
            RenderUtil.drawRoundedRect(ctx, cx - markR, modal.y + 89 - markR, markR * 2, markR * 2, markR,
                    0x2450D365, false);
            RenderUtil.drawOutline(ctx, cx - markR, modal.y + 89 - markR, markR * 2, markR * 2, markR, 2f,
                    withAlpha(0xFF50D365, Math.round(255 * clamp01(mark))), false);
            RenderUtil.drawTexture(ctx, cx - 15, modal.y + 74, 30, CONFIG_SAVED_CHECK, 0xFF50D365, 2f, false);
            ZenyaFont.drawCentered(ctx, textRenderer, "“" + trim(configName, 26) + "” was saved.",
                    cx, modal.y + 124, TEXT, true);
            if (!configShareCode.isEmpty()) {
                ZenyaFont.drawDetail(ctx, textRenderer, "SHARE CODE", modal.x + 30, modal.y + 143, MUTED, true);
                RenderUtil.drawRoundedRect(ctx, modal.x + 28, modal.y + 154, modal.w - 56, 38, 8f,
                        themeSurfaceColor(), false);
                RenderUtil.drawOutline(ctx, modal.x + 28, modal.y + 154, modal.w - 56, 38, 8f, 0.75f,
                        withAlpha(accent, 90), false);
                ZenyaFont.draw(ctx, textRenderer, compactCode(configShareCode), modal.x + 40, modal.y + 168, TEXT, true);
                drawConfigAction(ctx, "Copy", modal.x + modal.w - 94, modal.y + 157, 66, 32, false, accent, mx, my);
            } else {
                String plain = "Saved without a share code.";
                ZenyaFont.drawDetail(ctx, textRenderer, plain,
                        cx - ZenyaFont.detailWidth(textRenderer, plain) / 2, modal.y + 151, MUTED);
            }
            drawConfigAction(ctx, "Done", cx - 60, modal.y + modal.h - 52, 120, 32, true, accent, mx, my);
        } else {
            ZenyaFont.drawDetail(ctx, textRenderer, "SHARE CODE", modal.x + 21, modal.y + 66, MUTED, true);
            RenderUtil.drawRoundedRect(ctx, modal.x + 20, modal.y + 82, modal.w - 40, 40, 8f,
                    themeSurfaceColor(), false);
            RenderUtil.drawOutline(ctx, modal.x + 20, modal.y + 82, modal.w - 40, 40, 8f, 1f,
                    withAlpha(accent, 165), false);
            String shown = configImportCode.isEmpty() ? "XCFG2-..."
                    : compactCode(configImportCode) + ((System.currentTimeMillis() / 500) % 2 == 0 ? "_" : "");
            ZenyaFont.draw(ctx, textRenderer, shown, modal.x + 31, modal.y + 97,
                    configImportCode.isEmpty() ? DIM : TEXT, false);
            if (!configStatus.isEmpty()) {
                ZenyaFont.drawCentered(ctx, textRenderer, configStatus, modal.x + modal.w / 2, modal.y + 145,
                        configStatus.startsWith("That") ? DANGER : TEXT, false);
            }
            drawConfigAction(ctx, "Cancel", modal.x + 20, modal.y + modal.h - 50, 82, 32, false, accent, mx, my);
            drawConfigAction(ctx, "Import", modal.x + modal.w - 112, modal.y + modal.h - 50, 92, 32,
                    !configImportCode.isBlank(), accent, mx, my);
        }
        ctx.getMatrices().popMatrix();
    }

    /** Progress pips for the create-config flow. */
    private void drawConfigSteps(DrawContext ctx, Rect modal, int accent) {
        if (configStep < 1 || configStep > 4) return;
        int total = 3;
        int current = Math.min(configStep, total);
        int dot = 6;
        int gap = 5;
        int width = total * dot + (total - 1) * gap;
        int x = modal.x + modal.w - 34 - width;
        int y = modal.y + 34;
        for (int i = 0; i < total; i++) {
            boolean done = i < current;
            int w = done && i == current - 1 ? dot + 6 : dot;
            RenderUtil.drawRoundedRect(ctx, x, y, w, dot, dot / 2f,
                    withAlpha(done ? accent : BORDER, done ? 220 : 110), false);
            x += w + gap;
        }
    }

    /** Config button with a hover animation keyed off its own label and position. */
    private void drawConfigAction(DrawContext ctx, String label, int x, int y, int w, int h,
                                  boolean primary, int accent, int mx, int my) {
        boolean hover = hit(mx, my, x, y, w, h);
        String key = "btn:" + label + x;
        float anim = approach(configHoverProgress.getOrDefault(key, 0f), hover ? 1f : 0f, 18f);
        configHoverProgress.put(key, anim);
        int face = primary
                ? withAlpha(accent, Math.round(165 + anim * 70))
                : blend(themeSurfaceColor(), themeSurfaceHoverColor(), anim);
        RenderUtil.drawRoundedRect(ctx, x, y, w, h, 8f, false,
                verticalGradient(blend(face, 0xFFFFFFFF, 0.05f), blend(face, 0xFF000000, 0.10f)));
        RenderUtil.drawOutline(ctx, x, y, w, h, 8f, 0.8f,
                withAlpha(primary ? accent : BORDER, Math.round(110 + anim * 90)), false);
        ZenyaFont.drawCentered(ctx, textRenderer, label, x + w / 2, y + (h - 9) / 2,
                primary || hover ? TEXT : MUTED, true);
    }

    private Rect configModal(Rect panel, int height) {
        int w = Math.min(410, panel.w - 72);
        return new Rect(panel.x + (panel.w - w) / 2, panel.y + (panel.h - height) / 2, w, height);
    }

    private int configModalHeight() {
        return switch (configStep) {
            case 2 -> 290;
            case 4 -> 290;
            case 5 -> 240;
            default -> 220;
        };
    }

    private void saveCloudConfig(boolean share) {
        boolean saved = ConfigStore.saveAs(configName, configType);
        configStatus = saved ? "Config saved." : "Couldn't save that config.";
        if (!saved) return;
        configShareCode = share ? ConfigStore.generateShareCode() : "";
        if (share && configShareCode.isEmpty()) configStatus = "Saved, but the share code couldn't be created.";
        configStep = 4;
        configModalProgress = 0f;
    }

    private static String compactCode(String code) {
        if (code == null || code.length() <= 38) return code == null ? "" : code;
        return code.substring(0, 22) + "…" + code.substring(code.length() - 12);
    }

    private List<Setting<?>> visibleSettings() {
        List<Setting<?>> out = new ArrayList<>();
        if (settingsModule == null) return out;
        for (Setting<?> setting : settingsModule.getSettings()) if (setting.isVisible()) out.add(setting);
        return out;
    }

    private int settingsContentHeight(int contentWidth) {
        int h = 42 + (settingsModule instanceof ActivatableModule ? 42 : 0);
        for (Setting<?> setting : visibleSettings()) {
            if (setting instanceof SectionSetting) h += moduleSettingHeight(setting, contentWidth);
            else h += moduleSettingHeight(setting, contentWidth) + settingRowGap();
        }
        return h;
    }

    private void updateSlider(double mouseX) {
        if (sliderTarget == null) return;
        double p = Math.max(0, Math.min(1, (mouseX - sliderX) / sliderW));
        Object min = sliderTarget.getMin();
        Object max = sliderTarget.getMax();
        if (!(min instanceof Number lo) || !(max instanceof Number hi)) return;
        double value = lo.doubleValue() + (hi.doubleValue() - lo.doubleValue()) * p;
        if (sliderTarget.getValue() instanceof Integer)
            ((Setting<Integer>) sliderTarget).setValue((int) Math.round(value));
        else if (sliderTarget.getValue() instanceof Float) ((Setting<Float>) sliderTarget).setValue((float) value);
        else if (sliderTarget.getValue() instanceof Double) ((Setting<Double>) sliderTarget).setValue(value);
    }

    private double numericProgress(Setting<?> setting) {
        if (!(setting.getValue() instanceof Number value) || !(setting.getMin() instanceof Number min) || !(setting.getMax() instanceof Number max))
            return 0;
        double range = max.doubleValue() - min.doubleValue();
        return range == 0 ? 0 : Math.max(0, Math.min(1, (value.doubleValue() - min.doubleValue()) / range));
    }

    private Rect frame() {
        int canvasW = designWidth();
        int canvasH = designHeight();
        int margin = canvasW >= 388 && canvasH >= 308 ? 14 : 0;
        int w = Math.min(FRAME_W, Math.max(1, canvasW - margin * 2));
        int h = Math.min(FRAME_H, Math.max(1, canvasH - margin * 2));
        if (frameX == Integer.MIN_VALUE || frameY == Integer.MIN_VALUE) {
            frameX = (canvasW - w) / 2;
            frameY = (canvasH - h) / 2;
        }
        frameX = clamp(frameX, margin, Math.max(margin, canvasW - w - margin));
        frameY = clamp(frameY, margin, Math.max(margin, canvasH - h - margin));
        return new Rect(frameX, frameY, w, h);
    }

    private int dashboardSidebarWidth() {
        return Math.round(SIDEBAR_W - (SIDEBAR_W - 58) * smoothStep(sidebarCollapseProgress));
    }

    private Rect settingsPanel() {
        int canvasW = designWidth();
        int canvasH = designHeight();
        int compactWidth = ZenyaPlus.compactTowerGuiEnabled() ? 408 : 380;
        int w = Math.min(compactSettingsLayout() ? compactWidth : 525, Math.max(1, canvasW - 32));
        int desired = compactSettingsLayout() ? 58 + settingsContentHeight(w - 40) : 438;
        int h = Math.min(desired, Math.max(1, canvasH - 32));
        return new Rect((canvasW - w) / 2, (canvasH - h) / 2, w, h);
    }

    private Rect keyboardPanel() {
        int canvasW = designWidth();
        int canvasH = designHeight();
        int w = Math.min(820, Math.max(1, canvasW - 24));
        int h = Math.min(360, Math.max(1, canvasH - 24));
        return new Rect((canvasW - w) / 2, (canvasH - h) / 2, w, h);
    }

    private float interfaceScale() {
        float layoutScale = ZenyaPlus.compactTowerGuiEnabled() ? COMPACT_TOWER_SIZE_SCALE
                : ZenyaPlus.towerGuiEnabled() ? TOWER_SIZE_SCALE : 1f;
        double gameScale = client == null || client.getWindow() == null
                ? 1.0 : client.getWindow().getScaleFactor();
        // Screen coordinates shrink when Minecraft's GUI Scale increases.
        // Compensating here keeps Frost's physical size stable while retaining
        // Frost's own GUI Scale setting as the only user-facing size control.
        // Windowed keeps compact, capped columns, while still honoring the
        // user-selected GUI Scale for the overall interface size.
        return PHYSICAL_PIXEL_SCALE * layoutScale * ZenyaPlus.guiScale()
                / (float) Math.max(1.0, gameScale);
    }

    private int designWidth() {
        return Math.round(width / interfaceScale());
    }

    private int designHeight() {
        return Math.round(height / interfaceScale());
    }

    /**
     * DrawContext transforms a scissor through its current matrix.  These are
     * design-space coordinates because the Frost scale/entrance translation is
     * already on that matrix.  Converting them here a second time clips the
     * deferred text layer while leaving immediate panel geometry visible.
     */
    private void enableContentScissor(DrawContext context, float left, float top, float right, float bottom) {
        int x1 = (int)Math.floor(left);
        int y1 = (int)Math.floor(top);
        int x2 = (int)Math.ceil(right);
        int y2 = (int)Math.ceil(bottom);
        context.enableScissor(x1, y1, Math.max(x1 + 1, x2), Math.max(y1 + 1, y2));
    }

    private int accent(int index) {
        return Themes.animatedAccent(index);
    }

    private Rect configPanel() {
        int canvasW = designWidth();
        int canvasH = designHeight();
        int w = Math.min(720, Math.max(1, canvasW - 28));
        int h = Math.min(430, Math.max(1, canvasH - 28));
        return new Rect((canvasW - w) / 2, (canvasH - h) / 2, w, h);
    }

    private static int themeSurfaceColor() {
        return Themes.sharedGlassSurface(0f, false);
    }

    private static int themeSurfaceHoverColor() {
        return Themes.sharedGlassSurface(0.12f, true);
    }

    /** Draws the translucent white/black film over the blurred world framebuffer. */
    private void drawGlassSurface(DrawContext ctx, float x, float y, float w, float h,
                                  float radius, int tint, float phase) {
        if (GuiSettings.compactTowerGuiEnabled()) {
            // Compact Tower deliberately avoids translucent/morphing sheets.
            // A single cached blur softens the world, then an opaque charcoal
            // film makes every label readable and stable.
            if (GuiSettings.panelBlurEnabled())
                RenderUtil.drawBlur(ctx, x, y, w, h, radius, 1.35f, false);
            RenderUtil.drawRoundedRect(ctx, x, y, w, h, radius, 0xFF090C12, false);
            RenderUtil.drawOutline(ctx, x, y, w, h, radius, .8f,
                    withAlpha(blend(BORDER, tint, .30f), 180), false);
            return;
        }
        com.zenya.module.modules.client.Themes themes = com.zenya.module.modules.client.Themes.getInstance();
        int film = themes.glassFilmArgb();
        int base = themeSurfaceColor();
        if (com.zenya.module.modules.client.GuiSettings.whitePanelFrostEnabled()) {
            float frost = themes.whiteFrostOpacity() / 45.0f;
            base = blend(base, 0xFFF4FAFF, 0.18f + frost * 0.24f);
        } else if (com.zenya.module.modules.client.GuiSettings.blackPanelFrostEnabled()) {
            base = blend(base, 0xFF020407, 0.34f);
        }
        if (com.zenya.module.modules.client.GuiSettings.milkyBlurEnabled()) {
            base = blend(base, 0xFFEAF4FC, 0.30f);
        }
        java.awt.Color tintColor = themes.glassTintColor();
        int tintArgb = 0xFF000000 | (tintColor.getRed() << 16) | (tintColor.getGreen() << 8) | tintColor.getBlue();
        // Use the configured opacity directly instead of the old tiny derived
        // alpha, which made Glass Tint appear to do nothing.
        int surface = blend(base, tintArgb, themes.glassTintStrength());
        if (GuiSettings.panelBlurEnabled()) {
            RenderUtil.drawBlur(ctx, x, y, w, h, radius, Themes.glassBlurStrength() * 2.6f, false);
        }
        if (!"Standard".equalsIgnoreCase(Themes.glassStyle())) {
            float squirt = "Morph Glass".equalsIgnoreCase(Themes.glassStyle()) ? 1.35f : 1.0f;
            RenderUtil.drawLiquidGlass(ctx, x, y, w, h, squirt,
                    "Morph Glass".equalsIgnoreCase(Themes.glassStyle()) ? 7.5f : 4.5f,
                    radius, withAlpha(surface, 185), false);
        }
        // A restrained moving film keeps Morph/Liquid Glass alive without
        // washing the entire panel in the accent color.
        int movingFilm = themes.liquidMorphColor(phase, tintArgb);
        surface = blend(surface, movingFilm, "Standard".equals(themes.glassStyle()) ? 0f : 0.12f);
        int alpha = Math.round((com.zenya.module.modules.client.GuiSettings.whitePanelFrostEnabled()
                ? Math.max(132, 208 - themes.whiteFrostOpacity() * 2)
                : 196) * com.zenya.module.modules.client.GuiSettings.panelAlphaScale());
        if (themes.mixedColorsEnabled()) {
            int accent = ZenyaPlus.getAccentARGB();
            float wave = 0.5f + 0.5f * (float)Math.sin(System.nanoTime() * 0.00000000065 + phase * 4.0f);
            int topLeft = blend(surface, accent, 0.20f + wave * 0.08f);
            int topRight = blend(surface, accent, 0.07f + wave * 0.03f);
            int bottomLeft = blend(surface, tintArgb, 0.08f);
            RenderUtil.drawRoundedRect(ctx, x, y, w, h, radius, false,
                    withAlpha(topLeft, alpha), withAlpha(topRight, alpha),
                    withAlpha(surface, alpha), withAlpha(bottomLeft, alpha));
        } else RenderUtil.drawRoundedRect(ctx, x, y, w, h, radius, withAlpha(surface, alpha), false);
        int sheen = com.zenya.module.modules.client.GuiSettings.whitePanelFrostEnabled()
                ? 0x50FFFFFF : 0x281A2633;
        RenderUtil.drawOutline(ctx, x, y, w, h, radius, 0.8f, sheen, false);
    }

    /** A selected navigation row on the dashboard's shared glass sheet. */
    private void drawInsetGlass(DrawContext ctx, float x, float y, float w, float h,
                                float radius, int color) {
        RenderUtil.drawRoundedRect(ctx, x, y, w, h, radius,
                withAlpha(themeSurfaceColor(), 118), false);
        RenderUtil.drawRoundedRect(ctx, x, y + 7, 2, h - 14, 1f, withAlpha(color, 230), false);
        RenderUtil.drawOutline(ctx, x, y, w, h, radius, 0.8f, withAlpha(BORDER, 72), false);
    }

    private static float clamp01(float value) {
        return Math.max(0f, Math.min(1f, value));
    }

    private static float easeOutBack(float value) {
        float t = clamp01(value) - 1f;
        float overshoot = 1.18f;
        return 1f + (overshoot + 1f) * t * t * t + overshoot * t * t;
    }

    /** Restrained blue edge for the solid panel style. */
    private void drawAnimatedGlassBorder(DrawContext ctx, float x, float y, float w, float h,
                                         float radius, int color, float phase) {
        if (GuiSettings.compactTowerGuiEnabled()) {
            RenderUtil.drawOutline(ctx, x, y, w, h, radius, .85f,
                    withAlpha(blend(BORDER, color, .38f), 190), false);
            return;
        }
        int animated = com.zenya.module.modules.client.Themes.liquidMorphColor(phase, color);
        int alpha = Math.max(24, Math.min(180, Math.round(100f
                * (0.45f + com.zenya.module.modules.client.Themes.glassBorderGlow()))));
        RenderUtil.drawOutline(ctx, x, y, w, h, radius, 0.85f, withAlpha(animated, alpha), false);
    }

    private void drawGlassLine(DrawContext ctx, float x, float y, float w, float h, int color, float phase) {
        RenderUtil.drawRoundedRect(ctx, x, y, w, h, Math.min(w, h) / 2f, withAlpha(color, 72), false);
    }

    private String trim(String value, int maxWidth) {
        if (value == null) return "";
        if (ZenyaFont.width(textRenderer, value) <= maxWidth) return value;
        String result = value;
        while (!result.isEmpty() && ZenyaFont.width(textRenderer, result + "…") > maxWidth) result = backspace(result);
        return result + "…";
    }

    private static int multiplyAlpha(int color, float alpha) {
        int a = Math.round(((color >>> 24) & 0xFF) * clamp01(alpha));
        return (a << 24) | (color & 0xFFFFFF);
    }

    /** Top-to-bottom gradient laid out on the rect pipeline's 3x3 colour grid. */
    private static int[] verticalGradient(int top, int bottom) {
        int middle = blend(top, bottom, 0.5f);
        return new int[]{top, top, top, middle, middle, middle, bottom, bottom, bottom};
    }

    /** Vertical band that fades to {@code edge} at the top and bottom. */
    /** Left-to-right fade, used for rules and progress accents. */
    private static int[] horizontalFade(int start, int end) {
        int middle = blend(start, end, 0.5f);
        return new int[]{start, middle, end, start, middle, end, start, middle, end};
    }

    private static int[] verticalFade(int edge, int center) {
        return new int[]{edge, edge, edge, center, center, center, edge, edge, edge};
    }

    /** Frame-rate independent exponential approach used by every GUI animation. */
    private float approach(float current, float target, float speed) {
        if (!ZenyaPlus.animationsEnabled()) return target;
        float next = current + (target - current) * (1f - (float) Math.exp(-speed * frameDelta));
        return Math.abs(target - next) < 0.001f ? target : next;
    }

    /** Pill switch whose knob stretches while it travels and glows when active. */
    private void drawToggleSwitch(DrawContext ctx, float x, float y, float w, float h,
                                  float toggle, int accent, float alpha) {
        float eased = easeOutCubic(toggle);
        int track = blend(0xFF2A3644, withAlpha(accent, 255), eased);
        RenderUtil.drawRoundedRect(ctx, x, y, w, h, h / 2f, false,
                verticalGradient(multiplyAlpha(blend(track, 0xFFFFFFFF, 0.10f), alpha),
                        multiplyAlpha(blend(track, 0xFF000000, 0.14f), alpha)));
        if (eased > 0.02f) {
            RenderUtil.drawOutline(ctx, x - 1, y - 1, w + 2, h + 2, h / 2f + 1f, 1f,
                    multiplyAlpha(withAlpha(accent, Math.round(72f * eased)), alpha), false);
        }
        RenderUtil.drawOutline(ctx, x, y, w, h, h / 2f, 0.7f,
                multiplyAlpha(withAlpha(0xFFFFFFFF, 14 + Math.round(20f * eased)), alpha), false);
        float knob = h - 4f;
        float stretch = knob * 0.45f * (4f * toggle * (1f - toggle));
        float knobW = knob + stretch;
        float knobX = x + 2f + (w - 4f - knobW) * eased;
        RenderUtil.drawRoundedRect(ctx, knobX, y + 2f, knobW, knob, knob / 2f, false,
                verticalGradient(multiplyAlpha(0xFFFFFFFF, alpha),
                        multiplyAlpha(blend(0xFFCDD6E0, 0xFFF4F7FA, eased), alpha)));
    }

    private record WindowedNotice(Module module, boolean enabled, long createdAt) {
    }

    private record Rect(int x, int y, int w, int h) {
    }
}
