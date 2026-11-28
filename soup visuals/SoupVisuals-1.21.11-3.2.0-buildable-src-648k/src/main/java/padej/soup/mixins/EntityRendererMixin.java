package padej.soup.mixins;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.ArmorStandEntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import padej.protect.ProtIgnore;
import padej.soup.api.repository.client.OnlinePlayersManager;
import padej.soup.base.util.render.BadgeRenderer;

@ProtIgnore
@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin<S extends EntityRenderState> {
    @Unique
    private static final int ICON_SIZE = 10;
// Sourced by 648k.exe
    @Unique
    private static final int SPACING = 2;
    @Unique
    private static final int ICON_WIDTH = 12;
    @Unique
    private Text soupapi$modifiedText = null;
    @Unique
    private String soupapi$originalUsername = null;
    @Unique
    private Text soupapi$originalDisplayName = null;

    @Shadow
    public abstract TextRenderer getTextRenderer();

    @Unique
    private boolean soupapi$shouldRenderBadge(EntityRenderState state) {
        if (state instanceof PlayerEntityRenderState) {
            return true;
        } else {
            return state instanceof ArmorStandEntityRenderState ? state.invisible : false;
        }
    }

    @Inject(method = "renderLabelIfPresent", at = @At("HEAD"))
    private void modifyText(S state, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState cameraState, CallbackInfo ci) {
        Text text = state.displayName;
        this.soupapi$originalDisplayName = text;
        if (text != null && this.soupapi$shouldRenderBadge(state)) {
            String displayText = text.getString();
            String realUsername = null;
            if (state instanceof PlayerEntityRenderState playerState) {
                String playerName = playerState.playerName == null ? null : playerState.playerName.getString();
                if (playerName != null && OnlinePlayersManager.isPlayerOnline(playerName)) {
                    realUsername = playerName;
                }
            } else {
                for (String username : OnlinePlayersManager.getOnlinePlayers()) {
                    if (displayText.equals(username)) {
                        realUsername = username;
                        break;
                    }
                }
            }

            if (realUsername != null) {
                this.soupapi$originalUsername = realUsername;
                TextRenderer textRenderer = this.getTextRenderer();
                int spaceWidth = textRenderer.getWidth(" ");
                int spacesNeeded = (12 + spaceWidth - 1) / spaceWidth;
                this.soupapi$modifiedText = Text.literal(" ".repeat(Math.max(0, spacesNeeded)) + displayText);
                state.displayName = this.soupapi$modifiedText;
            } else {
                this.soupapi$modifiedText = null;
                this.soupapi$originalUsername = null;
            }
        } else {
            this.soupapi$modifiedText = null;
            this.soupapi$originalUsername = null;
        }
    }

    @Inject(method = "renderLabelIfPresent", at = @At("TAIL"))
    private void onRenderLabel(S state, MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState cameraState, CallbackInfo ci) {
        if (this.soupapi$modifiedText != null && this.soupapi$originalUsername != null) {
            Vec3d vec3d = state.nameLabelPos;
            if (vec3d != null) {
                TextRenderer textRenderer = this.getTextRenderer();
                float textWidth = -textRenderer.getWidth(this.soupapi$modifiedText) / 2;
                float badgeX = textWidth - 2.0F + 1.0F;
                float badgeY = -1.0F;
                boolean seeThrough = !state.sneaking;
                matrices.push();
                matrices.translate(vec3d.x, vec3d.y + 0.5, vec3d.z);
                matrices.multiply(cameraState.orientation);
                matrices.scale(0.025F, -0.025F, 0.025F);
                BadgeRenderer.queue3D(matrices, queue, badgeX, badgeY, seeThrough, state.light, this.soupapi$originalUsername);
                matrices.pop();
            }
        }

        state.displayName = this.soupapi$originalDisplayName;
        this.soupapi$originalDisplayName = null;
        this.soupapi$modifiedText = null;
        this.soupapi$originalUsername = null;
    }
}

