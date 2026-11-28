package water.client.internal;

import java.util.Collections;
import java.util.List;
import net.minecraft.client.gui.DrawContext;

public final class SplitComponent extends DraggableComponent {
  private boolean enabled;

  private static final EasingFunction EASING_FUNCTION = Easings.secondaryEASING_FUNCTION;
  private final float width;
  private final float height;
  private final float amount;
  private final DraggableComponent draggableComponent;
  private final Timer timer = new Timer();

  public SplitComponent(
      String text,
      float floatValue,
      float floatValue2,
      float width2,
      float height2,
      float amount2,
      DraggableComponent draggableComponent2) {
    super(text, floatValue, floatValue2);
    this.width = width2;
    this.height = height2;
    this.amount = amount2;
    this.draggableComponent = draggableComponent2;
  }

  public DraggableComponent getDraggableComponent() {
    return this.draggableComponent;
  }

  @Override
  public float width() {
    return this.width;
  }

  @Override
  public float height() {
    return this.height;
  }

  @Override
  protected void render(DrawContext drawContext) {}

  @Override
  protected List<SettingWidget> buildHudSettings() {
    return Collections.emptyList();
  }

  public float getAmount() {
    return this.amount;
  }
}
