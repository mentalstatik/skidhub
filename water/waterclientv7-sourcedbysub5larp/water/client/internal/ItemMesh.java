package water.client.internal;

import java.util.List;

public record ItemMesh(List<ItemQuad> quads, boolean animated, Object specialRenderer) {
  public ItemMesh(List<ItemQuad> quads2) {
    this(quads2, false, null);
  }

  public ItemMesh(List<ItemQuad> quads2, Object specialRenderer2) {
    this(quads2, false, specialRenderer2);
  }

  public List<ItemQuad> quads() {
    return this.quads;
  }

  public boolean animated() {
    return this.animated;
  }

  public Object specialRenderer() {
    return this.specialRenderer;
  }
}
