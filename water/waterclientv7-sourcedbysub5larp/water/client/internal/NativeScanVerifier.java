package water.client.internal;

import com.sun.jna.Function;
import com.sun.jna.NativeLibrary;

final class NativeScanVerifier {
  private static Function function = null;

  private static NativeLibrary nativeLibrary = null;

  static synchronized boolean matchesBytes(byte[] bytes, byte[] bytes2) throws Exception {
    return false;
  }
}
