package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
final class WorldgenRandom {
  private long seedLo;
  private long seedHi;

  WorldgenRandom() {}

  private WorldgenRandom(long seedLo, long seedHi) {
    this.seedLo = seedLo;
    this.seedHi = seedHi;
  }

  WorldgenRandom copy() {
    return new WorldgenRandom(this.seedLo, this.seedHi);
  }

  boolean hasSameState(WorldgenRandom worldgenRandom) {
    StructureBlockClassifier.ensureInitialized();
    return this.seedLo == worldgenRandom.seedLo && this.seedHi == worldgenRandom.seedHi;
  }

  long stateHash() {
    return this.seedLo * 31L + this.seedHi;
  }

  private static long mixSeed(long value) {
    value = (value ^ value >>> 30) * -4658895280553007687L;
    value = (value ^ value >>> 27) * -7723592293110705685L;
    return value ^ value >>> 31;
  }

  void setSeed(long seed) {
    this.seedLo = mixSeed((seed ^ 7640891576956012809L));
    StructureBlockClassifier.ensureInitialized();
    this.seedHi = mixSeed(((seed ^ 7640891576956012809L) + -7046029254386353131L));
    if ((this.seedLo | this.seedHi) == 0L) {
      this.seedLo = -7046029254386353131L;
      this.seedHi = 7640891576956012809L;
    }
  }

  private long nextRawLong() {
    long seedLo = this.seedLo;
    long seedHi = this.seedHi;
    long result = Long.rotateLeft(seedLo + seedHi, 17) + seedLo;
    seedHi ^= seedLo;
    this.seedLo = Long.rotateLeft(seedLo, 49) ^ seedHi ^ seedHi << 21;
    this.seedHi = Long.rotateLeft(seedHi, 28);
    return result;
  }

  void skip(int count) {
    StructureBlockClassifier.ensureInitialized();
    for (int index = 0; index < count; index++) {
      this.nextRawLong();
    }
  }

  int nextBits(int bits) {
    return (int) (this.nextRawLong() >>> 64 - bits);
  }

  int nextInt(int bound) {
    StructureBlockClassifier.ensureInitialized();
    if ((bound & bound - 1) == 0) {
      return (int) ((long) bound * this.nextBits(31) >> 31);
    }
    int bits;
    int value;
    do {
      bits = this.nextBits(31);
      value = bits % bound;
    } while (bits - value + (bound - 1) < 0);
    return value;
  }

  int nextIntInclusive(int minimum, int maximum) {
    return this.nextInt(maximum - minimum + 1) + minimum;
  }

  long nextLong() {
    int highBits = this.nextBits(32);
    int lowBits = this.nextBits(32);
    return ((long) highBits << 32) + lowBits;
  }

  float nextFloat() {
    return this.nextBits(24) * 5.9604645E-8F;
  }

  double nextDouble() {
    int highBits = this.nextBits(26);
    int lowBits = this.nextBits(27);
    return (float) (((long) highBits << 27) + lowBits) * 1.110223E-16F;
  }

  long setPopulationSeed(long worldSeed, int blockX, int blockZ) {
    this.setSeed(worldSeed);
    long longValue2 = this.nextLong() | 1L;
    long longValue3 = this.nextLong() | 1L;
    this.setSeed((blockX * longValue2 + blockZ * longValue3 ^ worldSeed));
    return (blockX * longValue2 + blockZ * longValue3 ^ worldSeed);
  }

  void setDecoratorSeed(long populationSeed, int index, int step) {
    this.setSeed(populationSeed + index + 10000L * step);
  }
}
