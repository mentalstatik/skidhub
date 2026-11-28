package com.zenya.utils;

import com.zenya.utils.renderer.RenderUtil;
import java.awt.Color;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;

public final class ChunkDebugToast implements Toast {
  private final String coordinates;
  private final String title;
  private final int accent;
  private Visibility visibility = Visibility.SHOW;

  public ChunkDebugToast(int x, int y, int z, Color color) {
    this("Chunk signature found", x, y, z, color);
  }

  public ChunkDebugToast(String title, int x, int y, int z, Color color) {
    this.title = title;
    coordinates = "X " + x + "   Y " + y + "   Z " + z;
    accent = color.getRGB() | 0xff000000;
  }

  @Override
  public int getWidth() {
    return 244;
  }

  @Override
  public int getHeight() {
    return 48;
  }

  @Override
  public Visibility getVisibility() {
    return visibility;
  }

  @Override
  public void update(ToastManager manager, long time) {
    visibility =
        time >= 5200 * manager.getNotificationDisplayTimeMultiplier()
            ? Visibility.HIDE
            : Visibility.SHOW;
  }

  @Override
  public void draw(DrawContext ctx, TextRenderer tr, long time) {
    ctx.drawDeferredElements();
    RenderUtil.drawRoundedRect(ctx, 0, 0, 244, 48, 10f, 0xF01B212B, false);
    RenderUtil.drawRoundedRect(ctx, 8, 9, 3, 30, 1.5f, accent, false);
    ZenyaFont.draw(ctx, tr, title, 20, 10, accent, false);
    ZenyaFont.draw(ctx, tr, tr.trimToWidth(coordinates, 214), 20, 27, 0xFFF5F6FA, false);
    ctx.drawDeferredElements();
  }
}
