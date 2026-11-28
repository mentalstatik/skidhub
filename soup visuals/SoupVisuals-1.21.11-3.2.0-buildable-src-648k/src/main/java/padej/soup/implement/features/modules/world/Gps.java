package padej.soup.implement.features.modules.world;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import lombok.Generated;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import padej.soup.api.event.EventHandler;
import padej.soup.api.event.events.player.TickEvent;
import padej.soup.api.event.events.render.DrawEvent;
import padej.soup.api.feature.module.Module;
import padej.soup.api.feature.module.ModuleCategory;
import padej.soup.api.feature.module.setting.implement.BooleanSetting;
// Sourced by 648k.exe
import padej.soup.api.feature.module.setting.implement.ColorSetting;
import padej.soup.api.feature.module.setting.implement.GroupSetting;
import padej.soup.api.feature.module.setting.implement.SelectSetting;
import padej.soup.api.feature.module.setting.implement.ValueSetting;
import padej.soup.api.system.animation.Animation;
import padej.soup.api.system.animation.Direction;
import padej.soup.api.system.animation.implement.DecelerateAnimation;
import padej.soup.api.system.font.Fonts;
import padej.soup.api.system.localization.LocalizationManager;
import padej.soup.api.system.shape.ShapeProperties;
import padej.soup.api.system.shape.implement.Image;
import padej.soup.base.util.color.ColorUtil;
import padej.soup.base.util.math.ProjectionUtil;
import padej.soup.base.util.other.Instance;
import padej.soup.base.util.render.compat.GLCompat;
import padej.soup.base.util.render.compat.GuiMatrixCompat;

public class Gps extends Module {
    private final Animation radiusAnim = new DecelerateAnimation().setMs(150).setValue(12.0);
    private BlockPos targetPos = null;
    private boolean ignoreY = false;
    private final SelectSetting anchorType = new SelectSetting("setting.gps.anchor.name", "setting.gps.anchor.desc")
        .value("Point", "Crosshair")
        .selected("Point");
    private final SelectSetting arrowType = new SelectSetting("setting.gps.arrowtype.name", "setting.gps.arrowtype.desc")
        .value("Fill", "Outline")
        .selected("Fill");
    private final ValueSetting arrowSize = new ValueSetting("setting.gps.arrowsize.name", "setting.gps.arrowsize.desc").setValue(16.0F).range(8, 32);
    private final ValueSetting radiusSetting = new ValueSetting("setting.gps.arrowradius.name", "setting.gps.arrowradius.desc")
        .setValue(50.0F)
        .range(30, 100)
        .visible(() -> this.anchorType.isSelected("Crosshair"));
    private final ValueSetting markerSize = new ValueSetting("setting.gps.markersize.name", "setting.gps.markersize.desc").setValue(16.0F).range(8, 32);
    private final BooleanSetting showDistance = new BooleanSetting("setting.gps.showdistance.name", "setting.gps.showdistance.desc").setValue(false);
    private final SelectSetting distancePosition = new SelectSetting("setting.gps.distanceposition.name", "setting.gps.distanceposition.desc")
        .value("Arrow", "Location Icon")
        .selected("Arrow");
    private final SelectSetting distanceTextPosition = new SelectSetting("setting.gps.distancetextposition.name", "setting.gps.distancetextposition.desc")
        .value("Above", "Follow", "Bottom")
        .selected("Bottom")
        .visible(() -> this.showDistance.isValue() && this.distancePosition.isSelected("Arrow") && this.anchorType.isSelected("Point"));
    private final ColorSetting distanceColor = new ColorSetting("setting.gps.distancecolor.name", "setting.gps.distancecolor.desc").value(-1);
    private final BooleanSetting showBeam = new BooleanSetting("setting.gps.showbeam.name", "setting.gps.showbeam.desc").setValue(true);
    private final BooleanSetting autoDelete = new BooleanSetting("setting.gps.autodelete.name", "setting.gps.autodelete.desc").setValue(false);
    private final ValueSetting autoDeleteDistance = new ValueSetting("setting.gps.autodeletedistance.name", "setting.gps.autodeletedistance.desc")
        .setValue(5.0F)
        .range(1, 10)
        .visible(this.autoDelete::isValue);

    public static Gps getInstance() {
        return Instance.get(Gps.class);
    }

    public Gps() {
        super("module.gps.name", ModuleCategory.WORLD);
        GroupSetting arrowGroup = new GroupSetting("group.gps.arrow.name", "group.gps.arrow.desc", false)
            .settings(this.arrowType, this.arrowSize, this.radiusSetting);
        GroupSetting markerGroup = new GroupSetting("group.gps.marker.name", "group.gps.marker.desc", false).settings(this.showBeam, this.markerSize);
        GroupSetting distanceGroup = new GroupSetting("group.gps.distance.name", "group.gps.distance.desc", false)
            .settings(this.showDistance, this.distancePosition, this.distanceTextPosition, this.distanceColor);
        GroupSetting autoDeleteGroup = new GroupSetting("group.gps.autodelete.name", "group.gps.autodelete.desc", false)
            .settings(this.autoDelete, this.autoDeleteDistance);
        this.setup(this.anchorType, arrowGroup, markerGroup, distanceGroup, autoDeleteGroup);
        this.registerCommands();
    }

    private void registerCommands() {
        ClientCommandRegistrationCallback.EVENT
            .register(
                (ClientCommandRegistrationCallback)(dispatcher, registryAccess) -> dispatcher.register(
                    (LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommandManager.literal("gps")
                            .then(ClientCommandManager.literal("clear").executes(context -> {
                                this.targetPos = null;
                                this.ignoreY = false;
                                String message = LocalizationManager.getInstance().get("message.gps.cleared");
                                ((FabricClientCommandSource)context.getSource()).sendFeedback(Text.of("§a" + message));
                                return 1;
                            })))
                        .then(
                            ClientCommandManager.argument("x", IntegerArgumentType.integer())
                                .then(
                                    ((RequiredArgumentBuilder)ClientCommandManager.argument("y", IntegerArgumentType.integer())
                                            .then(ClientCommandManager.argument("z", IntegerArgumentType.integer()).executes(context -> {
                                                int x = IntegerArgumentType.getInteger(context, "x");
                                                int y = IntegerArgumentType.getInteger(context, "y");
                                                int z = IntegerArgumentType.getInteger(context, "z");
                                                this.targetPos = new BlockPos(x, y, z);
                                                this.ignoreY = false;
                                                String message = LocalizationManager.getInstance().getFormatted("message.gps.set", x, y, z);
                                                ((FabricClientCommandSource)context.getSource()).sendFeedback(Text.of("§a" + message));
                                                return 1;
                                            })))
                                        .executes(context -> {
                                            int x = IntegerArgumentType.getInteger(context, "x");
                                            int z = IntegerArgumentType.getInteger(context, "y");
                                            this.targetPos = new BlockPos(x, 0, z);
                                            this.ignoreY = true;
                                            String message = LocalizationManager.getInstance().getFormatted("message.gps.setnoheight", x, z);
                                            ((FabricClientCommandSource)context.getSource()).sendFeedback(Text.of("§a" + message));
                                            return 1;
                                        })
                                )
                        )
                )
            );
    }

    @EventHandler
    public void onTick(TickEvent e) {
        this.radiusAnim.setDirection(mc.player.isSprinting() ? Direction.FORWARDS : Direction.BACKWARDS);
        if (this.autoDelete.isValue() && this.targetPos != null) {
            float distance = this.getDistanceToTarget();
            if (distance <= this.autoDeleteDistance.getValue()) {
                this.targetPos = null;
                this.ignoreY = false;
                if (mc.player != null) {
                    String message = LocalizationManager.getInstance().get("message.gps.targetreached");
                    mc.player.sendMessage(Text.of("§a" + message), false);
                }
            }
        }
    }

    @EventHandler
    public void onDraw(DrawEvent e) {
        if (this.targetPos != null) {
            Matrix3x2fStack matrix = e.getDrawContext().getMatrices();
            float middleW = mc.getWindow().getScaledWidth() / 2.0F;
            float middleH = mc.getWindow().getScaledHeight() / 2.0F;
            float size = this.arrowSize.getValue();
            float anchorX;
            float anchorY;
            float posY;
            if (this.anchorType.isSelected("Point")) {
                anchorX = middleW;
                anchorY = middleH / 2.0F;
                posY = anchorY;
            } else {
                anchorX = middleW;
                anchorY = middleH;
                float radius = this.radiusSetting.getValue() + this.radiusAnim.getOutput().floatValue();
                posY = anchorY - radius;
            }

            if (!mc.options.hudHidden && mc.options.getPerspective().equals(Perspective.FIRST_PERSON)) {
                float yaw = this.getRotationToTarget() - this.getInterpolatedYaw();
                GLCompat.enableBlend();
                GLCompat.disableCull();
                GLCompat.disableDepthTest();
                GLCompat.blendFunc(GlStateManager.SrcFactor.SRC_ALPHA, GlStateManager.DstFactor.ONE_MINUS_CONSTANT_ALPHA);
                GLCompat.setShaderTexture(0, this.getArrowTexture());
                GLCompat.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);
                BufferBuilder buffer = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                int color = ColorUtil.getClientColor();
                matrix.pushMatrix();
                matrix.translate(anchorX, anchorY);
                matrix.rotate((float)Math.toRadians(yaw));
                matrix.translate(-anchorX, -anchorY);
                Matrix4f matrix4f = GuiMatrixCompat.positionMatrix(matrix);
                buffer.vertex(matrix4f, anchorX - size / 2.0F, posY + size, 0.0F)
                    .texture(0.0F, 1.0F)
                    .color(ColorUtil.multAlpha(ColorUtil.multDark(color, 0.4F), 0.5F));
                buffer.vertex(matrix4f, anchorX + size / 2.0F, posY + size, 0.0F)
                    .texture(1.0F, 1.0F)
                    .color(ColorUtil.multAlpha(ColorUtil.multDark(color, 0.4F), 0.5F));
                buffer.vertex(matrix4f, anchorX + size / 2.0F, posY, 0.0F).texture(1.0F, 0.0F).color(color);
                buffer.vertex(matrix4f, anchorX - size / 2.0F, posY, 0.0F).texture(0.0F, 0.0F).color(color);
                BufferRenderer.drawWithGlobalProgram(buffer.end());
                GLCompat.enableDepthTest();
                GLCompat.enableCull();
                GLCompat.defaultBlendFunc();
                GLCompat.disableBlend();
                if (this.showDistance.isValue() && this.distancePosition.isSelected("Arrow")) {
                    this.renderDistanceOnArrow(matrix, anchorX, anchorY, posY, size, yaw);
                }

                matrix.popMatrix();
            }

            if (this.showBeam.isValue()) {
                this.renderLocationIcon(matrix);
            }
        }
    }

    private void renderDistanceOnArrow(Matrix3x2fStack matrix, float anchorX, float anchorY, float posY, float size, float yaw) {
        float distance = this.getDistanceToTarget();
        String distanceText = String.format("%.1fm", distance);
        float textWidth = mc.textRenderer.getWidth(distanceText);
        if (this.anchorType.isSelected("Point")) {
            float textX = anchorX - textWidth / 2.0F;
// Sourced by 648k.exe
            switch (this.distanceTextPosition.getSelected()) {
                case "Above": {
                    float textY = posY - 10.0F;
                    Fonts.getSize(15, Fonts.Type.INTER_BOLD).drawString(matrix, distanceText, textX, textY, this.distanceColor.getColor());
                    break;
                }
                case "Follow": {
                    float textY = posY + size + 4.0F;
                    Fonts.getSize(15, Fonts.Type.INTER_BOLD).drawString(matrix, distanceText, textX, textY, this.distanceColor.getColor());
                    break;
                }
                case "Bottom": {
                    matrix.popMatrix();
                    float textY = posY + size + 4.0F;
                    Fonts.getSize(15, Fonts.Type.INTER_BOLD).drawString(matrix, distanceText, textX, textY, this.distanceColor.getColor());
                    matrix.pushMatrix();
                    matrix.translate(anchorX, anchorY);
                    matrix.rotate((float)Math.toRadians(yaw));
                    matrix.translate(-anchorX, -anchorY);
                }
            }
        } else {
            float textX = anchorX - textWidth / 2.0F;
            float textY = posY + size + 4.0F;
            Fonts.getSize(15, Fonts.Type.INTER_BOLD).drawString(matrix, distanceText, textX, textY, this.distanceColor.getColor());
        }
    }

    private void renderLocationIcon(Matrix3x2fStack matrix) {
        float yOffset = mc.player.getHeight() / 2.0F;
        double targetY;
        if (this.ignoreY) {
            targetY = MathHelper.lerp(mc.getRenderTickCounter().getTickProgress(false), mc.player.lastY + yOffset, mc.player.getY() + yOffset);
        } else {
            targetY = this.targetPos.getY() + 0.5;
        }

        Vec3d targetWorldPos = new Vec3d(this.targetPos.getX() + 0.5, targetY, this.targetPos.getZ() + 0.5);
        Vec3d screenPos = ProjectionUtil.worldSpaceToScreenSpace(targetWorldPos);
        if (screenPos.z > 0.0) {
            float screenWidth = mc.getWindow().getScaledWidth();
            float screenHeight = mc.getWindow().getScaledHeight();
            float margin = 100.0F;
            if (screenPos.x >= -margin && screenPos.x <= screenWidth + margin && screenPos.y >= -margin && screenPos.y <= screenHeight + margin) {
// Sourced by 648k.exe
                float size = this.markerSize.getValue();
                float x = (float)screenPos.x;
                float y = (float)screenPos.y;
                GLCompat.disableDepthTest();
                matrix.pushMatrix();
                int color = ColorUtil.getClientColor();
                new Image().setIcon(61451).render(ShapeProperties.create(matrix, x - size / 2.0F, y, size, size).color(color).build());
                GLCompat.enableDepthTest();
                if (this.showDistance.isValue() && this.distancePosition.isSelected("Location Icon")) {
                    float distance = this.getDistanceToTarget();
                    String distanceText = String.format("%.1fm", distance);
                    float textWidth = mc.textRenderer.getWidth(distanceText);
                    float textX = x - textWidth / 2.0F;
                    float textY = y + size + 4.0F;
                    Fonts.getSize(15, Fonts.Type.INTER_BOLD).drawString(matrix, distanceText, textX, textY, this.distanceColor.getColor());
                }

                matrix.popMatrix();
            }
        }
    }

    private float getRotationToTarget() {
        float tickDelta = mc.getRenderTickCounter().getTickProgress(false);
        double playerX = MathHelper.lerp(tickDelta, mc.player.lastX, mc.player.getX());
        double playerZ = MathHelper.lerp(tickDelta, mc.player.lastZ, mc.player.getZ());
        double x = this.targetPos.getX() - playerX;
        double z = this.targetPos.getZ() - playerZ;
        return (float)(-(Math.atan2(x, z) * (180.0 / Math.PI)));
    }

    private float getInterpolatedYaw() {
        float tickDelta = mc.getRenderTickCounter().getTickProgress(false);
        return MathHelper.lerp(tickDelta, mc.player.lastYaw, mc.player.getYaw());
    }

    private float getDistanceToTarget() {
        float tickDelta = mc.getRenderTickCounter().getTickProgress(false);
        double playerX = MathHelper.lerp(tickDelta, mc.player.lastX, mc.player.getX());
        double playerZ = MathHelper.lerp(tickDelta, mc.player.lastZ, mc.player.getZ());
        double dx = this.targetPos.getX() - playerX;
        double dz = this.targetPos.getZ() - playerZ;
        return (float)Math.sqrt(dx * dx + dz * dz);
    }

    public Identifier getArrowTexture() {
        return switch (this.arrowType.getSelected()) {
            case "Fill" -> Identifier.of("textures/arrows/arrow_fill.png");
            case "Outline" -> Identifier.of("textures/arrows/arrow_outline.png");
            default -> null;
        };
    }

    @Generated
    public Animation getRadiusAnim() {
        return this.radiusAnim;
    }

    @Generated
    public BlockPos getTargetPos() {
        return this.targetPos;
    }

    @Generated
    public boolean isIgnoreY() {
        return this.ignoreY;
    }

    @Generated
    public SelectSetting getAnchorType() {
        return this.anchorType;
    }

    @Generated
    public SelectSetting getArrowType() {
        return this.arrowType;
    }

    @Generated
    public ValueSetting getArrowSize() {
        return this.arrowSize;
    }

    @Generated
    public ValueSetting getRadiusSetting() {
        return this.radiusSetting;
    }

    @Generated
    public ValueSetting getMarkerSize() {
        return this.markerSize;
    }

    @Generated
    public BooleanSetting getShowDistance() {
        return this.showDistance;
    }

    @Generated
    public SelectSetting getDistancePosition() {
        return this.distancePosition;
    }

    @Generated
    public SelectSetting getDistanceTextPosition() {
        return this.distanceTextPosition;
    }

    @Generated
    public ColorSetting getDistanceColor() {
        return this.distanceColor;
    }

    @Generated
    public BooleanSetting getShowBeam() {
        return this.showBeam;
    }

    @Generated
    public BooleanSetting getAutoDelete() {
        return this.autoDelete;
    }
// Sourced by 648k.exe

    @Generated
    public ValueSetting getAutoDeleteDistance() {
        return this.autoDeleteDistance;
    }
}

