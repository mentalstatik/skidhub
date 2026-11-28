package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.function.LongSupplier;
import water.client.module.features.SpawnerProtectModule;

public final class RecentBlockRemovals {
  private final List<RecentBlockRemovals.RemovedBlock> removedBlocks = new ArrayList<>();
  private final LongSupplier longSupplier;
  private long timestamp;

  public RecentBlockRemovals() {
    this(() -> System.nanoTime() / 1000000L);
  }

  public RecentBlockRemovals(LongSupplier longSupplier2) {
    this.longSupplier = longSupplier2;
  }

  public void getAsLong() {
    this.timestamp = (this.longSupplier.getAsLong() + 2500L);
    this.removedBlocks.clear();
  }

  public void removed(int x2, int y2, int z2, boolean flag, boolean flag2) {
    SpawnerProtectModule.ensureInitialized();
    if (!flag && flag2) {
      this.removed(x2, y2, z2);
    }
  }

  public void removed(int x2, int y2, int z2) {
    long asLong = this.longSupplier.getAsLong();
    SpawnerProtectModule.ensureInitialized();
    this.removedBlocks.removeIf(
        removedBlock -> {
          SpawnerProtectModule.ensureInitialized();
          return removedBlock.until <= asLong;
        });
    if (this.removedBlocks.size() >= 1024) {
      this.removedBlocks.removeFirst();
    }
    this.removedBlocks.add(new RecentBlockRemovals.RemovedBlock(x2, y2, z2, asLong + 2000L));
  }

  public boolean allows(int intValue, int intValue2, int intValue3) {
    SpawnerProtectModule.ensureInitialized();
    long asLong = this.longSupplier.getAsLong();
    if (asLong < this.timestamp) {
      return false;
    }
    this.removedBlocks.removeIf(
        removedBlock -> {
          SpawnerProtectModule.ensureInitialized();
          return removedBlock.until <= asLong;
        });
    for (RecentBlockRemovals.RemovedBlock removedBlock2 : this.removedBlocks) {
      long longValue = intValue;
      if (Math.abs(longValue - removedBlock2.x) <= 2L) {
        longValue = intValue2;
        if (Math.abs(longValue - removedBlock2.y) <= 2L) {
          longValue = intValue3;
          if (Math.abs(longValue - removedBlock2.z) <= 2L) {
            return false;
          }
        }
      }
    }
    return true;
  }

  public void clear() {
    this.removedBlocks.clear();
    this.timestamp = 0L;
  }

  private record RemovedBlock(int x, int y, int z, long until) {
    public int x() {
      return this.x;
    }

    public int y() {
      return this.y;
    }

    public int z() {
      return this.z;
    }

    public long until() {
      return this.until;
    }
  }
}
