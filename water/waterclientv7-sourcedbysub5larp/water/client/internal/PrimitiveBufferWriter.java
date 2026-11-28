package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class PrimitiveBufferWriter {
  private static final String elementCodec = "Unsupported type: ";

  public static <T extends Number> T computeGetClass(T value2, T value3, double doubleValue) {
    double doubleValue2 = value2.doubleValue();
    double doubleValue3 = value3.doubleValue();
    double doubleValue4 = doubleValue2 + doubleValue * (doubleValue3 - doubleValue2);
    if (value2 instanceof Integer) {
      return (T) (Object) ((int) Math.round(doubleValue4));
    } else if (value2 instanceof Double) {
      return (T) (Object) doubleValue4;
    } else if (value2 instanceof Float) {
      return (T) (Object) ((float) doubleValue4);
    } else if (value2 instanceof Long) {
      return (T) (Object) Math.round(doubleValue4);
    } else if (value2 instanceof Short) {
      return (T) (Object) ((short) Math.round(doubleValue4));
    } else if (value2 instanceof Byte) {
      return (T) (Object) ((byte) Math.round(doubleValue4));
    } else {
      throw new IllegalArgumentException(elementCodec + value2.getClass().getSimpleName());
    }
  }
}
