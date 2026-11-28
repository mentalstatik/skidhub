package water.client.internal;

public class CapeVector {
  public float x;
  public float y;
  public float z;

  public CapeVector(float x2, float y2, float z2) {
    this.x = x2;
    this.y = y2;
    this.z = z2;
  }

  public CapeVector() {}

  @Override
  public boolean equals(Object value) {
    if (value == this) {
      return true;
    } else if (!(value instanceof CapeVector capeVector)) {
      return false;
    } else if (!capeVector.matchesObject(this)) {
      return false;
    } else if (Float.compare(this.x, capeVector.x) != 0) {
      return false;
    } else {
      return Float.compare(this.y, capeVector.y) != 0
          ? false
          : Float.compare(this.z, capeVector.z) == 0;
    }
  }

  @Override
  public String toString() {
    float z2 = this.z;
    float y2 = this.y;
    float x2 = this.x;
    return "Vector3(x=" + x2 + ", y=" + y2 + ", z=" + z2 + ")";
  }

  @Override
  public int hashCode() {
    int intValue = 59 + Float.floatToIntBits(this.x);
    intValue = intValue * 59 + Float.floatToIntBits(this.y);
    return intValue * 59 + Float.floatToIntBits(this.z);
  }

  public CapeVector clone() {
    return new CapeVector(this.x, this.y, this.z);
  }

  public void updateX(CapeVector capeVector) {
    this.x = capeVector.x;
    this.y = capeVector.y;
    this.z = capeVector.z;
  }

  public CapeVector computeCapeVector(CapeVector capeVector) {
    this.x = this.x + capeVector.x;
    this.y = this.y + capeVector.y;
    this.z = this.z + capeVector.z;
    return this;
  }

  public CapeVector computeCapeVector(float floatValue, float floatValue2, float floatValue3) {
    this.x += floatValue;
    this.y += floatValue2;
    this.z += floatValue3;
    return this;
  }

  public CapeVector computeAmount() {
    float amountAndSqrt =
        CapeMathUtils.computeAmountAndSqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    if (amountAndSqrt < 1.0E-4F) {
      this.x = 0.0F;
      this.y = 0.0F;
      this.z = 0.0F;
    } else {
      this.x /= amountAndSqrt;
      this.y /= amountAndSqrt;
      this.z /= amountAndSqrt;
    }
    return this;
  }

  public CapeVector getCapeVector() {
    this.x /= 2.0F;
    this.y /= 2.0F;
    this.z /= 2.0F;
    return this;
  }

  public CapeVector computeCapeVectorWithCapeVector(CapeVector capeVector) {
    this.x = this.x - capeVector.x;
    this.y = this.y - capeVector.y;
    this.z = this.z - capeVector.z;
    return this;
  }

  public float getAmount() {
    return this.x * this.x + this.y * this.y + this.z * this.z;
  }

  public CapeVector computeCapeVectorForCapeVector(CapeVector capeVector) {
    float x2 = this.x;
    float y2 = this.y;
    float z2 = this.z;
    float x3 = capeVector.x;
    float y3 = capeVector.y;
    float z3 = capeVector.z;
    this.x = y2 * z3 - z2 * y3;
    this.y = z2 * x3 - x2 * z3;
    this.z = x2 * y3 - y2 * x3;
    return this;
  }

  public CapeVector computeCapeVector(float floatValue) {
    this.x *= floatValue;
    this.y *= floatValue;
    this.z *= floatValue;
    return this;
  }

  public CapeVector computeAmount(float floatValue) {
    float x2 = this.x;
    float y2 = this.y;
    floatValue = (float) Math.toRadians(floatValue);
    this.x =
        CapeMathUtils.computeAmountWithAmount(floatValue) * x2
            - CapeMathUtils.computeAmount(floatValue) * y2;
    this.y =
        CapeMathUtils.computeAmount(floatValue) * x2
            + CapeMathUtils.computeAmountWithAmount(floatValue) * y2;
    return this;
  }

  protected boolean matchesObject(Object value) {
    return value instanceof CapeVector;
  }
}
