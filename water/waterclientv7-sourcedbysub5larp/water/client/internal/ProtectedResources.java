package water.client.internal;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class ProtectedResources {
  private static final byte[] MAGIC = new byte[] {-111, 18, 18, 18, 9, 17, 71, 1};

  private ProtectedResources() {}

  public static InputStream decode(InputStream inputStream) throws IOException {
    if (inputStream == null) {
      return null;
    }
    PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, MAGIC.length);
    try {
      byte[] nBytes = pushbackInputStream.readNBytes(MAGIC.length);
      if (!Arrays.equals(nBytes, MAGIC)) {
        pushbackInputStream.unread(nBytes);
        return pushbackInputStream;
      }
      try (pushbackInputStream) {
        byte[] nBytes2 = pushbackInputStream.readNBytes(12);
        if (nBytes2.length != 12) {
          throw new IOException("Invalid protected resource");
        }
        Cipher instance = Cipher.getInstance("AES/GCM/NoPadding");
        SecretKeySpec secretKeySpec =
            new SecretKeySpec(
                Base64.getDecoder().decode("55G9Wb/sJ3Z3u7KyYzHVrAzsgpoiFBUcqZKHbjETFJY="), "AES");
        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(128, nBytes2);
        instance.init(2, secretKeySpec, gcmParameterSpec);
        byte[] bytes = MAGIC;
        instance.updateAAD(bytes);
        byte[] allBytes = pushbackInputStream.readAllBytes();
        return new ByteArrayInputStream(instance.doFinal(allBytes));
      }
    } catch (GeneralSecurityException failure) {
      pushbackInputStream.close();
      throw new IOException("Protected resource integrity failure", failure);
    } catch (IOException | RuntimeException failure2) {
      pushbackInputStream.close();
      throw failure2;
    }
  }
}
