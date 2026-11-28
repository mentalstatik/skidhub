package water.client.internal;

import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class FontObject {
  public final String msdfFont;

  public FontObject(String text) {
    this.msdfFont = Objects.requireNonNull(text, "id");
  }

  @Override
  public boolean equals(Object value2) {
    FontRegistry.ensureInitialized();
    if (this == value2) {
      return true;
    } else if (value2 != null && this.getClass() == value2.getClass()) {
      FontObject fontObject = (FontObject) value2;
      return this.msdfFont.equals(fontObject.msdfFont);
    } else {
      return false;
    }
  }

  @Override
  public int hashCode() {
    return this.msdfFont.hashCode();
  }

  @Override
  public String toString() {
    return "FontObject(" + this.msdfFont + ")";
  }
}
