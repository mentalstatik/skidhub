package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.block.entity.TrialSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2fStack;

public final class NameTagsRenderer {

    private static final int spawnerAccentColor;

    private static final int maxTags;

    private NameTagsRenderer() {
    }

    public static void render(NanoVGRenderer renderer) {
        if (WorldScreenProjection.isValid()) {
            ModuleManager moduleManager = SixSevenClient.modules();
            if (moduleManager != null) {
                MinecraftClient client = MinecraftClient.getInstance();
                ClientWorld world = client.world;
                ClientPlayerEntity entity = client.player;
                if (world != null && entity != null) {
                    NameTags nameTags = moduleManager.nameTags;
                    SpawnerNametags spawnerNametags = moduleManager.spawnerNametags;
                    boolean playersEnabled = nameTags != null && nameTags.isEnabled();
                    boolean spawnersEnabled = spawnerNametags != null && spawnerNametags.isEnabled() && spawnerNametags.nametag.get();
                    if (playersEnabled || spawnersEnabled) {
                        float partialTicks = WorldScreenProjection.partialTick();
                        ClientTheme clientTheme = SixSevenClient.themes().current();
                        HudRenderer hudRenderer = moduleManager.hud;
                        int tagColor = hudRenderer != null && !hudRenderer.themeSync.get() ? hudRenderer.listColor.get() : clientTheme.accent();
                        ArrayList<WorldNametag> tags = new ArrayList<>();
                        if (playersEnabled) {
                            double range = nameTags.range.get();
                            double rangeSq = range * range;
                            float scale = nameTags.scale.getFloat();
                            float opacity = (float) (nameTags.opacity.get() / 100.0);
                            if (nameTags.players.get()) {
                                NameProtect nameProtect = moduleManager.nameProtect;
                                boolean protectNames = nameProtect != null && nameProtect.isEnabled();
                                boolean renderSelf = nameTags.self.get() && !client.options.getPerspective().isFirstPerson();
                                for (AbstractClientPlayerEntity otherPlayer : world.getPlayers()) {
                                    boolean isSelf = otherPlayer == entity;
                                    if ((!isSelf || renderSelf) && !otherPlayer.isSpectator() && otherPlayer.isAlive()) {
                                        double squaredDistance = entity.squaredDistanceTo(otherPlayer);
                                        if (isSelf || !(squaredDistance > rangeSq)) {
                                            String playerName = otherPlayer.getGameProfile().name();
                                            if (protectNames) {
                                                String protectedName = nameProtect.replacementForDisplay(playerName);
                                                if (protectedName != null) {
                                                    playerName = protectedName;
                                                }
                                            }
                                            float healthFraction = -1.0F;
                                            if (nameTags.health.get()) {
                                                float maxHealth = otherPlayer.getMaxHealth();
                                                if (maxHealth > 0.0F) {
                                                    healthFraction = MathHelper.clamp(otherPlayer.getHealth() / maxHealth, 0.0F, 1.0F);
                                                }
                                            }
                                            String distanceLabel = !isSelf && nameTags.distance.get() ? (int) Math.sqrt(squaredDistance) + "m" : null;
                                            if (!playerName.isEmpty() || distanceLabel != null || !(healthFraction < 0.0F)) {
                                                tags.add(entityTag(otherPlayer, partialTicks, Math.sqrt(squaredDistance), playerName, distanceLabel, tagColor, healthFraction, scale, opacity));
                                            }
                                        }
                                    }
                                }
                            }
                            if (nameTags.items.get()) {
                                for (Entity worldEntity : world.getEntities()) {
                                    if (worldEntity instanceof ItemEntity itemEntity && itemEntity.isAlive()) {
                                        double itemSquaredDistance = entity.squaredDistanceTo(itemEntity);
                                        if (!(itemSquaredDistance > rangeSq)) {
                                            ItemStack stack = itemEntity.getStack();
                                            if (!stack.isEmpty()) {
                                                String itemSuffixText = itemSuffix(stack.getCount(), nameTags.itemAmount.get(), nameTags.distance.get() ? (int) Math.sqrt(itemSquaredDistance) + "m" : null);
                                                tags.add(entityTag(itemEntity, partialTicks, Math.sqrt(itemSquaredDistance), stack.getName().getString(), itemSuffixText, tagColor, -1.0F, scale, opacity));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (spawnersEnabled) {
                            boolean showSpawnerDistance = spawnerNametags.distance.get();
                            float spawnerOpacity = (float) (spawnerNametags.opacity.get() / 100.0);
                            for (BlockPos pos : spawnerNametags.scan.get()) {
                                double spawnerX = pos.getX() + 0.5;
                                double spawnerY = pos.getY() + 1.35;
                                double spawnerZ = pos.getZ() + 0.5;
                                double spawnerSquaredDistance = entity.squaredDistanceTo(spawnerX, pos.getY() + 0.5, spawnerZ);
                                String spawnerDistanceLabel = showSpawnerDistance ? (int) Math.sqrt(spawnerSquaredDistance) + "m" : null;
                                tags.add(new WorldNametag(Math.sqrt(spawnerSquaredDistance), spawnerX, spawnerY, spawnerZ, spawnerName(world, pos), spawnerDistanceLabel, -22733, -1.0F, 1.0F, spawnerOpacity));
                            }
                        }
                        if (!tags.isEmpty()) {
                            tags.sort(Comparator.comparingDouble(WorldNametag::dist));
                            int count = Math.min(tags.size(), 80);
                            for (int reverseIndex = count - 1; reverseIndex >= 0; reverseIndex--) {
                                WorldNametag tag = (WorldNametag) tags.get(reverseIndex);
                                float[] screenPos = WorldScreenProjection.project(tag.wx(), tag.wy(), tag.wz());
                                if (screenPos != null) {
                                    drawTag(renderer, clientTheme, screenPos[0], screenPos[1], tag);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static WorldNametag entityTag(Entity entity, float partialTicks, double distance, String displayName, String suffix, int accentColor, float healthFraction, float scale, float opacity) {
        double x = MathHelper.lerp(partialTicks, entity.lastRenderX, entity.getX());
        double y = MathHelper.lerp(partialTicks, entity.lastRenderY, entity.getY()) + entity.getHeight() + 0.5;
        double z = MathHelper.lerp(partialTicks, entity.lastRenderZ, entity.getZ());
        return new WorldNametag(distance, x, y, z, displayName, suffix, accentColor, healthFraction, scale, opacity);
    }

    private static String itemSuffix(int count, boolean showAmount, String distanceLabel) {
        StringBuilder builder = new StringBuilder();
        if (showAmount && count > 1) {
            builder.append((char) 120).append(count);
        }
        if (distanceLabel != null) {
            if (builder.length() > 0) {
                builder.append("  ");
            }
            builder.append(distanceLabel);
        }
        return builder.length() == 0 ? null : builder.toString();
    }

    private static String spawnerName(ClientWorld world, BlockPos pos) {
        try {
            BlockEntity blockEntity = world.getBlockEntity(pos);
            if (blockEntity instanceof MobSpawnerBlockEntity mobSpawnerBlockEntity) {
                Entity spawnedEntity = mobSpawnerBlockEntity.getLogic().getRenderedEntity(world, pos);
                return spawnedEntity != null ? spawnedEntity.getType().getName().getString() + " Spawner" : "Spawner";
            }
            if (blockEntity instanceof TrialSpawnerBlockEntity trialSpawnerBlockEntity) {
                Entity displayEntity = trialSpawnerBlockEntity.getSpawner().getData().setDisplayEntity(trialSpawnerBlockEntity.getSpawner(), world, trialSpawnerBlockEntity.getSpawnerState());
                return displayEntity != null ? "Trial: " + displayEntity.getType().getName().getString() : "Trial Spawner";
            }
        } catch (Exception exception) {
        }
        return "Spawner";
    }

    private static float pillHeight(float scale, boolean withHealthBar) {
        float baseHeight = 12.5F * scale + 3.5F * scale * 2.0F;
        return baseHeight + (withHealthBar ? 3.0F * scale + 3.5F * scale : 0.0F);
    }

    public static void renderEquipment(DrawContext context) {
        if (WorldScreenProjection.isValid()) {
            ModuleManager moduleManager = SixSevenClient.modules();
            if (moduleManager != null) {
                NameTags nameTags = moduleManager.nameTags;
                if (nameTags != null && nameTags.isEnabled() && nameTags.players.get()) {
                    boolean showArmor = nameTags.armor.get();
                    boolean showHeldItem = nameTags.heldItem.get();
                    if (showArmor || showHeldItem) {
                        MinecraftClient client = MinecraftClient.getInstance();
                        if (client.currentScreen == null && !client.options.hudHidden) {
                            ClientWorld world = client.world;
                            ClientPlayerEntity player = client.player;
                            if (world != null && player != null) {
                                float partialTicks = WorldScreenProjection.partialTick();
                                double range = nameTags.range.get();
                                double rangeSq = range * range;
                                float scale = nameTags.scale.getFloat();
                                float tagHeight = pillHeight(scale, nameTags.health.get());
                                float uiScale = NanoVGOverlayRenderer.uiScale();
                                double windowScale = client.getWindow().getScaleFactor();
                                boolean renderSelf = nameTags.self.get() && !client.options.getPerspective().isFirstPerson();
                                ArrayList<ItemStack> stacks = new ArrayList<>();
                                for (AbstractClientPlayerEntity otherPlayer : world.getPlayers()) {
                                    boolean isSelf = otherPlayer == player;
                                    if ((!isSelf || renderSelf) && !otherPlayer.isSpectator() && otherPlayer.isAlive() && (isSelf || !(player.squaredDistanceTo(otherPlayer) > rangeSq))) {
                                        stacks.clear();
                                        if (showArmor) {
                                            addItem(stacks, otherPlayer.getEquippedStack(EquipmentSlot.field_6169));
                                            addItem(stacks, otherPlayer.getEquippedStack(EquipmentSlot.field_6174));
                                            addItem(stacks, otherPlayer.getEquippedStack(EquipmentSlot.field_6172));
                                            addItem(stacks, otherPlayer.getEquippedStack(EquipmentSlot.field_6166));
                                        }
                                        if (showHeldItem) {
                                            addItem(stacks, otherPlayer.getMainHandStack());
                                            addItem(stacks, otherPlayer.getEquippedStack(EquipmentSlot.field_6171));
                                        }
                                        if (!stacks.isEmpty()) {
                                            double x = MathHelper.lerp(partialTicks, otherPlayer.lastRenderX, otherPlayer.getX());
                                            double y = MathHelper.lerp(partialTicks, otherPlayer.lastRenderY, otherPlayer.getY()) + otherPlayer.getHeight() + 0.5;
                                            double z = MathHelper.lerp(partialTicks, otherPlayer.lastRenderZ, otherPlayer.getZ());
                                            float[] screenPos = WorldScreenProjection.projectRaw(x, y, z);
                                            if (screenPos != null) {
                                                float screenX = (float) (screenPos[0] / windowScale);
                                                float screenY = (float) ((screenPos[1] - tagHeight * uiScale) / windowScale) - 3.0F;
                                                float itemSize = 11.0F * scale;
                                                float itemStep = itemSize + 1.5F;
                                                float rowWidth = stacks.size() * itemSize + (stacks.size() - 1) * 1.5F;
                                                float rowStartX = screenX - rowWidth / 2.0F;
                                                float rowY = screenY - itemSize;
                                                Matrix3x2fStack matrices = context.getMatrices();
                                                for (int index = 0; index < stacks.size(); index++) {
                                                    ItemStack stack = (ItemStack) stacks.get(index);
                                                    matrices.pushMatrix();
                                                    matrices.translate(rowStartX + index * itemStep, rowY);
                                                    matrices.scale(itemSize / 16.0F, itemSize / 16.0F);
                                                    context.drawItem(otherPlayer, stack, 0, 0, 0);
                                                    context.drawStackOverlay(client.textRenderer, stack, 0, 0);
                                                    matrices.popMatrix();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static void addItem(List<ItemStack> stacks, ItemStack stack) {
        if (stack != null && !stack.isEmpty()) {
            stacks.add(stack);
        }
    }

    private static void drawTag(NanoVGRenderer renderer, ClientTheme theme, float screenX, float screenY, WorldNametag tag) {
        float scale = tag.scale();
        int brightAccent = ArgbColorMath.lighten(tag.accent(), 0.35F);
        float nameFontSize = 12.5F * scale;
        float suffixFontSize = 10.0F * scale;
        float paddingX = 6.0F * scale;
        float paddingY = 3.5F * scale;
        float suffixGap = 5.0F * scale;
        boolean hasHealthBar = tag.healthFrac() >= 0.0F;
        float healthBarHeight = 3.0F * scale;
        float nameWidth = renderer.textWidth(tag.name(), nameFontSize);
        float suffixWidth = tag.suffix() != null ? suffixGap + renderer.textWidth(tag.suffix(), suffixFontSize) : 0.0F;
        float panelWidth = nameWidth + suffixWidth + paddingX * 2.0F;
        float nameRowHeight = nameFontSize + paddingY * 2.0F;
        float panelHeight = nameRowHeight + (hasHealthBar ? healthBarHeight + paddingY : 0.0F);
        float panelX = screenX - panelWidth / 2.0F;
        float panelY = screenY - panelHeight;
        float cornerRadius = Math.min(6.0F * scale, panelHeight / 2.0F);
        boolean translucent = tag.opacity() < 0.999F;
        if (translucent) {
            renderer.save();
            renderer.alpha(tag.opacity());
        }
        renderer.glow(panelX, panelY, panelWidth, panelHeight, cornerRadius, 4.0F, ArgbColorMath.withAlpha(tag.accent(), 0.12F));
        renderer.rectGradient(panelX, panelY, panelWidth, panelHeight, cornerRadius, theme.background(), theme.backgroundTo(), true);
        float textBaselineY = panelY + paddingY + nameFontSize / 2.0F;
        float textX = panelX + paddingX;
        textX += renderer.textGradient(tag.name(), textX, textBaselineY, nameFontSize, brightAccent, tag.accent());
        if (tag.suffix() != null) {
            textX += suffixGap;
            renderer.text(tag.suffix(), textX, textBaselineY, suffixFontSize, theme.textMuted());
        }
        if (hasHealthBar) {
            float barY = panelY + nameRowHeight;
            float barX = panelX + paddingX;
            float barWidth = panelWidth - paddingX * 2.0F;
            renderer.rect(barX, barY, barWidth, healthBarHeight, healthBarHeight / 2.0F, ArgbColorMath.withAlpha(-16777216, 0.55F));
            int healthColor = ArgbColorMath.lerp(-2080450, -11671924, tag.healthFrac());
            renderer.rect(barX, barY, Math.max(healthBarHeight, barWidth * tag.healthFrac()), healthBarHeight, healthBarHeight / 2.0F, healthColor);
        }
        if (translucent) {
            renderer.restore();
        }
    }

    static {
        maxTags = 80;
        spawnerAccentColor = -22733;
    }
}
