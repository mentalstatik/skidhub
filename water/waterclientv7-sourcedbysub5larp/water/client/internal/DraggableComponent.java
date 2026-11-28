package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;

public abstract class DraggableComponent {
  private final String string;
  private final DragPosition dragPosition;
  private final float amount;
  private final float primaryAmount;
  private boolean enabled;
  private List<SettingWidget> settingWidgets;

  protected DraggableComponent(String string2, float amount2, float primaryAmount2) {
    this.enabled = true;
    this.string = string2;
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.dragPosition = new DragPosition(amount2, primaryAmount2);
  }

  public String getString() {
    return this.string;
  }

  public String getStringForString() {
    return this.string;
  }

  public abstract float width();

  public DragCoordinates getAmountForDragPosition() {
    float amount2 = this.dragPosition.getAmount();
    return new DragCoordinates(amount2, this.dragPosition.getPrimaryAmount());
  }

  public abstract float height();

  public final List<SettingWidget> buildHudSettingsForSettingWidgets() {
    DragCoordinates.ensureInitialized();
    if (this.settingWidgets == null) {
      this.settingWidgets = this.buildHudSettings();
    }
    return this.settingWidgets;
  }

  public float heightForDraggableComponent() {
    return this.height();
  }

  final void getMatrices(DrawContext drawContext) {
    DragCoordinates.ensureInitialized();
    if (this.enabled) {
      this.dragPosition.getResetPrimaryDragSpring();
      float denaryAmount = this.dragPosition.getDenaryAmount();
      if (Math.abs(denaryAmount) < 0.01F) {
        try {
          this.render(drawContext);
        } finally {
          this.dragPosition.resetSecondaryEnabled();
        }
      } else {
        float x = this.dragPosition.getRenderX() + this.width() * 0.5F;
        float y = this.dragPosition.getRenderY() + this.height() * 0.5F;
        drawContext.getMatrices().pushMatrix();
        drawContext.getMatrices().translate(x, y);
        drawContext.getMatrices().rotate((float) Math.toRadians(denaryAmount));
        drawContext.getMatrices().translate(-x, -y);
        try {
          this.render(drawContext);
        } finally {
          drawContext.getMatrices().popMatrix();
          this.dragPosition.resetSecondaryEnabled();
        }
      }
    }
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public float widthForDraggableComponent() {
    return this.width();
  }

  protected List<SettingWidget> buildHudSettings() {
    return new ArrayList<>();
  }

  protected abstract void render(DrawContext drawContext);

  public boolean isEnabledForEnabled() {
    return this.enabled;
  }

  public void updateAmount() {
    this.dragPosition.updateAmount(this.amount);
    this.dragPosition.updatePrimaryAmount(this.primaryAmount);
    this.dragPosition.updateAmount();
  }

  final boolean matchesAmount(float floatValue, float floatValue2) {
    return this.dragPosition.matchesAmountWithAmountAmountAmount(
        floatValue, floatValue2, this.width(), this.height());
  }

  public DragPosition getDragPosition() {
    return this.dragPosition;
  }

  protected float getResetPrimaryDragSpring() {
    return this.dragPosition.getRenderX();
  }

  protected float getResetPrimaryDragSpringForDragPosition() {
    return this.dragPosition.getRenderY();
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }
}
