package water.client.internal;

import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

@Environment(EnvType.CLIENT)
public class AlternateHudRenderEvent extends AlternateCancellableEvent {
  private final MinecraftClient client;
  private final Renderer2D renderer2D;
  private final FontObject fontObject;
  private final int count;
  private final int primaryCount;
  private final DrawContext drawContext;

  public AlternateHudRenderEvent(
      MinecraftClient minecraftClient,
      Renderer2D renderer2D2,
      FontObject fontObject2,
      int count2,
      int primaryCount2,
      DrawContext drawContext2) {
    this.client = Objects.requireNonNull(minecraftClient, "client");
    AlternatePacketEvent.ensureInitialized();
    this.renderer2D = Objects.requireNonNull(renderer2D2, "renderer");
    this.fontObject = Objects.requireNonNull(fontObject2, "defaultFont");
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.drawContext = drawContext2;
  }

  public MinecraftClient getClient() {
    return this.client;
  }

  public Renderer2D getRenderer2D() {
    return this.renderer2D;
  }

  public FontObject getFontObject() {
    return this.fontObject;
  }

  public int getCount() {
    return this.count;
  }

  public int getPrimaryCount() {
    return this.primaryCount;
  }

  public DrawContext getDrawContext() {
    return this.drawContext;
  }
}
