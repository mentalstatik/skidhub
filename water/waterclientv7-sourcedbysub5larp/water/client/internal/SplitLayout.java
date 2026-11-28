package water.client.internal;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import water.client.module.FeatureModule;

public final class SplitLayout {
  private static final SplitLayout INSTANCE = new SplitLayout();
  private static final EasingFunction EASING_FUNCTION =
      doubleValue -> 1.0 - Math.pow(1.0 - doubleValue, 4.0);
  private static final float AMOUNT = (float) Math.ceil(40.0) + 4.0F;
  private final List<SplitLayout.SplitAnimation> splitAnimations = new ArrayList<>();
  private final Set<DraggableComponent> draggableComponents = new HashSet<>();
  private final Map<DraggableComponent, ArrayDeque<SplitComponent>>
      splitComponentsByDraggableComponent = new HashMap<>();
  private final Map<DraggableComponent, SplitLayout.SnapTarget> snapTargetsByDraggableComponent =
      new HashMap<>();
  private int count;
  private static final String elementCodec = "split_";

  private SplitLayout() {}

  public boolean matchesState() {
    return false;
  }

  public static SplitLayout getINSTANCE() {
    return INSTANCE;
  }

  public void getDragPosition() {
    DragCoordinates.ensureInitialized();
    if (!this.splitAnimations.isEmpty()) {
      for (SplitLayout.SplitAnimation splitAnimation : this.splitAnimations) {
        float floatValue = Math.max(0.0F, Math.min(1.0F, splitAnimation.timer.getAmount()));
        float floatValue2 = splitAnimation.secondaryAmount * 0.5F;
        float floatValue3 = splitAnimation.tertiaryAmount * 0.5F;
        float floatValue4 = splitAnimation.width * 0.5F;
        float floatValue5 = splitAnimation.height * 0.5F;
        float floatValue6;
        float floatValue7;
        float floatValue8;
        float floatValue9;
        if (splitAnimation.draggableComponent == null) {
          floatValue9 = splitAnimation.val$block.getDragPosition().getRenderX();
          floatValue8 = splitAnimation.val$block.getDragPosition().getRenderY();
          floatValue7 = floatValue9 + (splitAnimation.quinaryAmount - splitAnimation.amount);
          floatValue6 = floatValue8 + (splitAnimation.senaryAmount - splitAnimation.primaryAmount);
        } else {
          floatValue9 = splitAnimation.val$block.getDragPosition().getRenderX();
          floatValue8 = splitAnimation.val$block.getDragPosition().getRenderY();
          floatValue7 = splitAnimation.draggableComponent.getDragPosition().getRenderX();
          floatValue6 = splitAnimation.draggableComponent.getDragPosition().getRenderY();
        }
        float floatValue10 = floatValue9 + floatValue2;
        float floatValue11 = floatValue8 + floatValue3;
        float floatValue12 = floatValue7 + floatValue4;
        float floatValue13 = floatValue6 + floatValue5;
        float floatValue14 = floatValue10 + (floatValue12 - floatValue10) * floatValue;
        float floatValue15 = floatValue11 + (floatValue13 - floatValue11) * floatValue;
        float floatValue16 = floatValue4 * floatValue;
        float floatValue17 = floatValue5 * floatValue;
        float floatValue18 =
            Math.min(splitAnimation.quaternaryAmount, Math.min(floatValue16, floatValue17));
        float x2 = Math.min(floatValue9, floatValue14 - floatValue16) - AMOUNT;
        float y2 = Math.min(floatValue8, floatValue15 - floatValue17) - AMOUNT;
        float floatValue19 =
            Math.max(floatValue9 + splitAnimation.secondaryAmount, floatValue14 + floatValue16)
                + AMOUNT;
        float floatValue20 =
            Math.max(floatValue8 + splitAnimation.tertiaryAmount, floatValue15 + floatValue17)
                + AMOUNT;
        float floatValue21 = computeAmount(0.0F, 0.12F, floatValue);
        float floatValue22 =
            (40.0F * floatValue21) * (1.0F - computeAmount(0.7F, 1.0F, floatValue));
        int count2 =
            ClientSplitBuffer.computeCount(
                (floatValue10 - x2),
                (floatValue11 - y2),
                floatValue2,
                floatValue3,
                (floatValue14 - x2),
                (floatValue15 - y2),
                floatValue16,
                floatValue17,
                floatValue18,
                floatValue22);
        if (count2 > 0) {
          this.snapTargetsByDraggableComponent.put(
              splitAnimation.val$block,
              new SplitLayout.SnapTarget(
                  x2,
                  y2,
                  (floatValue19 - x2),
                  (floatValue20 - y2),
                  splitAnimation.quaternaryAmount,
                  count2,
                  floatValue14 - floatValue16,
                  floatValue15 - floatValue17,
                  floatValue16 * 2.0F,
                  floatValue17 * 2.0F,
                  floatValue18));
        }
      }
    }
  }

  public SplitLayout.SnapTarget computeSnapTarget(DraggableComponent draggableComponent2) {
    return this.snapTargetsByDraggableComponent.get(draggableComponent2);
  }

  public boolean matchesDraggableComponent(DraggableComponent draggableComponent2) {
    return this.draggableComponents.contains(draggableComponent2);
  }

  private void remove(DraggableComponent draggableComponent2) {
    DragCoordinates.ensureInitialized();
    for (ArrayDeque arrayDeque : this.splitComponentsByDraggableComponent.values()) {
      arrayDeque.remove(draggableComponent2);
    }
  }

  public void beginFrame() {
    ClientSplitBuffer.resetCount();
    DragCoordinates.ensureInitialized();
    this.snapTargetsByDraggableComponent.clear();
    if (!this.splitAnimations.isEmpty()) {
      var iterator = this.splitAnimations.iterator();
      while (iterator.hasNext()) {
        SplitLayout.SplitAnimation splitAnimation = iterator.next();
        splitAnimation.timer.matchesState();
        if (splitAnimation.timer.canDistance()) {
          if (splitAnimation.draggableComponent != null) {
            DragManager.getINSTANCE().remove(splitAnimation.draggableComponent);
            this.draggableComponents.remove(splitAnimation.draggableComponent);
            DraggableComponent draggableComponent2 = splitAnimation.draggableComponent;
            this.remove(draggableComponent2);
          } else if (!splitAnimation.enabled) {
            int count2;
            int intValue = count2 = this.count + 1;
            this.count = count2;
            String text = elementCodec + intValue;
            float floatValue =
                splitAnimation.val$block.getDragPosition().getRenderX()
                    + (splitAnimation.quinaryAmount - splitAnimation.amount);
            float floatValue2 =
                splitAnimation.val$block.getDragPosition().getRenderY()
                    + (splitAnimation.senaryAmount - splitAnimation.primaryAmount);
            SplitComponent splitComponent =
                new SplitComponent(
                    text,
                    floatValue,
                    floatValue2,
                    splitAnimation.width,
                    splitAnimation.height,
                    splitAnimation.quaternaryAmount,
                    splitAnimation.val$block);
            DragManager.getINSTANCE().applyDragManager(splitComponent);
            this.splitComponentsByDraggableComponent
                .computeIfAbsent(
                    splitAnimation.val$block, draggableComponent3 -> new ArrayDeque<>())
                .push(splitComponent);
          }
          iterator.remove();
        }
      }
    }
  }

  public boolean matchesDraggableComponentForSplitAnimations(
      DraggableComponent draggableComponent2) {
    DragCoordinates.ensureInitialized();
    for (SplitLayout.SplitAnimation splitAnimation : this.splitAnimations) {
      if (splitAnimation.val$block == draggableComponent2
          || splitAnimation.draggableComponent == draggableComponent2) {
        return true;
      }
    }
    return false;
  }

  private static float computeAmount(float floatValue, float floatValue2, float floatValue3) {
    float floatValue4 =
        Math.max(0.0F, Math.min(1.0F, (floatValue3 - floatValue) / (floatValue2 - floatValue)));
    return floatValue4 * floatValue4 * (3.0F - 2.0F * floatValue4);
  }

  private static double max(float rainGradient, float floatValue) {
    double doubleValue = Math.max(rainGradient, floatValue);
    return Math.max(0.42, Math.min(1.1, 0.25 + doubleValue * 0.00275));
  }

  public static final class SnapTarget {
    public final float x;
    public final float y;
    public final float width;
    public final float height;
    public final float amount;
    public final int splitIndex;
    public final float xAmount;
    public final float yAmount;
    public final float widthAmount;
    public final float heightAmount;
    public final float primaryAmount;

    private SnapTarget(
        float x2,
        float y2,
        float width2,
        float height2,
        float amount2,
        int splitIndex2,
        float x3,
        float y3,
        float width3,
        float height3,
        float primaryAmount2) {
      this.x = x2;
      this.y = y2;
      this.width = width2;
      this.height = height2;
      this.amount = amount2;
      this.splitIndex = splitIndex2;
      this.xAmount = x3;
      this.yAmount = y3;
      this.widthAmount = width3;
      this.heightAmount = height3;
      this.primaryAmount = primaryAmount2;
    }
  }

  private static class SplitAnimation {
    final DraggableComponent val$block;
    final DraggableComponent draggableComponent;
    final float amount;
    final float primaryAmount;
    final float secondaryAmount;
    final float tertiaryAmount;
    final float quaternaryAmount;
    final float width;
    final float height;
    final float quinaryAmount;
    final float senaryAmount;
    final Timer timer = new Timer();
    final double distance;
    boolean enabled;

    SplitAnimation(
        DraggableComponent val$block2,
        DraggableComponent draggableComponent2,
        float amount2,
        float primaryAmount2,
        float secondaryAmount2,
        float tertiaryAmount2,
        float quaternaryAmount2,
        float width2,
        float height2,
        float quinaryAmount2,
        float senaryAmount2) {
      DragCoordinates.ensureInitialized();
      this.val$block = val$block2;
      this.draggableComponent = draggableComponent2;
      this.amount = amount2;
      this.primaryAmount = primaryAmount2;
      this.secondaryAmount = secondaryAmount2;
      this.tertiaryAmount = tertiaryAmount2;
      this.quaternaryAmount = quaternaryAmount2;
      this.width = width2;
      this.height = height2;
      this.quinaryAmount = quinaryAmount2;
      this.senaryAmount = senaryAmount2;
      float rainGradient = Math.abs(quinaryAmount2 - amount2);
      float floatValue = Math.abs(senaryAmount2 - primaryAmount2);
      this.distance = SplitLayout.max(rainGradient, floatValue);
      FeatureModule.ensureInitialized();
    }
  }
}
