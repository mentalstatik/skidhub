package water.client.internal;

import java.util.List;
import java.util.function.Function;
import net.minecraft.text.Text;

public class PaginatedChatList<T> {
  private final List<T> list;
  private int count;
  private final int primaryCount;

  public PaginatedChatList(List<T> list2) {
    this.count = 1;
    this.primaryCount = 8;
    this.list = list2;
  }

  public void updateCount(int intValue) {
    this.count = Math.max(1, intValue);
  }

  public void append(Runnable runnable, Function<T, Text> function) {
    if (runnable != null) {
      runnable.run();
    }
    if (this.list != null) {
      if (!this.list.isEmpty()) {
        int intValue = (this.list.size() + 8 - 1) / 8;
        int intValue2 = Math.min(this.count, intValue);
        int intValue3 = Math.min((((intValue2 - 1) * 8) + 8), this.list.size());
        for (int index = ((intValue2 - 1) * 8); index < intValue3; index++) {
          ChatUtils.append(function.apply(this.list.get(index)));
        }
        return;
      }
    }
  }
}
