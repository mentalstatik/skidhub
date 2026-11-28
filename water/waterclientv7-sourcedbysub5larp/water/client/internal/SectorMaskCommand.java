package water.client.internal;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public record SectorMaskCommand(
    float x,
    float y,
    float size,
    float innerRadius,
    float outerRadius,
    int sectorCount,
    float gapRadians,
    float corner,
    float feather,
    float alpha,
    int hoverIndex,
    float hoverGrow,
    float hoverShrink,
    float ringRadius,
    float cellWidth,
    float cellHeight,
    int columns,
    int rows,
    float hoverZoom,
    GpuTextureView textureView) {
  public SectorMaskCommand(
      float x2,
      float y2,
      float size2,
      float innerRadius2,
      float outerRadius2,
      int sectorCount2,
      float gapRadians2,
      float corner2,
      float feather2,
      int hoverIndex2,
      float hoverGrow2,
      float hoverShrink2,
      float hoverZoom2,
      float ringRadius2,
      float cellWidth2,
      float cellHeight2,
      int columns2,
      int rows2,
      float alpha2,
      GpuTextureView textureView2) {
    this(
        x2,
        y2,
        size2,
        innerRadius2,
        outerRadius2,
        sectorCount2,
        gapRadians2,
        corner2,
        feather2,
        alpha2,
        hoverIndex2,
        hoverGrow2,
        hoverShrink2,
        ringRadius2,
        cellWidth2,
        cellHeight2,
        columns2,
        rows2,
        hoverZoom2,
        textureView2);
  }

  public SectorMaskCommand(
      float x2,
      float y2,
      float size2,
      float innerRadius2,
      float outerRadius2,
      int sectorCount2,
      float gapRadians2,
      float corner2,
      float feather2,
      float alpha2,
      int hoverIndex2,
      float hoverGrow2,
      float hoverShrink2,
      float ringRadius2,
      float cellWidth2,
      float cellHeight2,
      int columns2,
      int rows2,
      float hoverZoom2) {
    this(
        x2,
        y2,
        size2,
        innerRadius2,
        outerRadius2,
        sectorCount2,
        gapRadians2,
        corner2,
        feather2,
        alpha2,
        hoverIndex2,
        hoverGrow2,
        hoverShrink2,
        ringRadius2,
        cellWidth2,
        cellHeight2,
        columns2,
        rows2,
        hoverZoom2,
        null);
  }

  public SectorMaskCommand(
      float x2, float y2, float size2, float innerRadius2, float outerRadius2, int sectorCount2) {
    this(
        x2,
        y2,
        size2,
        innerRadius2,
        outerRadius2,
        sectorCount2,
        0.05F,
        4.0F,
        0.5F,
        1.0F,
        -1,
        1.0F,
        1.0F,
        outerRadius2,
        size2,
        size2,
        1,
        1,
        1.0F,
        null);
  }

  public SectorMaskCommand(
      float x,
      float y,
      float size,
      float innerRadius,
      float outerRadius,
      int sectorCount,
      float gapRadians,
      float corner,
      float feather,
      float alpha,
      int hoverIndex,
      float hoverGrow,
      float hoverShrink,
      float ringRadius,
      float cellWidth,
      float cellHeight,
      int columns,
      int rows,
      float hoverZoom,
      GpuTextureView textureView) {
    SectorMaskRenderer.ensureInitialized();
    this.x = x;
    this.y = y;
    this.size = size;
    this.innerRadius = innerRadius;
    this.outerRadius = outerRadius;
    this.sectorCount = sectorCount;
    this.gapRadians = gapRadians;
    this.corner = corner;
    this.feather = feather;
    this.alpha = alpha;
    this.hoverIndex = hoverIndex;
    this.hoverGrow = hoverGrow;
    this.hoverShrink = hoverShrink;
    this.ringRadius = ringRadius;
    this.cellWidth = cellWidth;
    this.cellHeight = cellHeight;
    this.columns = columns;
    this.rows = rows;
    this.hoverZoom = hoverZoom;
    this.textureView = textureView;
    FeatureModule.ensureInitialized();
  }

  public boolean visible() {
    SectorMaskRenderer.ensureInitialized();
    if (this.size > 0.0F) {
      if (this.alpha > 0.0F) {
        return true;
      }
    }
    return false;
  }

  public void render(DrawContext drawContext) {
    SectorMaskRenderer.getSectorMaskRenderer().submit(drawContext, this);
  }

  public float x() {
    return this.x;
  }

  public float y() {
    return this.y;
  }

  public float size() {
    return this.size;
  }

  public float innerRadius() {
    return this.innerRadius;
  }

  public float outerRadius() {
    return this.outerRadius;
  }

  public int sectorCount() {
    return this.sectorCount;
  }

  public float gapRadians() {
    return this.gapRadians;
  }

  public float corner() {
    return this.corner;
  }

  public float feather() {
    return this.feather;
  }

  public float alpha() {
    return this.alpha;
  }

  public int hoverIndex() {
    return this.hoverIndex;
  }

  public float hoverGrow() {
    return this.hoverGrow;
  }

  public float hoverShrink() {
    return this.hoverShrink;
  }

  public float ringRadius() {
    return this.ringRadius;
  }

  public float cellWidth() {
    return this.cellWidth;
  }

  public float cellHeight() {
    return this.cellHeight;
  }

  public int columns() {
    return this.columns;
  }

  public int rows() {
    return this.rows;
  }

  public float hoverZoom() {
    return this.hoverZoom;
  }

  public GpuTextureView textureView() {
    return this.textureView;
  }
}
