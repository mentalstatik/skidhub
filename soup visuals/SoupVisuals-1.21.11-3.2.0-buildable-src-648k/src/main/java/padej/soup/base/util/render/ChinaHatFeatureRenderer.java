package padej.soup.base.util.render;

import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import padej.soup.api.repository.friend.FriendUtils;
import padej.soup.base.QuickImports;
import padej.soup.base.util.color.ColorUtil;
import padej.soup.base.util.entity.VisibleUtils;
import padej.soup.base.util.render.compat.LegacyRenderLayers;
import padej.soup.implement.features.modules.visuals.ChinaHat;

@Environment(EnvType.CLIENT)
public class ChinaHatFeatureRenderer extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> implements QuickImports {
    private static final Map<Integer, PlayerEntity> PLAYER_CACHE = new HashMap<>();
    private static long lastCacheUpdate = 0L;
    private static final long CACHE_REFRESH_MS = 1000L;

    public ChinaHatFeatureRenderer(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
        super(context);
    }

    public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, PlayerEntityRenderState state, float limbAngle, float limbDistance) {
        if (ChinaHat.getInstance().isEnabled()) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastCacheUpdate > 1000L) {
                updatePlayerCache();
                lastCacheUpdate = currentTime;
            }

            PlayerEntity player = null;
            Object var17;
            if (state.id == mc.player.getId()) {
                var17 = mc.player;
            } else {
                if (!ChinaHat.getInstance().getRenderOnFriends().isValue()) {
                    return;
                }

                var17 = PLAYER_CACHE.get(state.id);
                if (var17 == null) {
                    return;
                }
            }

            if (var17 != null) {
                VisibleUtils.VisibilityLevel level = VisibleUtils.getVisibilityLevel((LivingEntity)var17);
                if (true) {
                    matrices.push();
                    PlayerEntityModel playerModel = (PlayerEntityModel)this.getContextModel();
                    ModelPart head = playerModel.getHead();
                    head.applyTransform(matrices);
                    ItemStack headItem = ((PlayerEntity)var17).getEquippedStack(EquipmentSlot.HEAD);
                    float offset = headItem.isEmpty() ? -0.72F : -0.78F;
                    matrices.translate(0.0F, offset, 0.0F);
                    float rotationSpeed = ChinaHat.getInstance().getRotationSpeed().getValue();
                    if (rotationSpeed != 0.0F) {
                        float rotationAngle = (float)(System.currentTimeMillis() % 360000L) / 1000.0F * rotationSpeed * 360.0F;
                        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotationAngle));
                    }

// Sourced by 648k.exe
                    queue.submitCustom(
                        matrices, ChinaHatBatchRenderer.HAT_LAYER, (entry, consumer) -> this.renderHatGeometry(entry.getPositionMatrix(), consumer)
                    );
                    queue.submitCustom(
                        matrices, LegacyRenderLayers.colorQuads(), (entry, consumer) -> this.renderHatOutline(entry.getPositionMatrix(), consumer)
                    );
                    matrices.pop();
                }
            }
        }
    }

    private void renderHatGeometry(Matrix4f matrix, VertexConsumer vertexConsumer) {
        ChinaHat module = ChinaHat.getInstance();
        int step = 9;
        float centerY = 0.0F;
        float brimY = 0.3F;
        float radius = 0.65F;

        for (int i = 0; i < 360; i += step) {
            float angle1 = i * (float) (Math.PI / 180.0);
            float angle2 = (i + step) * (float) (Math.PI / 180.0);
            float x1 = MathHelper.sin(angle1) * radius;
            float z1 = -MathHelper.cos(angle1) * radius;
            float x2 = MathHelper.sin(angle2) * radius;
            float z2 = -MathHelper.cos(angle2) * radius;
            int color1 = this.getHatGradientColor(i, module);
            int color2 = this.getHatGradientColor(i + step, module);
            int centerColor = this.getHatGradientColor(i, module);
            int alphaColor1 = color1 & 16777215 | (int)(module.getEdgeAlpha().getValue() * 255.0F) << 24;
            int alphaColor2 = color2 & 16777215 | (int)(module.getEdgeAlpha().getValue() * 255.0F) << 24;
            int alphaCenterColor = centerColor & 16777215 | (int)(module.getCenterAlpha().getValue() * 255.0F) << 24;
            vertexConsumer.vertex(matrix, 0.0F, centerY, 0.0F).color(alphaCenterColor);
            vertexConsumer.vertex(matrix, x1, brimY, z1).color(alphaColor1);
            vertexConsumer.vertex(matrix, x2, brimY, z2).color(alphaColor2);
        }

        for (int i = 0; i < 360; i += step) {
            float angle1 = i * (float) (Math.PI / 180.0);
            float angle2 = (i + step) * (float) (Math.PI / 180.0);
            float x1 = MathHelper.sin(angle1) * radius;
            float z1 = -MathHelper.cos(angle1) * radius;
            float x2 = MathHelper.sin(angle2) * radius;
            float z2 = -MathHelper.cos(angle2) * radius;
            int color1 = ColorUtil.darker(this.getHatGradientColor(i, module), 4);
            int color2 = ColorUtil.darker(this.getHatGradientColor(i + step, module), 4);
            int centerColor = ColorUtil.darker(this.getHatGradientColor(i, module));
            int alphaColor1 = color1 & 16777215 | (int)(module.getEdgeAlpha().getValue() * 255.0F) << 24;
            int alphaColor2 = color2 & 16777215 | (int)(module.getEdgeAlpha().getValue() * 255.0F) << 24;
            int alphaCenterColor = centerColor & 16777215 | (int)(module.getCenterAlpha().getValue() * 255.0F) << 24;
            vertexConsumer.vertex(matrix, x2, brimY, z2).color(alphaColor2);
            vertexConsumer.vertex(matrix, x1, brimY, z1).color(alphaColor1);
            vertexConsumer.vertex(matrix, 0.0F, centerY, 0.0F).color(alphaCenterColor);
        }
    }

    private void renderHatOutline(Matrix4f matrix, VertexConsumer consumer) {
        if (!(mc.currentScreen instanceof CreativeInventoryScreen) && !(mc.currentScreen instanceof InventoryScreen)) {
            ChinaHat module = ChinaHat.getInstance();
            int step = 9;
            float radius = 0.65F;
            float brimY = 0.3F;

            for (int i = 0; i < 360; i += step) {
                float x1 = MathHelper.sin(i * (float) (Math.PI / 180.0)) * radius;
                float z1 = -MathHelper.cos(i * (float) (Math.PI / 180.0)) * radius;
                float x2 = MathHelper.sin((i + step) * (float) (Math.PI / 180.0)) * radius;
                float z2 = -MathHelper.cos((i + step) * (float) (Math.PI / 180.0)) * radius;
                int color1 = this.getHatGradientColor(i, module);
                int color2 = this.getHatGradientColor(i + step, module);
                int darkerColor1 = ColorUtil.darker(color1) | 0xFF000000;
                int darkerColor2 = ColorUtil.darker(color2) | 0xFF000000;
                this.appendBillboardLineQuad(consumer, matrix, x1, brimY, z1, x2, brimY, z2, darkerColor1, darkerColor2, 4.0F);
            }
        }
    }

    private boolean appendBillboardLineQuad(
        VertexConsumer consumer, Matrix4f matrix, float x1, float y1, float z1, float x2, float y2, float z2, int color1, int color2, float lineWidth
    ) {
        Vector4f start = new Vector4f(x1, y1, z1, 1.0F).mul(matrix);
        Vector4f end = new Vector4f(x2, y2, z2, 1.0F).mul(matrix);
        float segmentX = end.x - start.x;
        float segmentY = end.y - start.y;
        float segmentZ = end.z - start.z;
        float lengthSq = segmentX * segmentX + segmentY * segmentY + segmentZ * segmentZ;
        if (lengthSq <= 1.0E-6F) {
            return false;
        }

        float midX = (start.x + end.x) * 0.5F;
        float midY = (start.y + end.y) * 0.5F;
        float midZ = (start.z + end.z) * 0.5F;
        float sideX = segmentY * -midZ - segmentZ * -midY;
        float sideY = segmentZ * -midX - segmentX * -midZ;
        float sideZ = segmentX * -midY - segmentY * -midX;
        float sideLengthSq = sideX * sideX + sideY * sideY + sideZ * sideZ;
        if (sideLengthSq <= 1.0E-6F) {
            sideX = -segmentZ;
            sideY = 0.0F;
            sideZ = segmentX;
            sideLengthSq = sideX * sideX + sideZ * sideZ;
            if (sideLengthSq <= 1.0E-6F) {
                return false;
            }
        }

        float distance = Math.max(0.25F, (float)Math.sqrt(midX * midX + midY * midY + midZ * midZ));
        float screenHeight = Math.max(1.0F, mc.getWindow().getFramebufferHeight());
        double fov = Math.max(1.0, ((Integer)mc.options.getFov().getValue()).intValue());
        float worldPerPixel = (float)(2.0 * distance * Math.tan(Math.toRadians(fov * 0.5)) / screenHeight);
        float halfWidth = Math.max(5.0E-4F, Math.max(1.0F, lineWidth) * worldPerPixel * 0.5F);
        float invLength = halfWidth / (float)Math.sqrt(sideLengthSq);
        float ox = sideX * invLength;
        float oy = sideY * invLength;
        float oz = sideZ * invLength;
        Matrix4f identity = new Matrix4f();
        consumer.vertex(identity, start.x - ox, start.y - oy, start.z - oz).color(color1);
        consumer.vertex(identity, start.x + ox, start.y + oy, start.z + oz).color(color1);
        consumer.vertex(identity, end.x + ox, end.y + oy, end.z + oz).color(color2);
        consumer.vertex(identity, end.x - ox, end.y - oy, end.z - oz).color(color2);
        return true;
    }

    private int getHatGradientColor(float angle, ChinaHat module) {
        int[] customColors = module.getCustomColors();
        if (customColors != null && customColors.length > 0) {
            float normalizedAngle = angle % 360.0F;
            if (normalizedAngle < 0.0F) {
                normalizedAngle += 360.0F;
            }

            float degreesPerColor = 360.0F / customColors.length;
            int colorIndex1 = (int)(normalizedAngle / degreesPerColor) % customColors.length;
            int colorIndex2 = (colorIndex1 + 1) % customColors.length;
            float factor = normalizedAngle % degreesPerColor / degreesPerColor;
// Sourced by 648k.exe
            int color1 = customColors[colorIndex1];
            int color2 = customColors[colorIndex2];
            return this.interpolateColor(color1, color2, factor);
        } else {
            return ColorUtil.getClientColor();
        }
    }

    private int interpolateColor(int color1, int color2, float factor) {
        int a1 = color1 >> 24 & 0xFF;
        int r1 = color1 >> 16 & 0xFF;
        int g1 = color1 >> 8 & 0xFF;
        int b1 = color1 & 0xFF;
        int a2 = color2 >> 24 & 0xFF;
        int r2 = color2 >> 16 & 0xFF;
        int g2 = color2 >> 8 & 0xFF;
        int b2 = color2 & 0xFF;
        int a = (int)(a1 + (a2 - a1) * factor);
        int r = (int)(r1 + (r2 - r1) * factor);
        int g = (int)(g1 + (g2 - g1) * factor);
        int b = (int)(b1 + (b2 - b1) * factor);
        return a << 24 | r << 16 | g << 8 | b;
    }
// Sourced by 648k.exe

    private static void updatePlayerCache() {
        PLAYER_CACHE.clear();
        if (mc.world != null) {
            for (PlayerEntity player : mc.world.getPlayers()) {
                if (FriendUtils.isFriend(player)) {
                    PLAYER_CACHE.put(player.getId(), player);
                }
            }
        }
    }
}

