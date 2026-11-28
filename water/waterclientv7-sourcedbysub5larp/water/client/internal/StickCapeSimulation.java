package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import water.client.module.FeatureModule;

public class StickCapeSimulation implements CapeSimulation {
  public List<StickCapeSimulation.Point> points = new ArrayList<>();
  public List<StickCapeSimulation.Stick> sticks = new ArrayList<>();
  public CapeVector gravityDirection = new CapeVector(0.0F, -1.0F, 0.0F);
  public float gravity = 0.0F;
  public int count = 3;
  private float amount;
  public boolean sneaking;

  public StickCapeSimulation() {
    this.amount = 20.0F;
    this.sneaking = false;
  }

  @Override
  public boolean empty() {
    return this.sticks.isEmpty();
  }

  @Override
  public boolean init(int intValue) {
    if (this.points.size() != intValue) {
      this.points.clear();
      this.sticks.clear();
      for (int index = 0; index < intValue; index++) {
        StickCapeSimulation.Point point2 = new StickCapeSimulation.Point();
        point2.capeVector.y = -index;
        point2.capeVector.x = -index;
        point2.enabled = index == 0;
        this.points.add(point2);
        if (index > 0) {
          var sticks2 = this.sticks;
          StickCapeSimulation.Point point3 = this.points.get(index - 1);
          sticks2.add(new StickCapeSimulation.Stick(point3, point2));
        }
      }
      return true;
    } else {
      return false;
    }
  }

  private double isNaN(CapeVector capeVector2, CapeVector capeVector3, CapeVector capeVector4) {
    float floatValue = capeVector3.x - capeVector2.x;
    float floatValue2 = capeVector3.y - capeVector2.y;
    float floatValue3 = capeVector3.x - capeVector4.x;
    float floatValue4 = capeVector3.y - capeVector4.y;
    double naN =
        CapeMathUtils.isNaN(
            (floatValue * floatValue4 - floatValue2 * floatValue3),
            (floatValue * floatValue3 + floatValue2 * floatValue4));
    return naN * 180.0 / Math.PI;
  }

  private CapeVector computeCapeVector(
      CapeVector capeVector2, CapeVector capeVector3, double doubleValue) {
    CapeVector capeVectorWithCapeVector =
        capeVector2.clone().computeCapeVectorWithCapeVector(capeVector3);
    capeVectorWithCapeVector.computeAmount((float) doubleValue).computeCapeVector(capeVector2);
    return capeVectorWithCapeVector;
  }

  @Override
  public float getGravity() {
    return this.gravity;
  }

  @Override
  public List<CapeSimulationPoint> getPoints() {
    return ((java.util.List<water.client.internal.CapeSimulationPoint>)
        (java.util.List<water.client.internal.CapeSimulationPoint>)
            (java.util.List<water.client.internal.CapeSimulationPoint>) (Object) this.points);
  }

  @Override
  public boolean isSneaking() {
    return this.sneaking;
  }

  @Override
  public void setGravity(float gravity2) {
    this.gravity = gravity2;
  }

  @Override
  public void simulate() {
    this.computeCapeVectorForGravityDirection();
    this.resetX();
    this.computeCapeVectorForCapeVector();
    this.computeCapeVector();
    this.computeCapeVectorForCapeVector();
    this.computeCapeVectorForPoints();
    this.computeCapeVectorForSticks();
  }

  @Override
  public void applyMovement(CapeVector capeVector2) {
    this.points.get(0).primaryCapeVector.updateX(this.points.get(0).capeVector);
    this.points.get(0).capeVector.computeCapeVector(capeVector2);
    FeatureModule.ensureInitialized();
  }

  @Override
  public void setSneaking(boolean sneaking2) {
    this.sneaking = sneaking2;
  }

  @Override
  public void setGravityDirection(CapeVector gravityDirection2) {
    this.gravityDirection = gravityDirection2;
  }

  private void computeCapeVector() {
    for (int index = 0; index < this.count; index++) {
      for (int index2 = this.sticks.size() - 1; index2 >= 0; index2--) {
        StickCapeSimulation.Stick stick = this.sticks.get(index2);
        CapeVector capeVector2 =
            stick
                .point
                .capeVector
                .clone()
                .computeCapeVector(stick.primaryPoint.capeVector)
                .getCapeVector();
        CapeVector amount2 =
            stick
                .point
                .capeVector
                .clone()
                .computeCapeVectorWithCapeVector(stick.primaryPoint.capeVector)
                .computeAmount();
        if (!stick.point.enabled) {
          stick.point.capeVector =
              capeVector2
                  .clone()
                  .computeCapeVector(amount2.clone().computeCapeVector(stick.amount / 2.0F));
        }
        if (!stick.primaryPoint.enabled) {
          stick.primaryPoint.capeVector =
              capeVector2
                  .clone()
                  .computeCapeVectorWithCapeVector(
                      amount2.clone().computeCapeVector(stick.amount / 2.0F));
        }
      }
    }
  }

  private void computeCapeVectorForGravityDirection() {
    CapeVector capeVector2 = this.gravityDirection.clone().computeCapeVector(this.gravity * 0.05F);
    CapeVector capeVector3 = new CapeVector(0.0F, 0.0F, 0.0F);
    for (StickCapeSimulation.Point point2 : this.points) {
      if (!point2.enabled) {
        capeVector3.updateX(point2.capeVector);
        point2.capeVector.computeCapeVector(capeVector2);
        point2.primaryCapeVector.updateX(capeVector3);
      }
    }
  }

  private void computeCapeVectorForSticks() {
    for (int index = 0; index < this.sticks.size(); index++) {
      StickCapeSimulation.Stick stick = this.sticks.get(index);
      CapeVector amount2 =
          stick
              .point
              .capeVector
              .clone()
              .computeCapeVectorWithCapeVector(stick.primaryPoint.capeVector)
              .computeAmount();
      if (!stick.primaryPoint.enabled) {
        stick.primaryPoint.capeVector =
            stick
                .point
                .capeVector
                .clone()
                .computeCapeVectorWithCapeVector(amount2.computeCapeVector(stick.amount));
      }
    }
  }

  private void resetX() {
    StickCapeSimulation.Point point2 = this.points.get(0);
    for (int index = 1; index < this.points.size(); index++) {
      StickCapeSimulation.Point point3 = this.points.get(index);
      if (point3.capeVector.x - point2.capeVector.x > 0.0F) {
        point3.capeVector.x = point2.capeVector.x;
      }
      float floatValue;
      float floatValue2;
      if ((floatValue2 = point2.capeVector.z - point3.capeVector.z)
          > (floatValue =
              (float) index / this.points.size() * ((float) index / this.points.size()) * 5.0F)) {
        point3.capeVector.z = point2.capeVector.z - floatValue;
      }
      if (floatValue2 < -floatValue) {
        point3.capeVector.z = point2.capeVector.z + floatValue;
      }
    }
  }

  private void computeCapeVectorForPoints() {
    for (int index = 1; index < this.points.size() - 2; index++) {
      CapeVector capeVector2 = this.points.get(index).capeVector;
      CapeVector capeVector3 = this.points.get(index - 1).capeVector;
      CapeVector capeVector4 = this.points.get(index + 1).capeVector;
      double naN = this.isNaN(capeVector2, capeVector3, capeVector4);
      if (naN < -this.amount) {
        StickCapeSimulation.Point point2 = this.points.get(index + 1);
        capeVector3 = this.points.get(index).capeVector;
        double doubleValue = -this.amount * 2.0F;
        CapeVector capeVector6 = this.points.get(index - 1).capeVector;
        point2.capeVector = this.computeCapeVector(capeVector3, capeVector6, doubleValue);
      }
      if (naN > this.amount) {
        StickCapeSimulation.Point point3 = this.points.get(index + 1);
        capeVector3 = this.points.get(index).capeVector;
        double doubleValue2 = this.amount * 2.0F;
        CapeVector capeVector8 = this.points.get(index - 1).capeVector;
        point3.capeVector = this.computeCapeVector(capeVector3, capeVector8, doubleValue2);
      }
    }
  }

  private void computeCapeVectorForCapeVector() {
    int index = 0;
    boolean flag;
    do {
      flag = false;
      for (int index2 = 0; index2 < this.points.size(); index2++) {
        for (int index3 = index2 + 1; index3 < this.points.size(); index3++) {
          StickCapeSimulation.Point point2 = this.points.get(index2);
          StickCapeSimulation.Point point3 = this.points.get(index3);
          CapeVector capeVectorWithCapeVector =
              point2.capeVector.clone().computeCapeVectorWithCapeVector(point3.capeVector);
          if (capeVectorWithCapeVector.getAmount() < 0.99) {
            flag = true;
            index++;
            capeVectorWithCapeVector.computeAmount();
            CapeVector capeVector2 =
                point2.capeVector.clone().computeCapeVector(point3.capeVector).getCapeVector();
            if (!point2.enabled) {
              point2.capeVector =
                  capeVector2
                      .clone()
                      .computeCapeVector(capeVectorWithCapeVector.clone().computeCapeVector(0.5F));
            }
            if (!point3.enabled) {
              point3.capeVector =
                  capeVector2
                      .clone()
                      .computeCapeVectorWithCapeVector(
                          capeVectorWithCapeVector.clone().computeCapeVector(0.5F));
            }
          }
        }
      }
    } while (flag && index < 32);
  }

  public static class Point implements CapeSimulationPoint {
    public CapeVector capeVector = new CapeVector(0.0F, 0.0F, 0.0F);
    public CapeVector primaryCapeVector = new CapeVector(0.0F, 0.0F, 0.0F);
    public boolean enabled;

    @Override
    public float getLerpX(float floatValue) {
      return CapeMathUtils.quaternaryComputeAmount(
          floatValue, this.primaryCapeVector.x, this.capeVector.x);
    }

    @Override
    public float getLerpY(float floatValue) {
      return CapeMathUtils.quaternaryComputeAmount(
          floatValue, this.primaryCapeVector.y, this.capeVector.y);
    }

    @Override
    public float getLerpZ(float floatValue) {
      return CapeMathUtils.quaternaryComputeAmount(
          floatValue, this.primaryCapeVector.z, this.capeVector.z);
    }
  }

  public static class Stick {
    public StickCapeSimulation.Point point;
    public StickCapeSimulation.Point primaryPoint;
    public float amount;

    public Stick(StickCapeSimulation.Point point2, StickCapeSimulation.Point primaryPoint2) {
      this.point = point2;
      this.primaryPoint = primaryPoint2;
      this.amount = 1.0F;
    }
  }
}
