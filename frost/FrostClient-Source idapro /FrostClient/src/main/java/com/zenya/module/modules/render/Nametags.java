package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.Themes;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.renderer.ProjectionUtil;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Pair;
import net.minecraft.util.math.Vec3d;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Filled item ESP with three distinct label styles and no vanilla background. */
public final class Nametags extends Module {
    private static final List<Label> labels = new ArrayList<>();
    private static final List<float[]> occupied = new ArrayList<>();
    private static Nametags instance;

    private final ModeSetting style = new ModeSetting("Style", "Pill", "Minimal", "Card", "Bracket", "Pill", "Compact");
    private final Setting<Double> range = new Setting<>("Range", 128.0, 8.0, 256.0);
    private final Setting<Boolean> showIcon = new Setting<>("Item Icon", true);
    private final Setting<Boolean> showCount = new Setting<>("Stack Count", true);
    private final Setting<Boolean> showDistance = new Setting<>("Distance", false);
    private final Setting<Boolean> rarityColor = new Setting<>("Rarity Color", true);
    private final Setting<Integer> backgroundOpacity = new Setting<>("Background Opacity", 190, 0, 235);
    private final Setting<Boolean> declutter = new Setting<>("Avoid Overlap", true);
    private final Setting<Integer> maxLabels = new Setting<>("Max Labels", 64, 8, 128);
    private final Setting<Integer> maxWidth = new Setting<>("Name Width", 150, 60, 240);
    private final Setting<Double> textScale = new Setting<>("Text Scale", 1.0, 0.5, 2.0);
    private final Setting<Boolean> fillBox = new Setting<>("Filled Box", false);
    private final Setting<Boolean> outlineBox = new Setting<>("Outlined Box", false);
    private final Setting<Double> boxPadding = new Setting<>("Box Padding", 0.04, 0.0, 0.25);
    private final Setting<Color> fillColor = new Setting<>("Fill Color", new Color(80, 190, 255, 28));

    public Nametags() {
        super("Nametags", Category.VISUAL);
        setDescription("Clean item labels with compact count badges, optional boxes and overlap control");
        addSetting(style);
        addSetting(range);
        addSetting(showIcon);
        addSetting(showCount);
        addSetting(showDistance);
        addSetting(rarityColor);
        backgroundOpacity.visibleWhen(() -> !style.is("Minimal"));
        addSetting(backgroundOpacity);
        addSetting(textScale);
        addSetting(declutter); addSetting(maxLabels); addSetting(maxWidth);
        addSetting(fillBox);
        addSetting(outlineBox);
        addSetting(boxPadding);
        fillColor.visibleWhen(fillBox::getValue);
        addSetting(fillColor);
        instance = this;
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        labels.clear();
        if (mc.world == null || mc.player == null) return;
        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;
        Vec3d cameraPos = RenderUtils.getCameraPos(camera);
        double maxSq = range.getValue() * range.getValue();
        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        List<ItemEntity> candidates = new ArrayList<>();
        for (Entity entity : mc.world.getEntities()) {
            if (entity instanceof ItemEntity item && item.isAlive() && item.squaredDistanceTo(cameraPos) <= maxSq) candidates.add(item);
        }
        candidates.sort(Comparator.comparingDouble(item -> item.squaredDistanceTo(cameraPos)));
        for (int index = 0; index < Math.min(maxLabels.getValue(), candidates.size()); index++) {
            ItemEntity item = candidates.get(index);
            Vec3d world = item.getLerpedPos(tickDelta);
            double distanceSq = world.squaredDistanceTo(cameraPos);
            if (distanceSq > maxSq) continue;
            Vec3d p = world.subtract(cameraPos);
            // Size the box from the entity's own dimensions instead of a fixed
            // guess, and build it around the interpolated position so it does not
            // lag a frame behind the item it is wrapping.
            double halfWidth = item.getWidth() / 2.0 + boxPadding.getValue();
            double height = item.getHeight() + boxPadding.getValue() * 2.0;
            if (fillBox.getValue()) {
                batch.renderFilledBox(p.x - halfWidth, p.y - boxPadding.getValue(), p.z - halfWidth,
                        p.x + halfWidth, p.y + height, p.z + halfWidth, fillColor.getValue());
            }
            if (outlineBox.getValue()) {
                batch.renderOutlineBox(p.x - halfWidth, p.y - boxPadding.getValue(), p.z - halfWidth,
                        p.x + halfWidth, p.y + height, p.z + halfWidth, outlineArgb());
            }
            labels.add(new Label(world.add(0, height + .16, 0), item.getStack(),
                    Math.sqrt(distanceSq)));
        }
        batch.flush();
        // Nearer labels receive priority when resolving screen overlaps.
        labels.sort(Comparator.comparingDouble(Label::distance));
    }

    public static void renderHud(DrawContext context) {
        Nametags module = instance;
        if (module == null || !module.isEnabled() || mc.world == null || mc.options.hudHidden) return;
        occupied.clear();
        for (Label label : labels) module.drawLabel(context, label);
    }

    private void drawLabel(DrawContext context, Label label) {
        Pair<Vec3d, Boolean> projected = ProjectionUtil.project(
                ProjectionUtil.modelViewMatrix, ProjectionUtil.projectionMatrix, label.position);
        if (projected == null || !projected.getRight() || projected.getLeft().z < -1 || projected.getLeft().z > 1) return;

        ItemStack stack = label.stack;
        String text = trimName(stack.getName().getString());
        String countText = showCount.getValue() && stack.getCount() > 1 ? "x" + stack.getCount() : "";
        String suffix = showDistance.getValue()
                ? String.format(Locale.ROOT, "%.0fm", label.distance) : "";

        int textColor = rarityColor.getValue() ? rarityArgb(stack) : 0xFFFFFFFF;
        boolean icon = showIcon.getValue() && !stack.isEmpty();
        int textW = ZenyaFont.width(mc.textRenderer, text);
        int suffixW = suffix.isEmpty() ? 0 : ZenyaFont.detailWidth(mc.textRenderer, suffix) + 6;
        int iconW = icon ? 13 : 0;
        int countW = countText.isEmpty() ? 0 : ZenyaFont.detailWidth(mc.textRenderer, countText) + 10;
        int contentW = iconW + textW + suffixW + countW;

        // Distance scaling keeps distant labels legible without letting close
        // ones balloon over the screen.
        float scale = (float) (textScale.getValue()
                * Math.max(0.72, Math.min(1.0, 18.0 / Math.max(18.0, label.distance))));
        int centerX = (int) Math.round(projected.getLeft().x);
        int centerY = (int) Math.round(projected.getLeft().y) - 5;
        float halfWidth = (contentW + 14) * scale * .5f, halfHeight = 10 * scale;
        if (centerX + halfWidth < 0 || centerX - halfWidth > mc.getWindow().getScaledWidth()
                || centerY + halfHeight < 0 || centerY - halfHeight > mc.getWindow().getScaledHeight()) return;
        float[] bounds = {centerX - halfWidth, centerY - halfHeight, centerX + halfWidth, centerY + halfHeight};
        if (declutter.getValue()) {
            for (float[] other : occupied) if (bounds[0] < other[2] + 2 && bounds[2] + 2 > other[0]
                    && bounds[1] < other[3] + 2 && bounds[3] + 2 > other[1]) return;
            occupied.add(bounds);
        }

        context.getMatrices().pushMatrix();
        context.getMatrices().translate(centerX, centerY);
        context.getMatrices().scale(scale, scale);

        int left = -contentW / 2;
        int accent = Themes.getAccent().getRGB() & 0xFFFFFF;
        int background = (Math.max(0, Math.min(235, backgroundOpacity.getValue())) << 24) | 0x0A1119;

        if (style.is("Pill")) {
            RenderUtil.drawRoundedRect(context, left - 7, -8, contentW + 14, 19, 8f, 0x34000000, false);
            RenderUtil.drawRoundedRect(context, left - 6, -9, contentW + 12, 18, 8f, background, false);
            RenderUtil.drawOutline(context, left - 6, -9, contentW + 12, 18, 8f, .7f, 0x24FFFFFF, false);
        } else if (style.is("Compact")) {
            RenderUtil.drawRoundedRect(context, left - 5, -8, contentW + 10, 17, 3f, background, false);
            RenderUtil.drawRoundedRect(context, left - 5, -6, 1.5f, 13, .75f, textColor, false);
        } else if (style.is("Card")) {
            RenderUtil.drawRoundedRect(context, left - 6, -8, contentW + 12, 17, 5f, background, false);
            RenderUtil.drawOutline(context, left - 6, -8, contentW + 12, 17, 5f, 0.8f,
                    0x55000000 | accent, false);
        } else if (style.is("Bracket")) {
            // Two accent ticks framing the text: lighter than a full card, but
            // still anchors the label against busy terrain.
            RenderUtil.drawRoundedRect(context, left - 7, -8, 2f, 17, 1f, 0xFF000000 | accent, false);
            RenderUtil.drawRoundedRect(context, left + contentW + 5, -8, 2f, 17, 1f, 0xFF000000 | accent, false);
            if (backgroundOpacity.getValue() > 0) {
                RenderUtil.drawRoundedRect(context, left - 4, -8, contentW + 8, 17, 2f,
                        (Math.round(backgroundOpacity.getValue() * 0.55f) << 24) | 0x0A1119, false);
            }
        }

        int cursor = left;
        if (icon) {
            context.getMatrices().pushMatrix();
            context.getMatrices().translate(cursor + 6f, 0.5f);
            context.getMatrices().scale(0.7f, 0.7f);
            context.drawItem(stack, -8, -8);
            context.getMatrices().popMatrix();
            context.drawDeferredElements();
            cursor += iconW;
        }
        ZenyaFont.draw(context, mc.textRenderer, text, cursor, -5, textColor, style.is("Minimal"));
        if (!countText.isEmpty()) {
            RenderUtil.drawRoundedRect(context, cursor + textW + 4, -6, countW - 3, 12, 3f, 0x243E6680, false);
            ZenyaFont.drawDetail(context, mc.textRenderer, countText, cursor + textW + 7, -4, 0xFFCAE6F6);
        }
        if (!suffix.isEmpty()) {
            ZenyaFont.drawDetail(context, mc.textRenderer, suffix, cursor + textW + countW + 6, -4, 0xFF95A6B8);
        }
        context.drawDeferredElements();
        context.getMatrices().popMatrix();
    }

    private String trimName(String name) {
        if (ZenyaFont.width(mc.textRenderer, name) <= maxWidth.getValue()) return name;
        int end = name.length();
        while (end > 0 && ZenyaFont.width(mc.textRenderer, name.substring(0, end) + "…") > maxWidth.getValue())
            end = name.offsetByCodePoints(end, -1);
        return name.substring(0, end) + "…";
    }

    /** Opaque edge tone derived from the fill, so both read as one box. */
    private Color outlineArgb() {
        Color fill = fillColor.getValue();
        return new Color(fill.getRed(), fill.getGreen(), fill.getBlue(),
                Math.min(255, fill.getAlpha() + 90));
    }

    /** Vanilla rarity hue, so valuable drops stand out at a glance. */
    private static int rarityArgb(ItemStack stack) {
        return switch (stack.getRarity()) {
            case UNCOMMON -> 0xFFFFF16A;
            case RARE -> 0xFF6FE3FF;
            case EPIC -> 0xFFE07BFF;
            default -> 0xFFFFFFFF;
        };
    }

    @Override public void onDisable() { labels.clear(); occupied.clear(); }
    @Override public void onWorldChange() { onDisable(); }
    private record Label(Vec3d position, ItemStack stack, double distance) {}
}
