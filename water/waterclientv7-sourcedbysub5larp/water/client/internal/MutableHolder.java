package water.client.internal;

import java.util.Objects;

public final class MutableHolder<T> {
  private T root;
  private static final String elementCodec = "Holder{value=";

  public MutableHolder() {
    Object value = null;
    this.root = (T) value;
  }

  public MutableHolder(T root2) {
    Object value = root2;
    this.root = (T) value;
  }

  @Override
  public boolean equals(Object value) {
    if (this == value) {
      return true;
    } else if (!(value instanceof MutableHolder mutableHolder)) {
      return false;
    } else {
      return Objects.equals(this.root, mutableHolder.root);
    }
  }

  @Override
  public String toString() {
    return elementCodec + this.root + "}";
  }

  @Override
  public int hashCode() {
    return Objects.hashCode(this.root);
  }

  public T getRoot() {
    return this.root;
  }

  public void setRoot(T root2) {
    Object value = root2;
    this.root = (T) value;
  }
}
