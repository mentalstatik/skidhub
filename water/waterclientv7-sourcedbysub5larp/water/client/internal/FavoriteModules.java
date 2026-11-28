package water.client.internal;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import water.client.module.FeatureCategory;

public final class FavoriteModules<T> {
  private final Set<T> set = new LinkedHashSet<>();

  public void applyFavoriteModules(T value) {
    this.set.add(value);
  }

  public void remove(T value) {
    this.set.remove(value);
  }

  public void remove(Predicate<T> predicate, Consumer<T> consumer) {
    FeatureCategory.ensureInitialized();
    for (Object value : new ArrayList<>(this.set)) {
      if (this.set.remove(value) && predicate.test((T) value)) {
        consumer.accept((T) value);
      }
    }
  }
}
