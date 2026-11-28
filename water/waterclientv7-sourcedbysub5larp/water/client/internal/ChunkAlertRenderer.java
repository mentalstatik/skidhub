package water.client.internal;

import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;

public final class ChunkAlertRenderer implements AutoCloseable {
  private ColoredWorldMesh coloredWorldMesh;
  private StorageTracerRenderer storageTracerRenderer;
  private final Map<Long, Float> floatValuesByLong = new HashMap<>();
  private long updatedAtNanos;
  private ClientWorld clientWorld;
  private HudMarkers.Source source;

  public void clear() {
    this.floatValuesByLong.clear();
    RemoteScanBridge.getCountArray();
    this.updatedAtNanos = 0L;
    this.source = null;
  }

  public void publish(ClientWorld clientWorld2, LongSet longSet, HudMarkers.Source source2) {
    this.clientWorld = clientWorld2;
    RemoteScanBridge.getCountArray();
    this.source = source2;
    HashSet hashSet = new HashSet();
    LongIterator iterator = longSet.iterator();
    if (iterator.hasNext()) {
      long pos = iterator.next();
      hashSet.add(new HudMarkers.ChunkPosition(ChunkPos.getPackedX(pos), ChunkPos.getPackedZ(pos)));
    } else {
      HudMarkers.INSTANCE.replaceSource(clientWorld2, source2, hashSet);
    }
  }

  public void draw(
      MatrixStack matrixStack, LongSet longSet, int intValue, boolean flag, boolean flag2) {
    this.draw(matrixStack, longSet, intValue, flag, flag2, flag2);
  }

  public void draw(
      MatrixStack matrixStack,
      LongSet longSet,
      int intValue,
      boolean flag,
      boolean flag2,
      boolean flag3) {
    this.draw(46025770560640L, matrixStack, longSet, intValue, flag, flag2, flag3, false);
  }

  public void drawGrid(MatrixStack matrixStack, LongSet longSet, int intValue, boolean flag) {
    this.drawGrid(matrixStack, longSet, intValue, 255, flag);
  }

  public void drawGrid(
      MatrixStack matrixStack, LongSet longSet, int intValue, int intValue2, boolean flag) {
    this.draw(
        matrixStack,
        longSet,
        intValue,
        flag,
        false,
        true,
        true,
        91154509017861L,
        Math.max(0, Math.min(255, intValue2)),
        false);
  }

  public void drawRoundedBox(
      MatrixStack matrixStack, LongSet longSet, int intValue, int intValue2, boolean flag) {
    this.draw(
        matrixStack,
        longSet,
        intValue,
        flag,
        false,
        true,
        true,
        91154509017861L,
        Math.max(0, Math.min(255, intValue2)),
        true);
  }

  private void draw(
      long longValue,
      MatrixStack matrixStack,
      LongSet longSet,
      int intValue,
      boolean flag,
      boolean flag2,
      boolean flag3,
      boolean flag4) {
    this.draw(
        matrixStack, 29381, longSet, intValue, (short) 13167, flag, flag2, 'ꔝ', flag3, false, -1);
  }

  private void draw(
      MatrixStack matrixStack,
      int intValue,
      LongSet longSet,
      int intValue2,
      short shortValue,
      boolean flag,
      boolean flag2,
      char character,
      boolean flag3,
      boolean flag4,
      int intValue3) {
    this.draw(
        matrixStack, longSet, intValue2, flag, flag2, flag3, false, 91154509017861L, -1, false);
  }

  private void draw(
      MatrixStack matrixStack,
      LongSet longSet,
      int intValue,
      boolean flag,
      boolean flag2,
      boolean flag3,
      boolean flag4,
      long longValue,
      int intValue2,
      boolean flag5) {
    RemoteScanBridge.getCountArray();
    Camera camera = StorageRenderer.getCamera();
    if (camera != null) {
      long updatedAtNanos2 = System.nanoTime();
      if (this.updatedAtNanos == 0L) {
      } else {
        Math.min(0.1F, (float) (updatedAtNanos2 - this.updatedAtNanos) / 1.0E9F);
      }
      this.updatedAtNanos = updatedAtNanos2;
      LongIterator iterator = longSet.iterator();
      ChunkAlertRenderer chunkAlertRenderer;
      if (iterator.hasNext()) {
        long longValue2 = iterator.next();
        this.floatValuesByLong.put(longValue2, 1.0F);
        chunkAlertRenderer = this;
      } else {
        chunkAlertRenderer = this;
      }
      chunkAlertRenderer.storageTracerRenderer.begin(matrixStack);
      Vec3d cameraPos = camera.getCameraPos();
      MinecraftClient.getInstance();
      Iterator iterator2 = this.floatValuesByLong.entrySet().iterator();
      boolean flag6;
      if (iterator2.hasNext()) {
        Entry entry = (Entry) iterator2.next();
        long pos = (Long) entry.getKey();
        ChunkPos.getPackedX(pos);
        ChunkPos.getPackedZ(pos);
        flag6 = flag;
      } else {
        flag6 = flag;
      }
      if (flag6) {
        double doubleValue = Math.hypot(Double.NaN, Double.NaN);
        double y = cameraPos.y;
        this.storageTracerRenderer.addStorageTracer(
            new Vec3d(Double.NaN, computeDistance(y), (doubleValue * 256.0)),
            new Color(intValue & 16777215 | -536870912, true));
      }
      this.coloredWorldMesh.flush(false);
      this.storageTracerRenderer.flush();
    }
  }

  private static double computeDistance(double doubleValue) {
    return 63.0 - doubleValue;
  }

  private void applyChunkAlertRenderer(
      double x, double doubleValue, double z, double x2, double z2, Color color) {
    this.coloredWorldMesh.vertex(x, doubleValue, z, color);
    this.coloredWorldMesh.vertex(x2, doubleValue, z, color);
    this.coloredWorldMesh.vertex(x2, doubleValue, z2, color);
    this.coloredWorldMesh.vertex(x, doubleValue, z, color);
    this.coloredWorldMesh.vertex(x2, doubleValue, z2, color);
    this.coloredWorldMesh.vertex(x, doubleValue, z2, color);
  }

  private void getCountArray(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      Color color) {
    RemoteScanBridge.getCountArray();
    double doubleValue6 = Math.hypot((doubleValue4 - doubleValue), (doubleValue5 - doubleValue3));
    double doubleValue7 = doubleValue6 * 0.0;
    double doubleValue8 = (doubleValue4 - doubleValue) / doubleValue6 * 0.24 * 0.5;
    this.coloredWorldMesh.vertex(
        doubleValue + doubleValue7, doubleValue2, doubleValue3 + doubleValue8, color);
    this.coloredWorldMesh.vertex(
        doubleValue4 + doubleValue7, doubleValue2, doubleValue5 + doubleValue8, color);
    this.coloredWorldMesh.vertex(
        doubleValue4 - doubleValue7, doubleValue2, doubleValue5 - doubleValue8, color);
    this.coloredWorldMesh.vertex(
        doubleValue + doubleValue7, doubleValue2, doubleValue3 + doubleValue8, color);
    this.coloredWorldMesh.vertex(
        doubleValue4 - doubleValue7, doubleValue2, doubleValue5 - doubleValue8, color);
    this.coloredWorldMesh.vertex(
        doubleValue - doubleValue7, doubleValue2, doubleValue3 - doubleValue8, color);
  }

  private void getCountArray(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      Color color,
      long longValue) {
    double doubleValue6 = doubleValue + Math.cos(doubleValue4) * 1.35;
    RemoteScanBridge.getCountArray();
    double doubleValue7 = doubleValue3 + Math.sin(doubleValue4) * 1.35;
    int index = 1;
    double doubleValue8 = doubleValue4 + (doubleValue5 - doubleValue4) * 1.0 / 6.0;
    double doubleValue9 = doubleValue + Math.cos(doubleValue8) * 1.35;
    double doubleValue10 = doubleValue3 + Math.sin(doubleValue8) * 1.35;
    this.getCountArray(
        doubleValue6, doubleValue2, doubleValue7, doubleValue9, doubleValue10, color);
    index++;
  }

  @Override
  public void close() {
    RemoteScanBridge.getCountArray();
    this.clear();
    this.storageTracerRenderer.close();
    this.storageTracerRenderer = null;
  }
}
