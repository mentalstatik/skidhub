package water.client.internal;

public interface CapeSimulationPoint {
  float getLerpX(float floatValue);

  float getLerpY(float floatValue);

  float getLerpZ(float floatValue);

  default CapeVector getLerpXWithAmount(float floatValue) {
    return new CapeVector(
        this.getLerpX(floatValue), this.getLerpY(floatValue), this.getLerpZ(floatValue));
  }
}
