package dev.celeste.hud;

import dev.celeste.CelesteClient;
import dev.celeste.config.InterfaceConfig;
import dev.celeste.gui.model.GuiCatalog;
import dev.celeste.gui.model.GuiModule;
import dev.celeste.gui.model.GuiSetting;
import dev.celeste.media.MediaPlaybackSnapshot;
import dev.celeste.media.MediaArtwork;
import dev.celeste.media.SystemMediaService;
import dev.celeste.rotation.Rotation;
import dev.celeste.rotation.RotationManager;
import dev.celeste.render.GuiRenderer;
import dev.celeste.render.GuiTextures;
import dev.celeste.render.RenderUtil;
import dev.celeste.render.font.Fonts;
import java.util.Locale;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;

import net.minecraft.client.util.InputUtil;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.joml.Vector4f;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Properties;

/** Owns HUD widget state and supplies both editor previews and the live overlay. */
public final class HudManager {
    private static final Identifier LAYER_ID = Identifier.of(CelesteClient.MOD_ID, "hud_elements");
    private static final Identifier MEDIA_PREVIOUS_ICON = Identifier.of(CelesteClient.MOD_ID,
        "textures/gui/icons/media_previous.png");
    private static final Identifier MEDIA_PLAY_ICON = Identifier.of(CelesteClient.MOD_ID,
        "textures/gui/icons/media_play.png");
    private static final Identifier MEDIA_PAUSE_ICON = Identifier.of(CelesteClient.MOD_ID,
        "textures/gui/icons/media_pause.png");
    private static final Identifier MEDIA_NEXT_ICON = Identifier.of(CelesteClient.MOD_ID,
        "textures/gui/icons/media_next.png");
    private static final Identifier MEDIA_SHUFFLE_ICON = Identifier.of(CelesteClient.MOD_ID,
        "textures/gui/icons/media_shuffle.png");
    private static final float[] MEDIA_BUTTON_CENTERS = {58.0f, 95.0f, 132.0f, 164.0f};
    private static final HudManager INSTANCE = new HudManager();
    private static final Color TEXT = color(250, 244, 250, 255);
    private static final Color MUTED = color(173, 158, 174, 255);
    private static final Color ACCENT = color(255, 43, 143, 255);
    private static final Color BACKGROUND_TOP = color(31, 18, 31, 244);
    private static final Color BACKGROUND_BOTTOM = color(14, 10, 17, 249);
    private static final Color BACKGROUND_HOVER_TOP = color(46, 27, 44, 246);
    private static final Color BACKGROUND_HOVER_BOTTOM = color(22, 15, 24, 250);

    private final List<HudElementState> elements = new ArrayList<>();
    private final HudTargetTracker targetTracker = HudTargetTracker.getInstance();
    private final Path layoutFile = FabricLoader.getInstance().getConfigDir().resolve("celeste").resolve("hud-layout.properties");
    private final float[] mediaButtonHover = new float[4];
    private float renderedMediaProgress;
    private float renderedMediaArtworkOpacity;
    private float renderedMediaPlaying;
    private float renderedMediaShuffle;
    private long lastPresentationUpdate;
    private boolean initialized;
    // HUD selection state
    private boolean isSelecting;
    private float selectionStartX;
    private float selectionStartY;
    private float selectionEndX;
    private float selectionEndY;
    private final List<HudElementState> selectedElements = new ArrayList<>();

      private HudManager() {
          elements.add(new HudElementState(HudElementType.WATERMARK, 8, 8, true, false));
          elements.add(new HudElementState(HudElementType.COORDINATES, 8, 44, true, false));
          elements.add(new HudElementState(HudElementType.FPS, 8, 80, false, false));
          elements.add(new HudElementState(HudElementType.TPS, 80, 80, false, false));
          elements.add(new HudElementState(HudElementType.ARRAYLIST, 8, 113, false, false));
          elements.add(new HudElementState(HudElementType.TARGET_HUD, 218, 134, false, false));
          elements.add(new HudElementState(HudElementType.EFFECTS, 8, 182, false, false));
          elements.add(new HudElementState(HudElementType.ARMOR, 218, 188, false, false));
          elements.add(new HudElementState(HudElementType.KEYBINDS, 8, 238, false, false));
          elements.add(new HudElementState(HudElementType.COOLDOWNS, 218, 232, false, false));
          elements.add(new HudElementState(HudElementType.SPOTIFY, 218, 278, false, false));
          elements.add(new HudElementState(HudElementType.SILENT_ROTATION, 8, 8, true, false));
         isSelecting = false;
     }

    public static HudManager getInstance() {
        return INSTANCE;
    }

    /** Call during client initialization. Repeated calls are harmless. */
    public synchronized void initialize() {
        if (initialized) {
            return;
        }
        loadLayout();
        initialized = true;
        HudElementRegistry.addLast(LAYER_ID, (context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.currentScreen == null) {
                render(context, -1, -1, false, null, false);
            } else if (client.currentScreen instanceof ChatScreen) {
                int mouseX = Math.round((float) (client.mouse.getX()
                    * client.getWindow().getScaledWidth() / Math.max(1, client.getWindow().getWidth())));
                int mouseY = Math.round((float) (client.mouse.getY()
                    * client.getWindow().getScaledHeight() / Math.max(1, client.getWindow().getHeight())));
                render(context, mouseX, mouseY, false, null, true);
            }
        });
    }

    public List<HudElementState> elements() {
        return List.copyOf(elements);
    }

    public HudElementState state(HudElementType type) {
        return elements.stream().filter(element -> element.type() == type).findFirst().orElseThrow();
    }

    public void toggle(HudElementType type) {
        HudElementState state = state(type);
        boolean enabled = !state.enabled();
        state.setEnabled(enabled);
        GuiModule module = moduleFor(type);
        if (module != null) {
            module.setEnabled(enabled);
        }
        saveLayout();
    }

    /** Makes the module switch authoritative for the three module-backed widgets. */
    public void synchronizeModuleBackedElements() {
        for (HudElementType type : List.of(
            HudElementType.FPS, HudElementType.WATERMARK, HudElementType.ARRAYLIST)) {
            GuiModule module = moduleFor(type);
            if (module != null) {
                state(type).setEnabled(module.enabled());
            }
        }
        saveLayout();
    }

    private static GuiModule moduleFor(HudElementType type) {
        String name = switch (type) {
            case FPS -> "FPS Counter";
            case WATERMARK -> "Watermark";
            case ARRAYLIST -> "Array List";
            default -> null;
        };
        if (name == null) {
            return null;
        }
        return GuiCatalog.modules().stream()
            .filter(module -> module.name().equals(name))
            .findFirst().orElse(null);
    }

    /** Restarts the restrained entrance used when opening the editor. */
    public void beginEditorSession() {
        for (HudElementState state : elements) {
            state.restartEntrance();
        }
        Arrays.fill(mediaButtonHover, 0.0f);
        renderedMediaArtworkOpacity = 0.0f;
        renderedMediaPlaying = 0.0f;
        renderedMediaShuffle = 0.0f;
        lastPresentationUpdate = 0L;
    }

    public void releaseBlurCapture() {
        RenderUtil.releaseBlur();
    }

    public synchronized void saveLayout() {
        Properties values = new Properties();
        for (HudElementState state : elements) {
            String prefix = state.type().name().toLowerCase(Locale.ROOT) + ".";
            values.setProperty(prefix + "enabled", Boolean.toString(state.enabled()));
            values.setProperty(prefix + "x", Float.toString(state.x()));
            values.setProperty(prefix + "y", Float.toString(state.y()));
        }
        try {
            Files.createDirectories(layoutFile.getParent());
            try (OutputStream output = Files.newOutputStream(layoutFile)) {
                values.store(output, "Celeste HUD layout");
            }
        } catch (IOException ignored) {
        }
    }

    private void loadLayout() {
        if (!Files.exists(layoutFile)) {
            return;
        }
        Properties values = new Properties();
        try (InputStream input = Files.newInputStream(layoutFile)) {
            values.load(input);
            for (HudElementState state : elements) {
                String prefix = state.type().name().toLowerCase(Locale.ROOT) + ".";
                state.setEnabled(Boolean.parseBoolean(values.getProperty(prefix + "enabled", Boolean.toString(state.enabled()))));
                float x = parseFloat(values.getProperty(prefix + "x"), state.x());
                float y = parseFloat(values.getProperty(prefix + "y"), state.y());
                state.moveImmediately(x, y);
            }
        } catch (IOException ignored) {
        }
    }

    public HudElementState hit(double mouseX, double mouseY) {
        for (int index = elements.size() - 1; index >= 0; index--) {
            HudElementState state = elements.get(index);
            if (state.enabled() && state.contains(mouseX, mouseY)) {
                return state;
            }
        }
        return null;
    }

    /** Runs a media transport action when a visible control is clicked. */
    public boolean handleMediaClick(double mouseX, double mouseY) {
        HudElementState media = state(HudElementType.SPOTIFY);
        if (!media.enabled() || !media.contains(mouseX, mouseY)) {
            return false;
        }
        float localX = (float) mouseX - media.displayX();
        float localY = (float) mouseY - media.displayY();
        if (localY < 57.0f || localY > 77.0f) {
            return false;
        }

        int button = -1;
        for (int index = 0; index < MEDIA_BUTTON_CENTERS.length; index++) {
            if (Math.abs(localX - MEDIA_BUTTON_CENTERS[index]) <= 14.0f) {
                button = index;
                break;
            }
        }
        if (button < 0) {
            return false;
        }

        SystemMediaService service = SystemMediaService.getInstance();
        MediaPlaybackSnapshot snapshot = service.snapshot();
        switch (button) {
            case 0 -> {
                if (snapshot.canPrevious()) service.previous();
            }
            case 1 -> {
                if (snapshot.canToggle()) service.togglePlayback();
            }
            case 2 -> {
                if (snapshot.canNext()) service.next();
            }
            case 3 -> {
                if (snapshot.canShuffle()) service.toggleShuffle();
            }
            default -> {
            }
        }
        return true;
    }

    /** Keeps persisted absolute positions reachable after GUI-scale or window-size changes. */
    public boolean clampToViewport(int viewportWidth, int viewportHeight) {
        boolean changed = false;
        for (HudElementState state : elements) {
            float maximumX = Math.max(0.0f, viewportWidth - state.width());
            float maximumY = Math.max(0.0f, viewportHeight - state.height());
            float safeX = Float.isFinite(state.x()) ? Math.max(0.0f, Math.min(maximumX, state.x())) : 0.0f;
            float safeY = Float.isFinite(state.y()) ? Math.max(0.0f, Math.min(maximumY, state.y())) : 0.0f;
            if (safeX != state.x() || safeY != state.y()) {
                state.moveTo(safeX, safeY);
                changed = true;
            }
        }
        return changed;
    }

    public void renderEditor(DrawContext context, int mouseX, int mouseY, HudElementState dragging) {
        render(context, mouseX, mouseY, true, dragging, false);
    }

    private void render(DrawContext context, int mouseX, int mouseY, boolean editor, HudElementState dragging,
                        boolean chatMediaMode) {
        if (clampToViewport(context.getScaledWindowWidth(), context.getScaledWindowHeight())) {
            // A GUI-scale/window change may otherwise leave the persisted copy
            // offscreen again on the next launch. This branch runs only when a
            // position actually changes, never once per frame.
            saveLayout();
        }
        MatrixStack matrices = RenderUtil.matrices();
        matrices.loadIdentity();
        GuiRenderer.getInstance().clearScissors();

        for (HudElementState state : elements) {
            boolean presentationVisible = !chatMediaMode || state.type() == HudElementType.SPOTIFY;
            boolean interactive = editor || (chatMediaMode && state.type() == HudElementType.SPOTIFY);
            boolean hovered = interactive && state.enabled() && state.contains(mouseX, mouseY);
            state.updateVisuals(hovered, state == dragging, presentationVisible);
        }

        HudElementState targetState = state(HudElementType.TARGET_HUD);
        boolean targetPresentationVisible = !chatMediaMode;
        HudTargetTracker.Presentation targetPresentation = targetState.visuallyPresent(targetPresentationVisible)
            ? targetTracker.presentation(MinecraftClient.getInstance(), editor)
            : null;

        // One explicit world capture is shared by every HUD surface this frame.
        // Do not run the full-screen blur chain for an enabled Target HUD that
        // currently has no target and therefore draws no panel.
        boolean hasVisibleSurface = editor || elements.stream().anyMatch(state -> {
            boolean presentationVisible = !chatMediaMode || state.type() == HudElementType.SPOTIFY;
            return state.visuallyPresent(presentationVisible)
                && (state.type() != HudElementType.TARGET_HUD || targetPresentation != null);
        });
        if (hasVisibleSurface) {
            RenderUtil.captureBlur();
        }
        for (HudElementState state : elements) {
            boolean presentationVisible = !chatMediaMode || state.type() == HudElementType.SPOTIFY;
            boolean interactive = editor || (chatMediaMode && state.type() == HudElementType.SPOTIFY);
            boolean hovered = interactive && state.enabled() && state.contains(mouseX, mouseY);
            if (!state.visuallyPresent(presentationVisible)) {
                continue;
            }
            drawWidget(context, matrices, state, hovered, state == dragging, mouseX, mouseY, editor,
                interactive, targetPresentation);
        }
    }

    private void drawWidget(DrawContext context, MatrixStack matrices, HudElementState state, boolean hovered,
                            boolean dragging, int mouseX, int mouseY, boolean editor, boolean interactive,
                            HudTargetTracker.Presentation frameTarget) {
        float visibility = state.visibility();
        HudTargetTracker.Presentation targetPresentation = null;
        float targetVisibility = 1.0f;
        if (state.type() == HudElementType.TARGET_HUD) {
            targetPresentation = frameTarget;
            if (targetPresentation == null) {
                return;
            }
            targetVisibility = editor ? 1.0f : targetPresentation.visibility();
            visibility *= targetVisibility;
            if (visibility <= 0.003f) {
                return;
            }
        }
        float x = state.displayX();
        float y = state.displayY() + (1.0f - state.visibility()) * 4.0f
            + (state.type() == HudElementType.TARGET_HUD ? (1.0f - targetVisibility) * 3.0f : 0.0f);
        float width = state.width();
        float height = state.height();
        float hover = state.hoverProgress();
        float drag = state.dragProgress();
        float scale = (0.965f + state.visibility() * 0.035f)
            * (state.type() == HudElementType.TARGET_HUD ? 0.96f + targetVisibility * 0.04f : 1.0f)
            * (1.0f + hover * 0.012f + drag * 0.012f);
        float centerX = x + width / 2.0f;
        float centerY = y + height / 2.0f;

        matrices.push();
        matrices.translate(centerX, centerY, 0.0f);
        matrices.scale(scale, scale, 1.0f);
        matrices.translate(-centerX, -centerY, 0.0f);

        Color top = withAlpha(blend(BACKGROUND_TOP, BACKGROUND_HOVER_TOP, hover), visibility);
        Color bottom = withAlpha(blend(BACKGROUND_BOTTOM, BACKGROUND_HOVER_BOTTOM, hover), visibility);
        RenderUtil.BLUR_RECT.draw(matrices, x, y, width, height, new Vector4f(9),
            top, top, bottom, bottom, InterfaceConfig.glassTintMix());
        if (editor && (hover > 0.015f || dragging)) {
            float indicatorWidth = 18.0f + 10.0f * drag;
            RenderUtil.RECT.draw(matrices, centerX - indicatorWidth / 2.0f, y + 2.5f,
                indicatorWidth, 1.5f, 0.75f, withAlpha(ACCENT, visibility * Math.max(hover, drag) * 0.78f));
        }

         switch (state.type()) {
             case WATERMARK -> drawWatermark(matrices, x, y, width, visibility);
             case COORDINATES -> drawCoordinates(matrices, x, y, width, visibility);
             case TARGET_HUD -> drawTarget(matrices, x, y, width, visibility, targetPresentation);
             case EFFECTS -> drawEffects(matrices, x, y, width, visibility);
             case ARMOR -> drawArmor(matrices, x, y, visibility);
             case KEYBINDS -> drawKeybinds(matrices, x, y, width, visibility);
             case COOLDOWNS -> drawCooldowns(matrices, x, y, width, visibility);
             case ARRAYLIST -> drawArraylist(matrices, x, y, width, visibility);
             case TPS -> drawMetric(matrices, x, y, width, "TPS",
                 ServerTickRateTracker.getInstance().formatted(MinecraftClient.getInstance().world), visibility);
             case FPS -> drawMetric(matrices, x, y, width, "FPS", String.valueOf(MinecraftClient.getInstance().getCurrentFps()), visibility);
             case SPOTIFY -> drawMedia(matrices, x, y, width, visibility, mouseX, mouseY, interactive);
             case SILENT_ROTATION -> drawSilentRotation(matrices, x, y, width, visibility);
         }
        matrices.pop();
    }

    private void drawWatermark(MatrixStack matrices, float x, float y, float width, float opacity) {
        MinecraftClient client = MinecraftClient.getInstance();
        String player = client.getSession() == null ? "Player" : client.getSession().getUsername();
        String uid = Integer.toUnsignedString(player.toLowerCase(Locale.ROOT).hashCode(), 36).toUpperCase(Locale.ROOT);
        if (uid.length() > 6) {
            uid = uid.substring(0, 6);
        }
        Fonts.semibold().drawCenteredText(matrices, "Celeste Client", x + width / 2.0f, y + 5, 8.0f, withAlpha(TEXT, opacity));
        Fonts.regular().drawCenteredText(matrices, "UID " + uid, x + width / 2.0f, y + 18, 5.6f, withAlpha(MUTED, opacity));
    }

    private void drawCoordinates(MatrixStack matrices, float x, float y, float width, float opacity) {
        MinecraftClient client = MinecraftClient.getInstance();
        String value = client.player == null ? "0, 0, 0" : String.format(Locale.ROOT, "%d, %d, %d",
            (int) Math.floor(client.player.getX()), (int) Math.floor(client.player.getY()), (int) Math.floor(client.player.getZ()));
        Fonts.regular().drawCenteredText(matrices, "XYZ", x + width / 2.0f, y + 4, 5.6f, withAlpha(MUTED, opacity));
        Fonts.semibold().drawCenteredText(matrices, value, x + width / 2.0f, y + 15, 7.6f, withAlpha(TEXT, opacity));
    }

    private void drawTarget(MatrixStack matrices, float x, float y, float width, float opacity,
                            HudTargetTracker.Presentation presentation) {
        float content = presentation.contentProgress();
        float headScale = 0.90f + content * 0.10f + presentation.hurtPulse() * 0.025f;
        float headX = x + 7.0f;
        float headY = y + 9.0f;
        float headSize = 26.0f;
        float headCenterX = headX + headSize * 0.5f;
        float headCenterY = headY + headSize * 0.5f;
        Color contentText = withAlpha(TEXT, opacity * content);
        Color contentMuted = withAlpha(MUTED, opacity * content);

        matrices.push();
        matrices.translate(headCenterX, headCenterY, 0.0f);
        matrices.scale(headScale, headScale, 1.0f);
        matrices.translate(-headCenterX, -headCenterY, 0.0f);
        RenderUtil.RECT.draw(matrices, headX, headY, headSize, headSize, 6.0f,
            color(53, 30, 50, Math.round(224 * opacity * content)));
        if (presentation.entity() instanceof AbstractClientPlayerEntity player) {
            Identifier skin = player.getSkin().body().texturePath();
            RenderUtil.TEXTURE_RECT.draw(matrices, headX + 1, headY + 1, 24, 24, new Vector4f(5),
                withAlpha(Color.WHITE, opacity * content), 8.0f / 64.0f, 8.0f / 64.0f,
                8.0f / 64.0f, 8.0f / 64.0f, GuiTextures.view(skin), GuiTextures.nearest(), true);
            RenderUtil.TEXTURE_RECT.draw(matrices, headX + 1, headY + 1, 24, 24, new Vector4f(5),
                withAlpha(Color.WHITE, opacity * content), 40.0f / 64.0f, 8.0f / 64.0f,
                8.0f / 64.0f, 8.0f / 64.0f, GuiTextures.view(skin), GuiTextures.nearest(), true);
        } else {
            String initial = presentation.name().isEmpty()
                ? "?" : presentation.name().substring(0, 1).toUpperCase(Locale.ROOT);
            float initialY = headY + (headSize - Fonts.bold().height(9.0f)) * 0.5f;
            Fonts.bold().drawCenteredText(matrices, initial, headCenterX, initialY, 9.0f,
                withAlpha(ACCENT, opacity * content));
        }
        matrices.pop();

        float textX = x + 40.0f;
        float right = x + width - 8.0f;
        String healthText = formatHealth(presentation.health());
        float healthTextWidth = Fonts.bold().width(healthText, 6.4f);
        float availableNameWidth = Math.max(18.0f, right - healthTextWidth - 4.0f - textX);
        String name = trimToWidth(presentation.name(), availableNameWidth, 7.2f);
        Fonts.semibold().draw(matrices, name, textX, y + 7.0f, 7.2f, contentText);
        Fonts.bold().draw(matrices, healthText, right - healthTextWidth, y + 7.5f, 6.4f,
            withAlpha(ACCENT, opacity * content));

        String detail = presentation.preview()
            ? "Live combat preview"
            : String.format(Locale.ROOT, "%.1fm away", presentation.distance());
        Fonts.regular().draw(matrices, detail, textX, y + 20.0f, 5.6f, contentMuted);

        float trackY = y + 32.0f;
        float trackWidth = Math.max(1.0f, right - textX);
        RenderUtil.RECT.draw(matrices, textX, trackY, trackWidth, 3.0f, 1.5f,
            color(61, 48, 62, Math.round(205 * opacity * content)));
        float healthRatio = Math.max(0.0f, Math.min(1.0f, presentation.health() / presentation.maxHealth()));
        float healthWidth = trackWidth * healthRatio;
        Color healthColor = blend(ACCENT, Color.WHITE, presentation.hurtPulse() * 0.22f);
        if (healthWidth > 0.01f) {
            RenderUtil.RECT.draw(matrices, textX, trackY, healthWidth, 3.0f, 1.5f,
                withAlpha(healthColor, opacity * content));
        }
        float absorptionRatio = Math.max(0.0f,
            Math.min(1.0f - healthRatio, presentation.absorption() / presentation.maxHealth()));
        float absorptionWidth = trackWidth * absorptionRatio;
        if (absorptionWidth > 0.01f) {
            RenderUtil.RECT.draw(matrices, textX + healthWidth, trackY, absorptionWidth, 3.0f, 1.5f,
                color(255, 220, 81, Math.round(255 * opacity * content)));
        }
    }

    private static String trimToWidth(String value, float maximumWidth, float size) {
        String text = value == null ? "" : value;
        if (Fonts.semibold().width(text, size) <= maximumWidth) {
            return text;
        }
        String suffix = "...";
        while (!text.isEmpty() && Fonts.semibold().width(text + suffix, size) > maximumWidth) {
            text = text.substring(0, text.length() - 1);
        }
        return text + suffix;
    }

    private static String formatHealth(float value) {
        return Math.abs(value - Math.round(value)) < 0.05f
            ? Integer.toString(Math.round(value))
            : String.format(Locale.ROOT, "%.1f", value);
    }

    private void drawEffects(MatrixStack matrices, float x, float y, float width, float opacity) {
        MinecraftClient client = MinecraftClient.getInstance();
        Fonts.semibold().drawCenteredText(matrices, "Effects", x + width / 2.0f, y + 6, 7.4f, withAlpha(TEXT, opacity));
        String value = "No active effects";
        if (client.player != null && !client.player.getStatusEffects().isEmpty()) {
            value = client.player.getStatusEffects().stream().limit(2).map(this::effectName).reduce((a, b) -> a + ", " + b).orElse(value);
        }
        Fonts.regular().drawCenteredText(matrices, trim(value, 29), x + width / 2.0f, y + 24, 6.2f, withAlpha(MUTED, opacity));
    }

    private String effectName(StatusEffectInstance effect) {
        return effect.getEffectType().value().getName().getString();
    }

    private void drawArmor(MatrixStack matrices, float x, float y, float opacity) {
        MinecraftClient client = MinecraftClient.getInstance();
        EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        String[] labels = {"H", "C", "L", "B"};
        for (int index = 0; index < slots.length; index++) {
            float itemX = x + 10 + index * 34;
            ItemStack stack = client.player == null ? ItemStack.EMPTY : client.player.getEquippedStack(slots[index]);
            String durability = stack.isEmpty() ? "—" : stack.isDamageable()
                ? Math.max(0, Math.round((stack.getMaxDamage() - stack.getDamage()) * 100.0f / stack.getMaxDamage())) + "%"
                : "100%";
            Fonts.semibold().drawCenteredText(matrices, labels[index], itemX + 8, y + 7, 7.5f,
                withAlpha(stack.isEmpty() ? MUTED : TEXT, opacity));
            Fonts.regular().drawCenteredText(matrices, durability, itemX + 8, y + 21, 5.4f, withAlpha(MUTED, opacity));
        }
    }

    private void drawKeybinds(MatrixStack matrices, float x, float y, float width, float opacity) {
        Fonts.semibold().drawCenteredText(matrices, "Keybinds", x + width / 2.0f, y + 6, 7.4f, withAlpha(TEXT, opacity));
        List<String> bound = GuiCatalog.modules().stream()
            .flatMap(module -> module.settings().stream()
                .filter(GuiSetting.Keybind.class::isInstance)
                .map(GuiSetting.Keybind.class::cast)
                .filter(keybind -> keybind.keyCode() != GLFW.GLFW_KEY_UNKNOWN)
                .map(keybind -> module.name() + "  [" + keyName(keybind.keyCode()) + "]"))
            .limit(2)
            .toList();
        if (bound.isEmpty()) {
            Fonts.regular().drawCenteredText(matrices, "No configured binds", x + width / 2.0f, y + 25, 6.2f,
                withAlpha(MUTED, opacity));
            return;
        }
        for (int index = 0; index < bound.size(); index++) {
            Fonts.regular().drawCenteredText(matrices, trim(bound.get(index), 27), x + width / 2.0f,
                y + 21 + index * 11, 6.0f, withAlpha(MUTED, opacity));
        }
    }

    private void drawCooldowns(MatrixStack matrices, float x, float y, float width, float opacity) {
        MinecraftClient client = MinecraftClient.getInstance();
        int attack = client.player == null ? 100 : Math.round(client.player.getAttackCooldownProgress(0) * 100);
        Fonts.semibold().drawCenteredText(matrices, "Attack cooldown  " + attack + "%", x + width / 2.0f,
            y + 7, 6.8f, withAlpha(TEXT, opacity));
        float trackWidth = width - 24;
        RenderUtil.RECT.draw(matrices, x + 12, y + 23, trackWidth, 3, 1.5f,
            color(62, 47, 62, Math.round(230 * opacity)));
        RenderUtil.RECT.draw(matrices, x + 12, y + 23, trackWidth * attack / 100.0f, 3, 1.5f,
            withAlpha(ACCENT, opacity));
    }

    private void drawArraylist(MatrixStack matrices, float x, float y, float width, float opacity) {
        List<String> enabled = GuiCatalog.modules().stream().filter(GuiModule::enabled).limit(4).map(GuiModule::name).toList();
        if (enabled.isEmpty()) {
            Fonts.regular().drawCenteredText(matrices, "No enabled modules", x + width / 2.0f, y + 26, 6.6f,
                withAlpha(MUTED, opacity));
            return;
        }
        for (int index = 0; index < enabled.size(); index++) {
            String name = enabled.get(index);
            Fonts.semibold().drawCenteredText(matrices, name, x + width / 2.0f, y + 7 + index * 13,
                6.7f, withAlpha(index == 0 ? ACCENT : TEXT, opacity));
        }
    }

    private void drawMetric(MatrixStack matrices, float x, float y, float width, String label, String value, float opacity) {
        Fonts.semibold().drawCenteredText(matrices, label + "  " + value, x + width / 2.0f, y + 8,
            7.2f, withAlpha(TEXT, opacity));
    }

    private void drawMedia(MatrixStack matrices, float x, float y, float width, float opacity,
                           int mouseX, int mouseY, boolean interactive) {
        MediaPlaybackSnapshot snapshot = SystemMediaService.getInstance().snapshot();
        float seconds = presentationSeconds();
        renderedMediaPlaying = damp(renderedMediaPlaying, snapshot.playing() ? 1.0f : 0.0f, 18.0f, seconds);
        renderedMediaShuffle = damp(renderedMediaShuffle, snapshot.shuffle() ? 1.0f : 0.0f, 18.0f, seconds);
        String title = snapshot.available() ? snapshot.title() : "Media";
        String artist = snapshot.available() ? snapshot.artist() : snapshot.message();
        if (artist.isBlank()) {
            artist = snapshot.available() ? snapshot.source() : "Start playback in a media app";
        }
        Identifier artwork = MediaArtwork.getInstance().texture(snapshot);
        renderedMediaArtworkOpacity = artwork == null
            ? 0.0f
            : damp(renderedMediaArtworkOpacity, 1.0f, 11.0f, seconds);
        float fallbackOpacity = opacity * (1.0f - renderedMediaArtworkOpacity);
        RenderUtil.RECT.draw(matrices, x + 9, y + 9, 35, 35, 7,
            color(55, 30, 50, Math.round(235 * Math.max(fallbackOpacity, artwork == null ? opacity : 0.0f))));
        String sourceGlyph = snapshot.source().isBlank()
            ? "M"
            : snapshot.source().substring(0, 1).toUpperCase(Locale.ROOT);
        Fonts.bold().drawCenteredText(matrices, sourceGlyph, x + 26.5f, y + 18, 10,
            color(255, 90, 169, Math.round(255 * Math.max(fallbackOpacity, artwork == null ? opacity : 0.0f))));
        if (artwork != null) {
            RenderUtil.TEXTURE_RECT.draw(matrices, x + 9, y + 9, 35, 35, new Vector4f(7),
                color(255, 255, 255, Math.round(255 * opacity * renderedMediaArtworkOpacity)),
                0, 0, 1, 1, GuiTextures.view(artwork), GuiTextures.linear(), true);
        }
        float metadataCenter = x + 49 + (width - 56) / 2.0f;
        Fonts.semibold().drawCenteredText(matrices, trim(title, 22), metadataCenter, y + 10, 8.0f,
            withAlpha(TEXT, opacity));
        String subtitle = artist.isBlank() ? snapshot.source() : artist;
        Fonts.regular().drawCenteredText(matrices, trim(subtitle, 29), metadataCenter, y + 25, 6.1f,
            withAlpha(MUTED, opacity));

        float targetProgress = snapshot.durationMs() <= 0 ? 0
            : Math.min(1, snapshot.estimatedProgressMs() / (float) snapshot.durationMs());
        renderedMediaProgress = damp(renderedMediaProgress, targetProgress, 12.0f, seconds);
        float trackWidth = width - 22;
        RenderUtil.RECT.draw(matrices, x + 11, y + 51, trackWidth, 3, 1.5f,
            color(69, 70, 70, Math.round(220 * opacity)));
        RenderUtil.RECT.draw(matrices, x + 11, y + 51, trackWidth * renderedMediaProgress, 3, 1.5f,
            color(220, 226, 220, Math.round(255 * opacity)));
        if (renderedMediaProgress > 0.005f) {
            RenderUtil.RECT.draw(matrices, x + 9 + trackWidth * renderedMediaProgress, y + 50, 5, 5, 2.5f,
                color(244, 247, 244, Math.round(255 * opacity)));
        }

        boolean[] buttonEnabled = {
            snapshot.canPrevious(), snapshot.canToggle(), snapshot.canNext(), snapshot.canShuffle()
        };
        for (int index = 0; index < MEDIA_BUTTON_CENTERS.length; index++) {
            boolean buttonHovered = buttonEnabled[index] && interactive && inside(mouseX, mouseY,
                x + MEDIA_BUTTON_CENTERS[index] - 14, y + 57, 28, 20);
            mediaButtonHover[index] = damp(mediaButtonHover[index], buttonHovered ? 1.0f : 0.0f,
                buttonHovered ? 22.0f : 14.0f, seconds);
            float hover = mediaButtonHover[index];
            float selected = index == 3 ? renderedMediaShuffle : 0.0f;
            if (hover > 0.01f || selected > 0.01f) {
                Color buttonColor = blend(Color.WHITE, ACCENT, selected);
                float buttonOpacity = Math.max(hover * 0.078f, selected * 0.105f);
                RenderUtil.RECT.draw(matrices, x + MEDIA_BUTTON_CENTERS[index] - 13, y + 57.5f, 26, 18, 7,
                    withAlpha(buttonColor, opacity * buttonOpacity));
            }
        }

        float previousOpacity = opacity * controlOpacity(buttonEnabled[0], mediaButtonHover[0]);
        float toggleOpacity = opacity * controlOpacity(buttonEnabled[1], mediaButtonHover[1]);
        float nextOpacity = opacity * controlOpacity(buttonEnabled[2], mediaButtonHover[2]);
        float shuffleOpacity = opacity * controlOpacity(buttonEnabled[3], mediaButtonHover[3]);
        drawMediaIcon(matrices, MEDIA_PREVIOUS_ICON, x + MEDIA_BUTTON_CENTERS[0], y + 66.5f, 11.5f,
            withAlpha(TEXT, previousOpacity));
        drawMediaIcon(matrices, MEDIA_PLAY_ICON, x + MEDIA_BUTTON_CENTERS[1], y + 66.5f, 11.5f,
            withAlpha(TEXT, toggleOpacity * (1.0f - renderedMediaPlaying)));
        drawMediaIcon(matrices, MEDIA_PAUSE_ICON, x + MEDIA_BUTTON_CENTERS[1], y + 66.5f, 11.5f,
            withAlpha(TEXT, toggleOpacity * renderedMediaPlaying));
        drawMediaIcon(matrices, MEDIA_NEXT_ICON, x + MEDIA_BUTTON_CENTERS[2], y + 66.5f, 11.5f,
            withAlpha(TEXT, nextOpacity));
        drawMediaIcon(matrices, MEDIA_SHUFFLE_ICON, x + MEDIA_BUTTON_CENTERS[3], y + 66.5f, 11.0f,
            withAlpha(blend(MUTED, ACCENT, renderedMediaShuffle), shuffleOpacity));
     }

      private void drawSilentRotation(MatrixStack matrices, float x, float y, float width, float visibility) {
          MinecraftClient client = MinecraftClient.getInstance();
          // Only show in third-person view
          Perspective perspective = client.options.getPerspective();
          // Assume third person perspectives have ordinal >= 1 (0 = first person)
          if (perspective.ordinal() == 0) {
              return;
          }
         Rotation serverRot = RotationManager.getInstance().serverRotation();
         String text = String.format(Locale.ROOT, "Silent Rot: %.1f, %.1f", serverRot.yaw(), serverRot.pitch());
         Fonts.semibold().drawCenteredText(matrices, "Silent Rot", x + width / 2.0f, y + 4, 5.6f, withAlpha(MUTED, visibility));
         Fonts.regular().drawCenteredText(matrices, text, x + width / 2.0f, y + 14, 6.6f, withAlpha(TEXT, visibility));
     }

     private static void drawMediaIcon(MatrixStack matrices, Identifier texture, float centerX, float centerY,
                                       float size, Color tint) {
        RenderUtil.TEXTURE_RECT.draw(matrices, centerX - size / 2.0f, centerY - size / 2.0f,
            size, size, 0, tint, 0, 0, 1, 1, texture);
    }

    private static float controlOpacity(boolean enabled, float hover) {
        return enabled ? 0.82f + 0.18f * hover : 0.32f;
    }

    private static String trim(String value, int maximum) {
        if (value == null || value.length() <= maximum) {
            return value == null ? "" : value;
        }
        return value.substring(0, Math.max(0, maximum - 3)) + "...";
    }

    private float presentationSeconds() {
        long now = System.nanoTime();
        float seconds = lastPresentationUpdate == 0L
            ? 1.0f / 60.0f
            : Math.min(0.05f, Math.max(0.0f, (now - lastPresentationUpdate) / 1_000_000_000.0f));
        lastPresentationUpdate = now;
        return seconds;
    }

    private static float damp(float current, float target, float speed, float seconds) {
        return current + (target - current) * (1.0f - (float) Math.exp(-speed * seconds));
    }

    private static boolean inside(double mouseX, double mouseY, float x, float y, float width, float height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    private static Color blend(Color from, Color to, float amount) {
        float t = Math.max(0.0f, Math.min(1.0f, amount));
        return color(
            Math.round(from.getRed() + (to.getRed() - from.getRed()) * t),
            Math.round(from.getGreen() + (to.getGreen() - from.getGreen()) * t),
            Math.round(from.getBlue() + (to.getBlue() - from.getBlue()) * t),
            Math.round(from.getAlpha() + (to.getAlpha() - from.getAlpha()) * t)
        );
    }

    private static Color withAlpha(Color source, float opacity) {
        return color(source.getRed(), source.getGreen(), source.getBlue(),
            Math.max(0, Math.min(255, Math.round(source.getAlpha() * opacity))));
    }

    private static Color color(int red, int green, int blue, int alpha) {
        return new Color(red, green, blue, alpha);
    }

    private static float parseFloat(String value, float fallback) {
        try {
            return value == null ? fallback : Float.parseFloat(value);
        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    private static String keyName(int keyCode) {
        return InputUtil.Type.KEYSYM.createFromCode(keyCode).getLocalizedText().getString();
    }
}
