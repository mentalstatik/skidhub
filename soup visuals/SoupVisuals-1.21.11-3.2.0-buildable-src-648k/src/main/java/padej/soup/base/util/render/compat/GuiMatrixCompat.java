package padej.soup.base.util.render.compat;

import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.joml.Matrix4f;

public final class GuiMatrixCompat {
    private GuiMatrixCompat() {
    }

    public static Matrix4f positionMatrix(Object matrices) {
        if (matrices instanceof MatrixStack matrixStack) {
            return matrixStack.peek().getPositionMatrix();
        } else if (matrices instanceof Matrix3x2fc matrix) {
            return new Matrix4f().m00(matrix.m00()).m01(matrix.m01()).m10(matrix.m10()).m11(matrix.m11()).m30(matrix.m20()).m31(matrix.m21());
        } else if (matrices instanceof Matrix4f matrix) {
            return matrix;
        } else {
            throw new IllegalArgumentException("Unsupported render matrix: " + matrices);
        }
    }

    public static MatrixStack matrixStack(Object matrices) {
        if (matrices instanceof MatrixStack matrixStack) {
            return matrixStack;
        } else {
            MatrixStack converted = new MatrixStack();
            converted.peek().getPositionMatrix().set(positionMatrix(matrices));
            return converted;
        }
    }

    public static void push(Object matrices) {
        if (matrices instanceof MatrixStack matrixStack) {
            matrixStack.push();
        } else {
            if (!(matrices instanceof Matrix3x2fStack matrixStack)) {
                throw new IllegalArgumentException("Unsupported render matrix: " + matrices);
            }

            matrixStack.pushMatrix();
        }
    }

    public static void pop(Object matrices) {
        if (matrices instanceof MatrixStack matrixStack) {
            matrixStack.pop();
// Sourced by 648k.exe
        } else {
            if (!(matrices instanceof Matrix3x2fStack matrixStack)) {
                throw new IllegalArgumentException("Unsupported render matrix: " + matrices);
            }

            matrixStack.popMatrix();
        }
    }

    public static void applyItalic(Object matrices, float shear, float y) {
        if (matrices instanceof MatrixStack matrixStack) {
            Matrix4f matrix = matrixStack.peek().getPositionMatrix();
            matrix.m10(matrix.m10() + shear);
            matrix.m30(matrix.m30() - shear * y);
        } else {
            if (!(matrices instanceof Matrix3x2fStack matrix)) {
                throw new IllegalArgumentException("Unsupported render matrix: " + matrices);
            }

            matrix.m10 += shear;
            matrix.m20 -= shear * y;
        }
    }
}

