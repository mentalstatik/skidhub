package water.client.internal;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Locale;
import net.minecraft.entity.LivingEntity;

public final class NeuralAimEngine {
  private static final NeuralAimEngine INSTANCE = new NeuralAimEngine();
  private NeuralAimModel neuralAimModel;
  private AimFeatureExtractor aimFeatureExtractor;
  private float[][] amountArrayArray;
  private int count;
  private int primaryCount;
  private float[] amountArray;
  private float[] primaryAmountArray;
  private float[] secondaryAmountArray;
  private boolean enabled;
  private long timestamp;
  private int secondaryCount;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private String message;
  private long primaryTimestamp;
  private long updatedAtMillis;

  private NeuralAimEngine() {}

  public static NeuralAimEngine getINSTANCE() {
    return INSTANCE;
  }

  public boolean matchesState() {
    return this.neuralAimModel != null;
  }

  public NeuralAimModel getNeuralAimModel() {
    return this.neuralAimModel;
  }

  public String getQuinaryCount() {
    NeuralAimModel.ensureInitialized();
    if (this.neuralAimModel == null) {
      String text;
      if (this.message == null) {
        text = "Not loaded (try .neuro engine reload)";
      } else {
        text = "Error: " + this.message;
      }
      return text;
    } else {
      Locale ROOT = Locale.ROOT;
      Object[] valueArray = new Object[2];
      valueArray[0] = Math.min(this.count, this.neuralAimModel.getQuinaryCount());
      valueArray[1] = this.neuralAimModel.getQuinaryCount();
      String text2 = String.format(ROOT, "warmup %d/%d", valueArray);
      if (!this.enabled) {
        ROOT = Locale.ROOT;
        valueArray = new Object[] {text2, null};
        valueArray[1] = this.primaryTimestamp;
        return String.format(
            ROOT, "Loaded | %s | inferences=%d | model waiting for buffer", valueArray);
      } else {
        float amount = this.getAmount();
        ROOT = Locale.ROOT;
        valueArray = new Object[5];
        valueArray[0] = this.primaryTimestamp;
        valueArray[1] = this.amountArray[0];
        valueArray[2] = this.primaryAmountArray[0];
        valueArray[3] = amount;
        valueArray[4] = this.timestamp / 1000000.0;
        return String.format(
            ROOT,
            "ACTIVE | inferences=%d | dyaw1=%.2f° dpitch1=%.2f° clickProb=%.2f | %.2fms",
            valueArray);
      }
    }
  }

  public long getPrimaryTimestamp() {
    return this.primaryTimestamp;
  }

  public Path resolve() {
    return resolveForINSTANCE();
  }

  public synchronized boolean canMessage() {
    NeuralAimModel.ensureInitialized();
    if (this.neuralAimModel != null) {
      return true;
    }
    this.secondaryCount = (this.secondaryCount + 1);
    Path path = resolveForINSTANCE();
    try {
      LinkOption[] linkOptionArray = new LinkOption[0];
      NeuralAimModel neuralAimModel2;
      if (Files.exists(path, linkOptionArray)) {
        neuralAimModel2 = NeuralAimModel.getInt(path);
      } else {
        neuralAimModel2 = NeuralAimModel.getInt("/assets/waterclient/aim_gru.bin");
      }
      this.neuralAimModel = neuralAimModel2;
      this.aimFeatureExtractor = new AimFeatureExtractor(neuralAimModel2);
      this.amountArrayArray =
          (new float[neuralAimModel2.getQuinaryCount()][neuralAimModel2.getCount()]);
      this.count = 0;
      this.primaryCount = 0;
      this.amountArray = (new float[neuralAimModel2.getSenaryCount()]);
      this.primaryAmountArray = (new float[neuralAimModel2.getSenaryCount()]);
      this.secondaryAmountArray = (new float[neuralAimModel2.getSenaryCount()]);
      this.enabled = false;
      Object value = null;
      this.message = (String) value;
      return true;
    } catch (IOException failure) {
      this.message = failure.getMessage();
      Object value2 = null;
      this.neuralAimModel = (NeuralAimModel) value2;
      return false;
    }
  }

  public synchronized void resetHasPrev() {
    this.count = 0;
    NeuralAimModel.ensureInitialized();
    this.primaryCount = 0;
    this.enabled = false;
    if (this.aimFeatureExtractor != null) {
      this.aimFeatureExtractor.resetHasPrev();
    }
    if (this.amountArray != null) {
      Arrays.fill(this.amountArray, 0.0F);
    }
    if (this.primaryAmountArray != null) {
      Arrays.fill(this.primaryAmountArray, 0.0F);
    }
    if (this.secondaryAmountArray != null) {
      Arrays.fill(this.secondaryAmountArray, 0.0F);
    }
  }

  public synchronized boolean canCopyOf(
      LivingEntity livingEntity, boolean flag, float prevYaw, float prevPitch) {
    NeuralAimModel.ensureInitialized();
    if (this.neuralAimModel == null) {
      return false;
    }
    long longValue = System.nanoTime();
    if (this.count == 0) {
      AimFeatureExtractor.PreviousFrame previousFrame = this.aimFeatureExtractor.getPreviousFrame();
      float[] x = this.aimFeatureExtractor.getX(null, false, prevYaw, prevPitch);
      this.aimFeatureExtractor.updateHasPrev(previousFrame);
      int quinaryCount = this.neuralAimModel.getQuinaryCount();
      for (int index = 0; index < quinaryCount - 1; index++) {
        this.amountArrayArray[index] = Arrays.copyOf(x, x.length);
      }
      float[] x2 = this.aimFeatureExtractor.getX(livingEntity, flag, prevYaw, prevPitch);
      this.amountArrayArray[quinaryCount - 1] = x2;
      this.count = quinaryCount;
      this.primaryCount = 0;
    } else {
      float[] x3 = this.aimFeatureExtractor.getX(livingEntity, flag, prevYaw, prevPitch);
      this.amountArrayArray[this.primaryCount] = x3;
      int intValue = this.primaryCount + 1;
      this.primaryCount = (intValue % this.neuralAimModel.getQuinaryCount());
      if (this.count < this.neuralAimModel.getQuinaryCount()) {
        this.count = (this.count + 1);
      }
    }
    if (this.count < this.neuralAimModel.getQuinaryCount()) {
      this.enabled = false;
      this.timestamp = (System.nanoTime() - longValue);
      return false;
    }
    int quinaryCount2 = this.neuralAimModel.getQuinaryCount();
    float[][] floatValuesArray = new float[quinaryCount2][];
    int primaryCount3 = this.primaryCount;
    for (int index2 = 0; index2 < quinaryCount2; index2++) {
      floatValuesArray[index2] = this.amountArrayArray[primaryCount3];
      primaryCount3 = (primaryCount3 + 1) % quinaryCount2;
    }
    float[][] amountArray2 = this.neuralAimModel.computeAmountArray(floatValuesArray);
    float[][] amountArrayArray2 = this.neuralAimModel.computeAmountArrayArray(amountArray2);
    float[] floatValues = new float[this.neuralAimModel.getPrimaryCount()];
    int index3 = 0;
    while (true) {
      if (index3 >= this.neuralAimModel.getSenaryCount()) {
        this.enabled = true;
        this.primaryTimestamp = (this.primaryTimestamp + 1L);
        if (this.updatedAtMillis == 0L) {
          this.updatedAtMillis = System.currentTimeMillis();
        }
        if (!this.secondaryEnabled) {
          this.secondaryEnabled = true;
        }
        this.timestamp = (System.nanoTime() - longValue);
        return true;
      }
      float[] amountArray3 = this.neuralAimModel.computeAmountArray(floatValues, amountArrayArray2);
      float floatValue = amountArray3[0];
      this.amountArray[index3] = floatValue * this.neuralAimModel.getQuaternaryAmount();
      floatValue = amountArray3[1];
      this.primaryAmountArray[index3] = floatValue * this.neuralAimModel.getQuinaryAmount();
      this.secondaryAmountArray[index3] = amountArray3[2];
      floatValues = amountArray3;
      index3++;
    }
  }

  public synchronized void resetNeuralAimModel() {
    Object value = null;
    this.neuralAimModel = (NeuralAimModel) value;
    Object value2 = null;
    this.aimFeatureExtractor = (AimFeatureExtractor) value2;
    Object value3 = null;
    this.amountArrayArray = (float[][]) value3;
    this.count = 0;
    this.primaryCount = 0;
    this.enabled = false;
    this.primaryTimestamp = 0L;
    this.updatedAtMillis = 0L;
    Object value4 = null;
    this.message = (String) value4;
    this.primaryEnabled = false;
    this.secondaryEnabled = false;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public float computeCount() {
    NeuralAimModel.ensureInitialized();
    float floatValue;
    if (this.enabled) {
      floatValue = this.amountArray[this.getSenaryCount(1)];
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float computeCountAndSenaryCount() {
    NeuralAimModel.ensureInitialized();
    float floatValue;
    if (this.enabled) {
      floatValue = this.primaryAmountArray[this.getSenaryCount(1)];
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float computeCount(int intValue) {
    NeuralAimModel.ensureInitialized();
    if (!this.enabled) {
      return 0.0F;
    }
    float floatValue = this.secondaryAmountArray[this.getSenaryCount(intValue)];
    return (float) (1.0 / (1.0 + Math.exp(-floatValue)));
  }

  public float getAmount() {
    NeuralAimModel.ensureInitialized();
    if (!this.enabled) {
      return 0.0F;
    }
    float floatValue = 0.0F;
    int index = 0;
    while (true) {
      if (index >= this.secondaryAmountArray.length) {
        return floatValue;
      }
      float floatValue2 = (float) (1.0 / (1.0 + Math.exp(-this.secondaryAmountArray[index])));
      if (floatValue2 > floatValue) {
        floatValue = floatValue2;
      }
      index++;
    }
  }

  private int getSenaryCount(int intValue) {
    NeuralAimModel.ensureInitialized();
    int intValue2 = intValue - 1;
    if (intValue2 < 0) {
      intValue2 = 0;
    }
    if (intValue2 >= this.neuralAimModel.getSenaryCount()) {
      intValue2 = this.neuralAimModel.getSenaryCount() - 1;
    }
    return intValue2;
  }

  public static Path resolveForINSTANCE() {
    return ClientBootstrap.INSTANCE.getRoot().toPath().resolve("neural").resolve("aim_gru.bin");
  }

  public long getTimestamp() {
    return this.timestamp;
  }
}
