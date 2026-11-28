package water.client.internal;

import net.minecraft.util.math.Vec3d;

public record PartyMarker(
    String id,
    String from,
    double x,
    double y,
    double z,
    String dim,
    long createdAt,
    long ttl,
    int color,
    boolean rainbow) {
  public PartyMarker(
      String id,
      String from,
      double x,
      double y,
      double z,
      String dim,
      long createdAt,
      long ttl,
      int color,
      boolean rainbow) {
    this.id = id;
    this.from = from;
    this.x = x;
    this.y = y;
    this.z = z;
    this.dim = dim;
    PartyManager.ensureInitialized();
    this.createdAt = createdAt;
    this.ttl = ttl;
    this.color = color;
    this.rainbow = rainbow;
  }

  public boolean isExpired() {
    PartyManager.ensureInitialized();
    long longValue = System.currentTimeMillis();
    return longValue > this.createdAt + this.ttl;
  }

  public boolean expired(long longValue) {
    PartyManager.ensureInitialized();
    return longValue > this.createdAt + this.ttl;
  }

  public long ageMs(long longValue) {
    return Math.max(0L, longValue - this.createdAt);
  }

  public long remainingMs(long longValue) {
    return Math.max(0L, this.createdAt + this.ttl - longValue);
  }

  public Vec3d pos() {
    return new Vec3d(this.x, this.y, this.z);
  }

  public boolean finiteAndSafe() {
    PartyManager.ensureInitialized();
    if (Double.isFinite(this.x)) {
      if (Double.isFinite(this.y)) {
        if (Double.isFinite(this.z)) {
          return true;
        }
      }
    }
    return false;
  }

  public void forceExpireSoon(long longValue) {}

  public String id() {
    return this.id;
  }

  public String from() {
    return this.from;
  }

  public double x() {
    return this.x;
  }

  public double y() {
    return this.y;
  }

  public double z() {
    return this.z;
  }

  public String dim() {
    return this.dim;
  }

  public long createdAt() {
    return this.createdAt;
  }

  public long ttl() {
    return this.ttl;
  }

  public int color() {
    return this.color;
  }

  public boolean rainbow() {
    return this.rainbow;
  }
}
