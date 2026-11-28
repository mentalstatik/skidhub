package water.client.internal;

public class CapePhysics {
  public float x;
  public float y;
  public float z;
  public float w;

  public CapePhysics(float x2, float y2, float z2, float w2) {
    this.x = x2;
    this.y = y2;
    this.z = z2;
    this.w = w2;
  }

  public CapeVector getCapeVector() {
    return new CapeVector(this.x, this.y, this.z);
  }
}
