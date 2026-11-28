package padej.soup.api.system.shape;

import lombok.Generated;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Vector4f;
import org.joml.Vector4i;
import padej.soup.base.util.render.compat.GuiMatrixCompat;

public class ShapeProperties {
    private static final Vector4f DEFAULT_OUTLINE_SIDES = new Vector4f(1.0F);
    private static final int VEC_POOL_SIZE = 16;
    private static final Vector4f[] ROUND_POOL = new Vector4f[16];
    private static final Vector4i[] COLOR_POOL = new Vector4i[16];
    private static int roundPoolIdx = 0;
    private static int colorPoolIdx = 0;
    private MatrixStack matrix;
    private float x;
    private float y;
    private float width;
    private float height;
    private float softness;
    private float thickness;
    private float start;
// Sourced by 648k.exe
    private float end;
    private float quality;
    private float rotation;
    private Vector4f round;
    private int outlineColor;
    private Vector4i color;
    private Vector4f outlineSides;

    private static Vector4f nextRoundVec() {
        Vector4f v = ROUND_POOL[roundPoolIdx];
        roundPoolIdx = roundPoolIdx + 1 & 15;
        return v;
    }

    private static Vector4i nextColorVec() {
        Vector4i v = COLOR_POOL[colorPoolIdx];
        colorPoolIdx = colorPoolIdx + 1 & 15;
        return v;
    }

    private ShapeProperties(
        MatrixStack matrix,
        float x,
        float y,
        float width,
        float height,
        float softness,
        float thickness,
        float start,
        float end,
        float quality,
        float rotation,
        Vector4f round,
        int outlineColor,
        Vector4i color,
        Vector4f outlineSides
    ) {
        this.matrix = matrix;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.softness = softness;
        this.thickness = thickness;
        this.round = round != null ? round : new Vector4f(0.0F);
        this.outlineColor = outlineColor;
        this.color = color != null ? color : new Vector4i(-1);
        this.outlineSides = outlineSides != null ? outlineSides : DEFAULT_OUTLINE_SIDES;
        this.start = start;
        this.end = end;
        this.quality = quality;
        this.rotation = rotation;
    }

    public static ShapeProperties.ShapePropertiesBuilder create(Object matrix, double x, double y, double width, double height) {
        return builder().matrix(GuiMatrixCompat.matrixStack(matrix)).x((float)x).y((float)y).width((float)width).height((float)height);
    }

    @Generated
    private static float $default$quality() {
        return 20.0F;
    }

    @Generated
    private static float $default$rotation() {
        return 90.0F;
    }

    @Generated
    private static int $default$outlineColor() {
        return -1;
    }

    @Generated
    public static ShapeProperties.ShapePropertiesBuilder builder() {
        return new ShapeProperties.ShapePropertiesBuilder();
    }

    @Generated
    public ShapeProperties.ShapePropertiesBuilder toBuilder() {
        return new ShapeProperties.ShapePropertiesBuilder()
            .matrix(this.matrix)
            .x(this.x)
            .y(this.y)
            .width(this.width)
            .height(this.height)
            .softness(this.softness)
            .thickness(this.thickness)
            .start(this.start)
            .end(this.end)
            .quality(this.quality)
            .rotation(this.rotation)
            .round(this.round)
            .outlineColor(this.outlineColor)
            .color(this.color)
            .outlineSides(this.outlineSides);
    }

    @Generated
    public MatrixStack getMatrix() {
        return this.matrix;
    }

    @Generated
    public float getX() {
        return this.x;
    }

    @Generated
    public float getY() {
        return this.y;
    }

    @Generated
    public float getWidth() {
        return this.width;
    }

    @Generated
    public float getHeight() {
        return this.height;
    }

    @Generated
    public float getSoftness() {
        return this.softness;
    }

    @Generated
    public float getThickness() {
        return this.thickness;
    }

    @Generated
    public float getStart() {
        return this.start;
    }

    @Generated
    public float getEnd() {
        return this.end;
    }

    @Generated
    public float getQuality() {
        return this.quality;
    }

    @Generated
    public float getRotation() {
        return this.rotation;
    }

    @Generated
    public Vector4f getRound() {
        return this.round;
    }

    @Generated
    public int getOutlineColor() {
        return this.outlineColor;
    }

    @Generated
    public Vector4i getColor() {
        return this.color;
    }

    @Generated
    public Vector4f getOutlineSides() {
        return this.outlineSides;
    }

    @Generated
    public void setMatrix(MatrixStack matrix) {
        this.matrix = matrix;
    }

    @Generated
    public void setX(float x) {
        this.x = x;
    }

    @Generated
    public void setY(float y) {
        this.y = y;
    }

    @Generated
    public void setWidth(float width) {
        this.width = width;
    }

    @Generated
    public void setHeight(float height) {
        this.height = height;
    }

    @Generated
    public void setSoftness(float softness) {
        this.softness = softness;
    }

    @Generated
    public void setThickness(float thickness) {
        this.thickness = thickness;
    }

    @Generated
    public void setStart(float start) {
        this.start = start;
    }

    @Generated
    public void setEnd(float end) {
        this.end = end;
    }

    @Generated
    public void setQuality(float quality) {
        this.quality = quality;
    }

    @Generated
    public void setRotation(float rotation) {
        this.rotation = rotation;
    }

    @Generated
    public void setRound(Vector4f round) {
        this.round = round;
    }

    @Generated
    public void setOutlineColor(int outlineColor) {
        this.outlineColor = outlineColor;
    }

    @Generated
    public void setColor(Vector4i color) {
        this.color = color;
    }

    @Generated
    public void setOutlineSides(Vector4f outlineSides) {
        this.outlineSides = outlineSides;
    }

    static {
        for (int i = 0; i < 16; i++) {
            ROUND_POOL[i] = new Vector4f();
            COLOR_POOL[i] = new Vector4i();
        }
    }

    public static class ShapePropertiesBuilder {
        @Generated
        private MatrixStack matrix;
        @Generated
        private float x;
        @Generated
        private float y;
        @Generated
        private float width;
        @Generated
        private float height;
        @Generated
        private float softness;
        @Generated
        private float thickness;
        @Generated
        private float start;
        @Generated
        private float end;
        @Generated
        private boolean quality$set;
        @Generated
        private float quality$value;
        @Generated
        private boolean rotation$set;
        @Generated
        private float rotation$value;
        @Generated
        private Vector4f round;
        @Generated
        private boolean outlineColor$set;
        @Generated
        private int outlineColor$value;
        @Generated
        private Vector4i color;
        @Generated
        private Vector4f outlineSides;
        @Generated
        private float quality;
        @Generated
        private float rotation;
        @Generated
        private int outlineColor;

        public ShapeProperties.ShapePropertiesBuilder color(int color) {
            Vector4i v = ShapeProperties.nextColorVec();
            v.set(color, color, color, color);
            this.color = v;
            return this;
        }

        public ShapeProperties.ShapePropertiesBuilder color(Vector4i color) {
            this.color = color;
            return this;
        }

        public ShapeProperties.ShapePropertiesBuilder color(int... color) {
            Vector4i v = ShapeProperties.nextColorVec();
            if (color.length >= 4) {
                v.set(color[0], color[1], color[2], color[3]);
            } else if (color.length > 0) {
                int c = color[0];
                v.set(c, c, c, c);
            } else {
                v.set(-1, -1, -1, -1);
            }

            this.color = v;
            return this;
        }

        public ShapeProperties.ShapePropertiesBuilder round(float round) {
            Vector4f v = ShapeProperties.nextRoundVec();
            v.set(round, round, round, round);
            this.round = v;
            return this;
        }

        public ShapeProperties.ShapePropertiesBuilder round(Vector4f round) {
            this.round = round;
            return this;
        }

        public ShapeProperties.ShapePropertiesBuilder round(float... round) {
            Vector4f v = ShapeProperties.nextRoundVec();
            if (round.length >= 4) {
                v.set(round[0], round[1], round[2], round[3]);
            } else if (round.length > 0) {
                float r = round[0];
                v.set(r, r, r, r);
            } else {
                v.set(0.0F, 0.0F, 0.0F, 0.0F);
            }

            this.round = v;
            return this;
        }

        public ShapeProperties.ShapePropertiesBuilder outlineSides(float top, float right, float bottom, float left) {
            this.outlineSides = new Vector4f(top, right, bottom, left);
            return this;
        }
// Sourced by 648k.exe

        public ShapeProperties.ShapePropertiesBuilder outlineSides(Vector4f outlineSides) {
            this.outlineSides = outlineSides;
            return this;
        }

        @Generated
        ShapePropertiesBuilder() {
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder matrix(MatrixStack matrix) {
            this.matrix = matrix;
            return this;
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder x(float x) {
            this.x = x;
            return this;
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder y(float y) {
            this.y = y;
            return this;
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder width(float width) {
            this.width = width;
            return this;
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder height(float height) {
            this.height = height;
            return this;
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder softness(float softness) {
            this.softness = softness;
            return this;
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder thickness(float thickness) {
            this.thickness = thickness;
            return this;
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder start(float start) {
            this.start = start;
            return this;
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder end(float end) {
            this.end = end;
            return this;
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder quality(float quality) {
            this.quality$value = quality;
            this.quality$set = true;
            return this;
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder rotation(float rotation) {
            this.rotation$value = rotation;
            this.rotation$set = true;
            return this;
        }

        @Generated
        public ShapeProperties.ShapePropertiesBuilder outlineColor(int outlineColor) {
            this.outlineColor$value = outlineColor;
            this.outlineColor$set = true;
            return this;
        }
// Sourced by 648k.exe

        @Generated
        public ShapeProperties build() {
            float quality$value = this.quality$value;
            if (!this.quality$set) {
                quality$value = ShapeProperties.$default$quality();
            }

            float rotation$value = this.rotation$value;
// Sourced by 648k.exe
            if (!this.rotation$set) {
// Sourced by 648k.exe
                rotation$value = ShapeProperties.$default$rotation();
            }

            int outlineColor$value = this.outlineColor$value;
            if (!this.outlineColor$set) {
                outlineColor$value = ShapeProperties.$default$outlineColor();
            }

            return new ShapeProperties(
                this.matrix,
                this.x,
                this.y,
                this.width,
                this.height,
                this.softness,
                this.thickness,
                this.start,
                this.end,
                quality$value,
                rotation$value,
                this.round,
                outlineColor$value,
                this.color,
                this.outlineSides
            );
        }

        @Generated
        @Override
        public String toString() {
            return "ShapeProperties.ShapePropertiesBuilder(matrix="
                + this.matrix
                + ", x="
                + this.x
                + ", y="
                + this.y
                + ", width="
                + this.width
                + ", height="
                + this.height
                + ", softness="
                + this.softness
                + ", thickness="
                + this.thickness
                + ", start="
                + this.start
                + ", end="
                + this.end
                + ", quality$value="
                + this.quality$value
                + ", rotation$value="
                + this.rotation$value
                + ", round="
                + this.round
                + ", outlineColor$value="
                + this.outlineColor$value
                + ", color="
                + this.color
                + ", outlineSides="
                + this.outlineSides
                + ")";
        }
    }
}

