package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateDragManager;
import water.client.internal.AlternateEventManager;
import water.client.internal.AlternateHudRenderEvent;
import water.client.internal.AlternateRadarHud;
import water.client.internal.AlternateTargetHud;
import water.client.internal.AnimationSystem;
import water.client.internal.ClientBootstrap;
import water.client.internal.FontRegistry;
import water.client.internal.GlAttachmentIds;
import water.client.internal.GlStateTracker;
import water.client.internal.Renderer2D;
import water.client.internal.alternate.HudModule;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(InGameHud.class)
public class InGameHudIsHudModuleEnabledMixin {
  private static boolean isHudModuleEnabled() {
    HudModule hudModule =
        ClientBootstrap.INSTANCE.manager != null
            ? ClientBootstrap.INSTANCE.manager.get(HudModule.class)
            : null;
    return hudModule != null && hudModule.enabled;
  }

  private static boolean isCustomPotionsActive() {
    return isHudModuleEnabled() && HudModule.interfaceElementsSetting.isEnabled("Potion List");
  }

  @Inject(method = "renderStatusEffectOverlay", at = @At("HEAD"), cancellable = true)
  private void onRenderStatusEffects(
      DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    if (isCustomPotionsActive()) {
      callbackInfo.cancel();
    }
  }

  // Please report this to the Vineflower issue tracker, at
  // https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the
  // rights to distribute it!)
  @Inject(method = "render", at = @At("RETURN"))
  private void onRenderHud(
      DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    if (ClientBootstrap.isPrimaryEnabled()) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null
          && instance.player != null
          && instance.world != null
          && instance.getWindow() != null) {
        int framebufferWidth = instance.getWindow().getFramebufferWidth();
        int framebufferHeight = instance.getWindow().getFramebufferHeight();
        if (framebufferWidth > 0 && framebufferHeight > 0) {
          GlStateTracker.Snapshot integer = GlStateTracker.getInteger();
          int framebuffer = 0;
          boolean flag = false /* VF: Semaphore variable */;
          label569:
          {
            label570:
            {
              try {
                flag = true;
                ClientBootstrap.resetGlRenderBackend();
                Framebuffer framebuffer2 = instance.getFramebuffer();
                int texture =
                    framebuffer2 == null ? 0 : GlAttachmentIds.computeGetClass(framebuffer2);
                if (texture <= 0) {
                  flag = false;
                  break label569;
                }
                framebuffer = GL30.glGenFramebuffers();
                GL30.glBindFramebuffer(36160, framebuffer);
                GL30.glFramebufferTexture2D(36160, 36064, 3553, texture, 0);
                GL11.glDrawBuffer(36064);
                if (GL30.glCheckFramebufferStatus(36160) != 36053) {
                  flag = false;
                  break label570;
                }
                AnimationSystem.getINSTANCE().update();
                Renderer2D applyClientBootstrap = ClientBootstrap.getApplyClientBootstrap();
                if (applyClientBootstrap != null) {
                  AlternateDragManager instance2 = AlternateDragManager.getINSTANCE();
                  instance2.isFinite(
                      instance, applyClientBootstrap, framebufferWidth, framebufferHeight);
                  boolean flag2 = false;
                  boolean flag3 = false /* VF: Semaphore variable */;
                  try {
                    flag3 = true;
                    applyClientBootstrap.clear(framebufferWidth, framebufferHeight);
                    flag2 = true;
                    AlternateEventManager.computeGetClass(
                        new AlternateHudRenderEvent(
                            instance,
                            applyClientBootstrap,
                            FontRegistry.fontObject,
                            framebufferWidth,
                            framebufferHeight,
                            drawContext));
                    flag3 = false;
                  } finally {
                    if (flag3) {
                      try {
                        if (flag2) {
                          applyClientBootstrap.clearForBackendShapes();
                        }
                      } finally {
                        instance2.resetEnabled();
                      }
                    }
                  }
                  try {
                    applyClientBootstrap.clearForBackendShapes();
                  } finally {
                    instance2.resetEnabled();
                  }
                  flag = false;
                } else {
                  flag = false;
                }
              } finally {
                if (flag) {
                  try {
                    if (framebuffer != 0) {
                      GL30.glDeleteFramebuffers(framebuffer);
                    }
                  } finally {
                    GlStateTracker.bindBuffer(integer);
                  }
                }
              }
              try {
                if (framebuffer != 0) {
                  GL30.glDeleteFramebuffers(framebuffer);
                }
              } finally {
                GlStateTracker.bindBuffer(integer);
              }
              AlternateTargetHud.getMatrices(drawContext);
              AlternateRadarHud.draw(drawContext);
              return;
            }
            try {
              if (framebuffer != 0) {
                GL30.glDeleteFramebuffers(framebuffer);
              }
            } finally {
              GlStateTracker.bindBuffer(integer);
            }
            return;
          }
          GlStateTracker.bindBuffer(integer);
        }
      }
    }
  }
}
