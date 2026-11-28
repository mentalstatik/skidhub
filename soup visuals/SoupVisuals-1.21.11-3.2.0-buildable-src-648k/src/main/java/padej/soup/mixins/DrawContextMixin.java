package padej.soup.mixins;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import padej.protect.ProtIgnore;
import padej.soup.base.QuickImports;
import padej.soup.base.util.render.ItemBatchMode;
import padej.soup.base.util.render.ItemOverlayRenderer;
import padej.soup.implement.features.modules.hud.ItemOverlay;

@ProtIgnore
@Mixin(DrawContext.class)
public abstract class DrawContextMixin implements QuickImports {
    @Unique
    private static final ThreadLocal<Boolean> IS_SCALING = ThreadLocal.withInitial(() -> false);

    @Shadow
    public abstract Matrix3x2fStack getMatrices();

    @Inject(method = "Lnet/minecraft/client/gui/DrawContext;drawItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/world/World;Lnet/minecraft/item/ItemStack;III)V", at = @At("HEAD"))
    private void onDrawItemScaleStart(LivingEntity entity, World world, ItemStack stack, int x, int y, int seed, CallbackInfo ci) {
        if (!IS_SCALING.get()) {
            boolean enabled;
            boolean scaleEnabled;
            float scale;
            if (ItemBatchMode.isActive()) {
                enabled = ItemBatchMode.cachedEnabled;
                scaleEnabled = ItemBatchMode.cachedScaleEnabled;
                scale = ItemBatchMode.cachedScaleValue;
            } else {
                ItemOverlay itemOverlay = ItemOverlay.getInstance();
// Sourced by 648k.exe
                enabled = itemOverlay.isEnabled();
                scaleEnabled = enabled && itemOverlay.getEnableItemScale().isValue();
                scale = scaleEnabled ? itemOverlay.getItemScale().getValue() : 1.0F;
            }

            if (enabled && scaleEnabled && scale != 1.0F) {
                IS_SCALING.set(true);
                Matrix3x2fStack matrices = this.getMatrices();
                matrices.pushMatrix();
                float centerX = x + 8;
                float centerY = y + 8;
                matrices.translate(centerX, centerY);
                matrices.scale(scale, scale);
                matrices.translate(-centerX, -centerY);
            }
        }
    }

    @Inject(method = "Lnet/minecraft/client/gui/DrawContext;drawItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/world/World;Lnet/minecraft/item/ItemStack;III)V", at = @At("RETURN"))
    private void onDrawItemScaleEnd(LivingEntity entity, World world, ItemStack stack, int x, int y, int seed, CallbackInfo ci) {
        if (IS_SCALING.get()) {
            Matrix3x2fStack matrices = this.getMatrices();
            matrices.popMatrix();
            IS_SCALING.set(false);
        }
    }

    @Inject(method = "drawItemBar", at = @At("HEAD"), cancellable = true)
    private void onDrawItemBar(ItemStack stack, int x, int y, CallbackInfo ci) {
        if (ItemOverlayRenderer.renderItemBar((DrawContext)(Object)this, stack, x, y)) {
            ci.cancel();
        }
    }

    @Inject(method = "drawStackCount", at = @At("HEAD"), cancellable = true)
    private void onDrawStackCount(TextRenderer textRenderer, ItemStack stack, int x, int y, @Nullable String stackCountText, CallbackInfo ci) {
        if (ItemOverlayRenderer.renderStackCount((DrawContext)(Object)this, textRenderer, stack, x, y, stackCountText)) {
            ci.cancel();
        }
    }

    @Inject(method = "drawCooldownProgress", at = @At("HEAD"), cancellable = true)
    private void onDrawCooldownProgress(ItemStack stack, int x, int y, CallbackInfo ci) {
        float cooldownProgress = mc.player == null
            ? 0.0F
            : mc.player.getItemCooldownManager().getCooldownProgress(stack, mc.getRenderTickCounter().getTickProgress(true));
        if (ItemOverlayRenderer.renderCooldownProgress((DrawContext)(Object)this, x, y, cooldownProgress)) {
            ci.cancel();
        }
    }
}

